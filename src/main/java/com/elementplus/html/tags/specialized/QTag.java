package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.ICite;

public final class QTag extends ContainerTag<QTag>
    implements ICite<QTag> {
    public QTag() {
        super("q");
    }
}
