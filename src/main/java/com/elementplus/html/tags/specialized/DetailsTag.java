package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IOntoggle;
import com.elementplus.html.tags.attributes.IOpen;

public final class DetailsTag extends ContainerTag<DetailsTag>
    implements IOntoggle<DetailsTag>, IOpen<DetailsTag> {
    public DetailsTag() {
        super("details");
    }
}
