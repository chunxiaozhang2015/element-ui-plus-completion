package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.IDisabled;
import com.elementplus.html.tags.attributes.ILabel;
import com.elementplus.html.tags.attributes.ISelected;
import com.elementplus.html.tags.attributes.IValue;

public final class OptionTag extends ContainerTag<OptionTag>
    implements IDisabled<OptionTag>, ILabel<OptionTag>, ISelected<OptionTag>, IValue<OptionTag> {
    public OptionTag() {
        super("option");
    }
}
