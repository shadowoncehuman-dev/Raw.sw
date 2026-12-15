package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import expo.modules.notifications.R;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class gn1 extends ListView {
    public int A;
    public int B;
    public int C;
    public en1 D;
    public boolean E;
    public final boolean F;
    public boolean G;
    public dt3 H;
    public c7 I;
    public final Rect x;
    public int y;
    public int z;

    public gn1(Context context, boolean z) {
        super(context, null, R.attr.dropDownListViewStyle);
        this.x = new Rect();
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.F = z;
        setCacheColorHint(0);
    }

    public final int a(int i, int i2) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i3 = 0;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = adapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = adapter.getView(i4, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i5 = layoutParams.height;
            view.measure(i, i5 > 0 ? View.MeasureSpec.makeMeasureSpec(i5, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i4 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i2) {
                return i2;
            }
        }
        return measuredHeight;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0024 */
    /* JADX WARN: Code duplicated, block: B:18:0x0037 */
    /* JADX WARN: Code duplicated, block: B:20:0x004e */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 */
    /* JADX WARN: Code duplicated, block: B:36:0x0094 */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 */
    /* JADX WARN: Code duplicated, block: B:41:0x00d3 */
    /* JADX WARN: Code duplicated, block: B:42:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5 */
    /* JADX WARN: Code duplicated, block: B:51:0x00ec */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2 */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6 */
    /* JADX WARN: Code duplicated, block: B:61:0x0108 */
    /* JADX WARN: Code duplicated, block: B:63:0x010d */
    /* JADX WARN: Code duplicated, block: B:65:0x011b */
    /* JADX WARN: Code duplicated, block: B:66:0x011e */
    /* JADX WARN: Code duplicated, block: B:74:0x0134 */
    /* JADX WARN: Code duplicated, block: B:77:0x013d */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa */
    /* JADX WARN: Code duplicated, block: B:97:0x00dc */
    /* JADX WARN: Code duplicated, block: B:9:0x0016 */
    public final boolean b(MotionEvent motionEvent, int i) {
        boolean z;
        int iFindPointerIndex;
        int x;
        int y;
        int iPointToPosition;
        View childAt;
        float f;
        float f2;
        int i2;
        Drawable selector;
        boolean z2;
        Rect rect;
        Field field;
        boolean zA;
        Drawable selector2;
        en1 en1Var;
        boolean z3;
        boolean z4;
        Field field2;
        View childAt2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z5 = true;
        if (actionMasked == 1) {
            z = false;
            iFindPointerIndex = motionEvent.findPointerIndex(i);
            if (iFindPointerIndex < 0) {
                z = false;
                z5 = false;
            } else {
                x = (int) motionEvent.getX(iFindPointerIndex);
                y = (int) motionEvent.getY(iFindPointerIndex);
                iPointToPosition = pointToPosition(x, y);
                if (iPointToPosition != -1) {
                    childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                    f = x;
                    f2 = y;
                    this.G = true;
                    bn1.a(this, f, f2);
                    if (!isPressed()) {
                        setPressed(true);
                    }
                    layoutChildren();
                    i2 = this.C;
                    if (i2 != -1) {
                        childAt2.setPressed(false);
                    }
                    this.C = iPointToPosition;
                    bn1.a(childAt, f - childAt.getLeft(), f2 - childAt.getTop());
                    if (!childAt.isPressed()) {
                        childAt.setPressed(true);
                    }
                    selector = getSelector();
                    if (selector != null) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        selector.setVisible(false, false);
                    }
                    int left = childAt.getLeft();
                    int top = childAt.getTop();
                    int right = childAt.getRight();
                    int bottom = childAt.getBottom();
                    rect = this.x;
                    rect.set(left, top, right, bottom);
                    rect.left -= this.y;
                    rect.top -= this.z;
                    rect.right += this.A;
                    rect.bottom += this.B;
                    if (Build.VERSION.SDK_INT >= 33) {
                        zA = dn1.a(this);
                    } else {
                        field = fn1.a;
                        if (field != null) {
                            try {
                                zA = field.getBoolean(this);
                            } catch (IllegalAccessException e) {
                                e.printStackTrace();
                                zA = false;
                            }
                        } else {
                            zA = false;
                        }
                    }
                    if (childAt.isEnabled() != zA) {
                        z4 = !zA;
                        if (Build.VERSION.SDK_INT >= 33) {
                            dn1.b(this, z4);
                        } else {
                            field2 = fn1.a;
                            if (field2 != null) {
                                try {
                                    field2.set(this, Boolean.valueOf(z4));
                                } catch (IllegalAccessException e2) {
                                    e2.printStackTrace();
                                }
                            }
                        }
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                    if (z2) {
                        float fExactCenterX = rect.exactCenterX();
                        float fExactCenterY = rect.exactCenterY();
                        if (getVisibility() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        selector.setVisible(z3, false);
                        selector.setHotspot(fExactCenterX, fExactCenterY);
                    }
                    selector2 = getSelector();
                    if (selector2 != null) {
                        selector2.setHotspot(f, f2);
                    }
                    en1Var = this.D;
                    if (en1Var != null) {
                        en1Var.y = false;
                    }
                    refreshDrawableState();
                    if (actionMasked == 1) {
                        performItemClick(childAt, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                    }
                    z5 = false;
                    z = true;
                }
            }
        } else if (actionMasked == 2) {
            z = true;
            iFindPointerIndex = motionEvent.findPointerIndex(i);
            if (iFindPointerIndex < 0) {
                z = false;
                z5 = false;
            } else {
                x = (int) motionEvent.getX(iFindPointerIndex);
                y = (int) motionEvent.getY(iFindPointerIndex);
                iPointToPosition = pointToPosition(x, y);
                if (iPointToPosition != -1) {
                    childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                    f = x;
                    f2 = y;
                    this.G = true;
                    bn1.a(this, f, f2);
                    if (!isPressed()) {
                        setPressed(true);
                    }
                    layoutChildren();
                    i2 = this.C;
                    if (i2 != -1 && (childAt2 = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt2 != childAt && childAt2.isPressed()) {
                        childAt2.setPressed(false);
                    }
                    this.C = iPointToPosition;
                    bn1.a(childAt, f - childAt.getLeft(), f2 - childAt.getTop());
                    if (!childAt.isPressed()) {
                        childAt.setPressed(true);
                    }
                    selector = getSelector();
                    if (selector != null || iPointToPosition == -1) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        selector.setVisible(false, false);
                    }
                    int left2 = childAt.getLeft();
                    int top2 = childAt.getTop();
                    int right2 = childAt.getRight();
                    int bottom2 = childAt.getBottom();
                    rect = this.x;
                    rect.set(left2, top2, right2, bottom2);
                    rect.left -= this.y;
                    rect.top -= this.z;
                    rect.right += this.A;
                    rect.bottom += this.B;
                    if (Build.VERSION.SDK_INT >= 33) {
                        zA = dn1.a(this);
                    } else {
                        field = fn1.a;
                        if (field != null) {
                            try {
                                zA = field.getBoolean(this);
                            } catch (IllegalAccessException e3) {
                                e3.printStackTrace();
                                zA = false;
                            }
                        } else {
                            zA = false;
                        }
                    }
                    if (childAt.isEnabled() != zA) {
                        z4 = !zA;
                        if (Build.VERSION.SDK_INT >= 33) {
                            dn1.b(this, z4);
                        } else {
                            field2 = fn1.a;
                            if (field2 != null) {
                                try {
                                    field2.set(this, Boolean.valueOf(z4));
                                } catch (IllegalAccessException e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                        if (iPointToPosition != -1) {
                            refreshDrawableState();
                        }
                    }
                    if (z2) {
                        float fExactCenterX2 = rect.exactCenterX();
                        float fExactCenterY2 = rect.exactCenterY();
                        if (getVisibility() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        selector.setVisible(z3, false);
                        selector.setHotspot(fExactCenterX2, fExactCenterY2);
                    }
                    selector2 = getSelector();
                    if (selector2 != null && iPointToPosition != -1) {
                        selector2.setHotspot(f, f2);
                    }
                    en1Var = this.D;
                    if (en1Var != null) {
                        en1Var.y = false;
                    }
                    refreshDrawableState();
                    if (actionMasked == 1) {
                        performItemClick(childAt, iPointToPosition, getItemIdAtPosition(iPointToPosition));
                    }
                    z5 = false;
                    z = true;
                }
            }
        } else if (actionMasked != 3) {
            z = true;
            z5 = false;
        } else {
            z = false;
            z5 = false;
        }
        if (!z || z5) {
            this.G = false;
            setPressed(false);
            drawableStateChanged();
            View childAt3 = getChildAt(this.C - getFirstVisiblePosition());
            if (childAt3 != null) {
                childAt3.setPressed(false);
            }
        }
        dt3 dt3Var = this.H;
        if (z) {
            if (dt3Var == null) {
                this.H = new dt3(this);
            }
            dt3 dt3Var2 = this.H;
            boolean z6 = dt3Var2.M;
            dt3Var2.M = true;
            dt3Var2.onTouch(this, motionEvent);
        } else if (dt3Var != null) {
            if (dt3Var.M) {
                dt3Var.d();
            }
            dt3Var.M = false;
        }
        return z;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Drawable selector;
        Rect rect = this.x;
        if (!rect.isEmpty() && (selector = getSelector()) != null) {
            selector.setBounds(rect);
            selector.draw(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        if (this.I != null) {
            return;
        }
        super.drawableStateChanged();
        en1 en1Var = this.D;
        if (en1Var != null) {
            en1Var.y = true;
        }
        Drawable selector = getSelector();
        if (selector != null && this.G && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean hasFocus() {
        return this.F || super.hasFocus();
    }

    @Override // android.view.View
    public final boolean hasWindowFocus() {
        return this.F || super.hasWindowFocus();
    }

    @Override // android.view.View
    public final boolean isFocused() {
        return this.F || super.isFocused();
    }

    @Override // android.view.View
    public final boolean isInTouchMode() {
        return (this.F && this.E) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        this.I = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.I == null) {
            c7 c7Var = new c7(13, this);
            this.I = c7Var;
            post(c7Var);
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i < 30 || !cn1.d) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    try {
                        cn1.a.invoke(this, Integer.valueOf(iPointToPosition), childAt, Boolean.FALSE, -1, -1);
                        cn1.b.invoke(this, Integer.valueOf(iPointToPosition));
                        cn1.c.invoke(this, Integer.valueOf(iPointToPosition));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    } catch (InvocationTargetException e2) {
                        e2.printStackTrace();
                    }
                }
            }
            Drawable selector = getSelector();
            if (selector != null && this.G && isPressed()) {
                selector.setState(getDrawableState());
            }
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.C = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        c7 c7Var = this.I;
        if (c7Var != null) {
            gn1 gn1Var = (gn1) c7Var.y;
            gn1Var.I = null;
            gn1Var.removeCallbacks(c7Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.E = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        en1 en1Var;
        if (drawable != null) {
            en1Var = new en1(drawable);
            en1Var.y = true;
        } else {
            en1Var = null;
        }
        this.D = en1Var;
        super.setSelector(en1Var);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.y = rect.left;
        this.z = rect.top;
        this.A = rect.right;
        this.B = rect.bottom;
    }
}
