package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z80 {
    public static final z47 c = new z47(new u7(6));
    public final int a;
    public final int b;

    public z80(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!z80.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        z80 z80Var = (z80) obj;
        return this.a == z80Var.a && this.b == z80Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        return String.format(null, "%s-%s", Arrays.copyOf(new Object[]{to4.l(this.a), to4.l(this.b)}, 2));
    }
}
