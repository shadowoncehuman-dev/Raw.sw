package defpackage;

import expo.modules.appmetrics.logevents.Severity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class qw0 {
    public static final pw0 Companion = new pw0();
    public static final yd3 h = g07.a(new ul(11));
    public final Integer a;
    public final String b;
    public final String c;
    public final ow0 d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ qw0(int i, Integer num, String str, String str2, ow0 ow0Var, String str3, String str4, String str5) {
        if (112 != (i & 112)) {
            f66.C(i, 112, fw0.a.d());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = ow0Var;
        }
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }

    public final ex3 a(String str, dw0 dw0Var) {
        String strA;
        dw0Var.getClass();
        k14 k14Var = new k14();
        String strA2 = dw0Var.a;
        String strD = null;
        Integer num = this.a;
        if (strA2 == null) {
            strA2 = num != null ? pw0.a(Companion, num.intValue()) : null;
            if (strA2 == null) {
                strA2 = "NativeCrash";
            }
        }
        k14Var.put("exception.type", strA2);
        String str2 = this.b;
        if (str2 == null) {
            strA = this.c;
            if (strA == null) {
                strA = num != null ? pw0.a(Companion, num.intValue()) : null;
                if (strA == null) {
                    strA = "Native crash";
                }
            }
        } else {
            strA = str2;
        }
        k14Var.put("exception.message", strA);
        List list = dw0Var.b;
        ow0 ow0Var = this.d;
        List list2 = ow0Var != null ? ow0Var.a : null;
        dr1 dr1Var = dr1.x;
        if (list2 == null) {
            list2 = dr1Var;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (t73.d(((jw0) obj).a, Boolean.TRUE)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            list2 = arrayList;
        }
        if (list == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                List list3 = ((jw0) it.next()).b;
                if (list3 == null) {
                    list3 = dr1Var;
                }
                ml0.n0(arrayList2, list3);
            }
            ArrayList arrayList3 = new ArrayList(il0.j0(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                String str3 = ((nw0) it2.next()).a;
                if (str3 == null) {
                    str3 = "<unknown>";
                }
                arrayList3.add(str3);
            }
            list = arrayList3;
        }
        if (!list.isEmpty()) {
            ms3 ms3VarB = hl0.B();
            ms3VarB.addAll(gl0.X0(50, list));
            if (list.size() > 50) {
                ms3VarB.add("… +" + (list.size() - 50) + " more frames");
            }
            strD = qj8.D(gl0.H0(hl0.i(ms3VarB), "\n", null, null, null, 62), 65536, "Native crash stack trace exceeded the maximum length and was truncated.");
        }
        k14Var.put("exception.stacktrace", strD);
        k14Var.put("expo.error.source", "nativeCrash");
        k14Var.put("expo.error.is_fatal", Boolean.TRUE);
        if (num != null) {
            int iIntValue = num.intValue();
            k14Var.put("expo.crash.signal", pw0.a(Companion, iIntValue));
            k14Var.put("expo.crash.signal_number", Integer.valueOf(iIntValue));
        }
        if (str2 != null) {
            k14Var.put("expo.crash.termination_reason", str2);
        }
        k14 k14VarB = k14Var.b();
        String rawValue = Severity.FATAL.getRawValue();
        rc3 rc3Var = sc3.d;
        ek3 ek3VarSerializer = ge3.Companion.serializer();
        LinkedHashMap linkedHashMap = new LinkedHashMap(y14.Q(k14VarB.F));
        for (Map.Entry entry : (l14) k14VarB.entrySet()) {
            linkedHashMap.put(entry.getKey(), hm5.j0(entry.getValue()));
        }
        return new ex3(str, this.f, "native.exception", null, rawValue, rc3Var.d(ek3VarSerializer, new ge3(linkedHashMap)), 0, 145);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw0)) {
            return false;
        }
        qw0 qw0Var = (qw0) obj;
        return t73.d(this.a, qw0Var.a) && t73.d(this.b, qw0Var.b) && t73.d(this.c, qw0Var.c) && t73.d(this.d, qw0Var.d) && t73.d(this.e, qw0Var.e) && t73.d(this.f, qw0Var.f) && t73.d(this.g, qw0Var.g);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ow0 ow0Var = this.d;
        return this.g.hashCode() + dr0.c(dr0.c((iHashCode3 + (ow0Var != null ? ow0Var.hashCode() : 0)) * 31, 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashReport(signal=");
        sb.append(this.a);
        sb.append(", terminationReason=");
        sb.append(this.b);
        sb.append(", exceptionReason=");
        sb.append(this.c);
        sb.append(", callStackTree=");
        sb.append(this.d);
        sb.append(", appVersion=");
        dr0.s(sb, this.e, ", timestampBegin=", this.f, ", ingestedAt=");
        return bv0.j(sb, this.g, ")");
    }

    public qw0(Integer num, String str, String str2, ow0 ow0Var, String str3, String str4, String str5, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        ow0Var = (i & 8) != 0 ? null : ow0Var;
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = ow0Var;
        this.e = str3;
        this.f = str4;
        this.g = str5;
    }
}
