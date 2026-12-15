package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.integration.avif.AvifGlideModule;
import com.bumptech.glide.integration.okhttp3.OkHttpLibraryGlideModule;
import com.facebook.imageutils.JfifUtil;
import com.github.penfeizhou.animation.glide.GlideAnimationModule;
import expo.modules.image.ExpoImageAppGlideModule;
import expo.modules.image.blurhash.BlurhashModule;
import expo.modules.image.dataurls.Base64Module;
import expo.modules.image.decodedsource.DecodedModule;
import expo.modules.image.okhttp.ExpoImageOkHttpClientGlideModule;
import expo.modules.image.svg.SVGModule;
import expo.modules.image.thumbhash.ThumbhashModule;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/bumptech/glide/GeneratedAppGlideModuleImpl;", "Lcom/bumptech/glide/GeneratedAppGlideModule;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "expo-image_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {
    public final ExpoImageAppGlideModule f;

    public GeneratedAppGlideModuleImpl(Context context) {
        context.getClass();
        this.f = new ExpoImageAppGlideModule();
    }

    @Override // defpackage.un2
    public final void O(Context context, a aVar, e06 e06Var) {
        new GlideAnimationModule().O(context, aVar, e06Var);
        new AvifGlideModule().O(context, aVar, e06Var);
        new OkHttpLibraryGlideModule().O(context, aVar, e06Var);
        new SVGModule().O(context, aVar, e06Var);
        new BlurhashModule().O(context, aVar, e06Var);
        new Base64Module().O(context, aVar, e06Var);
        new DecodedModule().O(context, aVar, e06Var);
        new ThumbhashModule().O(context, aVar, e06Var);
        new ExpoImageOkHttpClientGlideModule().O(context, aVar, e06Var);
        this.f.O(context, aVar, e06Var);
    }

    @Override // com.bumptech.glide.module.AppGlideModule
    public final void d0(Context context, vn2 vn2Var) {
        context.getClass();
        this.f.d0(context, vn2Var);
    }
}
