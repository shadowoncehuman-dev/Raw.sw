package defpackage;

import android.view.DisplayCutout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yj1 {
    public final DisplayCutout a;

    public yj1(DisplayCutout displayCutout) {
        this.a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || yj1.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((yj1) obj).a);
    }

    public final int hashCode() {
        return l10.D(this.a);
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}
