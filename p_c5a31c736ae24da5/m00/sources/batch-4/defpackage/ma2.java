package defpackage;

import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ma2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final ba5 k;
    public final jd4 l;

    public ma2(byte[] bArr, int i) {
        be0 be0Var = new be0(bArr, bArr.length);
        be0Var.q(i * 8);
        this.a = be0Var.i(16);
        this.b = be0Var.i(16);
        this.c = be0Var.i(24);
        this.d = be0Var.i(24);
        int i2 = be0Var.i(20);
        this.e = i2;
        this.f = d(i2);
        this.g = be0Var.i(3) + 1;
        int i3 = be0Var.i(5) + 1;
        this.h = i3;
        this.i = a(i3);
        this.j = be0Var.k(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / ((long) this.e);
    }

    public final ue2 c(byte[] bArr, jd4 jd4Var) {
        bArr[4] = -128;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        jd4 jd4Var2 = this.l;
        if (jd4Var2 != null) {
            jd4Var = jd4Var2.b(jd4Var);
        }
        te2 te2Var = new te2();
        te2Var.m = je4.p("audio/flac");
        te2Var.n = i;
        te2Var.E = this.g;
        te2Var.F = this.e;
        String str = sq7.a;
        te2Var.G = sq7.B(this.h, ByteOrder.LITTLE_ENDIAN);
        te2Var.p = Collections.singletonList(bArr);
        te2Var.k = jd4Var;
        return new ue2(te2Var);
    }

    public ma2(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, ba5 ba5Var, jd4 jd4Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = ba5Var;
        this.l = jd4Var;
    }
}
