package com.elementplus.html.tags.attributes;

import com.elementplus.html.tags.IInstance;
import com.elementplus.html.tags.Tag;

public interface IDownload<T extends Tag<T>> extends IInstance<T> {
    default T isDownload() {
        self().attr("download");
        return self();
    }

    default T withCondDownload(final boolean enable) {
        if (enable) {
            self().attr("download");
        }
        return self();
    }
}
