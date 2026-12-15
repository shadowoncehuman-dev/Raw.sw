package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pg0 implements zh6 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public pg0(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
    }

    public final boolean b() {
        return true;
    }

    public final yh6 d(long j) {
        long[] jArr = this.e;
        int iF = sq7.f(jArr, j, true);
        long j2 = jArr[iF];
        long[] jArr2 = this.c;
        bi6 bi6Var = new bi6(j2, jArr2[iF]);
        if (j2 >= j || iF == this.a - 1) {
            return new yh6(bi6Var, bi6Var);
        }
        int i = iF + 1;
        return new yh6(bi6Var, new bi6(jArr[i], jArr2[i]));
    }

    public final long f() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
