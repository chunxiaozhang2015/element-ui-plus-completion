package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class IframeTag extends ContainerTag<IframeTag>
    implements IHeight<IframeTag>, IName<IframeTag>, IOnload<IframeTag>, ISandbox<IframeTag>, ISrc<IframeTag>, ISrcdoc<IframeTag>, IWidth<IframeTag> {
    public IframeTag() {
        super("iframe");
    }
}
