package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n91 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ ArrayList y;
    public final /* synthetic */ t91 z;

    public /* synthetic */ n91(t91 t91Var, ArrayList arrayList, int i) {
        this.x = i;
        this.z = t91Var;
        this.y = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        ArrayList arrayList = this.y;
        switch (i) {
            case 0:
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    t91 t91Var = this.z;
                    if (!zHasNext) {
                        arrayList.clear();
                        t91Var.m.remove(arrayList);
                    } else {
                        s91 s91Var = (s91) it.next();
                        rx5 rx5Var = s91Var.a;
                        int i2 = s91Var.b;
                        int i3 = s91Var.c;
                        int i4 = s91Var.d;
                        int i5 = s91Var.e;
                        t91Var.getClass();
                        View view = rx5Var.a;
                        int i6 = i4 - i2;
                        int i7 = i5 - i3;
                        if (i6 != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i7 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        t91Var.p.add(rx5Var);
                        viewPropertyAnimatorAnimate.setDuration(((yw5) t91Var).e).setListener(new p91(t91Var, rx5Var, i6, view, i7, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    t91 t91Var2 = this.z;
                    if (!zHasNext2) {
                        arrayList.clear();
                        t91Var2.n.remove(arrayList);
                        break;
                    } else {
                        r91 r91Var = (r91) it2.next();
                        ArrayList arrayList2 = t91Var2.r;
                        long j = ((yw5) t91Var2).f;
                        rx5 rx5Var2 = r91Var.a;
                        View view2 = rx5Var2 == null ? null : rx5Var2.a;
                        rx5 rx5Var3 = r91Var.b;
                        View view3 = rx5Var3 != null ? rx5Var3.a : null;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j);
                            arrayList2.add(r91Var.a);
                            duration.translationX(r91Var.e - r91Var.c);
                            duration.translationY(r91Var.f - r91Var.d);
                            duration.alpha(0.0f).setListener(new q91(t91Var2, r91Var, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList2.add(r91Var.b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j).alpha(1.0f).setListener(new q91(t91Var2, r91Var, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
                break;
            default:
                Iterator it3 = arrayList.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    t91 t91Var3 = this.z;
                    if (!zHasNext3) {
                        arrayList.clear();
                        t91Var3.l.remove(arrayList);
                    } else {
                        rx5 rx5Var4 = (rx5) it3.next();
                        t91Var3.getClass();
                        View view4 = rx5Var4.a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        t91Var3.o.add(rx5Var4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(((yw5) t91Var3).c).setListener(new o91(t91Var3, rx5Var4, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
