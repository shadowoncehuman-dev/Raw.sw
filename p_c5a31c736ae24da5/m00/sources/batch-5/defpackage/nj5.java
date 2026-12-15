package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nj5 extends ku1 {
    public static final d95 e = new d95(7);
    public nm2 a;
    public short b;
    public int c;
    public su1 d;

    public final boolean canCoalesce() {
        int i = this.c;
        return !(i == 5 || i == 6);
    }

    public final short getCoalescingKey() {
        return this.b;
    }

    public final WritableMap getEventData() {
        int i = this.c;
        boolean z = i == 5 || i == 6;
        nm2 nm2Var = this.a;
        if (!z) {
            nm2Var.getClass();
            return sn2.g(nm2Var);
        }
        nm2Var.getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        nm2Var.a(writableMapCreateMap2);
        writableMapCreateMap.putMap("handlerData", writableMapCreateMap2);
        writableMapCreateMap.putInt("handlerTag", nm2Var.a);
        writableMapCreateMap.putInt("state", nm2Var.b);
        return writableMapCreateMap;
    }

    public final String getEventName() {
        int i = this.c;
        boolean z = i == 5 || i == 6;
        su1 su1Var = this.d;
        su1 su1Var2 = su1.z;
        if (!z) {
            if (su1Var != null) {
                return su1Var == su1Var2 ? "topGestureHandlerEvent" : "onGestureHandlerEvent";
            }
            t73.J("eventHandlerType");
            throw null;
        }
        if (su1Var == null) {
            t73.J("eventHandlerType");
            throw null;
        }
        if (su1Var == su1Var2) {
            return "topGestureHandlerAnimatedEvent";
        }
        if (su1Var != null) {
            return su1Var == su1.y ? "onGestureHandlerReanimatedEvent" : "onGestureHandlerEvent";
        }
        t73.J("eventHandlerType");
        throw null;
    }

    public final void onDispose() {
        this.a = null;
        e.c(this);
    }
}
