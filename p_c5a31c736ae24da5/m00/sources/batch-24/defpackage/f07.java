package defpackage;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f07 extends ka4 {
    public static final /* synthetic */ wj3[] f;
    public final nf1 b;
    public final boolean c;
    public final gw3 d;
    public final gw3 e;

    static {
        vd5 vd5Var = new vd5(f07.class, "functions", "getFunctions()Ljava/util/List;", 0);
        jz5 jz5Var = iz5.a;
        f = new wj3[]{jz5Var.f(vd5Var), dr0.d(f07.class, "properties", "getProperties()Ljava/util/List;", 0, jz5Var)};
    }

    public f07(iw3 iw3Var, nf1 nf1Var, boolean z) {
        iw3Var.getClass();
        this.b = nf1Var;
        this.c = z;
        this.d = new gw3(iw3Var, new e07(this, 0));
        this.e = new gw3(iw3Var, new e07(this, 1));
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Collection a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        List list = (List) qj8.n(this.d, f[0]);
        yr6 yr6Var = new yr6();
        for (Object obj : list) {
            if (t73.d(((wp6) obj).getName(), vi4Var)) {
                yr6Var.add(obj);
            }
        }
        return yr6Var;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        wj3[] wj3VarArr = f;
        return gl0.N0((List) qj8.n(this.d, wj3VarArr[0]), (List) qj8.n(this.e, wj3VarArr[1]));
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return null;
    }

    @Override // defpackage.ka4, defpackage.ja4
    public final Collection f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        List list = (List) qj8.n(this.e, f[1]);
        yr6 yr6Var = new yr6();
        for (Object obj : list) {
            if (t73.d(((rd5) obj).getName(), vi4Var)) {
                yr6Var.add(obj);
            }
        }
        return yr6Var;
    }
}
