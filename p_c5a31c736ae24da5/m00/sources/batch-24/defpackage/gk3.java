package defpackage;

import io.github.expo.kolibri.binary.BinaryTag;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gk3 implements pj2 {
    public final /* synthetic */ int x;
    public final hk3 y;

    public /* synthetic */ gk3(hk3 hk3Var, int i) {
        this.x = i;
        this.y = hk3Var;
    }

    @Override // defpackage.pj2
    public final Object invoke() {
        int i = this.x;
        hk3 hk3Var = this.y;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                return hk3Var.a(hk3Var.x);
            default:
                gz5 gz5Var = hk3Var.y;
                Type type = gz5Var != null ? (Type) gz5Var.invoke() : null;
                type.getClass();
                return by5.c(type);
        }
    }
}
