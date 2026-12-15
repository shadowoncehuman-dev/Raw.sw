package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ut1 implements ja4 {
    public final String b;

    public ut1(vt1 vt1Var, String... strArr) {
        String str = vt1Var.x;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
        this.b = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public Set b() {
        return ir1.x;
    }

    public Collection c(pe1 pe1Var, Function1 function1) {
        pe1Var.getClass();
        return dr1.x;
    }

    public Set d() {
        return ir1.x;
    }

    public li0 e(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        qo4Var.getClass();
        return new ct1(vi4.g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{vi4Var}, 1))));
    }

    public Set g() {
        return ir1.x;
    }

    @Override // 
    /* JADX INFO: renamed from: h, reason: from bridge method before code generation */
    public Set a(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        ct1 ct1Var = au1.c;
        ct1Var.getClass();
        ft1 ft1Var = new ft1(ct1Var, null, pr2.y, vi4.g("<Error function>"), 1, dt6.l);
        xt1 xt1VarC = au1.c(zt1.B, new String[0]);
        ze4 ze4Var = ze4.A;
        bf1 bf1Var = cf1.e;
        dr1 dr1Var = dr1.x;
        ft1Var.w1(null, null, dr1Var, dr1Var, dr1Var, xt1VarC, ze4Var, bf1Var);
        return ml6.O(ft1Var);
    }

    @Override // 
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public Set f(vi4 vi4Var, qo4 qo4Var) {
        vi4Var.getClass();
        return au1.f;
    }

    public String toString() {
        return d37.k(new StringBuilder("ErrorScope{"), this.b, '}');
    }
}
