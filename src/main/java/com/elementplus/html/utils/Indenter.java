package com.elementplus.html.utils;

@FunctionalInterface
public interface Indenter {
    String indent(int level, String text);
}
