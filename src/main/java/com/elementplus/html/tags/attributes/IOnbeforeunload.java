package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnbeforeunload<T extends Tag<T>> extends IInstance<T> {
    default T withOnbeforeunload(final String onbeforeunload_) {
        return self().attr("onbeforeunload", onbeforeunload_);
    }

    default T withCondOnbeforeunload(final boolean enable, final String onbeforeunload_) {
        if (enable) {
            self().attr("onbeforeunload", onbeforeunload_);
        }
        return self();
    }
}
