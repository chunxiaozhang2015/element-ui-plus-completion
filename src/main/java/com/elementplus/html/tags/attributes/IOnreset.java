package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IOnreset<T extends Tag<T>> extends IInstance<T> {
    default T withOnreset(final String onreset_) {
        return self().attr("onreset", onreset_);
    }

    default T withCondOnreset(final boolean enable, final String onreset_) {
        if (enable) {
            self().attr("onreset", onreset_);
        }
        return self();
    }
}
