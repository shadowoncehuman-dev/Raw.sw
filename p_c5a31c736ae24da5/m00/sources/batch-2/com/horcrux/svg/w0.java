package com.horcrux.svg;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w0 implements Runnable {
    public final /* synthetic */ int A;
    public final /* synthetic */ int x;
    public final /* synthetic */ ReadableMap y;
    public final /* synthetic */ Callback z;

    public w0(int i, ReadableMap readableMap, Callback callback, int i2) {
        this.x = i;
        this.y = readableMap;
        this.z = callback;
        this.A = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(i);
        if (svgViewByTag == null) {
            SvgViewManager.runWhenViewIsAvailable(i, new v0(0, this));
            return;
        }
        if (svgViewByTag.notRendered()) {
            svgViewByTag.setToDataUrlTask(new v0(1, this));
            return;
        }
        ReadableMap readableMap = this.y;
        Callback callback = this.z;
        if (readableMap != null) {
            callback.invoke(new Object[]{svgViewByTag.toDataURL(readableMap.getInt("width"), readableMap.getInt("height"))});
        } else {
            callback.invoke(new Object[]{svgViewByTag.toDataURL()});
        }
    }
}
