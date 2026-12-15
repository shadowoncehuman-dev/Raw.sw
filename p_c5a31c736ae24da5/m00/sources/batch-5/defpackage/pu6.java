package defpackage;

import expo.modules.updates.reloadscreen.SpinnerSize;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pu6 {
    public final boolean a;
    public final int b;
    public final SpinnerSize c;

    public pu6(boolean z, int i, SpinnerSize spinnerSize) {
        spinnerSize.getClass();
        this.a = z;
        this.b = i;
        this.c = spinnerSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu6)) {
            return false;
        }
        pu6 pu6Var = (pu6) obj;
        return this.a == pu6Var.a && this.b == pu6Var.b && this.c == pu6Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + d37.d(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "SpinnerConfiguration(enabled=" + this.a + ", color=" + this.b + ", size=" + this.c + ")";
    }
}
