package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zi1 extends jf2 {
    public final /* synthetic */ aj1 A;
    public boolean y;
    public final /* synthetic */ ej1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zi1(vm vmVar, ej1 ej1Var, aj1 aj1Var) {
        super(vmVar);
        this.z = ej1Var;
        this.A = aj1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
        if (this.y) {
            return;
        }
        this.y = true;
        ej1 ej1Var = this.z;
        aj1 aj1Var = this.A;
        synchronized (ej1Var) {
            int i = aj1Var.h - 1;
            aj1Var.h = i;
            if (i == 0 && aj1Var.f) {
                ej1Var.o0(aj1Var);
            }
        }
    }
}
