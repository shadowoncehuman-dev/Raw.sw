package defpackage;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class am8 extends wc8 implements hg8 {
    public final /* synthetic */ AtomicReference g;
    public final /* synthetic */ bn8 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am8(bn8 bn8Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.g = atomicReference;
        this.h = bn8Var;
    }

    @Override // defpackage.hg8
    public final void C(mo8 mo8Var) {
        AtomicReference atomicReference = this.g;
        synchronized (atomicReference) {
            yg8 yg8Var = ((ni8) this.h.y).C;
            ni8.g(yg8Var);
            yg8Var.L.c(Integer.valueOf(mo8Var.x.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(mo8Var);
            atomicReference.notifyAll();
        }
    }

    @Override // defpackage.wc8
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        mo8 mo8Var = (mo8) yc8.a(parcel, mo8.CREATOR);
        yc8.d(parcel);
        C(mo8Var);
        return true;
    }
}
