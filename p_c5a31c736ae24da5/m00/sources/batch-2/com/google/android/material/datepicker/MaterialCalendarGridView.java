package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import defpackage.eg4;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MaterialCalendarGridView extends GridView {
    public final boolean x;
    public k66 y;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        kq7.c(null);
        if (i34.f0(getContext(), R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.testranker.android.R.id.cancel_button);
            setNextFocusRightId(com.testranker.android.R.id.confirm_button);
        }
        this.x = i34.f0(getContext(), com.testranker.android.R.attr.nestedScrollable);
        nw7.p(this, new hm1(3));
    }

    public final eg4 a() {
        return (eg4) super.getAdapter();
    }

    public final boolean b(int i, boolean z) {
        k66 k66Var;
        k66 k66Var2;
        int iA = z ? ((eg4) super.getAdapter()).a(i) : ((eg4) super.getAdapter()).b(i);
        if (iA != -1) {
            setSelection(iA);
            return true;
        }
        if (!z && (k66Var2 = this.y) != null) {
            return c34.b0((c34) k66Var2.x, false);
        }
        if (!z || (k66Var = this.y) == null) {
            return true;
        }
        return c34.b0((c34) k66Var.x, true);
    }

    public final boolean c(int i) {
        eg4 eg4Var = (eg4) super.getAdapter();
        if (!eg4Var.e(i)) {
            long itemId = eg4Var.getItemId(i);
            int i2 = 1;
            while (true) {
                if (i2 >= eg4Var.x.A) {
                    i = -1;
                    break;
                }
                int i3 = i + i2;
                if ((i3 < eg4.B && eg4Var.getItemId(i3) == itemId && eg4Var.e(i3)) || ((i3 = i - i2) >= 0 && eg4Var.getItemId(i3) == itemId && eg4Var.e(i3))) {
                    i = i3;
                    break;
                }
                i2++;
            }
        }
        if (i == -1) {
            return false;
        }
        setSelection(i);
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final Adapter getAdapter() {
        return (eg4) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((eg4) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        eg4 eg4Var = (eg4) super.getAdapter();
        eg4Var.getClass();
        int iMax = Math.max(eg4Var.c(), getFirstVisiblePosition());
        int iMin = Math.min(eg4Var.f(), getLastVisiblePosition());
        eg4Var.getItem(iMax);
        eg4Var.getItem(iMin);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        int iB;
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33 || i == 1) {
            eg4 eg4Var = (eg4) super.getAdapter();
            iB = eg4Var.b(eg4Var.f() + 1);
        } else if (i == 130 || i == 2) {
            eg4 eg4Var2 = (eg4) super.getAdapter();
            iB = eg4Var2.a(eg4Var2.c() - 1);
        } else {
            iB = -1;
        }
        if (iB != -1) {
            setSelection(iB);
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean z = getLayoutDirection() == 1;
        if (i == 21) {
            return b(selectedItemPosition, z);
        }
        if (i == 22) {
            return b(selectedItemPosition, !z);
        }
        if (i == 61) {
            int iB = keyEvent.isShiftPressed() ? ((eg4) super.getAdapter()).b(selectedItemPosition) : ((eg4) super.getAdapter()).a(selectedItemPosition);
            if (iB == -1) {
                return false;
            }
            setSelection(iB);
            return true;
        }
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        eg4 eg4Var = (eg4) super.getAdapter();
        int selectedItemPosition2 = getSelectedItemPosition();
        if (selectedItemPosition2 == -1 || eg4Var.e(selectedItemPosition2)) {
            return true;
        }
        eg4 eg4Var2 = (eg4) super.getAdapter();
        if (!c(selectedItemPosition2)) {
            if (19 != i) {
                if (i == 20) {
                    int numColumns = getNumColumns();
                    while (true) {
                        numColumns += selectedItemPosition2;
                        if (numColumns > eg4Var2.f()) {
                            break;
                        }
                        if (!c(numColumns)) {
                            selectedItemPosition2 = getNumColumns();
                        }
                    }
                }
                return false;
            }
            int numColumns2 = getNumColumns();
            while (true) {
                selectedItemPosition2 -= numColumns2;
                if (selectedItemPosition2 < eg4Var2.c()) {
                    return false;
                }
                if (c(selectedItemPosition2)) {
                    break;
                }
                numColumns2 = getNumColumns();
            }
        }
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.x) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (listAdapter instanceof eg4) {
            super.setAdapter(listAdapter);
        } else {
            jf4.m("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), eg4.class.getCanonicalName()});
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        eg4 eg4Var = (eg4) super.getAdapter();
        super.setSelection(Math.max(i, eg4Var.a(eg4Var.c() - 1)));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (eg4) super.getAdapter();
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }
}
