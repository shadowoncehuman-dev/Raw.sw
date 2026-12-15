package defpackage;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zl8 extends wc8 implements eg8 {
    public final /* synthetic */ AtomicReference g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl8(bn8 bn8Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
        this.g = atomicReference;
    }

    public final void E(List list) {
        AtomicReference atomicReference = this.g;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }

    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(ao8.CREATOR);
        yc8.d(parcel);
        E(arrayListCreateTypedArrayList);
        return true;
    }
}
