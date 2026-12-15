package com.swmansion.reanimated.pseudoSelectors;

import android.view.MotionEvent;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final /* synthetic */ class PseudoSelectorManager$hover$1 extends yk2 implements Function2 {
    public PseudoSelectorManager$hover$1(Object obj) {
        super(2, obj, PseudoSelectorManager.class, "onWindowPressTouch", "onWindowPressTouch(Landroid/view/ViewGroup;Landroid/view/MotionEvent;)V", 0);
    }

    public final void invoke(ViewGroup viewGroup, MotionEvent motionEvent) {
        motionEvent.getClass();
        ((PseudoSelectorManager) ((hb0) this).receiver).onWindowPressTouch(viewGroup, motionEvent);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ViewGroup) obj, (MotionEvent) obj2);
        return Unit.INSTANCE;
    }
}
