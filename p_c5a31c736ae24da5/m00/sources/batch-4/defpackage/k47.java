package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k47 extends ua1 {
    public int h;
    public int i = -1;
    public final /* synthetic */ SwipeDismissBehavior j;

    public k47(SwipeDismissBehavior swipeDismissBehavior) {
        this.j = swipeDismissBehavior;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0050 */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 */
    /* JADX WARN: Code duplicated, block: B:32:0x005d */
    /* JADX WARN: Code duplicated, block: B:33:0x005f */
    /* JADX WARN: Code duplicated, block: B:35:0x0065 */
    public final void A(View view, float f, float f2) {
        int i;
        int left;
        int i2;
        this.i = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.j;
        if (f != 0.0f) {
            boolean z2 = view.getLayoutDirection() == 1;
            int i3 = swipeDismissBehavior.d;
            if (i3 != 2 && (i3 != 0 ? i3 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i = this.h;
            } else {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.h;
                    if (left < i2) {
                        i = this.h - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.h - width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.h) >= Math.round(view.getWidth() * 0.5f)) {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i2 = this.h;
                    if (left < i2) {
                        i = this.h - width;
                    } else {
                        i = i2 + width;
                    }
                } else {
                    i = this.h - width;
                }
                z = true;
            } else {
                i = this.h;
            }
        }
        if (swipeDismissBehavior.a.p(i, view.getTop())) {
            view.postOnAnimation(new jl2(swipeDismissBehavior, view, z));
        }
    }

    public final boolean H(View view, int i) {
        int i2 = this.i;
        return (i2 == -1 || i2 == i) && this.j.w(view);
    }

    public final int e(View view, int i) {
        int width;
        int width2;
        boolean z = view.getLayoutDirection() == 1;
        int i2 = this.j.d;
        if (i2 == 0) {
            width = this.h;
            if (z) {
                width -= view.getWidth();
                width2 = this.h;
            } else {
                width2 = view.getWidth() + width;
            }
        } else {
            int i3 = this.h;
            if (i2 != 1) {
                width = i3 - view.getWidth();
                width2 = this.h + view.getWidth();
            } else if (z) {
                width2 = view.getWidth() + i3;
                width = i3;
            } else {
                width = i3 - view.getWidth();
                width2 = this.h;
            }
        }
        return Math.min(Math.max(width, i), width2);
    }

    public final int f(View view, int i) {
        return view.getTop();
    }

    public final int l(View view) {
        return view.getWidth();
    }

    public final void x(View view, int i) {
        this.i = i;
        this.h = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.j;
            swipeDismissBehavior.c = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.c = false;
        }
    }

    public final void z(View view, int i, int i2) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.j;
        float f = width * swipeDismissBehavior.e;
        float width2 = view.getWidth() * swipeDismissBehavior.f;
        float fAbs = Math.abs(i - this.h);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    public final void y(int i) {
    }
}
