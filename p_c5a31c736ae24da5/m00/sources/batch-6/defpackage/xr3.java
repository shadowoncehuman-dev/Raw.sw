package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xr3 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int iB;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((rx5) this.k.get(i2)).a;
            dx5 dx5Var = (dx5) view3.getLayoutParams();
            if (view3 != view && !dx5Var.a.h() && (iB = (dx5Var.a.b() - this.d) * this.e) >= 0 && iB < i) {
                view2 = view3;
                if (iB == 0) {
                    break;
                } else {
                    i = iB;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((dx5) view2.getLayoutParams()).a.b();
        }
    }

    public final View b(ox0 ox0Var) {
        List list = this.k;
        if (list == null) {
            View viewD = ox0Var.d(this.d);
            this.d += this.e;
            return viewD;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((rx5) this.k.get(i)).a;
            dx5 dx5Var = (dx5) view.getLayoutParams();
            if (!dx5Var.a.h() && this.d == dx5Var.a.b()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
