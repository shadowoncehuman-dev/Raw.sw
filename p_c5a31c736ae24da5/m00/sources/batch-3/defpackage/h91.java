package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h91 {
    public static final byte[] b = {-1, -40, -1};
    public static final int c = 3;
    public static final byte[] d = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final int e = 8;
    public static final byte[] f = lq7.b("GIF87a");
    public static final byte[] g = lq7.b("GIF89a");
    public static final byte[] h;
    public static final int i;
    public static final byte[] j;
    public static final int k;
    public static final byte[] l;
    public static final byte[][] m;
    public static final byte[] n;
    public static final byte[] o;
    public static final int p;
    public static final byte[] q;
    public static final byte[] r;
    public static final byte[] s;
    public final int a;

    static {
        byte[] bArrB = lq7.b("BM");
        h = bArrB;
        i = bArrB.length;
        j = new byte[]{0, 0, 1, 0};
        k = 4;
        l = lq7.b("ftyp");
        m = new byte[][]{lq7.b("heic"), lq7.b("heix"), lq7.b("hevc"), lq7.b("hevx"), lq7.b("mif1"), lq7.b("msf1")};
        n = new byte[]{73, 73, 42, 0};
        o = new byte[]{77, 77, 0, 42};
        p = 4;
        q = new byte[]{3, 0, 8, 0};
        r = lq7.b("ftyp");
        s = lq7.b("avif");
    }

    public h91() {
        Integer num;
        Integer[] numArr = {21, 20, Integer.valueOf(c), Integer.valueOf(e), 6, Integer.valueOf(i), Integer.valueOf(k), 12, 4, 12};
        if (numArr.length != 0) {
            num = numArr[0];
            int i2 = 1;
            int length = numArr.length - 1;
            if (1 <= length) {
                while (true) {
                    Integer num2 = numArr[i2];
                    num = num.compareTo(num2) < 0 ? num2 : num;
                    if (i2 == length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        } else {
            num = null;
        }
        if (num != null) {
            this.a = num.intValue();
        } else {
            a66.m("Required value was null.");
            throw null;
        }
    }
}
