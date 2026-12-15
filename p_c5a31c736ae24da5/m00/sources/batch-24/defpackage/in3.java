package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class in3 extends go3 implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ xa0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ in3(xa0 xa0Var, int i) {
        super(1);
        this.x = i;
        this.y = xa0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        xa0 xa0Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                xa0Var.cancel();
                break;
            case 1:
                xa0Var.cancel();
                break;
            default:
                xa0Var.cancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
