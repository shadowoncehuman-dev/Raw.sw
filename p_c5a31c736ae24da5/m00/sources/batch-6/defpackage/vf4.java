package defpackage;

import android.view.ViewGroup;
import expo.modules.kotlin.views.GroupViewManagerWrapper;
import expo.modules.kotlin.views.SimpleViewManagerWrapper;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class vf4 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        kx7 kx7Var = (kx7) obj;
        int iOrdinal = (ViewGroup.class.isAssignableFrom(kx7Var.b.b) ? ix7.y : ix7.x).ordinal();
        if (iOrdinal == 0) {
            return new SimpleViewManagerWrapper(kx7Var);
        }
        if (iOrdinal == 1) {
            return new GroupViewManagerWrapper(kx7Var);
        }
        c82.b();
        return null;
    }
}
