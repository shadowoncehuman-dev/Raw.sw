package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e05 extends nm2 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final e27 m;

    public e05(d05 d05Var) {
        super(d05Var);
        this.e = ((mm2) d05Var).y;
        this.f = ((mm2) d05Var).z;
        this.g = d05Var.o();
        this.h = d05Var.p();
        this.i = (d05Var.p0 - d05Var.l0) + d05Var.n0;
        this.j = (d05Var.q0 - d05Var.m0) + d05Var.o0;
        this.k = d05Var.S;
        this.l = d05Var.T;
        this.m = d05Var.w0;
    }

    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", ak4.A(this.e));
        writableMap.putDouble("y", ak4.A(this.f));
        writableMap.putDouble("absoluteX", ak4.A(this.g));
        writableMap.putDouble("absoluteY", ak4.A(this.h));
        writableMap.putDouble("translationX", ak4.A(this.i));
        writableMap.putDouble("translationY", ak4.A(this.j));
        writableMap.putDouble("velocityX", ak4.A(this.k));
        writableMap.putDouble("velocityY", ak4.A(this.l));
        e27 e27Var = this.m;
        if (e27Var.e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", e27Var.a());
    }
}
