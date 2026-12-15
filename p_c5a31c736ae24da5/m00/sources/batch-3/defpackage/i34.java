package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import expo.modules.notifications.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class i34<S> extends jh1 {
    public final LinkedHashSet J0;
    public final LinkedHashSet K0;
    public int L0;
    public p35 M0;
    public wa0 N0;
    public c34 O0;
    public int P0;
    public CharSequence Q0;
    public boolean R0;
    public int S0;
    public int T0;
    public CharSequence U0;
    public int V0;
    public CharSequence W0;
    public int X0;
    public CharSequence Y0;
    public int Z0;
    public CharSequence a1;
    public TextView b1;
    public TextView c1;
    public CheckableImageButton d1;
    public m34 e1;
    public boolean f1;
    public CharSequence g1;
    public CharSequence h1;

    public i34() {
        new LinkedHashSet();
        new LinkedHashSet();
        this.J0 = new LinkedHashSet();
        this.K0 = new LinkedHashSet();
    }

    public static int e0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarB = kq7.b();
        calendarB.set(5, 1);
        Calendar calendarA = kq7.a(calendarB);
        calendarA.get(2);
        calendarA.get(1);
        int maximum = calendarA.getMaximum(7);
        calendarA.getActualMaximum(5);
        calendarA.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean f0(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(oc8.B(R.attr.materialCalendarStyle, context, c34.class.getCanonicalName()).data, new int[]{i});
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z;
    }

    @Override // defpackage.jh1
    public final void C(Bundle bundle) {
        super.C(bundle);
        if (bundle == null) {
            bundle = ((uf2) this).C;
        }
        this.L0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        if (bundle.getParcelable("DATE_SELECTOR_KEY") != null) {
            q80.b();
            return;
        }
        this.N0 = (wa0) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            q80.b();
            return;
        }
        this.P0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.Q0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.S0 = bundle.getInt("INPUT_MODE_KEY");
        this.T0 = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.U0 = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.V0 = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.W0 = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.X0 = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.Y0 = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.Z0 = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.a1 = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.Q0;
        if (text == null) {
            text = V().getResources().getText(this.P0);
        }
        this.g1 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.h1 = text;
    }

    public final View F(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(this.R0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.R0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(e0(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.c1 = textView;
        textView.setAccessibilityLiveRegion(1);
        this.d1 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.b1 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.d1.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.d1;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, l70.o(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], l70.o(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.d1.setChecked(this.S0 != 0);
        nw7.p(this.d1, null);
        CheckableImageButton checkableImageButton2 = this.d1;
        this.d1.setContentDescription(this.S0 == 1 ? checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton2.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
        CheckableImageButton checkableImageButton3 = this.d1;
        yh7.I(this.d1, this.S0 == 1 ? checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode_tooltip) : checkableImageButton3.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode_tooltip));
        this.d1.setOnClickListener(new pi0(5, this));
        d0();
        throw null;
    }

    @Override // defpackage.jh1
    public final void O(Bundle bundle) {
        super.O(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.L0);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        wa0 wa0Var = this.N0;
        va0 va0Var = new va0();
        long j = wa0Var.x.C;
        long j2 = wa0Var.y.C;
        va0Var.a = Long.valueOf(wa0Var.A.C);
        int i = wa0Var.B;
        q41 q41Var = wa0Var.z;
        c34 c34Var = this.O0;
        dg4 dg4Var = c34Var == null ? null : c34Var.w0;
        if (dg4Var != null) {
            va0Var.a = Long.valueOf(dg4Var.C);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", q41Var);
        dg4 dg4VarB = dg4.b(j);
        dg4 dg4VarB2 = dg4.b(j2);
        q41 q41Var2 = (q41) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = va0Var.a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new wa0(dg4VarB, dg4VarB2, q41Var2, l == null ? null : dg4.b(l.longValue()), i));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.P0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.Q0);
        bundle.putInt("INPUT_MODE_KEY", this.S0);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.T0);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.U0);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.V0);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.W0);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.X0);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.Y0);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.Z0);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.a1);
    }

    @Override // defpackage.jh1
    public final void P() {
        p35 p35Var;
        qx4 j48Var;
        qx4 j48Var2;
        super.P();
        Dialog dialog = this.E0;
        if (dialog == null) {
            throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
        }
        Window window = dialog.getWindow();
        if (this.R0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.e1);
            if (!this.f1) {
                View viewFindViewById = W().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListN = e74.n(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListN != null ? Integer.valueOf(colorStateListN.getDefaultColor()) : null;
                boolean z = false;
                boolean z2 = numValueOf == null || numValueOf.intValue() == 0;
                int iK = qj8.k(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z2) {
                    numValueOf = Integer.valueOf(iK);
                }
                zj4.D(window, false);
                window.getContext();
                Context context = window.getContext();
                int i = Build.VERSION.SDK_INT;
                int iE = i < 27 ? dm0.e(qj8.k(context, android.R.attr.navigationBarColor, -16777216), 128) : 0;
                if (i < 35) {
                    window.setStatusBarColor(0);
                }
                if (i < 35) {
                    window.setNavigationBarColor(iE);
                }
                boolean z3 = qj8.p(0) || qj8.p(numValueOf.intValue());
                d66 d66Var = new d66(window.getDecorView());
                if (i >= 35) {
                    j48Var = new l48(window, d66Var);
                } else if (i >= 30) {
                    j48Var = new k48(window, d66Var);
                } else {
                    j48Var = i >= 26 ? new j48(window, d66Var) : new i48(window, d66Var);
                }
                j48Var.K(z3);
                boolean zP = qj8.p(iK);
                if (qj8.p(iE) || (iE == 0 && zP)) {
                    z = true;
                }
                d66 d66Var2 = new d66(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 35) {
                    j48Var2 = new l48(window, d66Var2);
                } else if (i2 >= 30) {
                    j48Var2 = new k48(window, d66Var2);
                } else {
                    j48Var2 = i2 >= 26 ? new j48(window, d66Var2) : new i48(window, d66Var2);
                }
                j48Var2.J(z);
                h34 h34Var = new h34(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight());
                WeakHashMap weakHashMap = nw7.a;
                fw7.c(viewFindViewById, h34Var);
                this.f1 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = V().getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.e1, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            View decorView = window.getDecorView();
            Dialog dialog2 = this.E0;
            if (dialog2 == null) {
                throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
            }
            decorView.setOnTouchListener(new l53(dialog2, rect));
        }
        V();
        int i3 = this.L0;
        if (i3 == 0) {
            d0();
            throw null;
        }
        uf2 uf2VarD = p().D(this.S0 == 1 ? "TEXT_INPUT_FRAGMENT_TAG" : "CALENDAR_FRAGMENT_TAG");
        p35 p35Var2 = uf2VarD instanceof p35 ? (p35) uf2VarD : null;
        if (p35Var2 == null) {
            if (this.S0 == 1) {
                d0();
                wa0 wa0Var = this.N0;
                p34 p34Var = new p34();
                Bundle bundle = new Bundle();
                bundle.putInt("THEME_RES_ID_KEY", i3);
                bundle.putParcelable("DATE_SELECTOR_KEY", null);
                bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", wa0Var);
                p34Var.Y(bundle);
                p35Var = p34Var;
            } else {
                d0();
                wa0 wa0Var2 = this.N0;
                c34 c34Var = new c34();
                Bundle bundle2 = new Bundle();
                bundle2.putInt("THEME_RES_ID_KEY", i3);
                bundle2.putParcelable("GRID_SELECTOR_KEY", null);
                bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", wa0Var2);
                bundle2.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
                bundle2.putParcelable("CURRENT_MONTH_KEY", wa0Var2.A);
                c34Var.Y(bundle2);
                this.O0 = c34Var;
                p35Var = c34Var;
            }
            p35Var2 = p35Var;
        }
        this.M0 = p35Var2;
        p35Var2.a0(new to4(29));
        this.b1.setText((this.S0 == 1 && V().getResources().getConfiguration().orientation == 2) ? this.h1 : this.g1);
        d0();
        throw null;
    }

    @Override // defpackage.jh1
    public final void Q() {
        this.M0.t0.clear();
        super.Q();
    }

    @Override // defpackage.jh1
    public final Dialog b0() {
        Context contextV = V();
        V();
        int i = this.L0;
        if (i == 0) {
            d0();
            throw null;
        }
        Dialog dialog = new Dialog(contextV, i);
        Context context = dialog.getContext();
        this.R0 = f0(context, android.R.attr.windowFullscreen);
        this.e1 = new m34(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, vh5.t, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.e1.m(context);
        this.e1.q(ColorStateList.valueOf(color));
        this.e1.p(dialog.getWindow().getDecorView().getElevation());
        return dialog;
    }

    public final void d0() {
        if (((uf2) this).C.getParcelable("DATE_SELECTOR_KEY") == null) {
            return;
        }
        q80.b();
    }

    @Override // defpackage.jh1, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.J0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
    }

    @Override // defpackage.jh1, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.K0.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) ((uf2) this).e0;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
