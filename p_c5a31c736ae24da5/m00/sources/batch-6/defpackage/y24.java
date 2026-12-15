package defpackage;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y24 implements View.OnClickListener {
    public final /* synthetic */ int x;
    public final Object y;
    public final /* synthetic */ Object z;

    public y24(kc7 kc7Var) {
        this.x = 2;
        this.z = kc7Var;
        Context context = kc7Var.a.getContext();
        CharSequence charSequence = kc7Var.h;
        o6 o6Var = new o6();
        o6Var.e = 4096;
        o6Var.g = 4096;
        o6Var.l = null;
        o6Var.m = null;
        o6Var.n = false;
        o6Var.o = false;
        o6Var.p = 16;
        o6Var.i = context;
        o6Var.a = charSequence;
        this.y = o6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.x;
        Object obj = this.y;
        Object obj2 = this.z;
        switch (i) {
            case 0:
                c34 c34Var = (c34) obj2;
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) c34Var.A0.getLayoutManager();
                View viewO0 = linearLayoutManager.O0(0, linearLayoutManager.v(), false);
                int iH = viewO0 == null ? -1 : cx5.H(viewO0);
                gg4 gg4Var = (gg4) obj;
                gg4Var.i = 2;
                c34Var.c0(gg4Var.e(iH + 1));
                break;
            case 1:
                c34 c34Var2 = (c34) obj2;
                int iM0 = ((LinearLayoutManager) c34Var2.A0.getLayoutManager()).M0();
                gg4 gg4Var2 = (gg4) obj;
                gg4Var2.i = 1;
                c34Var2.c0(gg4Var2.e(iM0 - 1));
                break;
            default:
                kc7 kc7Var = (kc7) obj2;
                Window.Callback callback = kc7Var.k;
                if (callback != null && kc7Var.l) {
                    callback.onMenuItemSelected(0, (o6) obj);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ y24(c34 c34Var, gg4 gg4Var, int i) {
        this.x = i;
        this.z = c34Var;
        this.y = gg4Var;
    }
}
