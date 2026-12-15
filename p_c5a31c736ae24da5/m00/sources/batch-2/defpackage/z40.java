package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z40 implements d96 {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public z40(int i, int i2, float[] fArr, float[] fArr2) {
        this.a = i;
        t78.g(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
        this.c = fArr;
        this.d = fArr2;
        this.b = i2;
    }

    public static boolean A(int i) {
        return i == 32 || i == 10 || i == 13 || i == 9;
    }

    public static z40 B(OutputStream outputStream, int i) {
        byte[] bArr = new byte[i];
        z40 z40Var = new z40();
        z40Var.d = outputStream;
        z40Var.c = bArr;
        z40Var.b = 0;
        z40Var.a = bArr.length;
        return z40Var;
    }

    public static int l(int i, int i2) {
        return n(i2) + s(i);
    }

    public static int m(int i, int i2) {
        return n(i2) + s(i);
    }

    public static int n(int i) {
        if (i >= 0) {
            return q(i);
        }
        return 10;
    }

    public static int o(int i, s3 s3Var) {
        return p(s3Var) + s(i);
    }

    public static int p(s3 s3Var) {
        int iA = s3Var.a();
        return q(iA) + iA;
    }

    public static int q(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int r(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int s(int i) {
        return q(i << 3);
    }

    public Integer C() {
        int i = this.a;
        if (i == this.b) {
            return null;
        }
        String str = (String) this.c;
        this.a = i + 1;
        return Integer.valueOf(str.charAt(i));
    }

    public float D() {
        fa2 fa2Var = (fa2) this.d;
        float fQ = fa2Var.q(this.a, this.b, (String) this.c);
        if (!Float.isNaN(fQ)) {
            this.a = fa2Var.x;
        }
        return fQ;
    }

    public w86 E() {
        float fD = D();
        if (Float.isNaN(fD)) {
            return null;
        }
        int I = I();
        return I == 0 ? new w86(fD, 1) : new w86(fD, I);
    }

    public String F() {
        String str = (String) this.c;
        if (x()) {
            return null;
        }
        int i = this.a;
        char cCharAt = str.charAt(i);
        if (cCharAt != '\'' && cCharAt != '\"') {
            return null;
        }
        int iH = h();
        while (iH != -1 && iH != cCharAt) {
            iH = h();
        }
        if (iH == -1) {
            this.a = i;
            return null;
        }
        int i2 = this.a;
        this.a = i2 + 1;
        return str.substring(i + 1, i2);
    }

    public String G() {
        return H(' ', false);
    }

    public String H(char c, boolean z) {
        String str = (String) this.c;
        if (x()) {
            return null;
        }
        char cCharAt = str.charAt(this.a);
        if ((!z && A(cCharAt)) || cCharAt == c) {
            return null;
        }
        int i = this.a;
        int iH = h();
        while (iH != -1 && iH != c && (z || !A(iH))) {
            iH = h();
        }
        return str.substring(i, this.a);
    }

    public int I() {
        String str = (String) this.c;
        if (x()) {
            return 0;
        }
        char cCharAt = str.charAt(this.a);
        int i = this.a;
        if (cCharAt == '%') {
            this.a = i + 1;
            return 9;
        }
        if (i > this.b - 2) {
            return 0;
        }
        try {
            int iV = pa3.v(str.substring(i, i + 2).toLowerCase(Locale.US));
            this.a += 2;
            return iV;
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public Object J(long j, boolean z) {
        Object objM = null;
        long j2 = Long.MAX_VALUE;
        while (this.b > 0) {
            long j3 = j - ((long[]) this.c)[this.a];
            if (j3 < 0 && (z || (-j3) >= j2)) {
                break;
            }
            objM = M();
            j2 = j3;
        }
        return objM;
    }

    public synchronized Object K() {
        return this.b == 0 ? null : M();
    }

    public synchronized Object L(long j) {
        return J(j, true);
    }

    public Object M() {
        t78.s(this.b > 0);
        Object[] objArr = (Object[]) this.d;
        int i = this.a;
        Object obj = objArr[i];
        objArr[i] = null;
        this.a = (i + 1) % objArr.length;
        this.b--;
        return obj;
    }

    public float N() {
        Q();
        fa2 fa2Var = (fa2) this.d;
        float fQ = fa2Var.q(this.a, this.b, (String) this.c);
        if (!Float.isNaN(fQ)) {
            this.a = fa2Var.x;
        }
        return fQ;
    }

    public void O() throws IOException {
        ((OutputStream) this.d).write((byte[]) this.c, 0, this.b);
        this.b = 0;
    }

    public synchronized int P() {
        return this.b;
    }

    public boolean Q() {
        R();
        int i = this.a;
        if (i == this.b || ((String) this.c).charAt(i) != ',') {
            return false;
        }
        this.a++;
        R();
        return true;
    }

    public void R() {
        while (true) {
            int i = this.a;
            if (i >= this.b || !A(((String) this.c).charAt(i))) {
                return;
            } else {
                this.a++;
            }
        }
    }

    public void S(int i, int i2) throws IOException {
        e0(i, 0);
        U(i2);
    }

    public void T(int i, int i2) throws IOException {
        e0(i, 0);
        U(i2);
    }

    public void U(int i) throws IOException {
        if (i >= 0) {
            c0(i);
        } else {
            d0(i);
        }
    }

    public void V(int i, s3 s3Var) throws IOException {
        e0(i, 2);
        W(s3Var);
    }

    public void W(s3 s3Var) throws IOException {
        c0(s3Var.a());
        s3Var.f(this);
    }

    public void X(int i) throws IOException {
        byte b = (byte) i;
        if (this.b == this.a) {
            O();
        }
        byte[] bArr = (byte[]) this.c;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }

    public void Y(w80 w80Var) throws IOException {
        int size = w80Var.size();
        int i = this.a;
        int i2 = this.b;
        int i3 = i - i2;
        byte[] bArr = (byte[]) this.c;
        if (i3 >= size) {
            w80Var.c(0, i2, size, bArr);
            this.b += size;
            return;
        }
        w80Var.c(0, i2, i3, bArr);
        int i4 = size - i3;
        this.b = i;
        O();
        if (i4 <= i) {
            w80Var.c(i3, 0, i4, bArr);
            this.b = i4;
            return;
        }
        OutputStream outputStream = (OutputStream) this.d;
        if (i3 < 0) {
            q80.c(30, i3, "Source offset < 0: ");
            return;
        }
        if (i4 < 0) {
            q80.c(23, i4, "Length < 0: ");
            return;
        }
        int i5 = i3 + i4;
        if (i5 > w80Var.size()) {
            q80.c(39, i5, "Source end offset exceeded: ");
        } else if (i4 > 0) {
            w80Var.o(outputStream, i3, i4);
        }
    }

    public void Z(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = this.a;
        int i2 = this.b;
        int i3 = i - i2;
        byte[] bArr2 = (byte[]) this.c;
        if (i3 >= length) {
            System.arraycopy(bArr, 0, bArr2, i2, length);
            this.b += length;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i2, i3);
        int i4 = length - i3;
        this.b = i;
        O();
        if (i4 > i) {
            ((OutputStream) this.d).write(bArr, i3, i4);
        } else {
            System.arraycopy(bArr, i3, bArr2, 0, i4);
            this.b = i4;
        }
    }

    @Override // defpackage.d96
    public void a(float f, float f2, float f3, float f4) {
        g((byte) 3);
        v(4);
        float[] fArr = (float[]) this.d;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.b = i4;
        fArr[i3] = f3;
        this.b = i + 4;
        fArr[i4] = f4;
    }

    public void a0(int i) throws IOException {
        X(i & 255);
        X((i >> 8) & 255);
        X((i >> 16) & 255);
        X((i >> 24) & 255);
    }

    @Override // defpackage.d96
    public void b(float f, float f2) {
        g((byte) 0);
        v(2);
        float[] fArr = (float[]) this.d;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        fArr[i] = f;
        this.b = i + 2;
        fArr[i2] = f2;
    }

    public void b0(long j) throws IOException {
        X(((int) j) & 255);
        X(((int) (j >> 8)) & 255);
        X(((int) (j >> 16)) & 255);
        X(((int) (j >> 24)) & 255);
        X(((int) (j >> 32)) & 255);
        X(((int) (j >> 40)) & 255);
        X(((int) (j >> 48)) & 255);
        X(((int) (j >> 56)) & 255);
    }

    @Override // defpackage.d96
    public void c(float f, float f2, float f3, float f4, float f5, float f6) {
        g((byte) 2);
        v(6);
        float[] fArr = (float[]) this.d;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.b = i4;
        fArr[i3] = f3;
        int i5 = i + 4;
        this.b = i5;
        fArr[i4] = f4;
        int i6 = i + 5;
        this.b = i6;
        fArr[i5] = f5;
        this.b = i + 6;
        fArr[i6] = f6;
    }

    public void c0(int i) throws IOException {
        while ((i & (-128)) != 0) {
            X((i & 127) | 128);
            i >>>= 7;
        }
        X(i);
    }

    @Override // defpackage.d96
    public void close() {
        g((byte) 8);
    }

    @Override // defpackage.d96
    public void d(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        g((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
        v(5);
        float[] fArr = (float[]) this.d;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        fArr[i] = f;
        int i3 = i + 2;
        this.b = i3;
        fArr[i2] = f2;
        int i4 = i + 3;
        this.b = i4;
        fArr[i3] = f3;
        int i5 = i + 4;
        this.b = i5;
        fArr[i4] = f4;
        this.b = i + 5;
        fArr[i5] = f5;
    }

    public void d0(long j) throws IOException {
        while (((-128) & j) != 0) {
            X((((int) j) & 127) | 128);
            j >>>= 7;
        }
        X((int) j);
    }

    @Override // defpackage.d96
    public void e(float f, float f2) {
        g((byte) 1);
        v(2);
        float[] fArr = (float[]) this.d;
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        fArr[i] = f;
        this.b = i + 2;
        fArr[i2] = f2;
    }

    public void e0(int i, int i2) throws IOException {
        c0((i << 3) | i2);
    }

    public synchronized void f(long j, Object obj) {
        int i = this.b;
        if (i > 0) {
            if (j <= ((long[]) this.c)[((this.a + i) - 1) % ((Object[]) this.d).length]) {
                k();
            }
        }
        w();
        int i2 = this.a;
        int i3 = this.b;
        Object[] objArr = (Object[]) this.d;
        int length = (i2 + i3) % objArr.length;
        ((long[]) this.c)[length] = j;
        objArr[length] = obj;
        this.b = i3 + 1;
    }

    public void g(byte b) {
        int i = this.a;
        byte[] bArr = (byte[]) this.c;
        if (i == bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.c = bArr2;
        }
        byte[] bArr3 = (byte[]) this.c;
        int i2 = this.a;
        this.a = i2 + 1;
        bArr3[i2] = b;
    }

    public int h() {
        int i = this.a;
        int i2 = this.b;
        if (i == i2) {
            return -1;
        }
        int i3 = i + 1;
        this.a = i3;
        if (i3 < i2) {
            return ((String) this.c).charAt(i3);
        }
        return -1;
    }

    public Boolean i(Object obj) {
        if (obj == null) {
            return null;
        }
        Q();
        int i = this.a;
        if (i == this.b) {
            return null;
        }
        char cCharAt = ((String) this.c).charAt(i);
        if (cCharAt != '0' && cCharAt != '1') {
            return null;
        }
        this.a++;
        return Boolean.valueOf(cCharAt == '1');
    }

    public float j(float f) {
        if (Float.isNaN(f)) {
            return Float.NaN;
        }
        Q();
        return D();
    }

    public synchronized void k() {
        this.a = 0;
        this.b = 0;
        Arrays.fill((Object[]) this.d, (Object) null);
    }

    public boolean t(char c) {
        int i = this.a;
        boolean z = i < this.b && ((String) this.c).charAt(i) == c;
        if (z) {
            this.a++;
        }
        return z;
    }

    public boolean u(String str) {
        int length = str.length();
        int i = this.a;
        boolean z = i <= this.b - length && ((String) this.c).substring(i, i + length).equals(str);
        if (z) {
            this.a += length;
        }
        return z;
    }

    public void v(int i) {
        float[] fArr = (float[]) this.d;
        if (fArr.length < this.b + i) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.d = fArr2;
        }
    }

    public void w() {
        int length = ((Object[]) this.d).length;
        if (this.b < length) {
            return;
        }
        int i = length * 2;
        long[] jArr = new long[i];
        Object[] objArr = new Object[i];
        int i2 = this.a;
        int i3 = length - i2;
        System.arraycopy((long[]) this.c, i2, jArr, 0, i3);
        System.arraycopy((Object[]) this.d, this.a, objArr, 0, i3);
        int i4 = this.a;
        if (i4 > 0) {
            System.arraycopy((long[]) this.c, 0, jArr, i3, i4);
            System.arraycopy((Object[]) this.d, 0, objArr, i3, this.a);
        }
        this.c = jArr;
        this.d = objArr;
        this.a = 0;
    }

    public boolean x() {
        return this.a == this.b;
    }

    public void y(d96 d96Var) {
        int i = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            byte b = ((byte[]) this.c)[i2];
            if (b == 0) {
                float[] fArr = (float[]) this.d;
                int i3 = i + 1;
                float f = fArr[i];
                i += 2;
                d96Var.b(f, fArr[i3]);
            } else if (b == 1) {
                float[] fArr2 = (float[]) this.d;
                int i4 = i + 1;
                float f2 = fArr2[i];
                i += 2;
                d96Var.e(f2, fArr2[i4]);
            } else if (b == 2) {
                float[] fArr3 = (float[]) this.d;
                d96Var.c(fArr3[i], fArr3[i + 1], fArr3[i + 2], fArr3[i + 3], fArr3[i + 4], fArr3[i + 5]);
                i += 6;
            } else if (b == 3) {
                float[] fArr4 = (float[]) this.d;
                float f3 = fArr4[i];
                float f4 = fArr4[i + 1];
                int i5 = i + 3;
                float f5 = fArr4[i + 2];
                i += 4;
                d96Var.a(f3, f4, f5, fArr4[i5]);
            } else if (b != 8) {
                boolean z = (b & 2) != 0;
                boolean z2 = (b & 1) != 0;
                float[] fArr5 = (float[]) this.d;
                d96Var.d(fArr5[i], fArr5[i + 1], fArr5[i + 2], z, z2, fArr5[i + 3], fArr5[i + 4]);
                i += 5;
            } else {
                d96Var.close();
            }
        }
    }

    public void z() throws IOException {
        O();
    }

    public z40() {
        this.c = new long[10];
        this.d = new Object[10];
    }

    public z40(String str) {
        this.a = 0;
        this.b = 0;
        this.d = new fa2();
        String strTrim = str.trim();
        this.c = strTrim;
        this.b = strTrim.length();
    }
}
