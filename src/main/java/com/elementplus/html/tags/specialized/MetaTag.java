package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.ICharset;
import com.elementplus.html.tags.attributes.IContent;
import com.elementplus.html.tags.attributes.IName;

public final class MetaTag extends EmptyTag<MetaTag>
    implements ICharset<MetaTag>, IContent<MetaTag>, IName<MetaTag> {
    public MetaTag() {
        super("meta");
    }
}
