package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class mf0 implements s95 {
    public static String a(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static mf0 b(String str) {
        int length = str.length();
        if (length == 0) {
            return gf0.C;
        }
        if (length != 1) {
            return length != 2 ? new hf0(str) : new kf0(str.charAt(0), str.charAt(1));
        }
        return new jf0(str.charAt(0), 0);
    }

    public abstract boolean c(char c);

    public mf0 d() {
        return new hf0(this);
    }
}
