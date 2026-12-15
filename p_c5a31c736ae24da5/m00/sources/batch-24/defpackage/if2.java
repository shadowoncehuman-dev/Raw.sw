package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class if2 implements yq6 {
    private final yq6 delegate;

    public if2(yq6 yq6Var) {
        yq6Var.getClass();
        this.delegate = yq6Var;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final yq6 m0deprecated_delegate() {
        return this.delegate;
    }

    @Override // defpackage.yq6, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final yq6 delegate() {
        return this.delegate;
    }

    @Override // defpackage.yq6, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // defpackage.yq6
    public nb7 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // defpackage.yq6
    public void write(v50 v50Var, long j) {
        v50Var.getClass();
        this.delegate.write(v50Var, j);
    }
}
