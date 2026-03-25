package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IType;

public final class MenuTag extends ContainerTag<MenuTag>
    implements IType<MenuTag> {
    public MenuTag() {
        super("menu");
    }
}
