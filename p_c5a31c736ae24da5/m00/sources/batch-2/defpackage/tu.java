package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class tu implements zh6 {
    public final /* synthetic */ int a;
    public final long b;
    public final Object c;

    public tu(long j, long j2) {
        this.a = 2;
        this.b = j;
        bi6 bi6Var = j2 == 0 ? bi6.c : new bi6(0L, j2);
        this.c = new yh6(bi6Var, bi6Var);
    }

    public final boolean b() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    public final yh6 d(long j) {
        int i = this.a;
        int i2 = 1;
        Object obj = this.c;
        switch (i) {
            case 0:
                uu uuVar = (uu) obj;
                yh6 yh6VarB = uuVar.i[0].b(j);
                while (true) {
                    qg0[] qg0VarArr = uuVar.i;
                    if (i2 >= qg0VarArr.length) {
                        return yh6VarB;
                    }
                    yh6 yh6VarB2 = qg0VarArr[i2].b(j);
                    if (yh6VarB2.a.b < yh6VarB.a.b) {
                        yh6VarB = yh6VarB2;
                    }
                    i2++;
                }
                break;
            case 1:
                ma2 ma2Var = (ma2) obj;
                ma2Var.k.getClass();
                ba5 ba5Var = ma2Var.k;
                long[] jArr = (long[]) ba5Var.x;
                long[] jArr2 = (long[]) ba5Var.y;
                int iF = sq7.f(jArr, sq7.k((((long) ma2Var.e) * j) / 1000000, 0L, ma2Var.j - 1), false);
                long j2 = iF == -1 ? 0L : jArr[iF];
                long j3 = iF != -1 ? jArr2[iF] : 0L;
                int i3 = ma2Var.e;
                long j4 = (j2 * 1000000) / ((long) i3);
                long j5 = this.b;
                bi6 bi6Var = new bi6(j4, j3 + j5);
                if (j4 == j || iF == jArr.length - 1) {
                    return new yh6(bi6Var, bi6Var);
                }
                int i4 = iF + 1;
                return new yh6(bi6Var, new bi6((jArr[i4] * 1000000) / ((long) i3), j5 + jArr2[i4]));
            default:
                return (yh6) obj;
        }
    }

    public final long f() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((ma2) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public tu(long j) {
        this(j, 0L);
        this.a = 2;
    }

    public /* synthetic */ tu(Object obj, long j, int i) {
        this.a = i;
        this.c = obj;
        this.b = j;
    }
}
