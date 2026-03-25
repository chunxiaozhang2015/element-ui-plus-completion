package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class ATag extends ContainerTag<ATag>
    implements IDownload<ATag>, IHref<ATag>, IHreflang<ATag>, IMedia<ATag>, IRel<ATag>, ITarget<ATag>, IType<ATag> {
    public ATag() {
        super("a");
    }
}
