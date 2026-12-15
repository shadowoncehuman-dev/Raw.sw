package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u50 extends OutputStream {
    public final /* synthetic */ int x;
    public final Object y;

    public u50(FileOutputStream fileOutputStream) {
        this.x = 2;
        this.y = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.x) {
            case 1:
                ((lv5) this.y).close();
                break;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                break;
            case 1:
                lv5 lv5Var = (lv5) obj;
                if (!lv5Var.z) {
                    lv5Var.flush();
                }
                break;
            default:
                ((FileOutputStream) obj).flush();
                break;
        }
    }

    public String toString() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                return ((v50) obj) + ".outputStream()";
            case 1:
                return ((lv5) obj) + ".outputStream()";
            default:
                return super.toString();
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.x;
        Object obj = this.y;
        bArr.getClass();
        switch (i3) {
            case 0:
                ((v50) obj).m29write(bArr, i, i2);
                break;
            case 1:
                lv5 lv5Var = (lv5) obj;
                if (!lv5Var.z) {
                    lv5Var.y.m29write(bArr, i, i2);
                    lv5Var.L();
                } else {
                    c82.l("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(bArr, i, i2);
                break;
        }
    }

    public /* synthetic */ u50(p60 p60Var, int i) {
        this.x = i;
        this.y = p60Var;
    }

    private final void e() {
    }

    private final void i() {
    }

    private final void p() {
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        switch (this.x) {
            case 2:
                bArr.getClass();
                ((FileOutputStream) this.y).write(bArr);
                break;
            default:
                super.write(bArr);
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case 0:
                ((v50) obj).F0(i);
                break;
            case 1:
                lv5 lv5Var = (lv5) obj;
                if (!lv5Var.z) {
                    lv5Var.y.F0((byte) i);
                    lv5Var.L();
                } else {
                    c82.l("closed");
                }
                break;
            default:
                ((FileOutputStream) obj).write(i);
                break;
        }
    }
}
