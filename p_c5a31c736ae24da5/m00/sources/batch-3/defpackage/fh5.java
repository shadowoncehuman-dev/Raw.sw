package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import com.swmansion.reanimated.nativeProxy.PseudoSelectorCallback;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fh5 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public final /* synthetic */ Function1 x;
    public final /* synthetic */ vx5 y;
    public final /* synthetic */ PseudoSelectorCallback z;

    public /* synthetic */ fh5(Function1 function1, vx5 vx5Var, PseudoSelectorCallback pseudoSelectorCallback) {
        this.x = function1;
        this.y = vx5Var;
        this.z = pseudoSelectorCallback;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        PseudoSelectorManager.j(this.x, this.y, this.z, view, view2);
    }
}
