package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class dc implements ValueAnimator.DurationScaleChangeListener {
    public final /* synthetic */ d68 a;

    public /* synthetic */ dc(d68 d68Var) {
        this.a = d68Var;
    }

    @Override // android.animation.ValueAnimator.DurationScaleChangeListener
    public final void onChanged(float f) {
        ((fc) this.a.z).g = f;
    }
}
