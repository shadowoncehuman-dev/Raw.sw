package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zj5 extends ku1 {
    public static final d95 e = new d95(7);
    public WritableMap a;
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
        return this.a;
    }

    public final String getEventName() {
        int i = this.c;
        if (!(i == 5 || i == 6)) {
            return "onGestureHandlerEvent";
        }
        su1 su1Var = this.d;
        if (su1Var != null) {
            return su1Var == su1.y ? "onGestureHandlerReanimatedTouchEvent" : "onGestureHandlerTouchEvent";
        }
        t73.J("eventHandlerType");
        throw null;
    }

    public final void onDispose() {
        this.a = null;
        e.c(this);
    }
}
