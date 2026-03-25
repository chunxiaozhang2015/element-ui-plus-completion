package com.elementplus.html.tags;

public abstract class DomContent implements Renderable {
    @Override
    public String toString() {
        return render();
    }
}
