package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class ia3 {
    public static final List a;
    public static final List b;
    public static final Map c;
    public static final LinkedHashMap d;

    static {
        vc vcVar = vc.C;
        vc vcVar2 = vc.B;
        vc vcVar3 = vc.A;
        vc vcVar4 = vc.y;
        vc vcVar5 = vc.z;
        List listT = hl0.T(new vc[]{vcVar3, vcVar4, vcVar5, vcVar, vcVar2});
        a = listT;
        List listS = hl0.S(vcVar5);
        b = listS;
        nf2 nf2Var = hf3.a;
        yq4 yq4Var = yq4.z;
        Map mapU = x14.U(new Pair[]{new Pair(nf2Var, new ha3(new zq4(yq4Var), listT, false)), new Pair(hf3.b, new ha3(new zq4(yq4Var), listT, false)), new Pair(hf3.c, new ha3(new zq4(yq4.x), listT))});
        c = mapU;
        d = x14.W(mapU, x14.U(new Pair[]{new Pair(hf3.h, new ha3(new zq4(yq4Var), listS)), new Pair(hf3.i, new ha3(new zq4(yq4.y), listS))}));
    }
}
