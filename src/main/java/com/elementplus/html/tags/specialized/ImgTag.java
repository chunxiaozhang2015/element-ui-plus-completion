package com.elementplus.html.tags.specialized;

import com.elementplus.html.tags.EmptyTag;
import com.elementplus.html.tags.attributes.*;

public final class ImgTag extends EmptyTag<ImgTag>
    implements IAlt<ImgTag>, IHeight<ImgTag>, IIsmap<ImgTag>, IOnabort<ImgTag>, IOnerror<ImgTag>, IOnload<ImgTag>, ISizes<ImgTag>, ISrc<ImgTag>, ISrcset<ImgTag>, IUsemap<ImgTag>, IWidth<ImgTag> {
    public ImgTag() {
        super("img");
    }
}
