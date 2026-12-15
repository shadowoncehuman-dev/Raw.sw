package defpackage;

import android.net.Uri;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.AudioMode;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioSource;
import expo.modules.audio.InterruptionMode;
import expo.modules.audio.LoopMode;
import expo.modules.audio.Metadata;
import expo.modules.audio.a;
import expo.modules.audio.b;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bp implements Function1 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ bp(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    public final Object invoke(Object obj) {
        String path;
        int iV0;
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                if (!((Boolean) obj).booleanValue()) {
                    bqVar.m();
                }
                return Unit.INSTANCE;
            case 1:
                AudioSource audioSource = (AudioSource) obj;
                audioSource.getClass();
                String uri = audioSource.getUri();
                if (uri == null) {
                    return null;
                }
                Uri uri2 = Uri.parse(uri);
                if (!bq.k(uri2)) {
                    return y54.b(uri2);
                }
                if (uri2.getScheme() != null && (path = uri2.getPath()) != null && (iV0 = m17.v0((uri = m17.I0(path, "/")), 0, 6, ".")) != -1) {
                    uri = uri.substring(0, iV0);
                }
                return y54.b(bqVar.i(uri));
            case 2:
                if (!((Boolean) obj).booleanValue()) {
                    bqVar.m();
                }
                return Unit.INSTANCE;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                p25.e(bqVar.getAppContext().g(), (cd5) objArr[0], new String[]{"android.permission.POST_NOTIFICATIONS"});
                return Unit.INSTANCE;
            case 4:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                p25.b(bqVar.getAppContext().g(), (cd5) objArr2[0], new String[]{"android.permission.RECORD_AUDIO"});
                return Unit.INSTANCE;
            case 5:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                AudioMode audioMode = (AudioMode) objArr3[0];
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
            case 6:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                boolean zBooleanValue = ((Boolean) objArr4[0]).booleanValue();
                bqVar.g = zBooleanValue;
                if (!zBooleanValue) {
                    bqVar.o(new mp(bqVar, 1));
                }
                return Unit.INSTANCE;
            case 7:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                p25.e(bqVar.getAppContext().g(), (cd5) objArr5[0], new String[]{"android.permission.RECORD_AUDIO"});
                return Unit.INSTANCE;
            case 8:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                Object obj2 = objArr6[0];
                Object obj3 = objArr6[1];
                LoopMode loopMode = (LoopMode) objArr6[2];
                double dDoubleValue = ((Number) obj3).doubleValue();
                bq bqVar2 = this.y;
                return (AudioPlaylist) bqVar2.o(new ip(bqVar2, (List) obj2, dDoubleValue, loopMode));
            case 9:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                bqVar.o(new kp(((Number) objArr7[1]).intValue(), 0, (AudioPlaylist) objArr7[0]));
                return Unit.INSTANCE;
            case 10:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                bqVar.o(new t4((AudioPlaylist) objArr8[0], (AudioSource) objArr8[1], 4, false));
                return Unit.INSTANCE;
            case 11:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                bqVar.o(new lp((AudioPlaylist) objArr9[0], (AudioSource) objArr9[1], ((Number) objArr9[2]).intValue()));
                return Unit.INSTANCE;
            case 12:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                bqVar.o(new lp((AudioPlaylist) objArr10[0], ((Number) objArr10[1]).intValue(), bqVar, 1));
                return Unit.INSTANCE;
            case 13:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                bqVar.o(new hp((AudioPlaylist) objArr11[0], bqVar, 3));
                return Unit.INSTANCE;
            case 14:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                Object obj4 = objArr12[0];
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj4;
                bqVar.o(new a(audioPlaylist, ((Boolean) objArr12[1]).booleanValue(), (Metadata) objArr12[2], (AudioLockScreenOptions) objArr12[3], 1));
                return Unit.INSTANCE;
            case 15:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                bqVar.o(new hp(bqVar, (AudioPlaylist) objArr13[0], 1));
                return Unit.INSTANCE;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                bqVar.o(new b((AudioPlaylist) objArr14[0], (Metadata) objArr14[1], 1));
                return Unit.INSTANCE;
            case 17:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                bqVar.o(new jp((AudioPlaylist) objArr15[0], 9));
                return Unit.INSTANCE;
            case 18:
                Object[] objArr16 = (Object[]) obj;
                objArr16.getClass();
                bqVar.o(new hp((AudioPlaylist) objArr16[0], bqVar, 4));
                return Unit.INSTANCE;
            case 19:
                Object[] objArr17 = (Object[]) obj;
                objArr17.getClass();
                bqVar.o(new hp((AudioPlaylist) objArr17[0], bqVar, 2));
                return Unit.INSTANCE;
            case 20:
                Object[] objArr18 = (Object[]) obj;
                objArr18.getClass();
                bqVar.o(new jp((AudioPlaylist) objArr18[0], 6));
                return Unit.INSTANCE;
            case 21:
                Object[] objArr19 = (Object[]) obj;
                objArr19.getClass();
                bqVar.o(new jp((AudioPlaylist) objArr19[0], 7));
                return Unit.INSTANCE;
            case 22:
                Object[] objArr20 = (Object[]) obj;
                objArr20.getClass();
                return Double.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr20[0], 2))).doubleValue());
            case 23:
                Object[] objArr21 = (Object[]) obj;
                objArr21.getClass();
                return Float.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr21[0], 3))).floatValue());
            case 24:
                Object[] objArr22 = (Object[]) obj;
                objArr22.getClass();
                return Float.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr22[0], 4))).floatValue());
            case 25:
                Object[] objArr23 = (Object[]) obj;
                objArr23.getClass();
                return (Map) bqVar.o(new jp((AudioPlaylist) objArr23[0], 5));
            case 26:
                Object[] objArr24 = (Object[]) obj;
                objArr24.getClass();
                return Integer.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr24[0], 8))).intValue());
            case 27:
                Object[] objArr25 = (Object[]) obj;
                objArr25.getClass();
                return Integer.valueOf(((Number) bqVar.o(new jp((AudioPlaylist) objArr25[0], 10))).intValue());
            case 28:
                Object[] objArr26 = (Object[]) obj;
                objArr26.getClass();
                Boolean bool = (Boolean) bqVar.o(new jp((AudioPlaylist) objArr26[0], 11));
                bool.getClass();
                return bool;
            default:
                Object[] objArr27 = (Object[]) obj;
                objArr27.getClass();
                Boolean bool2 = (Boolean) bqVar.o(new jp((AudioPlaylist) objArr27[0], 12));
                bool2.getClass();
                return bool2;
        }
    }
}
