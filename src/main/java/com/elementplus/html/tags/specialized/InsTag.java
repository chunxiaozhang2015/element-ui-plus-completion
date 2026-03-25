package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.ICite;
import com.elementplus.html.tags.attributes.IDatetime;

public final class InsTag extends ContainerTag<InsTag>
    implements ICite<InsTag>, IDatetime<InsTag> {
    public InsTag() {
        super("ins");
    }
}
