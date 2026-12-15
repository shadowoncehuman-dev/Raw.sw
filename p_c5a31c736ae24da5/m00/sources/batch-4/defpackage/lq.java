package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lq {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final yn g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;

    public lq(kq kqVar) {
        this.a = kqVar.a;
        this.b = kqVar.b;
        this.c = kqVar.c;
        this.d = kqVar.d;
        this.e = kqVar.e;
        this.f = kqVar.f;
        this.g = kqVar.g;
        this.h = kqVar.h;
        this.i = kqVar.i;
        this.j = kqVar.j;
        this.k = kqVar.k;
    }

    public final kq a() {
        kq kqVar = new kq();
        kqVar.a = this.a;
        kqVar.b = this.b;
        kqVar.c = this.c;
        kqVar.d = this.d;
        kqVar.e = this.e;
        kqVar.f = this.f;
        kqVar.g = this.g;
        kqVar.h = this.h;
        kqVar.i = this.i;
        kqVar.j = this.j;
        kqVar.k = this.k;
        return kqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lq.class != obj.getClass()) {
            return false;
        }
        lq lqVar = (lq) obj;
        return this.a == lqVar.a && this.b == lqVar.b && this.c == lqVar.c && this.d == lqVar.d && this.e == lqVar.e && this.f == lqVar.f && this.h == lqVar.h && this.i == lqVar.i && this.j == lqVar.j && this.k == lqVar.k && this.g.equals(lqVar.g);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Integer.valueOf(this.f), this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), Boolean.valueOf(this.k), Boolean.valueOf(this.j));
    }
}
