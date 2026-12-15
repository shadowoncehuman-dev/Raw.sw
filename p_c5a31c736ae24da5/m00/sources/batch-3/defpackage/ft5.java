package defpackage;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ft5 {
    public final Point a;
    public final int b;
    public final int c;
    public final Point d;
    public boolean e;
    public boolean f;
    public float g;
    public boolean h;

    public ft5(Point point, int i, int i2, Point point2, boolean z, boolean z2, float f, boolean z3) {
        point.getClass();
        point2.getClass();
        this.a = point;
        this.b = i;
        this.c = i2;
        this.d = point2;
        this.e = z;
        this.f = z2;
        this.g = f;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ft5)) {
            return false;
        }
        ft5 ft5Var = (ft5) obj;
        return t73.d(this.a, ft5Var.a) && this.b == ft5Var.b && this.c == ft5Var.c && t73.d(this.d, ft5Var.d) && this.e == ft5Var.e && this.f == ft5Var.f && Float.compare(this.g, ft5Var.g) == 0 && this.h == ft5Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + dr0.b(this.g, bv0.c(bv0.c((this.d.hashCode() + d37.d(this.c, d37.d(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        return "ReactScrollViewScrollState(finalAnimatedPositionScroll=" + this.a + ", scrollAwayPaddingTop=" + this.b + ", scrollAwayPaddingBottom=" + this.c + ", lastStateUpdateScroll=" + this.d + ", isCanceled=" + this.e + ", isFinished=" + this.f + ", decelerationRate=" + this.g + ", isUpdatedByScroll=" + this.h + ")";
    }

    public /* synthetic */ ft5() {
        this(new Point(), 0, 0, new Point(-1, -1), false, true, 0.985f, false);
    }
}
