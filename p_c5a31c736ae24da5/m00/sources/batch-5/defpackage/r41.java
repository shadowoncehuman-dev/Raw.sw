package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.text.TextPaint;
import io.sentry.util.l;
import java.nio.ByteBuffer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r41 extends ThreadLocal {
    public final /* synthetic */ int a;

    public /* synthetic */ r41(int i) {
        this.a = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(rq7.e);
                return simpleDateFormat;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                r41 r41Var = n51.x;
                return ByteBuffer.allocate(16384);
            case 2:
                return new Random();
            case 3:
                return new TextPaint(1);
            case 4:
                return new double[16];
            case 5:
                return new PathMeasure();
            case 6:
                return new Path();
            case 7:
                return new Path();
            case 8:
                return new float[4];
            case 9:
                return new byte[65536];
            case 10:
                return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
            case 11:
                return new l();
            case 12:
                return Boolean.FALSE;
            default:
                return 0L;
        }
    }
}
