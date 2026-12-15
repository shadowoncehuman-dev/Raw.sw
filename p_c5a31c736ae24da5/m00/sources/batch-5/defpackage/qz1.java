package defpackage;

import android.app.Activity;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qz1 {
    public final mh a;
    public final LinkedHashSet b = new LinkedHashSet();

    public qz1(mh mhVar) {
        this.a = mhVar;
    }

    public final void a(String str) throws qv1 {
        str.getClass();
        mh mhVar = this.a;
        if (mhVar == null) {
            throw new qv1();
        }
        Activity activityI = mhVar.i();
        LinkedHashSet linkedHashSet = this.b;
        if (linkedHashSet.size() == 1 && linkedHashSet.contains(str)) {
            activityI.runOnUiThread(new e7(activityI, 4));
        }
        linkedHashSet.remove(str);
    }
}
