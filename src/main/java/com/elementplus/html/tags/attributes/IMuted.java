package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IMuted<T extends Tag<T>> extends IInstance<T> {
    default T isMuted() {
        self().attr("muted");
        return self();
    }

    default T withCondMuted(final boolean enable) {
        if (enable) {
            self().attr("muted");
        }
        return self();
    }
}
