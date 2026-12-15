package defpackage;

import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wi1 implements i37 {
    public final to4 a;
    public final l85 b;
    public final r57 c;
    public final uo4 d;
    public final mi1 e;
    public final mi1 f;
    public final Lazy g;

    public wi1(to4 to4Var, v13 v13Var) {
        l85 l85Var = v13Var.m;
        r57 r57Var = v13Var.g;
        uo4 uo4Var = v13Var.h;
        mi1 mi1Var = v13Var.j;
        mi1 mi1Var2 = v13Var.s;
        l85Var.getClass();
        r57Var.getClass();
        uo4Var.getClass();
        mi1Var.getClass();
        mi1Var2.getClass();
        this.a = to4Var;
        this.b = l85Var;
        this.c = r57Var;
        this.d = uo4Var;
        this.e = mi1Var;
        this.f = mi1Var2;
        this.g = ej2.A(fq3.x, new ti1(this, 0));
    }

    public final Object get() {
        return (vi1) this.g.getValue();
    }
}
