package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.testranker.android.R;
import defpackage.e74;
import defpackage.ek8;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MaterialToolbar extends Toolbar {
    public static final ImageView.ScaleType[] z0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public Integer u0;
    public boolean v0;
    public boolean w0;
    public ImageView.ScaleType x0;
    public Boolean y0;

    public MaterialToolbar(Context context, AttributeSet attributeSet, int i) {
        super(a51.x(context, attributeSet, i, R.style.Widget_MaterialComponents_Toolbar), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayW = oc8.w(context2, attributeSet, vh5.C, i, R.style.Widget_MaterialComponents_Toolbar, new int[0]);
        if (typedArrayW.hasValue(2)) {
            setNavigationIconTint(typedArrayW.getColor(2, -1));
        }
        this.v0 = typedArrayW.getBoolean(4, false);
        this.w0 = typedArrayW.getBoolean(3, false);
        int i2 = typedArrayW.getInt(1, -1);
        if (i2 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = z0;
            if (i2 < scaleTypeArr.length) {
                this.x0 = scaleTypeArr[i2];
            }
        }
        if (typedArrayW.hasValue(0)) {
            this.y0 = Boolean.valueOf(typedArrayW.getBoolean(0, false));
        }
        typedArrayW.recycle();
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : e74.n(background);
        if (colorStateListValueOf != null) {
            m34 m34Var = new m34();
            m34Var.q(colorStateListValueOf);
            m34Var.m(context2);
            m34Var.p(getElevation());
            setBackground(m34Var);
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.x0;
    }

    public Integer getNavigationIconTint() {
        return this.u0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof m34) {
            ek8.J(this, (m34) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView;
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        y94 y94Var = vj8.d;
        ImageView imageView2 = null;
        if (this.v0 || this.w0) {
            ArrayList arrayListN = vj8.n(this, getTitle());
            TextView textView = arrayListN.isEmpty() ? null : (TextView) Collections.min(arrayListN, y94Var);
            ArrayList arrayListN2 = vj8.n(this, getSubtitle());
            TextView textView2 = arrayListN2.isEmpty() ? null : (TextView) Collections.max(arrayListN2, y94Var);
            if (textView != null || textView2 != null) {
                int measuredWidth = getMeasuredWidth();
                int i5 = measuredWidth / 2;
                int paddingLeft = getPaddingLeft();
                int paddingRight = measuredWidth - getPaddingRight();
                for (int i6 = 0; i6 < getChildCount(); i6++) {
                    View childAt = getChildAt(i6);
                    if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                        if (childAt.getRight() < i5 && childAt.getRight() > paddingLeft) {
                            paddingLeft = childAt.getRight();
                        }
                        if (childAt.getLeft() > i5 && childAt.getLeft() < paddingRight) {
                            paddingRight = childAt.getLeft();
                        }
                    }
                }
                Pair pair = new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
                if (this.v0 && textView != null) {
                    w(textView, pair);
                }
                if (this.w0 && textView2 != null) {
                    w(textView2, pair);
                }
            }
        }
        Drawable logo = getLogo();
        if (logo != null) {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                View childAt2 = getChildAt(i7);
                if ((childAt2 instanceof ImageView) && (drawable = (imageView = (ImageView) childAt2).getDrawable()) != null && drawable.getConstantState() != null && drawable.getConstantState().equals(logo.getConstantState())) {
                    imageView2 = imageView;
                    break;
                }
            }
        }
        if (imageView2 != null) {
            Boolean bool = this.y0;
            if (bool != null) {
                imageView2.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.x0;
            if (scaleType != null) {
                imageView2.setScaleType(scaleType);
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof m34) {
            ((m34) background).p(f);
        }
    }

    public void setLogoAdjustViewBounds(boolean z) {
        Boolean bool = this.y0;
        if (bool == null || bool.booleanValue() != z) {
            this.y0 = Boolean.valueOf(z);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.x0 != scaleType) {
            this.x0 = scaleType;
            requestLayout();
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.u0 != null) {
            drawable = drawable.mutate();
            drawable.setTint(this.u0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i) {
        this.u0 = Integer.valueOf(i);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z) {
        if (this.w0 != z) {
            this.w0 = z;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z) {
        if (this.v0 != z) {
            this.v0 = z;
            requestLayout();
        }
    }

    public final void w(TextView textView, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = textView.getMeasuredWidth();
        int i = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i2 = measuredWidth2 + i;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i, 0), Math.max(i2 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i += iMax;
            i2 -= iMax;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i2 - i, 1073741824), textView.getMeasuredHeightAndState());
        }
        textView.layout(i, textView.getTop(), i2, textView.getBottom());
    }

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    public MaterialToolbar(Context context) {
        this(context, null);
    }
}
