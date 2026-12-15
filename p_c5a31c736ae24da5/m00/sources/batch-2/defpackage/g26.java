package defpackage;

import java.math.RoundingMode;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g26 {
    public final List A;
    public final List B;
    public final List C;
    public final rl5 D;
    public final ue2 x;
    public final e33 y;
    public final long z;

    public g26(ue2 ue2Var, List list, oi6 oi6Var, List list2, List list3, List list4) {
        t78.g(!list.isEmpty());
        this.x = ue2Var;
        this.y = e33.k(list);
        this.A = list2 == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list2);
        this.B = list3;
        this.C = list4;
        this.D = oi6Var.a(this);
        long j = oi6Var.c;
        long j2 = oi6Var.b;
        String str = sq7.a;
        this.z = sq7.W(j, 1000000L, j2, RoundingMode.DOWN);
    }

    public abstract String a();

    public abstract z11 b();

    public abstract rl5 d();
}
