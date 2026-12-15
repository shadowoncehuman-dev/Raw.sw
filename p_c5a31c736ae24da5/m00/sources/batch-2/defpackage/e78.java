package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.testranker.android.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e78 extends uw5 {
    public final c34 d;

    public e78(c34 c34Var) {
        this.d = c34Var;
    }

    @Override // defpackage.uw5
    public final int a() {
        return this.d.v0.C;
    }

    @Override // defpackage.uw5
    public final void c(rx5 rx5Var, int i) {
        c34 c34Var = this.d;
        int i2 = c34Var.v0.x.z + i;
        TextView textView = ((d78) rx5Var).u;
        textView.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(i2)));
        Context context = textView.getContext();
        textView.setContentDescription(kq7.b().get(1) == i2 ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i2)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i2)));
        d74 d74Var = c34Var.y0;
        if (kq7.b().get(1) == i2) {
            Object obj = d74Var.z;
        } else {
            Object obj2 = d74Var.y;
        }
        throw null;
    }

    @Override // defpackage.uw5
    public final rx5 d(ViewGroup viewGroup) {
        return new d78((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
