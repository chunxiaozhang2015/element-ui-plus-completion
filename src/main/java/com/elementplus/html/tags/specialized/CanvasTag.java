package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IHeight;
import com.elementplus.html.tags.attributes.IWidth;

public final class CanvasTag extends ContainerTag<CanvasTag>
    implements IHeight<CanvasTag>, IWidth<CanvasTag> {
    public CanvasTag() {
        super("canvas");
    }
}
