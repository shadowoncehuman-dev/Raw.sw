package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w98 extends b88 implements IInterface {
    public final /* synthetic */ int h;
    public final /* synthetic */ x98 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w98(x98 x98Var, int i) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", 1);
        this.h = i;
        this.i = x98Var;
    }

    public final boolean I(int i, Parcel parcel, Parcel parcel2) {
        x98 x98Var = this.i;
        int i2 = this.h;
        switch (i) {
            case 101:
                r98.c(parcel);
                p70.b();
                return false;
            case 102:
                Status status = (Status) r98.a(parcel, Status.CREATOR);
                r98.c(parcel);
                switch (i2) {
                    case 0:
                        x98Var.e(status);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            case 103:
                Status status2 = (Status) r98.a(parcel, Status.CREATOR);
                r98.c(parcel);
                switch (i2) {
                    case 1:
                        x98Var.e(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
