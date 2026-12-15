package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vk4 {
    public final boolean a;
    public final int b;
    public final int c;

    public vk4(int i, int i2, boolean z) {
        this.a = z;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk4)) {
            return false;
        }
        vk4 vk4Var = (vk4) obj;
        return this.a == vk4Var.a && this.b == vk4Var.b && this.c == vk4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d37.d(this.b, Boolean.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActiveUpdateSnapshot(pointerInside=");
        sb.append(this.a);
        sb.append(", numberOfPointers=");
        sb.append(this.b);
        sb.append(", pointerType=");
        return dr0.l(sb, this.c, ")");
    }
}
