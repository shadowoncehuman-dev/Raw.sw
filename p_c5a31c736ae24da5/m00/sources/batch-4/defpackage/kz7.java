package defpackage;

import android.graphics.Rect;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kz7 extends ku1 {
    public final iz7 a;
    public final boolean b;
    public final WritableMap c;
    public final WritableMap d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kz7(int i, int i2, iz7 iz7Var, Rect rect, Rect rect2, boolean z) {
        super(i, i2);
        rect.getClass();
        rect2.getClass();
        this.a = iz7Var;
        this.b = z;
        this.c = q23.a(rect);
        this.d = q23.a(rect2);
    }

    public final boolean experimental_isSynchronous() {
        return this.b;
    }

    public final WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("mode", this.a.x);
        writableMapCreateMap.putMap("targetRect", this.c);
        writableMapCreateMap.putMap("thresholdRect", this.d);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        return "modeChange";
    }
}
