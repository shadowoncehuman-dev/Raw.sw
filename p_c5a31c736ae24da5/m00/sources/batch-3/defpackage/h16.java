package defpackage;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h16 {
    public final String a;
    public final String b;
    public final String[] c;
    public final String d;
    public final String e;
    public final String[] f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final Uri n;
    public final String o;
    public final Integer p;
    public final Integer q;
    public final Integer r;
    public final int[] s;
    public final Long t;
    public final boolean u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final long[] z;

    public h16(lq4 lq4Var) {
        String[] strArr;
        String[] strArr2;
        this.a = lq4Var.i("gcm.n.title");
        this.b = lq4Var.f("gcm.n.title");
        Object[] objArrE = lq4Var.e("gcm.n.title");
        if (objArrE == null) {
            strArr = null;
        } else {
            strArr = new String[objArrE.length];
            for (int i = 0; i < objArrE.length; i++) {
                strArr[i] = String.valueOf(objArrE[i]);
            }
        }
        this.c = strArr;
        this.d = lq4Var.i("gcm.n.body");
        this.e = lq4Var.f("gcm.n.body");
        Object[] objArrE2 = lq4Var.e("gcm.n.body");
        if (objArrE2 == null) {
            strArr2 = null;
        } else {
            strArr2 = new String[objArrE2.length];
            for (int i2 = 0; i2 < objArrE2.length; i2++) {
                strArr2[i2] = String.valueOf(objArrE2[i2]);
            }
        }
        this.f = strArr2;
        this.g = lq4Var.i("gcm.n.icon");
        String strI = lq4Var.i("gcm.n.sound2");
        this.i = TextUtils.isEmpty(strI) ? lq4Var.i("gcm.n.sound") : strI;
        this.j = lq4Var.i("gcm.n.tag");
        this.k = lq4Var.i("gcm.n.color");
        this.l = lq4Var.i("gcm.n.click_action");
        this.m = lq4Var.i("gcm.n.android_channel_id");
        String strI2 = lq4Var.i("gcm.n.link_android");
        strI2 = TextUtils.isEmpty(strI2) ? lq4Var.i("gcm.n.link") : strI2;
        this.n = TextUtils.isEmpty(strI2) ? null : Uri.parse(strI2);
        this.h = lq4Var.i("gcm.n.image");
        this.o = lq4Var.i("gcm.n.ticker");
        this.p = lq4Var.b("gcm.n.notification_priority");
        this.q = lq4Var.b("gcm.n.visibility");
        this.r = lq4Var.b("gcm.n.notification_count");
        this.u = lq4Var.a("gcm.n.sticky");
        this.v = lq4Var.a("gcm.n.local_only");
        this.w = lq4Var.a("gcm.n.default_sound");
        this.x = lq4Var.a("gcm.n.default_vibrate_timings");
        this.y = lq4Var.a("gcm.n.default_light_settings");
        this.t = lq4Var.g();
        this.s = lq4Var.d();
        this.z = lq4Var.j();
    }

    public final Uri a() {
        String str = this.h;
        if (str != null) {
            return Uri.parse(str);
        }
        return null;
    }
}
