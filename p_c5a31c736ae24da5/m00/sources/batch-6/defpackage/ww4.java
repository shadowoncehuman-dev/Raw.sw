package defpackage;

import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ww4 extends qg2 {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ ww4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public final void a(kg2 kg2Var, to4 to4Var) {
        int i = this.a;
        Object obj = this.b;
        to4Var.getClass();
        switch (i) {
            case 0:
                ov ovVar = new ov(kg2Var);
                ovVar.p = true;
                ovVar.k(false, (h35) obj);
                ovVar.e(true, true);
                break;
            default:
                kg2Var.x(new ig2(kg2Var, ((StackScreenFragment) obj).t0.getScreenKey(), -1), false);
                break;
        }
    }
}
