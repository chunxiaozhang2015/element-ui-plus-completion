package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IDisabled;
import com.elementplus.html.tags.attributes.ILabel;

public final class OptgroupTag extends ContainerTag<OptgroupTag>
    implements IDisabled<OptgroupTag>, ILabel<OptgroupTag> {
    public OptgroupTag() {
        super("optgroup");
    }
}
