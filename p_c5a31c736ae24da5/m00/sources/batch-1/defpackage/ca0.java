package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ca0 {
    public final pp6 a;
    public final long b;
    public final int c;
    public f31 d;
    public long e;
    public File f;
    public OutputStream g;
    public long h;
    public long i;
    public o56 j;

    public ca0(pp6 pp6Var) {
        pp6Var.getClass();
        this.a = pp6Var;
        this.b = 5242880L;
        this.c = 20480;
    }

    public final void a() {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            sq7.h(this.g);
            this.g = null;
            File file = this.f;
            this.f = null;
            pp6 pp6Var = this.a;
            long j = this.h;
            synchronized (pp6Var) {
                boolean z = true;
                t78.s(!pp6Var.i);
                if (file.exists()) {
                    if (j == 0) {
                        file.delete();
                        return;
                    }
                    rp6 rp6VarB = rp6.b(file, j, -9223372036854775807L, pp6Var.c);
                    rp6VarB.getClass();
                    qa0 qa0VarY = pp6Var.c.Y(rp6VarB.x);
                    qa0VarY.getClass();
                    t78.s(qa0VarY.a(rp6VarB.y, rp6VarB.z));
                    long jA = vs0.a(qa0VarY.e);
                    if (jA != -1) {
                        if (rp6VarB.y + rp6VarB.z > jA) {
                            z = false;
                        }
                        t78.s(z);
                    }
                    if (pp6Var.d != null) {
                        try {
                            pp6Var.d.c0(rp6VarB.z, file.getName(), rp6VarB.C);
                        } catch (IOException e) {
                            throw new t90(e);
                        }
                    }
                    pp6Var.b(rp6VarB);
                    try {
                        pp6Var.c.L0();
                        pp6Var.notifyAll();
                    } catch (IOException e2) {
                        throw new t90(e2);
                    }
                }
            }
        } catch (Throwable th) {
            sq7.h(this.g);
            this.g = null;
            File file2 = this.f;
            this.f = null;
            file2.delete();
            throw th;
        }
    }

    public final void b(f31 f31Var) {
        File fileC;
        long j = f31Var.g;
        long jMin = j == -1 ? -1L : Math.min(j - this.i, this.e);
        pp6 pp6Var = this.a;
        String str = f31Var.h;
        String str2 = sq7.a;
        long j2 = f31Var.f + this.i;
        synchronized (pp6Var) {
            try {
                t78.s(!pp6Var.i);
                pp6Var.d();
                qa0 qa0VarY = pp6Var.c.Y(str);
                qa0VarY.getClass();
                t78.s(qa0VarY.a(j2, jMin));
                if (!pp6Var.a.exists()) {
                    pp6.e(pp6Var.a);
                    pp6Var.n();
                }
                hq3 hq3Var = pp6Var.b;
                if (jMin != -1) {
                    hq3Var.a(pp6Var, jMin);
                } else {
                    hq3Var.getClass();
                }
                File file = new File(pp6Var.a, Integer.toString(pp6Var.f.nextInt(10)));
                if (!file.exists()) {
                    pp6.e(file);
                }
                fileC = rp6.c(file, qa0VarY.a, j2, System.currentTimeMillis());
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f = fileC;
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        if (this.c > 0) {
            o56 o56Var = this.j;
            if (o56Var == null) {
                this.j = new o56(fileOutputStream, this.c);
            } else {
                o56Var.e(fileOutputStream);
            }
            this.g = this.j;
        } else {
            this.g = fileOutputStream;
        }
        this.h = 0L;
    }
}
