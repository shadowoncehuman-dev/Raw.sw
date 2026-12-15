package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iq3 extends un2 {
    public final /* synthetic */ int f;
    public final SideSheetBehavior g;

    public /* synthetic */ iq3(SideSheetBehavior sideSheetBehavior, int i) {
        this.f = i;
        this.g = sideSheetBehavior;
    }

    public final int A(View view) {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return view.getRight() + sideSheetBehavior.o;
            default:
                return view.getLeft() - sideSheetBehavior.o;
        }
    }

    public final int B(CoordinatorLayout coordinatorLayout) {
        switch (this.f) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    public final int C() {
        switch (this.f) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    public final boolean E(float f) {
        switch (this.f) {
            case 0:
                return f > 0.0f;
            default:
                return f < 0.0f;
        }
    }

    public final boolean G(View view) {
        switch (this.f) {
            case 0:
                return view.getRight() < (u() - v()) / 2;
            default:
                return view.getLeft() > (u() + this.g.m) / 2;
        }
    }

    public final boolean H(float f, float f2) {
        switch (this.f) {
            case 0:
                return Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f;
            default:
                return Math.abs(f) > Math.abs(f2) && Math.abs(f) > 500.0f;
        }
    }

    public final boolean Q(View view, float f) {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return Math.abs((f * sideSheetBehavior.k) + ((float) view.getLeft())) > 0.5f;
            default:
                return Math.abs((f * sideSheetBehavior.k) + ((float) view.getRight())) > 0.5f;
        }
    }

    public final void b0(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.f) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    public final void c0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int i3 = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i3) {
            case 0:
                if (i <= sideSheetBehavior.m) {
                    marginLayoutParams.leftMargin = i2;
                }
                break;
            default:
                int i4 = sideSheetBehavior.m;
                if (i <= i4) {
                    marginLayoutParams.rightMargin = i4 - i;
                }
                break;
        }
    }

    public final int e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final float f(int i) {
        switch (this.f) {
            case 0:
                float fV = v();
                return (i - fV) / (u() - fV);
            default:
                float f = this.g.m;
                return (f - i) / (f - u());
        }
    }

    public final int q(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    public final int u() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }

    public final int v() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    public final int x() {
        int i = this.f;
        SideSheetBehavior sideSheetBehavior = this.g;
        switch (i) {
            case 0:
                return sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    public final int y() {
        switch (this.f) {
            case 0:
                return -this.g.l;
            default:
                return u();
        }
    }
}
