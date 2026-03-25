package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IRowspan<T extends Tag<T>> extends IInstance<T> {
    default T withRowspan(final String rowspan_) {
        return self().attr("rowspan", rowspan_);
    }

    default T withCondRowspan(final boolean enable, final String rowspan_) {
        if (enable) {
            self().attr("rowspan", rowspan_);
        }
        return self();
    }
}
