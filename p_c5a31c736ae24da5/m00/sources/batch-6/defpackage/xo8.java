package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xo8 extends w78 {
    public final sw2 L(yu4 yu4Var, String str, int i) {
        Parcel parcelI = I();
        ld8.b(parcelI, yu4Var);
        parcelI.writeString(str);
        parcelI.writeInt(i);
        Parcel parcelE = e(parcelI, 2);
        sw2 sw2VarL = yu4.L(parcelE.readStrongBinder());
        parcelE.recycle();
        return sw2VarL;
    }

    public final sw2 M(yu4 yu4Var, String str, int i) {
        Parcel parcelI = I();
        ld8.b(parcelI, yu4Var);
        parcelI.writeString(str);
        parcelI.writeInt(i);
        Parcel parcelE = e(parcelI, 4);
        sw2 sw2VarL = yu4.L(parcelE.readStrongBinder());
        parcelE.recycle();
        return sw2VarL;
    }

    public final sw2 N(yu4 yu4Var, String str, boolean z, long j) {
        Parcel parcelI = I();
        ld8.b(parcelI, yu4Var);
        parcelI.writeString(str);
        parcelI.writeInt(z ? 1 : 0);
        parcelI.writeLong(j);
        Parcel parcelE = e(parcelI, 7);
        sw2 sw2VarL = yu4.L(parcelE.readStrongBinder());
        parcelE.recycle();
        return sw2VarL;
    }

    public final sw2 O(yu4 yu4Var, String str, int i, yu4 yu4Var2) {
        Parcel parcelI = I();
        ld8.b(parcelI, yu4Var);
        parcelI.writeString(str);
        parcelI.writeInt(i);
        ld8.b(parcelI, yu4Var2);
        Parcel parcelE = e(parcelI, 8);
        sw2 sw2VarL = yu4.L(parcelE.readStrongBinder());
        parcelE.recycle();
        return sw2VarL;
    }
}
