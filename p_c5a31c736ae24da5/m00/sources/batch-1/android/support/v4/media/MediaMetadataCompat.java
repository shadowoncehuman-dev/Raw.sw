package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR;
    public final Bundle x;

    static {
        ok okVar = new ok(0);
        okVar.put("android.media.metadata.TITLE", 1);
        okVar.put("android.media.metadata.ARTIST", 1);
        okVar.put("android.media.metadata.DURATION", 0);
        okVar.put("android.media.metadata.ALBUM", 1);
        okVar.put("android.media.metadata.AUTHOR", 1);
        okVar.put("android.media.metadata.WRITER", 1);
        okVar.put("android.media.metadata.COMPOSER", 1);
        okVar.put("android.media.metadata.COMPILATION", 1);
        okVar.put("android.media.metadata.DATE", 1);
        okVar.put("android.media.metadata.YEAR", 0);
        okVar.put("android.media.metadata.GENRE", 1);
        okVar.put("android.media.metadata.TRACK_NUMBER", 0);
        okVar.put("android.media.metadata.NUM_TRACKS", 0);
        okVar.put("android.media.metadata.DISC_NUMBER", 0);
        okVar.put("android.media.metadata.ALBUM_ARTIST", 1);
        okVar.put("android.media.metadata.ART", 2);
        okVar.put("android.media.metadata.ART_URI", 1);
        okVar.put("android.media.metadata.ALBUM_ART", 2);
        okVar.put("android.media.metadata.ALBUM_ART_URI", 1);
        okVar.put("android.media.metadata.USER_RATING", 3);
        okVar.put("android.media.metadata.RATING", 3);
        okVar.put("android.media.metadata.DISPLAY_TITLE", 1);
        okVar.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        okVar.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        okVar.put("android.media.metadata.DISPLAY_ICON", 2);
        okVar.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        okVar.put("android.media.metadata.MEDIA_ID", 1);
        okVar.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        okVar.put("android.media.metadata.MEDIA_URI", 1);
        okVar.put("android.media.metadata.ADVERTISEMENT", 0);
        okVar.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new ia8(25);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.x = parcel.readBundle(e74.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.x);
    }
}
