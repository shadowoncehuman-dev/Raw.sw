package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n88 extends b88 implements xo2, yo2 {
    public static final x78 o = p88.a;
    public final Context h;
    public final Handler i;
    public final x78 j;
    public final Set k;
    public final sa6 l;
    public fp6 m;
    public u9 n;

    public n88(Context context, nm5 nm5Var, sa6 sa6Var) {
        super(0);
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.h = context;
        this.i = nm5Var;
        this.l = sa6Var;
        this.k = (Set) sa6Var.y;
        this.j = o;
    }

    public final void a(xp0 xp0Var) {
        this.n.d(xp0Var);
    }

    public final void e(int i) {
        u9 u9Var = this.n;
        d88 d88Var = (d88) ((zo2) u9Var.C).G.get((de) u9Var.x);
        if (d88Var != null) {
            if (d88Var.o) {
                d88Var.p(new xp0(17, null, null));
            } else {
                d88Var.e(i);
            }
        }
    }

    public final void f() {
        fp6 fp6Var = this.m;
        fp6Var.getClass();
        try {
            fp6Var.X.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountB = "<<default account>>".equals(account.name) ? m07.a(((ox) fp6Var).z).b() : null;
            Integer num = fp6Var.Z;
            lq7.l(num);
            i98 i98Var = new i98(2, account, num.intValue(), googleSignInAccountB);
            s88 s88Var = (s88) fp6Var.s();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(((w78) s88Var).i);
            int i = i88.a;
            parcelObtain.writeInt(1);
            int iH1 = q58.h1(parcelObtain, 20293);
            q58.g1(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            q58.b1(parcelObtain, 2, i98Var, 0);
            q58.i1(parcelObtain, iH1);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                ((w78) s88Var).h.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.i.post(new jl2(this, new b98(1, new xp0(8, null, null), null), 29, false));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }
}
