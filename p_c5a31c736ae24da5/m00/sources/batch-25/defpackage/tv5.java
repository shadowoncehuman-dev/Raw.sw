package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class tv5 implements Closeable {
    public final q60 x;
    public final p60 y;
    public final /* synthetic */ ew1 z;

    public tv5(q60 q60Var, p60 p60Var, ew1 ew1Var) {
        this.z = ew1Var;
        q60Var.getClass();
        p60Var.getClass();
        this.x = q60Var;
        this.y = p60Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.z.a(-1L, true, true, null);
    }
}
