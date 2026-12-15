package defpackage;

import android.content.Context;
import android.view.View;
import com.swmansion.rnscreens.ScreenStackFragment;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gz0 extends oh6 {
    public jh6 H0;
    public View.OnClickListener I0;
    public final zp0 J0;

    public gz0(Context context, ScreenStackFragment screenStackFragment) {
        super(context);
        fz0 fz0Var = new fz0(0, this);
        zp0 zp0Var = new zp0();
        zp0Var.z = screenStackFragment;
        zp0Var.A = fz0Var;
        zp0Var.y = true;
        this.J0 = zp0Var;
        super.setOnSearchClickListener(new pi0(1, this));
        super.setOnCloseListener(new js(7, this));
        setMaxWidth(Integer.MAX_VALUE);
    }

    public final boolean getOverrideBackAction() {
        return this.J0.y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.p0) {
            return;
        }
        this.J0.d();
    }

    @Override // defpackage.oh6, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zp0 zp0Var = this.J0;
        if (zp0Var.x) {
            ((fz0) zp0Var.A).f();
            zp0Var.x = false;
        }
    }

    @Override // defpackage.oh6
    public void setOnCloseListener(jh6 jh6Var) {
        this.H0 = jh6Var;
    }

    @Override // defpackage.oh6
    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.I0 = onClickListener;
    }

    public final void setOverrideBackAction(boolean z) {
        this.J0.y = z;
    }

    public final void setText(String str) {
        str.getClass();
        r(str);
    }
}
