package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IForm<T extends Tag<T>> extends IInstance<T> {
    default T withForm(final String form_) {
        return self().attr("form", form_);
    }

    default T withCondForm(final boolean enable, final String form_) {
        if (enable) {
            self().attr("form", form_);
        }
        return self();
    }
}
