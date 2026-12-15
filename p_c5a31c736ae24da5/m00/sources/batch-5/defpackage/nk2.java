package defpackage;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lnk2;", "Lm61;", "expo-modules-core_release"}, k = WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER, mv = {2, 2, 0}, xi = 48)
public final class nk2 extends m61 {
    public nk2(String str, String str2, CodedException codedException) {
        str.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder("Call to function '");
        sb.append(str2);
        sb.append(".");
        super(bv0.j(sb, str, "' has been rejected."), codedException);
    }
}
