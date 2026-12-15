package defpackage;

import expo.modules.updates.reloadscreen.ImageResizeMode;
import expo.modules.updates.reloadscreen.ReloadScreenImageSource;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u06 {
    public final int a;
    public final ReloadScreenImageSource b;
    public final ImageResizeMode c;
    public final boolean d;
    public final boolean e;
    public final pu6 f;

    public u06(int i, ReloadScreenImageSource reloadScreenImageSource, ImageResizeMode imageResizeMode, boolean z, boolean z2, pu6 pu6Var) {
        imageResizeMode.getClass();
        this.a = i;
        this.b = reloadScreenImageSource;
        this.c = imageResizeMode;
        this.d = z;
        this.e = z2;
        this.f = pu6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u06)) {
            return false;
        }
        u06 u06Var = (u06) obj;
        return this.a == u06Var.a && t73.d(this.b, u06Var.b) && this.c == u06Var.c && this.d == u06Var.d && this.e == u06Var.e && this.f.equals(u06Var.f);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        ReloadScreenImageSource reloadScreenImageSource = this.b;
        return this.f.hashCode() + bv0.c(bv0.c((this.c.hashCode() + ((iHashCode + (reloadScreenImageSource == null ? 0 : reloadScreenImageSource.hashCode())) * 31)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "ReloadScreenConfiguration(backgroundColor=" + this.a + ", image=" + this.b + ", imageResizeMode=" + this.c + ", imageFullScreen=" + this.d + ", fade=" + this.e + ", spinner=" + this.f + ")";
    }
}
