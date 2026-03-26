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
            sb.append(p("Properties:").toString());
            sb.append(hr().toString());
            TableTag table1 = table(tbody(th("名称").withStyle("border-width: 1px;border-style: solid;"),
                    th("描述").withStyle("border-width: 1px;border-style: solid;"),
                    th("默认值").withStyle("border-width: 1px;border-style: solid;")))
                    .withStyle("font-size:12px;color:#333333;width:100%;border-style:solid;border-spacing: 0px;border-width: 1px;border-color: #729ea5;border-collapse: collapse;cellspacing:0px;");
            table1.with(each(component.attrs, attr -> tr(td(attr.name).withStyle("border-width: 1px;border-style: solid;"),
                    td(attr.description).withStyle("border-width: 1px;border-style: solid;"),
                    td(attr.defaultValue).withStyle("border-width: 1px;border-style: solid;"))));

            sb.append(table1.toString());
            System.out.println(table1.toString());


//            sb.append(table(tbody(each(component.attrs, attr -> tr(td(attr.name).withStyle("border: 1px solid black;border-collapse: collapse;"),
//                            td(attr.description).withStyle("border: 1px solid black;border-collapse: collapse;"))))
//            sb.append(table(tbody(each(component.attrs, attr -> tr(td(attr.name).withStyle("border: 1px solid black;border-collapse: collapse;"),
//                    td(attr.description).withStyle("border: 1px solid black;border-collapse: collapse;"))))).withStyle("border: 1px solid black;border-collapse: collapse;").toString());
        }

//        if (component.events != null && !component.events.isEmpty()) {
//            sb.append("<b>Events:</b>\n");
//            for (String event : component.events) {
//                sb.append("  @").append(event).append(" - Function\n");
//            }
//            sb.append("\n");
//        }

        return sb.toString();
    }

    public static void main(String[] args) {
        ElementPlusDocumentationProvider provider = new ElementPlusDocumentationProvider();
        provider.buildHoverHtml("el-table");
    }
}