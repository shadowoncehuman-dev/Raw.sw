package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w32 extends jf2 {
    public final /* synthetic */ o46 A;
    public final /* synthetic */ int y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w32(int i, q60 q60Var, o46 o46Var) {
        super(q60Var);
        this.y = i;
        this.A = o46Var;
    }

    public final long read(v50 v50Var, long j) {
        int i = this.y;
        o46 o46Var = this.A;
        at6 at6Var = ((jf2) this).x;
        v50Var.getClass();
        switch (i) {
            case 0:
                long j2 = at6Var.read(v50Var, j);
                long j3 = this.z + (j2 != -1 ? j2 : 0L);
                this.z = j3;
                x32 x32Var = (x32) o46Var;
                i42 i42Var = (i42) x32Var.A;
                long jQ = x32Var.z.q();
                if (jQ > 0) {
                    i42Var.a.invoke(Double.valueOf(j3 / jQ));
                } else {
                    i42Var.getClass();
                }
                return j2;
            default:
                long j4 = at6Var.read(v50Var, j);
                long j5 = this.z + (j4 != -1 ? j4 : 0L);
                this.z = j5;
                f62 f62Var = (f62) o46Var;
                qp1 qp1Var = f62Var.z;
                o46 o46Var2 = f62Var.y;
                long jQ2 = o46Var2 != null ? o46Var2.q() : -1L;
                Bundle bundle = new Bundle();
                Bundle bundle2 = new Bundle();
                String str = (String) qp1Var.c;
                long j6 = j5 + (str != null ? Long.parseLong(str) : 0L);
                long j7 = jQ2 + (str != null ? Long.parseLong(str) : 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > qp1Var.b + 100 || j6 == j7) {
                    qp1Var.b = jCurrentTimeMillis;
                    bundle2.putDouble("totalBytesWritten", j6);
                    bundle2.putDouble("totalBytesExpectedToWrite", j7);
                    bundle.putString("uuid", (String) qp1Var.d);
                    bundle.putBundle("data", bundle2);
                    ((n62) qp1Var.e).sendEvent("expo-file-system.downloadProgress", bundle);
                }
                return j4;
        }
    }
}
