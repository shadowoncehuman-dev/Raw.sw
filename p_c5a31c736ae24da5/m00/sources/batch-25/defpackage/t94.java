package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class t94 {
    public static final Pattern d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    public static final Pattern e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    public final String a;
    public final String b;
    public final String[] c;

    public t94(String str, String str2, String[] strArr) {
        this.a = str;
        this.b = str2;
        this.c = strArr;
    }

    public final String a(String str) {
        String[] strArr = this.c;
        int i = 0;
        int iT = vl8.t(0, strArr.length - 1, 2);
        if (iT < 0) {
            return null;
        }
        while (!u17.b0(strArr[i], str, true)) {
            if (i == iT) {
                return null;
            }
            i += 2;
        }
        return strArr[i + 1];
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t94) && t73.d(((t94) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
