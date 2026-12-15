package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y92 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    public y92(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        int i = l17.a;
        lq7.o("ApplicationId must be set.", true ^ (str == null || str.trim().isEmpty()));
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static y92 a(Context context) {
        s58 s58Var = new s58(context, 28);
        String strI = s58Var.i("google_app_id");
        if (TextUtils.isEmpty(strI)) {
            return null;
        }
        return new y92(strI, s58Var.i("google_api_key"), s58Var.i("firebase_database_url"), s58Var.i("ga_trackingId"), s58Var.i("gcm_defaultSenderId"), s58Var.i("google_storage_bucket"), s58Var.i("project_id"));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y92)) {
            return false;
        }
        y92 y92Var = (y92) obj;
        return ek8.n(this.b, y92Var.b) && ek8.n(this.a, y92Var.a) && ek8.n(this.c, y92Var.c) && ek8.n(this.d, y92Var.d) && ek8.n(this.e, y92Var.e) && ek8.n(this.f, y92Var.f) && ek8.n(this.g, y92Var.g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.a, this.c, this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        be1 be1Var = new be1(25, this);
        be1Var.d(this.b, "applicationId");
        be1Var.d(this.a, "apiKey");
        be1Var.d(this.c, "databaseUrl");
        be1Var.d(this.e, "gcmSenderId");
        be1Var.d(this.f, "storageBucket");
        be1Var.d(this.g, "projectId");
        return be1Var.toString();
    }
}
