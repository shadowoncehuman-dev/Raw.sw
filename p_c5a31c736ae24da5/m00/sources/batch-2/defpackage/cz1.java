package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.image.Image;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class cz1 extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ int x = 2;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(rt0 rt0Var, xj4 xj4Var, pk4 pk4Var, boolean z) {
        super(2, rt0Var);
        this.z = pk4Var;
        this.A = xj4Var;
        this.y = z;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        boolean z = this.y;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                return new cz1(z, (Either) obj3, (ReactApplicationContext) obj2, rt0Var);
            case 1:
                return new cz1(rt0Var, (xj4) obj2, (pk4) obj3, z);
            default:
                return new cz1((Float) obj3, (BaseAudioPlayer) obj2, z, rt0Var);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((cz1) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws u68, t68, v68, IOException {
        File file;
        int i = this.x;
        boolean z = this.y;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (i) {
            case 0:
                tn2.C(obj);
                Either either = (Either) obj3;
                if (z) {
                    iz5.a.b(Image.class);
                    Bitmap bitmapL = t73.L((Drawable) ((Image) either.a(1)).z, 0, 0, 7);
                    file = File.createTempFile("expo-image-cache-seed", null, ((ReactApplicationContext) obj2).getCacheDir());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            bitmapL.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception unused) {
                        file.delete();
                        throw new t68("Unable to encode the image reference for the cache", null);
                    }
                } else {
                    iz5.a.b(URL.class);
                    URL url = (URL) either.a(0);
                    if (!t73.d(url.getProtocol(), "file")) {
                        String string = url.toString();
                        string.getClass();
                        throw new v68("Cannot write a remote image to the cache from the URL: '" + string + "'. Pass a local file URI (for example one returned by 'expo-image-picker' or 'expo-file-system'), or use 'prefetch' to cache a remote image", null);
                    }
                    file = new File(url.toURI());
                    if (!file.exists()) {
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        throw new u68("Unable to read the image file at: '" + absolutePath + "'. Make sure the file exists and is readable", null);
                    }
                }
                return file;
            case 1:
                tn2.C(obj);
                pk4.access$enable((pk4) obj3, ((xj4) obj2).getConnection(), z);
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                Float f = (Float) obj3;
                float fG = f != null ? j93.g(f.floatValue(), 0.0f, 1.0f) : 1.0f;
                BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) obj2;
                Object obj4 = baseAudioPlayer.z;
                if (baseAudioPlayer.F) {
                    if (z && fG > 0.0f) {
                        baseAudioPlayer.G = fG;
                    }
                    ((wx1) ((ExoPlayer) obj4)).P(0.0f);
                } else {
                    if (z) {
                        baseAudioPlayer.G = fG;
                    }
                    ((wx1) ((ExoPlayer) obj4)).P(fG);
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(Float f, BaseAudioPlayer baseAudioPlayer, boolean z, rt0 rt0Var) {
        super(2, rt0Var);
        this.z = f;
        this.A = baseAudioPlayer;
        this.y = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz1(boolean z, Either either, ReactApplicationContext reactApplicationContext, rt0 rt0Var) {
        super(2, rt0Var);
        this.y = z;
        this.z = either;
        this.A = reactApplicationContext;
    }
}
