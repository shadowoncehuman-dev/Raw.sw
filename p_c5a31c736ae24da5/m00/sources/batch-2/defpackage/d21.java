package defpackage;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d21 implements rk3 {
    public final rk3 b;
    public final rk3 c;

    public d21(rk3 rk3Var, rk3 rk3Var2) {
        this.b = rk3Var;
        this.c = rk3Var2;
    }

    @Override // defpackage.rk3
    public final void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
        this.c.b(messageDigest);
    }

    @Override // defpackage.rk3
    public final boolean equals(Object obj) {
        if (obj instanceof d21) {
            d21 d21Var = (d21) obj;
            if (this.b.equals(d21Var.b) && this.c.equals(d21Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.rk3
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.b + ", signature=" + this.c + '}';
    }
}
