package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wg4 implements zh6 {
    public final long a;
    public final xg4[] b;
    public final int c;

    public wg4(long j, xg4[] xg4VarArr, int i) {
        this.a = j;
        this.b = xg4VarArr;
        this.c = i;
    }

    public final boolean b() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 */
    /* JADX WARN: Code duplicated, block: B:34:0x0079 */
    /* JADX WARN: Code duplicated, block: B:37:0x0083 */
    /* JADX WARN: Code duplicated, block: B:39:0x0089 */
    /* JADX WARN: Code duplicated, block: B:42:0x0090 */
    /* JADX WARN: Code duplicated, block: B:43:0x0097 */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3 */
    /* JADX WARN: Code duplicated, block: B:53:0x009c */
    /* JADX WARN: Code duplicated, block: B:55:0x009c */
    public final yh6 d(long j) {
        long j2;
        long j3;
        long jMin;
        long j4;
        int i;
        long jMin2;
        qd7 qd7Var;
        long[] jArr;
        int iA;
        int iA2;
        int iB;
        xg4[] xg4VarArr = this.b;
        int length = xg4VarArr.length;
        bi6 bi6Var = bi6.c;
        if (length == 0) {
            return new yh6(bi6Var, bi6Var);
        }
        int i2 = this.c;
        if (i2 != -1) {
            qd7 qd7Var2 = xg4VarArr[i2].b;
            int iA3 = qd7Var2.a(j);
            if (iA3 == -1) {
                iA3 = qd7Var2.b(j);
            }
            long[] jArr2 = qd7Var2.c;
            long[] jArr3 = qd7Var2.f;
            if (iA3 == -1) {
                return new yh6(bi6Var, bi6Var);
            }
            j3 = jArr3[iA3];
            j2 = jArr2[iA3];
            if (j3 < j && iA3 < qd7Var2.b - 1 && (iB = qd7Var2.b(j)) != -1 && iB != iA3) {
                j4 = jArr3[iB];
                jMin = jArr2[iB];
            }
            jMin2 = j2;
            for (i = 0; i < xg4VarArr.length; i++) {
                if (i != i2) {
                    qd7Var = xg4VarArr[i].b;
                    jArr = qd7Var.c;
                    iA = qd7Var.a(j3);
                    if (iA == -1) {
                        iA = qd7Var.b(j3);
                    }
                    if (iA != -1) {
                        jMin2 = Math.min(jArr[iA], jMin2);
                    }
                    if (j4 == -9223372036854775807L) {
                        iA2 = qd7Var.a(j4);
                        if (iA2 == -1) {
                            iA2 = qd7Var.b(j4);
                        }
                        if (iA2 == -1) {
                            jMin = Math.min(jArr[iA2], jMin);
                        }
                    }
                }
            }
            bi6 bi6Var2 = new bi6(j3, jMin2);
            return j4 == -9223372036854775807L ? new yh6(bi6Var2, bi6Var2) : new yh6(bi6Var2, new bi6(j4, jMin));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jMin = -1;
        j4 = -9223372036854775807L;
        jMin2 = j2;
        while (i < xg4VarArr.length) {
            if (i != i2) {
                qd7Var = xg4VarArr[i].b;
                jArr = qd7Var.c;
                iA = qd7Var.a(j3);
                if (iA == -1) {
                    iA = qd7Var.b(j3);
                }
                if (iA != -1) {
                    jMin2 = Math.min(jArr[iA], jMin2);
                }
                if (j4 == -9223372036854775807L) {
                    iA2 = qd7Var.a(j4);
                    if (iA2 == -1) {
                        iA2 = qd7Var.b(j4);
                    }
                    if (iA2 == -1) {
                        jMin = Math.min(jArr[iA2], jMin);
                    }
                }
            }
        }
        bi6 bi6Var3 = new bi6(j3, jMin2);
        if (j4 == -9223372036854775807L) {
        }
    }

    public final long f() {
        return this.a;
    }
}
