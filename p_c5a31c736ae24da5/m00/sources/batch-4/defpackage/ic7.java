package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ic7 extends q58 {
    public final kc7 e;
    public final Window.Callback f;
    public final u77 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final ArrayList k = new ArrayList();
    public final d97 l = new d97(2, this);

    public ic7(Toolbar toolbar, CharSequence charSequence, kf kfVar) {
        g36 g36Var = new g36(this);
        toolbar.getClass();
        kc7 kc7Var = new kc7(toolbar, false);
        this.e = kc7Var;
        kfVar.getClass();
        this.f = kfVar;
        kc7Var.k = kfVar;
        toolbar.setOnMenuItemClickListener(g36Var);
        if (!kc7Var.g) {
            kc7Var.h = charSequence;
            if ((kc7Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (kc7Var.g) {
                    nw7.q(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.g = new u77(this);
    }

    public final boolean C0() {
        return this.e.a.u();
    }

    public final void G(boolean z) {
        if (z == this.j) {
            return;
        }
        this.j = z;
        ArrayList arrayList = this.k;
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
    }

    public final int J() {
        return this.e.b;
    }

    public final void J0(ColorDrawable colorDrawable) {
        this.e.a.setBackground(colorDrawable);
    }

    public final void L0(boolean z) {
        int i = z ? 4 : 0;
        kc7 kc7Var = this.e;
        kc7Var.a((i & 4) | (kc7Var.b & (-5)));
    }

    public final void M0(float f) {
        Toolbar toolbar = this.e.a;
        WeakHashMap weakHashMap = nw7.a;
        toolbar.setElevation(0.0f);
    }

    public final Context N() {
        return this.e.a.getContext();
    }

    public final void N0(Drawable drawable) {
        kc7 kc7Var = this.e;
        kc7Var.f = drawable;
        int i = kc7Var.b & 4;
        Toolbar toolbar = kc7Var.a;
        if (i == 0) {
            toolbar.setNavigationIcon(null);
            return;
        }
        if (drawable == null) {
            drawable = kc7Var.o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void P0(CharSequence charSequence) {
        kc7 kc7Var = this.e;
        kc7Var.g = true;
        Toolbar toolbar = kc7Var.a;
        kc7Var.h = charSequence;
        if ((kc7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (kc7Var.g) {
                nw7.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void Q0(CharSequence charSequence) {
        kc7 kc7Var = this.e;
        if (kc7Var.g) {
            return;
        }
        Toolbar toolbar = kc7Var.a;
        kc7Var.h = charSequence;
        if ((kc7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (kc7Var.g) {
                nw7.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final boolean W() {
        kc7 kc7Var = this.e;
        Toolbar toolbar = kc7Var.a;
        d97 d97Var = this.l;
        toolbar.removeCallbacks(d97Var);
        Toolbar toolbar2 = kc7Var.a;
        WeakHashMap weakHashMap = nw7.a;
        toolbar2.postOnAnimation(d97Var);
        return true;
    }

    public final Menu j1() {
        boolean z = this.i;
        kc7 kc7Var = this.e;
        if (!z) {
            b40 b40Var = new b40(11, this);
            ax5 ax5Var = new ax5(this);
            Toolbar toolbar = kc7Var.a;
            toolbar.n0 = b40Var;
            toolbar.o0 = ax5Var;
            ActionMenuView actionMenuView = toolbar.x;
            if (actionMenuView != null) {
                actionMenuView.R = b40Var;
                actionMenuView.S = ax5Var;
            }
            this.i = true;
        }
        return kc7Var.a.getMenu();
    }

    public final void w0() {
        this.e.a.removeCallbacks(this.l);
    }

    public final boolean x() {
        v6 v6Var;
        ActionMenuView actionMenuView = this.e.a.x;
        return (actionMenuView == null || (v6Var = actionMenuView.Q) == null || !v6Var.d()) ? false : true;
    }

    public final boolean x0(int i, KeyEvent keyEvent) {
        Menu menuJ1 = j1();
        if (menuJ1 == null) {
            return false;
        }
        menuJ1.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuJ1.performShortcut(i, keyEvent, 0);
    }

    public final boolean y0(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            C0();
        }
        return true;
    }

    public final boolean z() {
        mb4 mb4Var;
        ec7 ec7Var = this.e.a.m0;
        if (ec7Var == null || (mb4Var = ec7Var.y) == null) {
            return false;
        }
        if (ec7Var == null) {
            mb4Var = null;
        }
        if (mb4Var == null) {
            return true;
        }
        mb4Var.collapseActionView();
        return true;
    }

    public final void t0() {
    }

    public final void K0(boolean z) {
    }

    public final void O0(boolean z) {
    }
}
