package defpackage;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sq1 extends dq1 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public sq1(t47 t47Var) {
        this.b = new WeakReference(t47Var);
    }

    public void a() {
        switch (this.a) {
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                t47 t47Var = (t47) this.b.get();
                if (t47Var != null) {
                    t47Var.c();
                }
                break;
        }
    }

    public final void b() {
        int i = this.a;
        WeakReference weakReference = this.b;
        switch (i) {
            case 0:
                tq1.a((EditText) weakReference.get(), 1);
                break;
            default:
                t47 t47Var = (t47) weakReference.get();
                if (t47Var != null) {
                    t47Var.c();
                }
                break;
        }
    }

    public sq1(EditText editText) {
        this.b = new WeakReference(editText);
    }
}
