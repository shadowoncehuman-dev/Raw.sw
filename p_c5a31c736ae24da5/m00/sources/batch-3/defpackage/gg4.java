package defpackage;

import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import expo.modules.notifications.R;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class gg4 extends uw5 {
    public final wa0 d;
    public final z98 e;
    public final k66 f;
    public final int g;
    public dg4 h;
    public int i = 0;

    public gg4(ContextThemeWrapper contextThemeWrapper, wa0 wa0Var, z98 z98Var, k66 k66Var) {
        dg4 dg4Var = wa0Var.x;
        dg4 dg4Var2 = wa0Var.y;
        dg4 dg4Var3 = wa0Var.A;
        if (dg4Var.x.compareTo(dg4Var3.x) > 0) {
            p70.s("firstPage cannot be after currentPage");
            throw null;
        }
        if (dg4Var3.x.compareTo(dg4Var2.x) > 0) {
            p70.s("currentPage cannot be after lastPage");
            throw null;
        }
        this.g = (contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * eg4.A) + (i34.f0(contextThemeWrapper, android.R.attr.windowFullscreen) ? contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) : 0);
        this.d = wa0Var;
        this.e = z98Var;
        this.f = k66Var;
        this.h = dg4Var3;
        if (((uw5) this).a.a()) {
            a66.m("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            throw null;
        }
        ((uw5) this).b = true;
    }

    public final int a() {
        return this.d.D;
    }

    public final long b(int i) {
        Calendar calendarA = kq7.a(this.d.x.x);
        calendarA.add(2, i);
        calendarA.set(5, 1);
        Calendar calendarA2 = kq7.a(calendarA);
        calendarA2.get(2);
        calendarA2.get(1);
        calendarA2.getMaximum(7);
        calendarA2.getActualMaximum(5);
        calendarA2.getTimeInMillis();
        return calendarA2.getTimeInMillis();
    }

    public final void c(rx5 rx5Var, int i) {
        fg4 fg4Var = (fg4) rx5Var;
        wa0 wa0Var = this.d;
        Calendar calendarA = kq7.a(wa0Var.x.x);
        calendarA.add(2, i);
        dg4 dg4Var = new dg4(calendarA);
        fg4Var.u.setText(dg4Var.c());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) fg4Var.v.findViewById(R.id.month_grid);
        if (materialCalendarGridView.a() == null || !dg4Var.equals(materialCalendarGridView.a().x)) {
            new eg4(dg4Var, wa0Var);
            throw null;
        }
        materialCalendarGridView.invalidate();
        materialCalendarGridView.a().getClass();
        throw null;
    }

    public final rx5 d(ViewGroup viewGroup) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!i34.f0(viewGroup.getContext(), android.R.attr.windowFullscreen)) {
            return new fg4(linearLayout, false);
        }
        linearLayout.setLayoutParams(new dx5(-1, this.g));
        return new fg4(linearLayout, true);
    }

    public final dg4 e(int i) {
        Calendar calendarA = kq7.a(this.d.x.x);
        calendarA.add(2, i);
        return new dg4(calendarA);
    }

    public final int f(dg4 dg4Var) {
        return this.d.x.d(dg4Var);
    }
}
