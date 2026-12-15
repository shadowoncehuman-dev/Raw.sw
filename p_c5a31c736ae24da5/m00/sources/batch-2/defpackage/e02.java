package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e02 implements vp5 {
    public final /* synthetic */ ArrayList a;

    public e02(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final void a(k50 k50Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((tr5) it.next()).d(k50Var);
        }
    }
}
