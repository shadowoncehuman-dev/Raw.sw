package defpackage;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qx5 implements Runnable {
    public Interpolator A;
    public boolean B;
    public boolean C;
    public final /* synthetic */ RecyclerView D;
    public int x;
    public int y;
    public OverScroller z;

    public qx5(RecyclerView recyclerView) {
        this.D = recyclerView;
        tw5 tw5Var = RecyclerView.c1;
        this.A = tw5Var;
        this.B = false;
        this.C = false;
        this.z = new OverScroller(recyclerView.getContext(), tw5Var);
    }

    public final void a(int i, int i2) {
        RecyclerView recyclerView = this.D;
        recyclerView.setScrollState(2);
        this.y = 0;
        this.x = 0;
        Interpolator interpolator = this.A;
        tw5 tw5Var = RecyclerView.c1;
        if (interpolator != tw5Var) {
            this.A = tw5Var;
            this.z = new OverScroller(recyclerView.getContext(), tw5Var);
        }
        this.z.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.B) {
            this.C = true;
            return;
        }
        RecyclerView recyclerView = this.D;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = nw7.a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i, int i2, int i3, Interpolator interpolator) {
        RecyclerView recyclerView = this.D;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            i3 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.c1;
        }
        if (this.A != interpolator) {
            this.A = interpolator;
            this.z = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.y = 0;
        this.x = 0;
        recyclerView.setScrollState(2);
        this.z.startScroll(0, 0, i, i2, i4);
        b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        RecyclerView recyclerView = this.D;
        int[] iArr = recyclerView.P0;
        if (recyclerView.K == null) {
            recyclerView.removeCallbacks(this);
            this.z.abortAnimation();
            return;
        }
        this.C = false;
        this.B = true;
        recyclerView.n();
        OverScroller overScroller = this.z;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i6 = currX - this.x;
            int i7 = currY - this.y;
            this.x = currX;
            this.y = currY;
            int iM = RecyclerView.m(i6, recyclerView.h0, recyclerView.j0, recyclerView.getWidth());
            int iM2 = RecyclerView.m(i7, recyclerView.i0, recyclerView.k0, recyclerView.getHeight());
            int[] iArr2 = recyclerView.P0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.s(iM, iM2, 1, iArr2, null)) {
                iM -= iArr[0];
                iM2 -= iArr[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(iM, iM2);
            }
            if (recyclerView.J != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.b0(iM, iM2, iArr);
                int i8 = iArr[0];
                int i9 = iArr[1];
                int i10 = iM - i8;
                int i11 = iM2 - i9;
                zr3 zr3Var = recyclerView.K.e;
                if (zr3Var != null && !zr3Var.d && zr3Var.e) {
                    int iB = recyclerView.D0.b();
                    if (iB == 0) {
                        zr3Var.i();
                    } else if (zr3Var.a >= iB) {
                        zr3Var.a = iB - 1;
                        zr3Var.g(i8, i9);
                    } else {
                        zr3Var.g(i8, i9);
                    }
                }
                i = i10;
                i3 = i8;
                i2 = i11;
                i4 = i9;
            } else {
                i = iM;
                i2 = iM2;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.M.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.P0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.t(i3, i4, i, i2, null, 1, iArr3);
            int i12 = i - iArr[0];
            int i13 = i2 - iArr[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.u(i3, i4);
            }
            if (!RecyclerView.d(recyclerView)) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i12 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i13 != 0));
            zr3 zr3Var2 = recyclerView.K.e;
            if ((zr3Var2 == null || !zr3Var2.d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i12 < 0) {
                        i5 = -currVelocity;
                    } else {
                        i5 = i12 > 0 ? currVelocity : 0;
                    }
                    if (i13 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i13 <= 0) {
                        currVelocity = 0;
                    }
                    if (i5 < 0) {
                        recyclerView.w();
                        if (recyclerView.h0.isFinished()) {
                            recyclerView.h0.onAbsorb(-i5);
                        }
                    } else if (i5 > 0) {
                        recyclerView.x();
                        if (recyclerView.j0.isFinished()) {
                            recyclerView.j0.onAbsorb(i5);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.y();
                        if (recyclerView.i0.isFinished()) {
                            recyclerView.i0.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.v();
                        if (recyclerView.k0.isFinished()) {
                            recyclerView.k0.onAbsorb(currVelocity);
                        }
                    }
                    if (i5 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = nw7.a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                if (RecyclerView.a1) {
                    zg0 zg0Var = recyclerView.C0;
                    int[] iArr4 = (int[]) zg0Var.c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    zg0Var.d = 0;
                }
            } else {
                b();
                ml2 ml2Var = recyclerView.B0;
                if (ml2Var != null) {
                    ml2Var.a(recyclerView, i3, i4);
                }
            }
        }
        zr3 zr3Var3 = recyclerView.K.e;
        if (zr3Var3 != null && zr3Var3.d) {
            zr3Var3.g(0, 0);
        }
        this.B = false;
        if (!this.C) {
            recyclerView.setScrollState(0);
            recyclerView.h0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = nw7.a;
            recyclerView.postOnAnimation(this);
        }
    }
}
