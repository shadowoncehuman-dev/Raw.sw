package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vm implements at6 {
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public vm(ai4 ai4Var) {
        this.x = 2;
        this.z = ai4Var;
        this.y = new nb7();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.x;
        Object obj = this.y;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                ms6 ms6Var = (ms6) obj;
                vm vmVar = (vm) obj2;
                ms6Var.i();
                try {
                    try {
                        vmVar.close();
                        if (ms6Var.j()) {
                            throw ms6Var.l(null);
                        }
                        return;
                    } catch (IOException e) {
                        if (!ms6Var.j()) {
                            throw e;
                        }
                        throw ms6Var.l(e);
                    }
                } catch (Throwable th) {
                    ms6Var.j();
                    throw th;
                }
            case 1:
                ((InputStream) obj).close();
                return;
            default:
                ai4 ai4Var = (ai4) obj2;
                if (t73.d(ai4Var.D, this)) {
                    ai4Var.D = null;
                    return;
                }
                return;
        }
    }

    public final long read(v50 v50Var, long j) throws IOException {
        long j2;
        int i = this.x;
        Object obj = this.y;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                v50Var.getClass();
                ms6 ms6Var = (ms6) obj;
                vm vmVar = (vm) obj2;
                ms6Var.i();
                try {
                    try {
                        long j3 = vmVar.read(v50Var, j);
                        if (ms6Var.j()) {
                            throw ms6Var.l(null);
                        }
                        return j3;
                    } catch (IOException e) {
                        if (ms6Var.j()) {
                            throw ms6Var.l(e);
                        }
                        throw e;
                    }
                } catch (Throwable th) {
                    ms6Var.j();
                    throw th;
                }
            case 1:
                v50Var.getClass();
                if (j != 0) {
                    if (j >= 0) {
                        try {
                            ((nb7) obj2).f();
                            hi6 hi6VarD0 = v50Var.D0(1);
                            int i2 = ((InputStream) obj).read(hi6VarD0.a, hi6VarD0.c, (int) Math.min(j, 8192 - hi6VarD0.c));
                            if (i2 == -1) {
                                if (hi6VarD0.b == hi6VarD0.c) {
                                    v50Var.x = hi6VarD0.a();
                                    pi6.a(hi6VarD0);
                                }
                                return -1L;
                            }
                            hi6VarD0.c += i2;
                            long j4 = i2;
                            v50Var.y += j4;
                            return j4;
                        } catch (AssertionError e2) {
                            Logger logger = u78.a;
                            if (e2.getCause() != null) {
                                String message = e2.getMessage();
                                if (message != null ? m17.j0(message, "getsockname failed", false) : false) {
                                    throw new IOException(e2);
                                }
                            }
                            throw e2;
                        }
                    }
                    p70.q(dr0.g(j, "byteCount < 0: "));
                }
                return 0L;
            default:
                ai4 ai4Var = (ai4) obj2;
                q60 q60Var = ai4Var.x;
                v50Var.getClass();
                if (j < 0) {
                    p70.q(dr0.g(j, "byteCount < 0: "));
                    return 0L;
                }
                if (!t73.d(ai4Var.D, this)) {
                    a66.m("closed");
                    return 0L;
                }
                nb7 nb7VarTimeout = q60Var.timeout();
                nb7 nb7Var = (nb7) obj;
                long jH = nb7VarTimeout.h();
                long j5 = nb7Var.c;
                long jH2 = nb7VarTimeout.h();
                if (j5 == 0 || (jH2 != 0 && j5 >= jH2)) {
                    j5 = jH2;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                nb7VarTimeout.g(j5, timeUnit);
                if (nb7VarTimeout.e()) {
                    long jC = nb7VarTimeout.c();
                    if (nb7Var.a) {
                        nb7VarTimeout.d(Math.min(nb7VarTimeout.c(), nb7Var.c()));
                    }
                    try {
                        long jE = ai4Var.e(j);
                        j2 = jE == 0 ? -1L : q60Var.read(v50Var, jE);
                        nb7VarTimeout.g(jH, timeUnit);
                        if (nb7Var.a) {
                            nb7VarTimeout.d(jC);
                        }
                    } catch (Throwable th2) {
                        nb7VarTimeout.g(jH, timeUnit);
                        if (nb7Var.a) {
                            nb7VarTimeout.d(jC);
                        }
                        throw th2;
                    }
                } else {
                    if (nb7Var.a) {
                        nb7VarTimeout.d(nb7Var.c());
                    }
                    try {
                        long jE2 = ai4Var.e(j);
                        j2 = jE2 == 0 ? -1L : q60Var.read(v50Var, jE2);
                        nb7VarTimeout.g(jH, timeUnit);
                        if (nb7Var.a) {
                            nb7VarTimeout.a();
                        }
                    } catch (Throwable th3) {
                        nb7VarTimeout.g(jH, timeUnit);
                        if (nb7Var.a) {
                            nb7VarTimeout.a();
                        }
                        throw th3;
                    }
                }
                return j2;
        }
    }

    public final nb7 timeout() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                return (ms6) obj;
            case 1:
                return (nb7) this.z;
            default:
                return (nb7) obj;
        }
    }

    public String toString() {
        switch (this.x) {
            case 0:
                return "AsyncTimeout.source(" + ((vm) this.z) + ')';
            case 1:
                return "source(" + ((InputStream) this.y) + ')';
            default:
                return super.toString();
        }
    }

    public vm(InputStream inputStream, nb7 nb7Var) {
        this.x = 1;
        inputStream.getClass();
        this.y = inputStream;
        this.z = nb7Var;
    }

    public vm(ms6 ms6Var, vm vmVar) {
        this.x = 0;
        this.y = ms6Var;
        this.z = vmVar;
    }
}
