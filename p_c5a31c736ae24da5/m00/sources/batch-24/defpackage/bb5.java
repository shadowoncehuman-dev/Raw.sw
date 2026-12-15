package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bb5 implements pj6 {
    public final String a;
    public final ab5 b;

    public bb5(String str, ab5 ab5Var) {
        ab5Var.getClass();
        this.a = str;
        this.b = ab5Var;
    }

    @Override // defpackage.pj6
    public final String a() {
        return this.a;
    }

    public final void b() {
        throw new IllegalStateException(bv0.j(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // defpackage.pj6
    public final int c(String str) {
        str.getClass();
        b();
        throw null;
    }

    @Override // defpackage.pj6
    public final int d() {
        return 0;
    }

    @Override // defpackage.pj6
    public final String e(int i) {
        b();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bb5)) {
            return false;
        }
        bb5 bb5Var = (bb5) obj;
        return this.a.equals(bb5Var.a) && t73.d(this.b, bb5Var.b);
    }

    @Override // defpackage.pj6
    public final List f(int i) {
        b();
        throw null;
    }

    @Override // defpackage.pj6
    public final pj6 g(int i) {
        b();
        throw null;
    }

    @Override // defpackage.pj6
    public final List getAnnotations() {
        return dr1.x;
    }

    @Override // defpackage.pj6
    public final boolean h(int i) {
        b();
        throw null;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.pj6
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.pj6
    public final boolean isNullable() {
        return false;
    }

    @Override // defpackage.pj6
    public final a51 k() {
        return this.b;
    }

    public final String toString() {
        return d37.k(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
