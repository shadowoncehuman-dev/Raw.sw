package defpackage;

import com.truecaller.android.sdk.common.models.TrueProfile;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface bc5 {
    @bz4("profile")
    xa0<JSONObject> a(@br2("Authorization") String str, @e30 TrueProfile trueProfile);

    @kl2("profile")
    xa0<TrueProfile> b(@br2("Authorization") String str);
}
