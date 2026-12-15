package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vu3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ fv3 y;

    public /* synthetic */ vu3(fv3 fv3Var, int i) {
        this.x = i;
        this.y = fv3Var;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        fv3 fv3Var = this.y;
        switch (i) {
            case 0:
                double dDoubleValue = ((Double) obj).doubleValue();
                cj2 cj2Var = ((hz6) fv3Var.h.x).J;
                if (cj2Var != null) {
                    cj2Var.t(new kp7(dDoubleValue));
                    return Unit.INSTANCE;
                }
                t73.J("procedureContext");
                throw null;
            default:
                fv6 fv6Var = fv3Var.h;
                sn7 sn7Var = (sn7) obj;
                sn7Var.getClass();
                tn7 tn7Var = sn7Var.c;
                ko8 ko8Var = tn7Var != null ? tn7Var.d : null;
                if (ko8Var != null) {
                    if (ko8Var instanceof qn7) {
                        fv3Var.n = true;
                        fv6Var.c(new xu3(((qn7) ko8Var).z));
                        return new ku3(false);
                    }
                    if (!(ko8Var instanceof pn7)) {
                        c82.b();
                        return null;
                    }
                    fv3Var.n = true;
                    fv6Var.c(new wu3());
                    return new ku3(false);
                }
                un7 un7Var = sn7Var.b;
                mn7 mn7Var = un7Var != null ? un7Var.d : null;
                if (mn7Var == null) {
                    fv3Var.n = true;
                    fv6Var.c(new wu3());
                    return new ku3(false);
                }
                zu4 zu4Var = fv3Var.f;
                rn7 rn7VarD = mn7Var.d();
                n41 n41Var = fv3Var.p;
                rn7 rn7Var = n41Var != null ? n41Var.i : null;
                q46 q46Var = sn7Var.a;
                if (!zu4Var.m(rn7VarD, rn7Var, q46Var != null ? q46Var.a() : null)) {
                    fv3Var.n = true;
                    fv6Var.c(new wu3());
                    return new ku3(false);
                }
                fv3Var.n = false;
                hz6 hz6Var = (hz6) fv6Var.x;
                hz6Var.N = nt1.y;
                fv6Var.c(new yu3((JSONObject) mn7Var.a().y));
                cj2 cj2Var2 = hz6Var.J;
                if (cj2Var2 != null) {
                    cj2Var2.t(new fp7());
                    return new ku3(true);
                }
                t73.J("procedureContext");
                throw null;
        }
    }
}
