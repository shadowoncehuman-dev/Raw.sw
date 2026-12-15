package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.swmansion.reanimated.pseudoSelectors.PseudoSelectorManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class bh5 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ PseudoSelectorManager y;

    public /* synthetic */ bh5(PseudoSelectorManager pseudoSelectorManager, int i) {
        this.x = i;
        this.y = pseudoSelectorManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        PseudoSelectorManager pseudoSelectorManager = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                PseudoSelectorManager.a(pseudoSelectorManager);
                break;
            default:
                PseudoSelectorManager.b(pseudoSelectorManager);
                break;
        }
    }
}
