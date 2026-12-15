package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.l2;
import io.sentry.n3;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k0 implements l2 {
    public String A;
    public Double B;
    public Double C;
    public Double D;
    public Double E;
    public String F;
    public Double G;
    public List H;
    public HashMap I;
    public String x;
    public String y;
    public String z;

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        if (this.x != null) {
            n3Var.y("rendering_system").d(this.x);
        }
        if (this.y != null) {
            n3Var.y("type").d(this.y);
        }
        if (this.z != null) {
            n3Var.y("identifier").d(this.z);
        }
        if (this.A != null) {
            n3Var.y("tag").d(this.A);
        }
        if (this.B != null) {
            n3Var.y("width").q(this.B);
        }
        if (this.C != null) {
            n3Var.y("height").q(this.C);
        }
        if (this.D != null) {
            n3Var.y("x").q(this.D);
        }
        if (this.E != null) {
            n3Var.y("y").q(this.E);
        }
        if (this.F != null) {
            n3Var.y("visibility").d(this.F);
        }
        if (this.G != null) {
            n3Var.y("alpha").q(this.G);
        }
        List list = this.H;
        if (list != null && !list.isEmpty()) {
            n3Var.y("children").v(iLogger, this.H);
        }
        HashMap map = this.I;
        if (map != null) {
            for (String str : map.keySet()) {
                n3Var.y(str).v(iLogger, this.I.get(str));
            }
        }
        n3Var.j();
    }
}
