package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class az6 extends LinearLayout {
    public final CheckableImageButton A;
    public ColorStateList B;
    public PorterDuff.Mode C;
    public int D;
    public ImageView.ScaleType E;
    public View.OnLongClickListener F;
    public boolean G;
    public final TextInputLayout x;
    public final bh y;
    public CharSequence z;

    public az6(TextInputLayout textInputLayout, zu4 zu4Var) {
        super(textInputLayout.getContext());
        this.x = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.A = checkableImageButton;
        bh bhVar = new bh(getContext(), null);
        this.y = bhVar;
        if (vj8.r(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.F;
        checkableImageButton.setOnClickListener(null);
        eo7.P(checkableImageButton, onLongClickListener);
        this.F = null;
        checkableImageButton.setOnLongClickListener(null);
        eo7.P(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) zu4Var.z;
        if (typedArray.hasValue(70)) {
            this.B = vj8.i(getContext(), zu4Var, 70);
        }
        if (typedArray.hasValue(71)) {
            this.C = ml6.F(typedArray.getInt(71, -1), null);
        }
        if (typedArray.hasValue(67)) {
            c(zu4Var.e(67));
            if (typedArray.hasValue(66)) {
                b(typedArray.getText(66));
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(65, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(68, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            p70.s("startIconSize cannot be less than 0");
            throw null;
        }
        if (dimensionPixelSize != this.D) {
            this.D = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(69)) {
            ImageView.ScaleType scaleTypeH = eo7.h(typedArray.getInt(69, -1));
            this.E = scaleTypeH;
            checkableImageButton.setScaleType(scaleTypeH);
        }
        bhVar.setVisibility(8);
        bhVar.setId(R.id.textinput_prefix_text);
        bhVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        bhVar.setAccessibilityLiveRegion(1);
        bhVar.setTextAppearance(typedArray.getResourceId(61, 0));
        if (typedArray.hasValue(62)) {
            bhVar.setTextColor(zu4Var.d(62));
        }
        CharSequence text = typedArray.getText(60);
        this.z = TextUtils.isEmpty(text) ? null : text;
        bhVar.setText(text);
        f();
        addView(checkableImageButton);
        addView(bhVar);
        checkableImageButton.setOnFocusableChangedListener(new k84(12, this));
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.A;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        return this.y.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.A;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            eo7.V(checkableImageButton, this.F, charSequence);
        }
    }

    public final void c(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.A;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.B;
            PorterDuff.Mode mode = this.C;
            TextInputLayout textInputLayout = this.x;
            eo7.c(textInputLayout, checkableImageButton, colorStateList, mode);
            d(true);
            eo7.K(textInputLayout, checkableImageButton, this.B);
            return;
        }
        d(false);
        View.OnLongClickListener onLongClickListener = this.F;
        checkableImageButton.setOnClickListener(null);
        eo7.P(checkableImageButton, onLongClickListener);
        this.F = null;
        checkableImageButton.setOnLongClickListener(null);
        eo7.P(checkableImageButton, null);
        b(null);
    }

    public final void d(boolean z) {
        CheckableImageButton checkableImageButton = this.A;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            e();
            f();
        }
    }

    public final void e() {
        EditText editText = this.x.B;
        if (editText == null) {
            return;
        }
        this.y.setPaddingRelative(this.A.getVisibility() == 0 ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding), editText.getCompoundPaddingBottom());
    }

    public final void f() {
        int i = (this.z == null || this.G) ? 8 : 0;
        setVisibility((this.A.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.y.setVisibility(i);
        this.x.s();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        e();
    }
}
