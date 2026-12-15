package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ic4 implements jy1 {
    public final jy1 a;
    public final md7 b;

    public ic4(jy1 jy1Var, md7 md7Var) {
        this.a = jy1Var;
        this.b = md7Var;
    }

    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    public final void b(long j, long j2, long j3, List list, e44[] e44VarArr) {
        this.a.b(j, j2, j3, list, e44VarArr);
    }

    public final md7 c() {
        return this.b;
    }

    public final int d() {
        return this.a.d();
    }

    public final void disable() {
        this.a.disable();
    }

    public final int e(ue2 ue2Var) {
        return this.a.s(this.b.a(ue2Var));
    }

    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (t(obj) && (obj instanceof ic4)) {
            return this.b.equals(((ic4) obj).b);
        }
        return false;
    }

    public final boolean f(long j, og0 og0Var, List list) {
        return this.a.f(j, og0Var, list);
    }

    public final void g(boolean z) {
        this.a.g(z);
    }

    public final ue2 h(int i) {
        return this.b.d[this.a.i(i)];
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final int i(int i) {
        return this.a.i(i);
    }

    public final int j(long j, List list) {
        return this.a.j(j, list);
    }

    public final int k() {
        return this.a.k();
    }

    public final ue2 l() {
        return this.b.d[this.a.k()];
    }

    public final int length() {
        return this.a.length();
    }

    public final int m() {
        return this.a.m();
    }

    public final boolean n(int i, long j) {
        return this.a.n(i, j);
    }

    public final void o(float f) {
        this.a.o(f);
    }

    public final Object p() {
        return this.a.p();
    }

    public final void q() {
        this.a.q();
    }

    public final void r() {
        this.a.r();
    }

    public final int s(int i) {
        return this.a.s(i);
    }

    public final boolean t(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ic4) {
            return this.a.equals(((ic4) obj).a);
        }
        return false;
    }
}
