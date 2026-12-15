package defpackage;

import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.appmetrics.networkrequests.NetworkRequestFilter;
import expo.modules.appmetrics.networkrequests.NetworkRequestObserver;
import expo.modules.appmetrics.storage.SessionSharedObject;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioStream;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pi implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ pi(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws CodedException {
        MediaRecorder mediaRecorder;
        String string;
        Double dValueOf = null;
        int maxAmplitude = 0;
        switch (this.x) {
            case 0:
                ((Object[]) obj).getClass();
                return null;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Map map = (Map) objArr[0];
                AtomicReference atomicReference = lo2.a;
                vc6 vc6VarA = in.a(map);
                AtomicReference atomicReference2 = lo2.a;
                Map map2 = vc6VarA.a;
                Map map3 = map2;
                if (map2 == null) {
                    map3 = er1.x;
                }
                atomicReference2.set(map3);
                return Unit.INSTANCE;
            case 2:
                ((Object[]) obj).getClass();
                dj djVar = dj.a;
                if (dj.i == iz6.x && !dj.h) {
                    dj.h = true;
                    ej ejVar = ej.D;
                    Long l = dj.f;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        db7 db7Var = eb7.a;
                        djVar.a(ejVar, SystemClock.uptimeMillis() - jLongValue, null, null);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                ((NetworkRequestObserver) objArr2[0]).A.set((NetworkRequestFilter) objArr2[1]);
                return Unit.INSTANCE;
            case 4:
                ((Object[]) obj).getClass();
                throw new CodedException("Session objects can't be created from JavaScript because sessions are opened and managed natively. Get one from AppMetrics.getMainSession() or AppMetrics.getForegroundSession() instead.", null);
            case 5:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                return ((SessionSharedObject) objArr3[0]).D;
            case 6:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                return ((SessionSharedObject) objArr4[0]).B;
            case 7:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return ((SessionSharedObject) objArr5[0]).E;
            case 8:
                ((Object[]) obj).getClass();
                Enumeration enumerationKeys = rq.a.keys();
                enumerationKeys.getClass();
                ArrayList list = Collections.list(enumerationKeys);
                list.getClass();
                return list;
            case 9:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                ((wx1) ((ExoPlayer) ((SharedRef) ((AudioPlaylist) objArr6[0])).z)).o1((long) (((Number) objArr6[1]).doubleValue() * 1000.0d));
                return Unit.INSTANCE;
            case 10:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                return ((AudioPlaylist) objArr7[0]).Q0().getValue();
            case 11:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                return ((BaseAudioPlayer) ((AudioPlaylist) objArr8[0])).D;
            case 12:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                return gl0.b1(((AudioPlaylist) objArr9[0]).Q);
            case 13:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return Boolean.valueOf(((BaseAudioPlayer) ((AudioPlaylist) objArr10[0])).F);
            case 14:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                Object obj2 = objArr11[0];
                Boolean bool = (Boolean) objArr11[1];
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj2;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                ((BaseAudioPlayer) audioPlaylist).F = zBooleanValue;
                r45.p(audioPlaylist, Float.valueOf(zBooleanValue ? 0.0f : ((BaseAudioPlayer) audioPlaylist).G));
                return Unit.INSTANCE;
            case 15:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                r45.p((AudioPlaylist) objArr12[0], (Float) objArr12[1]);
                return Unit.INSTANCE;
            case 16:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                Object obj3 = objArr13[0];
                Object obj4 = objArr13[1];
                Object obj5 = objArr13[2];
                ((wx1) ((ExoPlayer) ((SharedRef) ((AudioPlayer) obj3)).z)).o1((long) (((Number) obj4).doubleValue() * 1000.0d));
                return Unit.INSTANCE;
            case 17:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                return Boolean.valueOf(((AudioPlayer) objArr14[0]).Q);
            case 18:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                return ((BaseAudioPlayer) ((AudioPlayer) objArr15[0])).D;
            case 19:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                return Boolean.TRUE;
            case 20:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                return Boolean.valueOf(((BaseAudioPlayer) ((AudioPlayer) objArr17[0])).F);
            case 21:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                Object obj6 = objArr18[0];
                Boolean bool2 = (Boolean) objArr18[1];
                AudioPlayer audioPlayer = (AudioPlayer) obj6;
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                ((BaseAudioPlayer) audioPlayer).F = zBooleanValue2;
                r45.p(audioPlayer, Float.valueOf(zBooleanValue2 ? 0.0f : ((BaseAudioPlayer) audioPlayer).G));
                return Unit.INSTANCE;
            case 22:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                Object obj7 = objArr19[0];
                Object obj8 = objArr19[1];
                if (obj8 != null) {
                    ((AudioPlayer) obj7).Q = ((Boolean) obj8).booleanValue();
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Boolean");
                return null;
            case 23:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                r45.p((AudioPlayer) objArr20[0], (Float) objArr20[1]);
                return Unit.INSTANCE;
            case 24:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                AudioRecorder audioRecorder = (AudioRecorder) objArr21[0];
                if (lq7.n(audioRecorder.z, "android.permission.RECORD_AUDIO") != 0) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("canRecord", false);
                    bundle.putBoolean("isRecording", false);
                    bundle.putLong("durationMillis", 0L);
                    bundle.putLong("fileSize", 0L);
                    bundle.putString("url", null);
                    return bundle;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("canRecord", audioRecorder.E);
                bundle2.putBoolean("isRecording", audioRecorder.I);
                bundle2.putLong("durationMillis", audioRecorder.E0());
                String str = audioRecorder.B;
                bundle2.putLong("fileSize", str != null ? new File(str).length() : 0L);
                if (audioRecorder.C && (mediaRecorder = audioRecorder.F) != null && audioRecorder.I) {
                    try {
                        maxAmplitude = mediaRecorder.getMaxAmplitude();
                        break;
                    } catch (Exception unused) {
                    }
                    dValueOf = maxAmplitude == 0 ? Double.valueOf(-160.0d) : Double.valueOf(Math.log10(((double) maxAmplitude) / 32767.0d) * 20.0d);
                }
                if (dValueOf != null) {
                    bundle2.putDouble("metering", dValueOf.doubleValue());
                }
                String strD0 = audioRecorder.D0();
                if (strD0 == null) {
                    return bundle2;
                }
                bundle2.putString("url", strD0);
                return bundle2;
            case 25:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                return ((AudioRecorder) objArr22[0]).G;
            case 26:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                String str2 = ((AudioRecorder) objArr23[0]).B;
                return (str2 == null || (string = Uri.fromFile(new File(str2)).toString()) == null) ? "" : string;
            case 27:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                return Boolean.valueOf(((AudioRecorder) objArr24[0]).I);
            case 28:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                return Double.valueOf(((AudioRecorder) objArr25[0]).E0() / 1000.0d);
            default:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                ((AudioStream) objArr26[0]).D0();
                return Unit.INSTANCE;
        }
    }
}
