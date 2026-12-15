package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m98 extends uo2 {
    public static final s58 l = new s58("Auth.Api.Identity.SignIn.API", new x78(4), new v60(14));
    public final String k;

    public m98(Activity activity, ca8 ca8Var) {
        super(activity, activity, l, ca8Var, to2.c);
        byte[] bArr = new byte[16];
        o98.a.nextBytes(bArr);
        this.k = Base64.encodeToString(bArr, 11);
    }

    public static String c(Intent intent) throws zd {
        mc6 mc6Var;
        Parcelable.Creator creator = Status.CREATOR;
        byte[] byteArrayExtra = intent.getByteArrayExtra("status");
        if (byteArrayExtra == null) {
            mc6Var = null;
        } else {
            lq7.l(creator);
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
            parcelObtain.setDataPosition(0);
            mc6Var = (mc6) creator.createFromParcel(parcelObtain);
            parcelObtain.recycle();
        }
        Status status = (Status) mc6Var;
        if (status == null) {
            throw new zd(Status.F);
        }
        if (status.x > 0) {
            throw new zd(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new zd(Status.D);
    }
}
