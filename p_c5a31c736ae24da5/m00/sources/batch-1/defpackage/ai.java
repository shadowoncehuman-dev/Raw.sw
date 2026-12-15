package defpackage;

import android.os.Trace;
import com.facebook.imageutils.JfifUtil;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lai;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "app-exit_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class ai extends hf4 {
    public static volatile boolean a;
    public static volatile boolean b;

    @Override // defpackage.hf4
    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", ai.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            lf4Var.l = "AppExit";
            kd[] kdVarArr = new kd[0];
            LinkedHashMap linkedHashMap2 = j56.a;
            h56 h56Var = (h56) linkedHashMap2.get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap2.put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("wasActivityRestored", new u47("wasActivityRestored", kdVarArr, h56Var, new st6(29)));
            kd[] kdVarArr2 = new kd[0];
            h56 h56Var3 = (h56) linkedHashMap2.get(Object.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Object.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Object.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap2.put(Object.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("exitApp", new u47("exitApp", kdVarArr2, h56Var3, new c1(7, this)));
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
