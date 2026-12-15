package defpackage;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s85 {
    public final int a;
    public final cm2 b;

    public s85(cm2 cm2Var) {
        q58.s(true);
        this.a = 16384;
        this.b = cm2Var;
    }

    public final void a(InputStream inputStream, OutputStream outputStream) {
        cm2 cm2Var = this.b;
        int i = this.a;
        byte[] bArr = (byte[]) cm2Var.get(i);
        while (true) {
            try {
                int i2 = inputStream.read(bArr, 0, i);
                if (i2 == -1) {
                    cm2Var.c(bArr);
                    return;
                }
                outputStream.write(bArr, 0, i2);
            } catch (Throwable th) {
                cm2Var.c(bArr);
                throw th;
            }
        }
    }
}
