package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yj4 extends nm2 {
    public final boolean e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;

    public yj4(fl4 fl4Var) {
        super(fl4Var);
        this.e = ((mm2) fl4Var).k;
        this.f = ((mm2) fl4Var).y;
        this.g = ((mm2) fl4Var).z;
        this.h = fl4Var.o();
        this.i = fl4Var.p();
    }

    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putBoolean("pointerInside", this.e);
        writableMap.putDouble("x", ak4.A(this.f));
        writableMap.putDouble("y", ak4.A(this.g));
        writableMap.putDouble("absoluteX", ak4.A(this.h));
        writableMap.putDouble("absoluteY", ak4.A(this.i));
    }
}
