package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w55 extends uw5 {
    public final String[] d;
    public final float[] e;
    public int f;
    public final /* synthetic */ e65 g;

    public w55(e65 e65Var, String[] strArr, float[] fArr) {
        this.g = e65Var;
        this.d = strArr;
        this.e = fArr;
    }

    public final int a() {
        return this.d.length;
    }

    public final void c(rx5 rx5Var, final int i) {
        a65 a65Var = (a65) rx5Var;
        View view = a65Var.v;
        View view2 = ((rx5) a65Var).a;
        String[] strArr = this.d;
        if (i < strArr.length) {
            a65Var.u.setText(strArr[i]);
        }
        if (i == this.f) {
            view2.setSelected(true);
            view.setVisibility(0);
        } else {
            view2.setSelected(false);
            view.setVisibility(4);
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: v55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                w55 w55Var = this.x;
                e65 e65Var = w55Var.g;
                int i2 = w55Var.f;
                int i3 = i;
                if (i3 != i2) {
                    e65.b(e65Var, w55Var.e[i3]);
                }
                e65Var.O.dismiss();
            }
        });
    }

    public final rx5 d(ViewGroup viewGroup) {
        return new a65(LayoutInflater.from(this.g.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }
}
