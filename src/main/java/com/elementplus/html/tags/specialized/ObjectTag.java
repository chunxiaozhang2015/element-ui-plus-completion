package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class ObjectTag extends ContainerTag<ObjectTag>
    implements IData<ObjectTag>, IForm<ObjectTag>, IHeight<ObjectTag>, IName<ObjectTag>, IOnabort<ObjectTag>, IOncanplay<ObjectTag>, IOnerror<ObjectTag>, IType<ObjectTag>, IUsemap<ObjectTag>, IWidth<ObjectTag> {
    public ObjectTag() {
        super("object");
    }
}
