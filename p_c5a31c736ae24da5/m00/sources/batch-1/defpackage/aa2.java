package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class aa2 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ View x;
    public final /* synthetic */ ba2 y;

    public aa2(ba2 ba2Var, View view) {
        this.y = ba2Var;
        this.x = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        hl0.N().post(new jl2(this, this, 9, false));
    }
}
