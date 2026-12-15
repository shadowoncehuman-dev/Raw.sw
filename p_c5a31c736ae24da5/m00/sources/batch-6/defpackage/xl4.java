package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.testranker.android.R;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class xl4 extends FrameLayout {
    public r37 A;
    public vl4 B;
    public final nl4 x;
    public final w30 y;
    public final sl4 z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public xl4(ot0 ot0Var) {
        ?? r10;
        super(a51.x(ot0Var, null, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), null, R.attr.bottomNavigationStyle);
        sl4 sl4Var = new sl4();
        sl4Var.y = false;
        this.z = sl4Var;
        Context context = getContext();
        zu4 zu4VarX = oc8.x(context, null, vh5.E, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, new int[]{17, 15});
        nl4 nl4Var = new nl4(context, getClass(), getMaxItemCount());
        this.x = nl4Var;
        w30 w30Var = new w30(context);
        this.y = w30Var;
        w30Var.setMinimumHeight(getSuggestedMinimumHeight());
        w30Var.setCollapsedMaxItemCount(getCollapsedMaxItemCount());
        sl4Var.x = w30Var;
        sl4Var.z = 1;
        w30Var.setPresenter(sl4Var);
        nl4Var.b(sl4Var, ((jb4) nl4Var).a);
        sl4Var.l(getContext(), nl4Var);
        TypedArray typedArray = (TypedArray) zu4VarX.z;
        if (typedArray.hasValue(11)) {
            w30Var.setIconTintList(zu4VarX.d(11));
        } else {
            w30Var.setIconTintList(w30Var.c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(10, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(17)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(17, 0));
        }
        if (typedArray.hasValue(15)) {
            setItemTextAppearanceActive(typedArray.getResourceId(15, 0));
        }
        if (typedArray.hasValue(4)) {
            setHorizontalItemTextAppearanceInactive(typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(3)) {
            setHorizontalItemTextAppearanceActive(typedArray.getResourceId(3, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(16, true));
        if (typedArray.hasValue(18)) {
            setItemTextColor(zu4VarX.d(18));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListN = e74.n(background);
        if (background == null || colorStateListN != null) {
            m34 m34Var = new m34(am6.g(context, null, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView).a());
            if (colorStateListN != null) {
                m34Var.q(colorStateListN);
            }
            m34Var.m(context);
            setBackground(m34Var);
        }
        if (typedArray.hasValue(13)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(13, 0));
        }
        if (typedArray.hasValue(12)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(12, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(5)) {
            setIconLabelHorizontalSpacing(typedArray.getDimensionPixelSize(5, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(vj8.i(context, zu4VarX, 1));
        setLabelVisibilityMode(typedArray.getInteger(21, -1));
        setItemIconGravity(typedArray.getInteger(9, 0));
        setItemGravity(typedArray.getInteger(8, 49));
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            w30Var.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(vj8.i(context, zu4VarX, 14));
        }
        setMeasureBottomPaddingFromLabelBaseline(typedArray.getBoolean(22, true));
        setLabelFontScalingEnabled(typedArray.getBoolean(19, false));
        setLabelMaxLines(typedArray.getInteger(20, 1));
        int resourceId2 = typedArray.getResourceId(6, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, vh5.D);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            setItemActiveIndicatorWidth(dimensionPixelSize);
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(10, 0);
            setItemActiveIndicatorMarginHorizontal(dimensionPixelOffset);
            String string = typedArrayObtainStyledAttributes.getString(9);
            int dimensionPixelSize2 = -2;
            if (string != null) {
                if (String.valueOf(-1).equals(string)) {
                    dimensionPixelSize2 = -1;
                } else if (!String.valueOf(-2).equals(string)) {
                    dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -2);
                }
            }
            setItemActiveIndicatorExpandedWidth(dimensionPixelSize2);
            setItemActiveIndicatorExpandedHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(7, dimensionPixelSize));
            setItemActiveIndicatorExpandedMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(8, dimensionPixelOffset));
            int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.m3_navigation_item_leading_trailing_space);
            int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, dimensionPixelSize3);
            int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, dimensionPixelSize3);
            int i = getLayoutDirection() == 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(6, 0);
            dimensionPixelOffset2 = getLayoutDirection() != 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            Rect rect = ((ql4) w30Var).v0;
            rect.left = i;
            rect.top = dimensionPixelOffset4;
            rect.right = dimensionPixelOffset2;
            rect.bottom = dimensionPixelOffset5;
            pl4[] pl4VarArr = ((ql4) w30Var).D;
            if (pl4VarArr != null) {
                for (pl4 pl4Var : pl4VarArr) {
                    if (pl4Var instanceof ml4) {
                        ((ml4) pl4Var).setActiveIndicatorExpandedPadding(rect);
                    }
                }
            }
            setItemActiveIndicatorColor(vj8.j(context, typedArrayObtainStyledAttributes, 2));
            r10 = 0;
            setItemActiveIndicatorShapeAppearance(am6.e(context, typedArrayObtainStyledAttributes.getResourceId(11, 0), 0).a());
            typedArrayObtainStyledAttributes.recycle();
        } else {
            r10 = 0;
        }
        if (typedArray.hasValue(23)) {
            int resourceId3 = typedArray.getResourceId(23, r10);
            sl4 sl4Var2 = this.z;
            sl4Var2.y = true;
            getMenuInflater().inflate(resourceId3, this.x);
            sl4Var2.y = r10;
            sl4Var2.c(true);
        }
        zu4VarX.l();
        addView(this.y);
        ((jb4) this.x).e = new k66((z30) this);
    }

    private MenuInflater getMenuInflater() {
        if (this.A == null) {
            this.A = new r37(getContext());
        }
        return this.A;
    }

    private void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.y.setMeasurePaddingFromLabelBaseline(z);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.y.getActiveIndicatorLabelPadding();
    }

    public int getCollapsedMaxItemCount() {
        return getMaxItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.y.getHorizontalItemTextAppearanceActive();
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.y.getHorizontalItemTextAppearanceInactive();
    }

    public int getIconLabelHorizontalSpacing() {
        return this.y.getIconLabelHorizontalSpacing();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.y.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.y.getItemActiveIndicatorExpandedHeight();
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.y.getItemActiveIndicatorExpandedMarginHorizontal();
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.y.getItemActiveIndicatorExpandedWidth();
    }

    public int getItemActiveIndicatorHeight() {
        return this.y.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.y.getItemActiveIndicatorMarginHorizontal();
    }

    public am6 getItemActiveIndicatorShapeAppearance() {
        return this.y.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.y.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.y.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.y.getItemBackgroundRes();
    }

    public int getItemGravity() {
        return this.y.getItemGravity();
    }

    public int getItemIconGravity() {
        return this.y.getItemIconGravity();
    }

    public int getItemIconSize() {
        return this.y.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.y.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.y.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.y.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.y.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.y.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.y.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.y.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.y.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.x;
    }

    public bc4 getMenuView() {
        return this.y;
    }

    public ViewGroup getMenuViewGroup() {
        return this.y;
    }

    public sl4 getPresenter() {
        return this.z;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.y.getScaleLabelTextWithFont();
    }

    public int getSelectedItemId() {
        return this.y.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof m34) {
            ek8.J(this, (m34) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof wl4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        wl4 wl4Var = (wl4) parcelable;
        super.onRestoreInstanceState(((z0) wl4Var).x);
        Bundle bundle = wl4Var.z;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = ((jb4) this.x).u;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var = (zb4) weakReference.get();
            if (zb4Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = zb4Var.getId();
                if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    zb4Var.h(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableM;
        wl4 wl4Var = new wl4(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        wl4Var.z = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = ((jb4) this.x).u;
        if (copyOnWriteArrayList.isEmpty()) {
            return wl4Var;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            zb4 zb4Var = (zb4) weakReference.get();
            if (zb4Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = zb4Var.getId();
                if (id > 0 && (parcelableM = zb4Var.m()) != null) {
                    sparseArray.put(id, parcelableM);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return wl4Var;
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.y.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof m34) {
            ((m34) background).p(f);
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.y.setHorizontalItemTextAppearanceActive(i);
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.y.setHorizontalItemTextAppearanceInactive(i);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.y.setIconLabelHorizontalSpacing(i);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.y.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.y.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.y.setItemActiveIndicatorExpandedHeight(i);
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.y.setItemActiveIndicatorExpandedMarginHorizontal(i);
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.y.setItemActiveIndicatorExpandedWidth(i);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.y.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.y.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(am6 am6Var) {
        this.y.setItemActiveIndicatorShapeAppearance(am6Var);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.y.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.y.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i) {
        this.y.setItemBackgroundRes(i);
    }

    public void setItemGravity(int i) {
        w30 w30Var = this.y;
        if (w30Var.getItemGravity() != i) {
            w30Var.setItemGravity(i);
            this.z.c(false);
        }
    }

    public void setItemIconGravity(int i) {
        w30 w30Var = this.y;
        if (w30Var.getItemIconGravity() != i) {
            w30Var.setItemIconGravity(i);
            this.z.c(false);
        }
    }

    public void setItemIconSize(int i) {
        this.y.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.y.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.y.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.y.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.y.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i) {
        this.y.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.y.setItemTextAppearanceActiveBoldEnabled(z);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.y.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.y.setItemTextColor(colorStateList);
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.y.setLabelFontScalingEnabled(z);
    }

    public void setLabelMaxLines(int i) {
        this.y.setLabelMaxLines(i);
    }

    public void setLabelVisibilityMode(int i) {
        w30 w30Var = this.y;
        if (w30Var.getLabelVisibilityMode() != i) {
            w30Var.setLabelVisibilityMode(i);
            this.z.c(false);
        }
    }

    public void setOnItemSelectedListener(vl4 vl4Var) {
        this.B = vl4Var;
    }

    public void setSelectedItemId(int i) {
        nl4 nl4Var = this.x;
        MenuItem menuItemFindItem = nl4Var.findItem(i);
        if (menuItemFindItem != null) {
            boolean zQ = nl4Var.q(menuItemFindItem, this.z, 0);
            if (menuItemFindItem.isCheckable()) {
                if (!zQ || menuItemFindItem.isChecked()) {
                    this.y.setCheckedItem(menuItemFindItem);
                }
            }
        }
    }

    public void setOnItemReselectedListener(ul4 ul4Var) {
    }
}
