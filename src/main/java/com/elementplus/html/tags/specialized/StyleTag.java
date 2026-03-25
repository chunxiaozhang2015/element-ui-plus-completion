package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IMedia;
import com.elementplus.html.tags.attributes.IOnerror;
import com.elementplus.html.tags.attributes.IOnload;
import com.elementplus.html.tags.attributes.IType;

public final class StyleTag extends ContainerTag<StyleTag>
    implements IMedia<StyleTag>, IOnerror<StyleTag>, IOnload<StyleTag>, IType<StyleTag> {
    public StyleTag() {
        super("style");
    }
}
