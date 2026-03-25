package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IColspan;
import com.elementplus.html.tags.attributes.IHeaders;
import com.elementplus.html.tags.attributes.IRowspan;

public final class TdTag extends ContainerTag<TdTag>
    implements IColspan<TdTag>, IHeaders<TdTag>, IRowspan<TdTag> {
    public TdTag() {
        super("td");
    }
}
