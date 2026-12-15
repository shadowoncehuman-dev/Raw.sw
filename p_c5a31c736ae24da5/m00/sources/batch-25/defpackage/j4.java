package defpackage;

import java.util.Arrays;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j4 {
    public k4[] x;
    public int y;
    public int z;

    public final k4 c() {
        k4 k4VarE;
        synchronized (this) {
            try {
                k4[] k4VarArrF = this.x;
                if (k4VarArrF == null) {
                    k4VarArrF = f();
                    this.x = k4VarArrF;
                } else if (this.y >= k4VarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(k4VarArrF, k4VarArrF.length * 2);
                    this.x = (k4[]) objArrCopyOf;
                    k4VarArrF = (k4[]) objArrCopyOf;
                }
                int i = this.z;
                do {
                    k4VarE = k4VarArrF[i];
                    if (k4VarE == null) {
                        k4VarE = e();
                        k4VarArrF[i] = k4VarE;
                    }
                    i++;
                    if (i >= k4VarArrF.length) {
                        i = 0;
                    }
                } while (!k4VarE.a(this));
                this.z = i;
                this.y++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k4VarE;
    }

    public abstract k4 e();

    public abstract k4[] f();

    public final void g(k4 k4Var) {
        int i;
        rt0[] rt0VarArrB;
        synchronized (this) {
            try {
                int i2 = this.y - 1;
                this.y = i2;
                if (i2 == 0) {
                    this.z = 0;
                }
                k4Var.getClass();
                rt0VarArrB = k4Var.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rt0 rt0Var : rt0VarArrB) {
            if (rt0Var != null) {
                rt0Var.resumeWith(Unit.INSTANCE);
            }
        }
    }
}
