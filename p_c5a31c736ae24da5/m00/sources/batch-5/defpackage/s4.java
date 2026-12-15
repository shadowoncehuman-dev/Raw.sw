package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioSource;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s4 implements pj2 {
    public final Object A;
    public final /* synthetic */ int x;
    public final Object y;
    public final Object z;

    public s4(v4 v4Var, iw3 iw3Var, vo4 vo4Var) {
        this.x = 0;
        this.A = v4Var;
        this.y = iw3Var;
        this.z = vo4Var;
    }

    public final Object invoke() {
        int i = this.x;
        Object obj = this.A;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (i) {
            case 0:
                return new u4((v4) obj, (iw3) obj3, (vo4) obj2);
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                bq bqVar = (bq) obj;
                AudioPlayer audioPlayer = (AudioPlayer) obj3;
                Object obj4 = ((SharedRef) audioPlayer).z;
                wx1 wx1Var = (wx1) ((ExoPlayer) obj4);
                wx1Var.z1();
                if (wx1Var.S.a(20)) {
                    AudioSource audioSource = (AudioSource) obj2;
                    if (audioSource == null) {
                        ((BaseAudioPlayer) audioPlayer).M = 1;
                        wx1 wx1Var2 = (wx1) ((ExoPlayer) obj4);
                        wx1Var2.S(false);
                        wx1Var2.n();
                        ((BaseAudioPlayer) audioPlayer).E = false;
                        bqVar.m();
                    } else {
                        b94 b94VarB = bq.b(bqVar, audioSource);
                        wx1 wx1Var3 = (wx1) ((ExoPlayer) obj4);
                        boolean zF0 = wx1Var3.f0();
                        if (b94VarB != null) {
                            ((BaseAudioPlayer) audioPlayer).M = 1;
                            wx1 wx1Var4 = (wx1) ((ExoPlayer) ((SharedRef) audioPlayer).z);
                            wx1Var4.z1();
                            List listSingletonList = Collections.singletonList(b94VarB);
                            wx1Var4.z1();
                            wx1Var4.z1();
                            wx1Var4.r1(listSingletonList, -1, -9223372036854775807L, true);
                            wx1Var4.b();
                            audioPlayer.O0();
                            if (zF0 && bqVar.p() && (bqVar.h || bqVar.n() != xo.z)) {
                                wx1Var3.S(true);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                return ((pg3) obj3).a((ByteArrayInputStream) obj2, (q02) ((df1) ((xf1) obj).b.a).p);
            case 3:
                rh3 rh3Var = (rh3) obj2;
                uh3 uh3Var = (uh3) obj;
                li0 li0VarA = ((vn3) obj3).L().a();
                if (!(li0VarA instanceof if4)) {
                    c82.t(li0VarA, "Supertype not a class: ");
                    return null;
                }
                Class clsJ = uq7.j((if4) li0VarA);
                if (clsJ == null) {
                    throw new rn3("Unsupported superclass of " + rh3Var + ": " + li0VarA);
                }
                Class cls = uh3Var.y;
                if (t73.d(cls.getSuperclass(), clsJ)) {
                    Type genericSuperclass = cls.getGenericSuperclass();
                    genericSuperclass.getClass();
                    return genericSuperclass;
                }
                Class<?>[] interfaces = cls.getInterfaces();
                interfaces.getClass();
                int iG0 = zk.g0(clsJ, interfaces);
                if (iG0 >= 0) {
                    Type type = cls.getGenericInterfaces()[iG0];
                    type.getClass();
                    return type;
                }
                throw new rn3("No superclass of " + rh3Var + " in Java reflection for " + li0VarA);
            default:
                rp3 rp3Var = (rp3) obj3;
                iw3 iw3Var = ((ua3) rp3Var.b.x).a;
                t4 t4Var = new t4(rp3Var, (sy5) obj2, (yx5) obj);
                iw3Var.getClass();
                return new fw3(iw3Var, t4Var);
        }
    }

    public /* synthetic */ s4(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
