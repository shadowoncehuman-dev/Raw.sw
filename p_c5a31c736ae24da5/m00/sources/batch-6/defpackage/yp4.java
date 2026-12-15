package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yp4 {
    public final Bundle a;
    public IconCompat b;
    public final d16[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public yp4(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, d16[] d16VarArr, boolean z, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i = iconCompat.a;
            if ((i == -1 ? hj7.v(iconCompat.b) : i) == 2) {
                this.f = iconCompat.c();
            }
        }
        this.g = cq4.b(charSequence);
        this.h = pendingIntent;
        this.a = bundle == null ? new Bundle() : bundle;
        this.c = d16VarArr;
        this.d = z;
        this.e = z2;
    }
}
