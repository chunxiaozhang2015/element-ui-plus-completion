package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IValue;

public final class LiTag extends ContainerTag<LiTag>
    implements IValue<LiTag> {
    public LiTag() {
        super("li");
    }
}
