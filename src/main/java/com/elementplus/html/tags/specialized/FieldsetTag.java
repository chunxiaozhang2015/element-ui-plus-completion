package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IDisabled;
import com.elementplus.html.tags.attributes.IForm;
import com.elementplus.html.tags.attributes.IName;

public final class FieldsetTag extends ContainerTag<FieldsetTag>
    implements IDisabled<FieldsetTag>, IForm<FieldsetTag>, IName<FieldsetTag> {
    public FieldsetTag() {
        super("fieldset");
    }
}
