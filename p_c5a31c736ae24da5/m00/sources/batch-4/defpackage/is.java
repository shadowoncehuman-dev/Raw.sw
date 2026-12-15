package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.graphics.Bitmap;
import android.graphics.Gainmap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract /* synthetic */ class is {
    public static /* bridge */ /* synthetic */ MeasurementManager d(Object obj) {
        return (MeasurementManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return MeasurementManager.class;
    }

    public static /* synthetic */ Gainmap u(Bitmap bitmap) {
        return new Gainmap(bitmap);
    }
}
