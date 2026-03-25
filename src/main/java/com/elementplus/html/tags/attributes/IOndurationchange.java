package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOndurationchange<T extends Tag<T>> extends IInstance<T> {
    default T withOndurationchange(final String ondurationchange_) {
        return self().attr("ondurationchange", ondurationchange_);
    }

    default T withCondOndurationchange(final boolean enable, final String ondurationchange_) {
        if (enable) {
            self().attr("ondurationchange", ondurationchange_);
        }
        return self();
    }
}
