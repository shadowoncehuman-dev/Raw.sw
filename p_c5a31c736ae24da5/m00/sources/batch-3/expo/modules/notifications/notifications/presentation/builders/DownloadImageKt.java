package expo.modules.notifications.notifications.presentation.builders;

import android.graphics.Bitmap;
import android.net.Uri;
import expo.modules.notifications.service.NotificationsService;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a.\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/net/Uri;", "imageUrl", "", "connectTimeout", "readTimeout", "Landroid/graphics/Bitmap;", "downloadImage", "(Landroid/net/Uri;JJLrt0;)Ljava/lang/Object;", "expo-notifications_release"}, k = 2, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class DownloadImageKt {

    /* JADX INFO: renamed from: expo.modules.notifications.notifications.presentation.builders.DownloadImageKt$downloadImage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
    @y41(c = "expo.modules.notifications.notifications.presentation.builders.DownloadImageKt", f = "DownloadImage.kt", l = {13}, m = "downloadImage")
    public static final class AnonymousClass1 extends tt0 {
        int I$0;
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(rt0<? super AnonymousClass1> rt0Var) {
            super(rt0Var);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadImageKt.downloadImage(null, 0L, 0L, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016 */
    public static final Object downloadImage(Uri uri, long j, long j2, rt0<? super Bitmap> rt0Var) {
        AnonymousClass1 anonymousClass1;
        Object z46Var;
        if (rt0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) rt0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(rt0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(rt0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objF = anonymousClass2.result;
        int i2 = anonymousClass2.label;
        try {
            if (i2 == 0) {
                tn2.C(objF);
                long j3 = j + j2;
                DownloadImageKt$downloadImage$2$1 downloadImageKt$downloadImage$2$1 = new DownloadImageKt$downloadImage$2$1(uri, j, j2, null);
                anonymousClass2.L$0 = null;
                anonymousClass2.J$0 = j;
                anonymousClass2.J$1 = j2;
                anonymousClass2.I$0 = 0;
                anonymousClass2.label = 1;
                objF = f66.F(j3, downloadImageKt$downloadImage$2$1, anonymousClass2);
                ov0 ov0Var = ov0.x;
                if (objF == ov0Var) {
                    return ov0Var;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(objF);
            }
            z46Var = (Bitmap) objF;
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            return null;
        }
        return z46Var;
    }

    public static /* synthetic */ Object downloadImage$default(Uri uri, long j, long j2, rt0 rt0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 8000;
        }
        if ((i & 4) != 0) {
            j2 = 8000;
        }
        return downloadImage(uri, j, j2, rt0Var);
    }
}
