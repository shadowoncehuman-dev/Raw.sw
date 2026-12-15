package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dy4 {
    public static final dk4 e = new dk4(1);
    public final Object a;
    public final cy4 b;
    public final String c;
    public volatile byte[] d;

    public dy4(String str, Object obj, cy4 cy4Var) {
        if (TextUtils.isEmpty(str)) {
            p70.s("Must not be null or empty");
            throw null;
        }
        this.c = str;
        this.a = obj;
        this.b = cy4Var;
    }

    public static dy4 a(Object obj, String str) {
        return new dy4(str, obj, e);
    }

    public static dy4 b(String str) {
        return new dy4(str, null, e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dy4) {
            return this.c.equals(((dy4) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return bv0.j(new StringBuilder("Option{key='"), this.c, "'}");
    }
}
