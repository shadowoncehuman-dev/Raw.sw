package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wa4 implements Closeable {
    public final int x;
    public s71 y;

    public wa4(int i, s71 s71Var) {
        s71Var.getClass();
        q58.s(Boolean.valueOf(i >= 0 && i <= ((pa4) s71Var.J()).e()));
        this.y = s71Var.e();
        this.x = i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        s71.w(this.y);
        this.y = null;
    }

    public final synchronized void e() {
        synchronized (this) {
        }
        if (!s71.Z(this.y)) {
            throw new q85("Invalid bytebuf. Already closed");
        }
    }

    public final synchronized byte i(int i) {
        s71 s71Var;
        e();
        q58.s(Boolean.valueOf(i >= 0));
        q58.s(Boolean.valueOf(i < this.x));
        this.y.getClass();
        s71Var = this.y;
        s71Var.getClass();
        return ((pa4) s71Var.J()).q(i);
    }

    public final synchronized void p(int i, int i2, int i3, byte[] bArr) {
        e();
        q58.s(Boolean.valueOf(i + i3 <= this.x));
        this.y.getClass();
        s71 s71Var = this.y;
        s71Var.getClass();
        ((pa4) s71Var.J()).B(i, i2, i3, bArr);
    }

    public final synchronized int q() {
        e();
        return this.x;
    }
}
