package defpackage;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c34<S> extends p35 {
    public RecyclerView A0;
    public View B0;
    public View C0;
    public View D0;
    public View E0;
    public MaterialButton F0;
    public AccessibilityManager G0;
    public a05 H0;
    public boolean I0;
    public int u0;
    public wa0 v0;
    public dg4 w0;
    public int x0;
    public d74 y0;
    public RecyclerView z0;

    public static boolean b0(c34 c34Var, boolean z) {
        dg4 dg4Var;
        if (c34Var.I0) {
            return false;
        }
        if (c34Var.A0.getScrollState() != 0) {
            return true;
        }
        gg4 gg4Var = (gg4) c34Var.A0.getAdapter();
        if (gg4Var == null || (dg4Var = c34Var.w0) == null) {
            return false;
        }
        int iF = gg4Var.f(dg4Var) + (z ? 1 : -1);
        if (iF < 0 || iF >= gg4Var.d.D) {
            return false;
        }
        gg4Var.i = z ? 2 : 1;
        c34Var.c0(gg4Var.e(iF));
        return true;
    }

    @Override // defpackage.uf2
    public final void C(Bundle bundle) {
        super.C(bundle);
        if (bundle == null) {
            bundle = this.C;
        }
        this.u0 = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            q80.b();
            return;
        }
        this.v0 = (wa0) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") == null) {
            this.w0 = (dg4) bundle.getParcelable("CURRENT_MONTH_KEY");
        } else {
            q80.b();
        }
    }

    @Override // defpackage.uf2
    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(q(), this.u0);
        this.y0 = new d74(contextThemeWrapper, 7);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        this.G0 = (AccessibilityManager) V().getSystemService("accessibility");
        dg4 dg4Var = this.v0.x;
        boolean zF0 = i34.f0(contextThemeWrapper, R.attr.windowFullscreen);
        this.I0 = zF0;
        if (zF0) {
            i = com.testranker.android.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.testranker.android.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = V().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.testranker.android.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.testranker.android.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = eg4.A;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.testranker.android.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.testranker.android.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.testranker.android.R.id.mtrl_calendar_days_of_week);
        nw7.p(gridView, new hm1(1));
        int i4 = this.v0.B;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new t41(i4) : new t41()));
        gridView.setNumColumns(dg4Var.A);
        gridView.setEnabled(false);
        this.A0 = (RecyclerView) viewInflate.findViewById(com.testranker.android.R.id.mtrl_calendar_months);
        this.A0.setLayoutManager(new z24(this, i2, i2));
        this.A0.setTag("MONTHS_VIEW_GROUP_TAG");
        gg4 gg4Var = new gg4(contextThemeWrapper, this.v0, new z98(23, this), new k66(this));
        this.A0.setAdapter(gg4Var);
        int integer = contextThemeWrapper.getResources().getInteger(com.testranker.android.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.testranker.android.R.id.mtrl_calendar_year_selector_frame);
        this.z0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.z0.setLayoutManager(new GridLayoutManager(integer));
            this.z0.setAdapter(new e78(this));
            RecyclerView recyclerView2 = this.z0;
            a34 a34Var = new a34();
            kq7.c(null);
            kq7.c(null);
            recyclerView2.g(a34Var);
        }
        if (!this.I0) {
            a05 a05Var = new a05();
            this.H0 = a05Var;
            RecyclerView recyclerView3 = this.A0;
            RecyclerView recyclerView4 = a05Var.a;
            if (recyclerView4 != recyclerView3) {
                es6 es6Var = a05Var.b;
                if (recyclerView4 != null) {
                    ArrayList arrayList = recyclerView4.F0;
                    if (arrayList != null) {
                        arrayList.remove(es6Var);
                    }
                    a05Var.a.setOnFlingListener(null);
                }
                a05Var.a = recyclerView3;
                if (recyclerView3 != null) {
                    if (recyclerView3.getOnFlingListener() != null) {
                        a66.m("An instance of OnFlingListener already set.");
                        return null;
                    }
                    a05Var.a.h(es6Var);
                    a05Var.a.setOnFlingListener(a05Var);
                    new Scroller(a05Var.a.getContext(), new DecelerateInterpolator());
                    a05Var.f();
                }
            }
        }
        if (viewInflate.findViewById(com.testranker.android.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.testranker.android.R.id.month_navigation_fragment_toggle);
            this.F0 = materialButton;
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            nw7.p(this.F0, new vs5(9, this));
            View viewFindViewById = viewInflate.findViewById(com.testranker.android.R.id.month_navigation_previous);
            this.B0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            yh7.I(this.B0, t(com.testranker.android.R.string.mtrl_picker_prev_month_tooltip));
            View viewFindViewById2 = viewInflate.findViewById(com.testranker.android.R.id.month_navigation_next);
            this.C0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            yh7.I(this.C0, t(com.testranker.android.R.string.mtrl_picker_next_month_tooltip));
            this.D0 = viewInflate.findViewById(com.testranker.android.R.id.mtrl_calendar_year_selector_frame);
            this.E0 = viewInflate.findViewById(com.testranker.android.R.id.mtrl_calendar_day_selector_frame);
            d0(1);
            this.F0.setText(this.w0.c());
            this.A0.h(new b34(this, gg4Var));
            this.F0.setOnClickListener(new i6(3, this));
            this.C0.setOnClickListener(new y24(this, gg4Var, 0));
            this.B0.setOnClickListener(new y24(this, gg4Var, 1));
            g0(gg4Var.f(this.w0));
        }
        this.A0.c0(gg4Var.f(this.w0));
        nw7.p(this.A0, new hm1(2));
        e0(viewInflate);
        return viewInflate;
    }

    @Override // defpackage.uf2
    public final void O(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.u0);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.v0);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.w0);
    }

    @Override // defpackage.p35
    public final void a0(to4 to4Var) {
        this.t0.add(to4Var);
    }

    public final void c0(dg4 dg4Var) {
        gg4 gg4Var = (gg4) this.A0.getAdapter();
        int iF = gg4Var.f(dg4Var);
        AccessibilityManager accessibilityManager = this.G0;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            int iF2 = iF - gg4Var.f(this.w0);
            boolean z = Math.abs(iF2) > 3;
            boolean z2 = iF2 > 0;
            this.w0 = dg4Var;
            if (z && z2) {
                this.A0.c0(iF - 3);
                this.A0.post(new rb0(iF, 2, this));
            } else {
                RecyclerView recyclerView = this.A0;
                if (z) {
                    recyclerView.c0(iF + 3);
                    this.A0.post(new rb0(iF, 2, this));
                } else {
                    recyclerView.post(new rb0(iF, 2, this));
                }
            }
        } else {
            this.w0 = dg4Var;
            this.A0.c0(iF);
        }
        f0();
        g0(iF);
    }

    public final void d0(int i) {
        this.x0 = i;
        if (i == 2) {
            this.z0.getLayoutManager().p0(this.w0.z - ((e78) this.z0.getAdapter()).d.v0.x.z);
            this.D0.setVisibility(0);
            this.E0.setVisibility(8);
            this.B0.setVisibility(8);
            this.C0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.D0.setVisibility(8);
            this.E0.setVisibility(0);
            this.B0.setVisibility(0);
            this.C0.setVisibility(0);
            c0(this.w0);
        }
    }

    public final void e0(View view) {
        if (view == null) {
            return;
        }
        int i = this.x0;
        if (i == 2) {
            nw7.q(view, t(com.testranker.android.R.string.mtrl_picker_pane_title_year_view));
        } else if (i == 1) {
            nw7.q(view, t(com.testranker.android.R.string.mtrl_picker_pane_title_calendar_view));
        }
    }

    public final void f0() {
        dg4 dg4Var;
        gg4 gg4Var = (gg4) this.A0.getAdapter();
        if (gg4Var != null) {
            vw5 vw5Var = ((uw5) gg4Var).a;
            if (this.I0 || (dg4Var = this.w0) == null || dg4Var.equals(gg4Var.h)) {
                return;
            }
            int iF = gg4Var.f(gg4Var.h);
            gg4Var.h = dg4Var;
            int iF2 = gg4Var.f(dg4Var);
            vw5Var.b(iF);
            vw5Var.b(iF2);
        }
    }

    public final void g0(int i) {
        View view = this.C0;
        if (view != null) {
            view.setEnabled(i + 1 < this.A0.getAdapter().a());
        }
        View view2 = this.B0;
        if (view2 != null) {
            view2.setEnabled(i - 1 >= 0);
        }
    }
}
