package defpackage;

import com.facebook.react.bridge.ReactApplicationContext;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uo1 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ vo1 y;

    public /* synthetic */ uo1(vo1 vo1Var, int i) {
        this.x = i;
        this.y = vo1Var;
    }

    public final Object invoke() {
        int i = this.x;
        vo1 vo1Var = this.y;
        switch (i) {
            case 0:
                ReactApplicationContext reactApplicationContextF = vo1Var.getAppContext().b.f();
                if (reactApplicationContextF != null) {
                    return new ba5(reactApplicationContextF, 12).J0().toString();
                }
                p70.s("React Application Context is null");
                return null;
            default:
                ReactApplicationContext reactApplicationContextF2 = vo1Var.getAppContext().b.f();
                if (reactApplicationContextF2 == null) {
                    p70.s("React Application Context is null");
                    return null;
                }
                UUID uuidJ0 = new ba5(reactApplicationContextF2, 12).J0();
                long mostSignificantBits = uuidJ0.getMostSignificantBits() ^ uuidJ0.getLeastSignificantBits();
                long j = (mostSignificantBits ^ (mostSignificantBits >>> 30)) * (-4658895280553007687L);
                long j2 = (j ^ (j >>> 27)) * (-7723592293110705685L);
                long j3 = j2 ^ (j2 >>> 31);
                return Double.valueOf((((j3 >>> 22) * 2048.0d) + ((j3 >>> 11) & 2047)) / 9.007199254740992E15d);
        }
    }
}
