package defpackage;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c40 extends ua1 {
    public final /* synthetic */ int h;
    public final /* synthetic */ fu0 i;

    public /* synthetic */ c40(fu0 fu0Var, int i) {
        this.h = i;
        this.i = fu0Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8 */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd */
    /* JADX WARN: Code duplicated, block: B:58:0x00e6 */
    @Override // defpackage.ua1
    public final void A(View view, float f, float f2) {
        int i = this.h;
        int i2 = 3;
        fu0 fu0Var = this.i;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) fu0Var;
                if (f2 < 0.0f) {
                    if (!bottomSheetBehavior.b) {
                        int top = view.getTop();
                        SystemClock.uptimeMillis();
                        if (top > bottomSheetBehavior.F) {
                            i2 = 6;
                        }
                    }
                } else if (bottomSheetBehavior.J && bottomSheetBehavior.U(view, f2)) {
                    if (Math.abs(f) >= Math.abs(f2) || f2 <= bottomSheetBehavior.d) {
                        if (view.getTop() > (bottomSheetBehavior.G() + bottomSheetBehavior.W) / 2) {
                            i2 = 5;
                        } else if (!bottomSheetBehavior.b && Math.abs(view.getTop() - bottomSheetBehavior.G()) >= Math.abs(view.getTop() - bottomSheetBehavior.F)) {
                            i2 = 6;
                        }
                    } else {
                        i2 = 5;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top2 = view.getTop();
                    if (!bottomSheetBehavior.b) {
                        int i3 = bottomSheetBehavior.F;
                        if (top2 < i3) {
                            if (top2 >= Math.abs(top2 - bottomSheetBehavior.H)) {
                            }
                        } else if (Math.abs(top2 - i3) >= Math.abs(top2 - bottomSheetBehavior.H)) {
                            i2 = 4;
                        }
                        i2 = 6;
                    } else if (Math.abs(top2 - bottomSheetBehavior.E) >= Math.abs(top2 - bottomSheetBehavior.H)) {
                        i2 = 4;
                    }
                } else {
                    if (!bottomSheetBehavior.b) {
                        int top3 = view.getTop();
                        if (Math.abs(top3 - bottomSheetBehavior.F) < Math.abs(top3 - bottomSheetBehavior.H)) {
                            i2 = 6;
                        }
                    }
                    i2 = 4;
                }
                bottomSheetBehavior.V(i2, view, true);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) fu0Var;
                if (!sideSheetBehavior.a.E(f)) {
                    if (sideSheetBehavior.a.Q(view, f)) {
                        if (sideSheetBehavior.a.H(f, f2) || sideSheetBehavior.a.G(view)) {
                            i2 = 5;
                        }
                    } else if (f == 0.0f || Math.abs(f) <= Math.abs(f2)) {
                        int left = view.getLeft();
                        if (Math.abs(left - sideSheetBehavior.a.u()) >= Math.abs(left - sideSheetBehavior.a.v())) {
                            i2 = 5;
                        }
                    } else {
                        i2 = 5;
                    }
                }
                sideSheetBehavior.z(i2, view, true);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0060 */
    @Override // defpackage.ua1
    public final boolean H(View view, int i) {
        WeakReference weakReference;
        WeakReference weakReference2;
        int i2 = this.h;
        fu0 fu0Var = this.i;
        switch (i2) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) fu0Var;
                int i3 = bottomSheetBehavior.O;
                if (i3 != 1 && !bottomSheetBehavior.h0) {
                    if (i3 == 3 && bottomSheetBehavior.e0 == i) {
                        View view2 = null;
                        if (bottomSheetBehavior.e) {
                            WeakReference weakReference3 = bottomSheetBehavior.g0;
                            if (weakReference3 != null) {
                                view2 = (View) weakReference3.get();
                            }
                        } else {
                            ArrayList arrayList = bottomSheetBehavior.a0;
                            if (!arrayList.isEmpty()) {
                                view2 = (View) ((WeakReference) arrayList.get(0)).get();
                            }
                        }
                        if (view2 == null || !view2.canScrollVertically(-1)) {
                            SystemClock.uptimeMillis();
                            weakReference = bottomSheetBehavior.X;
                            if (weakReference != null) {
                                return true;
                            }
                        }
                    } else {
                        SystemClock.uptimeMillis();
                        weakReference = bottomSheetBehavior.X;
                        if (weakReference != null && weakReference.get() == view) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) fu0Var;
                return (sideSheetBehavior.h == 1 || (weakReference2 = sideSheetBehavior.p) == null || weakReference2.get() != view) ? false : true;
        }
    }

    @Override // defpackage.ua1
    public final int e(View view, int i) {
        switch (this.h) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.i;
                return to.c(i, sideSheetBehavior.a.y(), sideSheetBehavior.a.x());
        }
    }

    @Override // defpackage.ua1
    public final int f(View view, int i) {
        switch (this.h) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return to.c(i, ((BottomSheetBehavior) this.i).G(), m());
            default:
                return view.getTop();
        }
    }

    @Override // defpackage.ua1
    public int l(View view) {
        switch (this.h) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.i;
                return sideSheetBehavior.l + sideSheetBehavior.o;
            default:
                return super.l(view);
        }
    }

    @Override // defpackage.ua1
    public int m() {
        switch (this.h) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.i;
                return bottomSheetBehavior.J ? bottomSheetBehavior.W : bottomSheetBehavior.H;
            default:
                return super.m();
        }
    }

    @Override // defpackage.ua1
    public final void y(int i) {
        int i2 = this.h;
        fu0 fu0Var = this.i;
        switch (i2) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) fu0Var;
                    if (bottomSheetBehavior.L) {
                        bottomSheetBehavior.T(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) fu0Var;
                    if (sideSheetBehavior.g) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
        }
    }

    @Override // defpackage.ua1
    public final void z(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3 = this.h;
        fu0 fu0Var = this.i;
        switch (i3) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                ((BottomSheetBehavior) fu0Var).C(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) fu0Var;
                WeakReference weakReference = sideSheetBehavior.q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.a.c0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.a.f(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw pa3.f(it);
                }
                return;
        }
    }
}
