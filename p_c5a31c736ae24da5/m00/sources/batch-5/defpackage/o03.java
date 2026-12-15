package defpackage;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.image.ImageLoaderModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o03 extends GuardedAsyncTask {
    public final /* synthetic */ Promise a;
    public final /* synthetic */ ImageLoaderModule b;
    public final /* synthetic */ ReadableArray c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o03(Promise promise, ImageLoaderModule imageLoaderModule, ReadableArray readableArray, ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.a = promise;
        this.b = imageLoaderModule;
        this.c = readableArray;
        reactApplicationContext.getClass();
    }

    public final void doInBackgroundGuarded(Object[] objArr) {
        ((Void[]) objArr).getClass();
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        t13 t13VarAccess$getImagePipeline = ImageLoaderModule.access$getImagePipeline(this.b);
        ReadableArray readableArray = this.c;
        int size = readableArray.size();
        for (int i = 0; i < size; i++) {
            String string = readableArray.getString(i);
            if (string != null && string.length() != 0) {
                Uri uri = Uri.parse(string);
                t13VarAccess$getImagePipeline.getClass();
                if (uri == null ? false : t13VarAccess$getImagePipeline.f.a(new js(23, uri))) {
                    readableMapBuilder.put(string, "memory");
                } else if (t13VarAccess$getImagePipeline.c(uri, b23.x) || t13VarAccess$getImagePipeline.c(uri, b23.y) || t13VarAccess$getImagePipeline.c(uri, b23.z)) {
                    readableMapBuilder.put(string, "disk");
                }
            }
        }
        this.a.resolve(writableMapCreateMap);
    }
}
