package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h48 {
    public static final h48 b;
    public final e48 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = c48.w;
        } else if (i >= 30) {
            b = a48.v;
        } else {
            b = e48.b;
        }
    }

    public h48(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new d48(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new c48(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new b48(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new a48(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new z38(this, windowInsets);
        } else if (i >= 28) {
            this.a = new y38(this, windowInsets);
        } else {
            this.a = new x38(this, windowInsets);
        }
    }

    public static n53 e(n53 n53Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, n53Var.a - i);
        int iMax2 = Math.max(0, n53Var.b - i2);
        int iMax3 = Math.max(0, n53Var.c - i3);
        int iMax4 = Math.max(0, n53Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? n53Var : n53.c(iMax, iMax2, iMax3, iMax4);
    }

    public static h48 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        h48 h48Var = new h48(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = nw7.a;
            h48 h48VarA = gw7.a(view);
            e48 e48Var = h48Var.a;
            e48Var.w(h48VarA);
            View rootView = view.getRootView();
            e48Var.d(rootView);
            e48Var.o(rootView);
            e48Var.p();
            e48Var.y(view.getWindowSystemUiVisibility());
        }
        return h48Var;
    }

    public final int a() {
        return this.a.m().d;
    }

    public final int b() {
        return this.a.m().a;
    }

    public final int c() {
        return this.a.m().c;
    }

    public final int d() {
        return this.a.m().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h48) {
            return Objects.equals(this.a, ((h48) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        e48 e48Var = this.a;
        if (e48Var instanceof w38) {
            return ((w38) e48Var).c;
        }
        return null;
    }

    public final int hashCode() {
        e48 e48Var = this.a;
        if (e48Var == null) {
            return 0;
        }
        return e48Var.hashCode();
    }

    public h48() {
        this.a = new e48(this);
    }
}
