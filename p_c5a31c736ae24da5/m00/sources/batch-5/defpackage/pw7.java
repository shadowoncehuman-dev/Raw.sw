package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pw7 implements Interpolator {
    public final /* synthetic */ qw7 a;

    public pw7(qw7 qw7Var) {
        this.a = qw7Var;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.a.w.getInterpolation(f);
    }
}
