package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Bundle;
import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioSource;
import expo.modules.audio.LoopMode;
import expo.modules.audio.Metadata;
import expo.modules.audio.RecordingOptions;
import expo.modules.audio.a;
import expo.modules.audio.b;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tp implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ tp(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    public final Object invoke(Object obj) throws oa5, el6 {
        AudioDeviceInfo audioDeviceInfo;
        int i = this.x;
        bq bqVar = this.y;
        int i2 = 0;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Boolean bool = (Boolean) bqVar.o(new jp((AudioPlaylist) objArr[0], 0));
                bool.getClass();
                return bool;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                return Double.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr2[0], 1))).doubleValue());
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj2 = objArr3[0];
                Object obj3 = objArr3[1];
                if (obj3 != null) {
                    qj8.q(bqVar.getAppContext().h, null, null, new gp((AudioPlaylist) obj2, ((Float) obj3).floatValue(), null, 1), 3);
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Float");
                return null;
            case 3:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj4 = objArr4[0];
                Object obj5 = objArr4[1];
                if (obj5 != null) {
                    bqVar.o(new t4((AudioPlaylist) obj4, (LoopMode) obj5, 3, false));
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type expo.modules.audio.LoopMode");
                return null;
            case 4:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                Object obj6 = objArr5[0];
                Object obj7 = objArr5[1];
                Object obj8 = objArr5[2];
                Object obj9 = objArr5[3];
                double dDoubleValue = ((Number) obj9).doubleValue();
                boolean zBooleanValue = ((Boolean) obj8).booleanValue();
                double dDoubleValue2 = ((Number) obj7).doubleValue();
                bq bqVar2 = this.y;
                return (AudioPlayer) bqVar2.o(new dp(bqVar2, bq.b(bqVar2, (AudioSource) obj6), dDoubleValue2, (long) (dDoubleValue * 1000.0d), zBooleanValue));
            case 5:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Object obj10 = objArr6[0];
                AudioPlayer audioPlayer = (AudioPlayer) obj10;
                bqVar.o(new a(audioPlayer, ((Boolean) objArr6[1]).booleanValue(), (Metadata) objArr6[2], (AudioLockScreenOptions) objArr6[3], 0));
                return Unit.INSTANCE;
            case 6:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                bqVar.o(new b((AudioPlayer) objArr7[0], (Metadata) objArr7[1], 0));
                return Unit.INSTANCE;
            case 7:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                bqVar.o(new ep((AudioPlayer) objArr8[0], 5));
                return Unit.INSTANCE;
            case 8:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                bqVar.o(new fp((AudioPlayer) objArr9[0], ((Boolean) objArr9[1]).booleanValue(), 0));
                return Unit.INSTANCE;
            case 9:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                return qj8.q(bqVar.getAppContext().h, null, null, new gp((AudioPlayer) objArr10[0], ((Number) objArr10[1]).floatValue(), null, 0), 3);
            case 10:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                bqVar.o(new cp(bqVar, (AudioPlayer) objArr11[0], 3));
                return Unit.INSTANCE;
            case 11:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                bqVar.o(new cp(bqVar, (AudioPlayer) objArr12[0], 1));
                return Unit.INSTANCE;
            case 12:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                bqVar.o(new cp((AudioPlayer) objArr13[0], bqVar));
                return Unit.INSTANCE;
            case 13:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                bqVar.o(new s4((AudioPlayer) objArr14[0], (AudioSource) objArr14[1], bqVar, 1));
                return Unit.INSTANCE;
            case 14:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                return Double.valueOf(((Number) bqVar.o(new ep((AudioPlayer) objArr15[0], 1))).doubleValue());
            case 15:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                return Double.valueOf(((Number) bqVar.o(new ep((AudioPlayer) objArr16[0], 2))).doubleValue());
            case 16:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                return Float.valueOf(((Number) bqVar.o(new ep((AudioPlayer) objArr17[0], 3))).floatValue());
            case 17:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                return Float.valueOf(((Number) bqVar.o(new ep((AudioPlayer) objArr18[0], 4))).floatValue());
            case 18:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                Boolean bool2 = (Boolean) bqVar.o(new ep((AudioPlayer) objArr19[0], 6));
                bool2.getClass();
                return bool2;
            case 19:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                return (Map) bqVar.o(new ep((AudioPlayer) objArr20[0], 7));
            case 20:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                Boolean bool3 = (Boolean) bqVar.o(new ep((AudioPlayer) objArr21[0], 8));
                bool3.getClass();
                return bool3;
            case 21:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                Boolean bool4 = (Boolean) bqVar.o(new ep((AudioPlayer) objArr22[0], 9));
                bool4.getClass();
                return bool4;
            case 22:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                Boolean bool5 = (Boolean) bqVar.o(new ep((AudioPlayer) objArr23[0], 10));
                bool5.getClass();
                return bool5;
            case 23:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                Boolean bool6 = (Boolean) bqVar.o(new ep((AudioPlayer) objArr24[0], 0));
                bool6.getClass();
                return bool6;
            case 24:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                Object obj11 = objArr25[0];
                Object obj12 = objArr25[1];
                if (obj12 != null) {
                    bqVar.o(new fp((AudioPlayer) obj11, ((Boolean) obj12).booleanValue(), 1));
                    return Unit.INSTANCE;
                }
                of7.p("null cannot be cast to non-null type kotlin.Boolean");
                return null;
            case 25:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                AudioRecorder audioRecorder = (AudioRecorder) objArr26[0];
                bq.a(bqVar);
                return audioRecorder.L0();
            case 26:
                Object[] objArr27 = (Object[]) obj;
                objArr27.getClass();
                AudioRecorder audioRecorder2 = (AudioRecorder) objArr27[0];
                AudioManager audioManager = bqVar.a;
                if (audioManager != null) {
                    return audioRecorder2.F0(audioManager);
                }
                t73.J("audioManager");
                throw null;
            case 27:
                Object[] objArr28 = (Object[]) obj;
                objArr28.getClass();
                RecordingOptions recordingOptions = (RecordingOptions) objArr28[0];
                Context applicationContext = bqVar.getAppContext().i().getApplicationContext();
                applicationContext.getClass();
                AudioRecorder audioRecorder3 = new AudioRecorder(applicationContext, bqVar.getAppContext(), recordingOptions);
                audioRecorder3.N = bqVar.j;
                bqVar.d.put(audioRecorder3.G, audioRecorder3);
                return audioRecorder3;
            case 28:
                Object[] objArr29 = (Object[]) obj;
                objArr29.getClass();
                AudioRecorder audioRecorder4 = (AudioRecorder) objArr29[0];
                AudioManager audioManager2 = bqVar.a;
                if (audioManager2 == null) {
                    t73.J("audioManager");
                    throw null;
                }
                audioRecorder4.getClass();
                AudioDeviceInfo[] devices = audioManager2.getDevices(1);
                devices.getClass();
                ArrayList arrayList = new ArrayList();
                int length = devices.length;
                while (i2 < length) {
                    AudioDeviceInfo audioDeviceInfo2 = devices[i2];
                    int type = audioDeviceInfo2.getType();
                    Bundle bundleR = (type == 3 || type == 7 || type == 15) ? u53.r(audioDeviceInfo2) : null;
                    if (bundleR != null) {
                        arrayList.add(bundleR);
                    }
                    i2++;
                }
                return arrayList;
            default:
                Object[] objArr30 = (Object[]) obj;
                objArr30.getClass();
                Object obj13 = objArr30[0];
                String str = (String) objArr30[1];
                AudioRecorder audioRecorder5 = (AudioRecorder) obj13;
                AudioManager audioManager3 = bqVar.a;
                if (audioManager3 == null) {
                    t73.J("audioManager");
                    throw null;
                }
                audioRecorder5.getClass();
                str.getClass();
                int i3 = Integer.parseInt(str);
                AudioDeviceInfo[] devices2 = audioManager3.getDevices(1);
                devices2.getClass();
                int length2 = devices2.length;
                while (true) {
                    if (i2 < length2) {
                        audioDeviceInfo = devices2[i2];
                        if (audioDeviceInfo.getId() != i3) {
                            i2++;
                        }
                    } else {
                        audioDeviceInfo = null;
                    }
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 <= 28) {
                    throw new el6("Setting current audio input is not supported on devices running Android version lower than Android 9.0", null);
                }
                if (audioDeviceInfo == null || audioDeviceInfo.getType() != 7) {
                    if (i4 >= 31) {
                        ym.p(audioManager3);
                    } else {
                        audioManager3.stopBluetoothSco();
                    }
                } else if (i4 >= 31) {
                    ym.q(audioManager3, audioDeviceInfo);
                } else {
                    audioManager3.startBluetoothSco();
                }
                MediaRecorder mediaRecorder = audioRecorder5.F;
                if (t73.d(mediaRecorder != null ? Boolean.valueOf(l5.u(mediaRecorder, audioDeviceInfo)) : null, Boolean.FALSE)) {
                    throw new oa5("Could not set preferred device input", null);
                }
                return Unit.INSTANCE;
        }
    }
}
