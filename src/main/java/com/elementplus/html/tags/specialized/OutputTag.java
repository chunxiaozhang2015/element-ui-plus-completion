package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IFor;
import com.elementplus.html.tags.attributes.IForm;
import com.elementplus.html.tags.attributes.IName;

public final class OutputTag extends ContainerTag<OutputTag>
    implements IFor<OutputTag>, IForm<OutputTag>, IName<OutputTag> {
    public OutputTag() {
        super("output");
    }
}
