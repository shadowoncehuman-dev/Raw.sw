package io.sentry;

import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class v4 {
    public io.sentry.protocol.r A;
    public AbstractMap B;
    public String C;
    public String D;
    public String E;
    public io.sentry.protocol.i0 F;
    public transient io.sentry.exception.a G;
    public String H;
    public String I;
    public List J;
    public io.sentry.protocol.f K;
    public AbstractMap L;
    public io.sentry.protocol.w x;
    public final io.sentry.protocol.e y;
    public io.sentry.protocol.u z;

    public v4(io.sentry.protocol.w wVar) {
        this.y = new io.sentry.protocol.e();
        this.x = wVar;
    }

    public final Throwable a() {
        io.sentry.exception.a aVar = this.G;
        return aVar != null ? aVar.y : aVar;
    }

    public final void b(String str, String str2) {
        if (this.B == null) {
            this.B = new HashMap();
        }
        if (str == null) {
            return;
        }
        AbstractMap abstractMap = this.B;
        if (str2 != null) {
            abstractMap.put(str, str2);
        } else if (abstractMap != null) {
            abstractMap.remove(str);
        }
    }

    public final void c(Map map) {
        this.B = map != null ? new HashMap(map) : null;
    }

    public v4() {
        this(new io.sentry.protocol.w());
    }
}
