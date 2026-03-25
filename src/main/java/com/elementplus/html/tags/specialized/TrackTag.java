package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class TrackTag extends EmptyTag<TrackTag>
    implements IDefault<TrackTag>, IKind<TrackTag>, ILabel<TrackTag>, IOncuechange<TrackTag>, ISrc<TrackTag>, ISrclang<TrackTag> {
    public TrackTag() {
        super("track");
    }
}
