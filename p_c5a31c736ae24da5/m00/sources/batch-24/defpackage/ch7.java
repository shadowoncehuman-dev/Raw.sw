package defpackage;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ch7 {
    public final boolean a;
    public final boolean b;
    public final ki0 c;
    public final ao3 d;
    public final bo3 e;
    public int f;
    public ArrayDeque g;
    public as6 h;

    public ch7(boolean z, boolean z2, ki0 ki0Var, ao3 ao3Var, bo3 bo3Var) {
        ki0Var.getClass();
        ao3Var.getClass();
        bo3Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = ki0Var;
        this.d = ao3Var;
        this.e = bo3Var;
    }

    public final void a() {
        ArrayDeque arrayDeque = this.g;
        arrayDeque.getClass();
        arrayDeque.clear();
        as6 as6Var = this.h;
        as6Var.getClass();
        as6Var.clear();
    }

    public boolean b(zn3 zn3Var, zn3 zn3Var2) {
        return true;
    }

    public final void c() {
        if (this.g == null) {
            this.g = new ArrayDeque(4);
        }
        if (this.h == null) {
            int i = as6.z;
            this.h = qx4.g();
        }
    }

    public final ln7 d(zn3 zn3Var) {
        zn3Var.getClass();
        return this.d.a(zn3Var);
    }

    public final vn3 e(zn3 zn3Var) {
        zn3Var.getClass();
        this.e.getClass();
        return (vn3) zn3Var;
    }
}
