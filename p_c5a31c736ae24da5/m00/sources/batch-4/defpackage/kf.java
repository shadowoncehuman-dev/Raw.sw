package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class kf implements Window.Callback {
    public boolean A;
    public boolean B;
    public final /* synthetic */ qf C;
    public final Window.Callback x;
    public u77 y;
    public boolean z;

    public kf(qf qfVar, Window.Callback callback) {
        this.C = qfVar;
        if (callback != null) {
            this.x = callback;
        } else {
            p70.s("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.z = true;
            callback.onContentChanged();
        } finally {
            this.z = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.x.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.x.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        z28.a(this.x, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.x.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.A;
        Window.Callback callback = this.x;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.C.v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.x.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            qf qfVar = this.C;
            qfVar.B();
            q58 q58Var = qfVar.K;
            if (q58Var == null || !q58Var.x0(keyCode, keyEvent)) {
                pf pfVar = qfVar.j0;
                if (pfVar == null || !qfVar.G(pfVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (qfVar.j0 == null) {
                        pf pfVarA = qfVar.A(0);
                        qfVar.H(pfVarA, keyEvent);
                        boolean zG = qfVar.G(pfVarA, keyEvent.getKeyCode(), keyEvent);
                        pfVarA.k = false;
                        if (zG) {
                        }
                    }
                    return false;
                }
                pf pfVar2 = qfVar.j0;
                if (pfVar2 != null) {
                    pfVar2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.x.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.x.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.x.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.x.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.x.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.x.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.z) {
            this.x.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof jb4)) {
            return this.x.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        u77 u77Var = this.y;
        if (u77Var != null) {
            View view = i == 0 ? new View(((ic7) u77Var.x).e.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.x.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.x.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.x.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            qf qfVar = this.C;
            qfVar.B();
            q58 q58Var = qfVar.K;
            if (q58Var != null) {
                q58Var.G(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.B) {
            this.x.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        qf qfVar = this.C;
        if (i == 108) {
            qfVar.B();
            q58 q58Var = qfVar.K;
            if (q58Var != null) {
                q58Var.G(false);
                return;
            }
            return;
        }
        if (i == 0) {
            pf pfVarA = qfVar.A(i);
            if (pfVarA.m) {
                qfVar.t(pfVarA, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        a38.a(this.x, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        jb4 jb4Var = menu instanceof jb4 ? (jb4) menu : null;
        if (i == 0 && jb4Var == null) {
            return false;
        }
        if (jb4Var != null) {
            jb4Var.x = true;
        }
        u77 u77Var = this.y;
        if (u77Var != null && i == 0) {
            ic7 ic7Var = (ic7) u77Var.x;
            if (!ic7Var.h) {
                ic7Var.e.l = true;
                ic7Var.h = true;
            }
        }
        boolean zOnPreparePanel = this.x.onPreparePanel(i, view, menu);
        if (jb4Var != null) {
            jb4Var.x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        jb4 jb4Var = this.C.A(0).h;
        if (jb4Var != null) {
            d(list, jb4Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return y28.a(this.x, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.x.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.x.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        qf qfVar = this.C;
        Context context = qfVar.H;
        if (!qfVar.V || i != 0) {
            return y28.b(this.x, callback, i);
        }
        fk6 fk6Var = new fk6();
        fk6Var.y = context;
        fk6Var.x = callback;
        fk6Var.z = new ArrayList();
        fk6Var.A = new np6(0);
        lr7 lr7Var = qfVar.Q;
        if (lr7Var != null) {
            lr7Var.b();
        }
        d74 d74Var = new d74(qfVar, 4, fk6Var);
        qfVar.B();
        q58 q58Var = qfVar.K;
        if (q58Var != null) {
            qfVar.Q = q58Var.R0(d74Var);
        }
        if (qfVar.Q == null) {
            cy7 cy7Var = qfVar.U;
            if (cy7Var != null) {
                cy7Var.b();
            }
            lr7 lr7Var2 = qfVar.Q;
            if (lr7Var2 != null) {
                lr7Var2.b();
            }
            if (qfVar.R == null) {
                if (qfVar.f0) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        ot0 ot0Var = new ot0(context, 0);
                        ot0Var.getTheme().setTo(themeNewTheme);
                        context = ot0Var;
                    }
                    qfVar.R = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    qfVar.S = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    qfVar.S.setContentView(qfVar.R);
                    qfVar.S.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    qfVar.R.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    qfVar.S.setHeight(-2);
                    qfVar.T = new df(qfVar, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) qfVar.X.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        qfVar.B();
                        q58 q58Var2 = qfVar.K;
                        Context contextN = q58Var2 != null ? q58Var2.N() : null;
                        if (contextN != null) {
                            context = contextN;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        qfVar.R = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (qfVar.R != null) {
                cy7 cy7Var2 = qfVar.U;
                if (cy7Var2 != null) {
                    cy7Var2.b();
                }
                qfVar.R.e();
                Context context2 = qfVar.R.getContext();
                ActionBarContextView actionBarContextView = qfVar.R;
                my6 my6Var = new my6();
                my6Var.A = context2;
                my6Var.B = actionBarContextView;
                my6Var.C = d74Var;
                jb4 jb4Var = new jb4(actionBarContextView.getContext());
                jb4Var.l = 1;
                my6Var.F = jb4Var;
                jb4Var.e = my6Var;
                if (((fk6) d74Var.y).M(my6Var, jb4Var)) {
                    my6Var.j();
                    qfVar.R.c(my6Var);
                    qfVar.Q = my6Var;
                    boolean z = qfVar.W && (viewGroup = qfVar.X) != null && viewGroup.isLaidOut();
                    ActionBarContextView actionBarContextView2 = qfVar.R;
                    if (z) {
                        actionBarContextView2.setAlpha(0.0f);
                        cy7 cy7VarB = nw7.b(qfVar.R);
                        cy7VarB.a(1.0f);
                        qfVar.U = cy7VarB;
                        cy7VarB.d(new ef(1, qfVar));
                    } else {
                        actionBarContextView2.setAlpha(1.0f);
                        qfVar.R.setVisibility(0);
                        if (qfVar.R.getParent() instanceof View) {
                            View view = (View) qfVar.R.getParent();
                            WeakHashMap weakHashMap = nw7.a;
                            view.requestApplyInsets();
                        }
                    }
                    if (qfVar.S != null) {
                        qfVar.I.getDecorView().post(qfVar.T);
                    }
                } else {
                    qfVar.Q = null;
                }
            }
            qfVar.J();
            qfVar.Q = qfVar.Q;
        }
        qfVar.J();
        lr7 lr7Var3 = qfVar.Q;
        if (lr7Var3 != null) {
            return fk6Var.z(lr7Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.x.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
