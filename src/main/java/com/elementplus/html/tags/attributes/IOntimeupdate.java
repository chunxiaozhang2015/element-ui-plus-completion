package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOntimeupdate<T extends Tag<T>> extends IInstance<T> {
    default T withOntimeupdate(final String ontimeupdate_) {
        return self().attr("ontimeupdate", ontimeupdate_);
    }

    default T withCondOntimeupdate(final boolean enable, final String ontimeupdate_) {
        if (enable) {
            self().attr("ontimeupdate", ontimeupdate_);
        }
        return self();
    }
}
