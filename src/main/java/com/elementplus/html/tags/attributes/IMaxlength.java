package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IMaxlength<T extends Tag<T>> extends IInstance<T> {
    default T withMaxlength(final String maxlength_) {
        return self().attr("maxlength", maxlength_);
    }

    default T withCondMaxlength(final boolean enable, final String maxlength_) {
        if (enable) {
            self().attr("maxlength", maxlength_);
        }
        return self();
    }
}
