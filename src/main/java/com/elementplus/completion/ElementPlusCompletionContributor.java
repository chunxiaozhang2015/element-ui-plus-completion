package com.elementplus.completion;

import com.intellij.codeInsight.completion.*;
import com.intellij.codeInsight.lookup.LookupElementBuilder;
import com.intellij.patterns.PlatformPatterns;
import com.intellij.psi.PsiElement;
import com.intellij.util.ProcessingContext;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ElementPlusCompletionContributor extends CompletionContributor {

    private static final Pattern EL_TAG_PATTERN = Pattern.compile("<(el-[a-zA-Z0-9-]+)");

    public ElementPlusCompletionContributor() {
        extend(CompletionType.BASIC,
               PlatformPatterns.psiElement(),
               new CompletionProvider<CompletionParameters>() {
                   @Override
                   protected void addCompletions(@NotNull CompletionParameters parameters,
                                                @NotNull ProcessingContext context,
                                                @NotNull CompletionResultSet result) {
                       PsiElement position = parameters.getPosition();
                       String text = position.getText();
                       String prefix = result.getPrefixMatcher().getPrefix();
                       
                       boolean startsWithColon = text.startsWith(":") || prefix.startsWith(":");
                       boolean startsWithAt = text.startsWith("@") || prefix.startsWith("@");
                       
                       if (startsWithColon) {
                           String tagName = findCurrentTagName(position);
                           if (tagName != null) {
                               addAttrsForTag(tagName, result);
                           } else {
                               addAllElementPlusAttrs(result);
                           }
                           return;
                       }
                       
                       if (startsWithAt) {
                           String tagName = findCurrentTagName(position);
                           if (tagName != null) {
                               addEventsForTag(tagName, result);
                           } else {
                               addAllElementPlusEvents(result);
                           }
                           return;
                       }
                       
                       String tagName = findCurrentTagName(position);
                       if (tagName != null && !prefix.startsWith("el-")) {
                           addPlainAttrsForTag(tagName, prefix, result);
                           return;
                       }
                       
                       if (prefix.startsWith("el-") || prefix.isEmpty()) {
                           addComponentCompletions(result, prefix);
                       }
                   }
               });
    }

    private String findCurrentTagName(PsiElement element) {
        PsiElement file = element.getContainingFile();
        if (file == null) return null;
        
        String fileText = file.getText();
        int cursorOffset = element.getTextRange().getStartOffset();
        
        if (cursorOffset > fileText.length()) {
            cursorOffset = fileText.length();
        }
        
        String beforeCursor = fileText.substring(0, cursorOffset);
        
        Matcher matcher = EL_TAG_PATTERN.matcher(beforeCursor);
        String lastTag = null;
        
        while (matcher.find()) {
            lastTag = matcher.group(1);
        }
        
        return lastTag;
    }

    private void addAttrsForTag(String tagName, CompletionResultSet result) {
        ElementPlusComponents.ComponentInfo component = ElementPlusComponents.COMPONENTS.get(tagName);
        
        if (component != null && component.attrs != null) {
            for (ElementPlusComponents.ComponentAttribute attr : component.attrs) {
                LookupElementBuilder builder = LookupElementBuilder.create(":" + attr.name)
                        .withTypeText(tagName + " prop", true)
                        .withInsertHandler((context, item) -> {
                            context.getDocument().insertString(context.getSelectionEndOffset(), "=\"\"");
                            context.getEditor().getCaretModel().moveToOffset(context.getSelectionEndOffset() - 1);
                        });
                
                result.addElement(builder);
            }
        }
    }

    private void addPlainAttrsForTag(String tagName, String prefix, CompletionResultSet result) {
        ElementPlusComponents.ComponentInfo component = ElementPlusComponents.COMPONENTS.get(tagName);
        
        if (component != null && component.attrs != null) {
            for (ElementPlusComponents.ComponentAttribute attr : component.attrs) {
                if (prefix.isEmpty() || attr.name.toLowerCase().startsWith(prefix.toLowerCase())) {
                    LookupElementBuilder builder = LookupElementBuilder.create(attr.name)
                            .withTypeText(tagName + " prop", true)
                            .withInsertHandler((context, item) -> {
                                context.getDocument().insertString(context.getSelectionEndOffset(), "=\"\"");
                                context.getEditor().getCaretModel().moveToOffset(context.getSelectionEndOffset() - 1);
                            });
                    
                    result.addElement(builder);
                }
            }
        }
        
        String[] commonAttrs = {"class", "style", "v-if", "v-show", "v-for", "key", "ref", "slot", "slot-scope"};
        for (String attr : commonAttrs) {
            if (prefix.isEmpty() || attr.toLowerCase().startsWith(prefix.toLowerCase())) {
                LookupElementBuilder builder = LookupElementBuilder.create(attr)
                        .withTypeText("common", true);
                result.addElement(builder);
            }
        }
    }

    private void addEventsForTag(String tagName, CompletionResultSet result) {
        ElementPlusComponents.ComponentInfo component = ElementPlusComponents.COMPONENTS.get(tagName);
        
        if (component != null && component.events != null) {
            for (ElementPlusComponents.ComponentEvent event : component.events) {
                LookupElementBuilder builder = LookupElementBuilder.create("@" + event.name)
                        .withTypeText(tagName + " event", true)
                        .withInsertHandler((context, item) -> {
                            context.getDocument().insertString(context.getSelectionEndOffset(), "=\"\"");
                            context.getEditor().getCaretModel().moveToOffset(context.getSelectionEndOffset() - 1);
                        });
                
                result.addElement(builder);
            }
        }
    }

    private void addAllElementPlusAttrs(CompletionResultSet result) {
        Set<String> added = new HashSet<>();
        
        for (Map.Entry<String, ElementPlusComponents.ComponentInfo> entry : ElementPlusComponents.COMPONENTS.entrySet()) {
            ElementPlusComponents.ComponentInfo component = entry.getValue();
            String tagName = entry.getKey();
            
            if (component.attrs != null) {
                for (ElementPlusComponents.ComponentAttribute attr : component.attrs) {
                    String fullAttr = ":" + attr.name;
                    if (!added.contains(fullAttr)) {
                        added.add(fullAttr);
                        
                        LookupElementBuilder builder = LookupElementBuilder.create(fullAttr)
                                .withTypeText(tagName + " prop", true)
                                .withInsertHandler((context, item) -> {
                                    context.getDocument().insertString(context.getSelectionEndOffset(), "=\"\"");
                                    context.getEditor().getCaretModel().moveToOffset(context.getSelectionEndOffset() - 1);
                                });
                        
                        result.addElement(builder);
                    }
                }
            }
        }
    }

    private void addAllElementPlusEvents(CompletionResultSet result) {
        Set<String> added = new HashSet<>();
        
        for (Map.Entry<String, ElementPlusComponents.ComponentInfo> entry : ElementPlusComponents.COMPONENTS.entrySet()) {
            ElementPlusComponents.ComponentInfo component = entry.getValue();
            String tagName = entry.getKey();
            
            if (component.events != null) {
                for (ElementPlusComponents.ComponentEvent event : component.events) {
                    String fullEvent = "@" + event.name;
                    if (!added.contains(fullEvent)) {
                        added.add(fullEvent);
                        
                        LookupElementBuilder builder = LookupElementBuilder.create(fullEvent)
                                .withTypeText(tagName + " event", true)
                                .withInsertHandler((context, item) -> {
                                    context.getDocument().insertString(context.getSelectionEndOffset(), "=\"\"");
                                    context.getEditor().getCaretModel().moveToOffset(context.getSelectionEndOffset() - 1);
                                });
                        
                        result.addElement(builder);
                    }
                }
            }
        }
    }

    private void addComponentCompletions(CompletionResultSet result, String prefix) {
        Map<String, ElementPlusComponents.ComponentInfo> components = ElementPlusComponents.COMPONENTS;
        
        for (Map.Entry<String, ElementPlusComponents.ComponentInfo> entry : components.entrySet()) {
            ElementPlusComponents.ComponentInfo info = entry.getValue();
            
            if (prefix.isEmpty() || info.tag.toLowerCase().startsWith(prefix.toLowerCase())) {
                LookupElementBuilder builder = LookupElementBuilder.create(info.tag)
                        .withTypeText(info.name, true);
                result.addElement(builder);
            }
        }
    }
}