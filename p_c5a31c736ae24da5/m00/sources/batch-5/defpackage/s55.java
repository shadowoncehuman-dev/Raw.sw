package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.testranker.android.R;
import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s55 extends uw5 {
    public List d = new ArrayList();
    public final /* synthetic */ e65 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ e65 g;

    public s55(e65 e65Var, int i) {
        this.f = i;
        this.g = e65Var;
        this.e = e65Var;
    }

    public final int a() {
        if (this.d.isEmpty()) {
            return 0;
        }
        return this.d.size() + 1;
    }

    public /* bridge */ /* synthetic */ void c(rx5 rx5Var, int i) {
        switch (this.f) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                g((a65) rx5Var, i);
                break;
            default:
                g((a65) rx5Var, i);
                break;
        }
    }

    public final rx5 d(ViewGroup viewGroup) {
        return new a65(LayoutInflater.from(this.e.getContext()).inflate(R.layout.exo_styled_sub_settings_list_item, viewGroup, false));
    }

    public boolean e(vd7 vd7Var) {
        for (int i = 0; i < this.d.size(); i++) {
            if (vd7Var.H.containsKey(((b65) this.d.get(i)).a.b)) {
                return true;
            }
        }
        return false;
    }

    public void f(List list) {
        e65 e65Var = this.g;
        ImageView imageView = e65Var.d0;
        boolean z = false;
        for (int i = 0; i < ((g06) list).A; i++) {
            b65 b65Var = (b65) ((g06) list).get(i);
            if (b65Var.a.e[b65Var.b]) {
                z = true;
                break;
            }
        }
        if (imageView != null) {
            imageView.setImageDrawable(z ? e65Var.F0 : e65Var.G0);
            imageView.setContentDescription(z ? e65Var.H0 : e65Var.I0);
        }
        this.d = list;
    }

    public void g(a65 a65Var, int i) {
        switch (this.f) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                h(a65Var, i);
                if (i > 0) {
                    b65 b65Var = (b65) this.d.get(i - 1);
                    a65Var.v.setVisibility(b65Var.a.e[b65Var.b] ? 0 : 4);
                }
                break;
            default:
                h(a65Var, i);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003d */
    /* JADX WARN: Code duplicated, block: B:31:0x009f */
    public final void h(a65 a65Var, int i) {
        q55 q55Var = this.e.N0;
        if (q55Var == null) {
        }
        boolean z = true;
        if (i != 0) {
            b65 b65Var = (b65) this.d.get(i - 1);
            md7 md7Var = b65Var.a.b;
            if (q55Var.G0().H.get(md7Var) != null) {
                z = b65Var.a.e[b65Var.b];
            }
            a65Var.u.setText(b65Var.c);
            a65Var.v.setVisibility(z ? 0 : 4);
            ((rx5) a65Var).a.setOnClickListener(new c65(this, q55Var, md7Var, b65Var));
            return;
        }
        switch (this.f) {
            case 0:
                a65Var.u.setText(R.string.exo_track_selection_auto);
                q55 q55Var2 = this.g.N0;
                q55Var2.getClass();
                a65Var.v.setVisibility(e(q55Var2.G0()) ? 4 : 0);
                ((rx5) a65Var).a.setOnClickListener(new pi0(8, this));
                break;
            default:
                a65Var.u.setText(R.string.exo_track_selection_none);
                for (int i2 = 0; i2 < this.d.size(); i2++) {
                    b65 b65Var2 = (b65) this.d.get(i2);
                    if (b65Var2.a.e[b65Var2.b]) {
                        z = false;
                        a65Var.v.setVisibility(z ? 0 : 4);
                        ((rx5) a65Var).a.setOnClickListener(new pi0(10, this));
                    }
                    break;
                }
                a65Var.v.setVisibility(z ? 0 : 4);
                ((rx5) a65Var).a.setOnClickListener(new pi0(10, this));
                break;
        }
    }

    private final void i(String str) {
    }
}
