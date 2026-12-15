package defpackage;

import android.view.View;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.modules.toast.ToastModule;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class eh5 implements Runnable {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x = 1;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ eh5(int i, int i2, wx5 wx5Var, View view) {
        this.y = i;
        this.z = i2;
        this.A = wx5Var;
        this.B = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        int i2 = this.z;
        int i3 = this.y;
        Object obj = this.B;
        Object obj2 = this.A;
        switch (i) {
            case 0:
                PseudoSelectorManager.attach$lambda$3((PseudoSelectorManager) obj2, i3, i2, (PseudoSelectorCallback) obj);
                break;
            case 1:
                SurfaceMountingManager.a(i3, i2, (wx5) obj2, (View) obj);
                break;
            default:
                ToastModule.showWithGravity$lambda$1((ToastModule) obj2, (String) obj, i3, i2);
                break;
        }
    }

    public /* synthetic */ eh5(ToastModule toastModule, String str, int i, int i2) {
        this.A = toastModule;
        this.B = str;
        this.y = i;
        this.z = i2;
    }

    public /* synthetic */ eh5(PseudoSelectorManager pseudoSelectorManager, int i, int i2, PseudoSelectorCallback pseudoSelectorCallback) {
        this.A = pseudoSelectorManager;
        this.y = i;
        this.z = i2;
        this.B = pseudoSelectorCallback;
    }
}
