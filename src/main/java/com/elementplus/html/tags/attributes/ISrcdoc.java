package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISrcdoc<T extends Tag<T>> extends IInstance<T> {
    default T withSrcdoc(final String srcdoc_) {
        return self().attr("srcdoc", srcdoc_);
    }

    default T withCondSrcdoc(final boolean enable, final String srcdoc_) {
        if (enable) {
            self().attr("srcdoc", srcdoc_);
        }
        return self();
    }
}
