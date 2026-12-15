package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratch;
import io.github.expo.modules.v2.args.Trampoline;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f17 implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ f17(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case BinaryTag.BOOLEAN /* 0 */:
                return new StringScratch();
            case 1:
                return Trampoline._overflowArguments$lambda$0();
            case BinaryTag.INT /* 2 */:
                return Trampoline._overflowResult$lambda$1();
            default:
                return Trampoline._argumentsView$lambda$2();
        }
    }
}
