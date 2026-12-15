package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yj5 extends ku1 {
    public static final d95 f = new d95(7);
    public nm2 a;
    public int b;
    public int c;
    public int d;
    public su1 e;

    public final boolean canCoalesce() {
        return false;
    }

    public final short getCoalescingKey() {
        return (short) 0;
    }

    public final WritableMap getEventData() {
        int i = this.d;
        boolean z = i == 5 || i == 6;
        nm2 nm2Var = this.a;
        if (!z) {
            nm2Var.getClass();
            return un2.j(nm2Var, this.b, this.c);
        }
        nm2Var.getClass();
        int i2 = this.b;
        int i3 = this.c;
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        nm2Var.a(writableMapCreateMap2);
        writableMapCreateMap.putMap("handlerData", writableMapCreateMap2);
        writableMapCreateMap.putInt("handlerTag", nm2Var.a);
        writableMapCreateMap.putInt("state", i2);
        writableMapCreateMap.putInt("oldState", i3);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        int i = this.d;
        if (!(i == 5 || i == 6)) {
            return "onGestureHandlerStateChange";
        }
        su1 su1Var = this.e;
        if (su1Var != null) {
            return su1Var == su1.y ? "onGestureHandlerReanimatedStateChange" : "onGestureHandlerStateChange";
        }
        t73.J("eventHandlerType");
        throw null;
    }

    public final void onDispose() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        f.c(this);
    }
}
