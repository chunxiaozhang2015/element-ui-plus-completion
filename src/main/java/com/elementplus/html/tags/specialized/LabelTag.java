package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IFor;
import com.elementplus.html.tags.attributes.IForm;

public final class LabelTag extends ContainerTag<LabelTag>
    implements IFor<LabelTag>, IForm<LabelTag> {
    public LabelTag() {
        super("label");
    }
}
