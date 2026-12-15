package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.UIManagerModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qb6 extends uu5 implements ViewTreeObserver.OnPreDrawListener {
    public View A;
    public zz6 B;
    public yb6 x;
    public dp1 y;
    public tb6 z;

    public final zz6 getStateWrapper() {
        return this.B;
    }

    public final void i() {
        dp1 dp1Var = this.y;
        if (dp1Var != null) {
            tb6 tb6Var = this.z;
            if (tb6Var == null) {
                sb6 sb6Var = sb6.y;
                tb6Var = new tb6(sb6Var, sb6Var, sb6Var, sb6Var);
            }
            zz6 stateWrapper = getStateWrapper();
            if (stateWrapper != null) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putMap("insets", ua1.i(dp1Var));
                stateWrapper.updateState(writableMapCreateMap);
            } else {
                vb6 vb6Var = new vb6(dp1Var, this.x, tb6Var);
                UIManagerModule uIManagerModule = (UIManagerModule) t73.q(this).getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.setViewLocalData(getId(), vb6Var);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View view;
        dp1 dp1VarO;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent == 0) {
                view = this;
                break;
            } else {
                if (parent instanceof mb6) {
                    view = (View) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.A = view;
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.addOnPreDrawListener(this);
        }
        View view2 = this.A;
        if (view2 == null || (dp1VarO = eo7.o(view2)) == null || t73.d(this.y, dp1VarO)) {
            return;
        }
        this.y = dp1VarO;
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        View view = this.A;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
        this.A = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        dp1 dp1VarO;
        View view = this.A;
        boolean z = false;
        if (view != null && (dp1VarO = eo7.o(view)) != null && !t73.d(this.y, dp1VarO)) {
            this.y = dp1VarO;
            i();
            z = true;
        }
        if (z) {
            requestLayout();
        }
        return !z;
    }

    public final void setEdges(tb6 tb6Var) {
        tb6Var.getClass();
        this.z = tb6Var;
        i();
    }

    public final void setMode(yb6 yb6Var) {
        yb6Var.getClass();
        this.x = yb6Var;
        i();
    }

    public final void setStateWrapper(zz6 zz6Var) {
        this.B = zz6Var;
    }
}
