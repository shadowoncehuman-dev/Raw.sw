package defpackage;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k48 extends qx4 {
    public final WindowInsetsController c;
    public final d66 d;
    public final Window e;

    public k48(Window window, d66 d66Var) {
        this.c = p38.e(window);
        this.d = d66Var;
        this.e = window;
    }

    public final void F(int i) {
        if ((i & 8) != 0) {
            ((c8) this.d.x).a();
        }
        p38.u(this.c, i & (-9));
    }

    public boolean H() {
        Window window = this.e;
        if (window != null) {
            return (window.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }
        p38.q(this.c);
        return (p38.b(this.c) & 8) != 0;
    }

    public void J(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                V(16);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.c;
        if (z) {
            p38.j(windowInsetsController, 16, 16);
        } else {
            p38.i(windowInsetsController, 16);
        }
    }

    public void K(boolean z) {
        Window window = this.e;
        if (window != null) {
            if (!z) {
                V(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = this.c;
        if (z) {
            p38.j(windowInsetsController, 8, 8);
        } else {
            p38.i(windowInsetsController, 8);
        }
    }

    public void S() {
        Window window = this.e;
        if (window == null) {
            p38.h(this.c);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        V(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 4096);
    }

    public final void T(int i) {
        if ((i & 8) != 0) {
            ((c8) this.d.x).b();
        }
        p38.r(this.c, i & (-9));
    }

    public final void V(int i) {
        View decorView = this.e.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
