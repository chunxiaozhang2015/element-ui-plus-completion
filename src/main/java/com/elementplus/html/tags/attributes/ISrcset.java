package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface ISrcset<T extends Tag<T>> extends IInstance<T> {
    default T withSrcset(final String srcset_) {
        return self().attr("srcset", srcset_);
    }

    default T withCondSrcset(final boolean enable, final String srcset_) {
        if (enable) {
            self().attr("srcset", srcset_);
        }
        return self();
    }
}
