package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import expo.modules.notifications.R;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fs1 extends LinearLayout {
    public ColorStateList A;
    public PorterDuff.Mode B;
    public View.OnLongClickListener C;
    public final CheckableImageButton D;
    public final z40 E;
    public int F;
    public final LinkedHashSet G;
    public ColorStateList H;
    public PorterDuff.Mode I;
    public int J;
    public ImageView.ScaleType K;
    public View.OnLongClickListener L;
    public CharSequence M;
    public final bh N;
    public boolean O;
    public EditText P;
    public final AccessibilityManager Q;
    public AccessibilityManager.TouchExplorationStateChangeListener R;
    public final lg0 S;
    public final TextInputLayout x;
    public final FrameLayout y;
    public final CheckableImageButton z;

    public fs1(TextInputLayout textInputLayout, zu4 zu4Var) {
        super(textInputLayout.getContext());
        this.F = 0;
        this.G = new LinkedHashSet();
        this.S = new lg0(this, 1);
        es1 es1Var = new es1(this);
        this.Q = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.x = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) this, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (vj8.r(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        this.z = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout, false);
        checkableImageButton2.setId(R.id.text_input_end_icon);
        if (vj8.r(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        this.D = checkableImageButton2;
        z40 z40Var = new z40();
        z40Var.c = new SparseArray();
        z40Var.d = this;
        TypedArray typedArray = (TypedArray) zu4Var.z;
        z40Var.a = typedArray.getResourceId(28, 0);
        z40Var.b = typedArray.getResourceId(53, 0);
        this.E = z40Var;
        bh bhVar = new bh(getContext(), null);
        this.N = bhVar;
        TypedArray typedArray2 = (TypedArray) zu4Var.z;
        if (typedArray2.hasValue(38)) {
            this.A = vj8.i(getContext(), zu4Var, 38);
        }
        if (typedArray2.hasValue(39)) {
            this.B = ml6.F(typedArray2.getInt(39, -1), null);
        }
        if (typedArray2.hasValue(37)) {
            i(zu4Var.e(37));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setCheckable(false);
        checkableImageButton.setFocusable(false);
        if (!typedArray2.hasValue(54)) {
            if (typedArray2.hasValue(32)) {
                this.H = vj8.i(getContext(), zu4Var, 32);
            }
            if (typedArray2.hasValue(33)) {
                this.I = ml6.F(typedArray2.getInt(33, -1), null);
            }
        }
        if (typedArray2.hasValue(30)) {
            g(typedArray2.getInt(30, 0));
            if (typedArray2.hasValue(27)) {
                f(typedArray2.getText(27));
            }
            checkableImageButton2.setCheckable(typedArray2.getBoolean(26, true));
        } else if (typedArray2.hasValue(54)) {
            if (typedArray2.hasValue(55)) {
                this.H = vj8.i(getContext(), zu4Var, 55);
            }
            if (typedArray2.hasValue(56)) {
                this.I = ml6.F(typedArray2.getInt(56, -1), null);
            }
            g(typedArray2.getBoolean(54, false) ? 1 : 0);
            f(typedArray2.getText(52));
        }
        int dimensionPixelSize = typedArray2.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            p70.s("endIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.J) {
            this.J = dimensionPixelSize;
            checkableImageButton2.setMinimumWidth(dimensionPixelSize);
            checkableImageButton2.setMinimumHeight(dimensionPixelSize);
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray2.hasValue(31)) {
            ImageView.ScaleType scaleTypeH = eo7.h(typedArray2.getInt(31, -1));
            this.K = scaleTypeH;
            checkableImageButton2.setScaleType(scaleTypeH);
            checkableImageButton.setScaleType(scaleTypeH);
        }
        bhVar.setVisibility(8);
        bhVar.setId(R.id.textinput_suffix_text);
        bhVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        bhVar.setAccessibilityLiveRegion(1);
        bhVar.setTextAppearance(typedArray2.getResourceId(73, 0));
        if (typedArray2.hasValue(74)) {
            bhVar.setTextColor(zu4Var.d(74));
        }
        CharSequence text = typedArray2.getText(72);
        this.M = TextUtils.isEmpty(text) ? null : text;
        bhVar.setText(text);
        n();
        frameLayout.addView(checkableImageButton2);
        addView(bhVar);
        addView(frameLayout);
        addView(checkableImageButton);
        checkableImageButton.setOnFocusableChangedListener(new ds1(this, 0));
        checkableImageButton2.setOnFocusableChangedListener(new ds1(this, 1));
        textInputLayout.C0.add(es1Var);
        if (textInputLayout.B != null) {
            es1Var.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new qd0(1, this));
    }

    public final gs1 a() {
        gs1 az0Var;
        int i = this.F;
        z40 z40Var = this.E;
        SparseArray sparseArray = (SparseArray) z40Var.c;
        gs1 gs1Var = (gs1) sparseArray.get(i);
        if (gs1Var != null) {
            return gs1Var;
        }
        fs1 fs1Var = (fs1) z40Var.d;
        if (i == -1) {
            az0Var = new az0(fs1Var, 0);
        } else if (i == 0) {
            az0Var = new az0(fs1Var, 1);
        } else if (i == 1) {
            az0Var = new n15(fs1Var, z40Var.b);
        } else if (i == 2) {
            az0Var = new ti0(fs1Var);
        } else {
            if (i != 3) {
                p70.s(pa3.g(i, "Invalid end icon mode: "));
                return null;
            }
            az0Var = new tn1(fs1Var);
        }
        sparseArray.append(i, az0Var);
        return az0Var;
    }

    public final int b() {
        int marginStart;
        if (c() || d()) {
            CheckableImageButton checkableImageButton = this.D;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.N.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean c() {
        return this.y.getVisibility() == 0 && this.D.getVisibility() == 0;
    }

    public final boolean d() {
        return this.z.getVisibility() == 0;
    }

    public final void e(boolean z) {
        boolean z2;
        boolean zIsActivated;
        boolean z3;
        gs1 gs1VarA = a();
        boolean zJ = gs1VarA.j();
        CheckableImageButton checkableImageButton = this.D;
        boolean z4 = true;
        if (!zJ || (z3 = checkableImageButton.A) == gs1VarA.k()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(gs1VarA instanceof tn1) || (zIsActivated = checkableImageButton.isActivated()) == ((tn1) gs1VarA).l) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z || z4) {
            eo7.K(this.x, checkableImageButton, this.H);
        }
    }

    public final void f(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.D;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            eo7.V(checkableImageButton, this.L, charSequence);
        }
    }

    public final void g(int i) {
        if (this.F == i) {
            return;
        }
        gs1 gs1VarA = a();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.R;
        AccessibilityManager accessibilityManager = this.Q;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.R = null;
        gs1VarA.r();
        this.F = i;
        Iterator it = this.G.iterator();
        if (it.hasNext()) {
            throw pa3.f(it);
        }
        h(i != 0);
        gs1 gs1VarA2 = a();
        int iD = this.E.a;
        if (iD == 0) {
            iD = gs1VarA2.d();
        }
        Drawable drawableO = iD != 0 ? l70.o(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.D;
        checkableImageButton.setImageDrawable(drawableO);
        TextInputLayout textInputLayout = this.x;
        if (drawableO != null) {
            eo7.c(textInputLayout, checkableImageButton, this.H, this.I);
            eo7.K(textInputLayout, checkableImageButton, this.H);
        }
        checkableImageButton.setCheckable(gs1VarA2.j());
        if (!gs1VarA2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        gs1VarA2.q();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListenerH = gs1VarA2.h();
        this.R = touchExplorationStateChangeListenerH;
        if (touchExplorationStateChangeListenerH != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.R);
        }
        View.OnClickListener onClickListenerF = gs1VarA2.f();
        View.OnLongClickListener onLongClickListener = this.L;
        checkableImageButton.setOnClickListener(onClickListenerF);
        eo7.P(checkableImageButton, onLongClickListener);
        int iC = gs1VarA2.c();
        f(iC != 0 ? getResources().getText(iC) : null);
        EditText editText = this.P;
        if (editText != null) {
            gs1VarA2.l(editText);
            j(gs1VarA2);
        }
        eo7.c(textInputLayout, checkableImageButton, this.H, this.I);
        e(true);
    }

    public final void h(boolean z) {
        if (c() != z) {
            this.D.setVisibility(z ? 0 : 8);
            k();
            m();
            this.x.s();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.z;
        checkableImageButton.setImageDrawable(drawable);
        l();
        eo7.c(this.x, checkableImageButton, this.A, this.B);
    }

    public final void j(gs1 gs1Var) {
        if (this.P == null) {
            return;
        }
        if (gs1Var.e() != null) {
            this.P.setOnFocusChangeListener(gs1Var.e());
        }
        if (gs1Var.g() != null) {
            this.D.setOnFocusChangeListener(gs1Var.g());
        }
    }

    public final void k() {
        this.y.setVisibility((this.D.getVisibility() != 0 || d()) ? 8 : 0);
        setVisibility((c() || d() || ((this.M == null || this.O) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.z;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.x;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.H.q && textInputLayout.o()) ? 0 : 8);
        k();
        m();
        if (this.F != 0) {
            return;
        }
        textInputLayout.s();
    }

    public final void m() {
        TextInputLayout textInputLayout = this.x;
        if (textInputLayout.B == null) {
            return;
        }
        this.N.setPaddingRelative(getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), textInputLayout.B.getPaddingTop(), (c() || d()) ? 0 : textInputLayout.B.getPaddingEnd(), textInputLayout.B.getPaddingBottom());
    }

    public final void n() {
        bh bhVar = this.N;
        int visibility = bhVar.getVisibility();
        int i = (this.M == null || this.O) ? 8 : 0;
        if (visibility != i) {
            a().o(i == 0);
        }
        k();
        bhVar.setVisibility(i);
        this.x.s();
    }
}
