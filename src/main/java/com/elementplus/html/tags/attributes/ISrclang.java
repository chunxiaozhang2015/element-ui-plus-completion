package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISrclang<T extends Tag<T>> extends IInstance<T> {
    default T withSrclang(final String srclang_) {
        return self().attr("srclang", srclang_);
    }

    default T withCondSrclang(final boolean enable, final String srclang_) {
        if (enable) {
            self().attr("srclang", srclang_);
        }
        return self();
    }
}
