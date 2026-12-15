package defpackage;

import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.enums.KeyEncoding;
import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.crypto.aes.objects.SealedData;
import expo.modules.crypto.aes.records.CiphertextOptions;
import expo.modules.crypto.aes.records.DecryptOptions;
import expo.modules.crypto.aes.records.EncryptOptions;
import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.types.Either;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c9 implements pj2 {
    public final /* synthetic */ int x;
    public static final c9 y = new c9(0);
    public static final c9 z = new c9(1);
    public static final c9 A = new c9(2);
    public static final c9 B = new c9(3);
    public static final c9 C = new c9(4);
    public static final c9 D = new c9(5);
    public static final c9 E = new c9(6);
    public static final c9 F = new c9(7);
    public static final c9 G = new c9(8);
    public static final c9 H = new c9(9);
    public static final c9 I = new c9(10);
    public static final c9 J = new c9(11);
    public static final c9 K = new c9(12);
    public static final c9 L = new c9(13);
    public static final c9 M = new c9(14);
    public static final c9 N = new c9(15);
    public static final c9 O = new c9(16);
    public static final c9 P = new c9(17);
    public static final c9 Q = new c9(18);
    public static final c9 R = new c9(19);
    public static final c9 S = new c9(20);
    public static final c9 T = new c9(21);
    public static final c9 U = new c9(22);
    public static final c9 V = new c9(23);
    public static final c9 W = new c9(24);
    public static final c9 X = new c9(25);
    public static final c9 Y = new c9(26);
    public static final c9 Z = new c9(27);
    public static final c9 a0 = new c9(28);
    public static final c9 b0 = new c9(29);

    public /* synthetic */ c9(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                lk3 lk3Var = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class)));
            case 1:
                return iz5.d(EncryptionKey.class);
            case 2:
                return iz5.b(EncryptOptions.class);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return iz5.d(SealedData.class);
            case 4:
                return iz5.d(EncryptionKey.class);
            case 5:
                return iz5.b(DecryptOptions.class);
            case 6:
                return iz5.d(EncryptionKey.class);
            case 7:
                return iz5.d(SealedData.class);
            case 8:
                return iz5.d(SealedData.class);
            case 9:
                return iz5.b(CiphertextOptions.class);
            case 10:
                return iz5.d(SealedData.class);
            case 11:
                return iz5.b(DataFormat.class);
            case 12:
                return iz5.d(SealedData.class);
            case 13:
                return iz5.b(DataFormat.class);
            case 14:
                return iz5.d(SealedData.class);
            case 15:
                return iz5.b(DataFormat.class);
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                lk3 lk3Var2 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class)));
            case 17:
                lk3 lk3Var3 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class)));
            case 18:
                lk3 lk3Var4 = lk3.c;
                return iz5.c(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(Integer.TYPE)));
            case 19:
                lk3 lk3Var5 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class)));
            case 20:
                return iz5.b(SealedDataConfig.class);
            case 21:
                return iz5.d(EncryptionKey.class);
            case 22:
                return iz5.d(EncryptionKey.class);
            case 23:
                return iz5.d(KeyEncoding.class);
            case 24:
                return iz5.b(KeySize.class);
            case 25:
                lk3 lk3Var6 = lk3.c;
                return iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class)));
            case 26:
                return iz5.b(KeyEncoding.class);
            case 27:
                return iz5.d(boolean[].class);
            case 28:
                return iz5.d(float[].class);
            default:
                return iz5.d(double[].class);
        }
    }
}
