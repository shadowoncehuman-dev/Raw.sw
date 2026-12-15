package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gc4 implements ih7 {
    public final List a;

    public gc4(List list) {
        this.a = list;
    }

    @Override // defpackage.ih7
    public final hh7 a(lh7 lh7Var) throws te4 {
        lh7Var.getClass();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                return ((ih7) it.next()).a(lh7Var);
            } catch (te4 unused) {
            }
        }
        throw new te4(lh7Var);
    }
}
