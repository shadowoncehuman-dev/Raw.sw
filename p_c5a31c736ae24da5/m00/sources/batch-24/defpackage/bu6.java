package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class bu6 {
    public static final LinkedHashSet a;
    public static final uh0 b;

    static {
        List<nf2> listT = hl0.T(new nf2[]{gf3.a, gf3.h, gf3.i, gf3.c, gf3.d, gf3.f});
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (nf2 nf2Var : listT) {
            nf2Var.getClass();
            linkedHashSet.add(new uh0(nf2Var.b(), nf2Var.a.f()));
        }
        a = linkedHashSet;
        nf2 nf2Var2 = gf3.g;
        nf2Var2.getClass();
        b = new uh0(nf2Var2.b(), nf2Var2.a.f());
    }
}
