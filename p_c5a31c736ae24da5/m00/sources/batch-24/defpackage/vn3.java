package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class vn3 implements jc, zn3 {
    public int x;

    public abstract ja4 I();

    public abstract zg7 J();

    public abstract eh7 L();

    public abstract boolean N();

    public abstract vn3 S(bo3 bo3Var);

    public abstract ln7 d0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vn3)) {
            return false;
        }
        vn3 vn3Var = (vn3) obj;
        if (N() == vn3Var.N()) {
            return eo7.S(so4.J, d0(), vn3Var.d0());
        }
        return false;
    }

    @Override // defpackage.jc
    public final cd getAnnotations() {
        return gd.a(J());
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.x;
        if (i != 0) {
            return i;
        }
        if (a51.n(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (N() ? 1 : 0) + ((z().hashCode() + (L().hashCode() * 31)) * 31);
        }
        this.x = iHashCode;
        return iHashCode;
    }

    public abstract List z();
}
