package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rj1 {
    public static final rj1 c = new rj1(null, 0);
    public final Long a;
    public final int b;

    public rj1(Long l, int i) {
        this.a = l;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj1)) {
            return false;
        }
        rj1 rj1Var = (rj1) obj;
        return t73.d(this.a, rj1Var.a) && this.b == rj1Var.b;
    }

    public final int hashCode() {
        Long l = this.a;
        return Integer.hashCode(this.b) + ((l == null ? 0 : l.hashCode()) * 31);
    }

    public final String toString() {
        return "RetryGateState(dispatchAfterMs=" + this.a + ", consecutiveRetryableFailures=" + this.b + ")";
    }
}
