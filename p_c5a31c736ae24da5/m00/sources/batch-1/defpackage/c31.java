package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c31 extends jf2 {
    public boolean y;
    public final /* synthetic */ kh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c31(kh khVar, q60 q60Var) {
        super(q60Var);
        this.z = khVar;
    }

    @Override // defpackage.jf2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        kh khVar = this.z;
        try {
            super.close();
        } finally {
            if (!this.y) {
                this.y = true;
                khVar.invoke();
            }
        }
    }
}
