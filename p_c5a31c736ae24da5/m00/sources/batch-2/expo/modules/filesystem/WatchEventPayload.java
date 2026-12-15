package expo.modules.filesystem;

import defpackage.d37;
import defpackage.dr0;
import expo.modules.kotlin.records.Field;
import expo.modules.kotlin.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0016\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u00016B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJP\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\tHÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u001a\u0010#\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010%\u0012\u0004\b'\u0010(\u001a\u0004\b&\u0010\u0013R \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010)\u0012\u0004\b+\u0010(\u001a\u0004\b*\u0010\u0015R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010,\u0012\u0004\b-\u0010(\u001a\u0004\b\b\u0010\u0017R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010.\u0012\u0004\b0\u0010(\u001a\u0004\b/\u0010\u0019R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010)\u0012\u0004\b2\u0010(\u001a\u0004\b1\u0010\u0015R\"\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u00103\u0012\u0004\b5\u0010(\u001a\u0004\b4\u0010\u001c¨\u00067"},
    d2 = {"Lexpo/modules/filesystem/WatchEventPayload;", "Lexpo/modules/kotlin/records/Record;", "Laz4;", "Lexpo/modules/filesystem/WatchEventType;", "type", "", "path", "", "isDirectory", "", "nativeEventFlags", "newPath", "newPathIsDirectory", "<init>", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)V", "Lzy4;", "getIntrospectionData", "()Lzy4;", "component1", "()Lexpo/modules/filesystem/WatchEventType;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "()I", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)Lexpo/modules/filesystem/WatchEventPayload;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lexpo/modules/filesystem/WatchEventType;", "getType", "getType$annotations", "()V", "Ljava/lang/String;", "getPath", "getPath$annotations", "Z", "isDirectory$annotations", "I", "getNativeEventFlags", "getNativeEventFlags$annotations", "getNewPath", "getNewPath$annotations", "Ljava/lang/Boolean;", "getNewPathIsDirectory", "getNewPathIsDirectory$annotations", "o08", "expo-file-system_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WatchEventPayload implements Record, az4 {
    public boolean isDirectory;
    public int nativeEventFlags;
    public String newPath;
    public Boolean newPathIsDirectory;
    public String path;
    public WatchEventType type;

    public WatchEventPayload(WatchEventType watchEventType, String str, boolean z, int i, String str2, Boolean bool) {
        watchEventType.getClass();
        str.getClass();
        this.type = watchEventType;
        this.path = str;
        this.isDirectory = z;
        this.nativeEventFlags = i;
        this.newPath = str2;
        this.newPathIsDirectory = bool;
    }

    public static /* synthetic */ WatchEventPayload copy$default(WatchEventPayload watchEventPayload, WatchEventType watchEventType, String str, boolean z, int i, String str2, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            watchEventType = watchEventPayload.type;
        }
        if ((i2 & 2) != 0) {
            str = watchEventPayload.path;
        }
        if ((i2 & 4) != 0) {
            z = watchEventPayload.isDirectory;
        }
        if ((i2 & 8) != 0) {
            i = watchEventPayload.nativeEventFlags;
        }
        if ((i2 & 16) != 0) {
            str2 = watchEventPayload.newPath;
        }
        if ((i2 & 32) != 0) {
            bool = watchEventPayload.newPathIsDirectory;
        }
        String str3 = str2;
        Boolean bool2 = bool;
        return watchEventPayload.copy(watchEventType, str, z, i, str3, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final WatchEventType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsDirectory() {
        return this.isDirectory;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNativeEventFlags() {
        return this.nativeEventFlags;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNewPath() {
        return this.newPath;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getNewPathIsDirectory() {
        return this.newPathIsDirectory;
    }

    public final WatchEventPayload copy(WatchEventType type, String path, boolean isDirectory, int nativeEventFlags, String newPath, Boolean newPathIsDirectory) {
        type.getClass();
        path.getClass();
        return new WatchEventPayload(type, path, isDirectory, nativeEventFlags, newPath, newPathIsDirectory);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchEventPayload)) {
            return false;
        }
        WatchEventPayload watchEventPayload = (WatchEventPayload) other;
        return this.type == watchEventPayload.type && t73.d(this.path, watchEventPayload.path) && this.isDirectory == watchEventPayload.isDirectory && this.nativeEventFlags == watchEventPayload.nativeEventFlags && t73.d(this.newPath, watchEventPayload.newPath) && t73.d(this.newPathIsDirectory, watchEventPayload.newPathIsDirectory);
    }

    public zy4 getIntrospectionData() {
        return o08.a;
    }

    public final int getNativeEventFlags() {
        return this.nativeEventFlags;
    }

    public final String getNewPath() {
        return this.newPath;
    }

    public final Boolean getNewPathIsDirectory() {
        return this.newPathIsDirectory;
    }

    public final String getPath() {
        return this.path;
    }

    public final WatchEventType getType() {
        return this.type;
    }

    public int hashCode() {
        int iD = d37.d(this.nativeEventFlags, bv0.c(dr0.c(this.type.hashCode() * 31, 31, this.path), 31, this.isDirectory), 31);
        String str = this.newPath;
        int iHashCode = (iD + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.newPathIsDirectory;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public String toString() {
        return "WatchEventPayload(type=" + this.type + ", path=" + this.path + ", isDirectory=" + this.isDirectory + ", nativeEventFlags=" + this.nativeEventFlags + ", newPath=" + this.newPath + ", newPathIsDirectory=" + this.newPathIsDirectory + ")";
    }

    @Field
    public static /* synthetic */ void getNativeEventFlags$annotations() {
    }

    @Field
    public static /* synthetic */ void getNewPath$annotations() {
    }

    @Field
    public static /* synthetic */ void getNewPathIsDirectory$annotations() {
    }

    @Field
    public static /* synthetic */ void getPath$annotations() {
    }

    @Field
    public static /* synthetic */ void getType$annotations() {
    }

    @Field
    public static /* synthetic */ void isDirectory$annotations() {
    }

    public /* synthetic */ WatchEventPayload(WatchEventType watchEventType, String str, boolean z, int i, String str2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(watchEventType, str, z, i, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : bool);
    }
}
