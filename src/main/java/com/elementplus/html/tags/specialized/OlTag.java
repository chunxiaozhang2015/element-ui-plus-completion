package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IReversed;
import com.elementplus.html.tags.attributes.IStart;

public final class OlTag extends ContainerTag<OlTag>
    implements IReversed<OlTag>, IStart<OlTag> {
    public OlTag() {
        super("ol");
    }
}
