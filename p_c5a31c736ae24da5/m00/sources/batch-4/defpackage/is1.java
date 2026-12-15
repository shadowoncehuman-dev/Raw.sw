package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class is1 implements Runnable {
    public final /* synthetic */ int x;
    public final nq6 y;
    public final /* synthetic */ ls1 z;

    public /* synthetic */ is1(ls1 ls1Var, nq6 nq6Var, int i) {
        this.x = i;
        this.z = ls1Var;
        this.y = nq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.x) {
            case 0:
                nq6 nq6Var = this.y;
                nq6Var.b.a();
                synchronized (nq6Var.c) {
                    synchronized (this.z) {
                        try {
                            if (this.z.x.x.contains(new js1(this.y, q58.b))) {
                                ls1 ls1Var = this.z;
                                nq6 nq6Var2 = this.y;
                                ls1Var.getClass();
                                try {
                                    nq6Var2.d(ls1Var.O, 5);
                                } catch (Throwable th) {
                                    throw new kb0(th);
                                }
                            }
                            this.z.c();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return;
            default:
                nq6 nq6Var3 = this.y;
                nq6Var3.b.a();
                synchronized (nq6Var3.c) {
                    synchronized (this.z) {
                        try {
                            if (this.z.x.x.contains(new js1(this.y, q58.b))) {
                                this.z.Q.b();
                                ls1 ls1Var2 = this.z;
                                nq6 nq6Var4 = this.y;
                                ls1Var2.getClass();
                                try {
                                    nq6Var4.e(ls1Var2.Q, ls1Var2.M);
                                    this.z.g(this.y);
                                } catch (Throwable th3) {
                                    throw new kb0(th3);
                                }
                            }
                            this.z.c();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
        }
    }
}
