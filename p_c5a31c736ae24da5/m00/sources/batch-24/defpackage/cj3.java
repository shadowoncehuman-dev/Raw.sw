package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class cj3 extends ei3 {
    public static final /* synthetic */ wj3[] g;
    public final gz5 c;
    public final gz5 d;
    public final Lazy e;
    public final Lazy f;

    static {
        vd5 vd5Var = new vd5(cj3.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0);
        jz5 jz5Var = iz5.a;
        g = new wj3[]{jz5Var.f(vd5Var), dr0.d(cj3.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0, jz5Var), dr0.d(cj3.class, "members", "getMembers()Ljava/util/Collection;", 0, jz5Var)};
    }

    public cj3(dj3 dj3Var) {
        super(dj3Var);
        this.c = vj8.t(null, new zi3(dj3Var, 1));
        this.d = vj8.t(null, new aj3(this, 0));
        bj3 bj3Var = new bj3(this, dj3Var);
        fq3 fq3Var = fq3.y;
        this.e = ej2.A(fq3Var, bj3Var);
        this.f = ej2.A(fq3Var, new aj3(this, 1));
        vj8.t(null, new bj3(dj3Var, this));
    }
}
