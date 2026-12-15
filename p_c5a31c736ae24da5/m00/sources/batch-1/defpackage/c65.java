package defpackage;

import android.view.View;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c65 implements View.OnClickListener {
    public final /* synthetic */ b65 A;
    public final /* synthetic */ s55 x;
    public final /* synthetic */ q55 y;
    public final /* synthetic */ md7 z;

    public /* synthetic */ c65(s55 s55Var, q55 q55Var, md7 md7Var, b65 b65Var) {
        this.x = s55Var;
        this.y = q55Var;
        this.z = md7Var;
        this.A = b65Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q55 q55Var = this.y;
        if (q55Var.m0(29)) {
            ud7 ud7VarA = q55Var.G0().a();
            b65 b65Var = this.A;
            q55Var.J(ud7VarA.i(new rd7(this.z, e33.o(Integer.valueOf(b65Var.b)))).m(b65Var.a.b.c, false).b());
            String str = b65Var.c;
            s55 s55Var = this.x;
            switch (s55Var.f) {
                case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                    s55Var.g.J.e[1] = str;
                    break;
            }
            s55Var.e.O.dismiss();
        }
    }
}
