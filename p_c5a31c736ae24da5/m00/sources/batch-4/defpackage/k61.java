package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k61 {
    public final String a;
    public final ue2 b;
    public final ue2 c;
    public final int d;
    public final int e;

    public k61(String str, ue2 ue2Var, ue2 ue2Var2, int i, int i2) {
        t78.g(i == 0 || i2 == 0);
        t78.g(true ^ TextUtils.isEmpty(str));
        this.a = str;
        ue2Var.getClass();
        this.b = ue2Var;
        ue2Var2.getClass();
        this.c = ue2Var2;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k61.class == obj.getClass()) {
            k61 k61Var = (k61) obj;
            if (this.d == k61Var.d && this.e == k61Var.e && this.a.equals(k61Var.a) && this.b.equals(k61Var.b) && this.c.equals(k61Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + dr0.c((((527 + this.d) * 31) + this.e) * 31, 31, this.a)) * 31);
    }
}
