package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class FormTag extends ContainerTag<FormTag>
    implements IAction<FormTag>, IAutocomplete<FormTag>, IEnctype<FormTag>, IMethod<FormTag>, IName<FormTag>, INovalidate<FormTag>, IOnreset<FormTag>, IOnsubmit<FormTag>, IRel<FormTag>, ITarget<FormTag> {
    public FormTag() {
        super("form");
    }
}
