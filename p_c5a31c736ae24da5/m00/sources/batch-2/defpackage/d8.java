package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d8 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public final int a;
    public final int b;
    public final Uri[] c;
    public final y54[] d;
    public final int[] e;
    public final long[] f;
    public final String[] g;
    public final e8[] h;

    static {
        String str = sq7.a;
        i = Integer.toString(0, 36);
        j = Integer.toString(1, 36);
        k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        m = Integer.toString(4, 36);
        n = Integer.toString(5, 36);
        o = Integer.toString(6, 36);
        p = Integer.toString(7, 36);
        q = Integer.toString(8, 36);
        r = Integer.toString(9, 36);
        s = Integer.toString(10, 36);
        t = Integer.toString(11, 36);
    }

    public d8(int i2, int i3, int[] iArr, y54[] y54VarArr, long[] jArr, String[] strArr, e8[] e8VarArr) {
        Uri uri;
        int i4 = 0;
        t78.g(iArr.length == y54VarArr.length);
        t78.g(iArr.length == e8VarArr.length);
        this.a = i2;
        this.b = i3;
        this.e = iArr;
        this.d = y54VarArr;
        this.f = jArr;
        this.c = new Uri[y54VarArr.length];
        while (true) {
            Uri[] uriArr = this.c;
            if (i4 >= uriArr.length) {
                this.g = strArr;
                this.h = e8VarArr;
                return;
            }
            y54 y54Var = y54VarArr[i4];
            if (y54Var == null) {
                uri = null;
            } else {
                u54 u54Var = y54Var.b;
                u54Var.getClass();
                uri = u54Var.a;
            }
            uriArr[i4] = uri;
            i4++;
        }
    }

    public final int a(int i2) {
        int i3;
        int i4 = i2 + 1;
        while (true) {
            int[] iArr = this.e;
            if (i4 >= iArr.length || (i3 = iArr[i4]) == 0 || i3 == 1) {
                break;
            }
            i4++;
        }
        return i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d8.class != obj.getClass()) {
            return false;
        }
        d8 d8Var = (d8) obj;
        return this.a == d8Var.a && this.b == d8Var.b && Arrays.equals(this.d, d8Var.d) && Arrays.equals(this.e, d8Var.e) && Arrays.equals(this.f, d8Var.f) && Arrays.equals(this.g, d8Var.g) && Arrays.equals(this.h, d8Var.h);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.h) + ((((Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + (((this.a * 31) + this.b) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.g)) * 31)) * 31;
    }
}
