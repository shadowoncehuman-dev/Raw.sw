package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dd3 implements tu4 {
    public final /* synthetic */ int a;

    public /* synthetic */ dd3(int i) {
        this.a = i;
    }

    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new zr1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                uu4 uu4Var = (uu4) obj2;
                uu4Var.a(tg5.g, entry.getKey());
                uu4Var.a(tg5.h, entry.getValue());
                return;
            default:
                throw new zr1("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
