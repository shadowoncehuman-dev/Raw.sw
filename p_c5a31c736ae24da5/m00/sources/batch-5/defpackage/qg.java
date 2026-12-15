package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qg extends Spinner {
    public static final int[] F = {R.attr.spinnerMode};
    public SpinnerAdapter A;
    public final boolean B;
    public final pg C;
    public int D;
    public final Rect E;
    public final k8 x;
    public final Context y;
    public final gg z;

    /* JADX WARN: Code duplicated, block: B:26:0x0067 */
    /* JADX WARN: Code duplicated, block: B:28:0x006a */
    /* JADX WARN: Code duplicated, block: B:29:0x009d */
    /* JADX WARN: Code duplicated, block: B:32:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7 */
    public qg(Context context, AttributeSet attributeSet) throws Throwable {
        Throwable th;
        Exception e;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.testranker.android.R.attr.spinnerStyle);
        this.E = new Rect();
        y97.a(this, getContext());
        int[] iArr = fi5.v;
        zu4 zu4VarK = zu4.k(com.testranker.android.R.attr.spinnerStyle, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        this.x = new k8(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.y = new ot0(context, resourceId);
        } else {
            this.y = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F, com.testranker.android.R.attr.spinnerStyle, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i != 0) {
                        jg jgVar = new jg(this);
                        this.C = jgVar;
                        jgVar.z = typedArray.getString(2);
                    } else if (i == 1) {
                        ng ngVar = new ng(this, this.y, attributeSet);
                        zu4 zu4VarK2 = zu4.k(com.testranker.android.R.attr.spinnerStyle, 0, this.y, attributeSet, iArr);
                        this.D = ((TypedArray) zu4VarK2.z).getLayoutDimension(3, -2);
                        ngVar.h(zu4VarK2.e(1));
                        ngVar.Z = typedArray.getString(2);
                        zu4VarK2.l();
                        this.C = ngVar;
                        this.z = new gg(this, this, ngVar);
                    }
                    textArray = typedArray.getTextArray(0);
                    if (textArray != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                        arrayAdapter.setDropDownViewResource(com.testranker.android.R.layout.support_simple_spinner_dropdown_item);
                        setAdapter((SpinnerAdapter) arrayAdapter);
                    }
                    zu4VarK.l();
                    this.B = true;
                    spinnerAdapter = this.A;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.A = null;
                    }
                    this.x.m(attributeSet, com.testranker.android.R.attr.spinnerStyle);
                }
            } catch (Throwable th2) {
                th = th2;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th3) {
            th = th3;
            if (typedArray2 != null) {
                typedArray2.recycle();
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i != 0) {
            jg jgVar2 = new jg(this);
            this.C = jgVar2;
            jgVar2.z = typedArray.getString(2);
        } else if (i == 1) {
            ng ngVar2 = new ng(this, this.y, attributeSet);
            zu4 zu4VarK3 = zu4.k(com.testranker.android.R.attr.spinnerStyle, 0, this.y, attributeSet, iArr);
            this.D = ((TypedArray) zu4VarK3.z).getLayoutDimension(3, -2);
            ngVar2.h(zu4VarK3.e(1));
            ngVar2.Z = typedArray.getString(2);
            zu4VarK3.l();
            this.C = ngVar2;
            this.z = new gg(this, this, ngVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.testranker.android.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        zu4VarK.l();
        this.B = true;
        spinnerAdapter = this.A;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.A = null;
        }
        this.x.m(attributeSet, com.testranker.android.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.E;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        pg pgVar = this.C;
        return pgVar != null ? pgVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        pg pgVar = this.C;
        return pgVar != null ? pgVar.n() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.C != null ? this.D : super.getDropDownWidth();
    }

    public final pg getInternalPopup() {
        return this.C;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        pg pgVar = this.C;
        return pgVar != null ? pgVar.f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.y;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        pg pgVar = this.C;
        return pgVar != null ? pgVar.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.j();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        k8 k8Var = this.x;
        if (k8Var != null) {
            return k8Var.k();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        pg pgVar = this.C;
        if (pgVar == null || !pgVar.a()) {
            return;
        }
        pgVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.C == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        og ogVar = (og) parcelable;
        super.onRestoreInstanceState(ogVar.getSuperState());
        if (!ogVar.x || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new hg(0, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        og ogVar = new og(super.onSaveInstanceState());
        pg pgVar = this.C;
        ogVar.x = pgVar != null && pgVar.a();
        return ogVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gg ggVar = this.z;
        if (ggVar == null || !ggVar.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        pg pgVar = this.C;
        if (pgVar == null) {
            return super.performClick();
        }
        if (pgVar.a()) {
            return true;
        }
        pgVar.m(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.B) {
            this.A = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        pg pgVar = this.C;
        if (pgVar != null) {
            Context context = this.y;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            kg kgVar = new kg();
            kgVar.x = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                kgVar.y = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                ig.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            pgVar.o(kgVar);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.o();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.p(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        pg pgVar = this.C;
        if (pgVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            pgVar.l(i);
            pgVar.c(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        pg pgVar = this.C;
        if (pgVar != null) {
            pgVar.j(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.C != null) {
            this.D = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        pg pgVar = this.C;
        if (pgVar != null) {
            pgVar.h(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(l70.o(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        pg pgVar = this.C;
        if (pgVar != null) {
            pgVar.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.w(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        k8 k8Var = this.x;
        if (k8Var != null) {
            k8Var.x(mode);
        }
    }
}
