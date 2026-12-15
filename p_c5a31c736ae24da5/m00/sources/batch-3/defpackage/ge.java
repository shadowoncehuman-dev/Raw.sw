package defpackage;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ge implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ oe a;
    public final /* synthetic */ ColorStateList b;
    public final /* synthetic */ m34 c;
    public final /* synthetic */ Integer d;

    public /* synthetic */ ge(oe oeVar, ColorStateList colorStateList, m34 m34Var, Integer num) {
        this.a = oeVar;
        this.b = colorStateList;
        this.c = m34Var;
        this.d = num;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Integer num;
        oe oeVar = this.a;
        LinkedHashSet linkedHashSet = oeVar.P;
        ArrayList arrayList = oeVar.O;
        int iR = qj8.r(((Float) valueAnimator.getAnimatedValue()).floatValue(), oeVar.T, this.b.getDefaultColor());
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iR);
        m34 m34Var = this.c;
        m34Var.q(colorStateListValueOf);
        if (oeVar.U != null && (num = oeVar.V) != null && num.equals(this.d)) {
            oeVar.U.setTint(iR);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    q80.b();
                    return;
                } else if (m34Var.y.c != null) {
                    throw null;
                }
            }
        }
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw pa3.f(it2);
        }
    }
}
