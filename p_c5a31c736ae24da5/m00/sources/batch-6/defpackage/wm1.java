package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wm1 {
    public final int a;
    public final z84 b;
    public final CopyOnWriteArrayList c;

    public wm1(CopyOnWriteArrayList copyOnWriteArrayList, int i, z84 z84Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = z84Var;
    }

    public final void a(s9 s9Var) {
        for (vm1 vm1Var : this.c) {
            sq7.S(vm1Var.a, new cs(this, vm1Var.b, s9Var, 8));
        }
    }

    public final void b() {
        for (vm1 vm1Var : this.c) {
            sq7.S(vm1Var.a, new um1(this, vm1Var.b, 1));
        }
    }

    public final void c(int i) {
        for (vm1 vm1Var : this.c) {
            sq7.S(vm1Var.a, new th(this, vm1Var.b, i, 4));
        }
    }

    public final void d(Exception exc) {
        for (vm1 vm1Var : this.c) {
            sq7.S(vm1Var.a, new cs(this, vm1Var.b, exc, 7));
        }
    }

    public final void e() {
        for (vm1 vm1Var : this.c) {
            sq7.S(vm1Var.a, new um1(this, vm1Var.b, 0));
        }
    }
}
