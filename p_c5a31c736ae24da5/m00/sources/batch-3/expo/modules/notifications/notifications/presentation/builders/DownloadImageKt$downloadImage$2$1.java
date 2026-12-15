package expo.modules.notifications.notifications.presentation.builders;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import expo.modules.notifications.service.NotificationsService;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnv0;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lnv0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE})
@y41(c = "expo.modules.notifications.notifications.presentation.builders.DownloadImageKt$downloadImage$2$1", f = "DownloadImage.kt", l = {14}, m = "invokeSuspend")
public final class DownloadImageKt$downloadImage$2$1 extends i47 implements Function2 {
    final /* synthetic */ long $connectTimeout;
    final /* synthetic */ Uri $imageUrl;
    final /* synthetic */ long $readTimeout;
    int label;

    /* JADX INFO: renamed from: expo.modules.notifications.notifications.presentation.builders.DownloadImageKt$downloadImage$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lnv0;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lnv0;)Landroid/graphics/Bitmap;"}, k = 3, mv = {2, 2, NotificationsService.SUCCESS_CODE})
    @y41(c = "expo.modules.notifications.notifications.presentation.builders.DownloadImageKt$downloadImage$2$1$1", f = "DownloadImage.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i47 implements Function2 {
        final /* synthetic */ long $connectTimeout;
        final /* synthetic */ Uri $imageUrl;
        final /* synthetic */ long $readTimeout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Uri uri, long j, long j2, rt0<? super AnonymousClass1> rt0Var) {
            super(2, rt0Var);
            this.$imageUrl = uri;
            this.$connectTimeout = j;
            this.$readTimeout = j2;
        }

        public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
            return new AnonymousClass1(this.$imageUrl, this.$connectTimeout, this.$readTimeout, rt0Var);
        }

        public final Object invoke(nv0 nv0Var, rt0<? super Bitmap> rt0Var) {
            return ((AnonymousClass1) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) throws IOException {
            if (this.label != 0) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2.C(obj);
            URLConnection uRLConnectionOpenConnection = new URL(this.$imageUrl.toString()).openConnection();
            uRLConnectionOpenConnection.setConnectTimeout((int) this.$connectTimeout);
            uRLConnectionOpenConnection.setReadTimeout((int) this.$readTimeout);
            return BitmapFactory.decodeStream(uRLConnectionOpenConnection.getInputStream());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadImageKt$downloadImage$2$1(Uri uri, long j, long j2, rt0<? super DownloadImageKt$downloadImage$2$1> rt0Var) {
        super(2, rt0Var);
        this.$imageUrl = uri;
        this.$connectTimeout = j;
        this.$readTimeout = j2;
    }

    public final rt0<Unit> create(Object obj, rt0<?> rt0Var) {
        return new DownloadImageKt$downloadImage$2$1(this.$imageUrl, this.$connectTimeout, this.$readTimeout, rt0Var);
    }

    public final Object invoke(nv0 nv0Var, rt0<? super Bitmap> rt0Var) {
        return ((DownloadImageKt$downloadImage$2$1) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                tn2.C(obj);
                return obj;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        tn2.C(obj);
        ra1 ra1Var = xj1.a;
        m91 m91Var = m91.x;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$imageUrl, this.$connectTimeout, this.$readTimeout, null);
        this.label = 1;
        Object objF = qj8.F(m91Var, anonymousClass1, this);
        ov0 ov0Var = ov0.x;
        return objF == ov0Var ? ov0Var : objF;
    }
}
