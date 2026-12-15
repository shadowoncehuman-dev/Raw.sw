package expo.modules.image.enums;

import android.graphics.Matrix;
import android.graphics.RectF;
import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0017"}, d2 = {"Lexpo/modules/image/enums/ContentFit;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Contain", "Cover", "Fill", "None", "ScaleDown", "toMatrix", "Landroid/graphics/Matrix;", "imageRect", "Landroid/graphics/RectF;", "viewRect", "sourceWidth", "", "sourceHeight", "toMatrix$expo_image_release", "expo-image_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ContentFit implements Enumerable {
    Contain("contain"),
    Cover("cover"),
    Fill("fill"),
    None("none"),
    ScaleDown("scale-down");

    private static final /* synthetic */ EnumEntries $ENTRIES = lq7.u(values());
    private final String value;

    ContentFit(String str) {
        this.value = str;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public final Matrix toMatrix$expo_image_release(RectF imageRect, RectF viewRect, int sourceWidth, int sourceHeight) {
        imageRect.getClass();
        viewRect.getClass();
        Matrix matrix = new Matrix();
        int i = ls0.a[ordinal()];
        if (i == 1) {
            matrix.setRectToRect(imageRect, viewRect, Matrix.ScaleToFit.START);
            return matrix;
        }
        if (i == 2) {
            float fMax = Math.max(viewRect.width() / imageRect.width(), viewRect.height() / imageRect.height());
            matrix.setScale(fMax, fMax);
            return matrix;
        }
        if (i == 3) {
            matrix.setRectToRect(imageRect, viewRect, Matrix.ScaleToFit.FILL);
            return matrix;
        }
        if (i != 4) {
            if (i != 5) {
                c82.b();
                return null;
            }
            if (sourceWidth != -1 && sourceHeight != -1) {
                RectF rectF = new RectF(0.0f, 0.0f, sourceWidth, sourceHeight);
                if (rectF.width() >= viewRect.width() || rectF.height() >= viewRect.height()) {
                    matrix.setRectToRect(imageRect, viewRect, Matrix.ScaleToFit.START);
                    return matrix;
                }
                matrix.setRectToRect(imageRect, rectF, Matrix.ScaleToFit.START);
                return matrix;
            }
            if (imageRect.width() >= viewRect.width() || imageRect.height() >= viewRect.height()) {
                matrix.setRectToRect(imageRect, viewRect, Matrix.ScaleToFit.START);
                return matrix;
            }
        }
        return matrix;
    }
}
