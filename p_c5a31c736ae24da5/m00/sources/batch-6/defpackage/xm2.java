package defpackage;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xm2 extends i4 {
    public static final Parcelable.Creator<xm2> CREATOR = new j98(22);
    public static final Scope[] L = new Scope[0];
    public static final v22[] M = new v22[0];
    public String A;
    public IBinder B;
    public Scope[] C;
    public Bundle D;
    public Account E;
    public v22[] F;
    public v22[] G;
    public final boolean H;
    public final int I;
    public boolean J;
    public final String K;
    public final int x;
    public final int y;
    public final int z;

    public xm2(int i, int i2, int i3, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, v22[] v22VarArr, v22[] v22VarArr2, boolean z, int i4, boolean z2, String str2) {
        Account account2;
        Scope[] scopeArr2 = scopeArr == null ? L : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        v22[] v22VarArr3 = M;
        v22[] v22VarArr4 = v22VarArr == null ? v22VarArr3 : v22VarArr;
        v22VarArr3 = v22VarArr2 != null ? v22VarArr2 : v22VarArr3;
        this.x = i;
        this.y = i2;
        this.z = i3;
        if ("com.google.android.gms".equals(str)) {
            this.A = "com.google.android.gms";
        } else {
            this.A = str;
        }
        if (i < 2) {
            account2 = null;
            if (iBinder != null) {
                int i5 = g6.h;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                tv2 kr8Var = iInterfaceQueryLocalInterface instanceof tv2 ? (tv2) iInterfaceQueryLocalInterface : new kr8(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        kr8 kr8Var2 = (kr8) kr8Var;
                        Parcel parcelE = kr8Var2.e(kr8Var2.I(), 2);
                        Account account3 = (Account) ld8.a(parcelE, Account.CREATOR);
                        parcelE.recycle();
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Log.w("AccountAccessor", "Remote account accessor probably died");
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    }
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(jClearCallingIdentity);
                    throw th;
                }
            }
        } else {
            this.B = iBinder;
            account2 = account;
        }
        this.E = account2;
        this.C = scopeArr2;
        this.D = bundle2;
        this.F = v22VarArr4;
        this.G = v22VarArr3;
        this.H = z;
        this.I = i4;
        this.J = z2;
        this.K = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        j98.a(this, parcel, i);
    }
}
