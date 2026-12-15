package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f8 {
    public static final f8 c = new f8(new d8[0]);
    public static final d8 d;
    public static final String e;
    public final int a;
    public final d8[] b;

    static {
        d8 d8Var = new d8(-1, -1, new int[0], new y54[0], new long[0], new String[0], new e8[0]);
        int[] iArr = d8Var.e;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = d8Var.f;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        y54[] y54VarArr = (y54[]) Arrays.copyOf(d8Var.d, 0);
        String[] strArr = (String[]) Arrays.copyOf(d8Var.g, 0);
        e8[] e8VarArr = d8Var.h;
        d = new d8(0, d8Var.b, iArrCopyOf, y54VarArr, jArrCopyOf, strArr, (e8[]) Arrays.copyOf(e8VarArr, Math.max(0, e8VarArr.length)));
        String str = sq7.a;
        e = Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
    }

    public f8(d8[] d8VarArr) {
        this.a = d8VarArr.length;
        this.b = d8VarArr;
    }

    public final d8 a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f8.class != obj.getClass()) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return this.a == f8Var.a && Arrays.equals(this.b, f8Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            d8[] d8VarArr = this.b;
            if (i >= d8VarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, ads=[");
            d8VarArr[i].getClass();
            for (int i2 = 0; i2 < d8VarArr[i].e.length; i2++) {
                sb.append("ad(state=");
                int i3 = d8VarArr[i].e[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(d8VarArr[i].f[i2]);
                sb.append(')');
                if (i2 < d8VarArr[i].e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < d8VarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
