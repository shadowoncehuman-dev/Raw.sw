package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@xj6
public final class f25 {
    public static final e25 Companion = new e25();
    public static final Lazy[] h = {null, null, null, null, null, null, ej2.A(fq3.y, new uk3(27))};
    public final String a;
    public final int b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;

    public /* synthetic */ f25(int i, String str, int i2, long j, String str2, String str3, String str4, List list) {
        if (94 != (i & 94)) {
            f66.C(i, 94, d25.a.d());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = i2;
        this.c = j;
        this.d = str2;
        this.e = str3;
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        this.g = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f25)) {
            return false;
        }
        f25 f25Var = (f25) obj;
        return t73.d(this.a, f25Var.a) && this.b == f25Var.b && this.c == f25Var.c && t73.d(this.d, f25Var.d) && t73.d(this.e, f25Var.e) && t73.d(this.f, f25Var.f) && t73.d(this.g, f25Var.g);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = dr0.c(dr0.c(d37.f(d37.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c), 31, this.d), 31, this.e);
        String str2 = this.f;
        return this.g.hashCode() + ((iC + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingJvmCrashPayload(sessionId=");
        sb.append(this.a);
        sb.append(", pid=");
        sb.append(this.b);
        sb.append(", crashedAtMillis=");
        sb.append(this.c);
        sb.append(", exceptionClass=");
        sb.append(this.d);
        dr0.s(sb, ", composedMessage=", this.e, ", threadName=", this.f);
        sb.append(", stackFrames=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public f25(String str, int i, long j, String str2, String str3, String str4, ArrayList arrayList) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = arrayList;
    }
}
