package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class bv implements qc0 {
    public final av[] a;

    public bv(av[] avVarArr) {
        this.a = avVarArr;
    }

    public final void a() {
        for (av avVar : this.a) {
            ck1 ck1Var = avVar.F;
            if (ck1Var == null) {
                t73.J("handle");
                throw null;
            }
            ck1Var.c();
        }
    }

    @Override // defpackage.qc0
    public final void invoke(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
