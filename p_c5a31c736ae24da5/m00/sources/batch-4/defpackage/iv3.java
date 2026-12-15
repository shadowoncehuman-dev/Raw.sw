package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iv3 extends ov3 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv3(Executor executor, be1 be1Var, AssetManager assetManager) {
        super(executor, be1Var);
        executor.getClass();
        be1Var.getClass();
        assetManager.getClass();
        this.d = assetManager;
    }

    public final or1 d(d23 d23Var) throws IOException {
        int i = this.c;
        int length = -1;
        Object obj = this.d;
        AssetFileDescriptor assetFileDescriptorOpenFd = null;
        d23Var.getClass();
        switch (i) {
            case 0:
                AssetManager assetManager = (AssetManager) obj;
                Uri uri = d23Var.b;
                String path = uri.getPath();
                path.getClass();
                InputStream inputStreamOpen = assetManager.open(path.substring(1), 2);
                try {
                    try {
                        String path2 = uri.getPath();
                        path2.getClass();
                        assetFileDescriptorOpenFd = assetManager.openFd(path2.substring(1));
                        length = (int) assetFileDescriptorOpenFd.getLength();
                    } catch (IOException unused) {
                        if (assetFileDescriptorOpenFd != null) {
                        }
                        return c(inputStreamOpen, length);
                    } catch (Throwable th) {
                        if (assetFileDescriptorOpenFd != null) {
                            try {
                                assetFileDescriptorOpenFd.close();
                                break;
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                    assetFileDescriptorOpenFd.close();
                    break;
                } catch (IOException unused3) {
                }
                return c(inputStreamOpen, length);
            default:
                Resources resources = (Resources) obj;
                Uri uri2 = d23Var.b;
                String path3 = uri2.getPath();
                if (path3 == null) {
                    a66.m("Required value was null.");
                    return null;
                }
                InputStream inputStreamOpenRawResource = resources.openRawResource(Integer.parseInt(path3.substring(1)));
                try {
                    String path4 = uri2.getPath();
                    if (path4 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    assetFileDescriptorOpenFd = resources.openRawResourceFd(Integer.parseInt(path4.substring(1)));
                    length = (int) assetFileDescriptorOpenFd.getLength();
                    try {
                        assetFileDescriptorOpenFd.close();
                        break;
                    } catch (IOException unused4) {
                    }
                    return c(inputStreamOpenRawResource, length);
                } catch (Resources.NotFoundException unused5) {
                    if (0 != 0) {
                    }
                    return c(inputStreamOpenRawResource, length);
                } catch (Throwable th2) {
                    if (0 != 0) {
                        try {
                            assetFileDescriptorOpenFd.close();
                            break;
                        } catch (IOException unused6) {
                        }
                    }
                    throw th2;
                }
        }
    }

    public final String e() {
        switch (this.c) {
            case 0:
                return "LocalAssetFetchProducer";
            default:
                return "LocalResourceFetchProducer";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iv3(Executor executor, be1 be1Var, Resources resources) {
        super(executor, be1Var);
        executor.getClass();
        be1Var.getClass();
        resources.getClass();
        this.d = resources;
    }
}
