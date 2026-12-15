package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class ex implements e41 {
    @Override // defpackage.e41
    public final void b(v21 v21Var) {
        try {
            e(v21Var);
        } finally {
            v21Var.close();
        }
    }

    @Override // defpackage.e41
    public final void d(v21 v21Var) {
        n1 n1Var = (n1) v21Var;
        boolean zG = n1Var.g();
        try {
            f(n1Var);
        } finally {
            if (zG) {
                n1Var.close();
            }
        }
    }

    public abstract void e(v21 v21Var);

    public abstract void f(n1 n1Var);

    @Override // defpackage.e41
    public void a(v21 v21Var) {
    }

    @Override // defpackage.e41
    public void c(v21 v21Var) {
    }
}
