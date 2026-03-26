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

    private static final String TABLE_STYLE = "border-style:solid;border-width:1px;width:100%;border-spacing:0px;border-collapse:collapse;";
    private static final String TD_STYLE = "border-style:solid;border-width:1px;border-spacing:0px;border-collapse:collapse;";
    private static final String TD_WORD_WRAP = "word-break: keep-all;white-space:nowrap;";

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


//        sb.append("<b>").append(component.name).append(" (").append(component.tag).append(")</b>\n\n");

        if (component.template != null && !component.template.isEmpty()) {
            sb.append("<b>Template:</b>\n");
            sb.append(component.template).append("\n\n");
        }


        if (component.attrs != null && !component.attrs.isEmpty()) {
            sb.append(hr().toString());
            sb.append(p("Properties:").toString());
            TableTag table1 = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE),
                    th("默认值").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            table1.with(each(component.attrs, attr -> tr(td(attr.name).withStyle(TD_STYLE),
                    td(attr.description).withStyle(TD_STYLE),
                    td(attr.defaultValue).withStyle(TD_STYLE))));

            sb.append(table1.toString());

//            sb.append(table(tbody(each(component.attrs, attr -> tr(td(attr.name).withStyle("border: 1px solid black;border-collapse: collapse;"),
//                            td(attr.description).withStyle("border: 1px solid black;border-collapse: collapse;"))))
//            sb.append(table(tbody(each(component.attrs, attr -> tr(td(attr.name).withStyle("border: 1px solid black;border-collapse: collapse;"),
//                    td(attr.description).withStyle("border: 1px solid black;border-collapse: collapse;"))))).withStyle("border: 1px solid black;border-collapse: collapse;").toString());
        }

        // 事件
        if (component.events != null && !component.events.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Events:</b>\n");
            TableTag tableEvents = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE),
                    th("类型").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableEvents.with(each(component.events, event -> tr(td(event.name).withStyle(TD_STYLE),
                    td(event.description).withStyle(TD_STYLE),
                    td(event.type).withStyle(TD_STYLE + TD_WORD_WRAP))));
            sb.append(tableEvents.toString());
        }

        // 插槽
        if (component.slots != null && !component.slots.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Slots:</b>\n");
            TableTag tableSlots = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE)))
                    .withStyle(TD_STYLE);
            tableSlots.with(each(component.slots, slot -> tr(td(slot.name).withStyle(TD_STYLE + TD_WORD_WRAP),
                    td(slot.description).withStyle(TD_STYLE))));
            sb.append(tableSlots.toString());
        }
        // 指令
        if (component.directives != null && !component.directives.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Directives:</b>\n");
            TableTag tableDirectives = table(tbody(th("名称").withStyle(TD_STYLE),
                    th("描述").withStyle(TD_STYLE)))
                    .withStyle(TABLE_STYLE);
            tableDirectives.with(each(component.directives, directive -> tr(td(directive.name).withStyle(TD_STYLE + TD_WORD_WRAP),
                    td(directive.description).withStyle(TD_STYLE))));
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
            tableExposes.with(each(component.exposes, expose -> tr(td(expose.name).withStyle(TD_STYLE + TD_WORD_WRAP),
                    td(expose.description).withStyle(TD_STYLE), td(expose.type).withStyle(TD_STYLE + TD_WORD_WRAP))));
            sb.append(tableExposes.toString());
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        ElementPlusDocumentationProvider provider = new ElementPlusDocumentationProvider();
        provider.buildHoverHtml("el-table");
    }
}