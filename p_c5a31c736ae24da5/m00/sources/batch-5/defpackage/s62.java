package defpackage;

import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s62 implements dk2 {
    public final /* synthetic */ d72 x;

    public s62(d72 d72Var) {
        this.x = d72Var;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        str.getClass();
        this.x.sendEvent("downloadProgress", x14.U(new Pair[]{new Pair("uuid", str), new Pair("data", x14.U(new Pair[]{new Pair("bytesWritten", Long.valueOf(jLongValue)), new Pair("totalBytes", Long.valueOf(jLongValue2))}))}));
        return Unit.INSTANCE;
    }
}
