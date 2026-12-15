package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import expo.modules.filesystem.legacy.DeletingOptions;
import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.filesystem.legacy.MakeDirectoryOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.image.enums.ContentFit;
import expo.modules.image.records.CachePolicy;
import expo.modules.image.records.ContentPosition;
import expo.modules.image.records.DecodeFormat;
import expo.modules.image.records.ImageTransition;
import expo.modules.image.records.SourceMap;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.EitherOfThree;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class iz1 implements pj2 {
    public final /* synthetic */ int x;
    public static final iz1 y = new iz1(0);
    public static final iz1 z = new iz1(1);
    public static final iz1 A = new iz1(2);
    public static final iz1 B = new iz1(3);
    public static final iz1 C = new iz1(4);
    public static final iz1 D = new iz1(5);
    public static final iz1 E = new iz1(6);
    public static final iz1 F = new iz1(7);
    public static final iz1 G = new iz1(8);
    public static final iz1 H = new iz1(9);
    public static final iz1 I = new iz1(10);
    public static final iz1 J = new iz1(11);
    public static final iz1 K = new iz1(12);
    public static final iz1 L = new iz1(13);
    public static final iz1 M = new iz1(14);
    public static final iz1 N = new iz1(15);
    public static final iz1 O = new iz1(16);
    public static final iz1 P = new iz1(17);
    public static final iz1 Q = new iz1(18);
    public static final iz1 R = new iz1(19);
    public static final iz1 S = new iz1(20);
    public static final iz1 T = new iz1(21);
    public static final iz1 U = new iz1(22);
    public static final iz1 V = new iz1(23);
    public static final iz1 W = new iz1(24);
    public static final iz1 X = new iz1(25);
    public static final iz1 Y = new iz1(26);
    public static final iz1 Z = new iz1(27);
    public static final iz1 a0 = new iz1(28);
    public static final iz1 b0 = new iz1(29);

    public /* synthetic */ iz1(int i) {
        this.x = i;
    }

    public final Object invoke() {
        switch (this.x) {
            case 0:
                return iz5.b(CachePolicy.class);
            case 1:
                return iz5.b(String.class);
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return iz5.b(Boolean.class);
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return iz5.b(Boolean.class);
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return iz5.b(DecodeFormat.class);
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                lk3 lk3Var = lk3.c;
                lk3[] lk3VarArr = {ek8.s(iz5.e(List.class, ek8.s(iz5.d(SourceMap.class)))), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(Drawable.class)))), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(Bitmap.class))))};
                jz5 jz5Var = iz5.a;
                return jz5Var.j(jz5Var.b(EitherOfThree.class), zk.x0(lk3VarArr), true);
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return iz5.b(ContentFit.class);
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return iz5.b(ContentFit.class);
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return iz5.b(ContentPosition.class);
            case 9:
                return iz5.b(Integer.class);
            case 10:
                return iz5.b(ImageTransition.class);
            case 11:
                return iz5.b(Integer.class);
            case 12:
                lk3 lk3Var2 = lk3.c;
                return iz5.c(Map.class, ek8.s(iz5.d(String.class)), ek8.s(iz5.d(String.class)));
            case 13:
                lk3 lk3Var3 = lk3.c;
                lk3 lk3VarS = ek8.s(iz5.d(SourceMap.class));
                jz5 jz5Var2 = iz5.a;
                return jz5Var2.j(jz5Var2.b(List.class), Collections.singletonList(lk3VarS), true);
            case 14:
                return iz5.d(String.class);
            case 15:
                return iz5.d(String.class);
            case 16:
                return iz5.d(String.class);
            case 17:
                return iz5.d(String.class);
            case 18:
                return iz5.d(String.class);
            case 19:
                return iz5.d(DeletingOptions.class);
            case 20:
                return iz5.d(RelocatingOptions.class);
            case 21:
                return iz5.d(RelocatingOptions.class);
            case 22:
                return iz5.d(String.class);
            case 23:
                return iz5.d(String.class);
            case 24:
                return iz5.d(MakeDirectoryOptions.class);
            case 25:
                return iz5.b(String.class);
            case 26:
                return iz5.d(String.class);
            case 27:
                return iz5.d(InfoOptionsLegacy.class);
            case 28:
                return iz5.d(String.class);
            default:
                return iz5.d(String.class);
        }
    }
}
