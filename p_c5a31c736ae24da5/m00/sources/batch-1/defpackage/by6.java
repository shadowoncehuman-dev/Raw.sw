package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class by6 extends dy6 {
    public final boolean b;

    public by6(int i, int i2, boolean z) {
        super("topDismiss", i, i2, "onDismiss");
        this.b = z;
    }

    @Override // defpackage.dy6, defpackage.ku1
    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isNativeDismiss", this.b);
        return writableMapCreateMap;
    }
}
