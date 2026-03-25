package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IColspan;
import com.elementplus.html.tags.attributes.IHeaders;
import com.elementplus.html.tags.attributes.IRowspan;
import com.elementplus.html.tags.attributes.IScope;

public final class ThTag extends ContainerTag<ThTag>
    implements IColspan<ThTag>, IHeaders<ThTag>, IRowspan<ThTag>, IScope<ThTag> {
    public ThTag() {
        super("th");
    }
}
