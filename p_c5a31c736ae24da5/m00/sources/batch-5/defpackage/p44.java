package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p44 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public p44(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == p44.class) {
            p44 p44Var = (p44) obj;
            if (TextUtils.equals(this.a, p44Var.a) && this.b == p44Var.b && this.c == p44Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((dr0.c(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
