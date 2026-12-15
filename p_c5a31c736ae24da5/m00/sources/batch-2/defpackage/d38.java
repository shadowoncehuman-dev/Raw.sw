package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d38 extends q58 implements l6 {
    public static final AccelerateInterpolator C = new AccelerateInterpolator();
    public static final DecelerateInterpolator D = new DecelerateInterpolator();
    public final b38 A;
    public final d66 B;
    public Context e;
    public Context f;
    public ActionBarOverlayLayout g;
    public ActionBarContainer h;
    public l61 i;
    public ActionBarContextView j;
    public final View k;
    public boolean l;
    public c38 m;
    public c38 n;
    public d74 o;
    public boolean p;
    public final ArrayList q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public x52 w;
    public boolean x;
    public boolean y;
    public final b38 z;

    public d38(Activity activity, boolean z) {
        new ArrayList();
        this.q = new ArrayList();
        this.r = 0;
        this.s = true;
        this.v = true;
        this.z = new b38(this, 0);
        this.A = new b38(this, 1);
        this.B = new d66(this);
        View decorView = activity.getWindow().getDecorView();
        k1(decorView);
        if (z) {
            return;
        }
        this.k = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.q58
    public final void G(boolean z) {
        if (z == this.p) {
            return;
        }
        this.p = z;
        ArrayList arrayList = this.q;
        if (arrayList.size() > 0) {
            throw d37.h(0, arrayList);
        }
    }

    @Override // defpackage.q58
    public final int J() {
        return ((kc7) this.i).b;
    }

    @Override // defpackage.q58
    public final void J0(ColorDrawable colorDrawable) {
        this.h.setPrimaryBackground(colorDrawable);
    }

    @Override // defpackage.q58
    public final void K0(boolean z) {
        if (this.l) {
            return;
        }
        L0(z);
    }

    @Override // defpackage.q58
    public final void L0(boolean z) {
        int i = z ? 4 : 0;
        kc7 kc7Var = (kc7) this.i;
        int i2 = kc7Var.b;
        this.l = true;
        kc7Var.a((i & 4) | (i2 & (-5)));
    }

    @Override // defpackage.q58
    public final void M0(float f) {
        ActionBarContainer actionBarContainer = this.h;
        WeakHashMap weakHashMap = nw7.a;
        actionBarContainer.setElevation(f);
    }

    @Override // defpackage.q58
    public final Context N() {
        if (this.f == null) {
            TypedValue typedValue = new TypedValue();
            this.e.getTheme().resolveAttribute(com.testranker.android.R.attr.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.f = new ContextThemeWrapper(this.e, i);
            } else {
                this.f = this.e;
            }
        }
        return this.f;
    }

    @Override // defpackage.q58
    public final void N0(Drawable drawable) {
        kc7 kc7Var = (kc7) this.i;
        kc7Var.f = drawable;
        int i = kc7Var.b & 4;
        Toolbar toolbar = kc7Var.a;
        if (i == 0) {
            toolbar.setNavigationIcon(null);
            return;
        }
        if (drawable == null) {
            drawable = kc7Var.o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    @Override // defpackage.q58
    public final void O0(boolean z) {
        x52 x52Var;
        this.x = z;
        if (z || (x52Var = this.w) == null) {
            return;
        }
        x52Var.a();
    }

    @Override // defpackage.q58
    public final void P0(CharSequence charSequence) {
        kc7 kc7Var = (kc7) this.i;
        kc7Var.g = true;
        Toolbar toolbar = kc7Var.a;
        kc7Var.h = charSequence;
        if ((kc7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (kc7Var.g) {
                nw7.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.q58
    public final void Q0(CharSequence charSequence) {
        kc7 kc7Var = (kc7) this.i;
        if (kc7Var.g) {
            return;
        }
        Toolbar toolbar = kc7Var.a;
        kc7Var.h = charSequence;
        if ((kc7Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (kc7Var.g) {
                nw7.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.q58
    public final lr7 R0(d74 d74Var) {
        c38 c38Var = this.m;
        if (c38Var != null) {
            c38Var.b();
        }
        this.g.setHideOnContentScrollEnabled(false);
        this.j.e();
        c38 c38Var2 = new c38(this, this.j.getContext(), d74Var);
        jb4 jb4Var = c38Var2.B;
        jb4Var.w();
        try {
            boolean zM = ((fk6) c38Var2.C.y).M(c38Var2, jb4Var);
            jb4Var.v();
            if (!zM) {
                return null;
            }
            this.m = c38Var2;
            c38Var2.j();
            this.j.c(c38Var2);
            j1(true);
            return c38Var2;
        } catch (Throwable th) {
            jb4Var.v();
            throw th;
        }
    }

    public final void j1(boolean z) {
        cy7 cy7VarI;
        cy7 cy7VarI2;
        boolean z2 = this.u;
        if (z) {
            if (!z2) {
                this.u = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.g;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                m1(false);
            }
        } else if (z2) {
            this.u = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.g;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            m1(false);
        }
        boolean zIsLaidOut = this.h.isLaidOut();
        l61 l61Var = this.i;
        if (!zIsLaidOut) {
            if (z) {
                ((kc7) l61Var).a.setVisibility(4);
                this.j.setVisibility(0);
                return;
            } else {
                ((kc7) l61Var).a.setVisibility(0);
                this.j.setVisibility(8);
                return;
            }
        }
        if (z) {
            kc7 kc7Var = (kc7) l61Var;
            cy7VarI = nw7.b(kc7Var.a);
            cy7VarI.a(0.0f);
            cy7VarI.c(100L);
            cy7VarI.d(new jc7(kc7Var, 4));
            cy7VarI2 = this.j.i(0, 200L);
        } else {
            kc7 kc7Var2 = (kc7) l61Var;
            cy7 cy7VarB = nw7.b(kc7Var2.a);
            cy7VarB.a(1.0f);
            cy7VarB.c(200L);
            cy7VarB.d(new jc7(kc7Var2, 0));
            cy7VarI = this.j.i(8, 100L);
            cy7VarI2 = cy7VarB;
        }
        x52 x52Var = new x52();
        ArrayList arrayList = (ArrayList) x52Var.z;
        arrayList.add(cy7VarI);
        View view = (View) cy7VarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) cy7VarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(cy7VarI2);
        x52Var.b();
    }

    public final void k1(View view) {
        l61 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.testranker.android.R.id.decor_content_parent);
        this.g = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.testranker.android.R.id.action_bar);
        if (callbackFindViewById instanceof l61) {
            wrapper = (l61) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.i = wrapper;
        this.j = (ActionBarContextView) view.findViewById(com.testranker.android.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.testranker.android.R.id.action_bar_container);
        this.h = actionBarContainer;
        l61 l61Var = this.i;
        if (l61Var == null || this.j == null || actionBarContainer == null) {
            a66.m(d38.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((kc7) l61Var).a.getContext();
        this.e = context;
        if ((((kc7) this.i).b & 4) != 0) {
            this.l = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.i.getClass();
        l1(context.getResources().getBoolean(com.testranker.android.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.e.obtainStyledAttributes(null, fi5.a, com.testranker.android.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.g;
            if (!actionBarOverlayLayout2.D) {
                a66.m("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.y = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            M0(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void l1(boolean z) {
        if (z) {
            this.h.setTabContainer(null);
            ((kc7) this.i).getClass();
        } else {
            ((kc7) this.i).getClass();
            this.h.setTabContainer(null);
        }
        this.i.getClass();
        ((kc7) this.i).a.setCollapsible(false);
        this.g.setHasNonEmbeddedTabs(false);
    }

    public final void m1(boolean z) {
        boolean z2 = this.u || !this.t;
        boolean z3 = this.v;
        d66 d66Var = this.B;
        View view = this.k;
        if (!z2) {
            if (z3) {
                this.v = false;
                x52 x52Var = this.w;
                if (x52Var != null) {
                    x52Var.a();
                }
                int i = this.r;
                b38 b38Var = this.z;
                if (i != 0 || (!this.x && !z)) {
                    b38Var.c();
                    return;
                }
                this.h.setAlpha(1.0f);
                this.h.setTransitioning(true);
                x52 x52Var2 = new x52();
                ArrayList arrayList = (ArrayList) x52Var2.z;
                float f = -this.h.getHeight();
                if (z) {
                    int[] iArr = {0, 0};
                    this.h.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                cy7 cy7VarB = nw7.b(this.h);
                cy7VarB.e(f);
                View view2 = (View) cy7VarB.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(d66Var != null ? new he(d66Var, 1, view2) : null);
                }
                if (!x52Var2.y) {
                    arrayList.add(cy7VarB);
                }
                if (this.s && view != null) {
                    cy7 cy7VarB2 = nw7.b(view);
                    cy7VarB2.e(f);
                    if (!x52Var2.y) {
                        arrayList.add(cy7VarB2);
                    }
                }
                boolean z4 = x52Var2.y;
                if (!z4) {
                    x52Var2.A = C;
                }
                if (!z4) {
                    x52Var2.x = 250L;
                }
                if (!z4) {
                    x52Var2.B = b38Var;
                }
                this.w = x52Var2;
                x52Var2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.v = true;
        x52 x52Var3 = this.w;
        if (x52Var3 != null) {
            x52Var3.a();
        }
        this.h.setVisibility(0);
        int i2 = this.r;
        b38 b38Var2 = this.A;
        if (i2 == 0 && (this.x || z)) {
            this.h.setTranslationY(0.0f);
            float f2 = -this.h.getHeight();
            if (z) {
                int[] iArr2 = {0, 0};
                this.h.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.h.setTranslationY(f2);
            x52 x52Var4 = new x52();
            ArrayList arrayList2 = (ArrayList) x52Var4.z;
            cy7 cy7VarB3 = nw7.b(this.h);
            cy7VarB3.e(0.0f);
            View view3 = (View) cy7VarB3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(d66Var != null ? new he(d66Var, 1, view3) : null);
            }
            if (!x52Var4.y) {
                arrayList2.add(cy7VarB3);
            }
            if (this.s && view != null) {
                view.setTranslationY(f2);
                cy7 cy7VarB4 = nw7.b(view);
                cy7VarB4.e(0.0f);
                if (!x52Var4.y) {
                    arrayList2.add(cy7VarB4);
                }
            }
            boolean z5 = x52Var4.y;
            if (!z5) {
                x52Var4.A = D;
            }
            if (!z5) {
                x52Var4.x = 250L;
            }
            if (!z5) {
                x52Var4.B = b38Var2;
            }
            this.w = x52Var4;
            x52Var4.b();
        } else {
            this.h.setAlpha(1.0f);
            this.h.setTranslationY(0.0f);
            if (this.s && view != null) {
                view.setTranslationY(0.0f);
            }
            b38Var2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.g;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = nw7.a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    @Override // defpackage.q58
    public final void t0() {
        l1(this.e.getResources().getBoolean(com.testranker.android.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.q58
    public final boolean x0(int i, KeyEvent keyEvent) {
        jb4 jb4Var;
        c38 c38Var = this.m;
        if (c38Var == null || (jb4Var = c38Var.B) == null) {
            return false;
        }
        jb4Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return jb4Var.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.q58
    public final boolean z() {
        ec7 ec7Var;
        l61 l61Var = this.i;
        if (l61Var == null || (ec7Var = ((kc7) l61Var).a.m0) == null || ec7Var.y == null) {
            return false;
        }
        ec7 ec7Var2 = ((kc7) l61Var).a.m0;
        mb4 mb4Var = ec7Var2 == null ? null : ec7Var2.y;
        if (mb4Var == null) {
            return true;
        }
        mb4Var.collapseActionView();
        return true;
    }

    public d38(Dialog dialog) {
        new ArrayList();
        this.q = new ArrayList();
        this.r = 0;
        this.s = true;
        this.v = true;
        this.z = new b38(this, 0);
        this.A = new b38(this, 1);
        this.B = new d66(this);
        k1(dialog.getWindow().getDecorView());
    }
}
