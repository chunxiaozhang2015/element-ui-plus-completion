package com.elementplus.completion;

import com.intellij.psi.PsiElement;
import com.intellij.psi.xml.XmlTag;
import com.intellij.lang.documentation.AbstractDocumentationProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
        sb.append("<b>").append(component.name).append(" (").append(component.tag).append(")</b>\n\n");
        
        if (component.template != null && !component.template.isEmpty()) {
            sb.append("<b>Template:</b>\n");
            sb.append(component.template).append("\n\n");
        }
        
        if (component.attrs != null && !component.attrs.isEmpty()) {
            sb.append("<b>Properties:</b>\n");
            for (String attr : component.attrs) {
                sb.append("  :").append(attr).append(" - String/Boolean\n");
            }
            sb.append("\n");
        }
        
        if (component.events != null && !component.events.isEmpty()) {
            sb.append("<b>Events:</b>\n");
            for (String event : component.events) {
                sb.append("  @").append(event).append(" - Function\n");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
}