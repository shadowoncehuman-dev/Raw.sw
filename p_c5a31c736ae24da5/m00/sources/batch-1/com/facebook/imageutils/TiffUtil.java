package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/facebook/imageutils/TiffUtil;", "", "", "orientation", "getAutoRotateAngleFromOrientation", "(I)I", "Ljava/io/InputStream;", "stream", "length", "readOrientationFromTIFF", "(Ljava/io/InputStream;I)I", "TIFF_BYTE_ORDER_BIG_END", "I", "TIFF_BYTE_ORDER_LITTLE_END", "TIFF_TAG_ORIENTATION", "TIFF_TYPE_SHORT", "imagepipeline-base_release"}, k = 1, mv = {2, 2, JfifUtil.MARKER_ESCAPE_BYTE}, xi = 48)
public final class TiffUtil {
    public static final TiffUtil INSTANCE = new TiffUtil();
    public static final int TIFF_BYTE_ORDER_BIG_END = 1296891946;
    public static final int TIFF_BYTE_ORDER_LITTLE_END = 1229531648;
    public static final int TIFF_TAG_ORIENTATION = 274;
    public static final int TIFF_TYPE_SHORT = 3;

    public static final int getAutoRotateAngleFromOrientation(int orientation) {
        if (orientation == 0 || orientation == 1) {
            return 0;
        }
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    public static final int readOrientationFromTIFF(InputStream stream, int length) throws IOException {
        boolean z;
        int packedInt;
        int i;
        int i2;
        stream.getClass();
        INSTANCE.getClass();
        if (length > 8) {
            int packedInt2 = StreamProcessor.readPackedInt(stream, 4, false);
            if (packedInt2 == 1229531648 || packedInt2 == 1296891946) {
                z = packedInt2 == 1229531648;
                packedInt = StreamProcessor.readPackedInt(stream, 4, z);
                i = length - 8;
                if (packedInt < 8 || packedInt - 8 > i) {
                    g12.f("Invalid offset", TiffUtil.class);
                    i = 0;
                }
            } else {
                g12.f("Invalid TIFF header", TiffUtil.class);
                i = 0;
                z = false;
                packedInt = 0;
            }
        } else {
            i = 0;
            z = false;
            packedInt = 0;
        }
        int i3 = packedInt - 8;
        if (i != 0 && i3 <= i) {
            stream.skip(i3);
            int i4 = i - i3;
            if (i4 < 14) {
                i2 = 0;
                break;
            }
            int packedInt3 = StreamProcessor.readPackedInt(stream, 2, z);
            int i5 = i4 - 2;
            while (true) {
                int i6 = packedInt3 - 1;
                if (packedInt3 <= 0 || i5 < 12) {
                    i2 = 0;
                    break;
                }
                i2 = i5 - 2;
                if (StreamProcessor.readPackedInt(stream, 2, z) == 274) {
                    break;
                }
                stream.skip(10L);
                i5 -= 12;
                packedInt3 = i6;
            }
            INSTANCE.getClass();
            if (i2 >= 10 && StreamProcessor.readPackedInt(stream, 2, z) == 3 && StreamProcessor.readPackedInt(stream, 4, z) == 1) {
                return StreamProcessor.readPackedInt(stream, 2, z);
            }
        }
        return 0;
    }
}
