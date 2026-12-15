package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.testranker.android.R;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class ClockFaceView extends ConstraintLayout {
    public final h35 N;
    public int O;
    public final m34 P;
    public final ClockHandView Q;
    public final Rect R;
    public final RectF S;
    public final Rect T;
    public final SparseArray U;
    public final vs5 V;
    public final int[] W;
    public final float[] a0;
    public final int b0;
    public final int c0;
    public final int d0;
    public final int e0;
    public final String[] f0;
    public float g0;
    public final ColorStateList h0;
    public k84 i0;

    public ClockFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        m34 m34Var = new m34();
        this.P = m34Var;
        m34Var.setShapeAppearanceModel(m34Var.y.a.d(new o06(0.5f)));
        this.P.q(ColorStateList.valueOf(-1));
        setBackground(this.P);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, vh5.F, i, 0);
        this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.N = new h35(7, this);
        typedArrayObtainStyledAttributes.recycle();
        this.R = new Rect();
        this.S = new RectF();
        this.T = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.U = sparseArray;
        this.a0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, vh5.h, i, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListJ = vj8.j(context, typedArrayObtainStyledAttributes2, 1);
        this.h0 = colorStateListJ;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.Q = clockHandView;
        this.b0 = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListJ.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListJ.getDefaultColor());
        this.W = new int[]{colorForState, colorForState, colorStateListJ.getDefaultColor()};
        clockHandView.z.add(this);
        int defaultColor = lq7.y(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListJ2 = vj8.j(context, typedArrayObtainStyledAttributes2, 0);
        setBackgroundColor(colorStateListJ2 != null ? colorStateListJ2.getDefaultColor() : defaultColor);
        typedArrayObtainStyledAttributes2.recycle();
        setOutlineProvider(new uj0());
        setFocusable(true);
        setClipToOutline(true);
        this.V = new vs5(6, this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f0 = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.f0.length, size); i2++) {
            TextView textView = (TextView) sparseArray.get(i2);
            if (i2 >= this.f0.length) {
                removeView(textView);
                sparseArray.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.f0[i2]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i3));
                z = i3 > 1 ? true : z;
                nw7.p(textView, this.V);
                textView.setTextColor(this.h0);
            }
        }
        ClockHandView clockHandView2 = this.Q;
        if (clockHandView2.y && !z) {
            clockHandView2.J = 1;
        }
        clockHandView2.y = z;
        clockHandView2.invalidate();
        this.c0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.d0 = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.e0 = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            h35 h35Var = this.N;
            handler.removeCallbacks(h35Var);
            handler.post(h35Var);
        }
    }

    public final void m() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.Q.D;
        float f = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.U;
            int size = sparseArray.size();
            rect = this.R;
            rectF = this.S;
            if (i >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f) {
                    textView = textView2;
                    f = fHeight;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            TextView textView3 = (TextView) sparseArray.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.T;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.W, this.a0, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }

    public final void n() {
        kr0 kr0Var = new kr0();
        kr0Var.b(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iRound = this.O;
            if (iIntValue == 2) {
                iRound = Math.round(iRound * 0.66f);
            }
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                Integer numValueOf = Integer.valueOf(id);
                HashMap map2 = kr0Var.c;
                if (!map2.containsKey(numValueOf)) {
                    map2.put(Integer.valueOf(id), new fr0());
                }
                gr0 gr0Var = ((fr0) map2.get(Integer.valueOf(id))).d;
                gr0Var.z = R.id.circle_center;
                gr0Var.A = iRound;
                gr0Var.B = size;
                size += 360.0f / list.size();
            }
        }
        kr0Var.a(this);
        setConstraintSet(null);
        requestLayout();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.U;
            if (i3 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i3)).setVisibility(0);
            i3++;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        n();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f0.length, false, 1));
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int iIntValue;
        int length;
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.U;
            if (i2 >= sparseArray.size()) {
                iIntValue = -1;
                break;
            }
            TextView textView = (TextView) sparseArray.valueAt(i2);
            if (textView.isSelected()) {
                iIntValue = ((Integer) textView.getTag(R.id.material_value_index)).intValue();
                break;
            }
            i2++;
        }
        if (!isShown() || iIntValue == -1) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i != 66) {
            String[] strArr = this.f0;
            switch (i) {
                case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                    length = (iIntValue + 1) % strArr.length;
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                    length = ((iIntValue - 1) + strArr.length) % strArr.length;
                    break;
                case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                    break;
                default:
                    return super.onKeyDown(i, keyEvent);
            }
            if (length == iIntValue) {
                return super.onKeyDown(i, keyEvent);
            }
            int i3 = (length / 12) + 1;
            ClockHandView clockHandView = this.Q;
            if (i3 != clockHandView.J) {
                clockHandView.J = i3;
                clockHandView.invalidate();
            }
            clockHandView.a((length % 12) * 30.0f);
            m();
            return true;
        }
        k84 k84Var = this.i0;
        if (k84Var != null) {
            ((TimePickerView) k84Var.y).N.isChecked();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.e0 / Math.max(Math.max(this.c0 / displayMetrics.heightPixels, this.d0 / displayMetrics.widthPixels), 1.0f));
        if (View.MeasureSpec.getMode(i) != 0) {
            iMax = Math.min(iMax, View.MeasureSpec.getSize(i));
        }
        if (View.MeasureSpec.getMode(i2) != 0) {
            iMax = Math.min(iMax, View.MeasureSpec.getSize(i2));
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        ClockHandView clockHandView = this.Q;
        int i3 = ((iMax / 2) - clockHandView.A) - this.b0;
        int i4 = this.O;
        if (i3 != i4 && i3 != i4) {
            this.O = i3;
            n();
            clockHandView.I = this.O;
            clockHandView.invalidate();
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            h35 h35Var = this.N;
            handler.removeCallbacks(h35Var);
            handler.post(h35Var);
        }
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        this.P.q(ColorStateList.valueOf(i));
    }

    public ClockFaceView(Context context) {
        this(context, null);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialClockStyle);
    }
}
