package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i20 implements bo4 {
    public final /* synthetic */ BlobModule a;

    public i20(BlobModule blobModule) {
        this.a = blobModule;
    }

    public final Pair a(Uri uri) {
        BlobModule blobModule = this.a;
        byte[] bArrAccess$getBytesFromUri = BlobModule.access$getBytesFromUri(blobModule, uri);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("blobId", blobModule.store(bArrAccess$getBytesFromUri));
        writableMapCreateMap.putInt("offset", 0);
        writableMapCreateMap.putInt("size", bArrAccess$getBytesFromUri.length);
        writableMapCreateMap.putString(NotificationsService.EVENT_TYPE_KEY, BlobModule.access$getMimeTypeFromUri(blobModule, uri));
        writableMapCreateMap.putString("name", BlobModule.access$getNameFromUri(blobModule, uri));
        writableMapCreateMap.putDouble("lastModified", BlobModule.access$getLastModifiedFromUri(blobModule, uri));
        return new Pair(writableMapCreateMap, bArrAccess$getBytesFromUri);
    }
}
