package defpackage;

import com.swmansion.rnscreens.gamma.stack.screen.StackScreenFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n8 extends qg2 {
    public final StackScreenFragment a;
    public final int b;
    public final boolean c;

    public n8(StackScreenFragment stackScreenFragment, int i, boolean z) {
        this.a = stackScreenFragment;
        this.b = i;
        this.c = z;
    }

    @Override // defpackage.qg2
    public final void a(kg2 kg2Var, to4 to4Var) {
        to4Var.getClass();
        ov ovVar = new ov(kg2Var);
        ovVar.p = true;
        boolean z = this.c;
        StackScreenFragment stackScreenFragment = this.a;
        if (z) {
            String screenKey = stackScreenFragment.t0.getScreenKey();
            if (!ovVar.h) {
                a66.m("This FragmentTransaction is not allowed to be added to the back stack.");
                return;
            } else {
                ovVar.g = true;
                ovVar.i = screenKey;
            }
        }
        ovVar.h(this.b, stackScreenFragment, null, 1);
        kg2 kg2Var2 = ((uf2) stackScreenFragment).Q;
        if (kg2Var2 != null && kg2Var2 != ovVar.r) {
            p70.f(stackScreenFragment, "Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment ");
        } else {
            ovVar.b(new yg2(8, stackScreenFragment));
            ovVar.e(true, true);
        }
    }
}
