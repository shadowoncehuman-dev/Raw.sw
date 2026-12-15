package defpackage;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e80 implements t36 {
    public final /* synthetic */ int a;
    public final ml1 b;

    public /* synthetic */ e80(ml1 ml1Var, int i) {
        this.a = i;
        this.b = ml1Var;
    }

    @Override // defpackage.t36
    public final boolean a(Object obj, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }

    @Override // defpackage.t36
    public final p36 b(Object obj, int i, int i2, hy4 hy4Var) {
        switch (this.a) {
            case 0:
                ml1 ml1Var = this.b;
                return ml1Var.a(new t58(20, (ByteBuffer) obj, ml1Var.d, ml1Var.c, false), i, i2, hy4Var, ml1.j);
            default:
                ml1 ml1Var2 = this.b;
                return ml1Var2.a(new t58((ParcelFileDescriptor) obj, ml1Var2.d, ml1Var2.c), i, i2, hy4Var, ml1.j);
        }
    }
}
