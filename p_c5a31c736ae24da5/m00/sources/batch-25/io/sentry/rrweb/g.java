package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g extends e implements l2 {
    public f A;
    public int B;
    public float C;
    public float D;
    public int E;
    public int F;
    public HashMap G;
    public HashMap H;

    public g() {
        super(d.MouseInteraction);
        this.E = 2;
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        n3Var.y("type").v(iLogger, this.x);
        n3Var.y("timestamp").b(this.y);
        n3Var.y("data");
        n3Var.l();
        n3Var.y("source").v(iLogger, this.z);
        n3Var.y("type").v(iLogger, this.A);
        n3Var.y("id").b(this.B);
        n3Var.y("x").c(this.C);
        n3Var.y("y").c(this.D);
        n3Var.y("pointerType").b(this.E);
        n3Var.y("pointerId").b(this.F);
        HashMap map = this.H;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.H.get(str);
                n3Var.y(str);
                n3Var.v(iLogger, obj);
            }
        }
        n3Var.j();
        HashMap map2 = this.G;
        if (map2 != null) {
            for (String str2 : map2.keySet()) {
                Object obj2 = this.G.get(str2);
                n3Var.y(str2);
                n3Var.v(iLogger, obj2);
            }
        }
        n3Var.j();
    }
}
