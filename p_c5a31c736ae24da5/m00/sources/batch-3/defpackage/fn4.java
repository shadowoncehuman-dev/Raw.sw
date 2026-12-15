package defpackage;

import java.util.Date;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class fn4 implements pj2 {
    public final /* synthetic */ m46 A;
    public final /* synthetic */ vv5 B;
    public final /* synthetic */ Date C;
    public final /* synthetic */ long D;
    public final /* synthetic */ gn4 x;
    public final /* synthetic */ UUID y;
    public final /* synthetic */ sa6 z;

    public /* synthetic */ fn4(gn4 gn4Var, UUID uuid, sa6 sa6Var, m46 m46Var, vv5 vv5Var, Date date, long j) {
        this.x = gn4Var;
        this.y = uuid;
        this.z = sa6Var;
        this.A = m46Var;
        this.B = vv5Var;
        this.C = date;
        this.D = j;
    }

    public final Object invoke() {
        this.x.b(this.y, this.z, this.A, this.B.a, this.C, this.D, null);
        return Unit.INSTANCE;
    }
}
