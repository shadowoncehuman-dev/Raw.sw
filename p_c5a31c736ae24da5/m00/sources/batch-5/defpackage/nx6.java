package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class nx6 {
    public static final nx6 d;
    public final Map a;
    public final Map b;
    public final Map c;

    static {
        er1 er1Var = er1.x;
        d = new nx6(er1Var, er1Var, er1Var);
    }

    public nx6(Map map, Map map2, Map map3) {
        this.a = map;
        this.b = map2;
        this.c = map3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nx6)) {
            return false;
        }
        nx6 nx6Var = (nx6) obj;
        return this.a.equals(nx6Var.a) && this.b.equals(nx6Var.b) && this.c.equals(nx6Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StackHeaderToolbarMenuGroupMetadata(itemGroupMap=" + this.a + ", groupSingleSelection=" + this.b + ", groupMemberItems=" + this.c + ")";
    }
}
