package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z00 {
    public InputStream d;
    public boolean e;
    public long f;
    public int g;
    public int h;
    public final byte[] a = new byte[4160];
    public final int[] b = new int[1040];
    public final s58 c = new s58(16, false);
    public int i = 0;

    public static void a(z00 z00Var, boolean z) {
        if (z00Var.e) {
            int i = ((z00Var.h << 2) + ((z00Var.g + 7) >> 3)) - 8;
            int i2 = z00Var.i;
            if (i > i2) {
                p70.m("Read after end");
            } else {
                if (!z || i == i2) {
                    return;
                }
                p70.m("Unused bytes after end");
            }
        }
    }

    public static void b(z00 z00Var) {
        int i = z00Var.g;
        if (i >= 32) {
            int[] iArr = z00Var.b;
            int i2 = z00Var.h;
            z00Var.h = i2 + 1;
            z00Var.f = (((long) iArr[i2]) << 32) | (z00Var.f >>> 32);
            z00Var.g = i - 32;
        }
    }

    public static int c(z00 z00Var) {
        return (z00Var.e ? (z00Var.i + 3) >> 2 : 1024) - z00Var.h;
    }

    public static int d(z00 z00Var, int i) {
        b(z00Var);
        long j = z00Var.f;
        int i2 = z00Var.g;
        int i3 = ((int) (j >>> i2)) & ((1 << i) - 1);
        z00Var.g = i2 + i;
        return i3;
    }

    public static void e(z00 z00Var) {
        int i = z00Var.h;
        byte[] bArr = z00Var.a;
        if (i <= 1015) {
            return;
        }
        if (z00Var.e) {
            if (c(z00Var) >= -2) {
                return;
            }
            p70.m("No more input");
            return;
        }
        int i2 = i << 2;
        int i3 = 4096 - i2;
        System.arraycopy(bArr, i2, bArr, 0, i3);
        z00Var.h = 0;
        while (i3 < 4096) {
            try {
                int i4 = z00Var.d.read(bArr, i3, 4096 - i3);
                if (i4 <= 0) {
                    z00Var.e = true;
                    z00Var.i = i3;
                    i3 += 3;
                    break;
                }
                i3 += i4;
            } catch (IOException e) {
                throw new n50("Failed to read input", e);
            }
        }
        s58 s58Var = z00Var.c;
        int i5 = i3 >> 2;
        for (int i6 = 0; i6 < i5; i6++) {
            int[] iArr = (int[]) s58Var.z;
            byte[] bArr2 = (byte[]) s58Var.y;
            int i7 = i6 * 4;
            iArr[i6] = ((bArr2[i7 + 3] & 255) << 24) | (bArr2[i7] & 255) | ((bArr2[i7 + 1] & 255) << 8) | ((bArr2[i7 + 2] & 255) << 16);
        }
    }
}
