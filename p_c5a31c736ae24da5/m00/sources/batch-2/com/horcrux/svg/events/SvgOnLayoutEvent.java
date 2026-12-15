package com.horcrux.svg.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class SvgOnLayoutEvent extends ku1 {
    public static final String EVENT_NAME = "topSvgLayout";
    public int height;
    public int width;
    public int x;
    public int y;

    public SvgOnLayoutEvent(int i, int i2, int i3, int i4, int i5, int i6) {
        super(i, i2);
        this.x = i3;
        this.y = i4;
        this.width = i5;
        this.height = i6;
    }

    public short getCoalescingKey() {
        return (short) 0;
    }

    public WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", ak4.A(this.x));
        writableMapCreateMap.putDouble("y", ak4.A(this.y));
        writableMapCreateMap.putDouble("width", ak4.A(this.width));
        writableMapCreateMap.putDouble("height", ak4.A(this.height));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", getViewTag());
        return writableMapCreateMap2;
    }

    public String getEventName() {
        return EVENT_NAME;
    }
}
