package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n54 {
    public static final String b;
    public final Uri a;

    static {
        String str = sq7.a;
        b = Integer.toString(0, 36);
    }

    public n54(k66 k66Var) {
        this.a = (Uri) k66Var.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n54) && this.a.equals(((n54) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }
}
