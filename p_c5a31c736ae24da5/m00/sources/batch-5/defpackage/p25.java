package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface p25 {
    static void b(p25 p25Var, cd5 cd5Var, String... strArr) {
        jm4 jm4Var = new jm4(25, cd5Var);
        if (p25Var == null) {
            cd5Var.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?", null);
        } else {
            ((y25) p25Var).j(new x25(jm4Var), (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    static void e(p25 p25Var, cd5 cd5Var, String... strArr) {
        pm4 pm4Var = new pm4(24, cd5Var);
        if (p25Var == null) {
            cd5Var.reject("E_NO_PERMISSIONS", "Permissions module is null. Are you sure all the installed Expo modules are properly linked?", null);
        } else {
            y25 y25Var = (y25) p25Var;
            y25Var.h(new v25(y25Var, pm4Var, strArr), (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }
}
