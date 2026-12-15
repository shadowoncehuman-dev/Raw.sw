package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class y82 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z82 b;

    public /* synthetic */ y82(z82 z82Var, int i) {
        this.a = i;
        this.b = z82Var;
    }

    public final boolean a(Object obj) {
        boolean zContains;
        int i = this.a;
        z82 z82Var = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                zContains = z82Var.y.contains(str);
                break;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                zContains = z82Var.y.contains(entry.getKey());
                break;
        }
        return !zContains;
    }
}
