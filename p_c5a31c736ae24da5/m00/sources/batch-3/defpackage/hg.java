package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hg implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ hg(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                qg qgVar = (qg) obj;
                if (!qgVar.getInternalPopup().a()) {
                    qgVar.C.m(qgVar.getTextDirection(), qgVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = qgVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                ng ngVar = (ng) obj;
                qg qgVar2 = ngVar.d0;
                if (qgVar2.isAttachedToWindow() && qgVar2.getGlobalVisibleRect(ngVar.b0)) {
                    ngVar.r();
                    ngVar.d();
                } else {
                    ngVar.dismiss();
                }
                break;
            case 2:
                td0 td0Var = (td0) obj;
                ArrayList arrayList = td0Var.F;
                if (td0Var.a() && arrayList.size() > 0 && !((ct3) ((sd0) arrayList.get(0)).a).V) {
                    View view = td0Var.M;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((sd0) it.next()).a.d();
                        }
                    } else {
                        td0Var.dismiss();
                    }
                    break;
                }
                break;
            default:
                ty6 ty6Var = (ty6) obj;
                xb4 xb4Var = ty6Var.F;
                if (ty6Var.a() && !((ct3) xb4Var).V) {
                    View view2 = ty6Var.K;
                    if (view2 != null && view2.isShown()) {
                        xb4Var.d();
                    } else {
                        ty6Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
