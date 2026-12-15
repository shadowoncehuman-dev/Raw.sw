package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qj6 implements pj6, ta0 {
    public final pj6 a;
    public final String b;
    public final Set c;

    public qj6(pj6 pj6Var) {
        pj6Var.getClass();
        this.a = pj6Var;
        this.b = pj6Var.a() + '?';
        this.c = q23.f(pj6Var);
    }

    public final String a() {
        return this.b;
    }

    public final Set b() {
        return this.c;
    }

    public final int c(String str) {
        str.getClass();
        return this.a.c(str);
    }

    public final int d() {
        return this.a.d();
    }

    public final String e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qj6) {
            return t73.d(this.a, ((qj6) obj).a);
        }
        return false;
    }

    public final List f(int i) {
        return this.a.f(i);
    }

    public final pj6 g(int i) {
        return this.a.g(i);
    }

    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    public final boolean h(int i) {
        return this.a.h(i);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final boolean isInline() {
        return this.a.isInline();
    }

    public final boolean isNullable() {
        return true;
    }

    public final a51 k() {
        return this.a.k();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
