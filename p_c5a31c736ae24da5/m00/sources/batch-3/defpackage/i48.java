package defpackage;

import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i48 extends qx4 {
    public final Window c;
    public final d66 d;

    public i48(Window window, d66 d66Var) {
        this.c = window;
        this.d = d66Var;
    }

    public final void F(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    V(4);
                } else if (i2 == 2) {
                    V(2);
                } else if (i2 == 8) {
                    ((c8) this.d.x).a();
                }
            }
        }
    }

    public final boolean H() {
        return (this.c.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }

    public final void K(boolean z) {
        if (!z) {
            W(8192);
            return;
        }
        Window window = this.c;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        V(8192);
    }

    public final void S() {
        this.c.getDecorView().setTag(356039078, 2);
        W(2048);
        V(4096);
    }

    public final void T(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    W(4);
                    this.c.clearFlags(1024);
                } else if (i2 == 2) {
                    W(2);
                } else if (i2 == 8) {
                    ((c8) this.d.x).b();
                }
            }
        }
    }

    public final void V(int i) {
        View decorView = this.c.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public final void W(int i) {
        View decorView = this.c.getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }
}
