package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fb1 extends go3 implements pj2 {
    public final /* synthetic */ yx5 A;
    public final /* synthetic */ gb1 x;
    public final /* synthetic */ ViewGroup y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb1(gb1 gb1Var, ViewGroup viewGroup, Object obj, yx5 yx5Var) {
        super(0);
        this.x = gb1Var;
        this.y = viewGroup;
        this.z = obj;
        this.A = yx5Var;
    }

    public final Object invoke() {
        if (kg2.L(2)) {
            Log.v("FragmentManager", "Attempting to create TransitionSeekController");
        }
        gb1 gb1Var = this.x;
        fh2 fh2Var = gb1Var.f;
        ViewGroup viewGroup = this.y;
        Object obj = this.z;
        Object objH = fh2Var.h(viewGroup, obj);
        gb1Var.k = objH;
        if (objH == null) {
            if (kg2.L(2)) {
                Log.v("FragmentManager", "TransitionSeekController was not created.");
            }
            gb1Var.l = true;
        } else {
            this.A.x = new eb1(gb1Var, obj, viewGroup);
            if (kg2.L(2)) {
                Log.v("FragmentManager", "Started executing operations from " + gb1Var.d + " to " + gb1Var.e);
            }
        }
        return Unit.INSTANCE;
    }
}
