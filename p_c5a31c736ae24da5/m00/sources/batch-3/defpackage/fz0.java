package defpackage;

import android.util.Log;
import com.testranker.android.MainActivity;
import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fz0 extends mw4 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz0(kg2 kg2Var) {
        super(false);
        this.A = 1;
        this.B = kg2Var;
    }

    @Override // defpackage.mw4
    public void a() {
        switch (this.A) {
            case NotificationsService.ERROR_CODE /* 1 */:
                kg2 kg2Var = (kg2) this.B;
                if (kg2.L(3)) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + kg2Var);
                }
                if (kg2.L(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + kg2Var.h);
                }
                ov ovVar = kg2Var.h;
                if (ovVar != null) {
                    ovVar.s = false;
                    ovVar.d();
                    kg2Var.h.k(true, new lt1(9, kg2Var));
                    kg2Var.h.e(false, true);
                    kg2Var.i = true;
                    kg2Var.z(true);
                    kg2Var.F();
                    kg2Var.i = false;
                    kg2Var.h = null;
                }
                break;
        }
    }

    @Override // defpackage.mw4
    public final void b() {
        int i = this.A;
        Object obj = this.B;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                ((gz0) obj).setIconified(true);
                break;
            case NotificationsService.ERROR_CODE /* 1 */:
                kg2 kg2Var = (kg2) obj;
                if (kg2.L(3)) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + kg2Var);
                }
                fz0 fz0Var = kg2Var.j;
                ArrayList<hw6> arrayList = kg2Var.n;
                kg2Var.i = true;
                kg2Var.z(true);
                kg2Var.i = false;
                if (kg2Var.h != null) {
                    if (!arrayList.isEmpty()) {
                        LinkedHashSet linkedHashSet = new LinkedHashSet(kg2.G(kg2Var.h));
                        for (hw6 hw6Var : arrayList) {
                            Iterator it = linkedHashSet.iterator();
                            while (it.hasNext()) {
                                hw6Var.b((uf2) it.next());
                            }
                        }
                    }
                    Iterator it2 = kg2Var.h.a.iterator();
                    while (it2.hasNext()) {
                        uf2 uf2Var = ((yg2) it2.next()).b;
                        if (uf2Var != null) {
                            uf2Var.J = false;
                        }
                    }
                    for (ib1 ib1Var : kg2Var.f(new ArrayList(Collections.singletonList(kg2Var.h)), 0, 1)) {
                        ArrayList arrayList2 = ib1Var.c;
                        if (kg2.L(3)) {
                            Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                        }
                        ib1Var.l(arrayList2);
                        ib1Var.c(arrayList2);
                    }
                    Iterator it3 = kg2Var.h.a.iterator();
                    while (it3.hasNext()) {
                        uf2 uf2Var2 = ((yg2) it3.next()).b;
                        if (uf2Var2 != null && uf2Var2.d0 == null) {
                            kg2Var.g(uf2Var2).k();
                        }
                    }
                    kg2Var.h = null;
                    kg2Var.i0();
                    if (kg2.L(3)) {
                        Log.d("FragmentManager", "Op is being set to null");
                        Log.d("FragmentManager", "OnBackPressedCallback enabled=" + fz0Var.x + " for  FragmentManager " + kg2Var);
                    }
                } else if (fz0Var.x) {
                    if (kg2.L(3)) {
                        Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                    }
                    kg2Var.T();
                } else {
                    if (kg2.L(3)) {
                        Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                    }
                    kg2Var.g.d();
                }
                break;
            case 2:
                ((Function1) obj).invoke(this);
                break;
            case 3:
                g(false);
                ((MainActivity) obj).onBackPressed();
                g(true);
                break;
            default:
                ((kh) obj).invoke();
                break;
        }
    }

    @Override // defpackage.mw4
    public void c(nv nvVar) {
        switch (this.A) {
            case NotificationsService.ERROR_CODE /* 1 */:
                kg2 kg2Var = (kg2) this.B;
                if (kg2.L(2)) {
                    Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + kg2Var);
                }
                if (kg2Var.h != null) {
                    for (ib1 ib1Var : kg2Var.f(new ArrayList(Collections.singletonList(kg2Var.h)), 0, 1)) {
                        ib1Var.getClass();
                        nvVar.getClass();
                        if (kg2.L(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + nvVar.c);
                        }
                        ArrayList arrayList = ib1Var.c;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ml0.n0(arrayList2, ((ut6) it.next()).k);
                        }
                        List listB1 = gl0.b1(gl0.f1(arrayList2));
                        int size = listB1.size();
                        for (int i = 0; i < size; i++) {
                            ((tt6) listB1.get(i)).d(nvVar, ib1Var.a);
                        }
                    }
                    Iterator it2 = kg2Var.n.iterator();
                    while (it2.hasNext()) {
                        ((hw6) it2.next()).getClass();
                    }
                }
                break;
            default:
                super.c(nvVar);
                break;
        }
    }

    @Override // defpackage.mw4
    public void d(nv nvVar) {
        switch (this.A) {
            case NotificationsService.ERROR_CODE /* 1 */:
                kg2 kg2Var = (kg2) this.B;
                if (kg2.L(3)) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + kg2Var);
                }
                kg2Var.w();
                kg2Var.x(new jg2(kg2Var), false);
                break;
            default:
                super.d(nvVar);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fz0(int i, Object obj) {
        super(true);
        this.A = i;
        this.B = obj;
    }
}
