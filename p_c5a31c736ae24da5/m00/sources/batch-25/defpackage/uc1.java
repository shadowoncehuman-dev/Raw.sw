package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class uc1 implements yq6 {
    public final Object A;
    public final /* synthetic */ int x = 1;
    public boolean y;
    public final Object z;

    public uc1(fu2 fu2Var) {
        this.A = fu2Var;
        this.z = new lf2(((p60) fu2Var.f).timeout());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        int i = this.x;
        Object obj = this.z;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                Deflater deflater = (Deflater) obj2;
                if (this.y) {
                    return;
                }
                deflater.finish();
                e(false);
                Throwable th = null;
                try {
                    deflater.end();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                try {
                    ((lv5) obj).close();
                    break;
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    }
                }
                this.y = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                fu2 fu2Var = (fu2) obj2;
                if (this.y) {
                    return;
                }
                this.y = true;
                lf2 lf2Var = (lf2) obj;
                nb7 nb7Var = lf2Var.e;
                lf2Var.e = nb7.d;
                nb7Var.a();
                nb7Var.b();
                fu2Var.b = 3;
                return;
        }
    }

    public void e(boolean z) throws IOException {
        hi6 hi6VarD0;
        Deflater deflater = (Deflater) this.A;
        lv5 lv5Var = (lv5) this.z;
        v50 v50Var = lv5Var.y;
        while (true) {
            hi6VarD0 = v50Var.D0(1);
            byte[] bArr = hi6VarD0.a;
            int i = hi6VarD0.c;
            try {
                int iDeflate = z ? deflater.deflate(bArr, i, 8192 - i, 2) : deflater.deflate(bArr, i, 8192 - i);
                if (iDeflate > 0) {
                    hi6VarD0.c += iDeflate;
                    v50Var.y += (long) iDeflate;
                    lv5Var.L();
                } else if (deflater.needsInput()) {
                    break;
                }
            } catch (NullPointerException e) {
                throw new IOException("Deflater already closed", e);
            }
        }
        if (hi6VarD0.b == hi6VarD0.c) {
            v50Var.x = hi6VarD0.a();
            pi6.a(hi6VarD0);
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        switch (this.x) {
            case 0:
                e(true);
                ((lv5) this.z).flush();
                break;
            default:
                if (!this.y) {
                    ((p60) ((fu2) this.A).f).flush();
                    break;
                }
                break;
        }
    }

    public final nb7 timeout() {
        switch (this.x) {
            case 0:
                return ((lv5) this.z).x.timeout();
            default:
                return (lf2) this.z;
        }
    }

    public String toString() {
        switch (this.x) {
            case 0:
                return "DeflaterSink(" + ((lv5) this.z) + ')';
            default:
                return super.toString();
        }
    }

    public final void write(v50 v50Var, long j) throws IOException {
        int i = this.x;
        Object obj = this.A;
        switch (i) {
            case 0:
                Deflater deflater = (Deflater) obj;
                v50Var.getClass();
                vv.g(v50Var.y, 0L, j);
                while (j > 0) {
                    hi6 hi6Var = v50Var.x;
                    hi6Var.getClass();
                    int iMin = (int) Math.min(j, hi6Var.c - hi6Var.b);
                    deflater.setInput(hi6Var.a, hi6Var.b, iMin);
                    e(false);
                    long j2 = iMin;
                    v50Var.y -= j2;
                    int i2 = hi6Var.b + iMin;
                    hi6Var.b = i2;
                    if (i2 == hi6Var.c) {
                        v50Var.x = hi6Var.a();
                        pi6.a(hi6Var);
                    }
                    j -= j2;
                }
                deflater.setInput(ua1.d, 0, 0);
                return;
            default:
                v50Var.getClass();
                if (this.y) {
                    a66.m("closed");
                    return;
                }
                long j3 = v50Var.y;
                byte[] bArr = rq7.a;
                if (j < 0 || 0 > j3 || j3 < j) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                ((p60) ((fu2) obj).f).write(v50Var, j);
                return;
        }
    }

    public uc1(v50 v50Var, Deflater deflater) {
        this.z = new lv5(v50Var);
        this.A = deflater;
    }
}
