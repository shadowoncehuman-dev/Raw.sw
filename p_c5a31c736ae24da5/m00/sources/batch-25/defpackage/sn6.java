package defpackage;

import io.github.expo.modules.v2.sharedobjects.SharedObjectRegistry;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class sn6 implements Function {
    public final /* synthetic */ kj6 a;

    public /* synthetic */ sn6(kj6 kj6Var) {
        this.a = kj6Var;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return SharedObjectRegistry.c(this.a, obj);
    }
}
