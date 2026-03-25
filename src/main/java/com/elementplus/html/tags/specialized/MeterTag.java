package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.ContainerTag;
import com.elementplus.html.tags.attributes.*;

public final class MeterTag extends ContainerTag<MeterTag>
    implements IForm<MeterTag>, IHigh<MeterTag>, ILow<MeterTag>, IMax<MeterTag>, IMin<MeterTag>, IOptimum<MeterTag>, IValue<MeterTag> {
    public MeterTag() {
        super("meter");
    }
}
