package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class wc0 implements dk2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ wc0(ni4 ni4Var, mi4 mi4Var) {
        this.x = 1;
        this.y = ni4Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        Object obj4 = this.y;
        switch (i) {
            case 0:
                ((i1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                ni4 ni4Var = (ni4) obj4;
                ni4.G.set(ni4Var, null);
                ni4Var.i(null);
                break;
            default:
                ((wi6) obj4).c();
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ wc0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
