package defpackage;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uj5 extends mm2 {
    public final boolean R = true;
    public final /* synthetic */ vj5 S;

    public uj5(vj5 vj5Var, int i) {
        this.S = vj5Var;
        ((mm2) this).d = i;
        ((mm2) this).v = false;
    }

    public final void L(MotionEvent motionEvent) {
        om2 om2Var;
        ArrayList arrayList;
        if (((mm2) this).h == 0) {
            vj5 vj5Var = this.S;
            if (vj5Var.f && (om2Var = ((mm2) this).F) != null && ((arrayList = om2Var.f) == null || !arrayList.isEmpty())) {
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        d();
                        vj5Var.f = false;
                        break;
                    }
                } while (((mm2) it.next()).h != 4);
            } else {
                d();
                vj5Var.f = false;
                break;
            }
        }
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 10) {
            k();
        }
    }

    public final boolean r() {
        return this.R;
    }

    public final void u() {
        this.S.f = true;
    }

    public final void w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        L(motionEvent);
    }

    public final void x(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.getClass();
        L(motionEvent);
    }
}
