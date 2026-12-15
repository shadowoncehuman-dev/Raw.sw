package defpackage;

import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeResponse;
import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.Image;
import expo.modules.image.enums.Priority;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ImageLoadOptions;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.types.Either;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vy1 implements pj2 {
    public final /* synthetic */ int x;
    public static final vy1 y = new vy1(0);
    public static final vy1 z = new vy1(1);
    public static final vy1 A = new vy1(2);
    public static final vy1 B = new vy1(3);
    public static final vy1 C = new vy1(4);
    public static final vy1 D = new vy1(5);
    public static final vy1 E = new vy1(6);
    public static final vy1 F = new vy1(7);
    public static final vy1 G = new vy1(8);
    public static final vy1 H = new vy1(9);
    public static final vy1 I = new vy1(10);
    public static final vy1 J = new vy1(11);
    public static final vy1 K = new vy1(12);
    public static final vy1 L = new vy1(13);
    public static final vy1 M = new vy1(14);
    public static final vy1 N = new vy1(15);
    public static final vy1 O = new vy1(16);
    public static final vy1 P = new vy1(17);
    public static final vy1 Q = new vy1(18);
    public static final vy1 R = new vy1(19);
    public static final vy1 S = new vy1(20);
    public static final vy1 T = new vy1(21);
    public static final vy1 U = new vy1(22);
    public static final vy1 V = new vy1(23);
    public static final vy1 W = new vy1(24);
    public static final vy1 X = new vy1(25);
    public static final vy1 Y = new vy1(26);
    public static final vy1 Z = new vy1(27);
    public static final vy1 a0 = new vy1(28);
    public static final vy1 b0 = new vy1(29);

    public /* synthetic */ vy1(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                return iz5.d(NativeResponse.class);
            case 1:
                return iz5.d(NativeRequest.class);
            case 2:
                return iz5.d(NativeRequest.class);
            case 3:
                return iz5.d(URL.class);
            case 4:
                return iz5.d(NativeRequestInit.class);
            case 5:
                return iz5.b(byte[].class);
            case 6:
                return iz5.d(NativeResponse.class);
            case 7:
                return iz5.d(String.class);
            case 8:
                lk3 lk3Var = lk3.c;
                return iz5.e(List.class, ek8.s(iz5.d(String.class)));
            case 9:
                return iz5.d(CachePolicy.class);
            case 10:
                lk3 lk3Var2 = lk3.c;
                return iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(String.class)));
            case 11:
                return iz5.d(Image.class);
            case 12:
                lk3 lk3Var3 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class)));
            case 13:
                return iz5.d(String.class);
            case 14:
                lk3 lk3Var4 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class)));
            case 15:
                return iz5.d(String.class);
            case 16:
                return iz5.d(SourceMap.class);
            case 17:
                return iz5.b(ImageLoadOptions.class);
            case 18:
                lk3 lk3Var5 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(URL.class)), ek8.s(iz5.d(Image.class)));
            case 19:
                lk3 lk3Var6 = lk3.c;
                Class cls = Integer.TYPE;
                return iz5.f(Pair.class, ek8.s(iz5.d(cls)), ek8.s(iz5.d(cls)));
            case 20:
                return iz5.d(ExpoImageViewWrapper.class);
            case 21:
                return iz5.d(ExpoImageViewWrapper.class);
            case 22:
                return iz5.d(ExpoImageViewWrapper.class);
            case 23:
                return iz5.d(ExpoImageViewWrapper.class);
            case 24:
                return iz5.d(ExpoImageViewWrapper.class);
            case 25:
                return iz5.d(ExpoImageViewWrapper.class);
            case 26:
                return iz5.b(Boolean.class);
            case 27:
                return iz5.b(String.class);
            case 28:
                return iz5.b(Boolean.class);
            default:
                return iz5.b(Priority.class);
        }
    }
}
