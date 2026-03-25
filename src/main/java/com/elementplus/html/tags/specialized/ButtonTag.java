package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class ButtonTag extends ContainerTag<ButtonTag>
    implements IAutofocus<ButtonTag>, IDisabled<ButtonTag>, IForm<ButtonTag>, IFormaction<ButtonTag>, IName<ButtonTag>, IType<ButtonTag>, IValue<ButtonTag> {
    public ButtonTag() {
        super("button");
    }
}
