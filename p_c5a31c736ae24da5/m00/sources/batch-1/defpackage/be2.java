package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class be2 {
    public final FrameLayout a;
    public float b = -1.0f;
    public Integer c;
    public boolean d;
    public boolean e;
    public am6 f;
    public ColorStateList g;
    public final boolean h;

    public be2(FrameLayout frameLayout) {
        this.a = frameLayout;
        this.h = Build.VERSION.SDK_INT >= 33;
    }

    public final void a(m34 m34Var) {
        if (this.g == null) {
            this.g = m34Var.y.c;
        }
        Integer num = this.c;
        if (num == null) {
            m34Var.q(this.g);
        } else {
            m34Var.q(ColorStateList.valueOf(num.intValue()));
        }
    }

    public final void b(m34 m34Var) {
        FrameLayout frameLayout = this.a;
        if (frameLayout == null) {
            return;
        }
        if (this.f == null) {
            this.f = m34Var.i();
        }
        float f = this.b;
        if (f == -1.0f) {
            am6 am6Var = this.f;
            if (am6Var != null) {
                m34Var.setShapeAppearanceModel(am6Var);
                return;
            }
            return;
        }
        float fK = ve2.k(frameLayout, f);
        am6 am6VarI = this.f;
        if (am6VarI == null) {
            am6VarI = m34Var.i();
            am6VarI.getClass();
        }
        zl6 zl6VarJ = am6VarI.j();
        zl6VarJ.a = ek8.l(0);
        zl6VarJ.e = new b1(fK);
        zl6VarJ.b = ek8.l(0);
        zl6VarJ.f = new b1(fK);
        m34Var.setShapeAppearanceModel(zl6VarJ.a());
    }
}
