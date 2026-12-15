package defpackage;

import android.graphics.Rect;
import android.widget.FrameLayout;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class dz7 {
    public final double a = ak4.c.virtualViewPrerenderRatio();
    public final Rect b = new Rect();
    public final Rect c = new Rect();
    public final Rect d = new Rect();
    public final FrameLayout e;

    public dz7(FrameLayout frameLayout) {
        this.e = frameLayout;
    }

    public abstract Collection a();

    public void b(xu5 xu5Var) {
        a().add(xu5Var);
        d(xu5Var);
    }

    public void c(xu5 xu5Var) {
        a().remove(xu5Var);
    }

    public abstract void d(xu5 xu5Var);
}
