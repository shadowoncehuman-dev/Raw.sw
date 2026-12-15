package defpackage;

import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ow extends xq0 {
    public int E;
    public int F;
    public pw G;

    public final void g(AttributeSet attributeSet) {
        pw pwVar = new pw();
        pwVar.s0 = 0;
        pwVar.t0 = true;
        pwVar.u0 = 0;
        pwVar.v0 = false;
        this.G = pwVar;
        ((xq0) this).A = pwVar;
        i();
    }

    public boolean getAllowsGoneWidget() {
        return this.G.t0;
    }

    public int getMargin() {
        return this.G.u0;
    }

    public int getType() {
        return this.E;
    }

    public final void h(or0 or0Var, boolean z) {
        int i = this.E;
        this.F = i;
        if (z) {
            if (i == 5) {
                this.F = 1;
            } else if (i == 6) {
                this.F = 0;
            }
        } else if (i == 5) {
            this.F = 0;
        } else if (i == 6) {
            this.F = 1;
        }
        if (or0Var instanceof pw) {
            ((pw) or0Var).s0 = this.F;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.G.t0 = z;
    }

    public void setDpMargin(int i) {
        this.G.u0 = (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i) {
        this.G.u0 = i;
    }

    public void setType(int i) {
        this.E = i;
    }
}
