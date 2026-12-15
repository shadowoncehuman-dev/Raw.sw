package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yf2 extends AnimationSet implements Runnable {
    public boolean A;
    public boolean B;
    public final ViewGroup x;
    public final View y;
    public boolean z;

    public yf2(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.B = true;
        this.x = viewGroup;
        this.y = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.B = true;
        if (this.z) {
            return !this.A;
        }
        if (!super.getTransformation(j, transformation)) {
            this.z = true;
            mx4.a(this.x, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.z;
        ViewGroup viewGroup = this.x;
        if (z || !this.B) {
            viewGroup.endViewTransition(this.y);
            this.A = true;
        } else {
            this.B = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.B = true;
        if (this.z) {
            return !this.A;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.z = true;
            mx4.a(this.x, this);
        }
        return true;
    }
}
