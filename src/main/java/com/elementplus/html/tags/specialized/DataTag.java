package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IValue;

public final class DataTag extends ContainerTag<DataTag>
    implements IValue<DataTag> {
    public DataTag() {
        super("data");
    }
}
