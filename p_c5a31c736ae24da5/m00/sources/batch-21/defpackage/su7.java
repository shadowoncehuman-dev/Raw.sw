package defpackage;

import android.net.Uri;
import expo.modules.kotlin.types.Either;
import expo.modules.video.SurfaceVideoView;
import expo.modules.video.TextureVideoView;
import expo.modules.video.VideoThumbnail;
import expo.modules.video.enums.AudioMixingMode;
import expo.modules.video.enums.ContentFit;
import expo.modules.video.enums.PlayerStatus;
import expo.modules.video.player.VideoPlayer;
import expo.modules.video.records.AudioTrack;
import expo.modules.video.records.BufferOptions;
import expo.modules.video.records.ButtonOptions;
import expo.modules.video.records.FullscreenOptions;
import expo.modules.video.records.PlayerBuilderOptions;
import expo.modules.video.records.ScrubbingModeOptions;
import expo.modules.video.records.SeekTolerance;
import expo.modules.video.records.SubtitleTrack;
import expo.modules.video.records.VideoSize;
import expo.modules.video.records.VideoSource;
import expo.modules.video.records.VideoThumbnailOptions;
import expo.modules.video.records.VideoTrack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lsu7;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class su7 extends hf4 {
    public final void a(VideoPlayer videoPlayer, Either either, cd5 cd5Var) {
        VideoSource videoSource;
        VideoSource videoSource2;
        if (either != null) {
            jz5 jz5Var = iz5.a;
            jz5Var.b(VideoSource.class);
            if (either.b(1)) {
                jz5Var.b(VideoSource.class);
                videoSource2 = (VideoSource) either.a(1);
            } else {
                jz5Var.b(Uri.class);
                videoSource2 = new VideoSource((Uri) either.a(0), null, null, null, false, null, 62, null);
            }
            videoSource = videoSource2;
        } else {
            videoSource = null;
        }
        qj8.q(getAppContext().h, null, null, new c10(videoPlayer, videoSource, cd5Var, null, 7), 3);
    }

    public final mf4 definition() {
        Object objF;
        im j30Var;
        im imVar;
        Object objF2;
        Class cls;
        Object objF3;
        Object objF4;
        Class cls2;
        Object objF5;
        Object objF6;
        Throwable th;
        Object objF7;
        Object objF8;
        Throwable th2;
        Object objF9;
        Object objF10;
        Object objF11;
        tw j30Var2;
        tw j30Var3;
        tw j30Var4;
        Object objF12;
        Class cls3;
        Object objF13;
        Object objF14;
        Object objF15;
        Throwable th3;
        Class cls4;
        Object objF16;
        Object objF17;
        Throwable th4;
        Class cls5;
        Object objF18;
        Object objF19;
        Object objF20;
        tw j30Var5;
        tw j30Var6;
        tw j30Var7;
        Object objF21;
        kd kdVar;
        Throwable th5;
        Class cls6;
        Object objF22;
        kd kdVar2;
        Object objF23;
        kd kdVar3;
        Throwable th6;
        Class cls7;
        Object objF24;
        Object objF25;
        Object objF26;
        Object objF27;
        Object objF28;
        Object objF29;
        Object objF30;
        Object objF31;
        Object objF32;
        Object objF33;
        Object objF34;
        Object objF35;
        Object objF36;
        Object objF37;
        Object objF38;
        Object objF39;
        Object objF40;
        Object objF41;
        kd kdVar4;
        Throwable th7;
        Class cls8;
        Class cls9;
        Object objF42;
        Object objF43;
        kd kdVar5;
        Object objF44;
        kd kdVar6;
        Object objF45;
        Object objF46;
        kd kdVar7;
        Throwable th8;
        Class cls10;
        Object objF47;
        kd kdVar8;
        Throwable th9;
        Class cls11;
        Object objF48;
        Object objF49;
        kd kdVar9;
        Object objF50;
        Object objF51;
        Object objF52;
        Object objF53;
        Object objF54;
        Object objF55;
        Object objF56;
        Object objF57;
        Object objF58;
        Object objF59;
        Object objF60;
        Object objF61;
        xq7.f("[ExpoModulesCore] ".concat(su7.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoVideo");
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.x;
            Class cls12 = ButtonOptions.class;
            Class cls13 = FullscreenOptions.class;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new nu7(this, 0)));
            LinkedHashMap linkedHashMapO2 = lf4Var.o();
            fv1 fv1Var2 = fv1.y;
            linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new nu7(this, 1)));
            kd[] kdVarArr = new kd[0];
            h56 h56Var = (h56) j56.a().get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                j56.a().put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            lf4Var.j().put("isPictureInPictureSupported", new u47("isPictureInPictureSupported", kdVarArr, h56Var, new mu7(this, 0)));
            kd[] kdVarArr2 = new kd[0];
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
            lf4Var.j().put("getCurrentVideoCacheSize", new u47("getCurrentVideoCacheSize", kdVarArr2, h56Var3, new c72(29)));
            boolean zD = t73.d(Long.class, cd5.class);
            Class cls14 = Integer.TYPE;
            Class cls15 = Double.TYPE;
            Class cls16 = Float.TYPE;
            Class cls17 = Boolean.TYPE;
            if (zD) {
                imVar = new im("setVideoCacheSizeAsync", new kd[0], new ru7(14), 0);
            } else {
                ih7 ih7VarH = lf4Var.h();
                Map map = od.a;
                kd kdVar10 = (kd) od.a().get(new Pair(iz5.a(Long.class), Boolean.FALSE));
                if (kdVar10 == null) {
                    try {
                        objF = new lh7(q40.H(kz4.c), iu6.J);
                    } catch (Throwable th10) {
                        objF = tn2.f(th10);
                    }
                    if (a56.b(objF)) {
                        objF = null;
                    }
                    lh7 lh7VarG = (lh7) objF;
                    if (lh7VarG == null) {
                        lh7VarG = x78.G(iz5.d(Long.TYPE));
                    }
                    kdVar10 = new kd(lh7VarG, ih7VarH);
                }
                kd[] kdVarArr3 = {kdVar10};
                c72 c72Var = new c72(27);
                if (t73.d(Unit.class, cls14)) {
                    j30Var = new j30("setVideoCacheSizeAsync", kdVarArr3, c72Var, 3);
                } else if (t73.d(Unit.class, cls17)) {
                    j30Var = new j30("setVideoCacheSizeAsync", kdVarArr3, c72Var, 0);
                } else if (t73.d(Unit.class, cls15)) {
                    j30Var = new j30("setVideoCacheSizeAsync", kdVarArr3, c72Var, 1);
                } else if (t73.d(Unit.class, cls16)) {
                    j30Var = new j30("setVideoCacheSizeAsync", kdVarArr3, c72Var, 2);
                } else {
                    j30Var = t73.d(Unit.class, String.class) ? new j30("setVideoCacheSizeAsync", kdVarArr3, c72Var, 4) : new im("setVideoCacheSizeAsync", kdVarArr3, c72Var, 1);
                }
                imVar = j30Var;
            }
            lf4Var.f().put("setVideoCacheSizeAsync", imVar);
            lf4Var.f().put("clearVideoCacheAsync", new im("clearVideoCacheAsync", new kd[0], new c72(28), 1));
            nh3 nh3VarA = iz5.a(SurfaceVideoView.class);
            try {
                objF2 = new lh7(q40.H(kz4.a(SurfaceVideoView.class, false, null)), iu6.L);
            } catch (Throwable th11) {
                objF2 = tn2.f(th11);
            }
            if (a56.b(objF2)) {
                objF2 = null;
            }
            lh7 lh7VarG2 = (lh7) objF2;
            if (lh7VarG2 == null) {
                lh7VarG2 = x78.G(iz5.d(SurfaceVideoView.class));
            }
            aq1 aq1Var = new aq1(nh3VarA, lh7VarG2, lf4Var.h());
            ua1.b(aq1Var);
            aq1Var.h = new jm4(7, new String[]{"onPictureInPictureStart", "onPictureInPictureStop", "onFullscreenEnter", "onFullscreenExit", "onFirstFrameRender"});
            zy1 zy1Var = zy1.N;
            Map map2 = od.a;
            kd kdVar11 = (kd) od.a().get(new Pair(iz5.a(VideoPlayer.class), Boolean.TRUE));
            if (kdVar11 != null) {
                cls = VideoPlayer.class;
            } else {
                cls = VideoPlayer.class;
                try {
                    objF3 = new lh7(q40.H(kz4.a(cls, true, null)), pu7.W);
                } catch (Throwable th12) {
                    objF3 = tn2.f(th12);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG3 = (lh7) objF3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(cls));
                }
                kdVar11 = new kd(lh7VarG3, null);
            }
            aq1Var.g().put("player", new zo0("player", kdVar11, zy1Var));
            zy1 zy1Var2 = zy1.O;
            Map map3 = od.a;
            kd kdVar12 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar12 == null) {
                try {
                    objF4 = new lh7(q40.H(kz4.k), pu7.X);
                } catch (Throwable th13) {
                    objF4 = tn2.f(th13);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG4 = (lh7) objF4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(cls17));
                }
                kdVar12 = new kd(lh7VarG4, null);
            }
            aq1Var.g().put("nativeControls", new zo0("nativeControls", kdVar12, zy1Var2));
            zy1 zy1Var3 = zy1.P;
            Map map4 = od.a;
            kd kdVar13 = (kd) od.a().get(new Pair(iz5.a(ContentFit.class), Boolean.FALSE));
            if (kdVar13 != null) {
                cls2 = ContentFit.class;
            } else {
                cls2 = ContentFit.class;
                try {
                    objF5 = new lh7(q40.H(kz4.a(cls2, false, null)), pu7.Y);
                } catch (Throwable th14) {
                    objF5 = tn2.f(th14);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG5 = (lh7) objF5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(cls2));
                }
                kdVar13 = new kd(lh7VarG5, null);
            }
            aq1Var.g().put("contentFit", new zo0("contentFit", kdVar13, zy1Var3));
            zy1 zy1Var4 = zy1.Q;
            Map map5 = od.a;
            kd kdVar14 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar14 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.l), pu7.Z);
                } catch (Throwable th15) {
                    objF6 = tn2.f(th15);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG6 = (lh7) objF6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(Boolean.class));
                }
                kdVar14 = new kd(lh7VarG6, null);
            }
            aq1Var.g().put("startsPictureInPictureAutomatically", new zo0("startsPictureInPictureAutomatically", kdVar14, zy1Var4));
            zy1 zy1Var5 = zy1.R;
            Map map6 = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(cls13), Boolean.TRUE));
            if (kdVar15 == null) {
                try {
                    try {
                        em5 em5VarH = q40.H(kz4.a(cls13, true, kj2.a));
                        cls13 = cls13;
                        objF7 = new lh7(em5VarH, pu7.a0);
                    } catch (Throwable th16) {
                        th = th16;
                        cls13 = cls13;
                        objF7 = tn2.f(th);
                    }
                } catch (Throwable th17) {
                    th = th17;
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG7 = (lh7) objF7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.b(cls13));
                }
                kdVar15 = new kd(lh7VarG7, null);
            }
            aq1Var.g().put("fullscreenOptions", new zo0("fullscreenOptions", kdVar15, zy1Var5));
            zy1 zy1Var6 = zy1.S;
            Map map7 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar16 == null) {
                try {
                    objF8 = new lh7(q40.H(kz4.l), pu7.b0);
                } catch (Throwable th18) {
                    objF8 = tn2.f(th18);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7 lh7VarG8 = (lh7) objF8;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.b(Boolean.class));
                }
                kdVar16 = new kd(lh7VarG8, null);
            }
            aq1Var.g().put("requiresLinearPlayback", new zo0("requiresLinearPlayback", kdVar16, zy1Var6));
            zy1 zy1Var7 = zy1.T;
            Map map8 = od.a;
            kd kdVar17 = (kd) od.a().get(new Pair(iz5.a(cls12), Boolean.TRUE));
            if (kdVar17 == null) {
                try {
                    try {
                        em5 em5VarH2 = q40.H(kz4.a(cls12, true, r70.a));
                        cls12 = cls12;
                        objF9 = new lh7(em5VarH2, tu7.y);
                    } catch (Throwable th19) {
                        th2 = th19;
                        cls12 = cls12;
                        objF9 = tn2.f(th2);
                    }
                } catch (Throwable th20) {
                    th2 = th20;
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG9 = (lh7) objF9;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.b(cls12));
                }
                kdVar17 = new kd(lh7VarG9, null);
            }
            aq1Var.g().put("buttonOptions", new zo0("buttonOptions", kdVar17, zy1Var7));
            zy1 zy1Var8 = zy1.U;
            Map map9 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar18 == null) {
                try {
                    objF10 = new lh7(q40.H(kz4.l), tu7.z);
                } catch (Throwable th21) {
                    objF10 = tn2.f(th21);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG10 = (lh7) objF10;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.b(Boolean.class));
                }
                kdVar18 = new kd(lh7VarG10, null);
            }
            aq1Var.g().put("useExoShutter", new zo0("useExoShutter", kdVar18, zy1Var8));
            zy1 zy1Var9 = zy1.V;
            Map map10 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar19 == null) {
                try {
                    objF11 = new lh7(q40.H(kz4.l), tu7.A);
                } catch (Throwable th22) {
                    objF11 = tn2.f(th22);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7 lh7VarG11 = (lh7) objF11;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.b(Boolean.class));
                }
                kdVar19 = new kd(lh7VarG11, null);
            }
            aq1Var.g().put("controllerAutoShow", new zo0("controllerAutoShow", kdVar19, zy1Var9));
            Map map11 = od.a;
            kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(SurfaceVideoView.class), Boolean.FALSE));
            if (kdVar20 == null) {
                try {
                    objF61 = new lh7(q40.H(kz4.a(SurfaceVideoView.class, false, null)), iu6.N);
                } catch (Throwable th23) {
                    objF61 = tn2.f(th23);
                }
                if (a56.b(objF61)) {
                    objF61 = null;
                }
                lh7 lh7VarG12 = (lh7) objF61;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(SurfaceVideoView.class));
                }
                kdVar20 = new kd(lh7VarG12, null);
            }
            kd[] kdVarArr4 = {kdVar20};
            ou7 ou7Var = new ou7(0);
            if (t73.d(Unit.class, cls14)) {
                j30Var2 = new j30("enterFullscreen", kdVarArr4, ou7Var, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var2 = new j30("enterFullscreen", kdVarArr4, ou7Var, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var2 = new j30("enterFullscreen", kdVarArr4, ou7Var, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var2 = new j30("enterFullscreen", kdVarArr4, ou7Var, 2);
            } else {
                j30Var2 = t73.d(Unit.class, String.class) ? new j30("enterFullscreen", kdVarArr4, ou7Var, 4) : new im("enterFullscreen", kdVarArr4, ou7Var, 1);
            }
            aq1Var.f().put("enterFullscreen", j30Var2);
            j30Var2.g();
            Map map12 = od.a;
            kd kdVar21 = (kd) od.a().get(new Pair(iz5.a(SurfaceVideoView.class), Boolean.FALSE));
            if (kdVar21 == null) {
                try {
                    objF60 = new lh7(q40.H(kz4.a(SurfaceVideoView.class, false, null)), iu6.O);
                } catch (Throwable th24) {
                    objF60 = tn2.f(th24);
                }
                if (a56.b(objF60)) {
                    objF60 = null;
                }
                lh7 lh7VarG13 = (lh7) objF60;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(SurfaceVideoView.class));
                }
                kdVar21 = new kd(lh7VarG13, null);
            }
            kd[] kdVarArr5 = {kdVar21};
            ou7 ou7Var2 = new ou7(1);
            if (t73.d(Unit.class, cls14)) {
                j30Var3 = new j30("exitFullscreen", kdVarArr5, ou7Var2, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var3 = new j30("exitFullscreen", kdVarArr5, ou7Var2, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var3 = new j30("exitFullscreen", kdVarArr5, ou7Var2, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var3 = new j30("exitFullscreen", kdVarArr5, ou7Var2, 2);
            } else {
                j30Var3 = t73.d(Unit.class, String.class) ? new j30("exitFullscreen", kdVarArr5, ou7Var2, 4) : new im("exitFullscreen", kdVarArr5, ou7Var2, 1);
            }
            aq1Var.f().put("exitFullscreen", j30Var3);
            j30Var3.g();
            Map map13 = od.a;
            kd kdVar22 = (kd) od.a().get(new Pair(iz5.a(SurfaceVideoView.class), Boolean.FALSE));
            if (kdVar22 == null) {
                try {
                    objF59 = new lh7(q40.H(kz4.a(SurfaceVideoView.class, false, null)), iu6.P);
                } catch (Throwable th25) {
                    objF59 = tn2.f(th25);
                }
                if (a56.b(objF59)) {
                    objF59 = null;
                }
                lh7 lh7VarG14 = (lh7) objF59;
                if (lh7VarG14 == null) {
                    lh7VarG14 = x78.G(iz5.d(SurfaceVideoView.class));
                }
                kdVar22 = new kd(lh7VarG14, null);
            }
            kd[] kdVarArr6 = {kdVar22};
            ou7 ou7Var3 = new ou7(2);
            if (t73.d(Unit.class, cls14)) {
                j30Var4 = new j30("startPictureInPicture", kdVarArr6, ou7Var3, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var4 = new j30("startPictureInPicture", kdVarArr6, ou7Var3, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var4 = new j30("startPictureInPicture", kdVarArr6, ou7Var3, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var4 = new j30("startPictureInPicture", kdVarArr6, ou7Var3, 2);
            } else {
                j30Var4 = t73.d(Unit.class, String.class) ? new j30("startPictureInPicture", kdVarArr6, ou7Var3, 4) : new im("startPictureInPicture", kdVarArr6, ou7Var3, 1);
            }
            aq1Var.f().put("startPictureInPicture", j30Var4);
            aq1Var.f().put("stopPictureInPicture", new im("stopPictureInPicture", new kd[0], new qu7(21), 1));
            aq1Var.f = new ou7(3);
            aq1Var.g = new ou7(4);
            lf4Var.q(aq1Var.e());
            nh3 nh3VarA2 = iz5.a(TextureVideoView.class);
            try {
                objF12 = new lh7(q40.H(kz4.a(TextureVideoView.class, false, null)), iu6.M);
            } catch (Throwable th26) {
                objF12 = tn2.f(th26);
            }
            if (a56.b(objF12)) {
                objF12 = null;
            }
            lh7 lh7VarG15 = (lh7) objF12;
            if (lh7VarG15 == null) {
                lh7VarG15 = x78.G(iz5.d(TextureVideoView.class));
            }
            aq1 aq1Var2 = new aq1(nh3VarA2, lh7VarG15, lf4Var.h());
            ua1.b(aq1Var2);
            aq1Var2.h = new jm4(7, new String[]{"onPictureInPictureStart", "onPictureInPictureStop", "onFullscreenEnter", "onFullscreenExit", "onFirstFrameRender"});
            zy1 zy1Var10 = zy1.W;
            Map map14 = od.a;
            kd kdVar23 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.TRUE));
            if (kdVar23 != null) {
                cls3 = cls;
            } else {
                cls3 = cls;
                try {
                    objF13 = new lh7(q40.H(kz4.a(cls3, true, null)), pu7.W);
                } catch (Throwable th27) {
                    objF13 = tn2.f(th27);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG16 = (lh7) objF13;
                if (lh7VarG16 == null) {
                    lh7VarG16 = x78.G(iz5.b(cls3));
                }
                kdVar23 = new kd(lh7VarG16, null);
            }
            aq1Var2.g().put("player", new zo0("player", kdVar23, zy1Var10));
            zy1 zy1Var11 = zy1.X;
            Map map15 = od.a;
            kd kdVar24 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar24 == null) {
                try {
                    objF14 = new lh7(q40.H(kz4.k), pu7.X);
                } catch (Throwable th28) {
                    objF14 = tn2.f(th28);
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7 lh7VarG17 = (lh7) objF14;
                if (lh7VarG17 == null) {
                    lh7VarG17 = x78.G(iz5.d(cls17));
                }
                kdVar24 = new kd(lh7VarG17, null);
            }
            aq1Var2.g().put("nativeControls", new zo0("nativeControls", kdVar24, zy1Var11));
            zy1 zy1Var12 = zy1.Y;
            Map map16 = od.a;
            kd kdVar25 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar25 == null) {
                try {
                    objF58 = new lh7(q40.H(kz4.a(cls2, false, null)), pu7.Y);
                } catch (Throwable th29) {
                    objF58 = tn2.f(th29);
                }
                if (a56.b(objF58)) {
                    objF58 = null;
                }
                lh7 lh7VarG18 = (lh7) objF58;
                if (lh7VarG18 == null) {
                    lh7VarG18 = x78.G(iz5.d(cls2));
                }
                kdVar25 = new kd(lh7VarG18, null);
            }
            aq1Var2.g().put("contentFit", new zo0("contentFit", kdVar25, zy1Var12));
            zy1 zy1Var13 = zy1.Z;
            Map map17 = od.a;
            kd kdVar26 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar26 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.l), pu7.Z);
                } catch (Throwable th30) {
                    objF15 = tn2.f(th30);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7 lh7VarG19 = (lh7) objF15;
                if (lh7VarG19 == null) {
                    lh7VarG19 = x78.G(iz5.b(Boolean.class));
                }
                kdVar26 = new kd(lh7VarG19, null);
            }
            aq1Var2.g().put("startsPictureInPictureAutomatically", new zo0("startsPictureInPictureAutomatically", kdVar26, zy1Var13));
            zy1 zy1Var14 = zy1.a0;
            Map map18 = od.a;
            kd kdVar27 = (kd) od.a().get(new Pair(iz5.a(cls13), Boolean.TRUE));
            if (kdVar27 == null) {
                try {
                    cls4 = cls13;
                    try {
                        objF16 = new lh7(q40.H(kz4.a(cls4, true, kj2.a)), pu7.a0);
                    } catch (Throwable th31) {
                        th3 = th31;
                        objF16 = tn2.f(th3);
                    }
                } catch (Throwable th32) {
                    th3 = th32;
                    cls4 = cls13;
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7 lh7VarG20 = (lh7) objF16;
                if (lh7VarG20 == null) {
                    lh7VarG20 = x78.G(iz5.b(cls4));
                }
                kdVar27 = new kd(lh7VarG20, null);
            }
            aq1Var2.g().put("fullscreenOptions", new zo0("fullscreenOptions", kdVar27, zy1Var14));
            zy1 zy1Var15 = zy1.b0;
            Map map19 = od.a;
            kd kdVar28 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar28 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.l), pu7.b0);
                } catch (Throwable th33) {
                    objF17 = tn2.f(th33);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG21 = (lh7) objF17;
                if (lh7VarG21 == null) {
                    lh7VarG21 = x78.G(iz5.b(Boolean.class));
                }
                kdVar28 = new kd(lh7VarG21, null);
            }
            aq1Var2.g().put("requiresLinearPlayback", new zo0("requiresLinearPlayback", kdVar28, zy1Var15));
            ru7 ru7Var = ru7.y;
            Map map20 = od.a;
            kd kdVar29 = (kd) od.a().get(new Pair(iz5.a(cls12), Boolean.TRUE));
            if (kdVar29 == null) {
                try {
                    cls5 = cls12;
                    try {
                        objF18 = new lh7(q40.H(kz4.a(cls5, true, r70.a)), tu7.y);
                    } catch (Throwable th34) {
                        th4 = th34;
                        objF18 = tn2.f(th4);
                    }
                } catch (Throwable th35) {
                    th4 = th35;
                    cls5 = cls12;
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7 lh7VarG22 = (lh7) objF18;
                if (lh7VarG22 == null) {
                    lh7VarG22 = x78.G(iz5.b(cls5));
                }
                kdVar29 = new kd(lh7VarG22, null);
            }
            aq1Var2.g().put("buttonOptions", new zo0("buttonOptions", kdVar29, ru7Var));
            ru7 ru7Var2 = ru7.z;
            Map map21 = od.a;
            kd kdVar30 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar30 == null) {
                try {
                    objF19 = new lh7(q40.H(kz4.l), tu7.z);
                } catch (Throwable th36) {
                    objF19 = tn2.f(th36);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7 lh7VarG23 = (lh7) objF19;
                if (lh7VarG23 == null) {
                    lh7VarG23 = x78.G(iz5.b(Boolean.class));
                }
                kdVar30 = new kd(lh7VarG23, null);
            }
            aq1Var2.g().put("useExoShutter", new zo0("useExoShutter", kdVar30, ru7Var2));
            ru7 ru7Var3 = ru7.A;
            Map map22 = od.a;
            kd kdVar31 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar31 == null) {
                try {
                    objF20 = new lh7(q40.H(kz4.l), tu7.A);
                } catch (Throwable th37) {
                    objF20 = tn2.f(th37);
                }
                if (a56.b(objF20)) {
                    objF20 = null;
                }
                lh7 lh7VarG24 = (lh7) objF20;
                if (lh7VarG24 == null) {
                    lh7VarG24 = x78.G(iz5.b(Boolean.class));
                }
                kdVar31 = new kd(lh7VarG24, null);
            }
            aq1Var2.g().put("controllerAutoShow", new zo0("controllerAutoShow", kdVar31, ru7Var3));
            Map map23 = od.a;
            kd kdVar32 = (kd) od.a().get(new Pair(iz5.a(TextureVideoView.class), Boolean.FALSE));
            if (kdVar32 == null) {
                try {
                    objF57 = new lh7(q40.H(kz4.a(TextureVideoView.class, false, null)), pu7.T);
                } catch (Throwable th38) {
                    objF57 = tn2.f(th38);
                }
                if (a56.b(objF57)) {
                    objF57 = null;
                }
                lh7 lh7VarG25 = (lh7) objF57;
                if (lh7VarG25 == null) {
                    lh7VarG25 = x78.G(iz5.d(TextureVideoView.class));
                }
                kdVar32 = new kd(lh7VarG25, null);
            }
            kd[] kdVarArr7 = {kdVar32};
            qu7 qu7Var = new qu7(16);
            if (t73.d(Unit.class, cls14)) {
                j30Var5 = new j30("enterFullscreen", kdVarArr7, qu7Var, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var5 = new j30("enterFullscreen", kdVarArr7, qu7Var, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var5 = new j30("enterFullscreen", kdVarArr7, qu7Var, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var5 = new j30("enterFullscreen", kdVarArr7, qu7Var, 2);
            } else {
                j30Var5 = t73.d(Unit.class, String.class) ? new j30("enterFullscreen", kdVarArr7, qu7Var, 4) : new im("enterFullscreen", kdVarArr7, qu7Var, 1);
            }
            aq1Var2.f().put("enterFullscreen", j30Var5);
            j30Var5.g();
            Map map24 = od.a;
            kd kdVar33 = (kd) od.a().get(new Pair(iz5.a(TextureVideoView.class), Boolean.FALSE));
            if (kdVar33 == null) {
                try {
                    objF56 = new lh7(q40.H(kz4.a(TextureVideoView.class, false, null)), pu7.U);
                } catch (Throwable th39) {
                    objF56 = tn2.f(th39);
                }
                if (a56.b(objF56)) {
                    objF56 = null;
                }
                lh7 lh7VarG26 = (lh7) objF56;
                if (lh7VarG26 == null) {
                    lh7VarG26 = x78.G(iz5.d(TextureVideoView.class));
                }
                kdVar33 = new kd(lh7VarG26, null);
            }
            kd[] kdVarArr8 = {kdVar33};
            qu7 qu7Var2 = new qu7(17);
            if (t73.d(Unit.class, cls14)) {
                j30Var6 = new j30("exitFullscreen", kdVarArr8, qu7Var2, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var6 = new j30("exitFullscreen", kdVarArr8, qu7Var2, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var6 = new j30("exitFullscreen", kdVarArr8, qu7Var2, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var6 = new j30("exitFullscreen", kdVarArr8, qu7Var2, 2);
            } else {
                j30Var6 = t73.d(Unit.class, String.class) ? new j30("exitFullscreen", kdVarArr8, qu7Var2, 4) : new im("exitFullscreen", kdVarArr8, qu7Var2, 1);
            }
            aq1Var2.f().put("exitFullscreen", j30Var6);
            j30Var6.g();
            Map map25 = od.a;
            kd kdVar34 = (kd) od.a().get(new Pair(iz5.a(TextureVideoView.class), Boolean.FALSE));
            if (kdVar34 == null) {
                try {
                    objF55 = new lh7(q40.H(kz4.a(TextureVideoView.class, false, null)), pu7.V);
                } catch (Throwable th40) {
                    objF55 = tn2.f(th40);
                }
                if (a56.b(objF55)) {
                    objF55 = null;
                }
                lh7 lh7VarG27 = (lh7) objF55;
                if (lh7VarG27 == null) {
                    lh7VarG27 = x78.G(iz5.d(TextureVideoView.class));
                }
                kdVar34 = new kd(lh7VarG27, null);
            }
            kd[] kdVarArr9 = {kdVar34};
            qu7 qu7Var3 = new qu7(18);
            if (t73.d(Unit.class, cls14)) {
                j30Var7 = new j30("startPictureInPicture", kdVarArr9, qu7Var3, 3);
            } else if (t73.d(Unit.class, cls17)) {
                j30Var7 = new j30("startPictureInPicture", kdVarArr9, qu7Var3, 0);
            } else if (t73.d(Unit.class, cls15)) {
                j30Var7 = new j30("startPictureInPicture", kdVarArr9, qu7Var3, 1);
            } else if (t73.d(Unit.class, cls16)) {
                j30Var7 = new j30("startPictureInPicture", kdVarArr9, qu7Var3, 2);
            } else {
                j30Var7 = t73.d(Unit.class, String.class) ? new j30("startPictureInPicture", kdVarArr9, qu7Var3, 4) : new im("startPictureInPicture", kdVarArr9, qu7Var3, 1);
            }
            aq1Var2.f().put("startPictureInPicture", j30Var7);
            aq1Var2.f().put("stopPictureInPicture", new im("stopPictureInPicture", new kd[0], new qu7(21), 1));
            aq1Var2.f = new qu7(19);
            aq1Var2.g = new qu7(20);
            lf4Var.q(aq1Var2.e());
            nh3 nh3VarA3 = iz5.a(cls3);
            hf4 hf4VarP = lf4Var.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            String simpleName = yh7.q(nh3VarA3).getSimpleName();
            Map map26 = od.a;
            kd kdVar35 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar35 != null) {
                kdVar = kdVar35;
            } else {
                try {
                    objF21 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.K);
                } catch (Throwable th41) {
                    objF21 = tn2.f(th41);
                }
                if (a56.b(objF21)) {
                    objF21 = null;
                }
                lh7 lh7VarG28 = (lh7) objF21;
                if (lh7VarG28 == null) {
                    lh7VarG28 = x78.G(iz5.d(cls3));
                }
                kdVar = new kd(lh7VarG28, null);
            }
            ih0 ih0Var = new ih0(appContext, simpleName, nh3VarA3, kdVar, lf4Var.h());
            ih7 ih7VarH2 = ih0Var.h();
            Map map27 = od.a;
            kd kdVar36 = (kd) od.a().get(new Pair(iz5.a(VideoSource.class), Boolean.TRUE));
            if (kdVar36 != null) {
                kdVar2 = kdVar36;
                cls6 = VideoSource.class;
            } else {
                try {
                    cls6 = VideoSource.class;
                    try {
                        objF22 = new lh7(q40.H(kz4.a(cls6, true, ov7.a)), iu6.T);
                    } catch (Throwable th42) {
                        th5 = th42;
                        objF22 = tn2.f(th5);
                    }
                } catch (Throwable th43) {
                    th5 = th43;
                    cls6 = VideoSource.class;
                }
                if (a56.b(objF22)) {
                    objF22 = null;
                }
                lh7 lh7VarG29 = (lh7) objF22;
                if (lh7VarG29 == null) {
                    lh7VarG29 = x78.G(iz5.b(cls6));
                }
                kdVar2 = new kd(lh7VarG29, ih7VarH2);
            }
            Map map28 = od.a;
            kd kdVar37 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar37 != null) {
                kdVar3 = kdVar37;
            } else {
                try {
                    objF23 = new lh7(q40.H(kz4.l), iu6.U);
                } catch (Throwable th44) {
                    objF23 = tn2.f(th44);
                }
                if (a56.b(objF23)) {
                    objF23 = null;
                }
                lh7 lh7VarG30 = (lh7) objF23;
                if (lh7VarG30 == null) {
                    lh7VarG30 = x78.G(iz5.b(Boolean.class));
                }
                kdVar3 = new kd(lh7VarG30, ih7VarH2);
            }
            Map map29 = od.a;
            kd kdVar38 = (kd) od.a().get(new Pair(iz5.a(PlayerBuilderOptions.class), Boolean.TRUE));
            if (kdVar38 == null) {
                try {
                    cls7 = PlayerBuilderOptions.class;
                    try {
                        objF24 = new lh7(q40.H(kz4.a(cls7, true, r55.a)), iu6.V);
                    } catch (Throwable th45) {
                        th6 = th45;
                        objF24 = tn2.f(th6);
                    }
                } catch (Throwable th46) {
                    th6 = th46;
                    cls7 = PlayerBuilderOptions.class;
                }
                if (a56.b(objF24)) {
                    objF24 = null;
                }
                lh7 lh7VarG31 = (lh7) objF24;
                if (lh7VarG31 == null) {
                    lh7VarG31 = x78.G(iz5.b(cls7));
                }
                kdVar38 = new kd(lh7VarG31, ih7VarH2);
            }
            kd[] kdVarArr10 = {kdVar2, kdVar3, kdVar38};
            h56 h56Var5 = (h56) j56.a().get(Object.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(Object.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Object.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                j56.a().put(Object.class, h56Var6);
                h56Var5 = h56Var6;
            }
            ih0Var.n(new u47("constructor", kdVarArr10, h56Var5, new mu7(this, 1)));
            qd5 qd5VarK = ih0Var.k("playing");
            kd[] kdVarArr11 = {new kd(qd5VarK.c())};
            h56 h56Var7 = (h56) j56.a().get(Boolean.class);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(Boolean.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Boolean.class, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                j56.a().put(Boolean.class, h56Var8);
                h56Var7 = h56Var8;
            }
            u47 u47Var = new u47("get", kdVarArr11, h56Var7, new ou7(14));
            u47Var.f(qd5VarK.c());
            u47Var.e();
            qd5VarK.a(u47Var);
            qd5 qd5VarK2 = ih0Var.k("muted");
            kd[] kdVarArr12 = {new kd(qd5VarK2.c())};
            h56 h56Var9 = (h56) j56.a().get(Boolean.class);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(Boolean.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(Boolean.class, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                j56.a().put(Boolean.class, h56Var10);
                h56Var9 = h56Var10;
            }
            u47 u47Var2 = new u47("get", kdVarArr12, h56Var9, new ou7(23));
            u47Var2.f(qd5VarK2.c());
            u47Var2.e();
            qd5VarK2.a(u47Var2);
            kd kdVar39 = new kd(qd5VarK2.c());
            Map map30 = od.a;
            kd kdVar40 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar40 == null) {
                try {
                    objF25 = new lh7(q40.H(kz4.k), pu7.H);
                } catch (Throwable th47) {
                    objF25 = tn2.f(th47);
                }
                if (a56.b(objF25)) {
                    objF25 = null;
                }
                lh7 lh7VarG32 = (lh7) objF25;
                if (lh7VarG32 == null) {
                    lh7VarG32 = x78.G(iz5.d(cls17));
                }
                kdVar40 = new kd(lh7VarG32, null);
            }
            kd[] kdVarArr13 = {kdVar39, kdVar40};
            h56 h56Var11 = (h56) j56.a().get(Unit.class);
            if (h56Var11 == null) {
                x93 x93VarS6 = un2.s(Unit.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(Unit.class, null);
                }
                h56 h56Var12 = new h56(x93VarS6);
                j56.a().put(Unit.class, h56Var12);
                h56Var11 = h56Var12;
            }
            u47 u47Var3 = new u47("set", kdVarArr13, h56Var11, new qu7(6));
            u47Var3.f(qd5VarK2.c());
            u47Var3.e();
            qd5VarK2.b(u47Var3);
            qd5 qd5VarK3 = ih0Var.k("volume");
            kd[] kdVarArr14 = {new kd(qd5VarK3.c())};
            h56 h56Var13 = (h56) j56.a().get(Float.class);
            if (h56Var13 == null) {
                x93 x93VarS7 = un2.s(Float.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Float.class, null);
                }
                h56 h56Var14 = new h56(x93VarS7);
                j56.a().put(Float.class, h56Var14);
                h56Var13 = h56Var14;
            }
            u47 u47Var4 = new u47("get", kdVarArr14, h56Var13, new ou7(24));
            u47Var4.f(qd5VarK3.c());
            u47Var4.e();
            qd5VarK3.a(u47Var4);
            kd kdVar41 = new kd(qd5VarK3.c());
            Map map31 = od.a;
            kd kdVar42 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar42 == null) {
                try {
                    objF26 = new lh7(q40.H(kz4.e), pu7.P);
                } catch (Throwable th48) {
                    objF26 = tn2.f(th48);
                }
                if (a56.b(objF26)) {
                    objF26 = null;
                }
                lh7 lh7VarG33 = (lh7) objF26;
                if (lh7VarG33 == null) {
                    lh7VarG33 = x78.G(iz5.d(cls16));
                }
                kdVar42 = new kd(lh7VarG33, null);
            }
            kd[] kdVarArr15 = {kdVar41, kdVar42};
            h56 h56Var15 = (h56) j56.a().get(Unit.class);
            if (h56Var15 == null) {
                x93 x93VarS8 = un2.s(Unit.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Unit.class, null);
                }
                h56 h56Var16 = new h56(x93VarS8);
                j56.a().put(Unit.class, h56Var16);
                h56Var15 = h56Var16;
            }
            u47 u47Var5 = new u47("set", kdVarArr15, h56Var15, new qu7(10));
            u47Var5.f(qd5VarK3.c());
            u47Var5.e();
            qd5VarK3.b(u47Var5);
            qd5 qd5VarK4 = ih0Var.k("currentTime");
            kd[] kdVarArr16 = {new kd(qd5VarK4.c())};
            h56 h56Var17 = (h56) j56.a().get(Float.class);
            if (h56Var17 == null) {
                x93 x93VarS9 = un2.s(Float.class);
                if (x93VarS9 == null) {
                    x93VarS9 = un2.w(Float.class, null);
                }
                h56 h56Var18 = new h56(x93VarS9);
                j56.a().put(Float.class, h56Var18);
                h56Var17 = h56Var18;
            }
            u47 u47Var6 = new u47("get", kdVarArr16, h56Var17, new mu7(this, 10));
            u47Var6.f(qd5VarK4.c());
            u47Var6.e();
            qd5VarK4.a(u47Var6);
            kd kdVar43 = new kd(qd5VarK4.c());
            Map map32 = od.a;
            kd kdVar44 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar44 == null) {
                try {
                    objF27 = new lh7(q40.H(kz4.g), pu7.Q);
                } catch (Throwable th49) {
                    objF27 = tn2.f(th49);
                }
                if (a56.b(objF27)) {
                    objF27 = null;
                }
                lh7 lh7VarG34 = (lh7) objF27;
                if (lh7VarG34 == null) {
                    lh7VarG34 = x78.G(iz5.d(cls15));
                }
                kdVar44 = new kd(lh7VarG34, null);
            }
            kd[] kdVarArr17 = {kdVar43, kdVar44};
            h56 h56Var19 = (h56) j56.a().get(Unit.class);
            if (h56Var19 == null) {
                x93 x93VarS10 = un2.s(Unit.class);
                if (x93VarS10 == null) {
                    x93VarS10 = un2.w(Unit.class, null);
                }
                h56 h56Var20 = new h56(x93VarS10);
                j56.a().put(Unit.class, h56Var20);
                h56Var19 = h56Var20;
            }
            u47 u47Var7 = new u47("set", kdVarArr17, h56Var19, new mu7(this, 15));
            u47Var7.f(qd5VarK4.c());
            u47Var7.e();
            qd5VarK4.b(u47Var7);
            qd5 qd5VarK5 = ih0Var.k("currentLiveTimestamp");
            kd[] kdVarArr18 = {new kd(qd5VarK5.c())};
            h56 h56Var21 = (h56) j56.a().get(Long.class);
            if (h56Var21 == null) {
                x93 x93VarS11 = un2.s(Long.class);
                if (x93VarS11 == null) {
                    x93VarS11 = un2.w(Long.class, null);
                }
                h56 h56Var22 = new h56(x93VarS11);
                j56.a().put(Long.class, h56Var22);
                h56Var21 = h56Var22;
            }
            u47 u47Var8 = new u47("get", kdVarArr18, h56Var21, new mu7(this, 11));
            u47Var8.f(qd5VarK5.c());
            u47Var8.e();
            qd5VarK5.a(u47Var8);
            qd5 qd5VarK6 = ih0Var.k("availableVideoTracks");
            kd[] kdVarArr19 = {new kd(qd5VarK6.c())};
            h56 h56Var23 = (h56) j56.a().get(List.class);
            if (h56Var23 == null) {
                x93 x93VarS12 = un2.s(List.class);
                if (x93VarS12 == null) {
                    x93VarS12 = un2.w(List.class, null);
                }
                h56 h56Var24 = new h56(x93VarS12);
                j56.a().put(List.class, h56Var24);
                h56Var23 = h56Var24;
            }
            u47 u47Var9 = new u47("get", kdVarArr19, h56Var23, new ou7(25));
            u47Var9.f(qd5VarK6.c());
            u47Var9.e();
            qd5VarK6.a(u47Var9);
            qd5 qd5VarK7 = ih0Var.k("videoTrack");
            kd[] kdVarArr20 = {new kd(qd5VarK7.c())};
            h56 h56Var25 = (h56) j56.a().get(VideoTrack.class);
            if (h56Var25 == null) {
                x93 x93VarS13 = un2.s(VideoTrack.class);
                if (x93VarS13 == null) {
                    x93VarS13 = un2.w(VideoTrack.class, sv7.a);
                }
                h56 h56Var26 = new h56(x93VarS13);
                j56.a().put(VideoTrack.class, h56Var26);
                h56Var25 = h56Var26;
            }
            u47 u47Var10 = new u47("get", kdVarArr20, h56Var25, new ou7(26));
            u47Var10.f(qd5VarK7.c());
            u47Var10.e();
            qd5VarK7.a(u47Var10);
            qd5 qd5VarK8 = ih0Var.k("maxResolution");
            kd[] kdVarArr21 = {new kd(qd5VarK8.c())};
            h56 h56Var27 = (h56) j56.a().get(VideoSize.class);
            if (h56Var27 == null) {
                x93 x93VarS14 = un2.s(VideoSize.class);
                if (x93VarS14 == null) {
                    x93VarS14 = un2.w(VideoSize.class, mv7.a);
                }
                h56 h56Var28 = new h56(x93VarS14);
                j56.a().put(VideoSize.class, h56Var28);
                h56Var27 = h56Var28;
            }
            u47 u47Var11 = new u47("get", kdVarArr21, h56Var27, new ou7(27));
            u47Var11.f(qd5VarK8.c());
            u47Var11.e();
            qd5VarK8.a(u47Var11);
            kd kdVar45 = new kd(qd5VarK8.c());
            Map map33 = od.a;
            kd kdVar46 = (kd) od.a().get(new Pair(iz5.a(VideoSize.class), Boolean.TRUE));
            if (kdVar46 == null) {
                try {
                    objF28 = new lh7(q40.H(kz4.a(VideoSize.class, true, mv7.a)), pu7.R);
                } catch (Throwable th50) {
                    objF28 = tn2.f(th50);
                }
                if (a56.b(objF28)) {
                    objF28 = null;
                }
                lh7 lh7VarG35 = (lh7) objF28;
                if (lh7VarG35 == null) {
                    lh7VarG35 = x78.G(iz5.b(VideoSize.class));
                }
                kdVar46 = new kd(lh7VarG35, null);
            }
            kd[] kdVarArr22 = {kdVar45, kdVar46};
            h56 h56Var29 = (h56) j56.a().get(Unit.class);
            if (h56Var29 == null) {
                x93 x93VarS15 = un2.s(Unit.class);
                if (x93VarS15 == null) {
                    x93VarS15 = un2.w(Unit.class, null);
                }
                h56 h56Var30 = new h56(x93VarS15);
                j56.a().put(Unit.class, h56Var30);
                h56Var29 = h56Var30;
            }
            u47 u47Var12 = new u47("set", kdVarArr22, h56Var29, new qu7(11));
            u47Var12.f(qd5VarK8.c());
            u47Var12.e();
            qd5VarK8.b(u47Var12);
            qd5 qd5VarK9 = ih0Var.k("availableSubtitleTracks");
            kd[] kdVarArr23 = {new kd(qd5VarK9.c())};
            h56 h56Var31 = (h56) j56.a().get(ArrayList.class);
            if (h56Var31 == null) {
                x93 x93VarS16 = un2.s(ArrayList.class);
                if (x93VarS16 == null) {
                    x93VarS16 = un2.w(ArrayList.class, null);
                }
                h56 h56Var32 = new h56(x93VarS16);
                j56.a().put(ArrayList.class, h56Var32);
                h56Var31 = h56Var32;
            }
            u47 u47Var13 = new u47("get", kdVarArr23, h56Var31, new ou7(28));
            u47Var13.f(qd5VarK9.c());
            u47Var13.e();
            qd5VarK9.a(u47Var13);
            qd5 qd5VarK10 = ih0Var.k("subtitleTrack");
            kd[] kdVarArr24 = {new kd(qd5VarK10.c())};
            h56 h56Var33 = (h56) j56.a().get(SubtitleTrack.class);
            if (h56Var33 == null) {
                x93 x93VarS17 = un2.s(SubtitleTrack.class);
                if (x93VarS17 == null) {
                    x93VarS17 = un2.w(SubtitleTrack.class, x27.a);
                }
                h56 h56Var34 = new h56(x93VarS17);
                j56.a().put(SubtitleTrack.class, h56Var34);
                h56Var33 = h56Var34;
            }
            Class cls18 = cls6;
            u47 u47Var14 = new u47("get", kdVarArr24, h56Var33, new ou7(5));
            u47Var14.f(qd5VarK10.c());
            u47Var14.e();
            qd5VarK10.a(u47Var14);
            kd kdVar47 = new kd(qd5VarK10.c());
            Map map34 = od.a;
            kd kdVar48 = (kd) od.a().get(new Pair(iz5.a(SubtitleTrack.class), Boolean.TRUE));
            if (kdVar48 == null) {
                try {
                    objF29 = new lh7(q40.H(kz4.a(SubtitleTrack.class, true, x27.a)), pu7.S);
                } catch (Throwable th51) {
                    objF29 = tn2.f(th51);
                }
                if (a56.b(objF29)) {
                    objF29 = null;
                }
                lh7 lh7VarG36 = (lh7) objF29;
                if (lh7VarG36 == null) {
                    lh7VarG36 = x78.G(iz5.b(SubtitleTrack.class));
                }
                kdVar48 = new kd(lh7VarG36, null);
            }
            kd[] kdVarArr25 = {kdVar47, kdVar48};
            h56 h56Var35 = (h56) j56.a().get(Unit.class);
            if (h56Var35 == null) {
                x93 x93VarS18 = un2.s(Unit.class);
                if (x93VarS18 == null) {
                    x93VarS18 = un2.w(Unit.class, null);
                }
                h56 h56Var36 = new h56(x93VarS18);
                j56.a().put(Unit.class, h56Var36);
                h56Var35 = h56Var36;
            }
            u47 u47Var15 = new u47("set", kdVarArr25, h56Var35, new mu7(this, 12));
            u47Var15.f(qd5VarK10.c());
            u47Var15.e();
            qd5VarK10.b(u47Var15);
            qd5 qd5VarK11 = ih0Var.k("availableAudioTracks");
            kd[] kdVarArr26 = {new kd(qd5VarK11.c())};
            h56 h56Var37 = (h56) j56.a().get(ArrayList.class);
            if (h56Var37 == null) {
                x93 x93VarS19 = un2.s(ArrayList.class);
                if (x93VarS19 == null) {
                    x93VarS19 = un2.w(ArrayList.class, null);
                }
                h56 h56Var38 = new h56(x93VarS19);
                j56.a().put(ArrayList.class, h56Var38);
                h56Var37 = h56Var38;
            }
            u47 u47Var16 = new u47("get", kdVarArr26, h56Var37, new ou7(6));
            u47Var16.f(qd5VarK11.c());
            u47Var16.e();
            qd5VarK11.a(u47Var16);
            qd5 qd5VarK12 = ih0Var.k("audioTrack");
            kd[] kdVarArr27 = {new kd(qd5VarK12.c())};
            h56 h56Var39 = (h56) j56.a().get(AudioTrack.class);
            if (h56Var39 == null) {
                x93 x93VarS20 = un2.s(AudioTrack.class);
                if (x93VarS20 == null) {
                    x93VarS20 = un2.w(AudioTrack.class, bs.a);
                }
                h56 h56Var40 = new h56(x93VarS20);
                j56.a().put(AudioTrack.class, h56Var40);
                h56Var39 = h56Var40;
            }
            u47 u47Var17 = new u47("get", kdVarArr27, h56Var39, new ou7(7));
            u47Var17.f(qd5VarK12.c());
            u47Var17.e();
            qd5VarK12.a(u47Var17);
            kd kdVar49 = new kd(qd5VarK12.c());
            Map map35 = od.a;
            kd kdVar50 = (kd) od.a().get(new Pair(iz5.a(AudioTrack.class), Boolean.TRUE));
            if (kdVar50 == null) {
                try {
                    objF30 = new lh7(q40.H(kz4.a(AudioTrack.class, true, bs.a)), pu7.C);
                } catch (Throwable th52) {
                    objF30 = tn2.f(th52);
                }
                if (a56.b(objF30)) {
                    objF30 = null;
                }
                lh7 lh7VarG37 = (lh7) objF30;
                if (lh7VarG37 == null) {
                    lh7VarG37 = x78.G(iz5.b(AudioTrack.class));
                }
                kdVar50 = new kd(lh7VarG37, null);
            }
            kd[] kdVarArr28 = {kdVar49, kdVar50};
            h56 h56Var41 = (h56) j56.a().get(Unit.class);
            if (h56Var41 == null) {
                x93 x93VarS21 = un2.s(Unit.class);
                if (x93VarS21 == null) {
                    x93VarS21 = un2.w(Unit.class, null);
                }
                h56 h56Var42 = new h56(x93VarS21);
                j56.a().put(Unit.class, h56Var42);
                h56Var41 = h56Var42;
            }
            u47 u47Var18 = new u47("set", kdVarArr28, h56Var41, new mu7(this, 13));
            u47Var18.f(qd5VarK12.c());
            u47Var18.e();
            qd5VarK12.b(u47Var18);
            qd5 qd5VarK13 = ih0Var.k("currentOffsetFromLive");
            kd[] kdVarArr29 = {new kd(qd5VarK13.c())};
            h56 h56Var43 = (h56) j56.a().get(Float.class);
            if (h56Var43 == null) {
                x93 x93VarS22 = un2.s(Float.class);
                if (x93VarS22 == null) {
                    x93VarS22 = un2.w(Float.class, null);
                }
                h56 h56Var44 = new h56(x93VarS22);
                j56.a().put(Float.class, h56Var44);
                h56Var43 = h56Var44;
            }
            u47 u47Var19 = new u47("get", kdVarArr29, h56Var43, new mu7(this, 7));
            u47Var19.f(qd5VarK13.c());
            u47Var19.e();
            qd5VarK13.a(u47Var19);
            qd5 qd5VarK14 = ih0Var.k("duration");
            kd[] kdVarArr30 = {new kd(qd5VarK14.c())};
            h56 h56Var45 = (h56) j56.a().get(Float.class);
            if (h56Var45 == null) {
                x93 x93VarS23 = un2.s(Float.class);
                if (x93VarS23 == null) {
                    x93VarS23 = un2.w(Float.class, null);
                }
                h56 h56Var46 = new h56(x93VarS23);
                j56.a().put(Float.class, h56Var46);
                h56Var45 = h56Var46;
            }
            u47 u47Var20 = new u47("get", kdVarArr30, h56Var45, new ou7(8));
            u47Var20.f(qd5VarK14.c());
            u47Var20.e();
            qd5VarK14.a(u47Var20);
            qd5 qd5VarK15 = ih0Var.k("playbackRate");
            kd[] kdVarArr31 = {new kd(qd5VarK15.c())};
            h56 h56Var47 = (h56) j56.a().get(Float.class);
            if (h56Var47 == null) {
                x93 x93VarS24 = un2.s(Float.class);
                if (x93VarS24 == null) {
                    x93VarS24 = un2.w(Float.class, null);
                }
                h56 h56Var48 = new h56(x93VarS24);
                j56.a().put(Float.class, h56Var48);
                h56Var47 = h56Var48;
            }
            u47 u47Var21 = new u47("get", kdVarArr31, h56Var47, new ou7(9));
            u47Var21.f(qd5VarK15.c());
            u47Var21.e();
            qd5VarK15.a(u47Var21);
            kd kdVar51 = new kd(qd5VarK15.c());
            Map map36 = od.a;
            kd kdVar52 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar52 == null) {
                try {
                    objF31 = new lh7(q40.H(kz4.e), pu7.D);
                } catch (Throwable th53) {
                    objF31 = tn2.f(th53);
                }
                if (a56.b(objF31)) {
                    objF31 = null;
                }
                lh7 lh7VarG38 = (lh7) objF31;
                if (lh7VarG38 == null) {
                    lh7VarG38 = x78.G(iz5.d(cls16));
                }
                kdVar52 = new kd(lh7VarG38, null);
            }
            kd[] kdVarArr32 = {kdVar51, kdVar52};
            h56 h56Var49 = (h56) j56.a().get(Unit.class);
            if (h56Var49 == null) {
                x93 x93VarS25 = un2.s(Unit.class);
                if (x93VarS25 == null) {
                    x93VarS25 = un2.w(Unit.class, null);
                }
                h56 h56Var50 = new h56(x93VarS25);
                j56.a().put(Unit.class, h56Var50);
                h56Var49 = h56Var50;
            }
            u47 u47Var22 = new u47("set", kdVarArr32, h56Var49, new ou7(29));
            u47Var22.f(qd5VarK15.c());
            u47Var22.e();
            qd5VarK15.b(u47Var22);
            qd5 qd5VarK16 = ih0Var.k("isLive");
            kd[] kdVarArr33 = {new kd(qd5VarK16.c())};
            h56 h56Var51 = (h56) j56.a().get(Boolean.class);
            if (h56Var51 == null) {
                x93 x93VarS26 = un2.s(Boolean.class);
                if (x93VarS26 == null) {
                    x93VarS26 = un2.w(Boolean.class, null);
                }
                h56 h56Var52 = new h56(x93VarS26);
                j56.a().put(Boolean.class, h56Var52);
                h56Var51 = h56Var52;
            }
            u47 u47Var23 = new u47("get", kdVarArr33, h56Var51, new ou7(10));
            u47Var23.f(qd5VarK16.c());
            u47Var23.e();
            qd5VarK16.a(u47Var23);
            qd5 qd5VarK17 = ih0Var.k("preservesPitch");
            kd[] kdVarArr34 = {new kd(qd5VarK17.c())};
            h56 h56Var53 = (h56) j56.a().get(Boolean.class);
            if (h56Var53 == null) {
                x93 x93VarS27 = un2.s(Boolean.class);
                if (x93VarS27 == null) {
                    x93VarS27 = un2.w(Boolean.class, null);
                }
                h56 h56Var54 = new h56(x93VarS27);
                j56.a().put(Boolean.class, h56Var54);
                h56Var53 = h56Var54;
            }
            u47 u47Var24 = new u47("get", kdVarArr34, h56Var53, new ou7(11));
            u47Var24.f(qd5VarK17.c());
            u47Var24.e();
            qd5VarK17.a(u47Var24);
            kd kdVar53 = new kd(qd5VarK17.c());
            Map map37 = od.a;
            kd kdVar54 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar54 == null) {
                try {
                    objF32 = new lh7(q40.H(kz4.k), pu7.E);
                } catch (Throwable th54) {
                    objF32 = tn2.f(th54);
                }
                if (a56.b(objF32)) {
                    objF32 = null;
                }
                lh7 lh7VarG39 = (lh7) objF32;
                if (lh7VarG39 == null) {
                    lh7VarG39 = x78.G(iz5.d(cls17));
                }
                kdVar54 = new kd(lh7VarG39, null);
            }
            kd[] kdVarArr35 = {kdVar53, kdVar54};
            h56 h56Var55 = (h56) j56.a().get(Unit.class);
            if (h56Var55 == null) {
                x93 x93VarS28 = un2.s(Unit.class);
                if (x93VarS28 == null) {
                    x93VarS28 = un2.w(Unit.class, null);
                }
                h56 h56Var56 = new h56(x93VarS28);
                j56.a().put(Unit.class, h56Var56);
                h56Var55 = h56Var56;
            }
            u47 u47Var25 = new u47("set", kdVarArr35, h56Var55, new qu7(0));
            u47Var25.f(qd5VarK17.c());
            u47Var25.e();
            qd5VarK17.b(u47Var25);
            qd5 qd5VarK18 = ih0Var.k("showNowPlayingNotification");
            kd[] kdVarArr36 = {new kd(qd5VarK18.c())};
            h56 h56Var57 = (h56) j56.a().get(Boolean.class);
            if (h56Var57 == null) {
                x93 x93VarS29 = un2.s(Boolean.class);
                if (x93VarS29 == null) {
                    x93VarS29 = un2.w(Boolean.class, null);
                }
                h56 h56Var58 = new h56(x93VarS29);
                j56.a().put(Boolean.class, h56Var58);
                h56Var57 = h56Var58;
            }
            u47 u47Var26 = new u47("get", kdVarArr36, h56Var57, new ou7(12));
            u47Var26.f(qd5VarK18.c());
            u47Var26.e();
            qd5VarK18.a(u47Var26);
            kd kdVar55 = new kd(qd5VarK18.c());
            Map map38 = od.a;
            kd kdVar56 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar56 == null) {
                try {
                    objF33 = new lh7(q40.H(kz4.k), pu7.F);
                } catch (Throwable th55) {
                    objF33 = tn2.f(th55);
                }
                if (a56.b(objF33)) {
                    objF33 = null;
                }
                lh7 lh7VarG40 = (lh7) objF33;
                if (lh7VarG40 == null) {
                    lh7VarG40 = x78.G(iz5.d(cls17));
                }
                kdVar56 = new kd(lh7VarG40, null);
            }
            kd[] kdVarArr37 = {kdVar55, kdVar56};
            h56 h56Var59 = (h56) j56.a().get(Unit.class);
            if (h56Var59 == null) {
                x93 x93VarS30 = un2.s(Unit.class);
                if (x93VarS30 == null) {
                    x93VarS30 = un2.w(Unit.class, null);
                }
                h56 h56Var60 = new h56(x93VarS30);
                j56.a().put(Unit.class, h56Var60);
                h56Var59 = h56Var60;
            }
            u47 u47Var27 = new u47("set", kdVarArr37, h56Var59, new qu7(1));
            u47Var27.f(qd5VarK18.c());
            u47Var27.e();
            qd5VarK18.b(u47Var27);
            qd5 qd5VarK19 = ih0Var.k("status");
            kd[] kdVarArr38 = {new kd(qd5VarK19.c())};
            h56 h56Var61 = (h56) j56.a().get(PlayerStatus.class);
            if (h56Var61 == null) {
                x93 x93VarS31 = un2.s(PlayerStatus.class);
                if (x93VarS31 == null) {
                    x93VarS31 = un2.w(PlayerStatus.class, null);
                }
                h56 h56Var62 = new h56(x93VarS31);
                j56.a().put(PlayerStatus.class, h56Var62);
                h56Var61 = h56Var62;
            }
            u47 u47Var28 = new u47("get", kdVarArr38, h56Var61, new ou7(13));
            u47Var28.f(qd5VarK19.c());
            u47Var28.e();
            qd5VarK19.a(u47Var28);
            qd5 qd5VarK20 = ih0Var.k("staysActiveInBackground");
            kd[] kdVarArr39 = {new kd(qd5VarK20.c())};
            h56 h56Var63 = (h56) j56.a().get(Boolean.class);
            if (h56Var63 == null) {
                x93 x93VarS32 = un2.s(Boolean.class);
                if (x93VarS32 == null) {
                    x93VarS32 = un2.w(Boolean.class, null);
                }
                h56 h56Var64 = new h56(x93VarS32);
                j56.a().put(Boolean.class, h56Var64);
                h56Var63 = h56Var64;
            }
            u47 u47Var29 = new u47("get", kdVarArr39, h56Var63, new ou7(15));
            u47Var29.f(qd5VarK20.c());
            u47Var29.e();
            qd5VarK20.a(u47Var29);
            kd kdVar57 = new kd(qd5VarK20.c());
            Map map39 = od.a;
            kd kdVar58 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar58 == null) {
                try {
                    objF34 = new lh7(q40.H(kz4.k), pu7.G);
                } catch (Throwable th56) {
                    objF34 = tn2.f(th56);
                }
                if (a56.b(objF34)) {
                    objF34 = null;
                }
                lh7 lh7VarG41 = (lh7) objF34;
                if (lh7VarG41 == null) {
                    lh7VarG41 = x78.G(iz5.d(cls17));
                }
                kdVar58 = new kd(lh7VarG41, null);
            }
            kd[] kdVarArr40 = {kdVar57, kdVar58};
            h56 h56Var65 = (h56) j56.a().get(Unit.class);
            if (h56Var65 == null) {
                x93 x93VarS33 = un2.s(Unit.class);
                if (x93VarS33 == null) {
                    x93VarS33 = un2.w(Unit.class, null);
                }
                h56 h56Var66 = new h56(x93VarS33);
                j56.a().put(Unit.class, h56Var66);
                h56Var65 = h56Var66;
            }
            u47 u47Var30 = new u47("set", kdVarArr40, h56Var65, new qu7(2));
            u47Var30.f(qd5VarK20.c());
            u47Var30.e();
            qd5VarK20.b(u47Var30);
            qd5 qd5VarK21 = ih0Var.k("loop");
            kd[] kdVarArr41 = {new kd(qd5VarK21.c())};
            h56 h56Var67 = (h56) j56.a().get(Boolean.class);
            if (h56Var67 == null) {
                x93 x93VarS34 = un2.s(Boolean.class);
                if (x93VarS34 == null) {
                    x93VarS34 = un2.w(Boolean.class, null);
                }
                h56 h56Var68 = new h56(x93VarS34);
                j56.a().put(Boolean.class, h56Var68);
                h56Var67 = h56Var68;
            }
            u47 u47Var31 = new u47("get", kdVarArr41, h56Var67, new mu7(this, 8));
            u47Var31.f(qd5VarK21.c());
            u47Var31.e();
            qd5VarK21.a(u47Var31);
            kd kdVar59 = new kd(qd5VarK21.c());
            Map map40 = od.a;
            kd kdVar60 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar60 == null) {
                try {
                    objF35 = new lh7(q40.H(kz4.k), pu7.I);
                } catch (Throwable th57) {
                    objF35 = tn2.f(th57);
                }
                if (a56.b(objF35)) {
                    objF35 = null;
                }
                lh7 lh7VarG42 = (lh7) objF35;
                if (lh7VarG42 == null) {
                    lh7VarG42 = x78.G(iz5.d(cls17));
                }
                kdVar60 = new kd(lh7VarG42, null);
            }
            kd[] kdVarArr42 = {kdVar59, kdVar60};
            h56 h56Var69 = (h56) j56.a().get(Unit.class);
            if (h56Var69 == null) {
                x93 x93VarS35 = un2.s(Unit.class);
                if (x93VarS35 == null) {
                    x93VarS35 = un2.w(Unit.class, null);
                }
                h56 h56Var70 = new h56(x93VarS35);
                j56.a().put(Unit.class, h56Var70);
                h56Var69 = h56Var70;
            }
            u47 u47Var32 = new u47("set", kdVarArr42, h56Var69, new mu7(this, 14));
            u47Var32.f(qd5VarK21.c());
            u47Var32.e();
            qd5VarK21.b(u47Var32);
            qd5 qd5VarK22 = ih0Var.k("bufferedPosition");
            kd[] kdVarArr43 = {new kd(qd5VarK22.c())};
            h56 h56Var71 = (h56) j56.a().get(Double.class);
            if (h56Var71 == null) {
                x93 x93VarS36 = un2.s(Double.class);
                if (x93VarS36 == null) {
                    x93VarS36 = un2.w(Double.class, null);
                }
                h56 h56Var72 = new h56(x93VarS36);
                j56.a().put(Double.class, h56Var72);
                h56Var71 = h56Var72;
            }
            u47 u47Var33 = new u47("get", kdVarArr43, h56Var71, new mu7(this, 9));
            u47Var33.f(qd5VarK22.c());
            u47Var33.e();
            qd5VarK22.a(u47Var33);
            qd5 qd5VarK23 = ih0Var.k("bufferOptions");
            kd[] kdVarArr44 = {new kd(qd5VarK23.c())};
            h56 h56Var73 = (h56) j56.a().get(BufferOptions.class);
            if (h56Var73 == null) {
                x93 x93VarS37 = un2.s(BufferOptions.class);
                if (x93VarS37 == null) {
                    x93VarS37 = un2.w(BufferOptions.class, b60.a);
                }
                h56 h56Var74 = new h56(x93VarS37);
                j56.a().put(BufferOptions.class, h56Var74);
                h56Var73 = h56Var74;
            }
            u47 u47Var34 = new u47("get", kdVarArr44, h56Var73, new ou7(16));
            u47Var34.f(qd5VarK23.c());
            u47Var34.e();
            qd5VarK23.a(u47Var34);
            kd kdVar61 = new kd(qd5VarK23.c());
            Map map41 = od.a;
            kd kdVar62 = (kd) od.a().get(new Pair(iz5.a(BufferOptions.class), Boolean.FALSE));
            if (kdVar62 == null) {
                try {
                    objF36 = new lh7(q40.H(kz4.a(BufferOptions.class, false, b60.a)), pu7.J);
                } catch (Throwable th58) {
                    objF36 = tn2.f(th58);
                }
                if (a56.b(objF36)) {
                    objF36 = null;
                }
                lh7 lh7VarG43 = (lh7) objF36;
                if (lh7VarG43 == null) {
                    lh7VarG43 = x78.G(iz5.d(BufferOptions.class));
                }
                kdVar62 = new kd(lh7VarG43, null);
            }
            kd[] kdVarArr45 = {kdVar61, kdVar62};
            h56 h56Var75 = (h56) j56.a().get(Unit.class);
            if (h56Var75 == null) {
                x93 x93VarS38 = un2.s(Unit.class);
                if (x93VarS38 == null) {
                    x93VarS38 = un2.w(Unit.class, null);
                }
                h56 h56Var76 = new h56(x93VarS38);
                j56.a().put(Unit.class, h56Var76);
                h56Var75 = h56Var76;
            }
            u47 u47Var35 = new u47("set", kdVarArr45, h56Var75, new qu7(3));
            u47Var35.f(qd5VarK23.c());
            u47Var35.e();
            qd5VarK23.b(u47Var35);
            qd5 qd5VarK24 = ih0Var.k("isExternalPlaybackActive");
            kd[] kdVarArr46 = {new kd(qd5VarK24.c())};
            h56 h56Var77 = (h56) j56.a().get(Boolean.class);
            if (h56Var77 == null) {
                x93 x93VarS39 = un2.s(Boolean.class);
                if (x93VarS39 == null) {
                    x93VarS39 = un2.w(Boolean.class, null);
                }
                h56 h56Var78 = new h56(x93VarS39);
                j56.a().put(Boolean.class, h56Var78);
                h56Var77 = h56Var78;
            }
            u47 u47Var36 = new u47("get", kdVarArr46, h56Var77, new ou7(17));
            u47Var36.f(qd5VarK24.c());
            u47Var36.e();
            qd5VarK24.a(u47Var36);
            ih7 ih7VarH3 = ih0Var.h();
            Map map42 = od.a;
            kd kdVar63 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar63 == null) {
                try {
                    objF54 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.a0);
                } catch (Throwable th59) {
                    objF54 = tn2.f(th59);
                }
                if (a56.b(objF54)) {
                    objF54 = null;
                }
                lh7 lh7VarG44 = (lh7) objF54;
                if (lh7VarG44 == null) {
                    lh7VarG44 = x78.G(iz5.d(cls3));
                }
                kdVar63 = new kd(lh7VarG44, ih7VarH3);
            }
            kd[] kdVarArr47 = {kdVar63};
            h56 h56Var79 = (h56) j56.a().get(wb3.class);
            if (h56Var79 == null) {
                x93 x93VarS40 = un2.s(wb3.class);
                if (x93VarS40 == null) {
                    x93VarS40 = un2.w(wb3.class, null);
                }
                h56 h56Var80 = new h56(x93VarS40);
                j56.a().put(wb3.class, h56Var80);
                h56Var79 = h56Var80;
            }
            ih0Var.j().put("play", new u47("play", kdVarArr47, h56Var79, new mu7(this, 4)));
            ih7 ih7VarH4 = ih0Var.h();
            Map map43 = od.a;
            kd kdVar64 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar64 == null) {
                try {
                    objF53 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.b0);
                } catch (Throwable th60) {
                    objF53 = tn2.f(th60);
                }
                if (a56.b(objF53)) {
                    objF53 = null;
                }
                lh7 lh7VarG45 = (lh7) objF53;
                if (lh7VarG45 == null) {
                    lh7VarG45 = x78.G(iz5.d(cls3));
                }
                kdVar64 = new kd(lh7VarG45, ih7VarH4);
            }
            kd[] kdVarArr48 = {kdVar64};
            h56 h56Var81 = (h56) j56.a().get(wb3.class);
            if (h56Var81 == null) {
                x93 x93VarS41 = un2.s(wb3.class);
                if (x93VarS41 == null) {
                    x93VarS41 = un2.w(wb3.class, null);
                }
                h56 h56Var82 = new h56(x93VarS41);
                j56.a().put(wb3.class, h56Var82);
                h56Var81 = h56Var82;
            }
            ih0Var.j().put("pause", new u47("pause", kdVarArr48, h56Var81, new mu7(this, 5)));
            qd5 qd5VarK25 = ih0Var.k("timeUpdateEventInterval");
            kd[] kdVarArr49 = {new kd(qd5VarK25.c())};
            h56 h56Var83 = (h56) j56.a().get(Double.class);
            if (h56Var83 == null) {
                x93 x93VarS42 = un2.s(Double.class);
                if (x93VarS42 == null) {
                    x93VarS42 = un2.w(Double.class, null);
                }
                h56 h56Var84 = new h56(x93VarS42);
                j56.a().put(Double.class, h56Var84);
                h56Var83 = h56Var84;
            }
            u47 u47Var37 = new u47("get", kdVarArr49, h56Var83, new ou7(18));
            u47Var37.f(qd5VarK25.c());
            u47Var37.e();
            qd5VarK25.a(u47Var37);
            kd kdVar65 = new kd(qd5VarK25.c());
            Map map44 = od.a;
            kd kdVar66 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar66 == null) {
                try {
                    objF37 = new lh7(q40.H(kz4.e), pu7.K);
                } catch (Throwable th61) {
                    objF37 = tn2.f(th61);
                }
                if (a56.b(objF37)) {
                    objF37 = null;
                }
                lh7 lh7VarG46 = (lh7) objF37;
                if (lh7VarG46 == null) {
                    lh7VarG46 = x78.G(iz5.d(cls16));
                }
                kdVar66 = new kd(lh7VarG46, null);
            }
            kd[] kdVarArr50 = {kdVar65, kdVar66};
            h56 h56Var85 = (h56) j56.a().get(Unit.class);
            if (h56Var85 == null) {
                x93 x93VarS43 = un2.s(Unit.class);
                if (x93VarS43 == null) {
                    x93VarS43 = un2.w(Unit.class, null);
                }
                h56 h56Var86 = new h56(x93VarS43);
                j56.a().put(Unit.class, h56Var86);
                h56Var85 = h56Var86;
            }
            u47 u47Var38 = new u47("set", kdVarArr50, h56Var85, new qu7(4));
            u47Var38.f(qd5VarK25.c());
            u47Var38.e();
            qd5VarK25.b(u47Var38);
            qd5 qd5VarK26 = ih0Var.k("audioMixingMode");
            kd[] kdVarArr51 = {new kd(qd5VarK26.c())};
            h56 h56Var87 = (h56) j56.a().get(AudioMixingMode.class);
            if (h56Var87 == null) {
                x93 x93VarS44 = un2.s(AudioMixingMode.class);
                if (x93VarS44 == null) {
                    x93VarS44 = un2.w(AudioMixingMode.class, null);
                }
                h56 h56Var88 = new h56(x93VarS44);
                j56.a().put(AudioMixingMode.class, h56Var88);
                h56Var87 = h56Var88;
            }
            u47 u47Var39 = new u47("get", kdVarArr51, h56Var87, new ou7(19));
            u47Var39.f(qd5VarK26.c());
            u47Var39.e();
            qd5VarK26.a(u47Var39);
            kd kdVar67 = new kd(qd5VarK26.c());
            Map map45 = od.a;
            kd kdVar68 = (kd) od.a().get(new Pair(iz5.a(AudioMixingMode.class), Boolean.FALSE));
            if (kdVar68 == null) {
                try {
                    objF52 = new lh7(q40.H(kz4.a(AudioMixingMode.class, false, null)), pu7.L);
                } catch (Throwable th62) {
                    objF52 = tn2.f(th62);
                }
                if (a56.b(objF52)) {
                    objF52 = null;
                }
                lh7 lh7VarG47 = (lh7) objF52;
                if (lh7VarG47 == null) {
                    lh7VarG47 = x78.G(iz5.d(AudioMixingMode.class));
                }
                kdVar68 = new kd(lh7VarG47, null);
            }
            kd[] kdVarArr52 = {kdVar67, kdVar68};
            h56 h56Var89 = (h56) j56.a().get(Unit.class);
            if (h56Var89 == null) {
                x93 x93VarS45 = un2.s(Unit.class);
                if (x93VarS45 == null) {
                    x93VarS45 = un2.w(Unit.class, null);
                }
                h56 h56Var90 = new h56(x93VarS45);
                j56.a().put(Unit.class, h56Var90);
                h56Var89 = h56Var90;
            }
            u47 u47Var40 = new u47("set", kdVarArr52, h56Var89, new qu7(5));
            u47Var40.f(qd5VarK26.c());
            u47Var40.e();
            qd5VarK26.b(u47Var40);
            qd5 qd5VarK27 = ih0Var.k("keepScreenOnWhilePlaying");
            kd[] kdVarArr53 = {new kd(qd5VarK27.c())};
            h56 h56Var91 = (h56) j56.a().get(Boolean.class);
            if (h56Var91 == null) {
                x93 x93VarS46 = un2.s(Boolean.class);
                if (x93VarS46 == null) {
                    x93VarS46 = un2.w(Boolean.class, null);
                }
                h56 h56Var92 = new h56(x93VarS46);
                j56.a().put(Boolean.class, h56Var92);
                h56Var91 = h56Var92;
            }
            u47 u47Var41 = new u47("get", kdVarArr53, h56Var91, new ou7(20));
            u47Var41.f(qd5VarK27.c());
            u47Var41.e();
            qd5VarK27.a(u47Var41);
            kd kdVar69 = new kd(qd5VarK27.c());
            Map map46 = od.a;
            kd kdVar70 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar70 == null) {
                try {
                    objF38 = new lh7(q40.H(kz4.l), pu7.M);
                } catch (Throwable th63) {
                    objF38 = tn2.f(th63);
                }
                if (a56.b(objF38)) {
                    objF38 = null;
                }
                lh7 lh7VarG48 = (lh7) objF38;
                if (lh7VarG48 == null) {
                    lh7VarG48 = x78.G(iz5.b(Boolean.class));
                }
                kdVar70 = new kd(lh7VarG48, null);
            }
            kd[] kdVarArr54 = {kdVar69, kdVar70};
            h56 h56Var93 = (h56) j56.a().get(Unit.class);
            if (h56Var93 == null) {
                x93 x93VarS47 = un2.s(Unit.class);
                if (x93VarS47 == null) {
                    x93VarS47 = un2.w(Unit.class, null);
                }
                h56 h56Var94 = new h56(x93VarS47);
                j56.a().put(Unit.class, h56Var94);
                h56Var93 = h56Var94;
            }
            u47 u47Var42 = new u47("set", kdVarArr54, h56Var93, new qu7(7));
            u47Var42.f(qd5VarK27.c());
            u47Var42.e();
            qd5VarK27.b(u47Var42);
            qd5 qd5VarK28 = ih0Var.k("seekTolerance");
            kd[] kdVarArr55 = {new kd(qd5VarK28.c())};
            h56 h56Var95 = (h56) j56.a().get(SeekTolerance.class);
            if (h56Var95 == null) {
                x93 x93VarS48 = un2.s(SeekTolerance.class);
                if (x93VarS48 == null) {
                    x93VarS48 = un2.w(SeekTolerance.class, ci6.a);
                }
                h56 h56Var96 = new h56(x93VarS48);
                j56.a().put(SeekTolerance.class, h56Var96);
                h56Var95 = h56Var96;
            }
            u47 u47Var43 = new u47("get", kdVarArr55, h56Var95, new ou7(21));
            u47Var43.f(qd5VarK28.c());
            u47Var43.e();
            qd5VarK28.a(u47Var43);
            kd kdVar71 = new kd(qd5VarK28.c());
            Map map47 = od.a;
            kd kdVar72 = (kd) od.a().get(new Pair(iz5.a(SeekTolerance.class), Boolean.TRUE));
            if (kdVar72 == null) {
                try {
                    objF39 = new lh7(q40.H(kz4.a(SeekTolerance.class, true, ci6.a)), pu7.N);
                } catch (Throwable th64) {
                    objF39 = tn2.f(th64);
                }
                if (a56.b(objF39)) {
                    objF39 = null;
                }
                lh7 lh7VarG49 = (lh7) objF39;
                if (lh7VarG49 == null) {
                    lh7VarG49 = x78.G(iz5.b(SeekTolerance.class));
                }
                kdVar72 = new kd(lh7VarG49, null);
            }
            kd[] kdVarArr56 = {kdVar71, kdVar72};
            h56 h56Var97 = (h56) j56.a().get(Unit.class);
            if (h56Var97 == null) {
                x93 x93VarS49 = un2.s(Unit.class);
                if (x93VarS49 == null) {
                    x93VarS49 = un2.w(Unit.class, null);
                }
                h56 h56Var98 = new h56(x93VarS49);
                j56.a().put(Unit.class, h56Var98);
                h56Var97 = h56Var98;
            }
            u47 u47Var44 = new u47("set", kdVarArr56, h56Var97, new qu7(8));
            u47Var44.f(qd5VarK28.c());
            u47Var44.e();
            qd5VarK28.b(u47Var44);
            qd5 qd5VarK29 = ih0Var.k("scrubbingModeOptions");
            kd[] kdVarArr57 = {new kd(qd5VarK29.c())};
            h56 h56Var99 = (h56) j56.a().get(ScrubbingModeOptions.class);
            if (h56Var99 == null) {
                x93 x93VarS50 = un2.s(ScrubbingModeOptions.class);
                if (x93VarS50 == null) {
                    x93VarS50 = un2.w(ScrubbingModeOptions.class, og6.a);
                }
                h56 h56Var100 = new h56(x93VarS50);
                j56.a().put(ScrubbingModeOptions.class, h56Var100);
                h56Var99 = h56Var100;
            }
            u47 u47Var45 = new u47("get", kdVarArr57, h56Var99, new ou7(22));
            u47Var45.f(qd5VarK29.c());
            u47Var45.e();
            qd5VarK29.a(u47Var45);
            kd kdVar73 = new kd(qd5VarK29.c());
            Map map48 = od.a;
            kd kdVar74 = (kd) od.a().get(new Pair(iz5.a(ScrubbingModeOptions.class), Boolean.TRUE));
            if (kdVar74 == null) {
                try {
                    objF40 = new lh7(q40.H(kz4.a(ScrubbingModeOptions.class, true, og6.a)), pu7.O);
                } catch (Throwable th65) {
                    objF40 = tn2.f(th65);
                }
                if (a56.b(objF40)) {
                    objF40 = null;
                }
                lh7 lh7VarG50 = (lh7) objF40;
                if (lh7VarG50 == null) {
                    lh7VarG50 = x78.G(iz5.b(ScrubbingModeOptions.class));
                }
                kdVar74 = new kd(lh7VarG50, null);
            }
            kd[] kdVarArr58 = {kdVar73, kdVar74};
            h56 h56Var101 = (h56) j56.a().get(Unit.class);
            if (h56Var101 == null) {
                x93 x93VarS51 = un2.s(Unit.class);
                if (x93VarS51 == null) {
                    x93VarS51 = un2.w(Unit.class, null);
                }
                h56 h56Var102 = new h56(x93VarS51);
                j56.a().put(Unit.class, h56Var102);
                h56Var101 = h56Var102;
            }
            u47 u47Var46 = new u47("set", kdVarArr58, h56Var101, new qu7(9));
            u47Var46.f(qd5VarK29.c());
            u47Var46.e();
            qd5VarK29.b(u47Var46);
            ih7 ih7VarH5 = ih0Var.h();
            Map map49 = od.a;
            kd kdVar75 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar75 != null) {
                kdVar4 = kdVar75;
            } else {
                try {
                    objF41 = new lh7(q40.H(kz4.a(cls3, false, null)), pu7.y);
                } catch (Throwable th66) {
                    objF41 = tn2.f(th66);
                }
                if (a56.b(objF41)) {
                    objF41 = null;
                }
                lh7 lh7VarG51 = (lh7) objF41;
                if (lh7VarG51 == null) {
                    lh7VarG51 = x78.G(iz5.d(cls3));
                }
                kdVar4 = new kd(lh7VarG51, ih7VarH5);
            }
            Map map50 = od.a;
            kd kdVar76 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.TRUE));
            if (kdVar76 != null) {
                cls8 = Either.class;
                cls9 = cls18;
            } else {
                try {
                    cls9 = cls18;
                    try {
                        cls8 = Either.class;
                        try {
                            objF42 = new lh7(q40.H(kz4.b(cls8, true, Arrays.asList(kz4.a(Uri.class, false, null), kz4.a(cls9, false, ov7.a)))), pu7.z);
                        } catch (Throwable th67) {
                            th7 = th67;
                            objF42 = tn2.f(th7);
                        }
                    } catch (Throwable th68) {
                        th7 = th68;
                        cls8 = Either.class;
                    }
                } catch (Throwable th69) {
                    th7 = th69;
                    cls8 = Either.class;
                    cls9 = cls18;
                }
                if (a56.b(objF42)) {
                    objF42 = null;
                }
                lh7 lh7VarG52 = (lh7) objF42;
                if (lh7VarG52 == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG52 = x78.G(iz5.c(cls8, ek8.s(iz5.d(Uri.class)), ek8.s(iz5.d(cls9))));
                }
                kdVar76 = new kd(lh7VarG52, ih7VarH5);
            }
            kd[] kdVarArr59 = {kdVar4, kdVar76};
            h56 h56Var103 = (h56) j56.a().get(Unit.class);
            if (h56Var103 == null) {
                x93 x93VarS52 = un2.s(Unit.class);
                if (x93VarS52 == null) {
                    x93VarS52 = un2.w(Unit.class, null);
                }
                h56 h56Var104 = new h56(x93VarS52);
                j56.a().put(Unit.class, h56Var104);
                h56Var103 = h56Var104;
            }
            ih0Var.j().put("replace", new u47("replace", kdVarArr59, h56Var103, new mu7(this, 6)));
            ih7 ih7VarH6 = ih0Var.h();
            Map map51 = od.a;
            kd kdVar77 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar77 != null) {
                kdVar5 = kdVar77;
            } else {
                try {
                    objF43 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.Q);
                } catch (Throwable th70) {
                    objF43 = tn2.f(th70);
                }
                if (a56.b(objF43)) {
                    objF43 = null;
                }
                lh7 lh7VarG53 = (lh7) objF43;
                if (lh7VarG53 == null) {
                    lh7VarG53 = x78.G(iz5.d(cls3));
                }
                kdVar5 = new kd(lh7VarG53, ih7VarH6);
            }
            Map map52 = od.a;
            kd kdVar78 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
            if (kdVar78 == null) {
                try {
                    objF51 = new lh7(q40.H(kz4.b(cls8, true, Arrays.asList(kz4.a(Uri.class, false, null), kz4.a(cls9, false, ov7.a)))), iu6.R);
                } catch (Throwable th71) {
                    objF51 = tn2.f(th71);
                }
                if (a56.b(objF51)) {
                    objF51 = null;
                }
                lh7 lh7VarG54 = (lh7) objF51;
                if (lh7VarG54 == null) {
                    lk3 lk3Var2 = lk3.c;
                    lh7VarG54 = x78.G(iz5.c(cls8, ek8.s(iz5.d(Uri.class)), ek8.s(iz5.d(cls9))));
                }
                kdVar78 = new kd(lh7VarG54, ih7VarH6);
            }
            ih0Var.f().put("replaceAsync", new im("replaceAsync", new kd[]{kdVar5, kdVar78}, new nd2(this, 7), 0));
            ih7 ih7VarH7 = ih0Var.h();
            Map map53 = od.a;
            kd kdVar79 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar79 != null) {
                kdVar6 = kdVar79;
            } else {
                try {
                    objF44 = new lh7(q40.H(kz4.a(cls3, false, null)), pu7.A);
                } catch (Throwable th72) {
                    objF44 = tn2.f(th72);
                }
                if (a56.b(objF44)) {
                    objF44 = null;
                }
                lh7 lh7VarG55 = (lh7) objF44;
                if (lh7VarG55 == null) {
                    lh7VarG55 = x78.G(iz5.d(cls3));
                }
                kdVar6 = new kd(lh7VarG55, ih7VarH7);
            }
            Map map54 = od.a;
            kd kdVar80 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar80 == null) {
                try {
                    objF45 = new lh7(q40.H(kz4.g), pu7.B);
                } catch (Throwable th73) {
                    objF45 = tn2.f(th73);
                }
                if (a56.b(objF45)) {
                    objF45 = null;
                }
                lh7 lh7VarG56 = (lh7) objF45;
                if (lh7VarG56 == null) {
                    lh7VarG56 = x78.G(iz5.d(cls15));
                }
                kdVar80 = new kd(lh7VarG56, ih7VarH7);
            }
            kd[] kdVarArr60 = {kdVar6, kdVar80};
            h56 h56Var105 = (h56) j56.a().get(wb3.class);
            if (h56Var105 == null) {
                x93 x93VarS53 = un2.s(wb3.class);
                if (x93VarS53 == null) {
                    x93VarS53 = un2.w(wb3.class, null);
                }
                h56 h56Var106 = new h56(x93VarS53);
                j56.a().put(wb3.class, h56Var106);
                h56Var105 = h56Var106;
            }
            ih0Var.j().put("seekBy", new u47("seekBy", kdVarArr60, h56Var105, new mu7(this, 2)));
            ih7 ih7VarH8 = ih0Var.h();
            Map map55 = od.a;
            kd kdVar81 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar81 == null) {
                try {
                    objF50 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.Z);
                } catch (Throwable th74) {
                    objF50 = tn2.f(th74);
                }
                if (a56.b(objF50)) {
                    objF50 = null;
                }
                lh7 lh7VarG57 = (lh7) objF50;
                if (lh7VarG57 == null) {
                    lh7VarG57 = x78.G(iz5.d(cls3));
                }
                kdVar81 = new kd(lh7VarG57, ih7VarH8);
            }
            kd[] kdVarArr61 = {kdVar81};
            h56 h56Var107 = (h56) j56.a().get(wb3.class);
            if (h56Var107 == null) {
                x93 x93VarS54 = un2.s(wb3.class);
                if (x93VarS54 == null) {
                    x93VarS54 = un2.w(wb3.class, null);
                }
                h56 h56Var108 = new h56(x93VarS54);
                j56.a().put(wb3.class, h56Var108);
                h56Var107 = h56Var108;
            }
            ih0Var.j().put("replay", new u47("replay", kdVarArr61, h56Var107, new mu7(this, 3)));
            em emVarA = ih0Var.a("generateThumbnailsAsync");
            String strB = emVarA.b();
            ih7 ih7VarA = emVarA.a();
            Map map56 = od.a;
            kd kdVar82 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar82 != null) {
                kdVar7 = kdVar82;
            } else {
                try {
                    objF46 = new lh7(q40.H(kz4.a(cls3, false, null)), iu6.W);
                } catch (Throwable th75) {
                    objF46 = tn2.f(th75);
                }
                if (a56.b(objF46)) {
                    objF46 = null;
                }
                lh7 lh7VarG58 = (lh7) objF46;
                if (lh7VarG58 == null) {
                    lh7VarG58 = x78.G(iz5.d(cls3));
                }
                kdVar7 = new kd(lh7VarG58, ih7VarA);
            }
            Map map57 = od.a;
            kd kdVar83 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
            if (kdVar83 != null) {
                kdVar8 = kdVar83;
            } else {
                try {
                    cls10 = List.class;
                    try {
                        objF47 = new lh7(q40.H(kz4.b(cls10, false, Arrays.asList(kz4.a(yn1.class, false, null)))), iu6.X);
                    } catch (Throwable th76) {
                        th8 = th76;
                        objF47 = tn2.f(th8);
                    }
                } catch (Throwable th77) {
                    th8 = th77;
                    cls10 = List.class;
                }
                if (a56.b(objF47)) {
                    objF47 = null;
                }
                lh7 lh7VarG59 = (lh7) objF47;
                if (lh7VarG59 == null) {
                    lk3 lk3Var3 = lk3.c;
                    lh7VarG59 = x78.G(iz5.e(cls10, ek8.s(iz5.d(yn1.class))));
                }
                kdVar8 = new kd(lh7VarG59, ih7VarA);
            }
            Map map58 = od.a;
            kd kdVar84 = (kd) od.a().get(new Pair(iz5.a(VideoThumbnailOptions.class), Boolean.TRUE));
            if (kdVar84 == null) {
                try {
                    cls11 = VideoThumbnailOptions.class;
                    try {
                        objF48 = new lh7(q40.H(kz4.a(cls11, true, qv7.a)), iu6.Y);
                    } catch (Throwable th78) {
                        th9 = th78;
                        objF48 = tn2.f(th9);
                    }
                } catch (Throwable th79) {
                    th9 = th79;
                    cls11 = VideoThumbnailOptions.class;
                }
                if (a56.b(objF48)) {
                    objF48 = null;
                }
                lh7 lh7VarG60 = (lh7) objF48;
                if (lh7VarG60 == null) {
                    lh7VarG60 = x78.G(iz5.b(cls11));
                }
                kdVar84 = new kd(lh7VarG60, ih7VarA);
            }
            emVarA.c(new f47(strB, new kd[]{kdVar7, kdVar8, kdVar84}, new vl(5, null, this)));
            nh3 nh3VarA4 = iz5.a(VideoThumbnail.class);
            hf4 hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext2 = hf4VarP2.getAppContext();
            String simpleName2 = yh7.q(nh3VarA4).getSimpleName();
            Map map59 = od.a;
            kd kdVar85 = (kd) od.a().get(new Pair(iz5.a(VideoThumbnail.class), Boolean.FALSE));
            if (kdVar85 != null) {
                kdVar9 = kdVar85;
            } else {
                try {
                    objF49 = new lh7(q40.H(kz4.a(VideoThumbnail.class, false, null)), iu6.S);
                } catch (Throwable th80) {
                    objF49 = tn2.f(th80);
                }
                if (a56.b(objF49)) {
                    objF49 = null;
                }
                lh7 lh7VarG61 = (lh7) objF49;
                if (lh7VarG61 == null) {
                    lh7VarG61 = x78.G(iz5.d(VideoThumbnail.class));
                }
                kdVar9 = new kd(lh7VarG61, null);
            }
            ih0 ih0Var2 = new ih0(appContext2, simpleName2, nh3VarA4, kdVar9, lf4Var.h());
            qd5 qd5Var = new qd5(ih0Var2.m().a(), "width");
            kd[] kdVarArr62 = {new kd(qd5Var.c())};
            h56 h56Var109 = (h56) j56.a().get(Integer.class);
            if (h56Var109 == null) {
                x93 x93VarS55 = un2.s(Integer.class);
                if (x93VarS55 == null) {
                    x93VarS55 = un2.w(Integer.class, null);
                }
                h56 h56Var110 = new h56(x93VarS55);
                j56.a().put(Integer.class, h56Var110);
                h56Var109 = h56Var110;
            }
            u47 u47Var47 = new u47("get", kdVarArr62, h56Var109, new qu7(12));
            u47Var47.f(qd5Var.c());
            u47Var47.e();
            qd5Var.a(u47Var47);
            ih0Var2.i().put("width", qd5Var);
            qd5 qd5Var2 = new qd5(ih0Var2.m().a(), "height");
            kd[] kdVarArr63 = {new kd(qd5Var2.c())};
            h56 h56Var111 = (h56) j56.a().get(Integer.class);
            if (h56Var111 == null) {
                x93 x93VarS56 = un2.s(Integer.class);
                if (x93VarS56 == null) {
                    x93VarS56 = un2.w(Integer.class, null);
                }
                h56 h56Var112 = new h56(x93VarS56);
                j56.a().put(Integer.class, h56Var112);
                h56Var111 = h56Var112;
            }
            u47 u47Var48 = new u47("get", kdVarArr63, h56Var111, new qu7(13));
            u47Var48.f(qd5Var2.c());
            u47Var48.e();
            qd5Var2.a(u47Var48);
            ih0Var2.i().put("height", qd5Var2);
            qd5 qd5Var3 = new qd5(ih0Var2.m().a(), "requestedTime");
            kd[] kdVarArr64 = {new kd(qd5Var3.c())};
            h56 h56Var113 = (h56) j56.a().get(yn1.class);
            if (h56Var113 == null) {
                x93 x93VarS57 = un2.s(yn1.class);
                if (x93VarS57 == null) {
                    x93VarS57 = un2.w(yn1.class, null);
                }
                h56 h56Var114 = new h56(x93VarS57);
                j56.a().put(yn1.class, h56Var114);
                h56Var113 = h56Var114;
            }
            u47 u47Var49 = new u47("get", kdVarArr64, h56Var113, new qu7(14));
            u47Var49.f(qd5Var3.c());
            u47Var49.e();
            qd5Var3.a(u47Var49);
            ih0Var2.i().put("requestedTime", qd5Var3);
            qd5 qd5Var4 = new qd5(ih0Var2.m().a(), "actualTime");
            kd[] kdVarArr65 = {new kd(qd5Var4.c())};
            h56 h56Var115 = (h56) j56.a().get(yn1.class);
            if (h56Var115 == null) {
                x93 x93VarS58 = un2.s(yn1.class);
                if (x93VarS58 == null) {
                    x93VarS58 = un2.w(yn1.class, null);
                }
                h56 h56Var116 = new h56(x93VarS58);
                j56.a().put(yn1.class, h56Var116);
                h56Var115 = h56Var116;
            }
            u47 u47Var50 = new u47("get", kdVarArr65, h56Var115, new qu7(15));
            u47Var50.f(qd5Var4.c());
            u47Var50.e();
            qd5Var4.a(u47Var50);
            ih0Var2.i().put("actualTime", qd5Var4);
            lf4Var.n().add(ih0Var2.l());
            lf4Var.n().add(ih0Var.l());
            LinkedHashMap linkedHashMapO3 = lf4Var.o();
            fv1 fv1Var3 = fv1.z;
            linkedHashMapO3.put(fv1Var3, new fz(fv1Var3, new oo7(2)));
            LinkedHashMap linkedHashMapO4 = lf4Var.o();
            fv1 fv1Var4 = fv1.A;
            linkedHashMapO4.put(fv1Var4, new fz(fv1Var4, new oo7(1)));
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th81) {
            xq7.w();
            throw th81;
        }
    }
}
