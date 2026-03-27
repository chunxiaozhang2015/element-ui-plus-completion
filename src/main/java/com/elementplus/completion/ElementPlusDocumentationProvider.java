package com.elementplus.completion;

import com.elementplus.html.tags.specialized.TableTag;
import com.intellij.psi.PsiElement;
import com.intellij.psi.xml.XmlTag;
import com.intellij.lang.documentation.AbstractDocumentationProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.elementplus.html.TagCreator.*;


public class ElementPlusDocumentationProvider extends AbstractDocumentationProvider {

    private static final Pattern EL_TAG_PATTERN = Pattern.compile("<(el-[a-zA-Z0-9-]+)");

    private static final String TABLE_STYLE = "border-top-style:dashed;border-top-width:1px;border-left-style:dashed;border-left-width:1px;width:100%;border-spacing:0px;border-collapse:collapse;table-layout: fixed;";
    private static final String TD_STYLE = "border-right-style:dashed;border-right-width:1px;border-bottom-style:dashed;border-bottom-width:1px;border-spacing:0px;border-collapse:collapse;";
    private static final String TD_WORD_WRAP = "white-space: nowrap;word-break: keep-all;";

    @Nullable
    @Override
    public String generateDoc(@NotNull PsiElement element, @Nullable PsiElement originalElement) {
        if (element instanceof XmlTag) {
            XmlTag tag = (XmlTag) element;
            String tagName = tag.getName();

            if (tagName != null && tagName.startsWith("el-")) {
                return buildHoverHtml(tagName);
            }
        }

        String tagName = findElTagFromContext(element);
        if (tagName != null) {
            return buildHoverHtml(tagName);
        }

        return null;
    }

    private String findElTagFromContext(PsiElement element) {
        PsiElement file = element.getContainingFile();
        if (file == null) return null;

        String fileText = file.getText();
        int offset = element.getTextRange().getStartOffset();

        if (offset > fileText.length()) return null;

        String beforeCursor = fileText.substring(0, offset);
        Matcher matcher = EL_TAG_PATTERN.matcher(beforeCursor);
        String lastTag = null;

        while (matcher.find()) {
            lastTag = matcher.group(1);
        }

        return lastTag;
    }

    private String buildHoverHtml(String tagName) {
        ElementPlusComponents.ComponentInfo component = ElementPlusComponents.COMPONENTS.get(tagName);

        if (component == null) {
            return null;
        }

        StringBuilder sb = new StringBuilder();
        sb.append(b(component.name)).append(b("(")).append(b(component.tag)).append(b(")\n"));

        if (component.template != null && !component.template.isEmpty()) {
            sb.append("<b>Template:</b>\n");
            sb.append(component.template).append("\n\n");
        }

        // 属性
        if (component.attrs != null && !component.attrs.isEmpty()) {
            sb.append(hr().toString());
            sb.append(p("Properties:").toString());
            TableTag table1 = table(tbody(th("名称").withStyle(TD_STYLE + TD_WORD_WRAP),
                    th("描述").withStyle(TD_STYLE),
                    th("类型").withStyle(TD_STYLE),
                    th("默认值").withStyle(TD_STYLE + TD_WORD_WRAP)))
                    .withStyle(TABLE_STYLE).attr("border", "0");
            table1.with(each(component.attrs, attr -> tr(td(attr.name).withStyle(null != attr.name && attr.name.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(attr.description).withStyle(null != attr.description && attr.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(attr.type).withStyle(null != attr.description && attr.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(attr.defaultValue).withStyle(null != attr.defaultValue && attr.defaultValue.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE))));

            sb.append(table1.toString());
        }

        // 事件
        if (component.events != null && !component.events.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Events:</b>\n");
            TableTag tableEvents = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE),
                    th("类型").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableEvents.with(each(component.events, event -> tr(td(event.name).withStyle(null != event.name && event.name.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(event.description).withStyle(null != event.description && event.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(event.type).withStyle(null != event.type && event.type.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE))));
            sb.append(tableEvents.toString());
        }

        // 插槽
        if (component.slots != null && !component.slots.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Slots:</b>\n");
            TableTag tableSlots = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableSlots.with(each(component.slots, slot -> tr(td(slot.name).withStyle(null != slot.name && slot.name.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(slot.description).withStyle(null != slot.description && slot.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE))));
            sb.append(tableSlots.toString());
        }
        // 指令
        if (component.directives != null && !component.directives.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Directives:</b>\n");
            TableTag tableDirectives = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableDirectives.with(each(component.directives, directive -> tr(td(directive.name).withStyle(null != directive.name && directive.name.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(directive.description).withStyle(null != directive.description && directive.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE))));
            sb.append(tableDirectives.toString());
        }

        // 暴露方法或者属性
        if (component.exposes != null && !component.exposes.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Exposes:</b>\n");
            TableTag tableExposes = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE),
                    th("类型").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableExposes.with(each(component.exposes, expose -> tr(td(expose.name).withStyle(null != expose.name && expose.name.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(expose.description).withStyle(null != expose.description && expose.description.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE),
                    td(expose.type).withStyle(null != expose.type && expose.type.length() < 10 ? TD_STYLE + TD_WORD_WRAP : TD_STYLE))));
            sb.append(tableExposes.toString());
        }

        return sb.toString();
    }
}