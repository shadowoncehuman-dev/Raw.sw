package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class my4 extends kx {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ my4(cx5 cx5Var, int i) {
        super(cx5Var);
        this.d = i;
    }

    public final int h(View view) {
        int right;
        int i;
        int i2 = this.d;
        Object obj = ((kx) this).b;
        switch (i2) {
            case 0:
                dx5 dx5Var = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                right = view.getRight() + ((dx5) view.getLayoutParams()).b.right;
                i = ((ViewGroup.MarginLayoutParams) dx5Var).rightMargin;
                break;
            default:
                dx5 dx5Var2 = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                right = view.getBottom() + ((dx5) view.getLayoutParams()).b.bottom;
                i = ((ViewGroup.MarginLayoutParams) dx5Var2).bottomMargin;
                break;
        }
        return right + i;
    }

    public final int i(View view) {
        int iA;
        int i;
        int i2 = this.d;
        Object obj = ((kx) this).b;
        switch (i2) {
            case 0:
                dx5 dx5Var = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                iA = cx5.A(view) + ((ViewGroup.MarginLayoutParams) dx5Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dx5Var).rightMargin;
                break;
            default:
                dx5 dx5Var2 = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                iA = cx5.z(view) + ((ViewGroup.MarginLayoutParams) dx5Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dx5Var2).bottomMargin;
                break;
        }
        return iA + i;
    }

    public final int j(View view) {
        int iZ;
        int i;
        int i2 = this.d;
        Object obj = ((kx) this).b;
        switch (i2) {
            case 0:
                dx5 dx5Var = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                iZ = cx5.z(view) + ((ViewGroup.MarginLayoutParams) dx5Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) dx5Var).bottomMargin;
                break;
            default:
                dx5 dx5Var2 = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                iZ = cx5.A(view) + ((ViewGroup.MarginLayoutParams) dx5Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) dx5Var2).rightMargin;
                break;
        }
        return iZ + i;
    }

    public final int k(View view) {
        int left;
        int i;
        int i2 = this.d;
        Object obj = ((kx) this).b;
        switch (i2) {
            case 0:
                dx5 dx5Var = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                left = view.getLeft() - ((dx5) view.getLayoutParams()).b.left;
                i = ((ViewGroup.MarginLayoutParams) dx5Var).leftMargin;
                break;
            default:
                dx5 dx5Var2 = (dx5) view.getLayoutParams();
                ((cx5) obj).getClass();
                left = view.getTop() - ((dx5) view.getLayoutParams()).b.top;
                i = ((ViewGroup.MarginLayoutParams) dx5Var2).topMargin;
                break;
        }
        return left - i;
    }

    public final int l() {
        switch (this.d) {
            case 0:
                return ((cx5) ((kx) this).b).n;
            default:
                return ((cx5) ((kx) this).b).o;
        }
    }

    public final int m() {
        int i;
        int iF;
        int i2 = this.d;
        Object obj = ((kx) this).b;
        switch (i2) {
            case 0:
                cx5 cx5Var = (cx5) obj;
                i = cx5Var.n;
                iF = cx5Var.F();
                break;
            default:
                cx5 cx5Var2 = (cx5) obj;
                i = cx5Var2.o;
                iF = cx5Var2.D();
                break;
        }
        return i - iF;
    }

    public final int n() {
        switch (this.d) {
            case 0:
                return ((cx5) ((kx) this).b).F();
            default:
                return ((cx5) ((kx) this).b).D();
        }
    }

    public final int o() {
        switch (this.d) {
            case 0:
                return ((cx5) ((kx) this).b).l;
            default:
                return ((cx5) ((kx) this).b).m;
        }
    }

    public final int p() {
        switch (this.d) {
            case 0:
                return ((cx5) ((kx) this).b).m;
            default:
                return ((cx5) ((kx) this).b).l;
        }
    }

    public final int q() {
        switch (this.d) {
            case 0:
                return ((cx5) ((kx) this).b).E();
            default:
                return ((cx5) ((kx) this).b).G();
        }
    }

    public final int r() {
        int iE;
        int iF;
        int i = this.d;
        Object obj = ((kx) this).b;
        switch (i) {
            case 0:
                cx5 cx5Var = (cx5) obj;
                iE = cx5Var.n - cx5Var.E();
                iF = cx5Var.F();
                break;
            default:
                cx5 cx5Var2 = (cx5) obj;
                iE = cx5Var2.o - cx5Var2.G();
                iF = cx5Var2.D();
                break;
        }
        return iE - iF;
    }

    public final int s(View view) {
        int i = this.d;
        Object obj = ((kx) this).c;
        Object obj2 = ((kx) this).b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((cx5) obj2).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((cx5) obj2).K(view, rect2);
                return rect2.bottom;
        }
    }

    public final int t(View view) {
        int i = this.d;
        Object obj = ((kx) this).c;
        Object obj2 = ((kx) this).b;
        switch (i) {
            case 0:
                Rect rect = (Rect) obj;
                ((cx5) obj2).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((cx5) obj2).K(view, rect2);
                return rect2.top;
        }
    }

    public final void u(int i) {
        switch (this.d) {
            case 0:
                ((cx5) ((kx) this).b).O(i);
                break;
            default:
                ((cx5) ((kx) this).b).P(i);
                break;
        }
    }
}
