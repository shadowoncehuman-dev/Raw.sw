package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class zg2 {
    public static final dh2 a = new dh2();
    public static final fh2 b;

    static {
        fh2 fh2Var = null;
        try {
            fh2Var = (fh2) jh2.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = fh2Var;
    }

    public static final void a(int i, ArrayList arrayList) {
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
