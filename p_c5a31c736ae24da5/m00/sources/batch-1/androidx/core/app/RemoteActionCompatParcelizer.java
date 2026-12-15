package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.it7;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(gt7 gt7Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        it7 it7VarH = remoteActionCompat.a;
        boolean z = true;
        if (gt7Var.e(1)) {
            it7VarH = gt7Var.h();
        }
        remoteActionCompat.a = (IconCompat) it7VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (gt7Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ht7) gt7Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (gt7Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((ht7) gt7Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) gt7Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (gt7Var.e(5)) {
            z2 = ((ht7) gt7Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!gt7Var.e(6)) {
            z = z3;
        } else if (((ht7) gt7Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, gt7 gt7Var) {
        gt7Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        gt7Var.i(1);
        gt7Var.l(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        gt7Var.i(2);
        Parcel parcel = ((ht7) gt7Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        gt7Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        gt7Var.k(remoteActionCompat.d, 4);
        boolean z = remoteActionCompat.e;
        gt7Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        gt7Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
