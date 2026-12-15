package defpackage;

import android.os.Build;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k13 implements u25 {
    public final /* synthetic */ xc0 a;

    public k13(xc0 xc0Var) {
        this.a = xc0Var;
    }

    @Override // defpackage.u25
    public final void a(HashMap map) {
        int i = Build.VERSION.SDK_INT;
        xc0 xc0Var = this.a;
        if (i >= 29) {
            t25 t25Var = (t25) map.get("android.permission.CAMERA");
            if ((t25Var != null ? t25Var.a : 0) == 1) {
                xc0Var.resumeWith(Unit.INSTANCE);
                return;
            } else {
                xc0Var.resumeWith(new z46(new iq7()));
                return;
            }
        }
        t25 t25Var2 = (t25) map.get("android.permission.WRITE_EXTERNAL_STORAGE");
        if ((t25Var2 != null ? t25Var2.a : 0) == 1) {
            t25 t25Var3 = (t25) map.get("android.permission.CAMERA");
            if ((t25Var3 != null ? t25Var3.a : 0) == 1) {
                xc0Var.resumeWith(Unit.INSTANCE);
                return;
            }
        }
        xc0Var.resumeWith(new z46(new iq7()));
    }
}
