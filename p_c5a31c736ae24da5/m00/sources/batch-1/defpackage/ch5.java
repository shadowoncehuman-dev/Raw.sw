package defpackage;

import android.view.MotionEvent;
import android.view.View;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ch5 implements View.OnTouchListener {
    public final /* synthetic */ PseudoSelectorManager x;
    public final /* synthetic */ View y;

    public /* synthetic */ ch5(PseudoSelectorManager pseudoSelectorManager, View view) {
        this.x = pseudoSelectorManager;
        this.y = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return PseudoSelectorManager.i(this.x, this.y, view, motionEvent);
    }
}
