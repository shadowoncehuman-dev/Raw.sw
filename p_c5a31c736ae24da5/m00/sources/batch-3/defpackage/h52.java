package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import expo.modules.notifications.service.NotificationsService;
import io.sentry.android.replay.a0;
import io.sentry.android.replay.b0;
import io.sentry.android.replay.screenshot.c;
import io.sentry.android.replay.util.f;
import io.sentry.android.replay.video.a;
import io.sentry.r5;
import io.sentry.r6;
import java.io.File;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h52 extends go3 implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h52(int i, Object obj) {
        super(0);
        this.x = i;
        this.y = obj;
    }

    public final Object invoke() {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                Object obj = i52.d;
                File file = (File) this.y;
                synchronized (obj) {
                    i52.c.remove(file.getAbsolutePath());
                }
                return Unit.INSTANCE;
            case NotificationsService.ERROR_CODE /* 1 */:
                try {
                    return (List) ((pj2) this.y).invoke();
                } catch (SSLPeerUnverifiedException unused) {
                    return dr1.x;
                }
            case 2:
                File file2 = (File) ((uq0) this.y).invoke();
                if (!k82.L(file2).equals("preferences_pb")) {
                    a66.l(file2, " does not match required extension for Preferences file: preferences_pb", "File extension for file: ");
                    return null;
                }
                File absoluteFile = file2.getAbsoluteFile();
                absoluteFile.getClass();
                return absoluteFile;
            case 3:
                return new wr0[((sb2[]) this.y).length];
            case 4:
                ((a0) this.y).A.set(true);
                return Unit.INSTANCE;
            case 5:
                Matrix matrix = new Matrix();
                b0 b0Var = ((c) this.y).d;
                matrix.preScale(b0Var.c, b0Var.d);
                return matrix;
            case 6:
                return new Canvas((Bitmap) ((f) this.y).x.getValue());
            default:
                l85 l85Var = (l85) this.y;
                a aVar = (a) l85Var.b;
                r6 r6Var = (r6) l85Var.a;
                String str = aVar.f;
                int iIntValue = aVar.e;
                try {
                    MediaCodecInfo.VideoCapabilities videoCapabilities = ((MediaCodec) l85Var.d).getCodecInfo().getCapabilitiesForType(str).getVideoCapabilities();
                    if (videoCapabilities != null && !videoCapabilities.getBitrateRange().contains(Integer.valueOf(iIntValue))) {
                        r6Var.getLogger().t(r5.DEBUG, "Encoder doesn't support the provided bitRate: " + iIntValue + ", the value will be clamped to the closest one", new Object[0]);
                        Object objClamp = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(iIntValue));
                        objClamp.getClass();
                        iIntValue = ((Number) objClamp).intValue();
                    }
                    break;
                } catch (Throwable th) {
                    r6Var.getLogger().m(r5.DEBUG, "Could not retrieve MediaCodec info", th);
                }
                MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, aVar.b, aVar.c);
                mediaFormatCreateVideoFormat.getClass();
                mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                mediaFormatCreateVideoFormat.setInteger("bitrate", iIntValue);
                mediaFormatCreateVideoFormat.setFloat("frame-rate", aVar.d);
                mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 6);
                return mediaFormatCreateVideoFormat;
        }
    }
}
