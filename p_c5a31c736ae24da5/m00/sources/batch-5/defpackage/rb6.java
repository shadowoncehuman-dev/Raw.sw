package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class rb6 extends uu5 implements lw4, ViewTreeObserver.OnPreDrawListener {
    public boolean A;
    public zz6 B;
    public ub6 C;
    public m53 D;
    public WeakReference x;
    public ep1 y;
    public ep1 z;

    public final h48 c(View view, h48 h48Var) {
        v38 o38Var;
        boolean z;
        view.getClass();
        e48 e48Var = h48Var.a;
        n53 n53VarH = e48Var.h(647);
        n53VarH.getClass();
        boolean zEquals = n53VarH.equals(this.z);
        m53 m53Var = m53.y;
        m53 m53Var2 = m53.x;
        if (!zEquals) {
            this.z = new ep1(n53VarH.a, n53VarH.b, n53VarH.c, n53VarH.d);
            m53 m53Var3 = this.D;
            m53Var3.getClass();
            if (m53Var3 == m53Var2 || m53Var3 == m53Var) {
                this.A = true;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            o38Var = new u38(h48Var);
        } else if (i >= 35) {
            o38Var = new t38(h48Var);
        } else if (i >= 34) {
            o38Var = new s38(h48Var);
        } else if (i >= 31) {
            o38Var = new r38(h48Var);
        } else if (i >= 30) {
            o38Var = new q38(h48Var);
        } else {
            o38Var = i >= 29 ? new o38(h48Var) : new n38(h48Var);
        }
        m53 m53Var4 = this.D;
        m53Var4.getClass();
        if (m53Var4 == m53Var2 || m53Var4 == m53Var) {
            n53 n53VarH2 = e48Var.h(519);
            n53VarH2.getClass();
            n53 n53VarI = i(n53VarH2);
            n53 n53VarH3 = e48Var.h(128);
            n53VarH3.getClass();
            n53 n53VarI2 = i(n53VarH3);
            boolean zEquals2 = n53VarI2.equals(n53.e);
            o38Var.d(519, n53VarI);
            o38Var.d(128, n53VarI2);
            z = zEquals2;
        } else {
            z = false;
        }
        h48 h48VarB = o38Var.b();
        h48VarB.getClass();
        if (i >= 30 || !z) {
            return h48VarB;
        }
        h48 h48VarA = h48VarB.a.a();
        h48VarA.getClass();
        return h48VarA;
    }

    public final zz6 getStateWrapper() {
        return this.B;
    }

    public final n53 i(n53 n53Var) {
        ub6 ub6Var = this.C;
        return n53.c(ub6Var != null ? ub6Var.a : false ? 0 : n53Var.a, ub6Var != null ? ub6Var.b : false ? 0 : n53Var.b, ub6Var != null ? ub6Var.c : false ? 0 : n53Var.c, ub6Var != null ? ub6Var.d : false ? 0 : n53Var.d);
    }

    public final void j() {
        m53 m53Var = this.D;
        m53Var.getClass();
        ep1 ep1Var = ep1.e;
        m53 m53Var2 = m53.x;
        ep1 ep1Var2 = (m53Var == m53Var2 || m53Var == m53.z) ? this.y : ep1Var;
        m53 m53Var3 = this.D;
        m53Var3.getClass();
        if (m53Var3 == m53Var2 || m53Var3 == m53.y) {
            ep1Var = this.z;
        }
        ep1Var2.getClass();
        ep1Var.getClass();
        float fMax = Math.max(ep1Var2.a, ep1Var.a);
        float fMax2 = Math.max(ep1Var2.b, ep1Var.b);
        float fMax3 = Math.max(ep1Var2.c, ep1Var.c);
        float fMax4 = Math.max(ep1Var2.d, ep1Var.d);
        zz6 stateWrapper = getStateWrapper();
        if (stateWrapper != null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("left", ve2.u(this, fMax));
            writableMapCreateMap.putDouble("top", ve2.u(this, fMax2));
            writableMapCreateMap.putDouble("right", ve2.u(this, fMax3));
            writableMapCreateMap.putDouble("bottom", ve2.u(this, fMax4));
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putMap("insets", writableMapCreateMap);
            stateWrapper.updateState(writableMapCreateMap2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        getViewTreeObserver().addOnPreDrawListener(this);
        ViewParent parent = getParent();
        while (parent != null && !(parent instanceof k67)) {
            parent = parent.getParent();
        }
        k67 k67Var = parent instanceof k67 ? (k67) parent : null;
        if (k67Var == null) {
            super.onAttachedToWindow();
            return;
        }
        k67Var.setOnInterfaceInsetsChangeListener(this);
        this.x = new WeakReference(k67Var);
        this.y = k67Var.getInterfaceInsets();
        j();
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        k67 k67Var = (k67) this.x.get();
        if (k67Var != null && t73.d(k67Var.P, this)) {
            k67Var.P = null;
            k67Var.H.removeOnLayoutChangeListener(k67Var);
        }
        getViewTreeObserver().removeOnPreDrawListener(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean z = false;
        if (this.A) {
            this.A = false;
            j();
            z = true;
        }
        if (z) {
            requestLayout();
        }
        return !z;
    }

    public final void setEdges(ub6 ub6Var) {
        ub6Var.getClass();
        this.C = ub6Var;
        requestApplyInsets();
        this.A = true;
    }

    public final void setInsetType(m53 m53Var) {
        m53Var.getClass();
        this.D = m53Var;
        requestApplyInsets();
        this.A = true;
    }

    public final void setStateWrapper(zz6 zz6Var) {
        this.B = zz6Var;
    }
}
