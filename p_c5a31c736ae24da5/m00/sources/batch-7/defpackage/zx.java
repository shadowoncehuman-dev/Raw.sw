package defpackage;

import android.content.Context;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class zx implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Context y;

    public /* synthetic */ zx(Context context, int i) {
        this.x = i;
        this.y = context;
    }

    public final Object invoke() {
        int i = this.x;
        Context context = this.y;
        switch (i) {
            case 0:
                UUID uuidJ0 = new ba5(context, 12).J0();
                long mostSignificantBits = uuidJ0.getMostSignificantBits() ^ uuidJ0.getLeastSignificantBits();
                long j = (mostSignificantBits ^ (mostSignificantBits >>> 30)) * (-4658895280553007687L);
                long j2 = (j ^ (j >>> 27)) * (-7723592293110705685L);
                long j3 = j2 ^ (j2 >>> 31);
                return Double.valueOf((((j3 >>> 22) * 2048.0d) + ((j3 >>> 11) & 2047)) / 9.007199254740992E15d);
            case 1:
                return Long.valueOf(context.getSharedPreferences("dev.expo.observe", 0).getLong("lastDispatchedMetricId", -1L));
            default:
                return Long.valueOf(context.getSharedPreferences("dev.expo.observe", 0).getLong("lastDispatchedLogId", -1L));
        }
    }
}
