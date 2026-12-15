package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class eb1 extends go3 implements pj2 {
    public final /* synthetic */ ViewGroup A;
    public final /* synthetic */ int x = 0;
    public final /* synthetic */ gb1 y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(gb1 gb1Var, Object obj, ViewGroup viewGroup) {
        super(0);
        this.y = gb1Var;
        this.z = obj;
        this.A = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062 */
    public final Object invoke() {
        int i = this.x;
        ViewGroup viewGroup = this.A;
        Object obj = this.z;
        gb1 gb1Var = this.y;
        switch (i) {
            case 0:
                gb1Var.f.e(viewGroup, obj);
                break;
            default:
                ArrayList arrayList = gb1Var.c;
                fh2 fh2Var = gb1Var.f;
                if (arrayList.isEmpty()) {
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj2 = gb1Var.k;
                    obj2.getClass();
                    fh2Var.d(obj2, new e(gb1Var, 19, viewGroup));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!((ut6) ((ko8) ((hb1) it.next())).y).g) {
                            if (kg2.L(2)) {
                                Log.v("FragmentManager", "Completing animating immediately");
                            }
                            yc0 yc0Var = new yc0();
                            fh2Var.r(((ut6) ((ko8) ((hb1) arrayList.get(0))).y).c, obj, yc0Var, new ta(20, gb1Var));
                            yc0Var.a();
                        }
                    }
                    if (kg2.L(2)) {
                        Log.v("FragmentManager", "Animating to start");
                    }
                    Object obj3 = gb1Var.k;
                    obj3.getClass();
                    fh2Var.d(obj3, new e(gb1Var, 19, viewGroup));
                }
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb1(gb1 gb1Var, ViewGroup viewGroup, Object obj) {
        super(0);
        this.y = gb1Var;
        this.A = viewGroup;
        this.z = obj;
    }
}
