package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class SourceTag extends EmptyTag<SourceTag>
    implements IMedia<SourceTag>, ISizes<SourceTag>, ISrc<SourceTag>, ISrcset<SourceTag>, IType<SourceTag> {
    public SourceTag() {
        super("source");
    }
}
