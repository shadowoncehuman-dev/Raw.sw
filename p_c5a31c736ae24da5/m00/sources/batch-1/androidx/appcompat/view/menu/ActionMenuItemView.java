package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import defpackage.ac4;
import defpackage.bh;
import defpackage.ib4;
import defpackage.w6;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ActionMenuItemView extends bh implements ac4, View.OnClickListener, w6 {
    public mb4 E;
    public CharSequence F;
    public Drawable G;
    public ib4 H;
    public p6 I;
    public q6 J;
    public boolean K;
    public boolean L;
    public final int M;
    public int N;
    public final int O;

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Resources resources = context.getResources();
        this.K = g();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fi5.c, i, 0);
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.O = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.N = -1;
        setSaveEnabled(false);
    }

    @Override // defpackage.w6
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // defpackage.w6
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.E.getIcon() == null;
    }

    @Override // defpackage.ac4
    public final void c(mb4 mb4Var) {
        this.E = mb4Var;
        setIcon(mb4Var.getIcon());
        setTitle(mb4Var.getTitleCondensed());
        setId(mb4Var.a);
        setVisibility(mb4Var.isVisible() ? 0 : 8);
        setEnabled(mb4Var.isEnabled());
        if (mb4Var.hasSubMenu() && this.I == null) {
            this.I = new p6(this);
        }
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // defpackage.ac4
    public mb4 getItemData() {
        return this.E;
    }

    public final void h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.F);
        if (this.G != null && ((this.E.y & 4) != 4 || (!this.K && !this.L))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.F : null);
        CharSequence charSequence = this.E.q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.E.e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.E.r;
        if (TextUtils.isEmpty(charSequence2)) {
            yh7.I(this, z3 ? null : this.E.e);
        } else {
            yh7.I(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ib4 ib4Var = this.H;
        if (ib4Var != null) {
            ib4Var.a(this.E);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.K = g();
        h();
    }

    @Override // defpackage.bh, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.N) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.M;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.G == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.G.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        p6 p6Var;
        if (this.E.hasSubMenu() && (p6Var = this.I) != null && p6Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z) {
        if (this.L != z) {
            this.L = z;
            mb4 mb4Var = this.E;
            if (mb4Var != null) {
                jb4 jb4Var = mb4Var.n;
                jb4Var.k = true;
                jb4Var.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.G = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.O;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(ib4 ib4Var) {
        this.H = ib4Var;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.N = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(q6 q6Var) {
        this.J = q6Var;
    }

    public void setTitle(CharSequence charSequence) {
        this.F = charSequence;
        h();
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }
}
