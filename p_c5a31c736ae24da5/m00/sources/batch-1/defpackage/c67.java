package defpackage;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c67 {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public c67(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c67)) {
            return false;
        }
        c67 c67Var = (c67) obj;
        if (t73.d(this.a, c67Var.a) && t73.d(this.b, c67Var.b) && t73.d(this.c, c67Var.c) && t73.d(this.d, c67Var.d)) {
            return t73.d(this.e, c67Var.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + d37.g(dr0.c(dr0.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.c);
        sb.append("',\n            |   columnNames = {");
        n17.S(gl0.H0(gl0.V0(this.d), ",", null, null, null, 62));
        n17.S("},");
        Unit unit = Unit.INSTANCE;
        sb.append(unit);
        sb.append("\n            |   referenceColumnNames = {");
        n17.S(gl0.H0(gl0.V0(this.e), ",", null, null, null, 62));
        n17.S(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return n17.S(n17.U(sb.toString()));
    }
}
