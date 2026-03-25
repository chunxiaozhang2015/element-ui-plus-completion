package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.ISpan;

public final class ColTag extends EmptyTag<ColTag>
    implements ISpan<ColTag> {
    public ColTag() {
        super("col");
    }
}
