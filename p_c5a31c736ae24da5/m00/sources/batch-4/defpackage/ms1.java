package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ms1 implements rk3 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final rk3 g;
    public final Map h;
    public final hy4 i;
    public int j;

    public ms1(Object obj, rk3 rk3Var, int i, int i2, Map map, Class cls, Class cls2, hy4 hy4Var) {
        xq7.j(obj, "Argument must not be null");
        this.b = obj;
        this.g = rk3Var;
        this.c = i;
        this.d = i2;
        xq7.j(map, "Argument must not be null");
        this.h = map;
        xq7.j(cls, "Resource class must not be null");
        this.e = cls;
        xq7.j(cls2, "Transcode class must not be null");
        this.f = cls2;
        xq7.j(hy4Var, "Argument must not be null");
        this.i = hy4Var;
    }

    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ms1) {
            ms1 ms1Var = (ms1) obj;
            if (this.b.equals(ms1Var.b) && this.g.equals(ms1Var.g) && this.d == ms1Var.d && this.c == ms1Var.c && this.h.equals(ms1Var.h) && this.e.equals(ms1Var.e) && this.f.equals(ms1Var.f) && this.i.equals(ms1Var.i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.g.hashCode() + (iHashCode * 31)) * 31) + this.c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.i.b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
