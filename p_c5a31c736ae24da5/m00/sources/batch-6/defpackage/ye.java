package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ye {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Object g;

    public ye() {
        this.a = 2;
        this.d = false;
        this.e = false;
        this.f = true;
        this.b = null;
        this.c = dm1.c ? new dm1() : dm1.b;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.g;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.d) {
                    drawableMutate.setTintList((ColorStateList) this.b);
                }
                if (this.e) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        xe xeVar = (xe) this.g;
        Drawable checkMarkDrawable = xeVar.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.d) {
                    drawableMutate.setTintList((ColorStateList) this.b);
                }
                if (this.e) {
                    drawableMutate.setTintMode((PorterDuff.Mode) this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(xeVar.getDrawableState());
                }
                xeVar.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c() {
        s71 s71Var;
        r10 r10Var;
        if (this.d) {
            return;
        }
        dm1 dm1Var = (dm1) this.c;
        cm1 cm1Var = cm1.D;
        dm1Var.a(cm1Var);
        this.d = true;
        bm1 bm1Var = (bm1) this.b;
        if (bm1Var != null) {
            q1 q1Var = (q1) bm1Var;
            if (q1Var.f != null) {
                ej2.z();
                g12.a.getClass();
                if (vo4.l(2)) {
                    g12.m(q1.s, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(q1Var)), q1Var.h, q1Var.k ? "request already submitted" : "request needs submit");
                }
                q1Var.a.a(cm1Var);
                q58.v(q1Var.f, "Hierarchy cannot be null on attach");
                q1Var.b.g(q1Var);
                q1Var.j = true;
                if (!q1Var.k) {
                    boolean zL = vo4.l(2);
                    ej2.z();
                    b45 b45Var = (b45) q1Var;
                    ej2.z();
                    try {
                        ma4 ma4Var = b45Var.u;
                        if (ma4Var == null || (r10Var = b45Var.v) == null) {
                            ej2.z();
                            s71Var = null;
                        } else {
                            s71 s71Var2 = ma4Var.get(r10Var);
                            if (s71Var2 == null || ((bk0) s71Var2.J()).a0().c) {
                                ej2.z();
                                s71Var = s71Var2;
                            } else {
                                s71Var2.close();
                                ej2.z();
                                s71Var = null;
                            }
                        }
                        if (s71Var != null) {
                            ej2.z();
                            q1Var.m = null;
                            q1Var.k = true;
                            q1Var.l = false;
                            q1Var.a.a(cm1.P);
                            q1Var.o(q1Var.m, q1Var.d(s71Var));
                            synchronized (b45Var) {
                            }
                            q1Var.l(q1Var.h, q1Var.m, s71Var, 1.0f, true, true, true);
                            ej2.z();
                            ej2.z();
                        } else {
                            q1Var.a.a(cm1.G);
                            dm2 dm2Var = q1Var.f;
                            if (dm2Var != null) {
                                t12 t12Var = dm2Var.e;
                                if (t12Var.c(3) != null) {
                                    t12Var.O++;
                                    dm2Var.i(0.0f);
                                    t12Var.b();
                                    t12Var.a();
                                }
                            }
                            q1Var.k = true;
                            q1Var.l = false;
                            ej2.z();
                            g12.a.getClass();
                            if (zL) {
                                g12.n("controller %x: getDataSource", Integer.valueOf(System.identityHashCode(b45Var)), b45.class);
                            }
                            v21 v21Var = (v21) b45Var.w.get();
                            ej2.z();
                            q1Var.m = v21Var;
                            q1Var.o(v21Var, null);
                            if (zL) {
                                g12.m(q1.s, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(q1Var)), q1Var.h, Integer.valueOf(System.identityHashCode(q1Var.m)));
                            }
                            ((n1) q1Var.m).l(new o1(q1Var, q1Var.h, q1Var.m.b()), q1Var.c);
                            ej2.z();
                        }
                    } catch (Throwable th) {
                        ej2.z();
                        throw th;
                    }
                }
                ej2.z();
            }
        }
    }

    public void d() {
        if (this.e && this.f) {
            c();
        } else {
            e();
        }
    }

    public void e() {
        bm1 bm1Var;
        if (this.d) {
            dm1 dm1Var = (dm1) this.c;
            cm1 cm1Var = cm1.E;
            dm1Var.a(cm1Var);
            this.d = false;
            if (!f() || (bm1Var = (bm1) this.b) == null) {
                return;
            }
            q1 q1Var = (q1) bm1Var;
            ej2.z();
            g12.a.getClass();
            if (vo4.l(2)) {
                g12.l(q1.s, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(q1Var)), q1Var.h);
            }
            q1Var.a.a(cm1Var);
            q1Var.j = false;
            nc1 nc1Var = q1Var.b;
            nc1Var.getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                synchronized (nc1Var.y) {
                    try {
                        if (!((ArrayList) nc1Var.A).contains(q1Var)) {
                            ((ArrayList) nc1Var.A).add(q1Var);
                            boolean z = ((ArrayList) nc1Var.A).size() == 1;
                            if (z) {
                                ((Handler) nc1Var.z).post((c7) nc1Var.C);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                q1Var.m();
            }
            ej2.z();
        }
    }

    public boolean f() {
        bm1 bm1Var = (bm1) this.b;
        return bm1Var != null && ((q1) bm1Var).f == ((em1) this.g);
    }

    public void g(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.g;
        Context context = compoundButton.getContext();
        int[] iArr = fi5.m;
        zu4 zu4VarK = zu4.k(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        nw7.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) zu4VarK.z, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(l70.o(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(l70.o(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(l70.o(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(zu4VarK.d(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(zl1.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            zu4VarK.l();
        }
    }

    public void h(boolean z) {
        if (this.f == z) {
            return;
        }
        ((dm1) this.c).a(z ? cm1.N : cm1.O);
        this.f = z;
        d();
    }

    public void i(bm1 bm1Var) {
        dm1 dm1Var = (dm1) this.c;
        boolean z = this.d;
        if (z) {
            e();
        }
        if (f()) {
            dm1Var.a(cm1.A);
            bm1 bm1Var2 = (bm1) this.b;
            if (bm1Var2 != null) {
                ((b45) bm1Var2).r(null);
            }
        }
        this.b = bm1Var;
        if (bm1Var != null) {
            dm1Var.a(cm1.z);
            ((b45) ((bm1) this.b)).r((em1) this.g);
        } else {
            dm1Var.a(cm1.B);
        }
        if (z) {
            c();
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                t58 t58VarE0 = hl0.e0(this);
                t58VarE0.m("controllerAttached", this.d);
                t58VarE0.m("holderAttached", this.e);
                t58VarE0.m("drawableVisible", this.f);
                t58VarE0.p(((dm1) this.c).a.toString(), "events");
                return t58VarE0.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ye(TextView textView, int i) {
        this.a = i;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.g = textView;
    }
}
