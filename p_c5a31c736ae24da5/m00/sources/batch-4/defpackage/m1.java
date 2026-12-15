package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m1 implements Runnable {
    public final /* synthetic */ n1 A;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ e41 y;
    public final /* synthetic */ boolean z;

    public m1(n1 n1Var, boolean z, e41 e41Var, boolean z2) {
        this.A = n1Var;
        this.x = z;
        this.y = e41Var;
        this.z = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.x;
        e41 e41Var = this.y;
        n1 n1Var = this.A;
        if (z) {
            e41Var.b(n1Var);
        } else if (this.z) {
            e41Var.c(n1Var);
        } else {
            e41Var.d(n1Var);
        }
    }
}
