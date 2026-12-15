package com.google.android.material.theme;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.testranker.android.R;
import defpackage.jh;
import defpackage.ue;
import defpackage.we;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class MaterialComponentsViewInflater extends jh {
    @Override // defpackage.jh
    public final te a(Context context, AttributeSet attributeSet) {
        return new i24(context, attributeSet);
    }

    @Override // defpackage.jh
    public final ue b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // defpackage.jh
    public final we c(Context context, AttributeSet attributeSet) {
        return new f34(context, attributeSet);
    }

    @Override // defpackage.jh
    public final bg d(Context context, AttributeSet attributeSet) {
        j34 j34Var = new j34(a51.x(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = j34Var.getContext();
        TypedArray typedArrayW = oc8.w(context2, attributeSet, vh5.x, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayW.hasValue(0)) {
            j34Var.setButtonTintList(vj8.j(context2, typedArrayW, 0));
        }
        j34Var.C = typedArrayW.getBoolean(1, false);
        typedArrayW.recycle();
        return j34Var;
    }

    @Override // defpackage.jh
    public final bh e(Context context, AttributeSet attributeSet) {
        q34 q34Var = new q34(a51.x(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = q34Var.getContext();
        if (oc8.A(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = vh5.B;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iG = q34.g(context2, typedArrayObtainStyledAttributes, new int[]{1, 2});
            typedArrayObtainStyledAttributes.recycle();
            if (iG == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, vh5.A);
                    int iG2 = q34.g(q34Var.getContext(), typedArrayObtainStyledAttributes3, new int[]{2, 4});
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iG2 >= 0) {
                        q34Var.setLineHeight(iG2);
                    }
                }
            }
        }
        return q34Var;
    }
}
