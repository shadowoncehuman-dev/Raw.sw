package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ListView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class st5 extends r47 implements zq2 {
    public boolean l0;
    public boolean m0;
    public float n0;
    public final int o0;
    public float p0;
    public boolean q0;
    public boolean r0;
    public Boolean s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public st5(z97 z97Var) {
        super(z97Var);
        z97Var.getClass();
        this.o0 = ViewConfiguration.get(z97Var).getScaledTouchSlop();
    }

    @Override // defpackage.r47
    public final boolean a() {
        View childAt = getChildAt(0);
        if (childAt != null) {
            return childAt.canScrollVertically(-1);
        }
        View view = this.x;
        return view instanceof ListView ? ((ListView) view).canScrollList(-1) : view.canScrollVertically(-1);
    }

    public Boolean getHasChildPressedStateDelay() {
        return this.s0;
    }

    @Override // defpackage.r47, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.p0 = motionEvent.getX();
            this.q0 = false;
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.p0);
            if (this.q0 || fAbs > this.o0) {
                this.q0 = true;
                return false;
            }
        }
        if (!super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        hj7.C(this, motionEvent);
        this.r0 = true;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return true;
    }

    @Override // defpackage.r47, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.l0) {
            return;
        }
        this.l0 = true;
        setProgressViewOffset(this.n0);
        setRefreshing(this.m0);
    }

    @Override // defpackage.r47, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (motionEvent.getActionMasked() == 1 && this.r0) {
            hj7.B(this, motionEvent);
            this.r0 = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setHasChildPressedStateDelay(Boolean bool) {
        this.s0 = bool;
    }

    public final void setProgressViewOffset(float f) {
        this.n0 = f;
        if (this.l0) {
            int progressCircleDiameter = getProgressCircleDiameter();
            int iRound = Math.round(ak4.E(f)) - progressCircleDiameter;
            int iRound2 = Math.round(ak4.E(f + 64.0f)) - progressCircleDiameter;
            this.T = iRound;
            this.U = iRound2;
            this.g0 = true;
            l();
            this.z = false;
        }
    }

    @Override // defpackage.r47
    public void setRefreshing(boolean z) {
        this.m0 = z;
        if (this.l0) {
            super.setRefreshing(z);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        Boolean hasChildPressedStateDelay = getHasChildPressedStateDelay();
        return hasChildPressedStateDelay != null ? hasChildPressedStateDelay.booleanValue() : super.shouldDelayChildPressedState();
    }
}
