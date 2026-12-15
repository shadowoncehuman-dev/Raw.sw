package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kd4 {
    public final d74 a;
    public final n21 b;
    public final HashMap c;

    public kd4(Context context, n21 n21Var) {
        d74 d74Var = new d74(context, 22);
        this.c = new HashMap();
        this.a = d74Var;
        this.b = n21Var;
    }

    public final synchronized kf7 a(String str) {
        if (this.c.containsKey(str)) {
            return (kf7) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryQ = this.a.Q(str);
        if (cctBackendFactoryQ == null) {
            return null;
        }
        n21 n21Var = this.b;
        kf7 kf7VarCreate = cctBackendFactoryQ.create(new vt((Context) n21Var.x, (ck4) n21Var.y, (ck4) n21Var.z, str));
        this.c.put(str, kf7VarCreate);
        return kf7VarCreate;
    }
}
