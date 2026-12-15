package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ev1 implements fd4 {
    public static final ue2 g;
    public static final ue2 h;
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final byte[] e;
    public int f;

    static {
        te2 te2Var = new te2();
        te2Var.m = je4.p("application/id3");
        g = new ue2(te2Var);
        te2 te2Var2 = new te2();
        te2Var2.m = je4.p("application/x-scte35");
        h = new ue2(te2Var2);
    }

    public ev1(String str, String str2, long j, long j2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = j;
        this.d = j2;
        this.e = bArr;
    }

    public final ue2 a() {
        String str = this.a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return g;
            default:
                return null;
        }
    }

    public final byte[] c() {
        if (a() != null) {
            return this.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ev1.class != obj.getClass()) {
            return false;
        }
        ev1 ev1Var = (ev1) obj;
        return this.c == ev1Var.c && this.d == ev1Var.d && Objects.equals(this.a, ev1Var.a) && this.b.equals(ev1Var.b) && Arrays.equals(this.e, ev1Var.e);
    }

    public final int hashCode() {
        if (this.f == 0) {
            String str = this.a;
            int iC = dr0.c((527 + (str != null ? str.hashCode() : 0)) * 31, 31, this.b);
            long j = this.c;
            int i = (iC + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.d;
            this.f = Arrays.hashCode(this.e) + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.a + ", id=" + this.d + ", durationMs=" + this.c + ", value=" + this.b;
    }
}
