package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g54 implements Parcelable {
    public static final Parcelable.Creator<g54> CREATOR = new ia8(22);
    public final CharSequence A;
    public final Bitmap B;
    public byte[] C;
    public final Uri D;
    public final Bundle E;
    public final Uri F;
    public MediaDescription G;
    public final String x;
    public final CharSequence y;
    public final CharSequence z;

    public g54(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.x = str;
        this.y = charSequence;
        this.z = charSequence2;
        this.A = charSequence3;
        this.B = bitmap;
        this.D = uri;
        this.E = bundle;
        this.F = uri2;
    }

    public final MediaDescription a() {
        MediaDescription mediaDescription = this.G;
        if (mediaDescription != null) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.x);
        builder.setTitle(this.y);
        builder.setSubtitle(this.z);
        builder.setDescription(this.A);
        builder.setIconBitmap(this.B);
        builder.setIconUri(this.D);
        builder.setExtras(this.E);
        builder.setMediaUri(this.F);
        MediaDescription mediaDescriptionBuild = builder.build();
        this.G = mediaDescriptionBuild;
        return mediaDescriptionBuild;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.y) + ", " + ((Object) this.z) + ", " + ((Object) this.A);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        a().writeToParcel(parcel, i);
    }
}
