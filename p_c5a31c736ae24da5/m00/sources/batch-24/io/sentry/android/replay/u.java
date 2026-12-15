package io.sentry.android.replay;

import android.graphics.Bitmap;
import defpackage.go3;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class u extends go3 implements Function2 {
    public final /* synthetic */ ReplayIntegration x;
    public final /* synthetic */ Bitmap y;
    public final /* synthetic */ yx5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(ReplayIntegration replayIntegration, Bitmap bitmap, yx5 yx5Var) {
        super(2);
        this.x = replayIntegration;
        this.y = bitmap;
        this.z = yx5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        j jVar = (j) obj;
        long jLongValue = ((Number) obj2).longValue();
        jVar.getClass();
        SentryAndroidOptions sentryAndroidOptions = this.x.A;
        if (sentryAndroidOptions == null) {
            t73.J("options");
            throw null;
        }
        sentryAndroidOptions.getSessionReplay().getClass();
        Bitmap bitmap = this.y;
        String str = (String) this.z.x;
        bitmap.getClass();
        if (jVar.p() != null && !bitmap.isRecycled()) {
            File fileP = jVar.p();
            if (fileP != null) {
                fileP.mkdirs();
            }
            File file = new File(jVar.p(), jLongValue + ".jpg");
            file.createNewFile();
            synchronized (bitmap) {
                if (!bitmap.isRecycled()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, jVar.x.getSessionReplay().h.screenshotQuality, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        jVar.e(file, jLongValue, str);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            qj8.f(fileOutputStream, th);
                            throw th2;
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
