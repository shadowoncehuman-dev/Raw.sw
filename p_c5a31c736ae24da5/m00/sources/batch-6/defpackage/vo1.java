package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvo1;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-eas-client_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class vo1 extends hf4 {
    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", vo1.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).i;
            lf4Var.l = "EASClient";
            oq0 oq0Var = new oq0("clientID");
            oq0Var.b = new uo1(this, 0);
            linkedHashMap.put("clientID", oq0Var);
            oq0 oq0Var2 = new oq0("deterministicUniformValue");
            oq0Var2.b = new uo1(this, 1);
            linkedHashMap.put("deterministicUniformValue", oq0Var2);
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
