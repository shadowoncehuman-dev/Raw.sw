package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sw5 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ RecyclerView y;

    public /* synthetic */ sw5(RecyclerView recyclerView, int i) {
        this.x = i;
        this.y = recyclerView;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0115 */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.x;
        RecyclerView recyclerView = this.y;
        switch (i) {
            case 0:
                if (recyclerView.R && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.P) {
                        recyclerView.requestLayout();
                    } else if (recyclerView.U) {
                        recyclerView.T = true;
                    } else {
                        recyclerView.n();
                    }
                    break;
                }
                break;
            default:
                yw5 yw5Var = recyclerView.l0;
                if (yw5Var != null) {
                    t91 t91Var = (t91) yw5Var;
                    long j = t91Var.d;
                    ArrayList<rx5> arrayList = t91Var.h;
                    boolean zIsEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = t91Var.j;
                    boolean zIsEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = t91Var.k;
                    boolean zIsEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = t91Var.i;
                    boolean zIsEmpty4 = arrayList4.isEmpty();
                    if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
                        z = false;
                    } else {
                        for (rx5 rx5Var : arrayList) {
                            View view = rx5Var.a;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                            t91Var.q.add(rx5Var);
                            viewPropertyAnimatorAnimate.setDuration(j).alpha(0.0f).setListener(new o91(t91Var, rx5Var, viewPropertyAnimatorAnimate, view)).start();
                            arrayList = arrayList;
                            zIsEmpty = zIsEmpty;
                        }
                        boolean z2 = zIsEmpty;
                        arrayList.clear();
                        if (!zIsEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            t91Var.m.add(arrayList5);
                            arrayList2.clear();
                            n91 n91Var = new n91(t91Var, arrayList5, 0);
                            if (z2) {
                                n91Var.run();
                            } else {
                                View view2 = ((s91) arrayList5.get(0)).a.a;
                                WeakHashMap weakHashMap = nw7.a;
                                view2.postOnAnimationDelayed(n91Var, j);
                            }
                        }
                        if (!zIsEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            t91Var.n.add(arrayList6);
                            arrayList3.clear();
                            n91 n91Var2 = new n91(t91Var, arrayList6, 1);
                            if (z2) {
                                n91Var2.run();
                            } else {
                                View view3 = ((r91) arrayList6.get(0)).a.a;
                                WeakHashMap weakHashMap2 = nw7.a;
                                view3.postOnAnimationDelayed(n91Var2, j);
                            }
                        }
                        if (zIsEmpty4) {
                            z = false;
                        } else {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            t91Var.l.add(arrayList7);
                            arrayList4.clear();
                            n91 n91Var3 = new n91(t91Var, arrayList7, 2);
                            if (z2 && zIsEmpty2 && zIsEmpty3) {
                                n91Var3.run();
                                z = false;
                            } else {
                                if (z2) {
                                    j = 0;
                                }
                                long jMax = Math.max(!zIsEmpty2 ? t91Var.e : 0L, zIsEmpty3 ? 0L : t91Var.f) + j;
                                z = false;
                                View view4 = ((rx5) arrayList7.get(0)).a;
                                WeakHashMap weakHashMap3 = nw7.a;
                                view4.postOnAnimationDelayed(n91Var3, jMax);
                            }
                        }
                    }
                } else {
                    z = false;
                }
                recyclerView.J0 = z;
                break;
        }
    }
}
