package defpackage;

import expo.modules.audio.AudioSource;
import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamFileRecordingResult;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qp extends i47 implements dk2 {
    public final /* synthetic */ int x;
    public /* synthetic */ Object[] y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp(int i) {
        super(3, null);
        this.x = i;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (this.x) {
            case 0:
                qp qpVar = new qp(i, rt0Var, 0);
                qpVar.y = objArr;
                return qpVar.invokeSuspend(Unit.INSTANCE);
            default:
                qp qpVar2 = new qp(i, rt0Var, 1);
                qpVar2.y = objArr;
                return qpVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        AudioStreamFileRecordingResult audioStreamFileRecordingResult;
        int i = this.x;
        Object[] objArr = this.y;
        switch (i) {
            case 0:
                tn2.C(obj);
                String uri = ((AudioSource) objArr[0]).getUri();
                if (uri == null) {
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                AudioStream audioStream = (AudioStream) objArr[0];
                synchronized (audioStream.J) {
                    tr trVar = audioStream.I;
                    if (trVar == null) {
                        throw new pr("No file recording is in progress. Call startFileRecordingAsync() before stopFileRecordingAsync().", null);
                    }
                    Pair pairB = trVar.b();
                    long jLongValue = ((Number) pairB.x).longValue();
                    long jLongValue2 = ((Number) pairB.y).longValue();
                    audioStream.I = null;
                    int i2 = audioStream.E;
                    int i3 = audioStream.F;
                    audioStreamFileRecordingResult = new AudioStreamFileRecordingResult();
                    audioStreamFileRecordingResult.setUri(trVar.a.toURI().toURL());
                    audioStreamFileRecordingResult.setDuration(i2 > 0 ? jLongValue2 / ((double) i2) : 0.0d);
                    audioStreamFileRecordingResult.setSize(jLongValue);
                    audioStreamFileRecordingResult.setSampleRate(i2);
                    audioStreamFileRecordingResult.setChannels(i3);
                    audioStreamFileRecordingResult.setEncoding(audioStream.z.getEncoding());
                }
                return audioStreamFileRecordingResult;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp(int i, rt0 rt0Var, int i2) {
        super(i, rt0Var);
        this.x = i2;
    }
}
