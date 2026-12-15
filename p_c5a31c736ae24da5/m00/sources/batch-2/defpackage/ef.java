package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ef extends ej2 {
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;

    public /* synthetic */ ef(int i, Object obj) {
        this.j = i;
        this.k = obj;
    }

    public void b() {
        int i = this.j;
        Object obj = this.k;
        switch (i) {
            case 0:
                ((df) obj).y.R.setVisibility(0);
                break;
            case 1:
                qf qfVar = (qf) obj;
                qfVar.R.setVisibility(0);
                if (qfVar.R.getParent() instanceof View) {
                    View view = (View) qfVar.R.getParent();
                    WeakHashMap weakHashMap = nw7.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }

    public final void c() {
        int i = this.j;
        Object obj = this.k;
        switch (i) {
            case 0:
                qf qfVar = ((df) obj).y;
                qfVar.R.setAlpha(1.0f);
                qfVar.U.d(null);
                qfVar.U = null;
                break;
            case 1:
                qf qfVar2 = (qf) obj;
                qfVar2.R.setAlpha(1.0f);
                qfVar2.U.d(null);
                qfVar2.U = null;
                break;
            default:
                qf qfVar3 = (qf) ((d74) obj).z;
                qfVar3.R.setVisibility(8);
                PopupWindow popupWindow = qfVar3.S;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (qfVar3.R.getParent() instanceof View) {
                    View view = (View) qfVar3.R.getParent();
                    WeakHashMap weakHashMap = nw7.a;
                    view.requestApplyInsets();
                }
                qfVar3.R.e();
                qfVar3.U.d(null);
                qfVar3.U = null;
                ViewGroup viewGroup = qfVar3.X;
                WeakHashMap weakHashMap2 = nw7.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
