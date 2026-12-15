package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i98 extends i4 {
    public static final Parcelable.Creator<i98> CREATOR = new j98(0);
    public final GoogleSignInAccount A;
    public final int x;
    public final Account y;
    public final int z;

    public i98(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.x = i;
        this.y = account;
        this.z = i2;
        this.A = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iH1 = q58.h1(parcel, 20293);
        q58.g1(parcel, 1, 4);
        parcel.writeInt(this.x);
        q58.b1(parcel, 2, this.y, i);
        q58.g1(parcel, 3, 4);
        parcel.writeInt(this.z);
        q58.b1(parcel, 4, this.A, i);
        q58.i1(parcel, iH1);
    }
}
