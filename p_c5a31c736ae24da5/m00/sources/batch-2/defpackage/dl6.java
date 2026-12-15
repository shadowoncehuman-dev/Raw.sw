package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dl6 {
    public final ik6 a;
    public final List b;
    public final List c;
    public final List d;

    public dl6(ik6 ik6Var, List list, List list2, List list3) {
        this.a = ik6Var;
        this.b = list;
        this.c = list2;
        this.d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl6)) {
            return false;
        }
        dl6 dl6Var = (dl6) obj;
        return this.a.equals(dl6Var.a) && this.b.equals(dl6Var.b) && this.c.equals(dl6Var.c) && this.d.equals(dl6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + d37.g(d37.g(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "SessionWithChildren(session=" + this.a + ", metrics=" + this.b + ", logs=" + this.c + ", crashReports=" + this.d + ")";
    }
}
