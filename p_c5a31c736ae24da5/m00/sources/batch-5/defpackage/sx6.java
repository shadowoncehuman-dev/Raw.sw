package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class sx6 implements Function1 {
    public final /* synthetic */ ip6 A;
    public final /* synthetic */ List B;
    public final /* synthetic */ wx5 C;
    public final /* synthetic */ vx5 D;
    public final /* synthetic */ int x;
    public final /* synthetic */ kx6 y;
    public final /* synthetic */ lx6[] z;

    public /* synthetic */ sx6(int i, kx6 kx6Var, lx6[] lx6VarArr, ip6 ip6Var, List list, wx5 wx5Var, vx5 vx5Var) {
        this.x = i;
        this.y = kx6Var;
        this.z = lx6VarArr;
        this.A = ip6Var;
        this.B = list;
        this.C = wx5Var;
        this.D = vx5Var;
    }

    public final Object invoke(Object obj) {
        ex6 ex6Var = (ex6) obj;
        ex6Var.getClass();
        jx6 jx6Var = this.y.b;
        ip6.g(this.z, this.A, this.B, this.C, this.D, this.x, new jx6(jx6Var.a, jx6Var.b, jx6Var.c, jx6Var.d, jx6Var.e, jx6Var.f, jx6Var.g, ex6Var, jx6Var.i, jx6Var.j, jx6Var.k, jx6Var.l, jx6Var.m, jx6Var.n));
        return Unit.INSTANCE;
    }
}
