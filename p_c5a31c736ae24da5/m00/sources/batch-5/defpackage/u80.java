package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class u80 implements Iterable, Serializable {
    public static final t80 A;
    public static final u80 z = new u80(a73.b);
    public int x = 0;
    public final byte[] y;

    static {
        A = ca.a() ? new so4(16) : new lp1(16);
    }

    public u80(byte[] bArr) {
        bArr.getClass();
        this.y = bArr;
    }

    public static int b(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            jf4.k(bv0.g("Beginning index: ", i, " < 0"));
            return 0;
        }
        if (i2 < i) {
            jf4.k(bv0.f("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        jf4.k(bv0.f("End index: ", i2, i3, " >= "));
        return 0;
    }

    public static u80 c(byte[] bArr, int i, int i2) {
        b(i, i + i2, bArr.length);
        return new u80(A.a(bArr, i, i2));
    }

    public byte a(int i) {
        return this.y[i];
    }

    public void d(byte[] bArr, int i) {
        System.arraycopy(this.y, 0, bArr, 0, i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u80) || size() != ((u80) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof u80)) {
            return obj.equals(this);
        }
        u80 u80Var = (u80) obj;
        int i = this.x;
        int i2 = u80Var.x;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > u80Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > u80Var.size()) {
            StringBuilder sbL = d37.l("Ran off end of other: 0, ", size, ", ");
            sbL.append(u80Var.size());
            throw new IllegalArgumentException(sbL.toString());
        }
        byte[] bArr = u80Var.y;
        int iF = f() + size;
        int iF2 = f();
        int iF3 = u80Var.f();
        while (iF2 < iF) {
            if (this.y[iF2] != bArr[iF3]) {
                return false;
            }
            iF2++;
            iF3++;
        }
        return true;
    }

    public int f() {
        return 0;
    }

    public byte g(int i) {
        return this.y[i];
    }

    public final int hashCode() {
        int i = this.x;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iF = f();
        int i2 = size;
        for (int i3 = iF; i3 < iF + size; i3++) {
            i2 = (i2 * 31) + this.y[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.x = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new r80(this);
    }

    public int size() {
        return this.y.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = j93.r(this);
        } else {
            int iB = b(0, 47, size());
            strConcat = j93.r(iB == 0 ? z : new s80(this.y, f(), iB)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return bv0.j(sb, strConcat, "\">");
    }
}
