package defpackage;

import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o30 extends pq0 {
    public final /* synthetic */ int b = 1;

    public o30(double d) {
        super(Double.valueOf(d));
    }

    public final vn3 a(nf4 nf4Var) {
        switch (this.b) {
            case 0:
                nf4Var.getClass();
                gn3 gn3VarG = nf4Var.g();
                gn3VarG.getClass();
                return gn3VarG.t(db5.C);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                nf4Var.getClass();
                gn3 gn3VarG2 = nf4Var.g();
                gn3VarG2.getClass();
                return gn3VarG2.t(db5.J);
            default:
                nf4Var.getClass();
                gn3 gn3VarG3 = nf4Var.g();
                gn3VarG3.getClass();
                return gn3VarG3.t(db5.H);
        }
    }

    public String toString() {
        int i = this.b;
        Object obj = ((pq0) this).a;
        switch (i) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                return ((Number) obj).doubleValue() + ".toDouble()";
            case 2:
                return ((Number) obj).floatValue() + ".toFloat()";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ o30(Object obj) {
        super(obj);
    }

    public o30(float f) {
        super(Float.valueOf(f));
    }
}
