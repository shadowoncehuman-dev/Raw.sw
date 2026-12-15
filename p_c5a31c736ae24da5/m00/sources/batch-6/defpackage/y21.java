package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Base64;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y21 implements n10 {
    public static final j37 B;
    public final boolean A;
    public final hg4 x;
    public final s58 y;
    public final int z;

    static {
        final int i = 0;
        B = ua1.u(new j37() { // from class: x21
            public final Object get() {
                switch (i) {
                    case 0:
                        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                        if (executorServiceNewSingleThreadExecutor instanceof hg4) {
                            return (hg4) executorServiceNewSingleThreadExecutor;
                        }
                        return executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new kg4((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new hg4(executorServiceNewSingleThreadExecutor);
                    case 1:
                        byte[] bArr = new byte[12];
                        na1.i.nextBytes(bArr);
                        return Base64.encodeToString(bArr, 10);
                    case 2:
                        return new z91(new r61(), 1000, 50000, 50000, 1000, true, l06.D);
                    case 3:
                        Resources system = Resources.getSystem();
                        int dimensionPixelSize = system.getDisplayMetrics().widthPixels;
                        try {
                            dimensionPixelSize = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                            break;
                        } catch (Resources.NotFoundException unused) {
                        }
                        return Integer.valueOf(dimensionPixelSize);
                    case 4:
                        try {
                            return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                        } catch (Exception e) {
                            throw new IllegalStateException(e);
                        }
                    default:
                        throw new IllegalStateException();
                }
            }
        });
    }

    public y21(z zVar) {
        this.y = new s58((Context) zVar.c, 10);
        hg4 hg4Var = (hg4) B.get();
        hg4Var.getClass();
        this.x = hg4Var;
        this.z = zVar.a;
        this.A = zVar.b;
    }

    public final et3 b(Uri uri) {
        return this.x.e(new k60(this, 2, uri));
    }

    public final et3 o(byte[] bArr) {
        return this.x.e(new k60(this, 1, bArr));
    }
}
