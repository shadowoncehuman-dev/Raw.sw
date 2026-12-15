package defpackage;

import com.facebook.react.bridge.WritableMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wt2 extends nm2 {
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final e27 i;

    public wt2(vt2 vt2Var) {
        super(vt2Var);
        this.e = ((mm2) vt2Var).y;
        this.f = ((mm2) vt2Var).z;
        this.g = vt2Var.o();
        this.h = vt2Var.p();
        this.i = vt2Var.U;
    }

    public final void a(WritableMap writableMap) {
        writableMap.getClass();
        super.a(writableMap);
        writableMap.putDouble("x", ak4.A(this.e));
        writableMap.putDouble("y", ak4.A(this.f));
        writableMap.putDouble("absoluteX", ak4.A(this.g));
        writableMap.putDouble("absoluteY", ak4.A(this.h));
        e27 e27Var = this.i;
        if (e27Var.e == -1.0d) {
            return;
        }
        writableMap.putMap("stylusData", e27Var.a());
    }
}
