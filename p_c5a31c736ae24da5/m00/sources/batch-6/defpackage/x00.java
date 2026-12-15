package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class x00 extends tx7 {
    public Executor b;
    public f66 c;
    public dk8 d;
    public r57 e;
    public ba5 f;
    public s58 g;
    public w00 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public gi4 p;
    public gi4 q;
    public gi4 r;
    public gi4 s;
    public gi4 t;
    public gi4 v;
    public gi4 x;
    public gi4 y;
    public int j = 0;
    public boolean u = true;
    public int w = 0;

    public static void h(gi4 gi4Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            gi4Var.i(obj);
        } else {
            gi4Var.g(obj);
        }
    }

    public final int c() {
        if (this.d != null) {
            return this.e != null ? 15 : 255;
        }
        return 0;
    }

    public final void d(i00 i00Var) {
        if (this.q == null) {
            this.q = new gi4();
        }
        h(this.q, i00Var);
    }

    public final void e(CharSequence charSequence) {
        if (this.y == null) {
            this.y = new gi4();
        }
        h(this.y, charSequence);
    }

    public final void f(int i) {
        if (this.x == null) {
            this.x = new gi4();
        }
        h(this.x, Integer.valueOf(i));
    }

    public final void g(boolean z) {
        if (this.t == null) {
            this.t = new gi4();
        }
        h(this.t, Boolean.valueOf(z));
    }
}
