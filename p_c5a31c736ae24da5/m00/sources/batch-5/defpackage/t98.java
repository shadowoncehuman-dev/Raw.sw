package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t98 implements td {
    public static final t98 z;
    public final boolean x;
    public final String y;

    static {
        p07 p07Var = new p07();
        p07Var.x = Boolean.FALSE;
        z = new t98(p07Var);
    }

    public t98(p07 p07Var) {
        this.x = ((Boolean) p07Var.x).booleanValue();
        this.y = (String) p07Var.y;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t98)) {
            return false;
        }
        t98 t98Var = (t98) obj;
        return ek8.n(null, null) && this.x == t98Var.x && ek8.n(this.y, t98Var.y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.x), this.y});
    }
}
