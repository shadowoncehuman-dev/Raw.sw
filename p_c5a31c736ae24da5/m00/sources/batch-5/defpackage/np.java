package defpackage;

import android.media.AudioManager;
import expo.modules.audio.AudioMode;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.InterruptionMode;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class np implements Function2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ np(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case 0:
                cd5 cd5Var = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var.getClass();
                p25.e(bqVar.getAppContext().g(), cd5Var, "android.permission.POST_NOTIFICATIONS");
                return Unit.INSTANCE;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                cd5 cd5Var2 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var2.getClass();
                p25.b(bqVar.getAppContext().g(), cd5Var2, "android.permission.RECORD_AUDIO");
                return Unit.INSTANCE;
            case 2:
                Object obj3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj3.getClass();
                AudioMode audioMode = (AudioMode) obj3;
                InterruptionMode interruptionMode = bqVar.i;
                bqVar.f = audioMode.getShouldPlayInBackground();
                InterruptionMode interruptionMode2 = audioMode.getInterruptionMode();
                if (interruptionMode2 == null) {
                    interruptionMode2 = interruptionMode;
                }
                bqVar.i = interruptionMode2;
                bqVar.k = audioMode.getPlaysInSilentMode();
                Boolean shouldRouteThroughEarpiece = audioMode.getShouldRouteThroughEarpiece();
                bq.e(bqVar, shouldRouteThroughEarpiece != null ? shouldRouteThroughEarpiece.booleanValue() : false);
                bqVar.j = audioMode.getAllowsBackgroundRecording();
                Collection collectionValues = bqVar.d.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((AudioRecorder) it.next()).N = bqVar.j;
                }
                ej6 ej6VarW = q40.w(new zo(0, null, bqVar));
                while (ej6VarW.hasNext()) {
                    ow3 ow3Var = (ow3) ej6VarW.next();
                    ow3Var.J().getClass();
                    ow3Var.J().getClass();
                }
                if (!bqVar.p()) {
                    bqVar.o(new mp(bqVar, 0));
                }
                if (!t73.d(bq.f(interruptionMode), bq.f(bqVar.i))) {
                    bqVar.o(new wo(bqVar, 1));
                }
                return Unit.INSTANCE;
            case 3:
                Object obj4 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj4.getClass();
                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                bqVar.g = zBooleanValue;
                if (!zBooleanValue) {
                    bqVar.o(new mp(bqVar, 1));
                }
                return Unit.INSTANCE;
            case 4:
                cd5 cd5Var3 = (cd5) obj2;
                ((Object[]) obj).getClass();
                cd5Var3.getClass();
                p25.e(bqVar.getAppContext().g(), cd5Var3, "android.permission.RECORD_AUDIO");
                return Unit.INSTANCE;
            case 5:
                Object obj5 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj5.getClass();
                bq.a(bqVar);
                ((AudioRecorder) obj5).L0();
                return Unit.INSTANCE;
            default:
                Object obj6 = (cd5) obj2;
                ((Object[]) obj).getClass();
                obj6.getClass();
                AudioRecorder audioRecorder = (AudioRecorder) obj6;
                AudioManager audioManager = bqVar.a;
                if (audioManager != null) {
                    audioRecorder.F0(audioManager);
                    return Unit.INSTANCE;
                }
                t73.J("audioManager");
                throw null;
        }
    }
}
