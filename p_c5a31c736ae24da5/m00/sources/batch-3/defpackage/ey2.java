package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ey2 {
    public final rn7 a;
    public final yn1 b;
    public final rn7 c;
    public final Exception d;
    public final boolean e;
    public final boolean f;
    public final String g;
    public final ao7 h;
    public final Map i;
    public final Map j;
    public final xo7 k;

    public ey2(rn7 rn7Var, yn1 yn1Var, rn7 rn7Var2, Exception exc, boolean z, boolean z2, String str, ao7 ao7Var, Map map, Map map2, xo7 xo7Var) {
        ao7Var.getClass();
        map.getClass();
        xo7Var.getClass();
        this.a = rn7Var;
        this.b = yn1Var;
        this.c = rn7Var2;
        this.d = exc;
        this.e = z;
        this.f = z2;
        this.g = str;
        this.h = ao7Var;
        this.i = map;
        this.j = map2;
        this.k = xo7Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey2)) {
            return false;
        }
        ey2 ey2Var = (ey2) obj;
        return t73.d(this.a, ey2Var.a) && t73.d(this.b, ey2Var.b) && t73.d(this.c, ey2Var.c) && t73.d(this.d, ey2Var.d) && this.e == ey2Var.e && this.f == ey2Var.f && t73.d(this.g, ey2Var.g) && this.h == ey2Var.h && t73.d(this.i, ey2Var.i) && t73.d(this.j, ey2Var.j) && t73.d(this.k, ey2Var.k);
    }

    public final int hashCode() {
        rn7 rn7Var = this.a;
        int iHashCode = (rn7Var == null ? 0 : rn7Var.hashCode()) * 31;
        yn1 yn1Var = this.b;
        int iHashCode2 = (iHashCode + (yn1Var == null ? 0 : Long.hashCode(yn1Var.x))) * 31;
        rn7 rn7Var2 = this.c;
        int iHashCode3 = (iHashCode2 + (rn7Var2 == null ? 0 : rn7Var2.hashCode())) * 31;
        Exception exc = this.d;
        int iC = bv0.c(bv0.c((iHashCode3 + (exc == null ? 0 : exc.hashCode())) * 31, 31, this.e), 31, this.f);
        String str = this.g;
        int iHashCode4 = (this.i.hashCode() + ((this.h.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        Map map = this.j;
        return this.k.hashCode() + bv0.c((iHashCode4 + (map == null ? 0 : map.hashCode())) * 31, 31, false);
    }

    public final String toString() {
        return "UpdatesModuleConstants(launchedUpdate=" + this.a + ", launchDuration=" + this.b + ", embeddedUpdate=" + this.c + ", emergencyLaunchException=" + this.d + ", isEnabled=" + this.e + ", isUsingEmbeddedAssets=" + this.f + ", runtimeVersion=" + this.g + ", checkOnLaunch=" + this.h + ", requestHeaders=" + this.i + ", localAssetFiles=" + this.j + ", shouldDeferToNativeForAPIMethodAvailabilityInDevelopment=false, initialContext=" + this.k + ")";
    }
}
