package defpackage;

import com.facebook.imageutils.JfifUtil;
import expo.modules.kotlin.exception.CodedException;
import java.security.GeneralSecurityException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Las1;", "Lexpo/modules/kotlin/exception/CodedException;", "expo-secure-store_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class as1 extends CodedException {
    /* JADX WARN: Illegal instructions before constructor call */
    public as1(String str, String str2, String str3, GeneralSecurityException generalSecurityException) {
        str2.getClass();
        str3.getClass();
        str = str == null ? "unknown" : str;
        StringBuilder sbO = dr0.o("Could not encrypt the value for key '", str2, "' under keychain '", str3, "'. Caused by: ");
        sbO.append(str);
        super(sbO.toString(), generalSecurityException);
    }
}
