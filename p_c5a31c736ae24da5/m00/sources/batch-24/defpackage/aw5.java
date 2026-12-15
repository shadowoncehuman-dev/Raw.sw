package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class aw5 extends r77 {
    public final /* synthetic */ bw5 e;
    public final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw5(String str, bw5 bw5Var, long j) {
        super(str, true);
        this.e = bw5Var;
        this.f = j;
    }

    @Override // defpackage.r77
    public final long a() {
        w18 w18Var;
        bw5 bw5Var = this.e;
        synchronized (bw5Var) {
            try {
                if (!bw5Var.t && (w18Var = bw5Var.j) != null) {
                    int i = bw5Var.v ? bw5Var.u : -1;
                    bw5Var.u++;
                    bw5Var.v = true;
                    if (i != -1) {
                        StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                        sb.append(bw5Var.c);
                        sb.append("ms (after ");
                        bw5Var.c(new SocketTimeoutException(dr0.l(sb, i - 1, " successful ping/pongs)")), null);
                    } else {
                        try {
                            x80 x80Var = x80.A;
                            x80Var.getClass();
                            w18Var.e(x80Var, 9);
                        } catch (IOException e) {
                            bw5Var.c(e, null);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f;
    }
}
