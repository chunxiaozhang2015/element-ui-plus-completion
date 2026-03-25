package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IMax;
import com.elementplus.html.tags.attributes.IValue;

public final class ProgressTag extends ContainerTag<ProgressTag>
    implements IMax<ProgressTag>, IValue<ProgressTag> {
    public ProgressTag() {
        super("progress");
    }
}
