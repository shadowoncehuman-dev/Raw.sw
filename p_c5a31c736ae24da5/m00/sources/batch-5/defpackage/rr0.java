package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rr0 {
    public static final rr0 i = new rr0(1, false, false, false, false, -1L, -1L, ir1.x);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final Set h;

    public rr0(rr0 rr0Var) {
        rr0Var.getClass();
        this.b = rr0Var.b;
        this.c = rr0Var.c;
        this.a = rr0Var.a;
        this.d = rr0Var.d;
        this.e = rr0Var.e;
        this.h = rr0Var.h;
        this.f = rr0Var.f;
        this.g = rr0Var.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !rr0.class.equals(obj.getClass())) {
            return false;
        }
        rr0 rr0Var = (rr0) obj;
        if (this.b == rr0Var.b && this.c == rr0Var.c && this.d == rr0Var.d && this.e == rr0Var.e && this.f == rr0Var.f && this.g == rr0Var.g && this.a == rr0Var.a) {
            return t73.d(this.h, rr0Var.h);
        }
        return false;
    }

    public final int hashCode() {
        int iY = ((((((((bv0.y(this.a) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31;
        long j = this.f;
        int i2 = (iY + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.g;
        return this.h.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + pa3.t(this.a) + ", requiresCharging=" + this.b + ", requiresDeviceIdle=" + this.c + ", requiresBatteryNotLow=" + this.d + ", requiresStorageNotLow=" + this.e + ", contentTriggerUpdateDelayMillis=" + this.f + ", contentTriggerMaxDelayMillis=" + this.g + ", contentUriTriggers=" + this.h + ", }";
    }

    public rr0(int i2, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        if (i2 != 0) {
            set.getClass();
            this.a = i2;
            this.b = z;
            this.c = z2;
            this.d = z3;
            this.e = z4;
            this.f = j;
            this.g = j2;
            this.h = set;
            return;
        }
        throw null;
    }
}
