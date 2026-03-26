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
            TableTag table1 = table(tbody(th("名称").withStyle("background-color:#FFF;"),
                    th("描述").withStyle("background-color:#FFF"),
                    th("默认值").withStyle("background-color:#FFF;")))
                    .withStyle("font-size:12px;color:#333333;border-width:0px;width:100%;background-color:#acc8cc;border-spacing: 1px");
            table1.with(each(component.attrs, attr -> tr(td(attr.name).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"),
                    td(attr.description).withStyle("background-color:#FFF;"),
                    td(attr.defaultValue).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"))));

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
            TableTag tableEvents = table(tbody(th("名称").withStyle("background-color:#FFF;"),
                    th("描述").withStyle("background-color:#FFF;"),
                    th("类型").withStyle("background-color:#FFF;")))
                    .withStyle("font-size:12px;color:#333333;border-width:0px;width:100%;background-color:#acc8cc;border-spacing: 1px");
            tableEvents.with(each(component.events, event -> tr(td(event.name).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"),
                    td(event.description).withStyle("background-color:#FFF;"),
                    td(event.type).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"))));
            sb.append(tableEvents.toString());
        }

        // 插槽
        if (component.slots != null && !component.slots.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Slots:</b>\n");
            TableTag tableSlots = table(tbody(th("名称").withStyle("background-color:#FFF;"),
                    th("描述").withStyle("background-color:#FFF;")))
                    .withStyle("font-size:12px;color:#333333;border-width:0px;width:100%;background-color:#acc8cc;border-spacing: 1px");
            tableSlots.with(each(component.slots, slot -> tr(td(slot.name).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"),
                    td(slot.description).withStyle("background-color:#FFF;"))));
            sb.append(tableSlots.toString());
        }
        // 指令
        if (component.directives != null && !component.directives.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Directives:</b>\n");
            TableTag tableDirectives = table(tbody(th("名称").withStyle("background-color:#FFF;"),
                    th("描述").withStyle("background-color:#FFF;")))
                    .withStyle("font-size:12px;color:#333333;border-width:0px;width:100%;background-color:#acc8cc;border-spacing: 1px");
            tableDirectives.with(each(component.directives, directive -> tr(td(directive.name).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"),
                    td(directive.description).withStyle("background-color:#FFF;"))));
            sb.append(tableDirectives.toString());
        }

        // 暴露方法或者属性
        if (component.exposes != null && !component.exposes.isEmpty()) {
            sb.append(hr().toString());
            sb.append("<b>Exposes:</b>\n");
            TableTag tableExposes = table(tbody(th("名称").withStyle("background-color:#FFF;"),
                    th("描述").withStyle("background-color:#FFF;"), th("类型").withStyle("background-color:#FFF;")))
                    .withStyle("font-size:12px;color:#333333;border-width:0px;width:100%;background-color:#acc8cc;border-spacing: 1px");
            tableExposes.with(each(component.exposes, expose -> tr(td(expose.name).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"),
                    td(expose.description).withStyle("background-color:#FFF;"), td(expose.type).withStyle("background-color:#FFF;word-break: keep-all;white-space:nowrap;"))));
            sb.append(tableExposes.toString());
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        ElementPlusDocumentationProvider provider = new ElementPlusDocumentationProvider();
        provider.buildHoverHtml("el-table");
    }
}