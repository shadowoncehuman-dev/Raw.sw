package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zk4 {
    public final boolean a;
    public final boolean b;
    public final bl4 c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final Boolean g;

    public zk4(boolean z, boolean z2, bl4 bl4Var, String str) {
        z47 z47Var = fl4.Z;
        Boolean bool = Boolean.TRUE;
        this.a = z;
        this.b = z2;
        this.c = bl4Var;
        this.d = str;
        this.e = true;
        this.f = true;
        this.g = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zk4)) {
            return false;
        }
        zk4 zk4Var = (zk4) obj;
        return this.a == zk4Var.a && this.b == zk4Var.b && t73.d(this.c, zk4Var.c) && t73.d(this.d, zk4Var.d) && this.e == zk4Var.e && this.f == zk4Var.f && t73.d(this.g, zk4Var.g);
    }

    public final int hashCode() {
        int iC = bv0.c(Boolean.hashCode(this.a) * 31, 31, this.b);
        bl4 bl4Var = this.c;
        int iHashCode = (iC + (bl4Var == null ? 0 : bl4Var.hashCode())) * 31;
        String str = this.d;
        int iC2 = bv0.c(bv0.c(bv0.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, false), 31, this.e), 31, this.f);
        Boolean bool = this.g;
        return iC2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "Config(enabled=" + this.a + ", shouldCancelWhenOutside=" + this.b + ", hitSlop=" + this.c + ", testID=" + this.d + ", shouldActivateOnStart=false, disallowInterruption=" + this.e + ", yieldsToContinuousGestures=" + this.f + ", delaysChildPressedState=" + this.g + ")";
    }
}
