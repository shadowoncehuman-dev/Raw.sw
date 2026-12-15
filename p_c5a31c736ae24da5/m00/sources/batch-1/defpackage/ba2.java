package defpackage;

import android.view.View;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ba2 implements ni2 {
    public final Set x = Collections.newSetFromMap(new WeakHashMap());
    public volatile boolean y;

    @Override // defpackage.ni2
    public final void a(xf2 xf2Var) {
        if (!this.y && this.x.add(xf2Var)) {
            View decorView = xf2Var.getWindow().getDecorView();
            decorView.getViewTreeObserver().addOnDrawListener(new aa2(this, decorView));
        }
    }
}
