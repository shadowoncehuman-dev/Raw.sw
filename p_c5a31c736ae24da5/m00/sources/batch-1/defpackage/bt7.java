package defpackage;

import com.truecaller.android.sdk.common.models.CreateInstallationModel;
import com.truecaller.android.sdk.common.models.VerifyInstallationModel;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface bt7 {
    @bz4("create")
    xa0<Map<String, Object>> a(@br2("clientId") String str, @br2("fingerPrint") String str2, @e30 CreateInstallationModel createInstallationModel);

    @bz4("verify")
    xa0<Map<String, Object>> b(@br2("clientId") String str, @br2("fingerPrint") String str2, @e30 VerifyInstallationModel verifyInstallationModel);

    @bz4("verify")
    xa0<Map<String, Object>> c(@br2("appKey") String str, @br2("fingerPrint") String str2, @e30 VerifyInstallationModel verifyInstallationModel);

    @bz4("create")
    xa0<Map<String, Object>> d(@br2("appKey") String str, @br2("fingerPrint") String str2, @e30 CreateInstallationModel createInstallationModel);
}
