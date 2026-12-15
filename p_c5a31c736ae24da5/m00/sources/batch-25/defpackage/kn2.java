package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kn2 {
    public static final char[] h = {'N', 'E', 'T', 'S', 'C', 'A', 'P', 'E', '2', '.', '0'};
    public final InputStream b;
    public int c;
    public int d;
    public final byte[] a = new byte[256];
    public final ArrayList e = new ArrayList();
    public boolean f = false;
    public int g = 0;

    public kn2(InputStream inputStream) {
        this.b = inputStream;
    }

    public static kn2 a(InputStream inputStream) throws IOException {
        char c;
        int iC;
        kn2 kn2Var = new kn2(inputStream);
        kn2Var.f = true;
        kn2Var.d(0, 6);
        byte[] bArr = kn2Var.a;
        if ('G' != ((char) bArr[0]) || 'I' != ((char) bArr[1]) || 'F' != ((char) bArr[2]) || '8' != ((char) bArr[3]) || (('7' != (c = (char) bArr[4]) && '9' != c) || 'a' != ((char) bArr[5]))) {
            c82.l("Illegal header for gif");
            return null;
        }
        kn2Var.c = kn2Var.b() | (kn2Var.b() << 8);
        kn2Var.d = kn2Var.b() | (kn2Var.b() << 8);
        int iB = kn2Var.b();
        boolean z = (iB & 128) != 0;
        int i = 2 << (iB & 7);
        kn2Var.f(2);
        if (z) {
            kn2Var.f(i * 3);
        }
        int[] iArr = {0, 0};
        boolean z2 = false;
        while (!z2) {
            int iB2 = kn2Var.b();
            ArrayList arrayList = kn2Var.e;
            if (iB2 == 33) {
                int iB3 = kn2Var.b();
                if (iB3 == 1) {
                    arrayList.add(Arrays.copyOf(iArr, 2));
                    while (kn2Var.c() > 0) {
                    }
                } else if (iB3 == 249) {
                    kn2Var.f(1);
                    iArr[0] = (kn2Var.b() & 28) >> 2;
                    int iE = (kn2Var.e() | (kn2Var.e() << 8)) * 10;
                    iArr[1] = iE;
                    if (iE == 0) {
                        iArr[1] = 100;
                    }
                    kn2Var.f(2);
                } else if (iB3 != 255) {
                    while (kn2Var.c() > 0) {
                    }
                } else {
                    kn2Var.c();
                    if (bArr.length >= 11) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= 11) {
                                do {
                                    iC = kn2Var.c();
                                    if (bArr[0] == 1) {
                                        byte b = bArr[2];
                                        byte b2 = bArr[1];
                                    }
                                } while (iC > 0);
                            } else if (h[i2] == ((char) bArr[i2])) {
                                i2++;
                            }
                        }
                    }
                    while (kn2Var.c() > 0) {
                    }
                }
            } else if (iB2 == 44) {
                arrayList.add(Arrays.copyOf(iArr, 2));
                kn2Var.f(8);
                int iB4 = kn2Var.b();
                if ((iB4 & 128) != 0) {
                    kn2Var.f((2 << (iB4 & 7)) * 3);
                }
                kn2Var.f(1);
                while (kn2Var.c() > 0) {
                }
            } else {
                if (iB2 != 59) {
                    of7.l(Integer.toHexString(iB2), "]", "Unknown block header [");
                    return null;
                }
                z2 = true;
            }
        }
        return kn2Var;
    }

    public final int b() {
        return e();
    }

    public final int c() {
        int iB = b();
        int iD = 0;
        if (iB > 0) {
            while (iD < iB) {
                iD += d(iD, iB - iD);
            }
        }
        return iD;
    }

    public final int d(int i, int i2) throws IOException {
        int i3 = this.b.read(this.a, i, i2);
        this.g += i2;
        if (i3 != -1) {
            return i3;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public final int e() throws IOException {
        int i = this.b.read();
        this.g++;
        if (i != -1) {
            return i;
        }
        throw new EOFException("Unexpected end of gif file");
    }

    public final void f(int i) throws IOException {
        this.b.skip(i);
        this.g += i;
    }
}
