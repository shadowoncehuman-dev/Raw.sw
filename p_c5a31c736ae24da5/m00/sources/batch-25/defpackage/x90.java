package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x90 implements Closeable, Flushable {
    public final ej1 x;

    public x90(File file, long j) {
        this.x = new ej1(file, j, e87.h);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.close();
    }

    public final void e(sa6 sa6Var) {
        sa6Var.getClass();
        ej1 ej1Var = this.x;
        String strQ = ve2.q((jv2) sa6Var.y);
        synchronized (ej1Var) {
            strQ.getClass();
            ej1Var.w();
            ej1Var.e();
            ej1.u0(strQ);
            aj1 aj1Var = (aj1) ej1Var.E.get(strQ);
            if (aj1Var == null) {
                return;
            }
            ej1Var.o0(aj1Var);
            if (ej1Var.C <= ej1Var.y) {
                ej1Var.K = false;
            }
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.x.flush();
    }
}
