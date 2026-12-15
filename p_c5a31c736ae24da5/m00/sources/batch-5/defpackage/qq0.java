package defpackage;

import android.os.Trace;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lqq0;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-constants_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class qq0 extends hf4 {
    public final mf4 definition() {
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", qq0.class);
        try {
            lf4 lf4Var = new lf4(this, false);
            lf4Var.l = "ExponentConstants";
            Object obj = ((LinkedHashMap) getAppContext().j.z).get(ConstantsInterface.class);
            if (!(obj instanceof ConstantsInterface)) {
                obj = null;
            }
            ConstantsInterface constantsInterface = (ConstantsInterface) obj;
            if (constantsInterface != null) {
                for (Map.Entry entry : constantsInterface.getConstants().entrySet()) {
                    String str = (String) entry.getKey();
                    oq0 oq0Var = new oq0(str);
                    oq0Var.b = new o4(6, entry);
                    ((ru4) lf4Var).i.put(str, oq0Var);
                }
            }
            ((ru4) lf4Var).f.put("getWebViewUserAgentAsync", new im("getWebViewUserAgentAsync", new kd[0], new zp(5), 1));
            return lf4Var.m();
        } finally {
            Trace.endSection();
        }
    }
}
