package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ka6 implements d96 {
    public final ArrayList a;
    public float b;
    public float c;
    public la6 d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;

    public ka6(sa6 sa6Var, z40 z40Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.d = null;
        this.e = false;
        this.f = true;
        this.g = -1;
        if (z40Var == null) {
            return;
        }
        z40Var.y(this);
        if (this.h) {
            this.d.b((la6) arrayList.get(this.g));
            arrayList.set(this.g, this.d);
            this.h = false;
        }
        la6 la6Var = this.d;
        if (la6Var != null) {
            arrayList.add(la6Var);
        }
    }

    public final void a(float f, float f2, float f3, float f4) {
        this.d.a(f, f2);
        this.a.add(this.d);
        this.d = new la6(f3, f4, f3 - f, f4 - f2);
        this.h = false;
    }

    public final void b(float f, float f2) {
        boolean z = this.h;
        ArrayList arrayList = this.a;
        if (z) {
            this.d.b((la6) arrayList.get(this.g));
            arrayList.set(this.g, this.d);
            this.h = false;
        }
        la6 la6Var = this.d;
        if (la6Var != null) {
            arrayList.add(la6Var);
        }
        this.b = f;
        this.c = f2;
        this.d = new la6(f, f2, 0.0f, 0.0f);
        this.g = arrayList.size();
    }

    public final void c(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.f || this.e) {
            this.d.a(f, f2);
            this.a.add(this.d);
            this.e = false;
        }
        this.d = new la6(f5, f6, f5 - f3, f6 - f4);
        this.h = false;
    }

    public final void close() {
        this.a.add(this.d);
        e(this.b, this.c);
        this.h = true;
    }

    public final void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        this.e = true;
        this.f = false;
        la6 la6Var = this.d;
        sa6.r(la6Var.a, la6Var.b, f, f2, f3, z, z2, f4, f5, this);
        this.f = true;
        this.h = false;
    }

    public final void e(float f, float f2) {
        this.d.a(f, f2);
        this.a.add(this.d);
        la6 la6Var = this.d;
        this.d = new la6(f, f2, f - la6Var.a, f2 - la6Var.b);
        this.h = false;
    }
}
