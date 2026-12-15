package defpackage;

import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cg8 extends w78 implements eg8 {
    @Override // defpackage.eg8
    public final void E(List list) {
        Parcel parcelI = I();
        parcelI.writeTypedList(list);
        K(parcelI);
    }
}
