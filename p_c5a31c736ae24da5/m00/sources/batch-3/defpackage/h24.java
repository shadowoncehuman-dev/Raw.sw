package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h24 extends ArrayAdapter {
    public ColorStateList x;
    public ColorStateList y;
    public final /* synthetic */ i24 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h24(i24 i24Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.z = i24Var;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        i24 i24Var = this.z;
        ColorStateList colorStateList2 = i24Var.I;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.y = colorStateList;
        if (i24Var.H != 0 && i24Var.I != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{dm0.c(i24Var.I.getColorForState(iArr3, 0), i24Var.H), dm0.c(i24Var.I.getColorForState(iArr2, 0), i24Var.H), i24Var.H});
        }
        this.x = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            i24 i24Var = this.z;
            Drawable rippleDrawable = null;
            if (i24Var.getText().toString().contentEquals(textView.getText()) && i24Var.H != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(i24Var.H);
                if (this.y != null) {
                    colorDrawable.setTintList(this.x);
                    rippleDrawable = new RippleDrawable(this.y, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
