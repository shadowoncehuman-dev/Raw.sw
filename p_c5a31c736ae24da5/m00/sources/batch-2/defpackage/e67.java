package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e67 {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public e67(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = str;
        this.b = map;
        this.c = abstractSet;
        this.d = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e67)) {
            return false;
        }
        e67 e67Var = (e67) obj;
        if (!this.a.equals(e67Var.a) || !this.b.equals(e67Var.b) || !t73.d(this.c, e67Var.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = e67Var.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(ml6.o(gl0.W0(this.b.values(), new y94(22))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(ml6.o(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        sb.append(ml6.o(set != null ? gl0.W0(set, new y94(23)) : dr1.x));
        sb.append("\n            |}\n        ");
        return n17.U(sb.toString());
    }
}
