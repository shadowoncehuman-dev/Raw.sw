package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tw4 {
    public final Runnable a;
    public final dk b = new dk();
    public mw4 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public tw4(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? l70.h(new nw4(this, 0), new nw4(this, 1), new ow4(this, 0), new ow4(this, 1)) : new hf(2, new ow4(this, 2));
        }
    }

    public final void a(gr3 gr3Var, mw4 mw4Var) {
        mw4Var.getClass();
        ir3 ir3VarJ = gr3Var.j();
        if (ir3VarJ.d == vq3.x) {
            return;
        }
        mw4Var.y.add(new qw4(this, ir3VarJ, mw4Var));
        f();
        mw4Var.z = new sw4(0, this, tw4.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0);
    }

    public final rw4 b(mw4 mw4Var) {
        mw4Var.getClass();
        this.b.addLast(mw4Var);
        rw4 rw4Var = new rw4(this, mw4Var);
        mw4Var.y.add(rw4Var);
        f();
        mw4Var.z = new sw4(0, this, tw4.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        return rw4Var;
    }

    public final void c() {
        Object objPrevious;
        mw4 mw4Var = this.c;
        if (mw4Var == null) {
            dk dkVar = this.b;
            ListIterator listIterator = dkVar.listIterator(dkVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((mw4) objPrevious).x);
            mw4Var = (mw4) objPrevious;
        }
        this.c = null;
        if (mw4Var != null) {
            mw4Var.a();
        }
    }

    public final void d() {
        Object objPrevious;
        mw4 mw4Var = this.c;
        if (mw4Var == null) {
            dk dkVar = this.b;
            ListIterator listIterator = dkVar.listIterator(dkVar.a());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((mw4) objPrevious).x);
            mw4Var = (mw4) objPrevious;
        }
        this.c = null;
        if (mw4Var != null) {
            mw4Var.b();
        } else {
            this.a.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        if (z && !this.f) {
            r5.f(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            r5.g(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        boolean z2 = false;
        dk dkVar = this.b;
        if (dkVar == null || !dkVar.isEmpty()) {
            Iterator it = dkVar.iterator();
            while (it.hasNext()) {
                if (((mw4) it.next()).x) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
