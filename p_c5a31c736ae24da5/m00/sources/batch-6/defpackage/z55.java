package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.testranker.android.R;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z55 extends uw5 {
    public final String[] d;
    public final String[] e;
    public final Drawable[] f;
    public final /* synthetic */ e65 g;

    public z55(e65 e65Var, String[] strArr, Drawable[] drawableArr) {
        this.g = e65Var;
        this.d = strArr;
        this.e = new String[strArr.length];
        this.f = drawableArr;
    }

    public final int a() {
        return this.d.length;
    }

    public final long b(int i) {
        return i;
    }

    public final void c(rx5 rx5Var, int i) {
        y55 y55Var = (y55) rx5Var;
        boolean zE = e(i);
        View view = ((rx5) y55Var).a;
        if (zE) {
            view.setLayoutParams(new dx5(-1, -2));
        } else {
            view.setLayoutParams(new dx5(0, 0));
        }
        y55Var.u.setText(this.d[i]);
        String str = this.e[i];
        TextView textView = y55Var.v;
        if (str == null) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
        }
        Drawable drawable = this.f[i];
        ImageView imageView = y55Var.w;
        if (drawable == null) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageDrawable(drawable);
        }
    }

    public final rx5 d(ViewGroup viewGroup) {
        e65 e65Var = this.g;
        return new y55(e65Var, LayoutInflater.from(e65Var.getContext()).inflate(R.layout.exo_styled_settings_list_item, viewGroup, false));
    }

    public final boolean e(int i) {
        e65 e65Var = this.g;
        q55 q55Var = e65Var.N0;
        if (q55Var == null) {
            return false;
        }
        if (i != 0) {
            return i != 1 || (q55Var.m0(30) && e65Var.N0.m0(29));
        }
        return q55Var.m0(13);
    }
}
