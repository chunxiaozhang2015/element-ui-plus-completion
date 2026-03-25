package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.IHref;
import com.elementplus.html.tags.attributes.ITarget;

public final class BaseTag extends EmptyTag<BaseTag>
    implements IHref<BaseTag>, ITarget<BaseTag> {
    public BaseTag() {
        super("base");
    }
}
