package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vt extends ax0 {
    public final Context a;
    public final ck4 b;
    public final ck4 c;
    public final String d;

    public vt(Context context, ck4 ck4Var, ck4 ck4Var2, String str) {
        if (context == null) {
            of7.p("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (ck4Var == null) {
            of7.p("Null wallClock");
            throw null;
        }
        this.b = ck4Var;
        if (ck4Var2 == null) {
            of7.p("Null monotonicClock");
            throw null;
        }
        this.c = ck4Var2;
        if (str != null) {
            this.d = str;
        } else {
            of7.p("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ax0) {
            vt vtVar = (vt) ((ax0) obj);
            if (this.a.equals(vtVar.a) && this.b.equals(vtVar.b) && this.c.equals(vtVar.c) && this.d.equals(vtVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return bv0.j(sb, this.d, "}");
    }
}
