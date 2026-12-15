package defpackage;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import expo.modules.video.VideoThumbnail;
import expo.modules.video.records.VideoThumbnailOptions;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lu7 extends i47 implements Function2 {
    public final /* synthetic */ MediaMetadataRetriever x;
    public final /* synthetic */ long y;
    public final /* synthetic */ VideoThumbnailOptions z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu7(MediaMetadataRetriever mediaMetadataRetriever, long j, VideoThumbnailOptions videoThumbnailOptions, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = mediaMetadataRetriever;
        this.y = j;
        this.z = videoThumbnailOptions;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        return new lu7(this.x, this.y, this.z, rt0Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((lu7) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f */
    /* JADX WARN: Code duplicated, block: B:28:0x009a */
    /* JADX WARN: Code duplicated, block: B:30:0x00ab */
    /* JADX WARN: Code duplicated, block: B:31:0x00c1 */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Bitmap frameAtTime;
        Bitmap bitmap;
        long jB;
        String strExtractMetadata;
        double d;
        String strExtractMetadata2;
        tn2.C(obj);
        MediaMetadataRetriever mediaMetadataRetriever = this.x;
        mediaMetadataRetriever.getClass();
        VideoThumbnailOptions videoThumbnailOptions = this.z;
        Double dValueOf = null;
        Pair nativeSizeLimit = videoThumbnailOptions != null ? videoThumbnailOptions.toNativeSizeLimit() : null;
        bo1 bo1Var = bo1.z;
        long j = this.y;
        if (nativeSizeLimit != null) {
            int iIntValue = ((Number) nativeSizeLimit.x).intValue();
            int iIntValue2 = ((Number) nativeSizeLimit.y).intValue();
            if (Build.VERSION.SDK_INT < 27) {
                int i = yn1.A;
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(yn1.i(j, bo1Var), 3);
                if (frameAtTime != null) {
                    float width = frameAtTime.getWidth();
                    float height = frameAtTime.getHeight();
                    float fMax = Math.max(width / iIntValue, height / iIntValue2);
                    if (fMax > 1.0f) {
                        frameAtTime = Bitmap.createScaledBitmap(frameAtTime, (int) (width / fMax), (int) (height / fMax), true);
                        frameAtTime.getClass();
                    }
                } else {
                    bitmap = null;
                }
                if (bitmap != null) {
                    a66.m("Failed to generate thumbnail");
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 28 && (strExtractMetadata = mediaMetadataRetriever.extractMetadata(9)) != null) {
                    d = Double.parseDouble(strExtractMetadata);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(32);
                    if (strExtractMetadata2 != null) {
                        dValueOf = Double.valueOf((d * 1000.0d) / Double.parseDouble(strExtractMetadata2));
                    }
                }
                if (dValueOf != null) {
                    double dDoubleValue = dValueOf.doubleValue();
                    jB = ak4.B(vl8.L(yn1.i(j, bo1Var) / dDoubleValue) * dDoubleValue, bo1Var);
                } else {
                    jB = j;
                }
                return new VideoThumbnail(bitmap, j, jB);
            }
            int i2 = yn1.A;
            frameAtTime = fl.b(mediaMetadataRetriever, yn1.i(j, bo1Var), iIntValue, iIntValue2);
        } else {
            int i3 = yn1.A;
            frameAtTime = mediaMetadataRetriever.getFrameAtTime(yn1.i(j, bo1Var), 3);
        }
        bitmap = frameAtTime;
        if (bitmap != null) {
            a66.m("Failed to generate thumbnail");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            d = Double.parseDouble(strExtractMetadata);
            strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(32);
            if (strExtractMetadata2 != null) {
                dValueOf = Double.valueOf((d * 1000.0d) / Double.parseDouble(strExtractMetadata2));
            }
        }
        if (dValueOf != null) {
            double dDoubleValue2 = dValueOf.doubleValue();
            jB = ak4.B(vl8.L(yn1.i(j, bo1Var) / dDoubleValue2) * dDoubleValue2, bo1Var);
        } else {
            jB = j;
        }
        return new VideoThumbnail(bitmap, j, jB);
    }
}
