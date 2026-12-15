package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r64 {
    public final y74 a;
    public final int b;
    public final int c;
    public final q64 d;
    public final Bundle e;

    public r64(y74 y74Var, int i, int i2, boolean z, q64 q64Var, Bundle bundle) {
        this.a = y74Var;
        this.b = i;
        this.c = i2;
        this.d = q64Var;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r64)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        r64 r64Var = (r64) obj;
        q64 q64Var = r64Var.d;
        q64 q64Var2 = this.d;
        return (q64Var2 == null && q64Var == null) ? this.a.equals(r64Var.a) : Objects.equals(q64Var2, q64Var);
    }

    public final int hashCode() {
        return Objects.hash(this.d, this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        y74 y74Var = this.a;
        sb.append(y74Var.a.a);
        sb.append(", uid=");
        return dr0.l(sb, y74Var.a.c, "}");
    }
}
