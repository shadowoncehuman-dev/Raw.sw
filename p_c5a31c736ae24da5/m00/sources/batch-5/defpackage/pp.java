package defpackage;

import android.net.Uri;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioSource;
import expo.modules.audio.RecordingOptions;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pp extends i47 implements dk2 {
    public final /* synthetic */ bq A;
    public final /* synthetic */ int x;
    public int y;
    public /* synthetic */ Object[] z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pp(int i, bq bqVar, rt0 rt0Var) {
        super(3, rt0Var);
        this.x = i;
        this.A = bqVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        int i = this.x;
        bq bqVar = this.A;
        Object[] objArr = (Object[]) obj2;
        rt0 rt0Var = (rt0) obj3;
        switch (i) {
            case 0:
                pp ppVar = new pp(0, bqVar, rt0Var);
                ppVar.z = objArr;
                return ppVar.invokeSuspend(Unit.INSTANCE);
            default:
                pp ppVar2 = new pp(1, bqVar, rt0Var);
                ppVar2.z = objArr;
                return ppVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) {
        Object s58Var;
        int iHashCode;
        int i = this.x;
        bq bqVar = this.A;
        Object obj2 = ov0.x;
        switch (i) {
            case 0:
                Object[] objArr = this.z;
                int i2 = this.y;
                if (i2 == 0) {
                    tn2.C(obj);
                    Object obj3 = objArr[0];
                    ((Number) objArr[1]).doubleValue();
                    AudioSource audioSource = (AudioSource) obj3;
                    String uri = audioSource.getUri();
                    if (uri == null) {
                        return Unit.INSTANCE;
                    }
                    String scheme = Uri.parse(uri).getScheme();
                    if (scheme == null || ((iHashCode = scheme.hashCode()) == 3213448 ? !scheme.equals("http") : !(iHashCode == 99617003 && scheme.equals("https")))) {
                        s58Var = new s58(bqVar.h(), 10);
                    } else {
                        Map headers = audioSource.getHeaders();
                        aw4 aw4Var = new aw4(bqVar.b);
                        s58Var = aw4Var;
                        if (headers != null) {
                            aw4Var.k(headers);
                            s58Var = aw4Var;
                        }
                    }
                    ConcurrentHashMap concurrentHashMap = rq.a;
                    this.z = null;
                    this.y = 1;
                    ra1 ra1Var = xj1.a;
                    Object objF = qj8.F(m91.x, new li(uri, s58Var, null, 3), this);
                    if (objF != obj2) {
                        objF = Unit.INSTANCE;
                    }
                    if (objF == obj2) {
                        return obj2;
                    }
                } else {
                    if (i2 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
            default:
                Object[] objArr2 = this.z;
                int i3 = this.y;
                if (i3 == 0) {
                    tn2.C(obj);
                    Object obj4 = objArr2[0];
                    RecordingOptions recordingOptions = (RecordingOptions) objArr2[1];
                    bq.a(bqVar);
                    this.z = null;
                    this.y = 1;
                    if (((AudioRecorder) obj4).H0(recordingOptions, this) == obj2) {
                        return obj2;
                    }
                } else {
                    if (i3 != 1) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    tn2.C(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
