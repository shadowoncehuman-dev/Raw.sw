package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class fj8 extends b88 implements IInterface {
    public final int h;

    public fj8(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 2);
        lq7.g(bArr.length == 25);
        this.h = Arrays.hashCode(bArr);
    }

    public static byte[] N(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            p70.g(e);
            return null;
        }
    }

    public final boolean J(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            sw2 sw2VarM = M();
            parcel2.writeNoException();
            ld8.b(parcel2, sw2VarM);
            return true;
        }
        if (i != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.h);
        return true;
    }

    public abstract byte[] L();

    public final sw2 M() {
        return new yu4(L());
    }

    public final boolean equals(Object obj) {
        sw2 sw2VarM;
        if (obj instanceof fj8) {
            try {
                fj8 fj8Var = (fj8) obj;
                if (fj8Var.h == this.h && (sw2VarM = fj8Var.M()) != null) {
                    return Arrays.equals(L(), (byte[]) yu4.M(sw2VarM));
                }
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.h;
    }
}
