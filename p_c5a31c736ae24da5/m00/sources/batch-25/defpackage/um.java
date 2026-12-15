package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class um implements yq6 {
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public /* synthetic */ um(Object obj, int i, Object obj2) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ms6 ms6Var = (ms6) obj;
                um umVar = (um) this.z;
                ms6Var.i();
                try {
                    try {
                        umVar.close();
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
            default:
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ms6 ms6Var = (ms6) obj;
                um umVar = (um) this.z;
                ms6Var.i();
                try {
                    try {
                        umVar.flush();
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
            default:
                ((OutputStream) obj).flush();
                return;
        }
    }

    public final nb7 timeout() {
        switch (this.x) {
            case 0:
                return (ms6) this.y;
            default:
                return (nb7) this.z;
        }
    }

    public final String toString() {
        switch (this.x) {
            case 0:
                return "AsyncTimeout.sink(" + ((um) this.z) + ')';
            default:
                return "sink(" + ((OutputStream) this.y) + ')';
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d */
    /* JADX WARN: Code duplicated, block: B:49:0x009f */
    public final void write(v50 v50Var, long j) throws IOException {
        long j2;
        ms6 ms6Var;
        um umVar;
        int i = this.x;
        Object obj = this.y;
        Object obj2 = this.z;
        v50Var.getClass();
        switch (i) {
            case 0:
                vv.g(v50Var.y, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    hi6 hi6Var = v50Var.x;
                    hi6Var.getClass();
                    j2 = 0;
                    try {
                        try {
                            while (j2 < 65536) {
                                j2 += (long) (hi6Var.c - hi6Var.b);
                                if (j2 >= j3) {
                                    j2 = j3;
                                    ms6Var = (ms6) obj;
                                    umVar = (um) obj2;
                                    ms6Var.i();
                                    try {
                                        try {
                                            umVar.write(v50Var, j2);
                                            if (!ms6Var.j()) {
                                                throw ms6Var.l(null);
                                            }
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
                                } else {
                                    hi6Var = hi6Var.f;
                                    hi6Var.getClass();
                                }
                            }
                            umVar.write(v50Var, j2);
                            if (!ms6Var.j()) {
                                throw ms6Var.l(null);
                            }
                        } catch (IOException e2) {
                            if (!ms6Var.j()) {
                                throw e2;
                            }
                            throw ms6Var.l(e2);
                        }
                    } catch (Throwable th2) {
                        ms6Var.j();
                        throw th2;
                    }
                    ms6Var = (ms6) obj;
                    umVar = (um) obj2;
                    ms6Var.i();
                }
                return;
            default:
                vv.g(v50Var.y, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((nb7) obj2).f();
                    hi6 hi6Var2 = v50Var.x;
                    hi6Var2.getClass();
                    int iMin = (int) Math.min(j4, hi6Var2.c - hi6Var2.b);
                    ((OutputStream) obj).write(hi6Var2.a, hi6Var2.b, iMin);
                    int i2 = hi6Var2.b + iMin;
                    hi6Var2.b = i2;
                    long j5 = iMin;
                    j4 -= j5;
                    v50Var.y -= j5;
                    if (i2 == hi6Var2.c) {
                        v50Var.x = hi6Var2.a();
                        pi6.a(hi6Var2);
                    }
                }
                return;
        }
    }
}
