package defpackage;

import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamOptions;
import expo.modules.audio.RecordOptions;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vp implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ vp(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    public final Object invoke(Object obj) {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case 0:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                double dDoubleValue = ((Number) objArr[1]).doubleValue();
                AudioRecorder audioRecorder = (AudioRecorder) obj2;
                bq.a(bqVar);
                if (audioRecorder.E) {
                    audioRecorder.J0(Double.valueOf(dDoubleValue), null);
                }
                return Unit.INSTANCE;
            case 1:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj3 = objArr2[0];
                RecordOptions recordOptions = (RecordOptions) objArr2[1];
                AudioRecorder audioRecorder2 = (AudioRecorder) obj3;
                bq.a(bqVar);
                if (audioRecorder2.E) {
                    audioRecorder2.J0(recordOptions != null ? recordOptions.getAtTime() : null, recordOptions != null ? recordOptions.getForDuration() : null);
                }
                return Unit.INSTANCE;
            case 2:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj4 = objArr3[0];
                double dDoubleValue2 = ((Number) objArr3[1]).doubleValue();
                AudioRecorder audioRecorder3 = (AudioRecorder) obj4;
                bq.a(bqVar);
                if (audioRecorder3.E) {
                    audioRecorder3.J0(null, Double.valueOf(dDoubleValue2));
                }
                return Unit.INSTANCE;
            case 3:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                AudioRecorder audioRecorder4 = (AudioRecorder) objArr4[0];
                bq.a(bqVar);
                audioRecorder4.G0();
                return Unit.INSTANCE;
            default:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                return new AudioStream(bqVar.getAppContext(), (AudioStreamOptions) objArr5[0]);
        }
    }
}
