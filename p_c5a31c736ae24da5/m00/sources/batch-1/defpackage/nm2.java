package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class nm2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public nm2(mm2 mm2Var) {
        mm2Var.getClass();
        this.a = mm2Var.d;
        this.b = mm2Var.h;
        this.c = mm2Var.I;
        this.d = mm2Var.D;
    }

    public void a(WritableMap writableMap) {
        writableMap.getClass();
        writableMap.putInt("numberOfPointers", this.d);
        writableMap.putInt("pointerType", this.c);
    }
}
