package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u95 implements s95, Serializable {
    public final List x;

    public u95(List list) {
        this.x = list;
    }

    public final boolean apply(Object obj) {
        int i = 0;
        while (true) {
            List list = this.x;
            if (i >= list.size()) {
                return true;
            }
            if (!((s95) list.get(i)).apply(obj)) {
                return false;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u95) {
            return this.x.equals(((u95) obj).x);
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode() + 306654252;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Predicates.and(");
        boolean z = true;
        for (Object obj : this.x) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }
}
