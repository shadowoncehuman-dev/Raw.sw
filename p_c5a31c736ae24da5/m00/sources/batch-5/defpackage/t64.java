package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class t64 {
    public static final Object b = new Object();
    public static final HashMap c = new HashMap();
    public final l74 a;

    public t64(Context context, String str, q55 q55Var, e33 e33Var, e33 e33Var2, e33 e33Var3, wo4 wo4Var, Bundle bundle, Bundle bundle2, n10 n10Var, boolean z, boolean z2) {
        synchronized (b) {
            HashMap map = c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.a = new l74(this, context, str, q55Var, e33Var, e33Var2, e33Var3, wo4Var, bundle, bundle2, n10Var, z, z2);
    }

    public final void a() {
        try {
            synchronized (b) {
                c.remove(this.a.i);
            }
            this.a.r();
        } catch (Exception unused) {
        }
    }
}
