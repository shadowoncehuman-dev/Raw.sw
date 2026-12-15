package defpackage;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p31 implements ub2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ p31(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00af */
    public final Object d(Object obj, rt0 rt0Var) throws Throwable {
        o31 o31Var;
        int i = this.x;
        ov0 ov0Var = ov0.x;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                if (rt0Var instanceof o31) {
                    o31Var = (o31) rt0Var;
                    int i2 = o31Var.y;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        o31Var.y = i2 - Integer.MIN_VALUE;
                    } else {
                        o31Var = new o31(this, rt0Var);
                    }
                } else {
                    o31Var = new o31(this, rt0Var);
                }
                Object obj3 = o31Var.x;
                int i3 = o31Var.y;
                if (i3 != 0) {
                    if (i3 == 1) {
                        tn2.C(obj3);
                        return Unit.INSTANCE;
                    }
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(obj3);
                ub2 ub2Var = (ub2) obj2;
                mz6 mz6Var = (mz6) obj;
                if (mz6Var instanceof zu5) {
                    throw ((zu5) mz6Var).b;
                }
                if (!(mz6Var instanceof b21)) {
                    if (mz6Var instanceof b92 ? true : mz6Var instanceof zk7) {
                        a66.m("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    } else {
                        c82.b();
                    }
                    return null;
                }
                Object obj4 = ((b21) mz6Var).b;
                o31Var.y = 1;
                if (ub2Var.d(obj4, o31Var) == ov0Var) {
                    return ov0Var;
                }
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                c41 c41Var = (c41) obj2;
                if (c41Var.E.q() instanceof b92) {
                    return Unit.INSTANCE;
                }
                Object objD = c41.d(c41Var, true, rt0Var);
                return objD == ov0Var ? objD : Unit.INSTANCE;
            case 2:
                ((yx5) obj2).x = obj;
                throw new w0(this);
            default:
                eu3 eu3Var = (eu3) obj;
                fv6 fv6Var = ((fv3) obj2).h;
                ql qlVar = eu3Var.a;
                int i4 = eu3Var.b;
                int i5 = eu3Var.c;
                int i6 = eu3Var.d;
                qlVar.getClass();
                Map mapR = y14.R(new Pair("assetInfo", x14.U(new Pair[]{new Pair("name", qlVar.n), new Pair("successfulAssetCount", Integer.valueOf(i4)), new Pair("failedAssetCount", Integer.valueOf(i5)), new Pair("totalAssetCount", Integer.valueOf(i6))})));
                ((hz6) fv6Var.x).G.c("AppController appLoaderTask didLoadAsset: " + mapR, ho7.y, null, qlVar.k);
                return Unit.INSTANCE;
        }
    }
}
