package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import com.swmansion.rnscreens.ScreenFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l47 extends Animation {
    public final /* synthetic */ int x;
    public final Object y;

    public l47(ScreenFragment screenFragment) {
        this.x = 2;
        screenFragment.getClass();
        this.y = screenFragment;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ((r47) obj).setAnimationProgress(f);
                break;
            case 1:
                ((r47) obj).setAnimationProgress(1.0f - f);
                break;
            default:
                transformation.getClass();
                super.applyTransformation(f, transformation);
                ScreenFragment screenFragment = (ScreenFragment) obj;
                screenFragment.c0(!(((uf2) screenFragment).x >= 7), f);
                break;
        }
    }

    public /* synthetic */ l47(r47 r47Var, int i) {
        this.x = i;
        this.y = r47Var;
    }
}
