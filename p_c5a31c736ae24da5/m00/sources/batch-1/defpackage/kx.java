package defpackage;

import android.graphics.Rect;
import android.view.View;
import com.facebook.react.bridge.ReactContext;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class kx {
    public int a;
    public final Object b;
    public final Object c;

    public kx(ReactContext reactContext, int i) {
        reactContext.getClass();
        this.b = reactContext;
        this.a = i;
        this.c = t73.n(reactContext);
    }

    public static kx f(cx5 cx5Var, int i) {
        if (i == 0) {
            return new my4(cx5Var, 0);
        }
        if (i == 1) {
            return new my4(cx5Var, 1);
        }
        p70.s("invalid orientation");
        return null;
    }

    public abstract void e(w76 w76Var);

    public abstract void g(w76 w76Var);

    public abstract int h(View view);

    public abstract int i(View view);

    public abstract int j(View view);

    public abstract int k(View view);

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public abstract int o();

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract int s(View view);

    public abstract int t(View view);

    public abstract void u(int i);

    public abstract void v(w76 w76Var);

    public abstract void w(w76 w76Var);

    public abstract void x(w76 w76Var);

    public abstract void y(w76 w76Var);

    public abstract y8 z(w76 w76Var);

    public kx(String str, int i, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public kx(cx5 cx5Var) {
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = cx5Var;
    }

    public kx(eq1 eq1Var) {
        this.a = 0;
        this.c = new t81();
        this.b = eq1Var;
    }
}
