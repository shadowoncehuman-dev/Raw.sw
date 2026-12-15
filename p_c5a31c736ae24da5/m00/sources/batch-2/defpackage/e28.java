package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class e28 {
    public static final g28 a;

    static {
        g28 wo4Var;
        try {
            wo4Var = new ax5((WebViewProviderFactoryBoundaryInterface) q40.g(WebViewProviderFactoryBoundaryInterface.class, e74.l()));
        } catch (ClassNotFoundException unused) {
            wo4Var = new wo4(4);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            c82.o(e);
            return;
        }
        a = wo4Var;
    }
}
