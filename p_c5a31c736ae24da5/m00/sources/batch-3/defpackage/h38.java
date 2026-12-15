package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import expo.modules.notifications.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h38 implements View.OnApplyWindowInsetsListener {
    public final f38 a;
    public h48 b;

    public h38(View view, f38 f38Var) {
        h48 h48VarB;
        this.a = f38Var;
        WeakHashMap weakHashMap = nw7.a;
        h48 h48VarA = gw7.a(view);
        if (h48VarA != null) {
            int i = Build.VERSION.SDK_INT;
            h48VarB = (i >= 36 ? new u38(h48VarA) : i >= 35 ? new t38(h48VarA) : i >= 34 ? new s38(h48VarA) : i >= 31 ? new r38(h48VarA) : i >= 30 ? new q38(h48VarA) : i >= 29 ? new o38(h48VarA) : new n38(h48VarA)).b();
        } else {
            h48VarB = null;
        }
        this.b = h48VarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = h48.g(view, windowInsets);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        h48 h48VarG = h48.g(view, windowInsets);
        e48 e48Var = h48VarG.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = nw7.a;
            this.b = gw7.a(view);
        }
        if (this.b == null) {
            this.b = h48VarG;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            f38 f38VarJ = i38.j(view);
            if (f38VarJ == null || !Objects.equals(f38VarJ.mDispachedInsets, h48VarG)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                h48 h48Var = this.b;
                int i = 1;
                while (i <= 512) {
                    n53 n53VarH = e48Var.h(i);
                    n53 n53VarH2 = h48Var.a.h(i);
                    int i2 = n53VarH.a;
                    int i3 = n53VarH.d;
                    int i4 = n53VarH.c;
                    int i5 = n53VarH.b;
                    int i6 = n53VarH2.a;
                    int i7 = n53VarH2.d;
                    int i8 = n53VarH2.c;
                    int i9 = n53VarH2.b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr[0] = iArr[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = h48VarG;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    h48 h48Var2 = this.b;
                    if ((i10 & 8) != 0) {
                        interpolator = i38.e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = i38.f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = i38.g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? i38.h : null;
                    }
                    m38 m38Var = new m38(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    m38Var.a.e(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(m38Var.a.b());
                    n53 n53VarH3 = e48Var.h(i12);
                    n53 n53VarH4 = h48Var2.a.h(i12);
                    int iMin = Math.min(n53VarH3.a, n53VarH4.a);
                    int i13 = n53VarH3.b;
                    int i14 = n53VarH4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = n53VarH3.c;
                    int i16 = n53VarH4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = n53VarH3.d;
                    int i18 = n53VarH4.d;
                    e38 e38Var = new e38(n53.c(iMin, iMin2, iMin3, Math.min(i17, i18)), n53.c(Math.max(n53VarH3.a, n53VarH4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
                    i38.g(view, m38Var, h48VarG, false);
                    duration.addUpdateListener(new g38(m38Var, h48VarG, h48Var2, i12, view));
                    duration.addListener(new ue7(m38Var, view, 2));
                    mx4.a(view, new rd0(view, m38Var, e38Var, duration, 3, false));
                    this.b = h48VarG;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
