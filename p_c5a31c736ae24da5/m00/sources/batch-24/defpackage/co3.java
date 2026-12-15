package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class co3 implements Comparable {
    public static final co3 B = new co3(2, 2, 20);
    public final int A;
    public final int x;
    public final int y;
    public final int z;

    public co3(int i, int i2, int i3) {
        this.x = i;
        this.y = i2;
        this.z = i3;
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            this.A = (i << 16) + (i2 << 8) + i3;
            return;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + '.' + i2 + '.' + i3).toString());
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        co3 co3Var = (co3) obj;
        co3Var.getClass();
        return this.A - co3Var.A;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        co3 co3Var = obj instanceof co3 ? (co3) obj : null;
        return co3Var != null && this.A == co3Var.A;
    }

    public final int hashCode() {
        return this.A;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.x);
        sb.append('.');
        sb.append(this.y);
        sb.append('.');
        sb.append(this.z);
        return sb.toString();
    }
}
