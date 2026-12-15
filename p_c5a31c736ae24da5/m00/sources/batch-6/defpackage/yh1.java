package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yh1 implements js5 {
    public final /* synthetic */ int x;
    public Object y;

    public yh1() {
        this.x = 4;
        this.y = z75.z;
    }

    public final z75 getPointerEvents() {
        int i = this.x;
        z75 z75Var = z75.B;
        z75 z75Var2 = z75.y;
        switch (i) {
            case 0:
                return ((uh1) this.y).getBlockGestures$react_native_screens_release() ? z75Var : z75Var2;
            case 1:
                return ((vh1) this.y).getBlockGestures$react_native_screens_release() ? z75Var : z75Var2;
            case 2:
                yh1 yh1Var = (yh1) this.y;
                return yh1Var != null ? yh1Var.getPointerEvents() : z75Var2;
            case 3:
                yh1 yh1Var2 = (yh1) this.y;
                return yh1Var2 != null ? yh1Var2.getPointerEvents() : z75Var2;
            default:
                return (z75) this.y;
        }
    }

    public /* synthetic */ yh1(ViewGroup viewGroup, int i) {
        this.x = i;
        this.y = viewGroup;
    }

    public /* synthetic */ yh1(int i) {
        this.x = i;
    }
}
