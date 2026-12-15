package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class e48 {
    public static final h48 b;
    public final h48 a;

    static {
        v38 o38Var;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            o38Var = new u38();
        } else if (i >= 35) {
            o38Var = new t38();
        } else if (i >= 34) {
            o38Var = new s38();
        } else if (i >= 31) {
            o38Var = new r38();
        } else if (i >= 30) {
            o38Var = new q38();
        } else {
            o38Var = i >= 29 ? new o38() : new n38();
        }
        b = o38Var.b().a.a().a.b().a.c();
    }

    public e48(h48 h48Var) {
        this.a = h48Var;
    }

    public h48 a() {
        return this.a;
    }

    public h48 b() {
        return this.a;
    }

    public h48 c() {
        return this.a;
    }

    public List<Rect> e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e48)) {
            return false;
        }
        e48 e48Var = (e48) obj;
        return s() == e48Var.s() && r() == e48Var.r() && Objects.equals(m(), e48Var.m()) && Objects.equals(k(), e48Var.k()) && Objects.equals(g(), e48Var.g());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public yj1 g() {
        return null;
    }

    public n53 h(int i) {
        return n53.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(s()), Boolean.valueOf(r()), m(), k(), g());
    }

    public n53 i(int i) {
        if ((i & 8) == 0) {
            return n53.e;
        }
        p70.s("Unable to query the maximum insets for IME");
        return null;
    }

    public n53 j() {
        return m();
    }

    public n53 k() {
        return n53.e;
    }

    public n53 l() {
        return m();
    }

    public n53 m() {
        return n53.e;
    }

    public n53 n() {
        return m();
    }

    public h48 q(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean r() {
        return false;
    }

    public boolean s() {
        return false;
    }

    public boolean t(int i) {
        return true;
    }

    public void p() {
    }

    public void A(Rect[][] rectArr) {
    }

    public void d(View view) {
    }

    public void o(View view) {
    }

    public void u(ak1 ak1Var) {
    }

    public void v(n53[] n53VarArr) {
    }

    public void w(h48 h48Var) {
    }

    public void x(n53 n53Var) {
    }

    public void y(int i) {
    }

    public void z(Rect[][] rectArr) {
    }
}
