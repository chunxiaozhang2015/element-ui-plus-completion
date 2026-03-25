package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.ICite;

public final class BlockquoteTag extends ContainerTag<BlockquoteTag>
    implements ICite<BlockquoteTag> {
    public BlockquoteTag() {
        super("blockquote");
    }
}
