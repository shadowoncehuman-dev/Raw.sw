package expo.modules.audio;

import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001bB/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u0012\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010\u000e\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0015\u0010\u0010R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u0012\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lexpo/modules/audio/Metadata;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "", "title", "artist", "albumTitle", "Ljava/net/URL;", "artworkUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/net/URL;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getTitle$annotations", "()V", "getArtist", "getArtist$annotations", "getAlbumTitle", "getAlbumTitle$annotations", "Ljava/net/URL;", "getArtworkUrl", "()Ljava/net/URL;", "getArtworkUrl$annotations", "gd4", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Metadata implements Record, az4 {
    public String albumTitle;
    public String artist;
    public URL artworkUrl;
    public String title;

    public Metadata(String str, String str2, String str3, URL url) {
        this.title = str;
        this.artist = str2;
        this.albumTitle = str3;
        this.artworkUrl = url;
    }

    public final String getAlbumTitle() {
        return this.albumTitle;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final URL getArtworkUrl() {
        return this.artworkUrl;
    }

    public zy4 getIntrospectionData() {
        return gd4.a;
    }

    public final String getTitle() {
        return this.title;
    }

    @Field
    public static /* synthetic */ void getAlbumTitle$annotations() {
    }

    @Field
    public static /* synthetic */ void getArtist$annotations() {
    }

    @Field
    public static /* synthetic */ void getArtworkUrl$annotations() {
    }

    @Field
    public static /* synthetic */ void getTitle$annotations() {
    }
}
