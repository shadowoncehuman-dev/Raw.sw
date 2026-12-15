package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a88 extends h98 {
    public final tk C;
    public final zo2 D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a88(cr3 cr3Var, zo2 zo2Var) {
        super(cr3Var);
        int i = vo2.c;
        this.C = new tk(0);
        this.D = zo2Var;
        cr3Var.c("ConnectionlessLifecycleHelper", this);
    }

    @Override // defpackage.h98
    public final void e() {
        if (this.C.isEmpty()) {
            return;
        }
        this.D.a(this);
    }

    @Override // defpackage.h98
    public final void f() {
        this.y = true;
        if (this.C.isEmpty()) {
            return;
        }
        this.D.a(this);
    }

    @Override // defpackage.h98
    public final void g() {
        this.y = false;
        zo2 zo2Var = this.D;
        zo2Var.getClass();
        synchronized (zo2.O) {
            try {
                if (zo2Var.H == this) {
                    zo2Var.H = null;
                    zo2Var.I.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.h98
    public final void h(xp0 xp0Var, int i) {
        this.D.g(xp0Var, i);
    }

    @Override // defpackage.h98
    public final void i() {
        nm5 nm5Var = this.D.K;
        nm5Var.sendMessage(nm5Var.obtainMessage(3));
    }
}
