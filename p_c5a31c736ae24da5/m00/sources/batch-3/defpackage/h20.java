package defpackage;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.blob.BlobModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h20 implements ao4 {
    public final /* synthetic */ BlobModule a;

    public h20(BlobModule blobModule) {
        this.a = blobModule;
    }

    public final WritableMap a(byte[] bArr) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("blobId", this.a.store(bArr));
        writableMapCreateMap.putInt("offset", 0);
        writableMapCreateMap.putInt("size", bArr.length);
        return writableMapCreateMap;
    }
}
