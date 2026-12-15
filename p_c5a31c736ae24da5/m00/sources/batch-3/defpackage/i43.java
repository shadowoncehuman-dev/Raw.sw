package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i43 implements i37 {
    public final ArrayList a;

    public i43(ArrayList arrayList) {
        q58.t("List of suppliers is empty!", !arrayList.isEmpty());
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i43) {
            return hl0.F(this.a, ((i43) obj).a);
        }
        return false;
    }

    public final Object get() {
        return new h43(this);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        t58 t58VarE0 = hl0.e0(this);
        t58VarE0.p(this.a, "list");
        return t58VarE0.toString();
    }
}
