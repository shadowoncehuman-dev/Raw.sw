package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uc4 implements ud6 {
    public final t3 a;
    public final am7 b;
    public final s02 c;

    public uc4(am7 am7Var, s02 s02Var, t3 t3Var) {
        this.b = am7Var;
        s02Var.getClass();
        this.c = s02Var;
        this.a = t3Var;
    }

    public final yl2 a() {
        t3 t3Var = this.a;
        return t3Var instanceof yl2 ? ((yl2) t3Var).i() : ((rl2) ((yl2) t3Var).c(5)).b();
    }

    public final void b(Object obj, Object obj2) {
        xd6.k(this.b, obj, obj2);
    }

    public final void c(Object obj) {
        ((cm7) this.b).getClass();
        bm7 bm7Var = ((yl2) obj).unknownFields;
        if (bm7Var.e) {
            bm7Var.e = false;
        }
        this.c.getClass();
        dr0.q(obj);
        throw null;
    }

    public final boolean d(Object obj) {
        this.c.getClass();
        dr0.q(obj);
        throw null;
    }

    public final boolean e(yl2 yl2Var, yl2 yl2Var2) {
        cm7 cm7Var = (cm7) this.b;
        cm7Var.getClass();
        bm7 bm7Var = yl2Var.unknownFields;
        cm7Var.getClass();
        return bm7Var.equals(yl2Var2.unknownFields);
    }

    public final void f(Object obj, tk0 tk0Var, r02 r02Var) {
        this.b.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    public final void g(Object obj, pm4 pm4Var) {
        this.c.getClass();
        dr0.q(obj);
        throw null;
    }

    public final int h(yl2 yl2Var) {
        ((cm7) this.b).getClass();
        return yl2Var.unknownFields.hashCode();
    }

    public final int i(yl2 yl2Var) {
        ((cm7) this.b).getClass();
        bm7 bm7Var = yl2Var.unknownFields;
        int i = bm7Var.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < bm7Var.a; i2++) {
            int i3 = bm7Var.b[i2] >>> 3;
            iF += vk0.f(3, (u80) bm7Var.c[i2]) + vk0.i(i3) + vk0.h(2) + (vk0.h(1) * 2);
        }
        bm7Var.d = iF;
        return iF;
    }
}
