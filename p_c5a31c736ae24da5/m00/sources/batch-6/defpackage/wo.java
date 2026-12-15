package defpackage;

import expo.modules.audio.BaseAudioPlayer;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class wo implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ wo(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    public final Object invoke() {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case 0:
                if (bqVar.k) {
                    return Unit.INSTANCE;
                }
                qj8.q(bqVar.getAppContext().h, null, null, new ap(1, bqVar, null), 3);
                return Unit.INSTANCE;
            default:
                boolean z = bqVar.n;
                LinkedHashSet linkedHashSet = bqVar.q;
                if (z && !bqVar.h) {
                    if (linkedHashSet.isEmpty()) {
                        on1 on1Var = new on1(bqVar.g());
                        while (on1Var.hasNext()) {
                            r45 r45Var = (r45) on1Var.next();
                            if (((BaseAudioPlayer) r45Var).E || bq.j(r45Var)) {
                            }
                        }
                        bqVar.l();
                        return Unit.INSTANCE;
                    }
                    bqVar.p = !t73.d(bqVar.o, bq.f(bqVar.i));
                    return Unit.INSTANCE;
                }
                List<r45> listW = ij6.W(new a92(bqVar.g(), true, new ul(2, bqVar)));
                if (listW.isEmpty() && linkedHashSet.isEmpty() && !bqVar.h) {
                    return Unit.INSTANCE;
                }
                bqVar.l();
                if (!listW.isEmpty() || !linkedHashSet.isEmpty()) {
                    xo xoVarN = bqVar.n();
                    on1 on1Var2 = new on1(bqVar.g());
                    while (on1Var2.hasNext()) {
                        r45 r45Var2 = (r45) on1Var2.next();
                        r45.p(r45Var2, Float.valueOf(((BaseAudioPlayer) r45Var2).G));
                    }
                    int iOrdinal = xoVarN.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            for (r45 r45Var3 : listW) {
                                ((BaseAudioPlayer) r45Var3).E = true;
                                ((BaseAudioPlayer) r45Var3).L0();
                            }
                        } else if (iOrdinal == 2) {
                            for (r45 r45Var4 : listW) {
                                ((BaseAudioPlayer) r45Var4).E = false;
                                ((BaseAudioPlayer) r45Var4).L0();
                            }
                        } else if (iOrdinal != 3) {
                            c82.b();
                            return null;
                        }
                    }
                }
                return Unit.INSTANCE;
        }
    }
}
