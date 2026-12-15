package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ju0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int x;
    public final Object y;

    public ju0(dr6 dr6Var) {
        this.x = 2;
        dr6Var.getClass();
        this.y = new WeakReference(dr6Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 0:
                ((CoordinatorLayout) obj).p(0);
                return true;
            case 1:
                ((i95) obj).e();
                return true;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                dr6 dr6Var = (dr6) ((WeakReference) obj).get();
                if (dr6Var != null) {
                    ArrayList arrayList = dr6Var.b;
                    if (!arrayList.isEmpty()) {
                        int iD = dr6Var.d();
                        int iC = dr6Var.c();
                        if ((iD > 0 || iD == Integer.MIN_VALUE) && (iC > 0 || iC == Integer.MIN_VALUE)) {
                            Iterator it = new ArrayList(arrayList).iterator();
                            it.getClass();
                            while (it.hasNext()) {
                                ((nq6) it.next()).g(iD, iC);
                            }
                            dr6Var.a();
                        }
                    }
                }
                return true;
            default:
                if (wu6.a) {
                    return false;
                }
                ((View) obj).getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
        }
    }

    public /* synthetic */ ju0(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
