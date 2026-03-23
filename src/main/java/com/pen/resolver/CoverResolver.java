package com.pen.resolver;

import com.pen.cover.*;

public class CoverResolver {

    public Cover resolve(String type) {

        switch (type.toLowerCase()) {
            case "cap":
                return new CapCover();
            case "click":
                return new ClickCover();
            case "roll":
                return new RollCover();
            default:
                throw new IllegalArgumentException("Unknown cover type");
        }
    }
}
