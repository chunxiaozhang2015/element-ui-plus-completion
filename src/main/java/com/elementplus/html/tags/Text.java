package com.elementplus.html.tags;

import com.elementplus.html.Config;
import com.elementplus.html.rendering.FlatHtml;
import com.elementplus.html.rendering.HtmlBuilder;

import java.io.IOException;

public class Text extends DomContent {

    private final String text;

    public Text(String text) {
        this.text = text;
    }

    @Override
    public <T extends Appendable> T render(HtmlBuilder<T> builder, Object model) throws IOException {
        builder.appendEscapedText(String.valueOf(text));
        return builder.output();
    }

    @Override
    @Deprecated
    public void renderModel(Appendable writer, Object model) throws IOException {
        HtmlBuilder<?> builder = (writer instanceof HtmlBuilder)
            ? (HtmlBuilder<?>) writer
            : FlatHtml.into(writer, Config.global());

        render(builder, model);
    }

}
