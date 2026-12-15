package defpackage;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class lz6 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public byte[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public byte[] Y;
    public int b;
    public byte[] d;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public int v;
    public int w;
    public int x;
    public byte[] y;
    public byte[] z;
    public int a = 0;
    public final z00 c = new z00();
    public final int[] e = new int[3240];
    public final int[] f = new int[3240];
    public final qi2 k = new qi2(7, (byte) 0);
    public final qi2 l = new qi2(7, (byte) 0);
    public final qi2 m = new qi2(7, (byte) 0);
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int P = 0;
    public long Q = 0L;
    public final byte[] R = new byte[0];
    public int S = 0;

    public static void a(lz6 lz6Var, InputStream inputStream) {
        int i;
        int i2 = lz6Var.a;
        z00 z00Var = lz6Var.c;
        if (i2 != 0) {
            a66.m("State MUST be uninitialized");
            return;
        }
        if (z00Var.d != null) {
            a66.m("Bit reader already has associated input stream");
            return;
        }
        s58 s58Var = z00Var.c;
        byte[] bArr = z00Var.a;
        int[] iArr = z00Var.b;
        s58Var.y = bArr;
        s58Var.z = iArr;
        z00Var.d = inputStream;
        z00Var.f = 0L;
        z00Var.g = 64;
        z00Var.h = 1024;
        z00Var.e = false;
        z00.e(z00Var);
        z00.a(z00Var, false);
        z00.b(z00Var);
        z00.b(z00Var);
        if (z00.d(z00Var, 1) == 0) {
            i = 16;
        } else {
            int iD = z00.d(z00Var, 3);
            i = 17;
            if (iD != 0) {
                i = 17 + iD;
            } else {
                int iD2 = z00.d(z00Var, 3);
                if (iD2 != 0) {
                    i = iD2 + 8;
                }
            }
        }
        if (i == 9) {
            p70.m("Invalid 'windowBits' code");
            return;
        }
        int i3 = 1 << i;
        lz6Var.O = i3;
        lz6Var.N = i3 - 16;
        lz6Var.a = 1;
    }
}
