package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class LinkTag extends EmptyTag<LinkTag>
    implements IHref<LinkTag>, IHreflang<LinkTag>, IMedia<LinkTag>, IOnload<LinkTag>, IRel<LinkTag>, ISizes<LinkTag>, IType<LinkTag> {
    public LinkTag() {
        super("link");
    }
}
