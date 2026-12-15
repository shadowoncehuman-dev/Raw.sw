package defpackage;

import android.os.Looper;
import android.view.View;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.datepicker.MaterialCalendarGridView;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class po implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    public /* synthetic */ po(ey1 ey1Var, int i, boolean z) {
        this.x = 3;
        this.z = ey1Var;
        this.y = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iA;
        int i = this.x;
        int i2 = this.y;
        Object obj = this.z;
        switch (i) {
            case 0:
                ((qo) obj).y.onAudioFocusChange(i2);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                rx1 rx1Var = (rx1) ((d74) obj).z;
                String str = sq7.a;
                k8 k8Var = rx1Var.x.D;
                t61 t61Var = new t61(i2, 3);
                k8Var.getClass();
                t78.s(Looper.myLooper() == ((p57) k8Var.c).a.getLooper());
                k8Var.a++;
                k8Var.t(new e(k8Var, 10, t61Var));
                k8Var.z(Integer.valueOf(i2));
                break;
            case 2:
                b51 b51Var = (b51) obj;
                b51Var.y.remove(Integer.valueOf(i2));
                b51Var.z.remove(Integer.valueOf(i2));
                b51Var.invalidate();
                break;
            case 3:
                ey1 ey1Var = (ey1) obj;
                y61 y61Var = ey1Var.U;
                int i3 = ((py) ey1Var.x[i2].e).y;
                y61Var.W(y61Var.V(), 1033, new q80(26));
                break;
            case 4:
                int[] iArr = MaterialButton.n0;
                ((MaterialButton) obj).setIconSize(i2);
                break;
            case 5:
                MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) obj;
                if (materialCalendarGridView.hasFocus() && i2 != 0) {
                    eg4 eg4VarA = materialCalendarGridView.a();
                    if (i2 == 1) {
                        iA = eg4VarA.b(eg4VarA.f() + 1);
                        if (iA == -1) {
                            iA = eg4VarA.f();
                        }
                    } else {
                        iA = eg4VarA.a(eg4VarA.c() - 1);
                        if (iA == -1) {
                            iA = eg4VarA.c();
                        }
                    }
                    materialCalendarGridView.setSelection(iA);
                    break;
                }
                break;
            case 6:
                AtomicInteger atomicInteger = ReactHostImpl.y;
                ReactInstance reactInstance = (ReactInstance) ((WeakReference) obj).get();
                if (reactInstance != null) {
                    reactInstance.e(i2);
                }
                break;
            case 7:
                ((ve2) obj).r(i2);
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) obj;
                WeakReference weakReference = sideSheetBehavior.p;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if (view != null) {
                    sideSheetBehavior.z(i2, view, false);
                }
                break;
        }
    }

    public /* synthetic */ po(int i, int i2, Object obj) {
        this.x = i2;
        this.z = obj;
        this.y = i;
    }

    public /* synthetic */ po(gg4 gg4Var, MaterialCalendarGridView materialCalendarGridView, int i) {
        this.x = 5;
        this.z = materialCalendarGridView;
        this.y = i;
    }
}
