package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class AreaTag extends EmptyTag<AreaTag>
    implements IAlt<AreaTag>, ICoords<AreaTag>, IDownload<AreaTag>, IHref<AreaTag>, IHreflang<AreaTag>, IMedia<AreaTag>, IRel<AreaTag>, IShape<AreaTag>, ITarget<AreaTag> {
    public AreaTag() {
        super("area");
    }
}
