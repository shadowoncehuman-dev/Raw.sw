package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import expo.modules.imagemanipulator.CropRect;
import expo.modules.imagemanipulator.FlipType;
import expo.modules.imagemanipulator.ImageLoadOptions;
import expo.modules.imagemanipulator.ImageManipulatorContext;
import expo.modules.imagemanipulator.ImageRef;
import expo.modules.imagemanipulator.ManipulateOptions;
import expo.modules.imagemanipulator.ResizeOptions;
import expo.modules.kotlin.sharedobjects.SharedRef;
import expo.modules.kotlin.types.EitherOfThree;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly03;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-image-manipulator_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class y03 extends hf4 {
    public final mf4 definition() {
        Throwable th;
        Class cls;
        Object objF;
        kd kdVar;
        Object objF2;
        Object objF3;
        kd kdVar2;
        Object objF4;
        kd kdVar3;
        Object objF5;
        Object objF6;
        kd kdVar4;
        Object objF7;
        Object objF8;
        kd kdVar5;
        Object objF9;
        kd kdVar6;
        Throwable th2;
        Class cls2;
        Object objF10;
        Class cls3;
        Object objF11;
        kd kdVar7;
        Object objF12;
        kd kdVar8;
        Throwable th3;
        Class cls4;
        Object objF13;
        Object objF14;
        Object objF15;
        Object objF16;
        Object objF17;
        xq7.f("[ExpoModulesCore] ".concat(y03.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoImageManipulator");
            ih7 ih7VarH = lf4Var.h();
            Map map = od.a;
            kd kdVar9 = (kd) od.a().get(new Pair(iz5.a(EitherOfThree.class), Boolean.FALSE));
            if (kdVar9 != null) {
                kdVar = kdVar9;
            } else {
                try {
                    cls = Bitmap.class;
                    try {
                        objF = new lh7(q40.H(kz4.b(EitherOfThree.class, false, Arrays.asList(kz4.a(Uri.class, false, null), kz4.b(SharedRef.class, false, Arrays.asList(kz4.a(Bitmap.class, false, null))), kz4.b(SharedRef.class, false, Arrays.asList(kz4.a(Drawable.class, false, null)))))), b72.a0);
                    } catch (Throwable th4) {
                        th = th4;
                        objF = tn2.f(th);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cls = Bitmap.class;
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG = (lh7) objF;
                if (lh7VarG == null) {
                    lk3 lk3Var = lk3.c;
                    lk3[] lk3VarArr = {ek8.s(iz5.d(Uri.class)), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(cls)))), ek8.s(iz5.e(SharedRef.class, ek8.s(iz5.d(Drawable.class))))};
                    jz5 jz5Var = iz5.a;
                    lh7VarG = x78.G(jz5Var.j(jz5Var.b(EitherOfThree.class), zk.x0(lk3VarArr), false));
                }
                kdVar = new kd(lh7VarG, ih7VarH);
            }
            Map map2 = od.a;
            kd kdVar10 = (kd) od.a().get(new Pair(iz5.a(ImageLoadOptions.class), Boolean.TRUE));
            if (kdVar10 == null) {
                try {
                    objF2 = new lh7(q40.H(kz4.a(ImageLoadOptions.class, true, f03.a)), b72.b0);
                } catch (Throwable th6) {
                    objF2 = tn2.f(th6);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(ImageLoadOptions.class));
                }
                kdVar10 = new kd(lh7VarG2, ih7VarH);
            }
            kd[] kdVarArr = {kdVar, kdVar10};
            h56 h56Var = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(ImageManipulatorContext.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                j56.a().put(ImageManipulatorContext.class, h56Var2);
                h56Var = h56Var2;
            }
            lf4Var.j().put("manipulate", new u47("manipulate", kdVarArr, h56Var, new v03(this, 0)));
            nh3 nh3VarA = iz5.a(ImageManipulatorContext.class);
            hf4 hf4VarP = lf4Var.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            Map map3 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar11 != null) {
                kdVar2 = kdVar11;
            } else {
                try {
                    objF3 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), b72.Y);
                } catch (Throwable th7) {
                    objF3 = tn2.f(th7);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG3 = (lh7) objF3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar2 = new kd(lh7VarG3, null);
            }
            ih0 ih0Var = new ih0(appContext, "Context", nh3VarA, kdVar2, lf4Var.h());
            ih7 ih7VarH2 = ih0Var.h();
            Map map4 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(Uri.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.a(Uri.class, false, null)), w03.A);
                } catch (Throwable th8) {
                    objF17 = tn2.f(th8);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG4 = (lh7) objF17;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(Uri.class));
                }
                kdVar12 = new kd(lh7VarG4, ih7VarH2);
            }
            kd[] kdVarArr2 = {kdVar12};
            h56 h56Var3 = (h56) j56.a().get(Object.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(Object.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(Object.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                j56.a().put(Object.class, h56Var4);
                h56Var3 = h56Var4;
            }
            ih0Var.n(new u47("constructor", kdVarArr2, h56Var3, new v03(this, 1)));
            ih7 ih7VarH3 = ih0Var.h();
            Map map5 = od.a;
            kd kdVar13 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar13 != null) {
                kdVar3 = kdVar13;
            } else {
                try {
                    objF4 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.F);
                } catch (Throwable th9) {
                    objF4 = tn2.f(th9);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG5 = (lh7) objF4;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar3 = new kd(lh7VarG5, ih7VarH3);
            }
            Map map6 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(ResizeOptions.class), Boolean.FALSE));
            if (kdVar14 == null) {
                try {
                    objF5 = new lh7(q40.H(kz4.a(ResizeOptions.class, false, j36.a)), w03.G);
                } catch (Throwable th10) {
                    objF5 = tn2.f(th10);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG6 = (lh7) objF5;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.d(ResizeOptions.class));
                }
                kdVar14 = new kd(lh7VarG6, ih7VarH3);
            }
            kd[] kdVarArr3 = {kdVar3, kdVar14};
            h56 h56Var5 = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(ImageManipulatorContext.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                j56.a().put(ImageManipulatorContext.class, h56Var6);
                h56Var5 = h56Var6;
            }
            ih0Var.j().put("resize", new u47("resize", kdVarArr3, h56Var5, new c72(8)));
            ih7 ih7VarH4 = ih0Var.h();
            Map map7 = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar15 != null) {
                kdVar4 = kdVar15;
            } else {
                try {
                    objF6 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.H);
                } catch (Throwable th11) {
                    objF6 = tn2.f(th11);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG7 = (lh7) objF6;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar4 = new kd(lh7VarG7, ih7VarH4);
            }
            Map map8 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar16 == null) {
                try {
                    objF7 = new lh7(q40.H(kz4.e), w03.I);
                } catch (Throwable th12) {
                    objF7 = tn2.f(th12);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG8 = (lh7) objF7;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(Float.TYPE));
                }
                kdVar16 = new kd(lh7VarG8, ih7VarH4);
            }
            kd[] kdVarArr4 = {kdVar4, kdVar16};
            h56 h56Var7 = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(ImageManipulatorContext.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                j56.a().put(ImageManipulatorContext.class, h56Var8);
                h56Var7 = h56Var8;
            }
            ih0Var.j().put("rotate", new u47("rotate", kdVarArr4, h56Var7, new c72(9)));
            ih7 ih7VarH5 = ih0Var.h();
            Map map9 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar17 != null) {
                kdVar5 = kdVar17;
            } else {
                try {
                    objF8 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.J);
                } catch (Throwable th13) {
                    objF8 = tn2.f(th13);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG9 = (lh7) objF8;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar5 = new kd(lh7VarG9, ih7VarH5);
            }
            Map map10 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(FlipType.class), Boolean.FALSE));
            if (kdVar18 == null) {
                try {
                    objF16 = new lh7(q40.H(kz4.a(FlipType.class, false, null)), w03.K);
                } catch (Throwable th14) {
                    objF16 = tn2.f(th14);
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7 lh7VarG10 = (lh7) objF16;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.d(FlipType.class));
                }
                kdVar18 = new kd(lh7VarG10, ih7VarH5);
            }
            kd[] kdVarArr5 = {kdVar5, kdVar18};
            h56 h56Var9 = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(ImageManipulatorContext.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                j56.a().put(ImageManipulatorContext.class, h56Var10);
                h56Var9 = h56Var10;
            }
            ih0Var.j().put("flip", new u47("flip", kdVarArr5, h56Var9, new c72(10)));
            ih7 ih7VarH6 = ih0Var.h();
            Map map11 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar19 != null) {
                kdVar6 = kdVar19;
            } else {
                try {
                    objF9 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.C);
                } catch (Throwable th15) {
                    objF9 = tn2.f(th15);
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG11 = (lh7) objF9;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar6 = new kd(lh7VarG11, ih7VarH6);
            }
            Map map12 = od.a;
            kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(CropRect.class), Boolean.FALSE));
            if (kdVar20 == null) {
                try {
                    cls2 = CropRect.class;
                    try {
                        objF10 = new lh7(q40.H(kz4.a(cls2, false, by0.a)), w03.D);
                    } catch (Throwable th16) {
                        th2 = th16;
                        objF10 = tn2.f(th2);
                    }
                } catch (Throwable th17) {
                    th2 = th17;
                    cls2 = CropRect.class;
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG12 = (lh7) objF10;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(cls2));
                }
                kdVar20 = new kd(lh7VarG12, ih7VarH6);
            }
            kd[] kdVarArr6 = {kdVar6, kdVar20};
            h56 h56Var11 = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var11 == null) {
                x93 x93VarS6 = un2.s(ImageManipulatorContext.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var12 = new h56(x93VarS6);
                j56.a().put(ImageManipulatorContext.class, h56Var12);
                h56Var11 = h56Var12;
            }
            ih0Var.j().put("crop", new u47("crop", kdVarArr6, h56Var11, new c72(6)));
            ih7 ih7VarH7 = ih0Var.h();
            Map map13 = od.a;
            kd kdVar21 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar21 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.E);
                } catch (Throwable th18) {
                    objF15 = tn2.f(th18);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7 lh7VarG13 = (lh7) objF15;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar21 = new kd(lh7VarG13, ih7VarH7);
            }
            kd[] kdVarArr7 = {kdVar21};
            h56 h56Var13 = (h56) j56.a().get(ImageManipulatorContext.class);
            if (h56Var13 == null) {
                x93 x93VarS7 = un2.s(ImageManipulatorContext.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(ImageManipulatorContext.class, null);
                }
                h56 h56Var14 = new h56(x93VarS7);
                j56.a().put(ImageManipulatorContext.class, h56Var14);
                h56Var13 = h56Var14;
            }
            ih0Var.j().put("reset", new u47("reset", kdVarArr7, h56Var13, new c72(7)));
            em emVarA = ih0Var.a("renderAsync");
            String strB = emVarA.b();
            ih7 ih7VarA = emVarA.a();
            Map map14 = od.a;
            kd kdVar22 = (kd) od.a().get(new Pair(iz5.a(ImageManipulatorContext.class), Boolean.FALSE));
            if (kdVar22 == null) {
                try {
                    objF14 = new lh7(q40.H(kz4.a(ImageManipulatorContext.class, false, null)), w03.B);
                } catch (Throwable th19) {
                    objF14 = tn2.f(th19);
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7 lh7VarG14 = (lh7) objF14;
                if (lh7VarG14 == null) {
                    lh7VarG14 = x78.G(iz5.d(ImageManipulatorContext.class));
                }
                kdVar22 = new kd(lh7VarG14, ih7VarA);
            }
            emVarA.c(new f47(strB, new kd[]{kdVar22}, new vl(3, null, this)));
            lf4Var.n().add(ih0Var.l());
            nh3 nh3VarA2 = iz5.a(ImageRef.class);
            hf4 hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext2 = hf4VarP2.getAppContext();
            Map map15 = od.a;
            kd kdVar23 = (kd) od.a().get(new Pair(iz5.a(ImageRef.class), Boolean.FALSE));
            if (kdVar23 != null) {
                kdVar7 = kdVar23;
                cls3 = ImageRef.class;
            } else {
                cls3 = ImageRef.class;
                try {
                    objF11 = new lh7(q40.H(kz4.a(cls3, false, null)), b72.Z);
                } catch (Throwable th20) {
                    objF11 = tn2.f(th20);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7 lh7VarG15 = (lh7) objF11;
                if (lh7VarG15 == null) {
                    lh7VarG15 = x78.G(iz5.d(cls3));
                }
                kdVar7 = new kd(lh7VarG15, null);
            }
            ih0 ih0Var2 = new ih0(appContext2, "Image", nh3VarA2, kdVar7, lf4Var.h());
            qd5 qd5Var = new qd5(ih0Var2.m().a(), "width");
            kd[] kdVarArr8 = {new kd(qd5Var.c())};
            h56 h56Var15 = (h56) j56.a().get(Integer.class);
            if (h56Var15 == null) {
                x93 x93VarS8 = un2.s(Integer.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Integer.class, null);
                }
                h56 h56Var16 = new h56(x93VarS8);
                j56.a().put(Integer.class, h56Var16);
                h56Var15 = h56Var16;
            }
            u47 u47Var = new u47("get", kdVarArr8, h56Var15, new c72(4));
            u47Var.f(qd5Var.c());
            u47Var.e();
            qd5Var.a(u47Var);
            ih0Var2.i().put("width", qd5Var);
            qd5 qd5Var2 = new qd5(ih0Var2.m().a(), "height");
            kd[] kdVarArr9 = {new kd(qd5Var2.c())};
            h56 h56Var17 = (h56) j56.a().get(Integer.class);
            if (h56Var17 == null) {
                x93 x93VarS9 = un2.s(Integer.class);
                if (x93VarS9 == null) {
                    x93VarS9 = un2.w(Integer.class, null);
                }
                h56 h56Var18 = new h56(x93VarS9);
                j56.a().put(Integer.class, h56Var18);
                h56Var17 = h56Var18;
            }
            u47 u47Var2 = new u47("get", kdVarArr9, h56Var17, new c72(5));
            u47Var2.f(qd5Var2.c());
            u47Var2.e();
            qd5Var2.a(u47Var2);
            ih0Var2.i().put("height", qd5Var2);
            em emVarA2 = ih0Var2.a("saveAsync");
            String strB2 = emVarA2.b();
            ih7 ih7VarA2 = emVarA2.a();
            Map map16 = od.a;
            kd kdVar24 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar24 != null) {
                kdVar8 = kdVar24;
            } else {
                try {
                    objF12 = new lh7(q40.H(kz4.a(cls3, false, null)), w03.y);
                } catch (Throwable th21) {
                    objF12 = tn2.f(th21);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG16 = (lh7) objF12;
                if (lh7VarG16 == null) {
                    lh7VarG16 = x78.G(iz5.d(cls3));
                }
                kdVar8 = new kd(lh7VarG16, ih7VarA2);
            }
            Map map17 = od.a;
            kd kdVar25 = (kd) od.a().get(new Pair(iz5.a(ManipulateOptions.class), Boolean.TRUE));
            if (kdVar25 == null) {
                try {
                    cls4 = ManipulateOptions.class;
                    try {
                        objF13 = new lh7(q40.H(kz4.a(cls4, true, y04.a)), w03.z);
                    } catch (Throwable th22) {
                        th3 = th22;
                        objF13 = tn2.f(th3);
                    }
                } catch (Throwable th23) {
                    th3 = th23;
                    cls4 = ManipulateOptions.class;
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG17 = (lh7) objF13;
                if (lh7VarG17 == null) {
                    lh7VarG17 = x78.G(iz5.b(cls4));
                }
                kdVar25 = new kd(lh7VarG17, ih7VarA2);
            }
            emVarA2.c(new f47(strB2, new kd[]{kdVar8, kdVar25}, new x03(null, this)));
            lf4Var.n().add(ih0Var2.l());
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th24) {
            xq7.w();
            throw th24;
        }
    }
}
