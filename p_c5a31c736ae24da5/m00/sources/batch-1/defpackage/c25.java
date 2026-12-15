package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c25 {
    public final String a;
    public final int b;
    public final long c;
    public final String d;
    public final String e;
    public final String f;
    public final List g;
    public final File h;

    public c25(String str, int i, long j, String str2, String str3, String str4, List list, File file) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        file.getClass();
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = list;
        this.h = file;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c25)) {
            return false;
        }
        c25 c25Var = (c25) obj;
        return t73.d(this.a, c25Var.a) && this.b == c25Var.b && this.c == c25Var.c && t73.d(this.d, c25Var.d) && t73.d(this.e, c25Var.e) && t73.d(this.f, c25Var.f) && t73.d(this.g, c25Var.g) && t73.d(this.h, c25Var.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = dr0.c(dr0.c(d37.f(d37.d(this.b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.c), 31, this.d), 31, this.e);
        String str2 = this.f;
        return this.h.hashCode() + d37.g((iC + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PendingJvmCrash(sessionId=");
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
        sb.append(", file=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
