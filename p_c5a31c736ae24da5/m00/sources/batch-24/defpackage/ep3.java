package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ep3 implements Function1 {
    public final /* synthetic */ int x;
    public final fp3 y;

    public /* synthetic */ ep3(fp3 fp3Var, int i) {
        this.x = i;
        this.y = fp3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.x;
        fp3 fp3Var = this.y;
        vi4 vi4Var = (vi4) obj;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                vi4Var.getClass();
                return fp3Var.N(vi4Var);
            default:
                vi4Var.getClass();
                return fp3Var.O(vi4Var);
        }
    }
}
