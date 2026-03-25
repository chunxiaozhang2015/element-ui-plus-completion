package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class EmbedTag extends EmptyTag<EmbedTag>
    implements IHeight<EmbedTag>, IOnabort<EmbedTag>, IOncanplay<EmbedTag>, IOnerror<EmbedTag>, ISrc<EmbedTag>, IType<EmbedTag>, IWidth<EmbedTag> {
    public EmbedTag() {
        super("embed");
    }
}
