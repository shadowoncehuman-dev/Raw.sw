package defpackage;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cu5 {
    public static final void a(cu5 cu5Var, fo5 fo5Var) {
        cu5Var.getClass();
        if ((fo5Var.getStagedInputType() & 12290) == 0 || (fo5Var.getStagedInputType() & 128) == 0) {
            return;
        }
        c(fo5Var, 128, 16);
    }

    public static final boolean b(cu5 cu5Var) {
        cu5Var.getClass();
        String str = Build.MANUFACTURER;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return Build.VERSION.SDK_INT == 29 && m17.j0(lowerCase, "xiaomi", false);
    }

    public static void c(fo5 fo5Var, int i, int i2) {
        fo5Var.setStagedInputType(((~i) & fo5Var.getStagedInputType()) | i2);
    }
}
