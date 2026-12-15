package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class xt2 {
    public final mv5 c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public cr2[] d = new cr2[8];
    public int e = 7;

    public xt2(qu2 qu2Var) {
        this.c = new mv5(qu2Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                cr2 cr2Var = this.d[length];
                cr2Var.getClass();
                int i4 = cr2Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            cr2[] cr2VarArr = this.d;
            System.arraycopy(cr2VarArr, i2 + 1, cr2VarArr, i2 + 1 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final x80 b(int i) throws IOException {
        if (i >= 0) {
            cr2[] cr2VarArr = zt2.a;
            if (i <= cr2VarArr.length - 1) {
                return cr2VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - zt2.a.length);
        if (length >= 0) {
            cr2[] cr2VarArr2 = this.d;
            if (length < cr2VarArr2.length) {
                cr2 cr2Var = cr2VarArr2[length];
                cr2Var.getClass();
                return cr2Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(cr2 cr2Var) {
        this.b.add(cr2Var);
        int i = cr2Var.c;
        int i2 = this.a;
        if (i > i2) {
            zk.b0(this.d, null);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        cr2[] cr2VarArr = this.d;
        if (i3 > cr2VarArr.length) {
            cr2[] cr2VarArr2 = new cr2[cr2VarArr.length * 2];
            System.arraycopy(cr2VarArr, 0, cr2VarArr2, cr2VarArr.length, cr2VarArr.length);
            this.e = this.d.length - 1;
            this.d = cr2VarArr2;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        this.d[i4] = cr2Var;
        this.f++;
        this.g += i;
    }

    public final x80 d() {
        mv5 mv5Var = this.c;
        byte b = mv5Var.readByte();
        byte[] bArr = rq7.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return mv5Var.t(jE);
        }
        v50 v50Var = new v50();
        int[] iArr = qv2.a;
        mv5Var.getClass();
        qv4 qv4Var = qv2.c;
        qv4 qv4Var2 = qv4Var;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = mv5Var.readByte();
            byte[] bArr2 = rq7.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                qv4[] qv4VarArr = (qv4[]) qv4Var2.z;
                qv4VarArr.getClass();
                qv4Var2 = qv4VarArr[(i2 >>> (i3 - 8)) & 255];
                qv4Var2.getClass();
                if (((qv4[]) qv4Var2.z) == null) {
                    v50Var.F0(qv4Var2.x);
                    i3 -= qv4Var2.y;
                    qv4Var2 = qv4Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            qv4[] qv4VarArr2 = (qv4[]) qv4Var2.z;
            qv4VarArr2.getClass();
            qv4 qv4Var3 = qv4VarArr2[(i2 << (8 - i3)) & 255];
            qv4Var3.getClass();
            int i4 = qv4Var3.y;
            if (((qv4[]) qv4Var3.z) != null || i4 > i3) {
                break;
            }
            v50Var.F0(qv4Var3.x);
            i3 -= i4;
            qv4Var2 = qv4Var;
        }
        return v50Var.t(v50Var.y);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = rq7.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
