package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class f26 extends g26 {
    public final rl5 E;
    public final rr5 F;

    public f26(ue2 ue2Var, e33 e33Var, ni6 ni6Var, ArrayList arrayList, List list, List list2) {
        super(ue2Var, e33Var, ni6Var, arrayList, list, list2);
        Uri.parse(((bz) e33Var.get(0)).a);
        long j = ni6Var.e;
        rl5 rl5Var = j <= 0 ? null : new rl5(ni6Var.d, null, j);
        this.E = rl5Var;
        this.F = rl5Var == null ? new rr5(29, new rl5(0L, null, -1L)) : null;
    }

    public final String a() {
        return null;
    }

    public final z11 b() {
        return this.F;
    }

    public final rl5 d() {
        return this.E;
    }
}
