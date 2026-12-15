package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import expo.modules.notifications.service.NotificationsService;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class he implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ he(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                oe oeVar = (oe) obj;
                m34 m34Var = (m34) this.c;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m34Var.p(fFloatValue);
                Drawable drawable = oeVar.U;
                if (drawable instanceof m34) {
                    ((m34) drawable).p(fFloatValue);
                }
                Iterator it = oeVar.O.iterator();
                if (it.hasNext()) {
                    throw pa3.f(it);
                }
                Iterator it2 = oeVar.P.iterator();
                if (it2.hasNext()) {
                    throw pa3.f(it2);
                }
                return;
            default:
                ((View) ((d38) ((d66) obj).x).h.getParent()).invalidate();
                return;
        }
    }
}
