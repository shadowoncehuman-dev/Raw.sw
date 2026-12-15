package defpackage;

import com.facebook.react.bridge.Callback;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lj4 extends fj4 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lj4(int i, int i2, Object obj) {
        this.b = i2;
        this.c = i;
        this.d = obj;
    }

    public final void a(pj4 pj4Var) {
        int i = this.b;
        Object obj = this.d;
        int i2 = this.c;
        pj4Var.getClass();
        switch (i) {
            case 0:
                pj4Var.j(i2, (Callback) obj);
                break;
            default:
                pj4Var.q(i2, (aj4) obj);
                break;
        }
    }
}
