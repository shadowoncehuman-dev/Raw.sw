package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vz3 {
    public final zy3 a;
    public final Throwable b;

    public vz3(zy3 zy3Var) {
        this.a = zy3Var;
        this.b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz3)) {
            return false;
        }
        vz3 vz3Var = (vz3) obj;
        zy3 zy3Var = this.a;
        if (zy3Var != null && zy3Var == vz3Var.a) {
            return true;
        }
        Throwable th = this.b;
        if (th == null || vz3Var.b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public vz3(Throwable th) {
        this.b = th;
        this.a = null;
    }
}
