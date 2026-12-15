package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rd7 {
    public static final String c;
    public static final String d;
    public final md7 a;
    public final e33 b;

    static {
        String str = sq7.a;
        c = Integer.toString(0, 36);
        d = Integer.toString(1, 36);
    }

    public rd7(md7 md7Var, List list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= md7Var.a)) {
            a66.a();
            throw null;
        }
        this.a = md7Var;
        this.b = e33.k(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rd7.class == obj.getClass()) {
            rd7 rd7Var = (rd7) obj;
            if (this.a.equals(rd7Var.a) && this.b.equals(rd7Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public rd7(md7 md7Var, int i) {
        this(md7Var, e33.o(Integer.valueOf(i)));
    }
}
