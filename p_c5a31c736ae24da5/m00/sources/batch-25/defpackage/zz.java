package defpackage;

import io.github.expo.kolibri.binary.StringScratch;
import io.github.expo.modules.v2.args.Trampoline;
import java.util.function.Supplier;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class zz extends ThreadLocal {
    public final /* synthetic */ int a;
    public final /* synthetic */ Supplier b;

    public /* synthetic */ zz(Supplier supplier, int i) {
        this.a = i;
        this.b = supplier;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        int i = this.a;
        Supplier supplier = this.b;
        switch (i) {
            case 0:
                return supplier.get();
            case 1:
                ((f17) supplier).getClass();
                return new StringScratch();
            case 2:
                ((f17) supplier).getClass();
                return Trampoline.b();
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ((f17) supplier).getClass();
                return Trampoline.c();
            default:
                ((f17) supplier).getClass();
                return Trampoline.a();
        }
    }
}
