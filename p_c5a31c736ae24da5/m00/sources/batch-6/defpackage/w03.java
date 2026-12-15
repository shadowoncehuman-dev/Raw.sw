package defpackage;

import android.net.Uri;
import expo.modules.imagemanipulator.CropRect;
import expo.modules.imagemanipulator.FlipType;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.imagemanipulator.ManipulateOptions;
import expo.modules.imagemanipulator.ResizeOptions;
import expo.modules.imagepicker.ImagePickerOptions;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w03 implements pj2 {
    public final /* synthetic */ int x;
    public static final w03 y = new w03(0);
    public static final w03 z = new w03(1);
    public static final w03 A = new w03(2);
    public static final w03 B = new w03(3);
    public static final w03 C = new w03(4);
    public static final w03 D = new w03(5);
    public static final w03 E = new w03(6);
    public static final w03 F = new w03(7);
    public static final w03 G = new w03(8);
    public static final w03 H = new w03(9);
    public static final w03 I = new w03(10);
    public static final w03 J = new w03(11);
    public static final w03 K = new w03(12);
    public static final w03 L = new w03(13);
    public static final w03 M = new w03(14);
    public static final w03 N = new w03(15);
    public static final w03 O = new w03(16);
    public static final w03 P = new w03(17);
    public static final w03 Q = new w03(18);
    public static final w03 R = new w03(19);
    public static final w03 S = new w03(20);
    public static final w03 T = new w03(21);
    public static final w03 U = new w03(22);
    public static final w03 V = new w03(23);
    public static final w03 W = new w03(24);
    public static final w03 X = new w03(25);
    public static final w03 Y = new w03(26);
    public static final w03 Z = new w03(27);
    public static final w03 a0 = new w03(28);
    public static final w03 b0 = new w03(29);

    public /* synthetic */ w03(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = this.x;
        Class cls = Boolean.TYPE;
        Class cls2 = Float.TYPE;
        switch (i) {
            case 0:
                return iz5.d(ImageRef.class);
            case 1:
                return iz5.b(ManipulateOptions.class);
            case 2:
                return iz5.d(Uri.class);
            case 3:
                return iz5.d(ImageManipulatorContext.class);
            case 4:
                return iz5.d(ImageManipulatorContext.class);
            case 5:
                return iz5.d(CropRect.class);
            case 6:
                return iz5.d(ImageManipulatorContext.class);
            case 7:
                return iz5.d(ImageManipulatorContext.class);
            case 8:
                return iz5.d(ResizeOptions.class);
            case 9:
                return iz5.d(ImageManipulatorContext.class);
            case 10:
                return iz5.d(cls2);
            case 11:
                return iz5.d(ImageManipulatorContext.class);
            case 12:
                return iz5.d(FlipType.class);
            case 13:
                return iz5.d(cd5.class);
            case 14:
                return iz5.d(cd5.class);
            case 15:
                return iz5.d(cls);
            case 16:
                return iz5.d(cls);
            case 17:
                return iz5.d(ImagePickerOptions.class);
            case 18:
                return iz5.d(ImagePickerOptions.class);
            case 19:
                wj3[] wj3VarArr = ja3.g;
                return y14.R(new Pair(z93.a, new i17("Deprecated in Java")));
            case 20:
                wj3[] wj3VarArr2 = rh3.o;
                return Object.class;
            case 21:
                return iz5.d(String.class);
            case 22:
                return iz5.d(String.class);
            case 23:
                return iz5.d(ur3.class);
            case 24:
                return iz5.d(int[].class);
            case 25:
                return iz5.b(float[].class);
            case 26:
                lk3 lk3Var = lk3.c;
                return iz5.c(Pair.class, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2)));
            case 27:
                lk3 lk3Var2 = lk3.c;
                return iz5.c(Pair.class, ek8.s(iz5.d(cls2)), ek8.s(iz5.d(cls2)));
            case 28:
                return iz5.b(float[].class);
            default:
                return iz5.b(Boolean.class);
        }
    }
}
