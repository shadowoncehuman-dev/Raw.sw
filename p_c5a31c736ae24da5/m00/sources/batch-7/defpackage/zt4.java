package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class zt4 {
    public static final yt4 Companion = new yt4();
    public static final Lazy[] l;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final long f;
    public final long g;
    public final List h;
    public final List i;
    public final int j;
    public final fu4 k;

    static {
        uk3 uk3Var = new uk3(21);
        fq3 fq3Var = fq3.y;
        l = new Lazy[]{null, null, null, null, null, null, null, ej2.A(fq3Var, uk3Var), ej2.A(fq3Var, new uk3(22)), null, null};
    }

    public /* synthetic */ zt4(int i, String str, String str2, String str3, String str4, int i2, long j, long j2, List list, List list2, int i3, fu4 fu4Var) {
        if (507 != (i & 507)) {
            f66.C(i, 507, xt4.a.d());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        this.d = str4;
        this.e = i2;
        this.f = j;
        this.g = j2;
        this.h = list;
        this.i = list2;
        this.j = (i & 512) == 0 ? 0 : i3;
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = fu4Var;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt4)) {
            return false;
        }
        zt4 zt4Var = (zt4) obj;
        return t73.d(this.a, zt4Var.a) && t73.d(this.b, zt4Var.b) && t73.d(this.c, zt4Var.c) && t73.d(this.d, zt4Var.d) && this.e == zt4Var.e && this.f == zt4Var.f && this.g == zt4Var.g && t73.d(this.h, zt4Var.h) && t73.d(this.i, zt4Var.i) && this.j == zt4Var.j && t73.d(this.k, zt4Var.k);
    }

    public final int hashCode() {
        int iC = dr0.c(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iD = d37.d(this.j, d37.g(d37.g(d37.f(d37.f(d37.d(this.e, dr0.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31);
        fu4 fu4Var = this.k;
        return iD + (fu4Var != null ? fu4Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbO = dr0.o("OTSpan(traceId=", this.a, ", spanId=", this.b, ", parentSpanId=");
        dr0.s(sbO, this.c, ", name=", this.d, ", kind=");
        sbO.append(this.e);
        sbO.append(", startTimeUnixNano=");
        sbO.append(this.f);
        sbO.append(", endTimeUnixNano=");
        sbO.append(this.g);
        sbO.append(", attributes=");
        sbO.append(this.h);
        sbO.append(", events=");
        sbO.append(this.i);
        sbO.append(", droppedEventsCount=");
        sbO.append(this.j);
        sbO.append(", status=");
        sbO.append(this.k);
        sbO.append(")");
        return sbO.toString();
    }

    public zt4(String str, String str2, String str3, String str4, int i, long j, long j2, ArrayList arrayList, ArrayList arrayList2, int i2, fu4 fu4Var) {
        str.getClass();
        str2.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = j;
        this.g = j2;
        this.h = arrayList;
        this.i = arrayList2;
        this.j = i2;
        this.k = fu4Var;
    }
}
