package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fy3 extends nm2 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final int i;

    public fy3(ey3 ey3Var) {
        super(ey3Var);
        this.e = ((mm2) ey3Var).y;
        this.f = ((mm2) ey3Var).z;
        this.g = ey3Var.o();
        this.h = ey3Var.p();
        this.i = (int) (ey3Var.Y - ey3Var.X);
    }

    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", ak4.A(this.e));
        writableMap.putDouble("y", ak4.A(this.f));
        writableMap.putDouble("absoluteX", ak4.A(this.g));
        writableMap.putDouble("absoluteY", ak4.A(this.h));
        writableMap.putInt("duration", this.i);
    }
}
