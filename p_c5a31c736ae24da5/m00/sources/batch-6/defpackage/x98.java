package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x98 extends BasePendingResult {
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x98(f88 f88Var, int i) {
        super(f88Var);
        this.k = i;
        lq7.m(f88Var, "GoogleApiClient must not be null");
        lq7.m(ms.a, "Api must not be null");
    }

    public final /* bridge */ /* synthetic */ b56 b(Status status) {
        int i = this.k;
        return status;
    }

    public final void f(ud udVar) {
        switch (this.k) {
            case 0:
                v98 v98Var = (v98) udVar;
                aa8 aa8Var = (aa8) v98Var.s();
                w98 w98Var = new w98(this, 0);
                GoogleSignInOptions googleSignInOptions = v98Var.W;
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(((w78) aa8Var).i);
                int i = r98.a;
                parcelObtain.writeStrongBinder(w98Var);
                r98.b(parcelObtain, googleSignInOptions);
                aa8Var.a(parcelObtain, 102);
                break;
            default:
                v98 v98Var2 = (v98) udVar;
                aa8 aa8Var2 = (aa8) v98Var2.s();
                w98 w98Var2 = new w98(this, 1);
                GoogleSignInOptions googleSignInOptions2 = v98Var2.W;
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(((w78) aa8Var2).i);
                int i2 = r98.a;
                parcelObtain2.writeStrongBinder(w98Var2);
                r98.b(parcelObtain2, googleSignInOptions2);
                aa8Var2.a(parcelObtain2, 103);
                break;
        }
    }

    public final void g(Status status) {
        lq7.f("Failed result must not be success", !(status.x <= 0));
        e(b(status));
    }
}
