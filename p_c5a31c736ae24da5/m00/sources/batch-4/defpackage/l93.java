package defpackage;

import android.os.Trace;
import java.util.LinkedHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Ll93;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "k93", "expo-modules-core_release"}, k = 1, mv = {ma5.FLOAT_FIELD_NUMBER, ma5.FLOAT_FIELD_NUMBER, 0}, xi = 48)
public final class l93 extends hf4 {
    public lx3 a;

    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", l93.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "ExpoModulesCoreJSLogger";
            lf4Var.b("ExpoModulesCoreJSLogger.onNewError", "ExpoModulesCoreJSLogger.onNewWarning", "ExpoModulesCoreJSLogger.onNewDebug", "ExpoModulesCoreJSLogger.onNewInfo", "ExpoModulesCoreJSLogger.onNewTrace");
            LinkedHashMap linkedHashMap = lf4Var.n;
            fv1 fv1Var = fv1.x;
            linkedHashMap.put(fv1Var, new fz(fv1Var, new o4(15, this)));
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
