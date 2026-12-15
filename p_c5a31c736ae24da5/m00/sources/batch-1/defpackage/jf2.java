package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class jf2 implements at6 {
    public final at6 x;

    public jf2(at6 at6Var) {
        at6Var.getClass();
        this.x = at6Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.x.close();
    }

    public long read(v50 v50Var, long j) {
        v50Var.getClass();
        return this.x.read(v50Var, j);
    }

    public final nb7 timeout() {
        return this.x.timeout();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.x + ')';
    }
}
