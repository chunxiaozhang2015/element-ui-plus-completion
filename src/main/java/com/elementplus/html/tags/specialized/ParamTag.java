package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.IName;
import com.elementplus.html.tags.attributes.IValue;

public final class ParamTag extends EmptyTag<ParamTag>
    implements IName<ParamTag>, IValue<ParamTag> {
    public ParamTag() {
        super("param");
    }
}
