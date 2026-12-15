package defpackage;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e64 implements Parcelable {
    public static final String[] A;
    public static final Parcelable.Creator<e64> CREATOR;
    public static final ok z;
    public final Bundle x;
    public MediaMetadata y;

    static {
        ok okVar = new ok(0);
        z = okVar;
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
        A = new String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER", "android.media.metadata.DISPLAY_SUBTITLE", "android.media.metadata.DISPLAY_DESCRIPTION"};
        CREATOR = new ia8(24);
    }

    public e64(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        this.x = bundle2;
        ClassLoader classLoader = d74.class.getClassLoader();
        classLoader.getClass();
        bundle2.setClassLoader(classLoader);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.x);
    }

    public e64(Parcel parcel) {
        Bundle bundle = parcel.readBundle(d74.class.getClassLoader());
        bundle.getClass();
        this.x = bundle;
    }
}
