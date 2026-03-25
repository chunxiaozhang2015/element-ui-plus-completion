package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IName;

public final class MapTag extends ContainerTag<MapTag>
    implements IName<MapTag> {
    public MapTag() {
        super("map");
    }
}
