package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xt {
    public final String a;
    public final Integer b;
    public final qr1 c;
    public final long d;
    public final long e;
    public final Map f;

    public xt(String str, Integer num, qr1 qr1Var, long j, long j2, HashMap map) {
        this.a = str;
        this.b = num;
        this.c = qr1Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final sa6 c() {
        sa6 sa6Var = new sa6(2);
        String str = this.a;
        if (str == null) {
            of7.p("Null transportName");
            return null;
        }
        sa6Var.y = str;
        sa6Var.z = this.b;
        qr1 qr1Var = this.c;
        if (qr1Var == null) {
            of7.p("Null encodedPayload");
            return null;
        }
        sa6Var.A = qr1Var;
        sa6Var.B = Long.valueOf(this.d);
        sa6Var.C = Long.valueOf(this.e);
        sa6Var.D = new HashMap(this.f);
        return sa6Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xt) {
            xt xtVar = (xt) obj;
            if (this.a.equals(xtVar.a)) {
                Integer num = xtVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(xtVar.c) && this.d == xtVar.d && this.e == xtVar.e && this.f.equals(xtVar.f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
