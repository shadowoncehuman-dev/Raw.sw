package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import expo.modules.notifications.service.NotificationsService;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i16 extends i4 {
    public static final Parcelable.Creator<i16> CREATOR = new cg4(12);
    public final Bundle x;
    public ok y;
    public h16 z;

    public i16(Bundle bundle) {
        this.x = bundle;
    }

    public final Map b() {
        if (this.y == null) {
            ok okVar = new ok(0);
            Bundle bundle = this.x;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        okVar.put(str, str2);
                    }
                }
            }
            this.y = okVar;
        }
        return this.y;
    }

    public final String c() {
        Bundle bundle = this.x;
        String string = bundle.getString(NotificationsService.GOOGLE_MESSAGE_ID_KEY);
        return string == null ? bundle.getString("message_id") : string;
    }

    public final h16 d() {
        if (this.z == null) {
            Bundle bundle = this.x;
            if (lq4.k(bundle)) {
                this.z = new h16(new lq4(0, bundle));
            }
        }
        return this.z;
    }

    public final int f() {
        Bundle bundle = this.x;
        String string = bundle.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(bundle.getString("google.priority_reduced"))) {
                return 2;
            }
            string = bundle.getString("google.priority");
        }
        if ("high".equals(string)) {
            return 1;
        }
        return "normal".equals(string) ? 2 : 0;
    }

    public final long g() {
        Object obj = this.x.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    public final int h() {
        Object obj = this.x.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.Z0(parcel, 2, this.x);
        q58.i1(parcel, iH1);
    }
}
