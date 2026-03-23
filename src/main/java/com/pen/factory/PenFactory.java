package com.pen.factory;

import com.pen.cover.Cover;
import com.pen.model.Pen;
import com.pen.resolver.*;
import com.pen.writable.Writable;

public class PenFactory {

    private WritableResolver writableResolver = new WritableResolver();
    private CoverResolver coverResolver = new CoverResolver();

    public Pen createPen(String penType, String coverType, String color) {

        Writable writable = writableResolver.resolve(penType, color);
        Cover cover = coverResolver.resolve(coverType);

        return new Pen(writable, cover);
    }
}