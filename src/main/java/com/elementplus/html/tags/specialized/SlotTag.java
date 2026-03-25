package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IName;

public final class SlotTag extends ContainerTag<SlotTag>
    implements IName<SlotTag> {
    public SlotTag() {
        super("slot");
    }
}
