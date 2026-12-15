package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class al4 implements cl4 {
    public float A;
    public final int B;
    public final fl4 x;
    public final fo5 y;
    public float z;

    public al4(fl4 fl4Var, fo5 fo5Var) {
        fo5Var.getClass();
        this.x = fl4Var;
        this.y = fo5Var;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(fo5Var.getContext());
        this.B = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
    }

    @Override // defpackage.cl4
    public final boolean a() {
        return true;
    }

    @Override // defpackage.cl4
    public final boolean b(List list, fl4 fl4Var) {
        list.getClass();
        return true;
    }

    @Override // defpackage.cl4
    public final boolean c(MotionEvent motionEvent) {
        return true;
    }

    @Override // defpackage.cl4
    public final boolean d() {
        return true;
    }

    @Override // defpackage.cl4
    public final boolean g() {
        return false;
    }

    @Override // defpackage.cl4
    public final void i(MotionEvent motionEvent) {
        this.x.a(false);
        this.y.onTouchEvent(motionEvent);
        this.z = motionEvent.getX();
        this.A = motionEvent.getY();
    }

    @Override // defpackage.cl4
    public final Boolean j(mm2 mm2Var) {
        mm2Var.getClass();
        if (mm2Var instanceof fl4) {
            return null;
        }
        return Boolean.valueOf(!(mm2Var instanceof uj5));
    }

    @Override // defpackage.cl4
    public final boolean k(boolean z) {
        return false;
    }

    @Override // defpackage.cl4
    public final Boolean l(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // defpackage.cl4
    public final void m(MotionEvent motionEvent) {
        if (dr0.a(motionEvent.getY(), this.A, motionEvent.getY() - this.A, (motionEvent.getX() - this.z) * (motionEvent.getX() - this.z)) < this.B) {
            this.y.j();
        }
    }

    @Override // defpackage.cl4
    public final void f(fl4 fl4Var) {
    }

    @Override // defpackage.cl4
    public final void e(fl4 fl4Var, int i) {
    }
}
