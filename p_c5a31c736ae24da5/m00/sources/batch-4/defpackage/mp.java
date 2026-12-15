package defpackage;

import android.content.IntentFilter;
import android.media.AudioManager;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.BaseAudioPlayer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class mp implements pj2 {
    public final /* synthetic */ int x;
    public final /* synthetic */ bq y;

    public /* synthetic */ mp(bq bqVar, int i) {
        this.x = i;
        this.y = bqVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:36:0x00b7 */
    public final Object invoke() {
        int i = this.x;
        bq bqVar = this.y;
        switch (i) {
            case 0:
                on1 on1Var = new on1(bqVar.g());
                while (on1Var.hasNext()) {
                    BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) ((r45) on1Var.next());
                    if (baseAudioPlayer.G0()) {
                        baseAudioPlayer.L0();
                    }
                }
                return Unit.INSTANCE;
            case 1:
                bqVar.q.clear();
                bqVar.l();
                on1 on1Var2 = new on1(bqVar.g());
                while (on1Var2.hasNext()) {
                    r45 r45Var = (r45) on1Var2.next();
                    ((BaseAudioPlayer) r45Var).E = false;
                    BaseAudioPlayer baseAudioPlayer2 = (BaseAudioPlayer) r45Var;
                    if (baseAudioPlayer2.G0()) {
                        baseAudioPlayer2.L0();
                    }
                }
                return Unit.INSTANCE;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                if (!bqVar.f) {
                    if (bqVar.q.isEmpty()) {
                        bqVar.l();
                    }
                    on1 on1Var3 = new on1(bqVar.g());
                    while (on1Var3.hasNext()) {
                        BaseAudioPlayer baseAudioPlayer3 = (BaseAudioPlayer) ((r45) on1Var3.next());
                        if (baseAudioPlayer3.G0()) {
                            baseAudioPlayer3.E = true;
                            baseAudioPlayer3.L0();
                        }
                    }
                }
                if (!bqVar.j) {
                    Collection<AudioRecorder> collectionValues = bqVar.d.values();
                    collectionValues.getClass();
                    for (AudioRecorder audioRecorder : collectionValues) {
                        if (audioRecorder.I) {
                            audioRecorder.G0();
                            audioRecorder.K = true;
                        }
                    }
                }
                return Unit.INSTANCE;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                if (bqVar.f) {
                    if (!bqVar.j) {
                        Collection<AudioRecorder> collectionValues2 = bqVar.d.values();
                        collectionValues2.getClass();
                        for (AudioRecorder audioRecorder2 : collectionValues2) {
                            if (!audioRecorder2.K && audioRecorder2.J) {
                                audioRecorder2.I0();
                            }
                        }
                    }
                } else if (bqVar.p()) {
                    List listW = ij6.W(new a92(bqVar.g(), true, qc.z));
                    if (!listW.isEmpty()) {
                        int iOrdinal = bqVar.n().ordinal();
                        if (iOrdinal == 0) {
                            bq.d(bqVar, listW);
                        } else if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                                if (iOrdinal != 3) {
                                    c82.b();
                                    return null;
                                }
                                bq.d(bqVar, listW);
                            } else {
                                Iterator it = listW.iterator();
                                while (it.hasNext()) {
                                    ((BaseAudioPlayer) ((r45) it.next())).E = false;
                                }
                            }
                        }
                    }
                    if (!bqVar.j) {
                        Collection<AudioRecorder> collectionValues3 = bqVar.d.values();
                        collectionValues3.getClass();
                        while (r7.hasNext()) {
                            if (!audioRecorder2.K) {
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                ReactApplicationContext reactApplicationContextF = bqVar.getAppContext().b.f();
                Object systemService = reactApplicationContextF != null ? reactApplicationContextF.getSystemService("audio") : null;
                systemService.getClass();
                bqVar.a = (AudioManager) systemService;
                bqVar.h().registerReceiver(bqVar.l, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                return Unit.INSTANCE;
            default:
                bqVar.h().unregisterReceiver(bqVar.l);
                ra1 ra1Var = xj1.a;
                qj8.q(qo2.x, n04.a, null, new ap(0, bqVar, null), 2);
                return Unit.INSTANCE;
        }
    }
}
