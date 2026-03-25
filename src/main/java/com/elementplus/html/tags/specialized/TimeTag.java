package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IDatetime;

public final class TimeTag extends ContainerTag<TimeTag>
    implements IDatetime<TimeTag> {
    public TimeTag() {
        super("time");
    }
}
