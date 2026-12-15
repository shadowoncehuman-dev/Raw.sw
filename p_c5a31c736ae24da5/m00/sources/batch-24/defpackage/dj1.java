package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.io.IOException;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class dj1 extends r77 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj1(Object obj, String str, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.r77
    public final long a() {
        int i = 0;
        switch (this.e) {
            case BinaryTag.BOOLEAN /* 0 */:
                ej1 ej1Var = (ej1) this.f;
                synchronized (ej1Var) {
                    if (ej1Var.I && !ej1Var.J) {
                        try {
                            ej1Var.q0();
                        } catch (IOException unused) {
                            ej1Var.K = true;
                        }
                        try {
                            if (ej1Var.B()) {
                                ej1Var.m0();
                                ej1Var.F = 0;
                            }
                        } catch (IOException unused2) {
                            ej1Var.L = true;
                            ej1Var.D = new lv5(new d20());
                        }
                        break;
                    }
                }
                return -1L;
            case 1:
                ou2 ou2Var = (ou2) this.f;
                ou2Var.getClass();
                try {
                    ou2Var.T.B(2, 0, false);
                    break;
                } catch (IOException e) {
                    ou2Var.e(2, 2, e);
                }
                return -1L;
            case BinaryTag.INT /* 2 */:
                qp1 qp1Var = (qp1) this.f;
                long jNanoTime = System.nanoTime();
                long j = Long.MIN_VALUE;
                uv5 uv5Var = null;
                int i2 = 0;
                for (uv5 uv5Var2 : (ConcurrentLinkedQueue) qp1Var.e) {
                    uv5Var2.getClass();
                    synchronized (uv5Var2) {
                        if (qp1Var.b(uv5Var2, jNanoTime) > 0) {
                            i2++;
                        } else {
                            i++;
                            long j2 = jNanoTime - uv5Var2.q;
                            if (j2 > j) {
                                uv5Var = uv5Var2;
                                j = j2;
                            }
                        }
                    }
                }
                long j3 = qp1Var.b;
                if (j < j3 && i <= 5) {
                    if (i > 0) {
                        return j3 - j;
                    }
                    if (i2 > 0) {
                        return j3;
                    }
                    return -1L;
                }
                uv5Var.getClass();
                synchronized (uv5Var) {
                    if (!uv5Var.p.isEmpty()) {
                        return 0L;
                    }
                    if (uv5Var.q + j != jNanoTime) {
                        return 0L;
                    }
                    uv5Var.j = true;
                    ((ConcurrentLinkedQueue) qp1Var.e).remove(uv5Var);
                    Socket socket = uv5Var.d;
                    socket.getClass();
                    rq7.d(socket);
                    if (!((ConcurrentLinkedQueue) qp1Var.e).isEmpty()) {
                        return 0L;
                    }
                    ((d87) qp1Var.c).a();
                    return 0L;
                }
            default:
                ((pj2) this.f).invoke();
                return -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj1(String str, Object obj, int i) {
        super(str, true);
        this.e = i;
        this.f = obj;
    }
}
