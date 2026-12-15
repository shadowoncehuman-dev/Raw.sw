package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.audio.AudioLockScreenOptions;
import expo.modules.audio.AudioMode;
import expo.modules.audio.AudioPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioSource;
import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamFileRecordingOptions;
import expo.modules.audio.AudioStreamOptions;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.audio.InterruptionMode;
import expo.modules.audio.LoopMode;
import expo.modules.audio.RecordOptions;
import expo.modules.audio.RecordingOptions;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lbq;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "xo", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class bq extends hf4 {
    public static final /* synthetic */ int s = 0;
    public AudioManager a;
    public boolean f;
    public boolean h;
    public InterruptionMode i;
    public boolean j;
    public AudioFocusRequest m;
    public boolean n;
    public Integer o;
    public boolean p;
    public final yv4 b = new yv4();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public final ConcurrentHashMap d = new ConcurrentHashMap();
    public final ConcurrentHashMap e = new ConcurrentHashMap();
    public boolean g = true;
    public boolean k = true;
    public final mf l = new mf(new wo(this, 0), false, 5);
    public final LinkedHashSet q = new LinkedHashSet();
    public final ho r = new ho(1, this);

    public static final void a(bq bqVar) throws mq {
        if (lq7.n(bqVar.getAppContext().i().getApplicationContext(), "android.permission.RECORD_AUDIO") != 0) {
            throw new mq("RECORD_AUDIO permission has not been granted", null);
        }
    }

    public static final b94 b(bq bqVar, AudioSource audioSource) {
        String uri;
        y54 y54VarB;
        t21 s58Var;
        int iHashCode;
        y84 uc5Var;
        String strI0;
        String path;
        if (audioSource != null && (uri = audioSource.getUri()) != null) {
            Uri uri2 = Uri.parse(uri);
            if (k(uri2)) {
                if (uri2.getScheme() == null || (path = uri2.getPath()) == null) {
                    strI0 = uri;
                } else {
                    strI0 = m17.I0(path, "/");
                    int iV0 = m17.v0(strI0, 0, 6, ".");
                    if (iV0 != -1) {
                        strI0 = strI0.substring(0, iV0);
                    }
                }
                y54VarB = y54.b(bqVar.i(strI0));
            } else {
                y54VarB = y54.b(uri2);
            }
            byte[] bArr = (byte[]) rq.a.get(uri);
            if (bArr != null) {
                s58Var = new r21(bArr);
            } else {
                String scheme = uri2.getScheme();
                if (scheme == null || ((iHashCode = scheme.hashCode()) == 3213448 ? !scheme.equals("http") : !(iHashCode == 99617003 && scheme.equals("https")))) {
                    s58Var = new s58(bqVar.h(), 10);
                } else {
                    Map headers = audioSource.getHeaders();
                    aw4 aw4Var = new aw4(bqVar.b);
                    if (headers != null) {
                        aw4Var.k(headers);
                    }
                    s58Var = aw4Var;
                }
            }
            u54 u54Var = y54VarB.b;
            Uri uri3 = u54Var != null ? u54Var.a : null;
            Integer numValueOf = uri3 != null ? Integer.valueOf(sq7.H(uri3)) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                uc5Var = new SsMediaSource.Factory(s58Var);
            } else if (numValueOf != null && numValueOf.intValue() == 0) {
                uc5Var = new DashMediaSource.Factory(s58Var);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                uc5Var = new HlsMediaSource.Factory(s58Var);
            } else if (numValueOf == null || numValueOf.intValue() != 4) {
                p70.r(numValueOf, "Unsupported type: ");
            } else {
                uc5Var = new uc5(s58Var, new r81());
            }
            b94 b94VarD = uc5Var.d(y54VarB);
            b94VarD.getClass();
            return b94VarD;
        }
        return null;
    }

    public static final void c(bq bqVar, r45 r45Var) {
        xo xoVarN;
        if (!bqVar.g) {
            Log.e("bq", "Audio has been disabled. Re-enable to start playing");
            return;
        }
        if (bqVar.p() && (xoVarN = bqVar.n()) != xo.z) {
            AudioPlayer audioPlayer = r45Var instanceof AudioPlayer ? (AudioPlayer) r45Var : null;
            if (audioPlayer != null && audioPlayer.R) {
                bqVar.q.add(((BaseAudioPlayer) audioPlayer).D);
            }
            if (xoVarN == xo.y) {
                ((BaseAudioPlayer) r45Var).E = true;
            } else {
                ((wx1) ((ExoPlayer) ((SharedRef) ((BaseAudioPlayer) r45Var)).z)).S(true);
            }
        }
    }

    public static final void d(bq bqVar, List list) {
        boolean z = bqVar.g && bqVar.p();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r45 r45Var = (r45) it.next();
            r45.p(r45Var, Float.valueOf(((BaseAudioPlayer) r45Var).G));
            BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) r45Var;
            baseAudioPlayer.E = false;
            if (z) {
                ((wx1) ((ExoPlayer) ((SharedRef) baseAudioPlayer).z)).S(true);
            }
        }
    }

    public static final void e(bq bqVar, boolean z) {
        AudioManager audioManager = bqVar.a;
        if (audioManager == null) {
            t73.J("audioManager");
            throw null;
        }
        audioManager.setMode(z ? 3 : 0);
        AudioManager audioManager2 = bqVar.a;
        if (audioManager2 != null) {
            audioManager2.setSpeakerphoneOn(!z);
        } else {
            t73.J("audioManager");
            throw null;
        }
    }

    public static Integer f(InterruptionMode interruptionMode) {
        if ((interruptionMode == null ? -1 : yo.a[interruptionMode.ordinal()]) == -1) {
            return 2;
        }
        return interruptionMode.toAudioFocusGain();
    }

    public static boolean j(r45 r45Var) {
        if (!((wx1) ((ExoPlayer) ((SharedRef) ((BaseAudioPlayer) r45Var)).z)).m()) {
            return false;
        }
        wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) ((BaseAudioPlayer) r45Var)).z);
        wx1Var.z1();
        if (wx1Var.t0.f == null) {
            return wx1Var.b0() == 2 || wx1Var.b0() == 3;
        }
        return false;
    }

    public static boolean k(Uri uri) {
        String path;
        return uri.getScheme() == null || (t73.d(uri.getScheme(), "file") && (path = uri.getPath()) != null && u17.h0(path, "/android_res/raw/", false));
    }

    /* JADX WARN: Code duplicated, block: B:1000:0x1b1b */
    /* JADX WARN: Code duplicated, block: B:1004:0x1b79 */
    /* JADX WARN: Code duplicated, block: B:1005:0x1b7a */
    /* JADX WARN: Code duplicated, block: B:1007:0x1b80 */
    /* JADX WARN: Code duplicated, block: B:1012:0x1bdb */
    /* JADX WARN: Code duplicated, block: B:1019:0x1bf9 */
    /* JADX WARN: Code duplicated, block: B:1022:0x1bfe */
    /* JADX WARN: Code duplicated, block: B:1023:0x1bff */
    /* JADX WARN: Code duplicated, block: B:1034:0x1c48 */
    /* JADX WARN: Code duplicated, block: B:1037:0x1c4d */
    /* JADX WARN: Code duplicated, block: B:1038:0x1c4e */
    /* JADX WARN: Code duplicated, block: B:1042:0x1c8d */
    /* JADX WARN: Code duplicated, block: B:1043:0x1c8f */
    /* JADX WARN: Code duplicated, block: B:1050:0x1cad */
    /* JADX WARN: Code duplicated, block: B:1053:0x1cb2 */
    /* JADX WARN: Code duplicated, block: B:1054:0x1cb3 */
    /* JADX WARN: Code duplicated, block: B:1070:0x1cff */
    /* JADX WARN: Code duplicated, block: B:1073:0x1d04 */
    /* JADX WARN: Code duplicated, block: B:1074:0x1d05 */
    /* JADX WARN: Code duplicated, block: B:1078:0x1d23 */
    /* JADX WARN: Code duplicated, block: B:1079:0x1d24 */
    /* JADX WARN: Code duplicated, block: B:1081:0x1d2a */
    /* JADX WARN: Code duplicated, block: B:1085:0x1d6d */
    /* JADX WARN: Code duplicated, block: B:1086:0x1d6f */
    /* JADX WARN: Code duplicated, block: B:1093:0x1d8d */
    /* JADX WARN: Code duplicated, block: B:1096:0x1d92 */
    /* JADX WARN: Code duplicated, block: B:1097:0x1d93 */
    /* JADX WARN: Code duplicated, block: B:1108:0x1dd4 */
    /* JADX WARN: Code duplicated, block: B:1111:0x1dd9 */
    /* JADX WARN: Code duplicated, block: B:1112:0x1dda */
    /* JADX WARN: Code duplicated, block: B:1116:0x1df8 */
    /* JADX WARN: Code duplicated, block: B:1117:0x1df9 */
    /* JADX WARN: Code duplicated, block: B:1119:0x1dff */
    /* JADX WARN: Code duplicated, block: B:1124:0x1e41 */
    /* JADX WARN: Code duplicated, block: B:1131:0x1e5f */
    /* JADX WARN: Code duplicated, block: B:1134:0x1e64 */
    /* JADX WARN: Code duplicated, block: B:1135:0x1e65 */
    /* JADX WARN: Code duplicated, block: B:1139:0x1e83 */
    /* JADX WARN: Code duplicated, block: B:1140:0x1e84 */
    /* JADX WARN: Code duplicated, block: B:1142:0x1e8a */
    /* JADX WARN: Code duplicated, block: B:1147:0x1eba */
    /* JADX WARN: Code duplicated, block: B:1149:0x1ed4 */
    /* JADX WARN: Code duplicated, block: B:1152:0x1ef2 */
    /* JADX WARN: Code duplicated, block: B:1159:0x1f10 */
    /* JADX WARN: Code duplicated, block: B:1162:0x1f15 */
    /* JADX WARN: Code duplicated, block: B:1163:0x1f16 */
    /* JADX WARN: Code duplicated, block: B:1167:0x1f35 */
    /* JADX WARN: Code duplicated, block: B:1168:0x1f41 */
    /* JADX WARN: Code duplicated, block: B:1170:0x1f49 */
    /* JADX WARN: Code duplicated, block: B:1171:0x1f59 */
    /* JADX WARN: Code duplicated, block: B:1173:0x1f61 */
    /* JADX WARN: Code duplicated, block: B:1174:0x1f6f */
    /* JADX WARN: Code duplicated, block: B:1176:0x1f79 */
    /* JADX WARN: Code duplicated, block: B:1177:0x1f83 */
    /* JADX WARN: Code duplicated, block: B:1179:0x1f8b */
    /* JADX WARN: Code duplicated, block: B:1181:0x1f93 */
    /* JADX WARN: Code duplicated, block: B:1185:0x1fc1 */
    /* JADX WARN: Code duplicated, block: B:1192:0x1fdf */
    /* JADX WARN: Code duplicated, block: B:1195:0x1fe4 */
    /* JADX WARN: Code duplicated, block: B:1196:0x1fe5 */
    /* JADX WARN: Code duplicated, block: B:1200:0x2002 */
    /* JADX WARN: Code duplicated, block: B:1201:0x2003 */
    /* JADX WARN: Code duplicated, block: B:1203:0x2009 */
    /* JADX WARN: Code duplicated, block: B:1207:0x2036 */
    /* JADX WARN: Code duplicated, block: B:1208:0x2046 */
    /* JADX WARN: Code duplicated, block: B:1211:0x2064 */
    /* JADX WARN: Code duplicated, block: B:1218:0x2082 */
    /* JADX WARN: Code duplicated, block: B:1221:0x2087 */
    /* JADX WARN: Code duplicated, block: B:1222:0x2088 */
    /* JADX WARN: Code duplicated, block: B:1226:0x20a7 */
    /* JADX WARN: Code duplicated, block: B:1228:0x20af */
    /* JADX WARN: Code duplicated, block: B:1230:0x20b5 */
    /* JADX WARN: Code duplicated, block: B:1231:0x20bc */
    /* JADX WARN: Code duplicated, block: B:1233:0x20c2 */
    /* JADX WARN: Code duplicated, block: B:1234:0x20c9 */
    /* JADX WARN: Code duplicated, block: B:1236:0x20cf */
    /* JADX WARN: Code duplicated, block: B:1237:0x20d6 */
    /* JADX WARN: Code duplicated, block: B:1239:0x20dc */
    /* JADX WARN: Code duplicated, block: B:1240:0x20e3 */
    /* JADX WARN: Code duplicated, block: B:1244:0x2111 */
    /* JADX WARN: Code duplicated, block: B:1251:0x212f */
    /* JADX WARN: Code duplicated, block: B:1254:0x2134 */
    /* JADX WARN: Code duplicated, block: B:1255:0x2135 */
    /* JADX WARN: Code duplicated, block: B:1259:0x2155 */
    /* JADX WARN: Code duplicated, block: B:1260:0x2156 */
    /* JADX WARN: Code duplicated, block: B:1262:0x215c */
    /* JADX WARN: Code duplicated, block: B:1266:0x21a0 */
    /* JADX WARN: Code duplicated, block: B:1267:0x21a2 */
    /* JADX WARN: Code duplicated, block: B:1274:0x21c0 */
    /* JADX WARN: Code duplicated, block: B:1277:0x21c5 */
    /* JADX WARN: Code duplicated, block: B:1278:0x21c6 */
    /* JADX WARN: Code duplicated, block: B:1289:0x2207 */
    /* JADX WARN: Code duplicated, block: B:1292:0x220c */
    /* JADX WARN: Code duplicated, block: B:1293:0x220d */
    /* JADX WARN: Code duplicated, block: B:1297:0x222a */
    /* JADX WARN: Code duplicated, block: B:1298:0x222b */
    /* JADX WARN: Code duplicated, block: B:1300:0x2231 */
    /* JADX WARN: Code duplicated, block: B:1304:0x2275 */
    /* JADX WARN: Code duplicated, block: B:1305:0x2277 */
    /* JADX WARN: Code duplicated, block: B:1312:0x2295 */
    /* JADX WARN: Code duplicated, block: B:1315:0x229a */
    /* JADX WARN: Code duplicated, block: B:1316:0x229b */
    /* JADX WARN: Code duplicated, block: B:1327:0x22dc */
    /* JADX WARN: Code duplicated, block: B:1330:0x22e1 */
    /* JADX WARN: Code duplicated, block: B:1331:0x22e2 */
    /* JADX WARN: Code duplicated, block: B:1335:0x2300 */
    /* JADX WARN: Code duplicated, block: B:1336:0x2301 */
    /* JADX WARN: Code duplicated, block: B:1338:0x2307 */
    /* JADX WARN: Code duplicated, block: B:1342:0x2340 */
    /* JADX WARN: Code duplicated, block: B:1344:0x2365 */
    /* JADX WARN: Code duplicated, block: B:1345:0x236a */
    /* JADX WARN: Code duplicated, block: B:1352:0x238a */
    /* JADX WARN: Code duplicated, block: B:1355:0x238f */
    /* JADX WARN: Code duplicated, block: B:1356:0x2390 */
    /* JADX WARN: Code duplicated, block: B:1372:0x23ee */
    /* JADX WARN: Code duplicated, block: B:1375:0x23f3 */
    /* JADX WARN: Code duplicated, block: B:1376:0x23f4 */
    /* JADX WARN: Code duplicated, block: B:1380:0x2413 */
    /* JADX WARN: Code duplicated, block: B:1381:0x2414 */
    /* JADX WARN: Code duplicated, block: B:1383:0x241a */
    /* JADX WARN: Code duplicated, block: B:1387:0x246a */
    /* JADX WARN: Code duplicated, block: B:1388:0x246d */
    /* JADX WARN: Code duplicated, block: B:1390:0x2473 */
    /* JADX WARN: Code duplicated, block: B:1391:0x247d */
    /* JADX WARN: Code duplicated, block: B:1395:0x24d9 */
    /* JADX WARN: Code duplicated, block: B:1396:0x24dc */
    /* JADX WARN: Code duplicated, block: B:1398:0x24e2 */
    /* JADX WARN: Code duplicated, block: B:1400:0x24ec */
    /* JADX WARN: Code duplicated, block: B:1404:0x2545 */
    /* JADX WARN: Code duplicated, block: B:1405:0x2546 */
    /* JADX WARN: Code duplicated, block: B:1407:0x254c */
    /* JADX WARN: Code duplicated, block: B:1411:0x25a7 */
    /* JADX WARN: Code duplicated, block: B:1412:0x25a8 */
    /* JADX WARN: Code duplicated, block: B:1414:0x25ae */
    /* JADX WARN: Code duplicated, block: B:1419:0x2607 */
    /* JADX WARN: Code duplicated, block: B:1426:0x2625 */
    /* JADX WARN: Code duplicated, block: B:1429:0x262a */
    /* JADX WARN: Code duplicated, block: B:1430:0x262b */
    /* JADX WARN: Code duplicated, block: B:1435:0x266b */
    /* JADX WARN: Code duplicated, block: B:1442:0x2689 */
    /* JADX WARN: Code duplicated, block: B:1445:0x268e */
    /* JADX WARN: Code duplicated, block: B:1446:0x268f */
    /* JADX WARN: Code duplicated, block: B:1450:0x26ad */
    /* JADX WARN: Code duplicated, block: B:1451:0x26ae */
    /* JADX WARN: Code duplicated, block: B:1453:0x26b4 */
    /* JADX WARN: Code duplicated, block: B:1457:0x2700 */
    /* JADX WARN: Code duplicated, block: B:1458:0x2702 */
    /* JADX WARN: Code duplicated, block: B:1465:0x2720 */
    /* JADX WARN: Code duplicated, block: B:1468:0x2725 */
    /* JADX WARN: Code duplicated, block: B:1469:0x2726 */
    /* JADX WARN: Code duplicated, block: B:1487:0x2774 */
    /* JADX WARN: Code duplicated, block: B:1490:0x2779 */
    /* JADX WARN: Code duplicated, block: B:1491:0x277a */
    /* JADX WARN: Code duplicated, block: B:1496:0x27c2 */
    /* JADX WARN: Code duplicated, block: B:1503:0x27e0 */
    /* JADX WARN: Code duplicated, block: B:1506:0x27e5 */
    /* JADX WARN: Code duplicated, block: B:1507:0x27e6 */
    /* JADX WARN: Code duplicated, block: B:1511:0x281b */
    /* JADX WARN: Code duplicated, block: B:1513:0x2840 */
    /* JADX WARN: Code duplicated, block: B:1514:0x2845 */
    /* JADX WARN: Code duplicated, block: B:1521:0x2865 */
    /* JADX WARN: Code duplicated, block: B:1524:0x286a */
    /* JADX WARN: Code duplicated, block: B:1525:0x286b */
    /* JADX WARN: Code duplicated, block: B:1529:0x28a3 */
    /* JADX WARN: Code duplicated, block: B:1541:0x28d9 */
    /* JADX WARN: Code duplicated, block: B:1544:0x28de */
    /* JADX WARN: Code duplicated, block: B:1545:0x28df */
    /* JADX WARN: Code duplicated, block: B:1549:0x290f */
    /* JADX WARN: Code duplicated, block: B:1556:0x292b */
    /* JADX WARN: Code duplicated, block: B:1559:0x2930 */
    /* JADX WARN: Code duplicated, block: B:1560:0x2931 */
    /* JADX WARN: Code duplicated, block: B:1564:0x2957 */
    /* JADX WARN: Code duplicated, block: B:1565:0x295c */
    /* JADX WARN: Code duplicated, block: B:1572:0x297e */
    /* JADX WARN: Code duplicated, block: B:1575:0x2983 */
    /* JADX WARN: Code duplicated, block: B:1576:0x2984 */
    /* JADX WARN: Code duplicated, block: B:1580:0x29a2 */
    /* JADX WARN: Code duplicated, block: B:1581:0x29a3 */
    /* JADX WARN: Code duplicated, block: B:1583:0x29a9 */
    /* JADX WARN: Code duplicated, block: B:1587:0x29f6 */
    /* JADX WARN: Code duplicated, block: B:1588:0x29f7 */
    /* JADX WARN: Code duplicated, block: B:1590:0x29fd */
    /* JADX WARN: Code duplicated, block: B:1594:0x2a57 */
    /* JADX WARN: Code duplicated, block: B:1595:0x2a58 */
    /* JADX WARN: Code duplicated, block: B:1597:0x2a5e */
    /* JADX WARN: Code duplicated, block: B:1601:0x2ab8 */
    /* JADX WARN: Code duplicated, block: B:1602:0x2ab9 */
    /* JADX WARN: Code duplicated, block: B:1604:0x2abf */
    /* JADX WARN: Code duplicated, block: B:1608:0x2b19 */
    /* JADX WARN: Code duplicated, block: B:1609:0x2b1a */
    /* JADX WARN: Code duplicated, block: B:1611:0x2b20 */
    /* JADX WARN: Code duplicated, block: B:1615:0x2b7c */
    /* JADX WARN: Code duplicated, block: B:1616:0x2b7d */
    /* JADX WARN: Code duplicated, block: B:1618:0x2b83 */
    /* JADX WARN: Code duplicated, block: B:1622:0x2bdd */
    /* JADX WARN: Code duplicated, block: B:1623:0x2bde */
    /* JADX WARN: Code duplicated, block: B:1625:0x2be4 */
    /* JADX WARN: Code duplicated, block: B:1636:0x2c51 */
    /* JADX WARN: Code duplicated, block: B:1639:0x2c56 */
    /* JADX WARN: Code duplicated, block: B:1640:0x2c57 */
    /* JADX WARN: Code duplicated, block: B:1644:0x2c76 */
    /* JADX WARN: Code duplicated, block: B:1645:0x2c77 */
    /* JADX WARN: Code duplicated, block: B:1647:0x2c7d */
    /* JADX WARN: Code duplicated, block: B:1651:0x2cd4 */
    /* JADX WARN: Code duplicated, block: B:1652:0x2cd5 */
    /* JADX WARN: Code duplicated, block: B:1654:0x2cdb */
    /* JADX WARN: Code duplicated, block: B:1658:0x2d37 */
    /* JADX WARN: Code duplicated, block: B:1659:0x2d38 */
    /* JADX WARN: Code duplicated, block: B:1661:0x2d3e */
    /* JADX WARN: Code duplicated, block: B:1665:0x2d99 */
    /* JADX WARN: Code duplicated, block: B:1666:0x2d9a */
    /* JADX WARN: Code duplicated, block: B:1668:0x2da0 */
    /* JADX WARN: Code duplicated, block: B:1672:0x2dfb */
    /* JADX WARN: Code duplicated, block: B:1673:0x2dfc */
    /* JADX WARN: Code duplicated, block: B:1675:0x2e02 */
    /* JADX WARN: Code duplicated, block: B:1679:0x2e5e */
    /* JADX WARN: Code duplicated, block: B:1680:0x2e5f */
    /* JADX WARN: Code duplicated, block: B:1682:0x2e65 */
    /* JADX WARN: Code duplicated, block: B:1693:0x2ed4 */
    /* JADX WARN: Code duplicated, block: B:1696:0x2ed9 */
    /* JADX WARN: Code duplicated, block: B:1697:0x2eda */
    /* JADX WARN: Code duplicated, block: B:1701:0x2ef9 */
    /* JADX WARN: Code duplicated, block: B:1702:0x2efa */
    /* JADX WARN: Code duplicated, block: B:1704:0x2f00 */
    /* JADX WARN: Code duplicated, block: B:1708:0x2f55 */
    /* JADX WARN: Code duplicated, block: B:1709:0x2f56 */
    /* JADX WARN: Code duplicated, block: B:1711:0x2f5c */
    /* JADX WARN: Code duplicated, block: B:1722:0x2fc9 */
    /* JADX WARN: Code duplicated, block: B:1725:0x2fce */
    /* JADX WARN: Code duplicated, block: B:1726:0x2fcf */
    /* JADX WARN: Code duplicated, block: B:1730:0x2fee */
    /* JADX WARN: Code duplicated, block: B:1731:0x2fef */
    /* JADX WARN: Code duplicated, block: B:1733:0x2ff5 */
    /* JADX WARN: Code duplicated, block: B:1737:0x3049 */
    /* JADX WARN: Code duplicated, block: B:1738:0x304a */
    /* JADX WARN: Code duplicated, block: B:1740:0x3050 */
    /* JADX WARN: Code duplicated, block: B:1745:0x30a3 */
    /* JADX WARN: Code duplicated, block: B:1752:0x30c1 */
    /* JADX WARN: Code duplicated, block: B:1755:0x30c6 */
    /* JADX WARN: Code duplicated, block: B:1756:0x30c7 */
    /* JADX WARN: Code duplicated, block: B:1760:0x30e6 */
    /* JADX WARN: Code duplicated, block: B:1761:0x30e7 */
    /* JADX WARN: Code duplicated, block: B:1763:0x30ed */
    /* JADX WARN: Code duplicated, block: B:1767:0x3143 */
    /* JADX WARN: Code duplicated, block: B:1768:0x3144 */
    /* JADX WARN: Code duplicated, block: B:1770:0x314a */
    /* JADX WARN: Code duplicated, block: B:1775:0x319a */
    /* JADX WARN: Code duplicated, block: B:1782:0x31b8 */
    /* JADX WARN: Code duplicated, block: B:1785:0x31bd */
    /* JADX WARN: Code duplicated, block: B:1786:0x31be */
    /* JADX WARN: Code duplicated, block: B:1790:0x31dc */
    /* JADX WARN: Code duplicated, block: B:1791:0x31dd */
    /* JADX WARN: Code duplicated, block: B:1793:0x31e3 */
    /* JADX WARN: Code duplicated, block: B:1798:0x3226 */
    /* JADX WARN: Code duplicated, block: B:1805:0x3244 */
    /* JADX WARN: Code duplicated, block: B:1808:0x3249 */
    /* JADX WARN: Code duplicated, block: B:1809:0x324a */
    /* JADX WARN: Code duplicated, block: B:1813:0x3268 */
    /* JADX WARN: Code duplicated, block: B:1814:0x3269 */
    /* JADX WARN: Code duplicated, block: B:1816:0x326f */
    /* JADX WARN: Code duplicated, block: B:1821:0x32b6 */
    /* JADX WARN: Code duplicated, block: B:1828:0x32d4 */
    /* JADX WARN: Code duplicated, block: B:1831:0x32d9 */
    /* JADX WARN: Code duplicated, block: B:1832:0x32da */
    /* JADX WARN: Code duplicated, block: B:1836:0x32f8 */
    /* JADX WARN: Code duplicated, block: B:1837:0x32f9 */
    /* JADX WARN: Code duplicated, block: B:1839:0x32ff */
    /* JADX WARN: Code duplicated, block: B:1844:0x3344 */
    /* JADX WARN: Code duplicated, block: B:1851:0x3362 */
    /* JADX WARN: Code duplicated, block: B:1854:0x3367 */
    /* JADX WARN: Code duplicated, block: B:1855:0x3368 */
    /* JADX WARN: Code duplicated, block: B:1859:0x3386 */
    /* JADX WARN: Code duplicated, block: B:1860:0x3387 */
    /* JADX WARN: Code duplicated, block: B:1862:0x338d */
    /* JADX WARN: Code duplicated, block: B:1866:0x33d1 */
    /* JADX WARN: Code duplicated, block: B:1867:0x33d3 */
    /* JADX WARN: Code duplicated, block: B:1874:0x33f1 */
    /* JADX WARN: Code duplicated, block: B:1877:0x33f6 */
    /* JADX WARN: Code duplicated, block: B:1878:0x33f7 */
    /* JADX WARN: Code duplicated, block: B:1889:0x3438 */
    /* JADX WARN: Code duplicated, block: B:1892:0x343d */
    /* JADX WARN: Code duplicated, block: B:1893:0x343e */
    /* JADX WARN: Code duplicated, block: B:1897:0x345c */
    /* JADX WARN: Code duplicated, block: B:1898:0x345d */
    /* JADX WARN: Code duplicated, block: B:1900:0x3463 */
    /* JADX WARN: Code duplicated, block: B:1904:0x34a7 */
    /* JADX WARN: Code duplicated, block: B:1905:0x34a9 */
    /* JADX WARN: Code duplicated, block: B:1912:0x34c7 */
    /* JADX WARN: Code duplicated, block: B:1915:0x34cc */
    /* JADX WARN: Code duplicated, block: B:1916:0x34cd */
    /* JADX WARN: Code duplicated, block: B:1927:0x350e */
    /* JADX WARN: Code duplicated, block: B:1930:0x3513 */
    /* JADX WARN: Code duplicated, block: B:1931:0x3514 */
    /* JADX WARN: Code duplicated, block: B:1935:0x3535 */
    /* JADX WARN: Code duplicated, block: B:1936:0x353e */
    /* JADX WARN: Code duplicated, block: B:1938:0x3546 */
    /* JADX WARN: Code duplicated, block: B:1939:0x354d */
    /* JADX WARN: Code duplicated, block: B:1941:0x3555 */
    /* JADX WARN: Code duplicated, block: B:1942:0x355c */
    /* JADX WARN: Code duplicated, block: B:1944:0x3564 */
    /* JADX WARN: Code duplicated, block: B:1945:0x356b */
    /* JADX WARN: Code duplicated, block: B:1947:0x3571 */
    /* JADX WARN: Code duplicated, block: B:1948:0x3578 */
    /* JADX WARN: Code duplicated, block: B:1951:0x35a7 */
    /* JADX WARN: Code duplicated, block: B:1952:0x35a9 */
    /* JADX WARN: Code duplicated, block: B:1959:0x35c7 */
    /* JADX WARN: Code duplicated, block: B:1962:0x35cc */
    /* JADX WARN: Code duplicated, block: B:1963:0x35cd */
    /* JADX WARN: Code duplicated, block: B:1967:0x35f3 */
    /* JADX WARN: Code duplicated, block: B:1979:0x361b */
    /* JADX WARN: Code duplicated, block: B:1982:0x3620 */
    /* JADX WARN: Code duplicated, block: B:1983:0x3621 */
    /* JADX WARN: Code duplicated, block: B:1987:0x363f */
    /* JADX WARN: Code duplicated, block: B:1988:0x3640 */
    /* JADX WARN: Code duplicated, block: B:1990:0x3646 */
    /* JADX WARN: Code duplicated, block: B:1994:0x368a */
    /* JADX WARN: Code duplicated, block: B:1995:0x368c */
    /* JADX WARN: Code duplicated, block: B:2002:0x36aa */
    /* JADX WARN: Code duplicated, block: B:2005:0x36af */
    /* JADX WARN: Code duplicated, block: B:2006:0x36b0 */
    /* JADX WARN: Code duplicated, block: B:200:0x04e5 */
    /* JADX WARN: Code duplicated, block: B:2010:0x36d6 */
    /* JADX WARN: Code duplicated, block: B:2017:0x36f7 */
    /* JADX WARN: Code duplicated, block: B:2020:0x36fc */
    /* JADX WARN: Code duplicated, block: B:2021:0x36fd */
    /* JADX WARN: Code duplicated, block: B:2032:0x373e */
    /* JADX WARN: Code duplicated, block: B:2035:0x3743 */
    /* JADX WARN: Code duplicated, block: B:2036:0x3744 */
    /* JADX WARN: Code duplicated, block: B:203:0x04ea */
    /* JADX WARN: Code duplicated, block: B:2040:0x3762 */
    /* JADX WARN: Code duplicated, block: B:2041:0x3763 */
    /* JADX WARN: Code duplicated, block: B:2043:0x3769 */
    /* JADX WARN: Code duplicated, block: B:2047:0x37ad */
    /* JADX WARN: Code duplicated, block: B:2048:0x37af */
    /* JADX WARN: Code duplicated, block: B:204:0x04eb */
    /* JADX WARN: Code duplicated, block: B:2055:0x37cd */
    /* JADX WARN: Code duplicated, block: B:2058:0x37d2 */
    /* JADX WARN: Code duplicated, block: B:2059:0x37d3 */
    /* JADX WARN: Code duplicated, block: B:2070:0x3814 */
    /* JADX WARN: Code duplicated, block: B:2073:0x3819 */
    /* JADX WARN: Code duplicated, block: B:2074:0x381a */
    /* JADX WARN: Code duplicated, block: B:2078:0x3838 */
    /* JADX WARN: Code duplicated, block: B:2079:0x3839 */
    /* JADX WARN: Code duplicated, block: B:2081:0x383f */
    /* JADX WARN: Code duplicated, block: B:2086:0x3884 */
    /* JADX WARN: Code duplicated, block: B:2093:0x38a2 */
    /* JADX WARN: Code duplicated, block: B:2096:0x38a7 */
    /* JADX WARN: Code duplicated, block: B:2097:0x38a8 */
    /* JADX WARN: Code duplicated, block: B:2101:0x38c6 */
    /* JADX WARN: Code duplicated, block: B:2102:0x38c7 */
    /* JADX WARN: Code duplicated, block: B:2104:0x38cd */
    /* JADX WARN: Code duplicated, block: B:2108:0x3911 */
    /* JADX WARN: Code duplicated, block: B:2109:0x3913 */
    /* JADX WARN: Code duplicated, block: B:2116:0x3931 */
    /* JADX WARN: Code duplicated, block: B:2119:0x3936 */
    /* JADX WARN: Code duplicated, block: B:2120:0x3937 */
    /* JADX WARN: Code duplicated, block: B:2124:0x395d */
    /* JADX WARN: Code duplicated, block: B:2131:0x3979 */
    /* JADX WARN: Code duplicated, block: B:2134:0x397e */
    /* JADX WARN: Code duplicated, block: B:2135:0x397f */
    /* JADX WARN: Code duplicated, block: B:2139:0x39a5 */
    /* JADX WARN: Code duplicated, block: B:2151:0x39ce */
    /* JADX WARN: Code duplicated, block: B:2154:0x39d3 */
    /* JADX WARN: Code duplicated, block: B:2155:0x39d4 */
    /* JADX WARN: Code duplicated, block: B:215:0x052e */
    /* JADX WARN: Code duplicated, block: B:2171:0x3a20 */
    /* JADX WARN: Code duplicated, block: B:2174:0x3a25 */
    /* JADX WARN: Code duplicated, block: B:2175:0x3a26 */
    /* JADX WARN: Code duplicated, block: B:2179:0x3a44 */
    /* JADX WARN: Code duplicated, block: B:2180:0x3a45 */
    /* JADX WARN: Code duplicated, block: B:2182:0x3a4b */
    /* JADX WARN: Code duplicated, block: B:2186:0x3a8f */
    /* JADX WARN: Code duplicated, block: B:2187:0x3a91 */
    /* JADX WARN: Code duplicated, block: B:218:0x0533 */
    /* JADX WARN: Code duplicated, block: B:2194:0x3aaf */
    /* JADX WARN: Code duplicated, block: B:2197:0x3ab4 */
    /* JADX WARN: Code duplicated, block: B:2198:0x3ab5 */
    /* JADX WARN: Code duplicated, block: B:219:0x0534 */
    /* JADX WARN: Code duplicated, block: B:2209:0x3afb */
    /* JADX WARN: Code duplicated, block: B:2212:0x3b00 */
    /* JADX WARN: Code duplicated, block: B:2213:0x3b01 */
    /* JADX WARN: Code duplicated, block: B:2217:0x3b1f */
    /* JADX WARN: Code duplicated, block: B:2218:0x3b20 */
    /* JADX WARN: Code duplicated, block: B:2220:0x3b26 */
    /* JADX WARN: Code duplicated, block: B:2225:0x3b6b */
    /* JADX WARN: Code duplicated, block: B:2232:0x3b89 */
    /* JADX WARN: Code duplicated, block: B:2235:0x3b8e */
    /* JADX WARN: Code duplicated, block: B:2236:0x3b8f */
    /* JADX WARN: Code duplicated, block: B:2240:0x3bad */
    /* JADX WARN: Code duplicated, block: B:2241:0x3bae */
    /* JADX WARN: Code duplicated, block: B:2243:0x3bb4 */
    /* JADX WARN: Code duplicated, block: B:2248:0x3bf9 */
    /* JADX WARN: Code duplicated, block: B:2255:0x3c18 */
    /* JADX WARN: Code duplicated, block: B:2258:0x3c1d */
    /* JADX WARN: Code duplicated, block: B:2259:0x3c1e */
    /* JADX WARN: Code duplicated, block: B:2263:0x3c3b */
    /* JADX WARN: Code duplicated, block: B:2264:0x3c3c */
    /* JADX WARN: Code duplicated, block: B:2266:0x3c42 */
    /* JADX WARN: Code duplicated, block: B:2271:0x3c7a */
    /* JADX WARN: Code duplicated, block: B:2273:0x3c82 */
    /* JADX WARN: Code duplicated, block: B:2275:0x3c8a */
    /* JADX WARN: Code duplicated, block: B:2277:0x3c92 */
    /* JADX WARN: Code duplicated, block: B:2282:0x2911 */
    /* JADX WARN: Code duplicated, block: B:2284:0x0514 */
    /* JADX WARN: Code duplicated, block: B:2286:0x0716 */
    /* JADX WARN: Code duplicated, block: B:2294:0x341e */
    /* JADX WARN: Code duplicated, block: B:2296:0x3724 */
    /* JADX WARN: Code duplicated, block: B:2300:0x1c29 */
    /* JADX WARN: Code duplicated, block: B:2302:0x1428 */
    /* JADX WARN: Code duplicated, block: B:2304:0x2c37 */
    /* JADX WARN: Code duplicated, block: B:230:0x059b */
    /* JADX WARN: Code duplicated, block: B:2318:0x1346 */
    /* JADX WARN: Code duplicated, block: B:2324:0x274d */
    /* JADX WARN: Code duplicated, block: B:2330:0x395f */
    /* JADX WARN: Code duplicated, block: B:2332:0x0761 */
    /* JADX WARN: Code duplicated, block: B:2336:0x1666 */
    /* JADX WARN: Code duplicated, block: B:233:0x05a0 */
    /* JADX WARN: Code duplicated, block: B:234:0x05a1 */
    /* JADX WARN: Code duplicated, block: B:2354:0x057c */
    /* JADX WARN: Code duplicated, block: B:2358:0x0a86 */
    /* JADX WARN: Code duplicated, block: B:2363:0x158f */
    /* JADX WARN: Code duplicated, block: B:2373:0x129c */
    /* JADX WARN: Code duplicated, block: B:2379:0x199d */
    /* JADX WARN: Code duplicated, block: B:2381:0x0da5 */
    /* JADX WARN: Code duplicated, block: B:2387:0x07ac */
    /* JADX WARN: Code duplicated, block: B:2393:0x16ae */
    /* JADX WARN: Code duplicated, block: B:2395:0x2faf */
    /* JADX WARN: Code duplicated, block: B:2399:0x0cb0 */
    /* JADX WARN: Code duplicated, block: B:239:0x063c */
    /* JADX WARN: Code duplicated, block: B:2401:0x39a9 */
    /* JADX WARN: Code duplicated, block: B:2409:0x2eba */
    /* JADX WARN: Code duplicated, block: B:2411:0x1dba */
    /* JADX WARN: Code duplicated, block: B:2417:0x28a7 */
    /* JADX WARN: Code duplicated, block: B:241:0x0661 */
    /* JADX WARN: Code duplicated, block: B:2423:0x22c2 */
    /* JADX WARN: Code duplicated, block: B:2429:0x11c0 */
    /* JADX WARN: Code duplicated, block: B:242:0x0666 */
    /* JADX WARN: Code duplicated, block: B:2433:0x0fc7 */
    /* JADX WARN: Code duplicated, block: B:2437:0x06c6 */
    /* JADX WARN: Code duplicated, block: B:2441:0x23c9 */
    /* JADX WARN: Code duplicated, block: B:2445:0x36d8 */
    /* JADX WARN: Code duplicated, block: B:2451:0x3adc */
    /* JADX WARN: Code duplicated, block: B:2455:0x1cda */
    /* JADX WARN: Code duplicated, block: B:2459:0x21ed */
    /* JADX WARN: Code duplicated, block: B:2465:0x34f4 */
    /* JADX WARN: Code duplicated, block: B:2467:0x16f5 */
    /* JADX WARN: Code duplicated, block: B:2469:0x07f6 */
    /* JADX WARN: Code duplicated, block: B:2473:0x12ea */
    /* JADX WARN: Code duplicated, block: B:2475:0x37fa */
    /* JADX WARN: Code duplicated, block: B:2481:0x35f6 */
    /* JADX WARN: Code duplicated, block: B:2483:0x1802 */
    /* JADX WARN: Code duplicated, block: B:2491:0x39fb */
    /* JADX WARN: Code duplicated, block: B:249:0x0686 */
    /* JADX WARN: Code duplicated, block: B:252:0x068b */
    /* JADX WARN: Code duplicated, block: B:253:0x068c */
    /* JADX WARN: Code duplicated, block: B:264:0x06e5 */
    /* JADX WARN: Code duplicated, block: B:267:0x06ea */
    /* JADX WARN: Code duplicated, block: B:268:0x06eb */
    /* JADX WARN: Code duplicated, block: B:279:0x0730 */
    /* JADX WARN: Code duplicated, block: B:282:0x0735 */
    /* JADX WARN: Code duplicated, block: B:283:0x0736 */
    /* JADX WARN: Code duplicated, block: B:294:0x077b */
    /* JADX WARN: Code duplicated, block: B:297:0x0780 */
    /* JADX WARN: Code duplicated, block: B:298:0x0781 */
    /* JADX WARN: Code duplicated, block: B:309:0x07c6 */
    /* JADX WARN: Code duplicated, block: B:312:0x07cb */
    /* JADX WARN: Code duplicated, block: B:313:0x07cc */
    /* JADX WARN: Code duplicated, block: B:324:0x0810 */
    /* JADX WARN: Code duplicated, block: B:327:0x0815 */
    /* JADX WARN: Code duplicated, block: B:328:0x0816 */
    /* JADX WARN: Code duplicated, block: B:332:0x0835 */
    /* JADX WARN: Code duplicated, block: B:333:0x0836 */
    /* JADX WARN: Code duplicated, block: B:335:0x083c */
    /* JADX WARN: Code duplicated, block: B:339:0x0888 */
    /* JADX WARN: Code duplicated, block: B:340:0x0889 */
    /* JADX WARN: Code duplicated, block: B:342:0x088f */
    /* JADX WARN: Code duplicated, block: B:346:0x08ed */
    /* JADX WARN: Code duplicated, block: B:347:0x08f0 */
    /* JADX WARN: Code duplicated, block: B:349:0x08f6 */
    /* JADX WARN: Code duplicated, block: B:351:0x0900 */
    /* JADX WARN: Code duplicated, block: B:355:0x095c */
    /* JADX WARN: Code duplicated, block: B:356:0x095f */
    /* JADX WARN: Code duplicated, block: B:358:0x0965 */
    /* JADX WARN: Code duplicated, block: B:360:0x096f */
    /* JADX WARN: Code duplicated, block: B:364:0x09c9 */
    /* JADX WARN: Code duplicated, block: B:365:0x09ca */
    /* JADX WARN: Code duplicated, block: B:367:0x09d0 */
    /* JADX WARN: Code duplicated, block: B:371:0x0a2c */
    /* JADX WARN: Code duplicated, block: B:372:0x0a2d */
    /* JADX WARN: Code duplicated, block: B:374:0x0a33 */
    /* JADX WARN: Code duplicated, block: B:385:0x0aa0 */
    /* JADX WARN: Code duplicated, block: B:388:0x0aa5 */
    /* JADX WARN: Code duplicated, block: B:389:0x0aa6 */
    /* JADX WARN: Code duplicated, block: B:393:0x0ac5 */
    /* JADX WARN: Code duplicated, block: B:394:0x0ac6 */
    /* JADX WARN: Code duplicated, block: B:396:0x0acc */
    /* JADX WARN: Code duplicated, block: B:400:0x0b23 */
    /* JADX WARN: Code duplicated, block: B:401:0x0b26 */
    /* JADX WARN: Code duplicated, block: B:403:0x0b2c */
    /* JADX WARN: Code duplicated, block: B:405:0x0b36 */
    /* JADX WARN: Code duplicated, block: B:409:0x0b90 */
    /* JADX WARN: Code duplicated, block: B:410:0x0b91 */
    /* JADX WARN: Code duplicated, block: B:412:0x0b97 */
    /* JADX WARN: Code duplicated, block: B:416:0x0bf3 */
    /* JADX WARN: Code duplicated, block: B:417:0x0bf4 */
    /* JADX WARN: Code duplicated, block: B:419:0x0bfa */
    /* JADX WARN: Code duplicated, block: B:423:0x0c56 */
    /* JADX WARN: Code duplicated, block: B:424:0x0c57 */
    /* JADX WARN: Code duplicated, block: B:426:0x0c5d */
    /* JADX WARN: Code duplicated, block: B:437:0x0cca */
    /* JADX WARN: Code duplicated, block: B:440:0x0ccf */
    /* JADX WARN: Code duplicated, block: B:441:0x0cd0 */
    /* JADX WARN: Code duplicated, block: B:445:0x0cef */
    /* JADX WARN: Code duplicated, block: B:446:0x0cf0 */
    /* JADX WARN: Code duplicated, block: B:448:0x0cf6 */
    /* JADX WARN: Code duplicated, block: B:452:0x0d4b */
    /* JADX WARN: Code duplicated, block: B:453:0x0d4c */
    /* JADX WARN: Code duplicated, block: B:455:0x0d52 */
    /* JADX WARN: Code duplicated, block: B:466:0x0dbf */
    /* JADX WARN: Code duplicated, block: B:469:0x0dc4 */
    /* JADX WARN: Code duplicated, block: B:470:0x0dc5 */
    /* JADX WARN: Code duplicated, block: B:474:0x0de4 */
    /* JADX WARN: Code duplicated, block: B:475:0x0de5 */
    /* JADX WARN: Code duplicated, block: B:477:0x0deb */
    /* JADX WARN: Code duplicated, block: B:481:0x0e42 */
    /* JADX WARN: Code duplicated, block: B:482:0x0e43 */
    /* JADX WARN: Code duplicated, block: B:484:0x0e49 */
    /* JADX WARN: Code duplicated, block: B:488:0x0ea5 */
    /* JADX WARN: Code duplicated, block: B:489:0x0ea6 */
    /* JADX WARN: Code duplicated, block: B:491:0x0eac */
    /* JADX WARN: Code duplicated, block: B:495:0x0f0a */
    /* JADX WARN: Code duplicated, block: B:496:0x0f0b */
    /* JADX WARN: Code duplicated, block: B:498:0x0f11 */
    /* JADX WARN: Code duplicated, block: B:502:0x0f6d */
    /* JADX WARN: Code duplicated, block: B:503:0x0f6e */
    /* JADX WARN: Code duplicated, block: B:505:0x0f74 */
    /* JADX WARN: Code duplicated, block: B:516:0x0fe1 */
    /* JADX WARN: Code duplicated, block: B:519:0x0fe6 */
    /* JADX WARN: Code duplicated, block: B:520:0x0fe7 */
    /* JADX WARN: Code duplicated, block: B:524:0x1006 */
    /* JADX WARN: Code duplicated, block: B:525:0x1007 */
    /* JADX WARN: Code duplicated, block: B:527:0x100d */
    /* JADX WARN: Code duplicated, block: B:532:0x1058 */
    /* JADX WARN: Code duplicated, block: B:539:0x1076 */
    /* JADX WARN: Code duplicated, block: B:542:0x107b */
    /* JADX WARN: Code duplicated, block: B:543:0x107c */
    /* JADX WARN: Code duplicated, block: B:547:0x109a */
    /* JADX WARN: Code duplicated, block: B:548:0x109b */
    /* JADX WARN: Code duplicated, block: B:550:0x10a1 */
    /* JADX WARN: Code duplicated, block: B:555:0x10e4 */
    /* JADX WARN: Code duplicated, block: B:562:0x1102 */
    /* JADX WARN: Code duplicated, block: B:565:0x1107 */
    /* JADX WARN: Code duplicated, block: B:566:0x1108 */
    /* JADX WARN: Code duplicated, block: B:570:0x1126 */
    /* JADX WARN: Code duplicated, block: B:571:0x1127 */
    /* JADX WARN: Code duplicated, block: B:573:0x112d */
    /* JADX WARN: Code duplicated, block: B:577:0x1173 */
    /* JADX WARN: Code duplicated, block: B:578:0x1175 */
    /* JADX WARN: Code duplicated, block: B:585:0x1193 */
    /* JADX WARN: Code duplicated, block: B:588:0x1198 */
    /* JADX WARN: Code duplicated, block: B:589:0x1199 */
    /* JADX WARN: Code duplicated, block: B:600:0x11df */
    /* JADX WARN: Code duplicated, block: B:603:0x11e4 */
    /* JADX WARN: Code duplicated, block: B:604:0x11e5 */
    /* JADX WARN: Code duplicated, block: B:608:0x1203 */
    /* JADX WARN: Code duplicated, block: B:609:0x1204 */
    /* JADX WARN: Code duplicated, block: B:611:0x120a */
    /* JADX WARN: Code duplicated, block: B:615:0x124e */
    /* JADX WARN: Code duplicated, block: B:616:0x1250 */
    /* JADX WARN: Code duplicated, block: B:623:0x126e */
    /* JADX WARN: Code duplicated, block: B:626:0x1273 */
    /* JADX WARN: Code duplicated, block: B:627:0x1274 */
    /* JADX WARN: Code duplicated, block: B:631:0x129a */
    /* JADX WARN: Code duplicated, block: B:638:0x12b6 */
    /* JADX WARN: Code duplicated, block: B:641:0x12bb */
    /* JADX WARN: Code duplicated, block: B:642:0x12bc */
    /* JADX WARN: Code duplicated, block: B:646:0x12e4 */
    /* JADX WARN: Code duplicated, block: B:663:0x1316 */
    /* JADX WARN: Code duplicated, block: B:666:0x131b */
    /* JADX WARN: Code duplicated, block: B:667:0x131c */
    /* JADX WARN: Code duplicated, block: B:685:0x136d */
    /* JADX WARN: Code duplicated, block: B:688:0x1372 */
    /* JADX WARN: Code duplicated, block: B:689:0x1373 */
    /* JADX WARN: Code duplicated, block: B:693:0x1391 */
    /* JADX WARN: Code duplicated, block: B:694:0x1392 */
    /* JADX WARN: Code duplicated, block: B:696:0x1398 */
    /* JADX WARN: Code duplicated, block: B:700:0x13db */
    /* JADX WARN: Code duplicated, block: B:701:0x13dd */
    /* JADX WARN: Code duplicated, block: B:708:0x13fb */
    /* JADX WARN: Code duplicated, block: B:711:0x1400 */
    /* JADX WARN: Code duplicated, block: B:712:0x1401 */
    /* JADX WARN: Code duplicated, block: B:723:0x1447 */
    /* JADX WARN: Code duplicated, block: B:726:0x144c */
    /* JADX WARN: Code duplicated, block: B:727:0x144d */
    /* JADX WARN: Code duplicated, block: B:731:0x146b */
    /* JADX WARN: Code duplicated, block: B:732:0x146c */
    /* JADX WARN: Code duplicated, block: B:734:0x1472 */
    /* JADX WARN: Code duplicated, block: B:739:0x14b6 */
    /* JADX WARN: Code duplicated, block: B:746:0x14d4 */
    /* JADX WARN: Code duplicated, block: B:749:0x14d9 */
    /* JADX WARN: Code duplicated, block: B:750:0x14da */
    /* JADX WARN: Code duplicated, block: B:754:0x14f8 */
    /* JADX WARN: Code duplicated, block: B:755:0x14f9 */
    /* JADX WARN: Code duplicated, block: B:757:0x14ff */
    /* JADX WARN: Code duplicated, block: B:761:0x1542 */
    /* JADX WARN: Code duplicated, block: B:762:0x1544 */
    /* JADX WARN: Code duplicated, block: B:769:0x1562 */
    /* JADX WARN: Code duplicated, block: B:772:0x1567 */
    /* JADX WARN: Code duplicated, block: B:773:0x1568 */
    /* JADX WARN: Code duplicated, block: B:784:0x15a9 */
    /* JADX WARN: Code duplicated, block: B:787:0x15ae */
    /* JADX WARN: Code duplicated, block: B:788:0x15af */
    /* JADX WARN: Code duplicated, block: B:792:0x15cd */
    /* JADX WARN: Code duplicated, block: B:793:0x15ce */
    /* JADX WARN: Code duplicated, block: B:795:0x15d4 */
    /* JADX WARN: Code duplicated, block: B:799:0x1618 */
    /* JADX WARN: Code duplicated, block: B:800:0x161a */
    /* JADX WARN: Code duplicated, block: B:807:0x1638 */
    /* JADX WARN: Code duplicated, block: B:810:0x163d */
    /* JADX WARN: Code duplicated, block: B:811:0x163e */
    /* JADX WARN: Code duplicated, block: B:815:0x1664 */
    /* JADX WARN: Code duplicated, block: B:822:0x1680 */
    /* JADX WARN: Code duplicated, block: B:825:0x1685 */
    /* JADX WARN: Code duplicated, block: B:826:0x1686 */
    /* JADX WARN: Code duplicated, block: B:830:0x16ac */
    /* JADX WARN: Code duplicated, block: B:837:0x16c8 */
    /* JADX WARN: Code duplicated, block: B:840:0x16cd */
    /* JADX WARN: Code duplicated, block: B:841:0x16ce */
    /* JADX WARN: Code duplicated, block: B:852:0x170f */
    /* JADX WARN: Code duplicated, block: B:855:0x1714 */
    /* JADX WARN: Code duplicated, block: B:856:0x1715 */
    /* JADX WARN: Code duplicated, block: B:860:0x1733 */
    /* JADX WARN: Code duplicated, block: B:861:0x1741 */
    /* JADX WARN: Code duplicated, block: B:863:0x1749 */
    /* JADX WARN: Code duplicated, block: B:864:0x1755 */
    /* JADX WARN: Code duplicated, block: B:866:0x175d */
    /* JADX WARN: Code duplicated, block: B:867:0x1767 */
    /* JADX WARN: Code duplicated, block: B:869:0x176f */
    /* JADX WARN: Code duplicated, block: B:870:0x1776 */
    /* JADX WARN: Code duplicated, block: B:872:0x177c */
    /* JADX WARN: Code duplicated, block: B:873:0x1783 */
    /* JADX WARN: Code duplicated, block: B:877:0x17b4 */
    /* JADX WARN: Code duplicated, block: B:884:0x17d2 */
    /* JADX WARN: Code duplicated, block: B:887:0x17d7 */
    /* JADX WARN: Code duplicated, block: B:888:0x17d8 */
    /* JADX WARN: Code duplicated, block: B:899:0x181c */
    /* JADX WARN: Code duplicated, block: B:902:0x1821 */
    /* JADX WARN: Code duplicated, block: B:903:0x1822 */
    /* JADX WARN: Code duplicated, block: B:907:0x1841 */
    /* JADX WARN: Code duplicated, block: B:908:0x1842 */
    /* JADX WARN: Code duplicated, block: B:910:0x1848 */
    /* JADX WARN: Code duplicated, block: B:915:0x188f */
    /* JADX WARN: Code duplicated, block: B:922:0x18ad */
    /* JADX WARN: Code duplicated, block: B:925:0x18b2 */
    /* JADX WARN: Code duplicated, block: B:926:0x18b3 */
    /* JADX WARN: Code duplicated, block: B:930:0x18d1 */
    /* JADX WARN: Code duplicated, block: B:931:0x18d2 */
    /* JADX WARN: Code duplicated, block: B:933:0x18d8 */
    /* JADX WARN: Code duplicated, block: B:937:0x1912 */
    /* JADX WARN: Code duplicated, block: B:939:0x1937 */
    /* JADX WARN: Code duplicated, block: B:940:0x193c */
    /* JADX WARN: Code duplicated, block: B:947:0x195c */
    /* JADX WARN: Code duplicated, block: B:950:0x1961 */
    /* JADX WARN: Code duplicated, block: B:951:0x1962 */
    /* JADX WARN: Code duplicated, block: B:955:0x199a */
    /* JADX WARN: Code duplicated, block: B:967:0x19c2 */
    /* JADX WARN: Code duplicated, block: B:970:0x19c7 */
    /* JADX WARN: Code duplicated, block: B:971:0x19c8 */
    /* JADX WARN: Code duplicated, block: B:975:0x19e7 */
    /* JADX WARN: Code duplicated, block: B:976:0x19e8 */
    /* JADX WARN: Code duplicated, block: B:978:0x19ee */
    /* JADX WARN: Code duplicated, block: B:982:0x1a41 */
    /* JADX WARN: Code duplicated, block: B:983:0x1a44 */
    /* JADX WARN: Code duplicated, block: B:985:0x1a4a */
    /* JADX WARN: Code duplicated, block: B:986:0x1a54 */
    /* JADX WARN: Code duplicated, block: B:990:0x1aaf */
    /* JADX WARN: Code duplicated, block: B:991:0x1ab0 */
    /* JADX WARN: Code duplicated, block: B:993:0x1ab6 */
    /* JADX WARN: Code duplicated, block: B:997:0x1b14 */
    /* JADX WARN: Code duplicated, block: B:998:0x1b15 */
    public final mf4 definition() {
        Object objF;
        im j30Var;
        im imVar;
        Object objF2;
        im j30Var2;
        im imVar2;
        im j30Var3;
        im imVar3;
        Object objF3;
        im j30Var4;
        im imVar4;
        Object objF4;
        im j30Var5;
        im imVar5;
        Object objF5;
        Throwable th;
        Class cls;
        Object obj;
        Object objF6;
        lh7 lh7VarG;
        kd kdVar;
        kd kdVar2;
        Object objF7;
        lh7 lh7VarG2;
        ih7 ih7VarA;
        kd kdVar3;
        Object objF8;
        lh7 lh7VarG3;
        nh3 nh3VarA;
        hf4 hf4VarP;
        kd kdVar4;
        Class cls2;
        Object objF9;
        lh7 lh7VarG4;
        kd kdVar5;
        ih7 ih7VarH;
        kd kdVar6;
        Object objF10;
        lh7 lh7VarG5;
        kd kdVar7;
        Object objF11;
        lh7 lh7VarG6;
        kd kdVar8;
        Object objF12;
        lh7 lh7VarG7;
        kd kdVar9;
        Object objF13;
        lh7 lh7VarG8;
        kd kdVar10;
        Object objF14;
        lh7 lh7VarG9;
        h56 h56Var;
        x93 x93VarS;
        h56 h56Var2;
        x93 x93VarS2;
        h56 h56Var3;
        x93 x93VarS3;
        h56 h56Var4;
        x93 x93VarS4;
        h56 h56Var5;
        x93 x93VarS5;
        h56 h56Var6;
        x93 x93VarS6;
        kd kdVar11;
        Object objF15;
        lh7 lh7VarG10;
        h56 h56Var7;
        x93 x93VarS7;
        h56 h56Var8;
        x93 x93VarS8;
        h56 h56Var9;
        x93 x93VarS9;
        h56 h56Var10;
        x93 x93VarS10;
        h56 h56Var11;
        x93 x93VarS11;
        kd kdVar12;
        Object objF16;
        lh7 lh7VarG11;
        h56 h56Var12;
        x93 x93VarS12;
        h56 h56Var13;
        x93 x93VarS13;
        kd kdVar13;
        Object objF17;
        lh7 lh7VarG12;
        h56 h56Var14;
        x93 x93VarS14;
        h56 h56Var15;
        x93 x93VarS15;
        h56 h56Var16;
        x93 x93VarS16;
        h56 h56Var17;
        x93 x93VarS17;
        h56 h56Var18;
        x93 x93VarS18;
        kd kdVar14;
        Object objF18;
        lh7 lh7VarG13;
        h56 h56Var19;
        x93 x93VarS19;
        ih7 ih7VarH2;
        kd kdVar15;
        h56 h56Var20;
        x93 x93VarS20;
        ih7 ih7VarH3;
        kd kdVar16;
        h56 h56Var21;
        x93 x93VarS21;
        ih7 ih7VarH4;
        kd kdVar17;
        Object objF19;
        lh7 lh7VarG14;
        kd kdVar18;
        kd kdVar19;
        Object objF20;
        lh7 lh7VarG15;
        h56 h56Var22;
        x93 x93VarS22;
        ih7 ih7VarH5;
        kd kdVar20;
        Object objF21;
        lh7 lh7VarG16;
        kd kdVar21;
        kd kdVar22;
        Object objF22;
        lh7 lh7VarG17;
        kd kdVar23;
        kd kdVar24;
        Throwable th2;
        Class cls3;
        String str;
        Object objF23;
        lh7 lh7VarG18;
        Class cls4;
        kd kdVar25;
        Throwable th3;
        Object objF24;
        lh7 lh7VarG19;
        h56 h56Var23;
        x93 x93VarS23;
        ih7 ih7VarH6;
        kd kdVar26;
        Object objF25;
        lh7 lh7VarG20;
        kd kdVar27;
        kd kdVar28;
        Object objF26;
        lh7 lh7VarG21;
        h56 h56Var24;
        x93 x93VarS24;
        ih7 ih7VarH7;
        kd kdVar29;
        h56 h56Var25;
        x93 x93VarS25;
        ih7 ih7VarH8;
        kd kdVar30;
        Object objF27;
        lh7 lh7VarG22;
        kd kdVar31;
        kd kdVar32;
        Object objF28;
        lh7 lh7VarG23;
        h56 h56Var26;
        x93 x93VarS26;
        ih7 ih7VarH9;
        kd kdVar33;
        Object objF29;
        lh7 lh7VarG24;
        kd kdVar34;
        kd kdVar35;
        Object objF30;
        lh7 lh7VarG25;
        kd kdVar36;
        kd kdVar37;
        Object objF31;
        lh7 lh7VarG26;
        kd kdVar38;
        kd kdVar39;
        Object objF32;
        lh7 lh7VarG27;
        kd[] kdVarArr;
        pi piVar;
        Class cls5;
        Class cls6;
        Class cls7;
        tw imVar6;
        ih7 ih7VarH10;
        kd kdVar40;
        Object objF33;
        lh7 lh7VarG28;
        Class cls8;
        kd kdVar41;
        Object objF34;
        lh7 lh7VarG29;
        h56 h56Var27;
        x93 x93VarS27;
        ih7 ih7VarH11;
        kd kdVar42;
        h56 h56Var28;
        x93 x93VarS28;
        nh3 nh3VarA2;
        hf4 hf4VarP2;
        kd kdVar43;
        Class cls9;
        Object objF35;
        lh7 lh7VarG30;
        kd kdVar44;
        ih0 ih0Var;
        ih7 ih7VarH12;
        kd kdVar45;
        Throwable th4;
        Class cls10;
        Object objF36;
        lh7 lh7VarG31;
        h56 h56Var29;
        x93 x93VarS29;
        Class cls11;
        h56 h56Var30;
        x93 x93VarS30;
        Class cls12;
        h56 h56Var31;
        x93 x93VarS31;
        h56 h56Var32;
        x93 x93VarS32;
        h56 h56Var33;
        x93 x93VarS33;
        ih7 ih7VarA2;
        kd kdVar46;
        Object objF37;
        lh7 lh7VarG32;
        kd kdVar47;
        Object objF38;
        lh7 lh7VarG33;
        ih7 ih7VarH13;
        kd kdVar48;
        Object objF39;
        lh7 lh7VarG34;
        kd kdVar49;
        kd kdVar50;
        Throwable th5;
        Class cls13;
        Object objF40;
        lh7 lh7VarG35;
        h56 h56Var34;
        x93 x93VarS34;
        ih7 ih7VarH14;
        kd kdVar51;
        Object objF41;
        lh7 lh7VarG36;
        kd kdVar52;
        kd kdVar53;
        Object objF42;
        lh7 lh7VarG37;
        h56 h56Var35;
        x93 x93VarS35;
        ih7 ih7VarH15;
        kd kdVar54;
        h56 h56Var36;
        x93 x93VarS36;
        Object obj2;
        ih7 ih7VarH16;
        kd kdVar55;
        kd[] kdVarArr2;
        tp tpVar;
        Class cls14;
        Class cls15;
        Class cls16;
        im imVar7;
        im j30Var6;
        Object objF43;
        lh7 lh7VarG38;
        ih7 ih7VarH17;
        kd kdVar56;
        h56 h56Var37;
        x93 x93VarS37;
        ih7 ih7VarH18;
        kd kdVar57;
        kd[] kdVarArr3;
        tp tpVar2;
        im imVar8;
        im imVar9;
        Object objF44;
        lh7 lh7VarG39;
        ih7 ih7VarH19;
        kd kdVar58;
        h56 h56Var38;
        x93 x93VarS38;
        ih7 ih7VarH20;
        kd kdVar59;
        Object objF45;
        lh7 lh7VarG40;
        kd kdVar60;
        kd kdVar61;
        Object objF46;
        lh7 lh7VarG41;
        h56 h56Var39;
        x93 x93VarS39;
        ih7 ih7VarH21;
        kd kdVar62;
        Object objF47;
        lh7 lh7VarG42;
        kd kdVar63;
        kd kdVar64;
        Object objF48;
        lh7 lh7VarG43;
        h56 h56Var40;
        x93 x93VarS40;
        nh3 nh3VarA3;
        hf4 hf4VarP3;
        kd kdVar65;
        Class cls17;
        Object objF49;
        lh7 lh7VarG44;
        kd kdVar66;
        ih7 ih7VarH22;
        kd kdVar67;
        Throwable th6;
        Class cls18;
        Object objF50;
        lh7 lh7VarG45;
        h56 h56Var41;
        x93 x93VarS41;
        Class cls19;
        Class cls20;
        h56 h56Var42;
        x93 x93VarS42;
        h56 h56Var43;
        x93 x93VarS43;
        h56 h56Var44;
        x93 x93VarS44;
        h56 h56Var45;
        x93 x93VarS45;
        ih7 ih7VarA3;
        kd kdVar68;
        ih7 ih7VarH23;
        kd kdVar69;
        h56 h56Var46;
        x93 x93VarS46;
        ih7 ih7VarA4;
        kd kdVar70;
        Object objF51;
        lh7 lh7VarG46;
        kd kdVar71;
        kd kdVar72;
        Throwable th7;
        Object objF52;
        lh7 lh7VarG47;
        ih7 ih7VarA5;
        kd kdVar73;
        nh3 nh3VarA4;
        hf4 hf4VarP4;
        kd kdVar74;
        Class cls21;
        Object objF53;
        lh7 lh7VarG48;
        kd kdVar75;
        ih7 ih7VarH24;
        kd kdVar76;
        Throwable th8;
        Class cls22;
        Object objF54;
        lh7 lh7VarG49;
        kd kdVar77;
        kd kdVar78;
        Object objF55;
        lh7 lh7VarG50;
        kd kdVar79;
        kd kdVar80;
        Class cls23;
        Object objF56;
        lh7 lh7VarG51;
        h56 h56Var47;
        x93 x93VarS47;
        h56 h56Var48;
        x93 x93VarS48;
        h56 h56Var49;
        x93 x93VarS49;
        h56 h56Var50;
        x93 x93VarS50;
        h56 h56Var51;
        x93 x93VarS51;
        h56 h56Var52;
        x93 x93VarS52;
        h56 h56Var53;
        x93 x93VarS53;
        kd kdVar81;
        Object objF57;
        lh7 lh7VarG52;
        h56 h56Var54;
        x93 x93VarS54;
        h56 h56Var55;
        x93 x93VarS55;
        h56 h56Var56;
        x93 x93VarS56;
        h56 h56Var57;
        x93 x93VarS57;
        h56 h56Var58;
        x93 x93VarS58;
        h56 h56Var59;
        x93 x93VarS59;
        kd kdVar82;
        Object objF58;
        lh7 lh7VarG53;
        h56 h56Var60;
        x93 x93VarS60;
        h56 h56Var61;
        x93 x93VarS61;
        kd kdVar83;
        Object objF59;
        lh7 lh7VarG54;
        h56 h56Var62;
        x93 x93VarS62;
        h56 h56Var63;
        x93 x93VarS63;
        kd kdVar84;
        h56 h56Var64;
        x93 x93VarS64;
        h56 h56Var65;
        x93 x93VarS65;
        ih7 ih7VarH25;
        kd kdVar85;
        h56 h56Var66;
        x93 x93VarS66;
        ih7 ih7VarH26;
        kd kdVar86;
        h56 h56Var67;
        x93 x93VarS67;
        ih7 ih7VarH27;
        kd kdVar87;
        h56 h56Var68;
        x93 x93VarS68;
        ih7 ih7VarH28;
        kd kdVar88;
        h56 h56Var69;
        x93 x93VarS69;
        ih7 ih7VarH29;
        kd kdVar89;
        Object objF60;
        lh7 lh7VarG55;
        kd kdVar90;
        kd kdVar91;
        Object objF61;
        lh7 lh7VarG56;
        h56 h56Var70;
        x93 x93VarS70;
        ih7 ih7VarH30;
        kd kdVar92;
        Object objF62;
        lh7 lh7VarG57;
        kd kdVar93;
        kd kdVar94;
        Object objF63;
        lh7 lh7VarG58;
        kd[] kdVarArr4;
        pi piVar2;
        Class cls24;
        tw imVar10;
        ih7 ih7VarH31;
        kd kdVar95;
        Object objF64;
        lh7 lh7VarG59;
        kd kdVar96;
        kd kdVar97;
        Throwable th9;
        Class cls25;
        Object objF65;
        lh7 lh7VarG60;
        h56 h56Var71;
        x93 x93VarS71;
        ih7 ih7VarH32;
        kd kdVar98;
        Object objF66;
        lh7 lh7VarG61;
        kd kdVar99;
        kd kdVar100;
        Object objF67;
        lh7 lh7VarG62;
        kd kdVar101;
        kd kdVar102;
        Object objF68;
        lh7 lh7VarG63;
        h56 h56Var72;
        x93 x93VarS72;
        ih7 ih7VarH33;
        kd kdVar103;
        Object objF69;
        lh7 lh7VarG64;
        kd kdVar104;
        kd kdVar105;
        Object objF70;
        lh7 lh7VarG65;
        h56 h56Var73;
        x93 x93VarS73;
        ih7 ih7VarH34;
        kd kdVar106;
        h56 h56Var74;
        x93 x93VarS74;
        ih7 ih7VarH35;
        kd kdVar107;
        Object objF71;
        lh7 lh7VarG66;
        kd kdVar108;
        kd kdVar109;
        Object objF72;
        lh7 lh7VarG67;
        kd kdVar110;
        kd kdVar111;
        Throwable th10;
        Class cls26;
        Object objF73;
        lh7 lh7VarG68;
        kd kdVar112;
        kd kdVar113;
        Throwable th11;
        Class cls27;
        Object objF74;
        lh7 lh7VarG69;
        h56 h56Var75;
        x93 x93VarS75;
        ih7 ih7VarH36;
        kd kdVar114;
        Object objF75;
        lh7 lh7VarG70;
        kd kdVar115;
        kd kdVar116;
        Object objF76;
        lh7 lh7VarG71;
        h56 h56Var76;
        x93 x93VarS76;
        ih7 ih7VarH37;
        kd kdVar117;
        h56 h56Var77;
        x93 x93VarS77;
        ih7 ih7VarH38;
        kd kdVar118;
        h56 h56Var78;
        x93 x93VarS78;
        Object objF77;
        lh7 lh7VarG72;
        Object objF78;
        lh7 lh7VarG73;
        Object objF79;
        lh7 lh7VarG74;
        Object objF80;
        lh7 lh7VarG75;
        Object objF81;
        lh7 lh7VarG76;
        Object objF82;
        lh7 lh7VarG77;
        Object objF83;
        lh7 lh7VarG78;
        Object objF84;
        lh7 lh7VarG79;
        Object objF85;
        lh7 lh7VarG80;
        Object objF86;
        lh7 lh7VarG81;
        Object objF87;
        lh7 lh7VarG82;
        Object objF88;
        lh7 lh7VarG83;
        Object objF89;
        lh7 lh7VarG84;
        Object objF90;
        lh7 lh7VarG85;
        Object objF91;
        lh7 lh7VarG86;
        Object objF92;
        lh7 lh7VarG87;
        Object objF93;
        lh7 lh7VarG88;
        Object objF94;
        lh7 lh7VarG89;
        String str2 = "pause";
        String str3 = "currentTime";
        Class cls28 = AudioStreamFileRecordingOptions.class;
        Class cls29 = AudioLockScreenOptions.class;
        xq7.f("[ExpoModulesCore] ".concat(bq.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoAudio");
            LinkedHashMap linkedHashMapO = lf4Var.o();
            fv1 fv1Var = fv1.x;
            linkedHashMapO.put(fv1Var, new fz(fv1Var, new mp(this, 4)));
            boolean zD = t73.d(AudioMode.class, cd5.class);
            Class cls30 = Float.TYPE;
            Class cls31 = Integer.TYPE;
            Class cls32 = Boolean.TYPE;
            Class cls33 = Double.TYPE;
            if (zD) {
                imVar = new im("setAudioModeAsync", new kd[0], new np(this, 2), 0);
            } else {
                ih7 ih7VarH39 = lf4Var.h();
                Map map = od.a;
                kd kdVar119 = (kd) od.a().get(new Pair(iz5.a(AudioMode.class), Boolean.FALSE));
                if (kdVar119 == null) {
                    try {
                        objF = new lh7(q40.H(kz4.a(AudioMode.class, false, vo.a)), op.z);
                    } catch (Throwable th12) {
                        objF = tn2.f(th12);
                    }
                    if (a56.b(objF)) {
                        objF = null;
                    }
                    lh7 lh7VarG90 = (lh7) objF;
                    if (lh7VarG90 == null) {
                        lh7VarG90 = x78.G(iz5.d(AudioMode.class));
                    }
                    kdVar119 = new kd(lh7VarG90, ih7VarH39);
                }
                kd[] kdVarArr5 = {kdVar119};
                bp bpVar = new bp(this, 5);
                if (t73.d(Unit.class, cls31)) {
                    j30Var = new j30("setAudioModeAsync", kdVarArr5, bpVar, 3);
                } else if (t73.d(Unit.class, cls32)) {
                    j30Var = new j30("setAudioModeAsync", kdVarArr5, bpVar, 0);
                } else if (t73.d(Unit.class, cls33)) {
                    j30Var = new j30("setAudioModeAsync", kdVarArr5, bpVar, 1);
                } else if (t73.d(Unit.class, cls30)) {
                    j30Var = new j30("setAudioModeAsync", kdVarArr5, bpVar, 2);
                } else {
                    j30Var = t73.d(Unit.class, String.class) ? new j30("setAudioModeAsync", kdVarArr5, bpVar, 4) : new im("setAudioModeAsync", kdVarArr5, bpVar, 1);
                }
                imVar = j30Var;
            }
            lf4Var.f().put("setAudioModeAsync", imVar);
            if (t73.d(Boolean.class, cd5.class)) {
                imVar2 = new im("setIsAudioActiveAsync", new kd[0], new np(this, 3), 0);
            } else {
                ih7 ih7VarH40 = lf4Var.h();
                Map map2 = od.a;
                kd kdVar120 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                if (kdVar120 == null) {
                    try {
                        objF2 = new lh7(q40.H(kz4.k), op.A);
                    } catch (Throwable th13) {
                        objF2 = tn2.f(th13);
                    }
                    if (a56.b(objF2)) {
                        objF2 = null;
                    }
                    lh7 lh7VarG91 = (lh7) objF2;
                    if (lh7VarG91 == null) {
                        lh7VarG91 = x78.G(iz5.d(cls32));
                    }
                    kdVar120 = new kd(lh7VarG91, ih7VarH40);
                }
                kd[] kdVarArr6 = {kdVar120};
                bp bpVar2 = new bp(this, 6);
                if (t73.d(Unit.class, cls31)) {
                    j30Var2 = new j30("setIsAudioActiveAsync", kdVarArr6, bpVar2, 3);
                } else if (t73.d(Unit.class, cls32)) {
                    j30Var2 = new j30("setIsAudioActiveAsync", kdVarArr6, bpVar2, 0);
                } else if (t73.d(Unit.class, cls33)) {
                    j30Var2 = new j30("setIsAudioActiveAsync", kdVarArr6, bpVar2, 1);
                } else if (t73.d(Unit.class, cls30)) {
                    j30Var2 = new j30("setIsAudioActiveAsync", kdVarArr6, bpVar2, 2);
                } else {
                    j30Var2 = t73.d(Unit.class, String.class) ? new j30("setIsAudioActiveAsync", kdVarArr6, bpVar2, 4) : new im("setIsAudioActiveAsync", kdVarArr6, bpVar2, 1);
                }
                imVar2 = j30Var2;
            }
            lf4Var.f().put("setIsAudioActiveAsync", imVar2);
            if (t73.d(cd5.class, cd5.class)) {
                imVar3 = new im("requestRecordingPermissionsAsync", new kd[0], new np(this, 4), 0);
            } else {
                ih7 ih7VarH41 = lf4Var.h();
                Map map3 = od.a;
                kd kdVar121 = (kd) od.a().get(new Pair(iz5.a(cd5.class), Boolean.FALSE));
                if (kdVar121 == null) {
                    try {
                        objF3 = new lh7(q40.H(kz4.a(cd5.class, false, null)), op.B);
                    } catch (Throwable th14) {
                        objF3 = tn2.f(th14);
                    }
                    if (a56.b(objF3)) {
                        objF3 = null;
                    }
                    lh7 lh7VarG92 = (lh7) objF3;
                    if (lh7VarG92 == null) {
                        lh7VarG92 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar121 = new kd(lh7VarG92, ih7VarH41);
                }
                kd[] kdVarArr7 = {kdVar121};
                bp bpVar3 = new bp(this, 7);
                if (t73.d(Unit.class, cls31)) {
                    j30Var3 = new j30("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 3);
                } else if (t73.d(Unit.class, cls32)) {
                    j30Var3 = new j30("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 0);
                } else if (t73.d(Unit.class, cls33)) {
                    j30Var3 = new j30("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 1);
                } else if (t73.d(Unit.class, cls30)) {
                    j30Var3 = new j30("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 2);
                } else {
                    j30Var3 = t73.d(Unit.class, String.class) ? new j30("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 4) : new im("requestRecordingPermissionsAsync", kdVarArr7, bpVar3, 1);
                }
                imVar3 = j30Var3;
            }
            lf4Var.f().put("requestRecordingPermissionsAsync", imVar3);
            if (t73.d(cd5.class, cd5.class)) {
                imVar4 = new im("requestNotificationPermissionsAsync", new kd[0], new np(this, 0), 0);
            } else {
                ih7 ih7VarH42 = lf4Var.h();
                Map map4 = od.a;
                kd kdVar122 = (kd) od.a().get(new Pair(iz5.a(cd5.class), Boolean.FALSE));
                if (kdVar122 == null) {
                    try {
                        objF4 = new lh7(q40.H(kz4.a(cd5.class, false, null)), nd.b0);
                    } catch (Throwable th15) {
                        objF4 = tn2.f(th15);
                    }
                    if (a56.b(objF4)) {
                        objF4 = null;
                    }
                    lh7 lh7VarG93 = (lh7) objF4;
                    if (lh7VarG93 == null) {
                        lh7VarG93 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar122 = new kd(lh7VarG93, ih7VarH42);
                }
                kd[] kdVarArr8 = {kdVar122};
                bp bpVar4 = new bp(this, 3);
                if (t73.d(Unit.class, cls31)) {
                    j30Var4 = new j30("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 3);
                } else if (t73.d(Unit.class, cls32)) {
                    j30Var4 = new j30("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 0);
                } else if (t73.d(Unit.class, cls33)) {
                    j30Var4 = new j30("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 1);
                } else if (t73.d(Unit.class, cls30)) {
                    j30Var4 = new j30("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 2);
                } else {
                    j30Var4 = t73.d(Unit.class, String.class) ? new j30("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 4) : new im("requestNotificationPermissionsAsync", kdVarArr8, bpVar4, 1);
                }
                imVar4 = j30Var4;
            }
            lf4Var.f().put("requestNotificationPermissionsAsync", imVar4);
            if (t73.d(cd5.class, cd5.class)) {
                imVar5 = new im("getRecordingPermissionsAsync", new kd[0], new np(this, 1), 0);
            } else {
                ih7 ih7VarH43 = lf4Var.h();
                Map map5 = od.a;
                kd kdVar123 = (kd) od.a().get(new Pair(iz5.a(cd5.class), Boolean.FALSE));
                if (kdVar123 == null) {
                    try {
                        objF5 = new lh7(q40.H(kz4.a(cd5.class, false, null)), op.y);
                    } catch (Throwable th16) {
                        objF5 = tn2.f(th16);
                    }
                    if (a56.b(objF5)) {
                        objF5 = null;
                    }
                    lh7 lh7VarG94 = (lh7) objF5;
                    if (lh7VarG94 == null) {
                        lh7VarG94 = x78.G(iz5.d(cd5.class));
                    }
                    kdVar123 = new kd(lh7VarG94, ih7VarH43);
                }
                kd[] kdVarArr9 = {kdVar123};
                bp bpVar5 = new bp(this, 4);
                if (t73.d(Unit.class, cls31)) {
                    j30Var5 = new j30("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 3);
                } else if (t73.d(Unit.class, cls32)) {
                    j30Var5 = new j30("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 0);
                } else if (t73.d(Unit.class, cls33)) {
                    j30Var5 = new j30("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 1);
                } else if (t73.d(Unit.class, cls30)) {
                    j30Var5 = new j30("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 2);
                } else {
                    j30Var5 = t73.d(Unit.class, String.class) ? new j30("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 4) : new im("getRecordingPermissionsAsync", kdVarArr9, bpVar5, 1);
                }
                imVar5 = j30Var5;
            }
            lf4Var.f().put("getRecordingPermissionsAsync", imVar5);
            em emVarA = lf4Var.a("preload");
            String strB = emVarA.b();
            ih7 ih7VarA6 = emVarA.a();
            Map map6 = od.a;
            kd kdVar124 = (kd) od.a().get(new Pair(iz5.a(AudioSource.class), Boolean.FALSE));
            if (kdVar124 != null) {
                cls = AudioSource.class;
                obj = cd5.class;
                kdVar = kdVar124;
            } else {
                try {
                    cls = AudioSource.class;
                    try {
                        obj = cd5.class;
                        try {
                            objF6 = new lh7(q40.H(kz4.a(cls, false, nr.a)), op.G);
                        } catch (Throwable th17) {
                            th = th17;
                            objF6 = tn2.f(th);
                        }
                    } catch (Throwable th18) {
                        th = th18;
                        obj = cd5.class;
                        objF6 = tn2.f(th);
                        if (a56.b(objF6)) {
                            objF6 = null;
                        }
                        lh7VarG = (lh7) objF6;
                        if (lh7VarG != null) {
                            lh7VarG = x78.G(iz5.d(cls));
                        }
                        kdVar = new kd(lh7VarG, ih7VarA6);
                        Map map7 = od.a;
                        kdVar2 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar2 == null) {
                            try {
                                objF7 = new lh7(q40.H(kz4.g), op.H);
                            } catch (Throwable th19) {
                                objF7 = tn2.f(th19);
                            }
                            if (a56.b(objF7)) {
                                objF7 = null;
                            }
                            lh7VarG2 = (lh7) objF7;
                            if (lh7VarG2 != null) {
                                lh7VarG2 = x78.G(iz5.d(cls33));
                            }
                            kdVar2 = new kd(lh7VarG2, ih7VarA6);
                        }
                        emVarA.c(new f47(strB, new kd[]{kdVar, kdVar2}, new pp(0, this, null)));
                        em emVarA2 = lf4Var.a("clearPreloadedSource");
                        String strB2 = emVarA2.b();
                        ih7VarA = emVarA2.a();
                        Map map8 = od.a;
                        kdVar3 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.FALSE));
                        if (kdVar3 == null) {
                            try {
                                objF8 = new lh7(q40.H(kz4.a(cls, false, nr.a)), op.I);
                            } catch (Throwable th20) {
                                objF8 = tn2.f(th20);
                            }
                            if (a56.b(objF8)) {
                                objF8 = null;
                            }
                            lh7VarG3 = (lh7) objF8;
                            if (lh7VarG3 != null) {
                                lh7VarG3 = x78.G(iz5.d(cls));
                            }
                            kdVar3 = new kd(lh7VarG3, ih7VarA);
                        }
                        emVarA2.c(new f47(strB2, new kd[]{kdVar3}, new qp(0)));
                        em emVarA3 = lf4Var.a("clearAllPreloadedSources");
                        emVarA3.c(new f47(emVarA3.b(), new kd[0], new rp()));
                        lf4Var.f().put("getPreloadedSources", new im("getPreloadedSources", new kd[0], new pi(8), 1));
                        LinkedHashMap linkedHashMapO2 = lf4Var.o();
                        fv1 fv1Var2 = fv1.A;
                        linkedHashMapO2.put(fv1Var2, new fz(fv1Var2, new mp(this, 2)));
                        LinkedHashMap linkedHashMapO3 = lf4Var.o();
                        fv1 fv1Var3 = fv1.z;
                        linkedHashMapO3.put(fv1Var3, new fz(fv1Var3, new mp(this, 3)));
                        LinkedHashMap linkedHashMapO4 = lf4Var.o();
                        fv1 fv1Var4 = fv1.y;
                        linkedHashMapO4.put(fv1Var4, new fz(fv1Var4, new mp(this, 5)));
                        nh3VarA = iz5.a(AudioPlayer.class);
                        hf4VarP = lf4Var.p();
                        if (hf4VarP != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext = hf4VarP.getAppContext();
                        String simpleName = yh7.q(nh3VarA).getSimpleName();
                        Map map9 = od.a;
                        kdVar4 = (kd) od.a().get(new Pair(iz5.a(AudioPlayer.class), Boolean.FALSE));
                        if (kdVar4 != null) {
                            kdVar5 = kdVar4;
                            cls2 = AudioPlayer.class;
                        } else {
                            cls2 = AudioPlayer.class;
                            try {
                                objF9 = new lh7(q40.H(kz4.a(cls2, false, null)), op.C);
                            } catch (Throwable th21) {
                                objF9 = tn2.f(th21);
                            }
                            if (a56.b(objF9)) {
                                objF9 = null;
                            }
                            lh7VarG4 = (lh7) objF9;
                            if (lh7VarG4 != null) {
                                lh7VarG4 = x78.G(iz5.d(cls2));
                            }
                            kdVar5 = new kd(lh7VarG4, null);
                        }
                        ih0 ih0Var2 = new ih0(appContext, simpleName, nh3VarA, kdVar5, lf4Var.h());
                        ih7VarH = ih0Var2.h();
                        Map map10 = od.a;
                        kdVar6 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.TRUE));
                        if (kdVar6 == null) {
                            try {
                                objF10 = new lh7(q40.H(kz4.a(cls, true, nr.a)), sp.O);
                            } catch (Throwable th22) {
                                objF10 = tn2.f(th22);
                            }
                            if (a56.b(objF10)) {
                                objF10 = null;
                            }
                            lh7VarG5 = (lh7) objF10;
                            if (lh7VarG5 != null) {
                                lh7VarG5 = x78.G(iz5.b(cls));
                            }
                            kdVar6 = new kd(lh7VarG5, ih7VarH);
                        }
                        kd kdVar125 = kdVar6;
                        Map map11 = od.a;
                        kdVar7 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar7 == null) {
                            try {
                                objF11 = new lh7(q40.H(kz4.g), sp.P);
                            } catch (Throwable th23) {
                                objF11 = tn2.f(th23);
                            }
                            if (a56.b(objF11)) {
                                objF11 = null;
                            }
                            lh7VarG6 = (lh7) objF11;
                            if (lh7VarG6 != null) {
                                lh7VarG6 = x78.G(iz5.d(cls33));
                            }
                            kdVar7 = new kd(lh7VarG6, ih7VarH);
                        }
                        kd kdVar126 = kdVar7;
                        Map map12 = od.a;
                        kdVar8 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar8 == null) {
                            try {
                                objF12 = new lh7(q40.H(kz4.k), sp.Q);
                            } catch (Throwable th24) {
                                objF12 = tn2.f(th24);
                            }
                            if (a56.b(objF12)) {
                                objF12 = null;
                            }
                            lh7VarG7 = (lh7) objF12;
                            if (lh7VarG7 != null) {
                                lh7VarG7 = x78.G(iz5.d(cls32));
                            }
                            kdVar8 = new kd(lh7VarG7, ih7VarH);
                        }
                        kd kdVar127 = kdVar8;
                        Map map13 = od.a;
                        kdVar9 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar9 == null) {
                            try {
                                objF13 = new lh7(q40.H(kz4.g), sp.R);
                            } catch (Throwable th25) {
                                objF13 = tn2.f(th25);
                            }
                            if (a56.b(objF13)) {
                                objF13 = null;
                            }
                            lh7VarG8 = (lh7) objF13;
                            if (lh7VarG8 != null) {
                                lh7VarG8 = x78.G(iz5.d(cls33));
                            }
                            kdVar9 = new kd(lh7VarG8, ih7VarH);
                        }
                        kd kdVar128 = kdVar9;
                        Map map14 = od.a;
                        kdVar10 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                        if (kdVar10 == null) {
                            try {
                                objF14 = new lh7(q40.H(kz4.l), sp.S);
                            } catch (Throwable th26) {
                                objF14 = tn2.f(th26);
                            }
                            if (a56.b(objF14)) {
                                objF14 = null;
                            }
                            lh7VarG9 = (lh7) objF14;
                            if (lh7VarG9 != null) {
                                lh7VarG9 = x78.G(iz5.b(Boolean.class));
                            }
                            kdVar10 = new kd(lh7VarG9, ih7VarH);
                        }
                        kd[] kdVarArr10 = {kdVar125, kdVar126, kdVar127, kdVar128, kdVar10};
                        h56Var = (h56) j56.a().get(Object.class);
                        if (h56Var == null) {
                            x93VarS = un2.s(Object.class);
                            if (x93VarS == null) {
                                x93VarS = un2.w(Object.class, null);
                            }
                            h56 h56Var79 = new h56(x93VarS);
                            j56.a().put(Object.class, h56Var79);
                            h56Var = h56Var79;
                        }
                        ih0Var2.n(new u47("constructor", kdVarArr10, h56Var, new tp(this, 4)));
                        qd5 qd5Var = new qd5(ih0Var2.m().a(), "id");
                        kd[] kdVarArr11 = {new kd(qd5Var.c())};
                        h56Var2 = (h56) j56.a().get(String.class);
                        if (h56Var2 == null) {
                            x93VarS2 = un2.s(String.class);
                            if (x93VarS2 == null) {
                                x93VarS2 = un2.w(String.class, null);
                            }
                            h56 h56Var80 = new h56(x93VarS2);
                            j56.a().put(String.class, h56Var80);
                            h56Var2 = h56Var80;
                        }
                        u47 u47Var = new u47("get", kdVarArr11, h56Var2, new pi(18));
                        u47Var.f(qd5Var.c());
                        u47Var.e();
                        qd5Var.a(u47Var);
                        ih0Var2.i().put("id", qd5Var);
                        qd5 qd5Var2 = new qd5(ih0Var2.m().a(), "isBuffering");
                        kd[] kdVarArr12 = {new kd(qd5Var2.c())};
                        h56Var3 = (h56) j56.a().get(Boolean.class);
                        if (h56Var3 == null) {
                            x93VarS3 = un2.s(Boolean.class);
                            if (x93VarS3 == null) {
                                x93VarS3 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var81 = new h56(x93VarS3);
                            j56.a().put(Boolean.class, h56Var81);
                            h56Var3 = h56Var81;
                        }
                        u47 u47Var2 = new u47("get", kdVarArr12, h56Var3, new tp(this, 18));
                        u47Var2.f(qd5Var2.c());
                        u47Var2.e();
                        qd5Var2.a(u47Var2);
                        ih0Var2.i().put("isBuffering", qd5Var2);
                        qd5 qd5Var3 = new qd5(ih0Var2.m().a(), "currentStatus");
                        kd[] kdVarArr13 = {new kd(qd5Var3.c())};
                        h56Var4 = (h56) j56.a().get(Map.class);
                        if (h56Var4 == null) {
                            x93VarS4 = un2.s(Map.class);
                            if (x93VarS4 == null) {
                                x93VarS4 = un2.w(Map.class, null);
                            }
                            h56 h56Var82 = new h56(x93VarS4);
                            j56.a().put(Map.class, h56Var82);
                            h56Var4 = h56Var82;
                        }
                        u47 u47Var3 = new u47("get", kdVarArr13, h56Var4, new tp(this, 19));
                        u47Var3.f(qd5Var3.c());
                        u47Var3.e();
                        qd5Var3.a(u47Var3);
                        ih0Var2.i().put("currentStatus", qd5Var3);
                        qd5 qd5Var4 = new qd5(ih0Var2.m().a(), "isAudioSamplingSupported");
                        kd[] kdVarArr14 = {new kd(qd5Var4.c())};
                        h56Var5 = (h56) j56.a().get(Boolean.class);
                        if (h56Var5 == null) {
                            x93VarS5 = un2.s(Boolean.class);
                            if (x93VarS5 == null) {
                                x93VarS5 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var83 = new h56(x93VarS5);
                            j56.a().put(Boolean.class, h56Var83);
                            h56Var5 = h56Var83;
                        }
                        u47 u47Var4 = new u47("get", kdVarArr14, h56Var5, new pi(19));
                        u47Var4.f(qd5Var4.c());
                        u47Var4.e();
                        qd5Var4.a(u47Var4);
                        ih0Var2.i().put("isAudioSamplingSupported", qd5Var4);
                        qd5 qd5Var5 = new qd5(ih0Var2.m().a(), "loop");
                        kd[] kdVarArr15 = {new kd(qd5Var5.c())};
                        h56Var6 = (h56) j56.a().get(Boolean.class);
                        if (h56Var6 == null) {
                            x93VarS6 = un2.s(Boolean.class);
                            if (x93VarS6 == null) {
                                x93VarS6 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var84 = new h56(x93VarS6);
                            j56.a().put(Boolean.class, h56Var84);
                            h56Var6 = h56Var84;
                        }
                        u47 u47Var5 = new u47("get", kdVarArr15, h56Var6, new tp(this, 20));
                        u47Var5.f(qd5Var5.c());
                        u47Var5.e();
                        qd5Var5.a(u47Var5);
                        ih0Var2.i().put("loop", qd5Var5);
                        kd kdVar129 = new kd(qd5Var5.c());
                        Map map15 = od.a;
                        kdVar11 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar11 == null) {
                            try {
                                objF15 = new lh7(q40.H(kz4.k), up.F);
                            } catch (Throwable th27) {
                                objF15 = tn2.f(th27);
                            }
                            if (a56.b(objF15)) {
                                objF15 = null;
                            }
                            lh7VarG10 = (lh7) objF15;
                            if (lh7VarG10 != null) {
                                lh7VarG10 = x78.G(iz5.d(cls32));
                            }
                            kdVar11 = new kd(lh7VarG10, null);
                        }
                        kd[] kdVarArr16 = {kdVar129, kdVar11};
                        h56Var7 = (h56) j56.a().get(Unit.class);
                        if (h56Var7 == null) {
                            x93VarS7 = un2.s(Unit.class);
                            if (x93VarS7 == null) {
                                x93VarS7 = un2.w(Unit.class, null);
                            }
                            h56 h56Var85 = new h56(x93VarS7);
                            j56.a().put(Unit.class, h56Var85);
                            h56Var7 = h56Var85;
                        }
                        u47 u47Var6 = new u47("set", kdVarArr16, h56Var7, new tp(this, 24));
                        u47Var6.f(qd5Var5.c());
                        u47Var6.e();
                        qd5Var5.b(u47Var6);
                        qd5 qd5Var6 = new qd5(ih0Var2.m().a(), "isLoaded");
                        kd[] kdVarArr17 = {new kd(qd5Var6.c())};
                        h56Var8 = (h56) j56.a().get(Boolean.class);
                        if (h56Var8 == null) {
                            x93VarS8 = un2.s(Boolean.class);
                            if (x93VarS8 == null) {
                                x93VarS8 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var86 = new h56(x93VarS8);
                            j56.a().put(Boolean.class, h56Var86);
                            h56Var8 = h56Var86;
                        }
                        u47 u47Var7 = new u47("get", kdVarArr17, h56Var8, new tp(this, 21));
                        u47Var7.f(qd5Var6.c());
                        u47Var7.e();
                        qd5Var6.a(u47Var7);
                        ih0Var2.i().put("isLoaded", qd5Var6);
                        qd5 qd5Var7 = new qd5(ih0Var2.m().a(), "playing");
                        kd[] kdVarArr18 = {new kd(qd5Var7.c())};
                        h56Var9 = (h56) j56.a().get(Boolean.class);
                        if (h56Var9 == null) {
                            x93VarS9 = un2.s(Boolean.class);
                            if (x93VarS9 == null) {
                                x93VarS9 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var87 = new h56(x93VarS9);
                            j56.a().put(Boolean.class, h56Var87);
                            h56Var9 = h56Var87;
                        }
                        u47 u47Var8 = new u47("get", kdVarArr18, h56Var9, new tp(this, 22));
                        u47Var8.f(qd5Var7.c());
                        u47Var8.e();
                        qd5Var7.a(u47Var8);
                        ih0Var2.i().put("playing", qd5Var7);
                        qd5 qd5Var8 = new qd5(ih0Var2.m().a(), "paused");
                        kd[] kdVarArr19 = {new kd(qd5Var8.c())};
                        h56Var10 = (h56) j56.a().get(Boolean.class);
                        if (h56Var10 == null) {
                            x93VarS10 = un2.s(Boolean.class);
                            if (x93VarS10 == null) {
                                x93VarS10 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var88 = new h56(x93VarS10);
                            j56.a().put(Boolean.class, h56Var88);
                            h56Var10 = h56Var88;
                        }
                        u47 u47Var9 = new u47("get", kdVarArr19, h56Var10, new tp(this, 23));
                        u47Var9.f(qd5Var8.c());
                        u47Var9.e();
                        qd5Var8.a(u47Var9);
                        ih0Var2.i().put("paused", qd5Var8);
                        qd5 qd5Var9 = new qd5(ih0Var2.m().a(), "muted");
                        kd[] kdVarArr20 = {new kd(qd5Var9.c())};
                        h56Var11 = (h56) j56.a().get(Boolean.class);
                        if (h56Var11 == null) {
                            x93VarS11 = un2.s(Boolean.class);
                            if (x93VarS11 == null) {
                                x93VarS11 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var89 = new h56(x93VarS11);
                            j56.a().put(Boolean.class, h56Var89);
                            h56Var11 = h56Var89;
                        }
                        u47 u47Var10 = new u47("get", kdVarArr20, h56Var11, new pi(20));
                        u47Var10.f(qd5Var9.c());
                        u47Var10.e();
                        qd5Var9.a(u47Var10);
                        ih0Var2.i().put("muted", qd5Var9);
                        kd kdVar130 = new kd(qd5Var9.c());
                        Map map16 = od.a;
                        kdVar12 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                        if (kdVar12 == null) {
                            try {
                                objF16 = new lh7(q40.H(kz4.l), up.G);
                            } catch (Throwable th28) {
                                objF16 = tn2.f(th28);
                            }
                            if (a56.b(objF16)) {
                                objF16 = null;
                            }
                            lh7VarG11 = (lh7) objF16;
                            if (lh7VarG11 != null) {
                                lh7VarG11 = x78.G(iz5.b(Boolean.class));
                            }
                            kdVar12 = new kd(lh7VarG11, null);
                        }
                        kd[] kdVarArr21 = {kdVar130, kdVar12};
                        h56Var12 = (h56) j56.a().get(Unit.class);
                        if (h56Var12 == null) {
                            x93VarS12 = un2.s(Unit.class);
                            if (x93VarS12 == null) {
                                x93VarS12 = un2.w(Unit.class, null);
                            }
                            h56 h56Var90 = new h56(x93VarS12);
                            j56.a().put(Unit.class, h56Var90);
                            h56Var12 = h56Var90;
                        }
                        u47 u47Var11 = new u47("set", kdVarArr21, h56Var12, new pi(21));
                        u47Var11.f(qd5Var9.c());
                        u47Var11.e();
                        qd5Var9.b(u47Var11);
                        qd5 qd5Var10 = new qd5(ih0Var2.m().a(), "shouldCorrectPitch");
                        kd[] kdVarArr22 = {new kd(qd5Var10.c())};
                        h56Var13 = (h56) j56.a().get(Boolean.class);
                        if (h56Var13 == null) {
                            x93VarS13 = un2.s(Boolean.class);
                            if (x93VarS13 == null) {
                                x93VarS13 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var91 = new h56(x93VarS13);
                            j56.a().put(Boolean.class, h56Var91);
                            h56Var13 = h56Var91;
                        }
                        u47 u47Var12 = new u47("get", kdVarArr22, h56Var13, new pi(17));
                        u47Var12.f(qd5Var10.c());
                        u47Var12.e();
                        qd5Var10.a(u47Var12);
                        ih0Var2.i().put("shouldCorrectPitch", qd5Var10);
                        kd kdVar131 = new kd(qd5Var10.c());
                        Map map17 = od.a;
                        kdVar13 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar13 == null) {
                            try {
                                objF17 = new lh7(q40.H(kz4.k), up.H);
                            } catch (Throwable th29) {
                                objF17 = tn2.f(th29);
                            }
                            if (a56.b(objF17)) {
                                objF17 = null;
                            }
                            lh7VarG12 = (lh7) objF17;
                            if (lh7VarG12 != null) {
                                lh7VarG12 = x78.G(iz5.d(cls32));
                            }
                            kdVar13 = new kd(lh7VarG12, null);
                        }
                        kd[] kdVarArr23 = {kdVar131, kdVar13};
                        h56Var14 = (h56) j56.a().get(Unit.class);
                        if (h56Var14 == null) {
                            x93VarS14 = un2.s(Unit.class);
                            if (x93VarS14 == null) {
                                x93VarS14 = un2.w(Unit.class, null);
                            }
                            h56 h56Var92 = new h56(x93VarS14);
                            j56.a().put(Unit.class, h56Var92);
                            h56Var14 = h56Var92;
                        }
                        u47 u47Var13 = new u47("set", kdVarArr23, h56Var14, new pi(22));
                        u47Var13.f(qd5Var10.c());
                        u47Var13.e();
                        qd5Var10.b(u47Var13);
                        qd5 qd5Var11 = new qd5(ih0Var2.m().a(), "currentTime");
                        kd[] kdVarArr24 = {new kd(qd5Var11.c())};
                        h56Var15 = (h56) j56.a().get(Double.class);
                        if (h56Var15 == null) {
                            x93VarS15 = un2.s(Double.class);
                            if (x93VarS15 == null) {
                                x93VarS15 = un2.w(Double.class, null);
                            }
                            h56 h56Var93 = new h56(x93VarS15);
                            j56.a().put(Double.class, h56Var93);
                            h56Var15 = h56Var93;
                        }
                        u47 u47Var14 = new u47("get", kdVarArr24, h56Var15, new tp(this, 14));
                        u47Var14.f(qd5Var11.c());
                        u47Var14.e();
                        qd5Var11.a(u47Var14);
                        ih0Var2.i().put("currentTime", qd5Var11);
                        qd5 qd5Var12 = new qd5(ih0Var2.m().a(), "duration");
                        kd[] kdVarArr25 = {new kd(qd5Var12.c())};
                        h56Var16 = (h56) j56.a().get(Double.class);
                        if (h56Var16 == null) {
                            x93VarS16 = un2.s(Double.class);
                            if (x93VarS16 == null) {
                                x93VarS16 = un2.w(Double.class, null);
                            }
                            h56 h56Var94 = new h56(x93VarS16);
                            j56.a().put(Double.class, h56Var94);
                            h56Var16 = h56Var94;
                        }
                        u47 u47Var15 = new u47("get", kdVarArr25, h56Var16, new tp(this, 15));
                        u47Var15.f(qd5Var12.c());
                        u47Var15.e();
                        qd5Var12.a(u47Var15);
                        ih0Var2.i().put("duration", qd5Var12);
                        qd5 qd5Var13 = new qd5(ih0Var2.m().a(), "playbackRate");
                        kd[] kdVarArr26 = {new kd(qd5Var13.c())};
                        h56Var17 = (h56) j56.a().get(Float.class);
                        if (h56Var17 == null) {
                            x93VarS17 = un2.s(Float.class);
                            if (x93VarS17 == null) {
                                x93VarS17 = un2.w(Float.class, null);
                            }
                            h56 h56Var95 = new h56(x93VarS17);
                            j56.a().put(Float.class, h56Var95);
                            h56Var17 = h56Var95;
                        }
                        u47 u47Var16 = new u47("get", kdVarArr26, h56Var17, new tp(this, 16));
                        u47Var16.f(qd5Var13.c());
                        u47Var16.e();
                        qd5Var13.a(u47Var16);
                        ih0Var2.i().put("playbackRate", qd5Var13);
                        qd5 qd5Var14 = new qd5(ih0Var2.m().a(), "volume");
                        kd[] kdVarArr27 = {new kd(qd5Var14.c())};
                        h56Var18 = (h56) j56.a().get(Float.class);
                        if (h56Var18 == null) {
                            x93VarS18 = un2.s(Float.class);
                            if (x93VarS18 == null) {
                                x93VarS18 = un2.w(Float.class, null);
                            }
                            h56 h56Var96 = new h56(x93VarS18);
                            j56.a().put(Float.class, h56Var96);
                            h56Var18 = h56Var96;
                        }
                        u47 u47Var17 = new u47("get", kdVarArr27, h56Var18, new tp(this, 17));
                        u47Var17.f(qd5Var14.c());
                        u47Var17.e();
                        qd5Var14.a(u47Var17);
                        ih0Var2.i().put("volume", qd5Var14);
                        kd kdVar132 = new kd(qd5Var14.c());
                        Map map18 = od.a;
                        kdVar14 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
                        if (kdVar14 == null) {
                            try {
                                objF18 = new lh7(q40.H(kz4.f), up.I);
                            } catch (Throwable th30) {
                                objF18 = tn2.f(th30);
                            }
                            if (a56.b(objF18)) {
                                objF18 = null;
                            }
                            lh7VarG13 = (lh7) objF18;
                            if (lh7VarG13 != null) {
                                lh7VarG13 = x78.G(iz5.b(Float.class));
                            }
                            kdVar14 = new kd(lh7VarG13, null);
                        }
                        kd[] kdVarArr28 = {kdVar132, kdVar14};
                        h56Var19 = (h56) j56.a().get(Unit.class);
                        if (h56Var19 == null) {
                            x93VarS19 = un2.s(Unit.class);
                            if (x93VarS19 == null) {
                                x93VarS19 = un2.w(Unit.class, null);
                            }
                            h56 h56Var97 = new h56(x93VarS19);
                            j56.a().put(Unit.class, h56Var97);
                            h56Var19 = h56Var97;
                        }
                        u47 u47Var18 = new u47("set", kdVarArr28, h56Var19, new pi(23));
                        u47Var18.f(qd5Var14.c());
                        u47Var18.e();
                        qd5Var14.b(u47Var18);
                        ih7VarH2 = ih0Var2.h();
                        Map map19 = od.a;
                        kdVar15 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar15 == null) {
                            try {
                                objF94 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.a0);
                            } catch (Throwable th31) {
                                objF94 = tn2.f(th31);
                            }
                            if (a56.b(objF94)) {
                                objF94 = null;
                            }
                            lh7VarG89 = (lh7) objF94;
                            if (lh7VarG89 != null) {
                                lh7VarG89 = x78.G(iz5.d(cls2));
                            }
                            kdVar15 = new kd(lh7VarG89, ih7VarH2);
                        }
                        kd[] kdVarArr29 = {kdVar15};
                        h56Var20 = (h56) j56.a().get(Unit.class);
                        if (h56Var20 == null) {
                            x93VarS20 = un2.s(Unit.class);
                            if (x93VarS20 == null) {
                                x93VarS20 = un2.w(Unit.class, null);
                            }
                            h56 h56Var98 = new h56(x93VarS20);
                            j56.a().put(Unit.class, h56Var98);
                            h56Var20 = h56Var98;
                        }
                        ih0Var2.j().put("play", new u47("play", kdVarArr29, h56Var20, new tp(this, 11)));
                        ih7VarH3 = ih0Var2.h();
                        Map map20 = od.a;
                        kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar16 == null) {
                            try {
                                objF93 = new lh7(q40.H(kz4.a(cls2, false, null)), up.A);
                            } catch (Throwable th32) {
                                objF93 = tn2.f(th32);
                            }
                            if (a56.b(objF93)) {
                                objF93 = null;
                            }
                            lh7VarG88 = (lh7) objF93;
                            if (lh7VarG88 != null) {
                                lh7VarG88 = x78.G(iz5.d(cls2));
                            }
                            kdVar16 = new kd(lh7VarG88, ih7VarH3);
                        }
                        kd[] kdVarArr30 = {kdVar16};
                        h56Var21 = (h56) j56.a().get(Unit.class);
                        if (h56Var21 == null) {
                            x93VarS21 = un2.s(Unit.class);
                            if (x93VarS21 == null) {
                                x93VarS21 = un2.w(Unit.class, null);
                            }
                            h56 h56Var99 = new h56(x93VarS21);
                            j56.a().put(Unit.class, h56Var99);
                            h56Var21 = h56Var99;
                        }
                        ih0Var2.j().put("pause", new u47("pause", kdVarArr30, h56Var21, new tp(this, 12)));
                        ih7VarH4 = ih0Var2.h();
                        Map map21 = od.a;
                        kdVar17 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar17 != null) {
                            kdVar18 = kdVar17;
                        } else {
                            try {
                                objF19 = new lh7(q40.H(kz4.a(cls2, false, null)), up.B);
                            } catch (Throwable th33) {
                                objF19 = tn2.f(th33);
                            }
                            if (a56.b(objF19)) {
                                objF19 = null;
                            }
                            lh7VarG14 = (lh7) objF19;
                            if (lh7VarG14 != null) {
                                lh7VarG14 = x78.G(iz5.d(cls2));
                            }
                            kdVar18 = new kd(lh7VarG14, ih7VarH4);
                        }
                        Map map22 = od.a;
                        kdVar19 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.TRUE));
                        if (kdVar19 == null) {
                            try {
                                objF20 = new lh7(q40.H(kz4.a(cls, true, nr.a)), up.C);
                            } catch (Throwable th34) {
                                objF20 = tn2.f(th34);
                            }
                            if (a56.b(objF20)) {
                                objF20 = null;
                            }
                            lh7VarG15 = (lh7) objF20;
                            if (lh7VarG15 != null) {
                                lh7VarG15 = x78.G(iz5.b(cls));
                            }
                            kdVar19 = new kd(lh7VarG15, ih7VarH4);
                        }
                        kd[] kdVarArr31 = {kdVar18, kdVar19};
                        h56Var22 = (h56) j56.a().get(Unit.class);
                        if (h56Var22 == null) {
                            x93VarS22 = un2.s(Unit.class);
                            if (x93VarS22 == null) {
                                x93VarS22 = un2.w(Unit.class, null);
                            }
                            h56 h56Var100 = new h56(x93VarS22);
                            j56.a().put(Unit.class, h56Var100);
                            h56Var22 = h56Var100;
                        }
                        ih0Var2.j().put("replace", new u47("replace", kdVarArr31, h56Var22, new tp(this, 13)));
                        ih7VarH5 = ih0Var2.h();
                        Map map23 = od.a;
                        kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar20 != null) {
                            kdVar21 = kdVar20;
                        } else {
                            try {
                                objF21 = new lh7(q40.H(kz4.a(cls2, false, null)), up.D);
                            } catch (Throwable th35) {
                                objF21 = tn2.f(th35);
                            }
                            if (a56.b(objF21)) {
                                objF21 = null;
                            }
                            lh7VarG16 = (lh7) objF21;
                            if (lh7VarG16 != null) {
                                lh7VarG16 = x78.G(iz5.d(cls2));
                            }
                            kdVar21 = new kd(lh7VarG16, ih7VarH5);
                        }
                        Map map24 = od.a;
                        kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar22 != null) {
                            kdVar23 = kdVar22;
                        } else {
                            try {
                                objF22 = new lh7(q40.H(kz4.k), up.E);
                            } catch (Throwable th36) {
                                objF22 = tn2.f(th36);
                            }
                            if (a56.b(objF22)) {
                                objF22 = null;
                            }
                            lh7VarG17 = (lh7) objF22;
                            if (lh7VarG17 != null) {
                                lh7VarG17 = x78.G(iz5.d(cls32));
                            }
                            kdVar23 = new kd(lh7VarG17, ih7VarH5);
                        }
                        Map map25 = od.a;
                        kdVar24 = (kd) od.a().get(new Pair(iz5.a(expo.modules.audio.Metadata.class), Boolean.TRUE));
                        if (kdVar24 != null) {
                            cls3 = expo.modules.audio.Metadata.class;
                            str = "set";
                        } else {
                            try {
                                cls3 = expo.modules.audio.Metadata.class;
                                try {
                                    str = "set";
                                    try {
                                        objF23 = new lh7(q40.H(kz4.a(cls3, true, gd4.a)), sp.T);
                                    } catch (Throwable th37) {
                                        th2 = th37;
                                        objF23 = tn2.f(th2);
                                    }
                                } catch (Throwable th38) {
                                    th2 = th38;
                                    str = "set";
                                    objF23 = tn2.f(th2);
                                    if (a56.b(objF23)) {
                                        objF23 = null;
                                    }
                                    lh7VarG18 = (lh7) objF23;
                                    if (lh7VarG18 == null) {
                                        lh7VarG18 = x78.G(iz5.b(cls3));
                                    }
                                    kdVar24 = new kd(lh7VarG18, ih7VarH5);
                                    kd kdVar133 = kdVar24;
                                    Map map26 = od.a;
                                    cls4 = cls;
                                    kdVar25 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                                    if (kdVar25 == null) {
                                        try {
                                            try {
                                                em5 em5VarH = q40.H(kz4.a(cls29, true, so.a));
                                                cls29 = cls29;
                                                objF24 = new lh7(em5VarH, sp.U);
                                            } catch (Throwable th39) {
                                                th3 = th39;
                                                cls29 = cls29;
                                                objF24 = tn2.f(th3);
                                            }
                                        } catch (Throwable th40) {
                                            th3 = th40;
                                        }
                                        if (a56.b(objF24)) {
                                            objF24 = null;
                                        }
                                        lh7VarG19 = (lh7) objF24;
                                        if (lh7VarG19 == null) {
                                            lh7VarG19 = x78.G(iz5.b(cls29));
                                        }
                                        kdVar25 = new kd(lh7VarG19, ih7VarH5);
                                    }
                                    kd[] kdVarArr32 = {kdVar21, kdVar23, kdVar133, kdVar25};
                                    h56Var23 = (h56) j56.a().get(Unit.class);
                                    if (h56Var23 == null) {
                                        x93VarS23 = un2.s(Unit.class);
                                        if (x93VarS23 == null) {
                                            x93VarS23 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var101 = new h56(x93VarS23);
                                        j56.a().put(Unit.class, h56Var101);
                                        h56Var23 = h56Var101;
                                    }
                                    ih0Var2.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr32, h56Var23, new tp(this, 5)));
                                    ih7VarH6 = ih0Var2.h();
                                    Map map27 = od.a;
                                    kdVar26 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar26 != null) {
                                        kdVar27 = kdVar26;
                                    } else {
                                        try {
                                            objF25 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.V);
                                        } catch (Throwable th41) {
                                            objF25 = tn2.f(th41);
                                        }
                                        if (a56.b(objF25)) {
                                            objF25 = null;
                                        }
                                        lh7VarG20 = (lh7) objF25;
                                        if (lh7VarG20 == null) {
                                            lh7VarG20 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar27 = new kd(lh7VarG20, ih7VarH6);
                                    }
                                    Map map28 = od.a;
                                    kdVar28 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
                                    if (kdVar28 == null) {
                                        try {
                                            objF26 = new lh7(q40.H(kz4.a(cls3, false, gd4.a)), sp.W);
                                        } catch (Throwable th42) {
                                            objF26 = tn2.f(th42);
                                        }
                                        if (a56.b(objF26)) {
                                            objF26 = null;
                                        }
                                        lh7VarG21 = (lh7) objF26;
                                        if (lh7VarG21 == null) {
                                            lh7VarG21 = x78.G(iz5.d(cls3));
                                        }
                                        kdVar28 = new kd(lh7VarG21, ih7VarH6);
                                    }
                                    kd[] kdVarArr33 = {kdVar27, kdVar28};
                                    h56Var24 = (h56) j56.a().get(Unit.class);
                                    if (h56Var24 == null) {
                                        x93VarS24 = un2.s(Unit.class);
                                        if (x93VarS24 == null) {
                                            x93VarS24 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var102 = new h56(x93VarS24);
                                        j56.a().put(Unit.class, h56Var102);
                                        h56Var24 = h56Var102;
                                    }
                                    ih0Var2.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr33, h56Var24, new tp(this, 6)));
                                    ih7VarH7 = ih0Var2.h();
                                    Map map29 = od.a;
                                    kdVar29 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar29 == null) {
                                        try {
                                            objF92 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.X);
                                        } catch (Throwable th43) {
                                            objF92 = tn2.f(th43);
                                        }
                                        if (a56.b(objF92)) {
                                            objF92 = null;
                                        }
                                        lh7VarG87 = (lh7) objF92;
                                        if (lh7VarG87 == null) {
                                            lh7VarG87 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar29 = new kd(lh7VarG87, ih7VarH7);
                                    }
                                    kd[] kdVarArr34 = {kdVar29};
                                    h56Var25 = (h56) j56.a().get(Unit.class);
                                    if (h56Var25 == null) {
                                        x93VarS25 = un2.s(Unit.class);
                                        if (x93VarS25 == null) {
                                            x93VarS25 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var103 = new h56(x93VarS25);
                                        j56.a().put(Unit.class, h56Var103);
                                        h56Var25 = h56Var103;
                                    }
                                    ih0Var2.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr34, h56Var25, new tp(this, 7)));
                                    ih7VarH8 = ih0Var2.h();
                                    Map map30 = od.a;
                                    kdVar30 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar30 != null) {
                                        kdVar31 = kdVar30;
                                    } else {
                                        try {
                                            objF27 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.Y);
                                        } catch (Throwable th44) {
                                            objF27 = tn2.f(th44);
                                        }
                                        if (a56.b(objF27)) {
                                            objF27 = null;
                                        }
                                        lh7VarG22 = (lh7) objF27;
                                        if (lh7VarG22 == null) {
                                            lh7VarG22 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar31 = new kd(lh7VarG22, ih7VarH8);
                                    }
                                    Map map31 = od.a;
                                    kdVar32 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                                    if (kdVar32 == null) {
                                        try {
                                            objF28 = new lh7(q40.H(kz4.k), sp.Z);
                                        } catch (Throwable th45) {
                                            objF28 = tn2.f(th45);
                                        }
                                        if (a56.b(objF28)) {
                                            objF28 = null;
                                        }
                                        lh7VarG23 = (lh7) objF28;
                                        if (lh7VarG23 == null) {
                                            lh7VarG23 = x78.G(iz5.d(cls32));
                                        }
                                        kdVar32 = new kd(lh7VarG23, ih7VarH8);
                                    }
                                    kd[] kdVarArr35 = {kdVar31, kdVar32};
                                    h56Var26 = (h56) j56.a().get(Unit.class);
                                    if (h56Var26 == null) {
                                        x93VarS26 = un2.s(Unit.class);
                                        if (x93VarS26 == null) {
                                            x93VarS26 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var104 = new h56(x93VarS26);
                                        j56.a().put(Unit.class, h56Var104);
                                        h56Var26 = h56Var104;
                                    }
                                    ih0Var2.j().put("setAudioSamplingEnabled", new u47("setAudioSamplingEnabled", kdVarArr35, h56Var26, new tp(this, 8)));
                                    ih7VarH9 = ih0Var2.h();
                                    Map map32 = od.a;
                                    kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar33 != null) {
                                        kdVar34 = kdVar33;
                                    } else {
                                        try {
                                            objF29 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.K);
                                        } catch (Throwable th46) {
                                            objF29 = tn2.f(th46);
                                        }
                                        if (a56.b(objF29)) {
                                            objF29 = null;
                                        }
                                        lh7VarG24 = (lh7) objF29;
                                        if (lh7VarG24 == null) {
                                            lh7VarG24 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar34 = new kd(lh7VarG24, ih7VarH9);
                                    }
                                    Map map33 = od.a;
                                    kdVar35 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                                    if (kdVar35 != null) {
                                        kdVar36 = kdVar35;
                                    } else {
                                        try {
                                            objF30 = new lh7(q40.H(kz4.g), sp.L);
                                        } catch (Throwable th47) {
                                            objF30 = tn2.f(th47);
                                        }
                                        if (a56.b(objF30)) {
                                            objF30 = null;
                                        }
                                        lh7VarG25 = (lh7) objF30;
                                        if (lh7VarG25 == null) {
                                            lh7VarG25 = x78.G(iz5.d(cls33));
                                        }
                                        kdVar36 = new kd(lh7VarG25, ih7VarH9);
                                    }
                                    Map map34 = od.a;
                                    kdVar37 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                                    if (kdVar37 != null) {
                                        kdVar38 = kdVar37;
                                    } else {
                                        try {
                                            objF31 = new lh7(q40.H(kz4.h), sp.M);
                                        } catch (Throwable th48) {
                                            objF31 = tn2.f(th48);
                                        }
                                        if (a56.b(objF31)) {
                                            objF31 = null;
                                        }
                                        lh7VarG26 = (lh7) objF31;
                                        if (lh7VarG26 == null) {
                                            lh7VarG26 = x78.G(iz5.b(Double.class));
                                        }
                                        kdVar38 = new kd(lh7VarG26, ih7VarH9);
                                    }
                                    Map map35 = od.a;
                                    kdVar39 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                                    if (kdVar39 == null) {
                                        try {
                                            objF32 = new lh7(q40.H(kz4.h), sp.N);
                                        } catch (Throwable th49) {
                                            objF32 = tn2.f(th49);
                                        }
                                        if (a56.b(objF32)) {
                                            objF32 = null;
                                        }
                                        lh7VarG27 = (lh7) objF32;
                                        if (lh7VarG27 == null) {
                                            lh7VarG27 = x78.G(iz5.b(Double.class));
                                        }
                                        kdVar39 = new kd(lh7VarG27, ih7VarH9);
                                    }
                                    kdVarArr = new kd[]{kdVar34, kdVar36, kdVar38, kdVar39};
                                    piVar = new pi(16);
                                    if (t73.d(Unit.class, cls31)) {
                                        imVar6 = new j30("seekTo", kdVarArr, piVar, 3);
                                        cls7 = cls30;
                                        cls6 = cls33;
                                        cls5 = cls32;
                                    } else {
                                        cls5 = cls32;
                                        if (t73.d(Unit.class, cls5)) {
                                            imVar6 = new j30("seekTo", kdVarArr, piVar, 0);
                                            cls7 = cls30;
                                            cls6 = cls33;
                                        } else {
                                            cls6 = cls33;
                                            if (t73.d(Unit.class, cls6)) {
                                                imVar6 = new j30("seekTo", kdVarArr, piVar, 1);
                                                cls7 = cls30;
                                            } else {
                                                cls7 = cls30;
                                                if (t73.d(Unit.class, cls7)) {
                                                    imVar6 = new j30("seekTo", kdVarArr, piVar, 2);
                                                } else if (t73.d(Unit.class, String.class)) {
                                                    imVar6 = new j30("seekTo", kdVarArr, piVar, 4);
                                                } else {
                                                    imVar6 = new im("seekTo", kdVarArr, piVar, 1);
                                                }
                                            }
                                        }
                                    }
                                    ih0Var2.f().put("seekTo", imVar6);
                                    imVar6.g();
                                    ih7VarH10 = ih0Var2.h();
                                    Map map36 = od.a;
                                    kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar40 == null) {
                                        try {
                                            objF33 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.b0);
                                        } catch (Throwable th50) {
                                            objF33 = tn2.f(th50);
                                        }
                                        if (a56.b(objF33)) {
                                            objF33 = null;
                                        }
                                        lh7VarG28 = (lh7) objF33;
                                        if (lh7VarG28 == null) {
                                            lh7VarG28 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar40 = new kd(lh7VarG28, ih7VarH10);
                                    }
                                    kd kdVar134 = kdVar40;
                                    Map map37 = od.a;
                                    cls8 = cls3;
                                    kdVar41 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                                    if (kdVar41 == null) {
                                        try {
                                            objF34 = new lh7(q40.H(kz4.e), up.y);
                                        } catch (Throwable th51) {
                                            objF34 = tn2.f(th51);
                                        }
                                        if (a56.b(objF34)) {
                                            objF34 = null;
                                        }
                                        lh7VarG29 = (lh7) objF34;
                                        if (lh7VarG29 == null) {
                                            lh7VarG29 = x78.G(iz5.d(cls7));
                                        }
                                        kdVar41 = new kd(lh7VarG29, ih7VarH10);
                                    }
                                    kd[] kdVarArr36 = {kdVar134, kdVar41};
                                    h56Var27 = (h56) j56.a().get(wb3.class);
                                    if (h56Var27 == null) {
                                        x93VarS27 = un2.s(wb3.class);
                                        if (x93VarS27 == null) {
                                            x93VarS27 = un2.w(wb3.class, null);
                                        }
                                        h56 h56Var105 = new h56(x93VarS27);
                                        j56.a().put(wb3.class, h56Var105);
                                        h56Var27 = h56Var105;
                                    }
                                    ih0Var2.j().put("setPlaybackRate", new u47("setPlaybackRate", kdVarArr36, h56Var27, new tp(this, 9)));
                                    ih7VarH11 = ih0Var2.h();
                                    Map map38 = od.a;
                                    kdVar42 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                                    if (kdVar42 == null) {
                                        try {
                                            objF91 = new lh7(q40.H(kz4.a(cls2, false, null)), up.z);
                                        } catch (Throwable th52) {
                                            objF91 = tn2.f(th52);
                                        }
                                        if (a56.b(objF91)) {
                                            objF91 = null;
                                        }
                                        lh7VarG86 = (lh7) objF91;
                                        if (lh7VarG86 == null) {
                                            lh7VarG86 = x78.G(iz5.d(cls2));
                                        }
                                        kdVar42 = new kd(lh7VarG86, ih7VarH11);
                                    }
                                    kd[] kdVarArr37 = {kdVar42};
                                    h56Var28 = (h56) j56.a().get(Unit.class);
                                    if (h56Var28 == null) {
                                        x93VarS28 = un2.s(Unit.class);
                                        if (x93VarS28 == null) {
                                            x93VarS28 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var106 = new h56(x93VarS28);
                                        j56.a().put(Unit.class, h56Var106);
                                        h56Var28 = h56Var106;
                                    }
                                    ih0Var2.j().put("remove", new u47("remove", kdVarArr37, h56Var28, new tp(this, 10)));
                                    lf4Var.n().add(ih0Var2.l());
                                    nh3VarA2 = iz5.a(AudioRecorder.class);
                                    hf4VarP2 = lf4Var.p();
                                    if (hf4VarP2 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    mh appContext2 = hf4VarP2.getAppContext();
                                    String simpleName2 = yh7.q(nh3VarA2).getSimpleName();
                                    Map map39 = od.a;
                                    kdVar43 = (kd) od.a().get(new Pair(iz5.a(AudioRecorder.class), Boolean.FALSE));
                                    if (kdVar43 != null) {
                                        kdVar44 = kdVar43;
                                        cls9 = AudioRecorder.class;
                                    } else {
                                        cls9 = AudioRecorder.class;
                                        try {
                                            objF35 = new lh7(q40.H(kz4.a(cls9, false, null)), op.D);
                                        } catch (Throwable th53) {
                                            objF35 = tn2.f(th53);
                                        }
                                        if (a56.b(objF35)) {
                                            objF35 = null;
                                        }
                                        lh7VarG30 = (lh7) objF35;
                                        if (lh7VarG30 == null) {
                                            lh7VarG30 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar44 = new kd(lh7VarG30, null);
                                    }
                                    ih0Var = new ih0(appContext2, simpleName2, nh3VarA2, kdVar44, lf4Var.h());
                                    ih7VarH12 = ih0Var.h();
                                    Map map40 = od.a;
                                    kdVar45 = (kd) od.a().get(new Pair(iz5.a(RecordingOptions.class), Boolean.FALSE));
                                    if (kdVar45 != null) {
                                        cls10 = RecordingOptions.class;
                                    } else {
                                        try {
                                            cls10 = RecordingOptions.class;
                                            try {
                                                objF36 = new lh7(q40.H(kz4.a(cls10, false, gw5.a)), up.L);
                                            } catch (Throwable th54) {
                                                th4 = th54;
                                                objF36 = tn2.f(th4);
                                            }
                                        } catch (Throwable th55) {
                                            th4 = th55;
                                            cls10 = RecordingOptions.class;
                                        }
                                        if (a56.b(objF36)) {
                                            objF36 = null;
                                        }
                                        lh7VarG31 = (lh7) objF36;
                                        if (lh7VarG31 == null) {
                                            lh7VarG31 = x78.G(iz5.d(cls10));
                                        }
                                        kdVar45 = new kd(lh7VarG31, ih7VarH12);
                                    }
                                    kd[] kdVarArr38 = {kdVar45};
                                    h56Var29 = (h56) j56.a().get(Object.class);
                                    if (h56Var29 == null) {
                                        x93VarS29 = un2.s(Object.class);
                                        if (x93VarS29 == null) {
                                            x93VarS29 = un2.w(Object.class, null);
                                        }
                                        h56 h56Var107 = new h56(x93VarS29);
                                        j56.a().put(Object.class, h56Var107);
                                        h56Var29 = h56Var107;
                                    }
                                    cls11 = cls7;
                                    ih0Var.n(new u47("constructor", kdVarArr38, h56Var29, new tp(this, 27)));
                                    qd5 qd5Var15 = new qd5(ih0Var.m().a(), "id");
                                    kd[] kdVarArr39 = {new kd(qd5Var15.c())};
                                    h56Var30 = (h56) j56.a().get(String.class);
                                    if (h56Var30 != null) {
                                        cls6 = cls6;
                                    } else {
                                        x93VarS30 = un2.s(String.class);
                                        if (x93VarS30 == null) {
                                            x93VarS30 = un2.w(String.class, null);
                                        }
                                        h56 h56Var108 = new h56(x93VarS30);
                                        j56.a().put(String.class, h56Var108);
                                        h56Var30 = h56Var108;
                                    }
                                    cls12 = cls5;
                                    u47 u47Var19 = new u47("get", kdVarArr39, h56Var30, new pi(25));
                                    u47Var19.f(qd5Var15.c());
                                    u47Var19.e();
                                    qd5Var15.a(u47Var19);
                                    ih0Var.i().put("id", qd5Var15);
                                    qd5 qd5Var16 = new qd5(ih0Var.m().a(), "uri");
                                    kd[] kdVarArr40 = {new kd(qd5Var16.c())};
                                    h56Var31 = (h56) j56.a().get(String.class);
                                    if (h56Var31 == null) {
                                        x93VarS31 = un2.s(String.class);
                                        if (x93VarS31 == null) {
                                            x93VarS31 = un2.w(String.class, null);
                                        }
                                        h56 h56Var109 = new h56(x93VarS31);
                                        j56.a().put(String.class, h56Var109);
                                        h56Var31 = h56Var109;
                                    }
                                    u47 u47Var20 = new u47("get", kdVarArr40, h56Var31, new pi(26));
                                    u47Var20.f(qd5Var16.c());
                                    u47Var20.e();
                                    qd5Var16.a(u47Var20);
                                    ih0Var.i().put("uri", qd5Var16);
                                    qd5 qd5Var17 = new qd5(ih0Var.m().a(), "isRecording");
                                    kd[] kdVarArr41 = {new kd(qd5Var17.c())};
                                    h56Var32 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var32 == null) {
                                        x93VarS32 = un2.s(Boolean.class);
                                        if (x93VarS32 == null) {
                                            x93VarS32 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var110 = new h56(x93VarS32);
                                        j56.a().put(Boolean.class, h56Var110);
                                        h56Var32 = h56Var110;
                                    }
                                    u47 u47Var21 = new u47("get", kdVarArr41, h56Var32, new pi(27));
                                    u47Var21.f(qd5Var17.c());
                                    u47Var21.e();
                                    qd5Var17.a(u47Var21);
                                    ih0Var.i().put("isRecording", qd5Var17);
                                    qd5 qd5Var18 = new qd5(ih0Var.m().a(), "currentTime");
                                    kd[] kdVarArr42 = {new kd(qd5Var18.c())};
                                    h56Var33 = (h56) j56.a().get(Double.class);
                                    if (h56Var33 == null) {
                                        x93VarS33 = un2.s(Double.class);
                                        if (x93VarS33 == null) {
                                            x93VarS33 = un2.w(Double.class, null);
                                        }
                                        h56 h56Var111 = new h56(x93VarS33);
                                        j56.a().put(Double.class, h56Var111);
                                        h56Var33 = h56Var111;
                                    }
                                    u47 u47Var22 = new u47("get", kdVarArr42, h56Var33, new pi(28));
                                    u47Var22.f(qd5Var18.c());
                                    u47Var22.e();
                                    qd5Var18.a(u47Var22);
                                    ih0Var.i().put("currentTime", qd5Var18);
                                    em emVarA4 = ih0Var.a("prepareToRecordAsync");
                                    String strB3 = emVarA4.b();
                                    ih7VarA2 = emVarA4.a();
                                    Map map41 = od.a;
                                    kdVar46 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar46 == null) {
                                        try {
                                            objF37 = new lh7(q40.H(kz4.a(cls9, false, null)), up.M);
                                        } catch (Throwable th56) {
                                            objF37 = tn2.f(th56);
                                        }
                                        if (a56.b(objF37)) {
                                            objF37 = null;
                                        }
                                        lh7VarG32 = (lh7) objF37;
                                        if (lh7VarG32 == null) {
                                            lh7VarG32 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar46 = new kd(lh7VarG32, ih7VarA2);
                                    }
                                    kd kdVar135 = kdVar46;
                                    Map map42 = od.a;
                                    kdVar47 = (kd) od.a().get(new Pair(iz5.a(cls10), Boolean.TRUE));
                                    if (kdVar47 == null) {
                                        try {
                                            objF38 = new lh7(q40.H(kz4.a(cls10, true, gw5.a)), up.N);
                                        } catch (Throwable th57) {
                                            objF38 = tn2.f(th57);
                                        }
                                        if (a56.b(objF38)) {
                                            objF38 = null;
                                        }
                                        lh7VarG33 = (lh7) objF38;
                                        if (lh7VarG33 == null) {
                                            lh7VarG33 = x78.G(iz5.b(cls10));
                                        }
                                        kdVar47 = new kd(lh7VarG33, ih7VarA2);
                                    }
                                    emVarA4.c(new f47(strB3, new kd[]{kdVar135, kdVar47}, new pp(1, this, null)));
                                    ih7VarH13 = ih0Var.h();
                                    Map map43 = od.a;
                                    kdVar48 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar48 != null) {
                                        kdVar49 = kdVar48;
                                    } else {
                                        try {
                                            objF39 = new lh7(q40.H(kz4.a(cls9, false, null)), up.T);
                                        } catch (Throwable th58) {
                                            objF39 = tn2.f(th58);
                                        }
                                        if (a56.b(objF39)) {
                                            objF39 = null;
                                        }
                                        lh7VarG34 = (lh7) objF39;
                                        if (lh7VarG34 == null) {
                                            lh7VarG34 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar49 = new kd(lh7VarG34, ih7VarH13);
                                    }
                                    Map map44 = od.a;
                                    kdVar50 = (kd) od.a().get(new Pair(iz5.a(RecordOptions.class), Boolean.TRUE));
                                    if (kdVar50 == null) {
                                        try {
                                            cls13 = RecordOptions.class;
                                            try {
                                                objF40 = new lh7(q40.H(kz4.a(cls13, true, fw5.a)), up.U);
                                            } catch (Throwable th59) {
                                                th5 = th59;
                                                objF40 = tn2.f(th5);
                                            }
                                        } catch (Throwable th60) {
                                            th5 = th60;
                                            cls13 = RecordOptions.class;
                                        }
                                        if (a56.b(objF40)) {
                                            objF40 = null;
                                        }
                                        lh7VarG35 = (lh7) objF40;
                                        if (lh7VarG35 == null) {
                                            lh7VarG35 = x78.G(iz5.b(cls13));
                                        }
                                        kdVar50 = new kd(lh7VarG35, ih7VarH13);
                                    }
                                    kd[] kdVarArr43 = {kdVar49, kdVar50};
                                    h56Var34 = (h56) j56.a().get(Unit.class);
                                    if (h56Var34 == null) {
                                        x93VarS34 = un2.s(Unit.class);
                                        if (x93VarS34 == null) {
                                            x93VarS34 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var112 = new h56(x93VarS34);
                                        j56.a().put(Unit.class, h56Var112);
                                        h56Var34 = h56Var112;
                                    }
                                    ih0Var.j().put("record", new u47("record", kdVarArr43, h56Var34, new vp(this, 1)));
                                    ih7VarH14 = ih0Var.h();
                                    Map map45 = od.a;
                                    kdVar51 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar51 != null) {
                                        kdVar52 = kdVar51;
                                    } else {
                                        try {
                                            objF41 = new lh7(q40.H(kz4.a(cls9, false, null)), up.V);
                                        } catch (Throwable th61) {
                                            objF41 = tn2.f(th61);
                                        }
                                        if (a56.b(objF41)) {
                                            objF41 = null;
                                        }
                                        lh7VarG36 = (lh7) objF41;
                                        if (lh7VarG36 == null) {
                                            lh7VarG36 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar52 = new kd(lh7VarG36, ih7VarH14);
                                    }
                                    Map map46 = od.a;
                                    kdVar53 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                                    if (kdVar53 == null) {
                                        try {
                                            objF42 = new lh7(q40.H(kz4.g), up.W);
                                        } catch (Throwable th62) {
                                            objF42 = tn2.f(th62);
                                        }
                                        if (a56.b(objF42)) {
                                            objF42 = null;
                                        }
                                        lh7VarG37 = (lh7) objF42;
                                        if (lh7VarG37 == null) {
                                            lh7VarG37 = x78.G(iz5.d(cls6));
                                        }
                                        kdVar53 = new kd(lh7VarG37, ih7VarH14);
                                    }
                                    kd[] kdVarArr44 = {kdVar52, kdVar53};
                                    h56Var35 = (h56) j56.a().get(Unit.class);
                                    if (h56Var35 == null) {
                                        x93VarS35 = un2.s(Unit.class);
                                        if (x93VarS35 == null) {
                                            x93VarS35 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var113 = new h56(x93VarS35);
                                        j56.a().put(Unit.class, h56Var113);
                                        h56Var35 = h56Var113;
                                    }
                                    ih0Var.j().put("recordForDuration", new u47("recordForDuration", kdVarArr44, h56Var35, new vp(this, 2)));
                                    ih7VarH15 = ih0Var.h();
                                    Map map47 = od.a;
                                    kdVar54 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar54 == null) {
                                        try {
                                            objF90 = new lh7(q40.H(kz4.a(cls9, false, null)), up.X);
                                        } catch (Throwable th63) {
                                            objF90 = tn2.f(th63);
                                        }
                                        if (a56.b(objF90)) {
                                            objF90 = null;
                                        }
                                        lh7VarG85 = (lh7) objF90;
                                        if (lh7VarG85 == null) {
                                            lh7VarG85 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar54 = new kd(lh7VarG85, ih7VarH15);
                                    }
                                    kd[] kdVarArr45 = {kdVar54};
                                    h56Var36 = (h56) j56.a().get(Unit.class);
                                    if (h56Var36 == null) {
                                        x93VarS36 = un2.s(Unit.class);
                                        if (x93VarS36 == null) {
                                            x93VarS36 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var114 = new h56(x93VarS36);
                                        j56.a().put(Unit.class, h56Var114);
                                        h56Var36 = h56Var114;
                                    }
                                    ih0Var.j().put("pause", new u47("pause", kdVarArr45, h56Var36, new vp(this, 3)));
                                    obj2 = obj;
                                    if (t73.d(cls9, obj2)) {
                                        j30Var6 = new im("stop", new kd[0], new np(this, 5), 0);
                                        cls16 = cls11;
                                        cls15 = cls6;
                                        cls14 = cls12;
                                    } else {
                                        ih7VarH16 = ih0Var.h();
                                        Map map48 = od.a;
                                        kdVar55 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                        if (kdVar55 == null) {
                                            try {
                                                objF43 = new lh7(q40.H(kz4.a(cls9, false, null)), up.J);
                                            } catch (Throwable th64) {
                                                objF43 = tn2.f(th64);
                                            }
                                            if (a56.b(objF43)) {
                                                objF43 = null;
                                            }
                                            lh7VarG38 = (lh7) objF43;
                                            if (lh7VarG38 == null) {
                                                lh7VarG38 = x78.G(iz5.d(cls9));
                                            }
                                            kdVar55 = new kd(lh7VarG38, ih7VarH16);
                                        }
                                        kdVarArr2 = new kd[]{kdVar55};
                                        tpVar = new tp(this, 25);
                                        if (t73.d(Bundle.class, cls31)) {
                                            j30Var6 = new j30("stop", kdVarArr2, tpVar, 3);
                                            cls16 = cls11;
                                            cls15 = cls6;
                                            cls14 = cls12;
                                        } else {
                                            cls14 = cls12;
                                            if (t73.d(Bundle.class, cls14)) {
                                                str3 = "currentTime";
                                                str2 = "pause";
                                                j30Var6 = new j30("stop", kdVarArr2, tpVar, 0);
                                                cls16 = cls11;
                                                cls15 = cls6;
                                            } else {
                                                cls15 = cls6;
                                                if (t73.d(Bundle.class, cls15)) {
                                                    str2 = "pause";
                                                    str3 = "currentTime";
                                                    j30Var6 = new j30("stop", kdVarArr2, tpVar, 1);
                                                    cls16 = cls11;
                                                } else {
                                                    str2 = "pause";
                                                    cls16 = cls11;
                                                    if (t73.d(Bundle.class, cls16)) {
                                                        str3 = "currentTime";
                                                        j30Var6 = new j30("stop", kdVarArr2, tpVar, 2);
                                                    } else {
                                                        str3 = "currentTime";
                                                        if (t73.d(Bundle.class, String.class)) {
                                                            imVar7 = new j30("stop", kdVarArr2, tpVar, 4);
                                                        } else {
                                                            imVar7 = new im("stop", kdVarArr2, tpVar, 1);
                                                        }
                                                        j30Var6 = imVar7;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    ih0Var.f().put("stop", j30Var6);
                                    ih7VarH17 = ih0Var.h();
                                    Map map49 = od.a;
                                    kdVar56 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar56 == null) {
                                        try {
                                            objF89 = new lh7(q40.H(kz4.a(cls9, false, null)), up.Y);
                                        } catch (Throwable th65) {
                                            objF89 = tn2.f(th65);
                                        }
                                        if (a56.b(objF89)) {
                                            objF89 = null;
                                        }
                                        lh7VarG84 = (lh7) objF89;
                                        if (lh7VarG84 == null) {
                                            lh7VarG84 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar56 = new kd(lh7VarG84, ih7VarH17);
                                    }
                                    kd[] kdVarArr46 = {kdVar56};
                                    h56Var37 = (h56) j56.a().get(Bundle.class);
                                    if (h56Var37 == null) {
                                        x93VarS37 = un2.s(Bundle.class);
                                        if (x93VarS37 == null) {
                                            x93VarS37 = un2.w(Bundle.class, null);
                                        }
                                        h56 h56Var115 = new h56(x93VarS37);
                                        j56.a().put(Bundle.class, h56Var115);
                                        h56Var37 = h56Var115;
                                    }
                                    ih0Var.j().put("getStatus", new u47("getStatus", kdVarArr46, h56Var37, new pi(24)));
                                    if (t73.d(cls9, obj2)) {
                                        imVar9 = new im("getCurrentInput", new kd[0], new np(this, 6), 0);
                                    } else {
                                        ih7VarH18 = ih0Var.h();
                                        Map map50 = od.a;
                                        kdVar57 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                        if (kdVar57 == null) {
                                            try {
                                                objF44 = new lh7(q40.H(kz4.a(cls9, false, null)), up.K);
                                            } catch (Throwable th66) {
                                                objF44 = tn2.f(th66);
                                            }
                                            if (a56.b(objF44)) {
                                                objF44 = null;
                                            }
                                            lh7VarG39 = (lh7) objF44;
                                            if (lh7VarG39 == null) {
                                                lh7VarG39 = x78.G(iz5.d(cls9));
                                            }
                                            kdVar57 = new kd(lh7VarG39, ih7VarH18);
                                        }
                                        kdVarArr3 = new kd[]{kdVar57};
                                        tpVar2 = new tp(this, 26);
                                        if (t73.d(Bundle.class, cls31)) {
                                            imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 3);
                                        } else if (t73.d(Bundle.class, cls14)) {
                                            imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 0);
                                        } else if (t73.d(Bundle.class, cls15)) {
                                            imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 1);
                                        } else if (t73.d(Bundle.class, cls16)) {
                                            imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 2);
                                        } else if (t73.d(Bundle.class, String.class)) {
                                            imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 4);
                                        } else {
                                            imVar8 = new im("getCurrentInput", kdVarArr3, tpVar2, 1);
                                        }
                                        imVar9 = imVar8;
                                    }
                                    ih0Var.f().put("getCurrentInput", imVar9);
                                    ih7VarH19 = ih0Var.h();
                                    Map map51 = od.a;
                                    kdVar58 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar58 == null) {
                                        try {
                                            objF88 = new lh7(q40.H(kz4.a(cls9, false, null)), up.O);
                                        } catch (Throwable th67) {
                                            objF88 = tn2.f(th67);
                                        }
                                        if (a56.b(objF88)) {
                                            objF88 = null;
                                        }
                                        lh7VarG83 = (lh7) objF88;
                                        if (lh7VarG83 == null) {
                                            lh7VarG83 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar58 = new kd(lh7VarG83, ih7VarH19);
                                    }
                                    kd[] kdVarArr47 = {kdVar58};
                                    h56Var38 = (h56) j56.a().get(List.class);
                                    if (h56Var38 == null) {
                                        x93VarS38 = un2.s(List.class);
                                        if (x93VarS38 == null) {
                                            x93VarS38 = un2.w(List.class, null);
                                        }
                                        h56 h56Var116 = new h56(x93VarS38);
                                        j56.a().put(List.class, h56Var116);
                                        h56Var38 = h56Var116;
                                    }
                                    ih0Var.j().put("getAvailableInputs", new u47("getAvailableInputs", kdVarArr47, h56Var38, new tp(this, 28)));
                                    ih7VarH20 = ih0Var.h();
                                    Map map52 = od.a;
                                    kdVar59 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar59 != null) {
                                        kdVar60 = kdVar59;
                                    } else {
                                        try {
                                            objF45 = new lh7(q40.H(kz4.a(cls9, false, null)), up.P);
                                        } catch (Throwable th68) {
                                            objF45 = tn2.f(th68);
                                        }
                                        if (a56.b(objF45)) {
                                            objF45 = null;
                                        }
                                        lh7VarG40 = (lh7) objF45;
                                        if (lh7VarG40 == null) {
                                            lh7VarG40 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar60 = new kd(lh7VarG40, ih7VarH20);
                                    }
                                    Map map53 = od.a;
                                    kdVar61 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                                    if (kdVar61 == null) {
                                        try {
                                            objF46 = new lh7(q40.H(kz4.i), up.Q);
                                        } catch (Throwable th69) {
                                            objF46 = tn2.f(th69);
                                        }
                                        if (a56.b(objF46)) {
                                            objF46 = null;
                                        }
                                        lh7VarG41 = (lh7) objF46;
                                        if (lh7VarG41 == null) {
                                            lh7VarG41 = x78.G(iz5.d(String.class));
                                        }
                                        kdVar61 = new kd(lh7VarG41, ih7VarH20);
                                    }
                                    kd[] kdVarArr48 = {kdVar60, kdVar61};
                                    h56Var39 = (h56) j56.a().get(Unit.class);
                                    if (h56Var39 == null) {
                                        x93VarS39 = un2.s(Unit.class);
                                        if (x93VarS39 == null) {
                                            x93VarS39 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var117 = new h56(x93VarS39);
                                        j56.a().put(Unit.class, h56Var117);
                                        h56Var39 = h56Var117;
                                    }
                                    ih0Var.j().put("setInput", new u47("setInput", kdVarArr48, h56Var39, new tp(this, 29)));
                                    ih7VarH21 = ih0Var.h();
                                    Map map54 = od.a;
                                    kdVar62 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                                    if (kdVar62 != null) {
                                        kdVar63 = kdVar62;
                                    } else {
                                        try {
                                            objF47 = new lh7(q40.H(kz4.a(cls9, false, null)), up.R);
                                        } catch (Throwable th70) {
                                            objF47 = tn2.f(th70);
                                        }
                                        if (a56.b(objF47)) {
                                            objF47 = null;
                                        }
                                        lh7VarG42 = (lh7) objF47;
                                        if (lh7VarG42 == null) {
                                            lh7VarG42 = x78.G(iz5.d(cls9));
                                        }
                                        kdVar63 = new kd(lh7VarG42, ih7VarH21);
                                    }
                                    Map map55 = od.a;
                                    kdVar64 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                                    if (kdVar64 == null) {
                                        try {
                                            objF48 = new lh7(q40.H(kz4.g), up.S);
                                        } catch (Throwable th71) {
                                            objF48 = tn2.f(th71);
                                        }
                                        if (a56.b(objF48)) {
                                            objF48 = null;
                                        }
                                        lh7VarG43 = (lh7) objF48;
                                        if (lh7VarG43 == null) {
                                            lh7VarG43 = x78.G(iz5.d(cls15));
                                        }
                                        kdVar64 = new kd(lh7VarG43, ih7VarH21);
                                    }
                                    kd[] kdVarArr49 = {kdVar63, kdVar64};
                                    h56Var40 = (h56) j56.a().get(Unit.class);
                                    if (h56Var40 == null) {
                                        x93VarS40 = un2.s(Unit.class);
                                        if (x93VarS40 == null) {
                                            x93VarS40 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var118 = new h56(x93VarS40);
                                        j56.a().put(Unit.class, h56Var118);
                                        h56Var40 = h56Var118;
                                    }
                                    ih0Var.j().put("startRecordingAtTime", new u47("startRecordingAtTime", kdVarArr49, h56Var40, new vp(this, 0)));
                                    lf4Var.n().add(ih0Var.l());
                                    nh3VarA3 = iz5.a(AudioStream.class);
                                    hf4VarP3 = lf4Var.p();
                                    if (hf4VarP3 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    mh appContext3 = hf4VarP3.getAppContext();
                                    String simpleName3 = yh7.q(nh3VarA3).getSimpleName();
                                    Map map56 = od.a;
                                    kdVar65 = (kd) od.a().get(new Pair(iz5.a(AudioStream.class), Boolean.FALSE));
                                    if (kdVar65 != null) {
                                        kdVar66 = kdVar65;
                                        cls17 = AudioStream.class;
                                    } else {
                                        cls17 = AudioStream.class;
                                        try {
                                            objF49 = new lh7(q40.H(kz4.a(cls17, false, null)), op.E);
                                        } catch (Throwable th72) {
                                            objF49 = tn2.f(th72);
                                        }
                                        if (a56.b(objF49)) {
                                            objF49 = null;
                                        }
                                        lh7VarG44 = (lh7) objF49;
                                        if (lh7VarG44 == null) {
                                            lh7VarG44 = x78.G(iz5.d(cls17));
                                        }
                                        kdVar66 = new kd(lh7VarG44, null);
                                    }
                                    ih0 ih0Var3 = new ih0(appContext3, simpleName3, nh3VarA3, kdVar66, lf4Var.h());
                                    ih7VarH22 = ih0Var3.h();
                                    Map map57 = od.a;
                                    kdVar67 = (kd) od.a().get(new Pair(iz5.a(AudioStreamOptions.class), Boolean.FALSE));
                                    if (kdVar67 == null) {
                                        try {
                                            cls18 = AudioStreamOptions.class;
                                            try {
                                                objF50 = new lh7(q40.H(kz4.a(cls18, false, vr.a)), up.Z);
                                            } catch (Throwable th73) {
                                                th6 = th73;
                                                objF50 = tn2.f(th6);
                                            }
                                        } catch (Throwable th74) {
                                            th6 = th74;
                                            cls18 = AudioStreamOptions.class;
                                        }
                                        if (a56.b(objF50)) {
                                            objF50 = null;
                                        }
                                        lh7VarG45 = (lh7) objF50;
                                        if (lh7VarG45 == null) {
                                            lh7VarG45 = x78.G(iz5.d(cls18));
                                        }
                                        kdVar67 = new kd(lh7VarG45, ih7VarH22);
                                    }
                                    kd[] kdVarArr50 = {kdVar67};
                                    h56Var41 = (h56) j56.a().get(Object.class);
                                    if (h56Var41 == null) {
                                        x93VarS41 = un2.s(Object.class);
                                        if (x93VarS41 == null) {
                                            x93VarS41 = un2.w(Object.class, null);
                                        }
                                        h56 h56Var119 = new h56(x93VarS41);
                                        j56.a().put(Object.class, h56Var119);
                                        h56Var41 = h56Var119;
                                    }
                                    cls19 = cls16;
                                    ih0Var3.n(new u47("constructor", kdVarArr50, h56Var41, new vp(this, 4)));
                                    qd5 qd5Var19 = new qd5(ih0Var3.m().a(), "id");
                                    cls20 = cls15;
                                    kd[] kdVarArr51 = {new kd(qd5Var19.c())};
                                    h56Var42 = (h56) j56.a().get(String.class);
                                    if (h56Var42 != null) {
                                        cls14 = cls14;
                                    } else {
                                        x93VarS42 = un2.s(String.class);
                                        if (x93VarS42 == null) {
                                            x93VarS42 = un2.w(String.class, null);
                                        }
                                        h56 h56Var120 = new h56(x93VarS42);
                                        j56.a().put(String.class, h56Var120);
                                        h56Var42 = h56Var120;
                                    }
                                    u47 u47Var23 = new u47("get", kdVarArr51, h56Var42, new zp(0));
                                    u47Var23.f(qd5Var19.c());
                                    u47Var23.e();
                                    qd5Var19.a(u47Var23);
                                    ih0Var3.i().put("id", qd5Var19);
                                    qd5 qd5Var20 = new qd5(ih0Var3.m().a(), "sampleRate");
                                    kd[] kdVarArr52 = {new kd(qd5Var20.c())};
                                    h56Var43 = (h56) j56.a().get(Integer.class);
                                    if (h56Var43 == null) {
                                        x93VarS43 = un2.s(Integer.class);
                                        if (x93VarS43 == null) {
                                            x93VarS43 = un2.w(Integer.class, null);
                                        }
                                        h56 h56Var121 = new h56(x93VarS43);
                                        j56.a().put(Integer.class, h56Var121);
                                        h56Var43 = h56Var121;
                                    }
                                    u47 u47Var24 = new u47("get", kdVarArr52, h56Var43, new zp(1));
                                    u47Var24.f(qd5Var20.c());
                                    u47Var24.e();
                                    qd5Var20.a(u47Var24);
                                    ih0Var3.i().put("sampleRate", qd5Var20);
                                    qd5 qd5Var21 = new qd5(ih0Var3.m().a(), "channels");
                                    kd[] kdVarArr53 = {new kd(qd5Var21.c())};
                                    h56Var44 = (h56) j56.a().get(Integer.class);
                                    if (h56Var44 == null) {
                                        x93VarS44 = un2.s(Integer.class);
                                        if (x93VarS44 == null) {
                                            x93VarS44 = un2.w(Integer.class, null);
                                        }
                                        h56 h56Var122 = new h56(x93VarS44);
                                        j56.a().put(Integer.class, h56Var122);
                                        h56Var44 = h56Var122;
                                    }
                                    u47 u47Var25 = new u47("get", kdVarArr53, h56Var44, new zp(2));
                                    u47Var25.f(qd5Var21.c());
                                    u47Var25.e();
                                    qd5Var21.a(u47Var25);
                                    ih0Var3.i().put("channels", qd5Var21);
                                    qd5 qd5Var22 = new qd5(ih0Var3.m().a(), "isStreaming");
                                    kd[] kdVarArr54 = {new kd(qd5Var22.c())};
                                    h56Var45 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var45 == null) {
                                        x93VarS45 = un2.s(Boolean.class);
                                        if (x93VarS45 == null) {
                                            x93VarS45 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var123 = new h56(x93VarS45);
                                        j56.a().put(Boolean.class, h56Var123);
                                        h56Var45 = h56Var123;
                                    }
                                    u47 u47Var26 = new u47("get", kdVarArr54, h56Var45, new zp(3));
                                    u47Var26.f(qd5Var22.c());
                                    u47Var26.e();
                                    qd5Var22.a(u47Var26);
                                    ih0Var3.i().put("isStreaming", qd5Var22);
                                    em emVarA5 = ih0Var3.a("start");
                                    String strB4 = emVarA5.b();
                                    ih7VarA3 = emVarA5.a();
                                    Map map58 = od.a;
                                    kdVar68 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                                    if (kdVar68 == null) {
                                        try {
                                            objF87 = new lh7(q40.H(kz4.a(cls17, false, null)), up.a0);
                                        } catch (Throwable th75) {
                                            objF87 = tn2.f(th75);
                                        }
                                        if (a56.b(objF87)) {
                                            objF87 = null;
                                        }
                                        lh7VarG82 = (lh7) objF87;
                                        if (lh7VarG82 == null) {
                                            lh7VarG82 = x78.G(iz5.d(cls17));
                                        }
                                        kdVar68 = new kd(lh7VarG82, ih7VarA3);
                                    }
                                    emVarA5.c(new f47(strB4, new kd[]{kdVar68}, new wp(null, this)));
                                    ih7VarH23 = ih0Var3.h();
                                    Map map59 = od.a;
                                    kdVar69 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                                    if (kdVar69 == null) {
                                        try {
                                            objF86 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.A);
                                        } catch (Throwable th76) {
                                            objF86 = tn2.f(th76);
                                        }
                                        if (a56.b(objF86)) {
                                            objF86 = null;
                                        }
                                        lh7VarG81 = (lh7) objF86;
                                        if (lh7VarG81 == null) {
                                            lh7VarG81 = x78.G(iz5.d(cls17));
                                        }
                                        kdVar69 = new kd(lh7VarG81, ih7VarH23);
                                    }
                                    kd[] kdVarArr55 = {kdVar69};
                                    h56Var46 = (h56) j56.a().get(Unit.class);
                                    if (h56Var46 == null) {
                                        x93VarS46 = un2.s(Unit.class);
                                        if (x93VarS46 == null) {
                                            x93VarS46 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var124 = new h56(x93VarS46);
                                        j56.a().put(Unit.class, h56Var124);
                                        h56Var46 = h56Var124;
                                    }
                                    ih0Var3.j().put("stop", new u47("stop", kdVarArr55, h56Var46, new pi(29)));
                                    em emVarA6 = ih0Var3.a("startFileRecordingAsync");
                                    String strB5 = emVarA6.b();
                                    ih7VarA4 = emVarA6.a();
                                    Map map60 = od.a;
                                    kdVar70 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                                    if (kdVar70 != null) {
                                        kdVar71 = kdVar70;
                                    } else {
                                        try {
                                            objF51 = new lh7(q40.H(kz4.a(cls17, false, null)), up.b0);
                                        } catch (Throwable th77) {
                                            objF51 = tn2.f(th77);
                                        }
                                        if (a56.b(objF51)) {
                                            objF51 = null;
                                        }
                                        lh7VarG46 = (lh7) objF51;
                                        if (lh7VarG46 == null) {
                                            lh7VarG46 = x78.G(iz5.d(cls17));
                                        }
                                        kdVar71 = new kd(lh7VarG46, ih7VarA4);
                                    }
                                    Map map61 = od.a;
                                    kdVar72 = (kd) od.a().get(new Pair(iz5.a(cls28), Boolean.TRUE));
                                    if (kdVar72 == null) {
                                        try {
                                            try {
                                                em5 em5VarH2 = q40.H(kz4.a(cls28, true, qr.a));
                                                cls28 = cls28;
                                                objF52 = new lh7(em5VarH2, xp.y);
                                            } catch (Throwable th78) {
                                                th7 = th78;
                                                cls28 = cls28;
                                                objF52 = tn2.f(th7);
                                            }
                                        } catch (Throwable th79) {
                                            th7 = th79;
                                        }
                                        if (a56.b(objF52)) {
                                            objF52 = null;
                                        }
                                        lh7VarG47 = (lh7) objF52;
                                        if (lh7VarG47 == null) {
                                            lh7VarG47 = x78.G(iz5.b(cls28));
                                        }
                                        kdVar72 = new kd(lh7VarG47, ih7VarA4);
                                    }
                                    emVarA6.c(new f47(strB5, new kd[]{kdVar71, kdVar72}, new yp(null, ih0Var3, this)));
                                    em emVarA7 = ih0Var3.a("stopFileRecordingAsync");
                                    String strB6 = emVarA7.b();
                                    ih7VarA5 = emVarA7.a();
                                    Map map62 = od.a;
                                    kdVar73 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                                    if (kdVar73 == null) {
                                        try {
                                            objF85 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.z);
                                        } catch (Throwable th80) {
                                            objF85 = tn2.f(th80);
                                        }
                                        if (a56.b(objF85)) {
                                            objF85 = null;
                                        }
                                        lh7VarG80 = (lh7) objF85;
                                        if (lh7VarG80 == null) {
                                            lh7VarG80 = x78.G(iz5.d(cls17));
                                        }
                                        kdVar73 = new kd(lh7VarG80, ih7VarA5);
                                    }
                                    emVarA7.c(new f47(strB6, new kd[]{kdVar73}, new qp(1)));
                                    lf4Var.n().add(ih0Var3.l());
                                    nh3VarA4 = iz5.a(AudioPlaylist.class);
                                    hf4VarP4 = lf4Var.p();
                                    if (hf4VarP4 == null) {
                                        throw new IllegalArgumentException("Required value was null.");
                                    }
                                    mh appContext4 = hf4VarP4.getAppContext();
                                    String simpleName4 = yh7.q(nh3VarA4).getSimpleName();
                                    Map map63 = od.a;
                                    kdVar74 = (kd) od.a().get(new Pair(iz5.a(AudioPlaylist.class), Boolean.FALSE));
                                    if (kdVar74 != null) {
                                        kdVar75 = kdVar74;
                                        cls21 = AudioPlaylist.class;
                                    } else {
                                        cls21 = AudioPlaylist.class;
                                        try {
                                            objF53 = new lh7(q40.H(kz4.a(cls21, false, null)), op.F);
                                        } catch (Throwable th81) {
                                            objF53 = tn2.f(th81);
                                        }
                                        if (a56.b(objF53)) {
                                            objF53 = null;
                                        }
                                        lh7VarG48 = (lh7) objF53;
                                        if (lh7VarG48 == null) {
                                            lh7VarG48 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar75 = new kd(lh7VarG48, null);
                                    }
                                    ih0 ih0Var4 = new ih0(appContext4, simpleName4, nh3VarA4, kdVar75, lf4Var.h());
                                    ih7VarH24 = ih0Var4.h();
                                    Map map64 = od.a;
                                    kdVar76 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
                                    if (kdVar76 != null) {
                                        kdVar77 = kdVar76;
                                        cls22 = cls4;
                                    } else {
                                        try {
                                            cls22 = cls4;
                                            try {
                                                objF54 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.a(cls22, false, nr.a)))), op.L);
                                            } catch (Throwable th82) {
                                                th8 = th82;
                                                objF54 = tn2.f(th8);
                                            }
                                        } catch (Throwable th83) {
                                            th8 = th83;
                                            cls22 = cls4;
                                        }
                                        if (a56.b(objF54)) {
                                            objF54 = null;
                                        }
                                        lh7VarG49 = (lh7) objF54;
                                        if (lh7VarG49 == null) {
                                            lk3 lk3Var = lk3.c;
                                            lh7VarG49 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls22))));
                                        }
                                        kdVar77 = new kd(lh7VarG49, ih7VarH24);
                                    }
                                    Map map65 = od.a;
                                    kdVar78 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                                    if (kdVar78 != null) {
                                        kdVar79 = kdVar78;
                                    } else {
                                        try {
                                            objF55 = new lh7(q40.H(kz4.g), op.M);
                                        } catch (Throwable th84) {
                                            objF55 = tn2.f(th84);
                                        }
                                        if (a56.b(objF55)) {
                                            objF55 = null;
                                        }
                                        lh7VarG50 = (lh7) objF55;
                                        if (lh7VarG50 == null) {
                                            lh7VarG50 = x78.G(iz5.d(cls20));
                                        }
                                        kdVar79 = new kd(lh7VarG50, ih7VarH24);
                                    }
                                    Map map66 = od.a;
                                    kdVar80 = (kd) od.a().get(new Pair(iz5.a(LoopMode.class), Boolean.FALSE));
                                    if (kdVar80 != null) {
                                        cls23 = LoopMode.class;
                                    } else {
                                        cls23 = LoopMode.class;
                                        try {
                                            objF56 = new lh7(q40.H(kz4.a(cls23, false, null)), op.N);
                                        } catch (Throwable th85) {
                                            objF56 = tn2.f(th85);
                                        }
                                        if (a56.b(objF56)) {
                                            objF56 = null;
                                        }
                                        lh7VarG51 = (lh7) objF56;
                                        if (lh7VarG51 == null) {
                                            lh7VarG51 = x78.G(iz5.d(cls23));
                                        }
                                        kdVar80 = new kd(lh7VarG51, ih7VarH24);
                                    }
                                    kd[] kdVarArr56 = {kdVar77, kdVar79, kdVar80};
                                    h56Var47 = (h56) j56.a().get(Object.class);
                                    if (h56Var47 == null) {
                                        x93VarS47 = un2.s(Object.class);
                                        if (x93VarS47 == null) {
                                            x93VarS47 = un2.w(Object.class, null);
                                        }
                                        h56 h56Var125 = new h56(x93VarS47);
                                        j56.a().put(Object.class, h56Var125);
                                        h56Var47 = h56Var125;
                                    }
                                    ih0Var4.n(new u47("constructor", kdVarArr56, h56Var47, new bp(this, 8)));
                                    qd5 qd5Var23 = new qd5(ih0Var4.m().a(), "id");
                                    kd[] kdVarArr57 = {new kd(qd5Var23.c())};
                                    h56Var48 = (h56) j56.a().get(String.class);
                                    if (h56Var48 == null) {
                                        x93VarS48 = un2.s(String.class);
                                        if (x93VarS48 == null) {
                                            x93VarS48 = un2.w(String.class, null);
                                        }
                                        h56 h56Var126 = new h56(x93VarS48);
                                        j56.a().put(String.class, h56Var126);
                                        h56Var48 = h56Var126;
                                    }
                                    u47 u47Var27 = new u47("get", kdVarArr57, h56Var48, new pi(11));
                                    u47Var27.f(qd5Var23.c());
                                    u47Var27.e();
                                    qd5Var23.a(u47Var27);
                                    ih0Var4.i().put("id", qd5Var23);
                                    qd5 qd5Var24 = new qd5(ih0Var4.m().a(), "currentIndex");
                                    kd[] kdVarArr58 = {new kd(qd5Var24.c())};
                                    h56Var49 = (h56) j56.a().get(Integer.class);
                                    if (h56Var49 == null) {
                                        x93VarS49 = un2.s(Integer.class);
                                        if (x93VarS49 == null) {
                                            x93VarS49 = un2.w(Integer.class, null);
                                        }
                                        h56 h56Var127 = new h56(x93VarS49);
                                        j56.a().put(Integer.class, h56Var127);
                                        h56Var49 = h56Var127;
                                    }
                                    u47 u47Var28 = new u47("get", kdVarArr58, h56Var49, new bp(this, 26));
                                    u47Var28.f(qd5Var24.c());
                                    u47Var28.e();
                                    qd5Var24.a(u47Var28);
                                    ih0Var4.i().put("currentIndex", qd5Var24);
                                    qd5 qd5Var25 = new qd5(ih0Var4.m().a(), "trackCount");
                                    kd[] kdVarArr59 = {new kd(qd5Var25.c())};
                                    h56Var50 = (h56) j56.a().get(Integer.class);
                                    if (h56Var50 == null) {
                                        x93VarS50 = un2.s(Integer.class);
                                        if (x93VarS50 == null) {
                                            x93VarS50 = un2.w(Integer.class, null);
                                        }
                                        h56 h56Var128 = new h56(x93VarS50);
                                        j56.a().put(Integer.class, h56Var128);
                                        h56Var50 = h56Var128;
                                    }
                                    u47 u47Var29 = new u47("get", kdVarArr59, h56Var50, new bp(this, 27));
                                    u47Var29.f(qd5Var25.c());
                                    u47Var29.e();
                                    qd5Var25.a(u47Var29);
                                    ih0Var4.i().put("trackCount", qd5Var25);
                                    qd5 qd5Var26 = new qd5(ih0Var4.m().a(), "sources");
                                    kd[] kdVarArr60 = {new kd(qd5Var26.c())};
                                    h56Var51 = (h56) j56.a().get(List.class);
                                    if (h56Var51 == null) {
                                        x93VarS51 = un2.s(List.class);
                                        if (x93VarS51 == null) {
                                            x93VarS51 = un2.w(List.class, null);
                                        }
                                        h56 h56Var129 = new h56(x93VarS51);
                                        j56.a().put(List.class, h56Var129);
                                        h56Var51 = h56Var129;
                                    }
                                    u47 u47Var30 = new u47("get", kdVarArr60, h56Var51, new pi(12));
                                    u47Var30.f(qd5Var26.c());
                                    u47Var30.e();
                                    qd5Var26.a(u47Var30);
                                    ih0Var4.i().put("sources", qd5Var26);
                                    qd5 qd5Var27 = new qd5(ih0Var4.m().a(), "playing");
                                    kd[] kdVarArr61 = {new kd(qd5Var27.c())};
                                    h56Var52 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var52 == null) {
                                        x93VarS52 = un2.s(Boolean.class);
                                        if (x93VarS52 == null) {
                                            x93VarS52 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var130 = new h56(x93VarS52);
                                        j56.a().put(Boolean.class, h56Var130);
                                        h56Var52 = h56Var130;
                                    }
                                    u47 u47Var31 = new u47("get", kdVarArr61, h56Var52, new bp(this, 28));
                                    u47Var31.f(qd5Var27.c());
                                    u47Var31.e();
                                    qd5Var27.a(u47Var31);
                                    ih0Var4.i().put("playing", qd5Var27);
                                    qd5 qd5Var28 = new qd5(ih0Var4.m().a(), "muted");
                                    kd[] kdVarArr62 = {new kd(qd5Var28.c())};
                                    h56Var53 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var53 == null) {
                                        x93VarS53 = un2.s(Boolean.class);
                                        if (x93VarS53 == null) {
                                            x93VarS53 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var131 = new h56(x93VarS53);
                                        j56.a().put(Boolean.class, h56Var131);
                                        h56Var53 = h56Var131;
                                    }
                                    u47 u47Var32 = new u47("get", kdVarArr62, h56Var53, new pi(13));
                                    u47Var32.f(qd5Var28.c());
                                    u47Var32.e();
                                    qd5Var28.a(u47Var32);
                                    ih0Var4.i().put("muted", qd5Var28);
                                    kd kdVar136 = new kd(qd5Var28.c());
                                    Map map67 = od.a;
                                    kdVar81 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                                    if (kdVar81 == null) {
                                        try {
                                            objF57 = new lh7(q40.H(kz4.l), sp.G);
                                        } catch (Throwable th86) {
                                            objF57 = tn2.f(th86);
                                        }
                                        if (a56.b(objF57)) {
                                            objF57 = null;
                                        }
                                        lh7VarG52 = (lh7) objF57;
                                        if (lh7VarG52 == null) {
                                            lh7VarG52 = x78.G(iz5.b(Boolean.class));
                                        }
                                        kdVar81 = new kd(lh7VarG52, null);
                                    }
                                    kd[] kdVarArr63 = {kdVar136, kdVar81};
                                    h56Var54 = (h56) j56.a().get(Unit.class);
                                    if (h56Var54 == null) {
                                        x93VarS54 = un2.s(Unit.class);
                                        if (x93VarS54 == null) {
                                            x93VarS54 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var132 = new h56(x93VarS54);
                                        j56.a().put(Unit.class, h56Var132);
                                        h56Var54 = h56Var132;
                                    }
                                    String str4 = str;
                                    u47 u47Var33 = new u47(str4, kdVarArr63, h56Var54, new pi(14));
                                    u47Var33.f(qd5Var28.c());
                                    u47Var33.e();
                                    qd5Var28.b(u47Var33);
                                    qd5 qd5Var29 = new qd5(ih0Var4.m().a(), "isLoaded");
                                    kd[] kdVarArr64 = {new kd(qd5Var29.c())};
                                    h56Var55 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var55 == null) {
                                        x93VarS55 = un2.s(Boolean.class);
                                        if (x93VarS55 == null) {
                                            x93VarS55 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var133 = new h56(x93VarS55);
                                        j56.a().put(Boolean.class, h56Var133);
                                        h56Var55 = h56Var133;
                                    }
                                    u47 u47Var34 = new u47("get", kdVarArr64, h56Var55, new bp(this, 29));
                                    u47Var34.f(qd5Var29.c());
                                    u47Var34.e();
                                    qd5Var29.a(u47Var34);
                                    ih0Var4.i().put("isLoaded", qd5Var29);
                                    qd5 qd5Var30 = new qd5(ih0Var4.m().a(), "isBuffering");
                                    kd[] kdVarArr65 = {new kd(qd5Var30.c())};
                                    h56Var56 = (h56) j56.a().get(Boolean.class);
                                    if (h56Var56 == null) {
                                        x93VarS56 = un2.s(Boolean.class);
                                        if (x93VarS56 == null) {
                                            x93VarS56 = un2.w(Boolean.class, null);
                                        }
                                        h56 h56Var134 = new h56(x93VarS56);
                                        j56.a().put(Boolean.class, h56Var134);
                                        h56Var56 = h56Var134;
                                    }
                                    u47 u47Var35 = new u47("get", kdVarArr65, h56Var56, new tp(this, 0));
                                    u47Var35.f(qd5Var30.c());
                                    u47Var35.e();
                                    qd5Var30.a(u47Var35);
                                    ih0Var4.i().put("isBuffering", qd5Var30);
                                    String str5 = str3;
                                    qd5 qd5Var31 = new qd5(ih0Var4.m().a(), str5);
                                    kd[] kdVarArr66 = {new kd(qd5Var31.c())};
                                    h56Var57 = (h56) j56.a().get(Double.class);
                                    if (h56Var57 == null) {
                                        x93VarS57 = un2.s(Double.class);
                                        if (x93VarS57 == null) {
                                            x93VarS57 = un2.w(Double.class, null);
                                        }
                                        h56 h56Var135 = new h56(x93VarS57);
                                        j56.a().put(Double.class, h56Var135);
                                        h56Var57 = h56Var135;
                                    }
                                    u47 u47Var36 = new u47("get", kdVarArr66, h56Var57, new tp(this, 1));
                                    u47Var36.f(qd5Var31.c());
                                    u47Var36.e();
                                    qd5Var31.a(u47Var36);
                                    ih0Var4.i().put(str5, qd5Var31);
                                    qd5 qd5Var32 = new qd5(ih0Var4.m().a(), "duration");
                                    kd[] kdVarArr67 = {new kd(qd5Var32.c())};
                                    h56Var58 = (h56) j56.a().get(Double.class);
                                    if (h56Var58 == null) {
                                        x93VarS58 = un2.s(Double.class);
                                        if (x93VarS58 == null) {
                                            x93VarS58 = un2.w(Double.class, null);
                                        }
                                        h56 h56Var136 = new h56(x93VarS58);
                                        j56.a().put(Double.class, h56Var136);
                                        h56Var58 = h56Var136;
                                    }
                                    u47 u47Var37 = new u47("get", kdVarArr67, h56Var58, new bp(this, 22));
                                    u47Var37.f(qd5Var32.c());
                                    u47Var37.e();
                                    qd5Var32.a(u47Var37);
                                    ih0Var4.i().put("duration", qd5Var32);
                                    qd5 qd5Var33 = new qd5(ih0Var4.m().a(), "volume");
                                    kd[] kdVarArr68 = {new kd(qd5Var33.c())};
                                    h56Var59 = (h56) j56.a().get(Float.class);
                                    if (h56Var59 == null) {
                                        x93VarS59 = un2.s(Float.class);
                                        if (x93VarS59 == null) {
                                            x93VarS59 = un2.w(Float.class, null);
                                        }
                                        h56 h56Var137 = new h56(x93VarS59);
                                        j56.a().put(Float.class, h56Var137);
                                        h56Var59 = h56Var137;
                                    }
                                    u47 u47Var38 = new u47("get", kdVarArr68, h56Var59, new bp(this, 23));
                                    u47Var38.f(qd5Var33.c());
                                    u47Var38.e();
                                    qd5Var33.a(u47Var38);
                                    ih0Var4.i().put("volume", qd5Var33);
                                    kd kdVar137 = new kd(qd5Var33.c());
                                    Map map68 = od.a;
                                    kdVar82 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
                                    if (kdVar82 == null) {
                                        try {
                                            objF58 = new lh7(q40.H(kz4.f), sp.H);
                                        } catch (Throwable th87) {
                                            objF58 = tn2.f(th87);
                                        }
                                        if (a56.b(objF58)) {
                                            objF58 = null;
                                        }
                                        lh7VarG53 = (lh7) objF58;
                                        if (lh7VarG53 == null) {
                                            lh7VarG53 = x78.G(iz5.b(Float.class));
                                        }
                                        kdVar82 = new kd(lh7VarG53, null);
                                    }
                                    kd[] kdVarArr69 = {kdVar137, kdVar82};
                                    h56Var60 = (h56) j56.a().get(Unit.class);
                                    if (h56Var60 == null) {
                                        x93VarS60 = un2.s(Unit.class);
                                        if (x93VarS60 == null) {
                                            x93VarS60 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var138 = new h56(x93VarS60);
                                        j56.a().put(Unit.class, h56Var138);
                                        h56Var60 = h56Var138;
                                    }
                                    u47 u47Var39 = new u47(str4, kdVarArr69, h56Var60, new pi(15));
                                    u47Var39.f(qd5Var33.c());
                                    u47Var39.e();
                                    qd5Var33.b(u47Var39);
                                    qd5 qd5Var34 = new qd5(ih0Var4.m().a(), "playbackRate");
                                    kd[] kdVarArr70 = {new kd(qd5Var34.c())};
                                    h56Var61 = (h56) j56.a().get(Float.class);
                                    if (h56Var61 == null) {
                                        x93VarS61 = un2.s(Float.class);
                                        if (x93VarS61 == null) {
                                            x93VarS61 = un2.w(Float.class, null);
                                        }
                                        h56 h56Var139 = new h56(x93VarS61);
                                        j56.a().put(Float.class, h56Var139);
                                        h56Var61 = h56Var139;
                                    }
                                    u47 u47Var40 = new u47("get", kdVarArr70, h56Var61, new bp(this, 24));
                                    u47Var40.f(qd5Var34.c());
                                    u47Var40.e();
                                    qd5Var34.a(u47Var40);
                                    ih0Var4.i().put("playbackRate", qd5Var34);
                                    kd kdVar138 = new kd(qd5Var34.c());
                                    Map map69 = od.a;
                                    kdVar83 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                                    if (kdVar83 == null) {
                                        try {
                                            objF59 = new lh7(q40.H(kz4.e), sp.I);
                                        } catch (Throwable th88) {
                                            objF59 = tn2.f(th88);
                                        }
                                        if (a56.b(objF59)) {
                                            objF59 = null;
                                        }
                                        lh7VarG54 = (lh7) objF59;
                                        if (lh7VarG54 == null) {
                                            lh7VarG54 = x78.G(iz5.d(cls19));
                                        }
                                        kdVar83 = new kd(lh7VarG54, null);
                                    }
                                    kd[] kdVarArr71 = {kdVar138, kdVar83};
                                    h56Var62 = (h56) j56.a().get(Unit.class);
                                    if (h56Var62 == null) {
                                        x93VarS62 = un2.s(Unit.class);
                                        if (x93VarS62 == null) {
                                            x93VarS62 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var140 = new h56(x93VarS62);
                                        j56.a().put(Unit.class, h56Var140);
                                        h56Var62 = h56Var140;
                                    }
                                    u47 u47Var41 = new u47(str4, kdVarArr71, h56Var62, new tp(this, 2));
                                    u47Var41.f(qd5Var34.c());
                                    u47Var41.e();
                                    qd5Var34.b(u47Var41);
                                    qd5 qd5Var35 = new qd5(ih0Var4.m().a(), "loop");
                                    kd[] kdVarArr72 = {new kd(qd5Var35.c())};
                                    h56Var63 = (h56) j56.a().get(String.class);
                                    if (h56Var63 == null) {
                                        x93VarS63 = un2.s(String.class);
                                        if (x93VarS63 == null) {
                                            x93VarS63 = un2.w(String.class, null);
                                        }
                                        h56 h56Var141 = new h56(x93VarS63);
                                        j56.a().put(String.class, h56Var141);
                                        h56Var63 = h56Var141;
                                    }
                                    u47 u47Var42 = new u47("get", kdVarArr72, h56Var63, new pi(10));
                                    u47Var42.f(qd5Var35.c());
                                    u47Var42.e();
                                    qd5Var35.a(u47Var42);
                                    ih0Var4.i().put("loop", qd5Var35);
                                    kd kdVar139 = new kd(qd5Var35.c());
                                    Map map70 = od.a;
                                    kdVar84 = (kd) od.a().get(new Pair(iz5.a(cls23), Boolean.FALSE));
                                    if (kdVar84 == null) {
                                        try {
                                            objF84 = new lh7(q40.H(kz4.a(cls23, false, null)), sp.J);
                                        } catch (Throwable th89) {
                                            objF84 = tn2.f(th89);
                                        }
                                        if (a56.b(objF84)) {
                                            objF84 = null;
                                        }
                                        lh7VarG79 = (lh7) objF84;
                                        if (lh7VarG79 == null) {
                                            lh7VarG79 = x78.G(iz5.d(cls23));
                                        }
                                        kdVar84 = new kd(lh7VarG79, null);
                                    }
                                    kd[] kdVarArr73 = {kdVar139, kdVar84};
                                    h56Var64 = (h56) j56.a().get(Unit.class);
                                    if (h56Var64 == null) {
                                        x93VarS64 = un2.s(Unit.class);
                                        if (x93VarS64 == null) {
                                            x93VarS64 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var142 = new h56(x93VarS64);
                                        j56.a().put(Unit.class, h56Var142);
                                        h56Var64 = h56Var142;
                                    }
                                    u47 u47Var43 = new u47(str4, kdVarArr73, h56Var64, new tp(this, 3));
                                    u47Var43.f(qd5Var35.c());
                                    u47Var43.e();
                                    qd5Var35.b(u47Var43);
                                    qd5 qd5Var36 = new qd5(ih0Var4.m().a(), "currentStatus");
                                    kd[] kdVarArr74 = {new kd(qd5Var36.c())};
                                    h56Var65 = (h56) j56.a().get(Map.class);
                                    if (h56Var65 == null) {
                                        x93VarS65 = un2.s(Map.class);
                                        if (x93VarS65 == null) {
                                            x93VarS65 = un2.w(Map.class, null);
                                        }
                                        h56 h56Var143 = new h56(x93VarS65);
                                        j56.a().put(Map.class, h56Var143);
                                        h56Var65 = h56Var143;
                                    }
                                    u47 u47Var44 = new u47("get", kdVarArr74, h56Var65, new bp(this, 25));
                                    u47Var44.f(qd5Var36.c());
                                    u47Var44.e();
                                    qd5Var36.a(u47Var44);
                                    ih0Var4.i().put("currentStatus", qd5Var36);
                                    ih7VarH25 = ih0Var4.h();
                                    Map map71 = od.a;
                                    kdVar85 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar85 == null) {
                                        try {
                                            objF83 = new lh7(q40.H(kz4.a(cls21, false, null)), op.V);
                                        } catch (Throwable th90) {
                                            objF83 = tn2.f(th90);
                                        }
                                        if (a56.b(objF83)) {
                                            objF83 = null;
                                        }
                                        lh7VarG78 = (lh7) objF83;
                                        if (lh7VarG78 == null) {
                                            lh7VarG78 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar85 = new kd(lh7VarG78, ih7VarH25);
                                    }
                                    kd[] kdVarArr75 = {kdVar85};
                                    h56Var66 = (h56) j56.a().get(Unit.class);
                                    if (h56Var66 == null) {
                                        x93VarS66 = un2.s(Unit.class);
                                        if (x93VarS66 == null) {
                                            x93VarS66 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var144 = new h56(x93VarS66);
                                        j56.a().put(Unit.class, h56Var144);
                                        h56Var66 = h56Var144;
                                    }
                                    ih0Var4.j().put("play", new u47("play", kdVarArr75, h56Var66, new bp(this, 15)));
                                    ih7VarH26 = ih0Var4.h();
                                    Map map72 = od.a;
                                    kdVar86 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar86 == null) {
                                        try {
                                            objF82 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.C);
                                        } catch (Throwable th91) {
                                            objF82 = tn2.f(th91);
                                        }
                                        if (a56.b(objF82)) {
                                            objF82 = null;
                                        }
                                        lh7VarG77 = (lh7) objF82;
                                        if (lh7VarG77 == null) {
                                            lh7VarG77 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar86 = new kd(lh7VarG77, ih7VarH26);
                                    }
                                    kd[] kdVarArr76 = {kdVar86};
                                    h56Var67 = (h56) j56.a().get(Unit.class);
                                    if (h56Var67 == null) {
                                        x93VarS67 = un2.s(Unit.class);
                                        if (x93VarS67 == null) {
                                            x93VarS67 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var145 = new h56(x93VarS67);
                                        j56.a().put(Unit.class, h56Var145);
                                        h56Var67 = h56Var145;
                                    }
                                    String str6 = str2;
                                    ih0Var4.j().put(str6, new u47(str6, kdVarArr76, h56Var67, new bp(this, 19)));
                                    ih7VarH27 = ih0Var4.h();
                                    Map map73 = od.a;
                                    kdVar87 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar87 == null) {
                                        try {
                                            objF81 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.D);
                                        } catch (Throwable th92) {
                                            objF81 = tn2.f(th92);
                                        }
                                        if (a56.b(objF81)) {
                                            objF81 = null;
                                        }
                                        lh7VarG76 = (lh7) objF81;
                                        if (lh7VarG76 == null) {
                                            lh7VarG76 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar87 = new kd(lh7VarG76, ih7VarH27);
                                    }
                                    kd[] kdVarArr77 = {kdVar87};
                                    h56Var68 = (h56) j56.a().get(Unit.class);
                                    if (h56Var68 == null) {
                                        x93VarS68 = un2.s(Unit.class);
                                        if (x93VarS68 == null) {
                                            x93VarS68 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var146 = new h56(x93VarS68);
                                        j56.a().put(Unit.class, h56Var146);
                                        h56Var68 = h56Var146;
                                    }
                                    ih0Var4.j().put("next", new u47("next", kdVarArr77, h56Var68, new bp(this, 20)));
                                    ih7VarH28 = ih0Var4.h();
                                    Map map74 = od.a;
                                    kdVar88 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar88 == null) {
                                        try {
                                            objF80 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.E);
                                        } catch (Throwable th93) {
                                            objF80 = tn2.f(th93);
                                        }
                                        if (a56.b(objF80)) {
                                            objF80 = null;
                                        }
                                        lh7VarG75 = (lh7) objF80;
                                        if (lh7VarG75 == null) {
                                            lh7VarG75 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar88 = new kd(lh7VarG75, ih7VarH28);
                                    }
                                    kd[] kdVarArr78 = {kdVar88};
                                    h56Var69 = (h56) j56.a().get(Unit.class);
                                    if (h56Var69 == null) {
                                        x93VarS69 = un2.s(Unit.class);
                                        if (x93VarS69 == null) {
                                            x93VarS69 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var147 = new h56(x93VarS69);
                                        j56.a().put(Unit.class, h56Var147);
                                        h56Var69 = h56Var147;
                                    }
                                    ih0Var4.j().put("previous", new u47("previous", kdVarArr78, h56Var69, new bp(this, 21)));
                                    ih7VarH29 = ih0Var4.h();
                                    Map map75 = od.a;
                                    kdVar89 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar89 != null) {
                                        kdVar90 = kdVar89;
                                    } else {
                                        try {
                                            objF60 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.F);
                                        } catch (Throwable th94) {
                                            objF60 = tn2.f(th94);
                                        }
                                        if (a56.b(objF60)) {
                                            objF60 = null;
                                        }
                                        lh7VarG55 = (lh7) objF60;
                                        if (lh7VarG55 == null) {
                                            lh7VarG55 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar90 = new kd(lh7VarG55, ih7VarH29);
                                    }
                                    Map map76 = od.a;
                                    kdVar91 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                                    if (kdVar91 == null) {
                                        try {
                                            objF61 = new lh7(q40.H(kz4.a), op.O);
                                        } catch (Throwable th95) {
                                            objF61 = tn2.f(th95);
                                        }
                                        if (a56.b(objF61)) {
                                            objF61 = null;
                                        }
                                        lh7VarG56 = (lh7) objF61;
                                        if (lh7VarG56 == null) {
                                            lh7VarG56 = x78.G(iz5.d(cls31));
                                        }
                                        kdVar91 = new kd(lh7VarG56, ih7VarH29);
                                    }
                                    kd[] kdVarArr79 = {kdVar90, kdVar91};
                                    h56Var70 = (h56) j56.a().get(Unit.class);
                                    if (h56Var70 == null) {
                                        x93VarS70 = un2.s(Unit.class);
                                        if (x93VarS70 == null) {
                                            x93VarS70 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var148 = new h56(x93VarS70);
                                        j56.a().put(Unit.class, h56Var148);
                                        h56Var70 = h56Var148;
                                    }
                                    ih0Var4.j().put("skipTo", new u47("skipTo", kdVarArr79, h56Var70, new bp(this, 9)));
                                    ih7VarH30 = ih0Var4.h();
                                    Map map77 = od.a;
                                    kdVar92 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar92 != null) {
                                        kdVar93 = kdVar92;
                                    } else {
                                        try {
                                            objF62 = new lh7(q40.H(kz4.a(cls21, false, null)), op.J);
                                        } catch (Throwable th96) {
                                            objF62 = tn2.f(th96);
                                        }
                                        if (a56.b(objF62)) {
                                            objF62 = null;
                                        }
                                        lh7VarG57 = (lh7) objF62;
                                        if (lh7VarG57 == null) {
                                            lh7VarG57 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar93 = new kd(lh7VarG57, ih7VarH30);
                                    }
                                    Map map78 = od.a;
                                    kdVar94 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                                    if (kdVar94 == null) {
                                        try {
                                            objF63 = new lh7(q40.H(kz4.g), op.K);
                                        } catch (Throwable th97) {
                                            objF63 = tn2.f(th97);
                                        }
                                        if (a56.b(objF63)) {
                                            objF63 = null;
                                        }
                                        lh7VarG58 = (lh7) objF63;
                                        if (lh7VarG58 == null) {
                                            lh7VarG58 = x78.G(iz5.d(cls20));
                                        }
                                        kdVar94 = new kd(lh7VarG58, ih7VarH30);
                                    }
                                    kdVarArr4 = new kd[]{kdVar93, kdVar94};
                                    piVar2 = new pi(9);
                                    if (t73.d(Unit.class, cls31)) {
                                        imVar10 = new j30("seekTo", kdVarArr4, piVar2, 3);
                                        cls24 = cls14;
                                    } else {
                                        cls24 = cls14;
                                        if (t73.d(Unit.class, cls24)) {
                                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 0);
                                        } else if (t73.d(Unit.class, cls20)) {
                                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 1);
                                        } else if (t73.d(Unit.class, cls19)) {
                                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 2);
                                        } else if (t73.d(Unit.class, String.class)) {
                                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 4);
                                        } else {
                                            imVar10 = new im("seekTo", kdVarArr4, piVar2, 1);
                                        }
                                    }
                                    ih0Var4.f().put("seekTo", imVar10);
                                    imVar10.g();
                                    ih7VarH31 = ih0Var4.h();
                                    Map map79 = od.a;
                                    kdVar95 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar95 != null) {
                                        kdVar96 = kdVar95;
                                    } else {
                                        try {
                                            objF64 = new lh7(q40.H(kz4.a(cls21, false, null)), op.P);
                                        } catch (Throwable th98) {
                                            objF64 = tn2.f(th98);
                                        }
                                        if (a56.b(objF64)) {
                                            objF64 = null;
                                        }
                                        lh7VarG59 = (lh7) objF64;
                                        if (lh7VarG59 == null) {
                                            lh7VarG59 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar96 = new kd(lh7VarG59, ih7VarH31);
                                    }
                                    Map map80 = od.a;
                                    kdVar97 = (kd) od.a().get(new Pair(iz5.a(cls22), Boolean.FALSE));
                                    if (kdVar97 != null) {
                                        cls25 = cls22;
                                    } else {
                                        try {
                                            cls25 = cls22;
                                            try {
                                                objF65 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.Q);
                                            } catch (Throwable th99) {
                                                th9 = th99;
                                                objF65 = tn2.f(th9);
                                            }
                                        } catch (Throwable th100) {
                                            th9 = th100;
                                            cls25 = cls22;
                                        }
                                        if (a56.b(objF65)) {
                                            objF65 = null;
                                        }
                                        lh7VarG60 = (lh7) objF65;
                                        if (lh7VarG60 == null) {
                                            lh7VarG60 = x78.G(iz5.d(cls25));
                                        }
                                        kdVar97 = new kd(lh7VarG60, ih7VarH31);
                                    }
                                    kd[] kdVarArr80 = {kdVar96, kdVar97};
                                    h56Var71 = (h56) j56.a().get(Unit.class);
                                    if (h56Var71 == null) {
                                        x93VarS71 = un2.s(Unit.class);
                                        if (x93VarS71 == null) {
                                            x93VarS71 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var149 = new h56(x93VarS71);
                                        j56.a().put(Unit.class, h56Var149);
                                        h56Var71 = h56Var149;
                                    }
                                    ih0Var4.j().put("add", new u47("add", kdVarArr80, h56Var71, new bp(this, 10)));
                                    ih7VarH32 = ih0Var4.h();
                                    Map map81 = od.a;
                                    kdVar98 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar98 != null) {
                                        kdVar99 = kdVar98;
                                    } else {
                                        try {
                                            objF66 = new lh7(q40.H(kz4.a(cls21, false, null)), op.R);
                                        } catch (Throwable th101) {
                                            objF66 = tn2.f(th101);
                                        }
                                        if (a56.b(objF66)) {
                                            objF66 = null;
                                        }
                                        lh7VarG61 = (lh7) objF66;
                                        if (lh7VarG61 == null) {
                                            lh7VarG61 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar99 = new kd(lh7VarG61, ih7VarH32);
                                    }
                                    Map map82 = od.a;
                                    kdVar100 = (kd) od.a().get(new Pair(iz5.a(cls25), Boolean.FALSE));
                                    if (kdVar100 != null) {
                                        kdVar101 = kdVar100;
                                    } else {
                                        try {
                                            objF67 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.S);
                                        } catch (Throwable th102) {
                                            objF67 = tn2.f(th102);
                                        }
                                        if (a56.b(objF67)) {
                                            objF67 = null;
                                        }
                                        lh7VarG62 = (lh7) objF67;
                                        if (lh7VarG62 == null) {
                                            lh7VarG62 = x78.G(iz5.d(cls25));
                                        }
                                        kdVar101 = new kd(lh7VarG62, ih7VarH32);
                                    }
                                    Map map83 = od.a;
                                    kdVar102 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                                    if (kdVar102 == null) {
                                        try {
                                            objF68 = new lh7(q40.H(kz4.a), op.T);
                                        } catch (Throwable th103) {
                                            objF68 = tn2.f(th103);
                                        }
                                        if (a56.b(objF68)) {
                                            objF68 = null;
                                        }
                                        lh7VarG63 = (lh7) objF68;
                                        if (lh7VarG63 == null) {
                                            lh7VarG63 = x78.G(iz5.d(cls31));
                                        }
                                        kdVar102 = new kd(lh7VarG63, ih7VarH32);
                                    }
                                    kd[] kdVarArr81 = {kdVar99, kdVar101, kdVar102};
                                    h56Var72 = (h56) j56.a().get(Unit.class);
                                    if (h56Var72 == null) {
                                        x93VarS72 = un2.s(Unit.class);
                                        if (x93VarS72 == null) {
                                            x93VarS72 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var150 = new h56(x93VarS72);
                                        j56.a().put(Unit.class, h56Var150);
                                        h56Var72 = h56Var150;
                                    }
                                    ih0Var4.j().put("insert", new u47("insert", kdVarArr81, h56Var72, new bp(this, 11)));
                                    ih7VarH33 = ih0Var4.h();
                                    Map map84 = od.a;
                                    kdVar103 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar103 != null) {
                                        kdVar104 = kdVar103;
                                    } else {
                                        try {
                                            objF69 = new lh7(q40.H(kz4.a(cls21, false, null)), op.U);
                                        } catch (Throwable th104) {
                                            objF69 = tn2.f(th104);
                                        }
                                        if (a56.b(objF69)) {
                                            objF69 = null;
                                        }
                                        lh7VarG64 = (lh7) objF69;
                                        if (lh7VarG64 == null) {
                                            lh7VarG64 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar104 = new kd(lh7VarG64, ih7VarH33);
                                    }
                                    Map map85 = od.a;
                                    kdVar105 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                                    if (kdVar105 == null) {
                                        try {
                                            objF70 = new lh7(q40.H(kz4.a), op.W);
                                        } catch (Throwable th105) {
                                            objF70 = tn2.f(th105);
                                        }
                                        if (a56.b(objF70)) {
                                            objF70 = null;
                                        }
                                        lh7VarG65 = (lh7) objF70;
                                        if (lh7VarG65 == null) {
                                            lh7VarG65 = x78.G(iz5.d(cls31));
                                        }
                                        kdVar105 = new kd(lh7VarG65, ih7VarH33);
                                    }
                                    kd[] kdVarArr82 = {kdVar104, kdVar105};
                                    h56Var73 = (h56) j56.a().get(Unit.class);
                                    if (h56Var73 == null) {
                                        x93VarS73 = un2.s(Unit.class);
                                        if (x93VarS73 == null) {
                                            x93VarS73 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var151 = new h56(x93VarS73);
                                        j56.a().put(Unit.class, h56Var151);
                                        h56Var73 = h56Var151;
                                    }
                                    ih0Var4.j().put("remove", new u47("remove", kdVarArr82, h56Var73, new bp(this, 12)));
                                    ih7VarH34 = ih0Var4.h();
                                    Map map86 = od.a;
                                    kdVar106 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar106 == null) {
                                        try {
                                            objF79 = new lh7(q40.H(kz4.a(cls21, false, null)), op.X);
                                        } catch (Throwable th106) {
                                            objF79 = tn2.f(th106);
                                        }
                                        if (a56.b(objF79)) {
                                            objF79 = null;
                                        }
                                        lh7VarG74 = (lh7) objF79;
                                        if (lh7VarG74 == null) {
                                            lh7VarG74 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar106 = new kd(lh7VarG74, ih7VarH34);
                                    }
                                    kd[] kdVarArr83 = {kdVar106};
                                    h56Var74 = (h56) j56.a().get(Unit.class);
                                    if (h56Var74 == null) {
                                        x93VarS74 = un2.s(Unit.class);
                                        if (x93VarS74 == null) {
                                            x93VarS74 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var152 = new h56(x93VarS74);
                                        j56.a().put(Unit.class, h56Var152);
                                        h56Var74 = h56Var152;
                                    }
                                    ih0Var4.j().put("clear", new u47("clear", kdVarArr83, h56Var74, new bp(this, 13)));
                                    ih7VarH35 = ih0Var4.h();
                                    Map map87 = od.a;
                                    kdVar107 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar107 != null) {
                                        kdVar108 = kdVar107;
                                    } else {
                                        try {
                                            objF71 = new lh7(q40.H(kz4.a(cls21, false, null)), op.Y);
                                        } catch (Throwable th107) {
                                            objF71 = tn2.f(th107);
                                        }
                                        if (a56.b(objF71)) {
                                            objF71 = null;
                                        }
                                        lh7VarG66 = (lh7) objF71;
                                        if (lh7VarG66 == null) {
                                            lh7VarG66 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar108 = new kd(lh7VarG66, ih7VarH35);
                                    }
                                    Map map88 = od.a;
                                    kdVar109 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                                    if (kdVar109 != null) {
                                        kdVar110 = kdVar109;
                                    } else {
                                        try {
                                            objF72 = new lh7(q40.H(kz4.k), op.Z);
                                        } catch (Throwable th108) {
                                            objF72 = tn2.f(th108);
                                        }
                                        if (a56.b(objF72)) {
                                            objF72 = null;
                                        }
                                        lh7VarG67 = (lh7) objF72;
                                        if (lh7VarG67 == null) {
                                            lh7VarG67 = x78.G(iz5.d(cls24));
                                        }
                                        kdVar110 = new kd(lh7VarG67, ih7VarH35);
                                    }
                                    Map map89 = od.a;
                                    kdVar111 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                                    if (kdVar111 != null) {
                                        kdVar112 = kdVar111;
                                        cls26 = cls8;
                                    } else {
                                        try {
                                            cls26 = cls8;
                                            try {
                                                objF73 = new lh7(q40.H(kz4.a(cls26, true, gd4.a)), op.a0);
                                            } catch (Throwable th109) {
                                                th10 = th109;
                                                objF73 = tn2.f(th10);
                                            }
                                        } catch (Throwable th110) {
                                            th10 = th110;
                                            cls26 = cls8;
                                        }
                                        if (a56.b(objF73)) {
                                            objF73 = null;
                                        }
                                        lh7VarG68 = (lh7) objF73;
                                        if (lh7VarG68 == null) {
                                            lh7VarG68 = x78.G(iz5.b(cls26));
                                        }
                                        kdVar112 = new kd(lh7VarG68, ih7VarH35);
                                    }
                                    Map map90 = od.a;
                                    kdVar113 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                                    if (kdVar113 == null) {
                                        try {
                                            cls27 = cls29;
                                            try {
                                                objF74 = new lh7(q40.H(kz4.a(cls27, true, so.a)), op.b0);
                                            } catch (Throwable th111) {
                                                th11 = th111;
                                                objF74 = tn2.f(th11);
                                            }
                                        } catch (Throwable th112) {
                                            th11 = th112;
                                            cls27 = cls29;
                                        }
                                        if (a56.b(objF74)) {
                                            objF74 = null;
                                        }
                                        lh7VarG69 = (lh7) objF74;
                                        if (lh7VarG69 == null) {
                                            lh7VarG69 = x78.G(iz5.b(cls27));
                                        }
                                        kdVar113 = new kd(lh7VarG69, ih7VarH35);
                                    }
                                    kd[] kdVarArr84 = {kdVar108, kdVar110, kdVar112, kdVar113};
                                    h56Var75 = (h56) j56.a().get(Unit.class);
                                    if (h56Var75 == null) {
                                        x93VarS75 = un2.s(Unit.class);
                                        if (x93VarS75 == null) {
                                            x93VarS75 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var153 = new h56(x93VarS75);
                                        j56.a().put(Unit.class, h56Var153);
                                        h56Var75 = h56Var153;
                                    }
                                    ih0Var4.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr84, h56Var75, new bp(this, 14)));
                                    ih7VarH36 = ih0Var4.h();
                                    Map map91 = od.a;
                                    kdVar114 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar114 != null) {
                                        kdVar115 = kdVar114;
                                    } else {
                                        try {
                                            objF75 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.y);
                                        } catch (Throwable th113) {
                                            objF75 = tn2.f(th113);
                                        }
                                        if (a56.b(objF75)) {
                                            objF75 = null;
                                        }
                                        lh7VarG70 = (lh7) objF75;
                                        if (lh7VarG70 == null) {
                                            lh7VarG70 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar115 = new kd(lh7VarG70, ih7VarH36);
                                    }
                                    Map map92 = od.a;
                                    kdVar116 = (kd) od.a().get(new Pair(iz5.a(cls26), Boolean.FALSE));
                                    if (kdVar116 == null) {
                                        try {
                                            objF76 = new lh7(q40.H(kz4.a(cls26, false, gd4.a)), sp.z);
                                        } catch (Throwable th114) {
                                            objF76 = tn2.f(th114);
                                        }
                                        if (a56.b(objF76)) {
                                            objF76 = null;
                                        }
                                        lh7VarG71 = (lh7) objF76;
                                        if (lh7VarG71 == null) {
                                            lh7VarG71 = x78.G(iz5.d(cls26));
                                        }
                                        kdVar116 = new kd(lh7VarG71, ih7VarH36);
                                    }
                                    kd[] kdVarArr85 = {kdVar115, kdVar116};
                                    h56Var76 = (h56) j56.a().get(Unit.class);
                                    if (h56Var76 == null) {
                                        x93VarS76 = un2.s(Unit.class);
                                        if (x93VarS76 == null) {
                                            x93VarS76 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var154 = new h56(x93VarS76);
                                        j56.a().put(Unit.class, h56Var154);
                                        h56Var76 = h56Var154;
                                    }
                                    ih0Var4.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr85, h56Var76, new bp(this, 16)));
                                    ih7VarH37 = ih0Var4.h();
                                    Map map93 = od.a;
                                    kdVar117 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar117 == null) {
                                        try {
                                            objF78 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.A);
                                        } catch (Throwable th115) {
                                            objF78 = tn2.f(th115);
                                        }
                                        if (a56.b(objF78)) {
                                            objF78 = null;
                                        }
                                        lh7VarG73 = (lh7) objF78;
                                        if (lh7VarG73 == null) {
                                            lh7VarG73 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar117 = new kd(lh7VarG73, ih7VarH37);
                                    }
                                    kd[] kdVarArr86 = {kdVar117};
                                    h56Var77 = (h56) j56.a().get(Unit.class);
                                    if (h56Var77 == null) {
                                        x93VarS77 = un2.s(Unit.class);
                                        if (x93VarS77 == null) {
                                            x93VarS77 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var155 = new h56(x93VarS77);
                                        j56.a().put(Unit.class, h56Var155);
                                        h56Var77 = h56Var155;
                                    }
                                    ih0Var4.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr86, h56Var77, new bp(this, 17)));
                                    ih7VarH38 = ih0Var4.h();
                                    Map map94 = od.a;
                                    kdVar118 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                                    if (kdVar118 == null) {
                                        try {
                                            objF77 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.B);
                                        } catch (Throwable th116) {
                                            objF77 = tn2.f(th116);
                                        }
                                        if (a56.b(objF77)) {
                                            objF77 = null;
                                        }
                                        lh7VarG72 = (lh7) objF77;
                                        if (lh7VarG72 == null) {
                                            lh7VarG72 = x78.G(iz5.d(cls21));
                                        }
                                        kdVar118 = new kd(lh7VarG72, ih7VarH38);
                                    }
                                    kd[] kdVarArr87 = {kdVar118};
                                    h56Var78 = (h56) j56.a().get(Unit.class);
                                    if (h56Var78 == null) {
                                        x93VarS78 = un2.s(Unit.class);
                                        if (x93VarS78 == null) {
                                            x93VarS78 = un2.w(Unit.class, null);
                                        }
                                        h56 h56Var156 = new h56(x93VarS78);
                                        j56.a().put(Unit.class, h56Var156);
                                        h56Var78 = h56Var156;
                                    }
                                    ih0Var4.j().put("destroy", new u47("destroy", kdVarArr87, h56Var78, new bp(this, 18)));
                                    lf4Var.n().add(ih0Var4.l());
                                    mf4 mf4VarM = lf4Var.m();
                                    xq7.w();
                                    return mf4VarM;
                                }
                            } catch (Throwable th117) {
                                th2 = th117;
                                cls3 = expo.modules.audio.Metadata.class;
                            }
                            if (a56.b(objF23)) {
                                objF23 = null;
                            }
                            lh7VarG18 = (lh7) objF23;
                            if (lh7VarG18 == null) {
                                lh7VarG18 = x78.G(iz5.b(cls3));
                            }
                            kdVar24 = new kd(lh7VarG18, ih7VarH5);
                        }
                        kd kdVar1310 = kdVar24;
                        Map map210 = od.a;
                        cls4 = cls;
                        kdVar25 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                        if (kdVar25 == null) {
                            try {
                                try {
                                    em5 em5VarH3 = q40.H(kz4.a(cls29, true, so.a));
                                    cls29 = cls29;
                                    objF24 = new lh7(em5VarH3, sp.U);
                                } catch (Throwable th310) {
                                    th3 = th310;
                                    cls29 = cls29;
                                    objF24 = tn2.f(th3);
                                }
                            } catch (Throwable th410) {
                                th3 = th410;
                            }
                            if (a56.b(objF24)) {
                                objF24 = null;
                            }
                            lh7VarG19 = (lh7) objF24;
                            if (lh7VarG19 == null) {
                                lh7VarG19 = x78.G(iz5.b(cls29));
                            }
                            kdVar25 = new kd(lh7VarG19, ih7VarH5);
                        }
                        kd[] kdVarArr310 = {kdVar21, kdVar23, kdVar1310, kdVar25};
                        h56Var23 = (h56) j56.a().get(Unit.class);
                        if (h56Var23 == null) {
                            x93VarS23 = un2.s(Unit.class);
                            if (x93VarS23 == null) {
                                x93VarS23 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1010 = new h56(x93VarS23);
                            j56.a().put(Unit.class, h56Var1010);
                            h56Var23 = h56Var1010;
                        }
                        ih0Var2.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr310, h56Var23, new tp(this, 5)));
                        ih7VarH6 = ih0Var2.h();
                        Map map211 = od.a;
                        kdVar26 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar26 != null) {
                            kdVar27 = kdVar26;
                        } else {
                            try {
                                objF25 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.V);
                            } catch (Throwable th411) {
                                objF25 = tn2.f(th411);
                            }
                            if (a56.b(objF25)) {
                                objF25 = null;
                            }
                            lh7VarG20 = (lh7) objF25;
                            if (lh7VarG20 == null) {
                                lh7VarG20 = x78.G(iz5.d(cls2));
                            }
                            kdVar27 = new kd(lh7VarG20, ih7VarH6);
                        }
                        Map map212 = od.a;
                        kdVar28 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
                        if (kdVar28 == null) {
                            try {
                                objF26 = new lh7(q40.H(kz4.a(cls3, false, gd4.a)), sp.W);
                            } catch (Throwable th412) {
                                objF26 = tn2.f(th412);
                            }
                            if (a56.b(objF26)) {
                                objF26 = null;
                            }
                            lh7VarG21 = (lh7) objF26;
                            if (lh7VarG21 == null) {
                                lh7VarG21 = x78.G(iz5.d(cls3));
                            }
                            kdVar28 = new kd(lh7VarG21, ih7VarH6);
                        }
                        kd[] kdVarArr311 = {kdVar27, kdVar28};
                        h56Var24 = (h56) j56.a().get(Unit.class);
                        if (h56Var24 == null) {
                            x93VarS24 = un2.s(Unit.class);
                            if (x93VarS24 == null) {
                                x93VarS24 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1011 = new h56(x93VarS24);
                            j56.a().put(Unit.class, h56Var1011);
                            h56Var24 = h56Var1011;
                        }
                        ih0Var2.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr311, h56Var24, new tp(this, 6)));
                        ih7VarH7 = ih0Var2.h();
                        Map map213 = od.a;
                        kdVar29 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar29 == null) {
                            try {
                                objF92 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.X);
                            } catch (Throwable th413) {
                                objF92 = tn2.f(th413);
                            }
                            if (a56.b(objF92)) {
                                objF92 = null;
                            }
                            lh7VarG87 = (lh7) objF92;
                            if (lh7VarG87 == null) {
                                lh7VarG87 = x78.G(iz5.d(cls2));
                            }
                            kdVar29 = new kd(lh7VarG87, ih7VarH7);
                        }
                        kd[] kdVarArr312 = {kdVar29};
                        h56Var25 = (h56) j56.a().get(Unit.class);
                        if (h56Var25 == null) {
                            x93VarS25 = un2.s(Unit.class);
                            if (x93VarS25 == null) {
                                x93VarS25 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1012 = new h56(x93VarS25);
                            j56.a().put(Unit.class, h56Var1012);
                            h56Var25 = h56Var1012;
                        }
                        ih0Var2.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr312, h56Var25, new tp(this, 7)));
                        ih7VarH8 = ih0Var2.h();
                        Map map310 = od.a;
                        kdVar30 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar30 != null) {
                            kdVar31 = kdVar30;
                        } else {
                            try {
                                objF27 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.Y);
                            } catch (Throwable th414) {
                                objF27 = tn2.f(th414);
                            }
                            if (a56.b(objF27)) {
                                objF27 = null;
                            }
                            lh7VarG22 = (lh7) objF27;
                            if (lh7VarG22 == null) {
                                lh7VarG22 = x78.G(iz5.d(cls2));
                            }
                            kdVar31 = new kd(lh7VarG22, ih7VarH8);
                        }
                        Map map311 = od.a;
                        kdVar32 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar32 == null) {
                            try {
                                objF28 = new lh7(q40.H(kz4.k), sp.Z);
                            } catch (Throwable th415) {
                                objF28 = tn2.f(th415);
                            }
                            if (a56.b(objF28)) {
                                objF28 = null;
                            }
                            lh7VarG23 = (lh7) objF28;
                            if (lh7VarG23 == null) {
                                lh7VarG23 = x78.G(iz5.d(cls32));
                            }
                            kdVar32 = new kd(lh7VarG23, ih7VarH8);
                        }
                        kd[] kdVarArr313 = {kdVar31, kdVar32};
                        h56Var26 = (h56) j56.a().get(Unit.class);
                        if (h56Var26 == null) {
                            x93VarS26 = un2.s(Unit.class);
                            if (x93VarS26 == null) {
                                x93VarS26 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1013 = new h56(x93VarS26);
                            j56.a().put(Unit.class, h56Var1013);
                            h56Var26 = h56Var1013;
                        }
                        ih0Var2.j().put("setAudioSamplingEnabled", new u47("setAudioSamplingEnabled", kdVarArr313, h56Var26, new tp(this, 8)));
                        ih7VarH9 = ih0Var2.h();
                        Map map312 = od.a;
                        kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar33 != null) {
                            kdVar34 = kdVar33;
                        } else {
                            try {
                                objF29 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.K);
                            } catch (Throwable th416) {
                                objF29 = tn2.f(th416);
                            }
                            if (a56.b(objF29)) {
                                objF29 = null;
                            }
                            lh7VarG24 = (lh7) objF29;
                            if (lh7VarG24 == null) {
                                lh7VarG24 = x78.G(iz5.d(cls2));
                            }
                            kdVar34 = new kd(lh7VarG24, ih7VarH9);
                        }
                        Map map313 = od.a;
                        kdVar35 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar35 != null) {
                            kdVar36 = kdVar35;
                        } else {
                            try {
                                objF30 = new lh7(q40.H(kz4.g), sp.L);
                            } catch (Throwable th417) {
                                objF30 = tn2.f(th417);
                            }
                            if (a56.b(objF30)) {
                                objF30 = null;
                            }
                            lh7VarG25 = (lh7) objF30;
                            if (lh7VarG25 == null) {
                                lh7VarG25 = x78.G(iz5.d(cls33));
                            }
                            kdVar36 = new kd(lh7VarG25, ih7VarH9);
                        }
                        Map map314 = od.a;
                        kdVar37 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                        if (kdVar37 != null) {
                            kdVar38 = kdVar37;
                        } else {
                            try {
                                objF31 = new lh7(q40.H(kz4.h), sp.M);
                            } catch (Throwable th418) {
                                objF31 = tn2.f(th418);
                            }
                            if (a56.b(objF31)) {
                                objF31 = null;
                            }
                            lh7VarG26 = (lh7) objF31;
                            if (lh7VarG26 == null) {
                                lh7VarG26 = x78.G(iz5.b(Double.class));
                            }
                            kdVar38 = new kd(lh7VarG26, ih7VarH9);
                        }
                        Map map315 = od.a;
                        kdVar39 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                        if (kdVar39 == null) {
                            try {
                                objF32 = new lh7(q40.H(kz4.h), sp.N);
                            } catch (Throwable th419) {
                                objF32 = tn2.f(th419);
                            }
                            if (a56.b(objF32)) {
                                objF32 = null;
                            }
                            lh7VarG27 = (lh7) objF32;
                            if (lh7VarG27 == null) {
                                lh7VarG27 = x78.G(iz5.b(Double.class));
                            }
                            kdVar39 = new kd(lh7VarG27, ih7VarH9);
                        }
                        kdVarArr = new kd[]{kdVar34, kdVar36, kdVar38, kdVar39};
                        piVar = new pi(16);
                        if (t73.d(Unit.class, cls31)) {
                            imVar6 = new j30("seekTo", kdVarArr, piVar, 3);
                            cls7 = cls30;
                            cls6 = cls33;
                            cls5 = cls32;
                        } else {
                            cls5 = cls32;
                            if (t73.d(Unit.class, cls5)) {
                                imVar6 = new j30("seekTo", kdVarArr, piVar, 0);
                                cls7 = cls30;
                                cls6 = cls33;
                            } else {
                                cls6 = cls33;
                                if (t73.d(Unit.class, cls6)) {
                                    imVar6 = new j30("seekTo", kdVarArr, piVar, 1);
                                    cls7 = cls30;
                                } else {
                                    cls7 = cls30;
                                    if (t73.d(Unit.class, cls7)) {
                                        imVar6 = new j30("seekTo", kdVarArr, piVar, 2);
                                    } else if (t73.d(Unit.class, String.class)) {
                                        imVar6 = new j30("seekTo", kdVarArr, piVar, 4);
                                    } else {
                                        imVar6 = new im("seekTo", kdVarArr, piVar, 1);
                                    }
                                }
                            }
                        }
                        ih0Var2.f().put("seekTo", imVar6);
                        imVar6.g();
                        ih7VarH10 = ih0Var2.h();
                        Map map316 = od.a;
                        kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar40 == null) {
                            try {
                                objF33 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.b0);
                            } catch (Throwable th510) {
                                objF33 = tn2.f(th510);
                            }
                            if (a56.b(objF33)) {
                                objF33 = null;
                            }
                            lh7VarG28 = (lh7) objF33;
                            if (lh7VarG28 == null) {
                                lh7VarG28 = x78.G(iz5.d(cls2));
                            }
                            kdVar40 = new kd(lh7VarG28, ih7VarH10);
                        }
                        kd kdVar1311 = kdVar40;
                        Map map317 = od.a;
                        cls8 = cls3;
                        kdVar41 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                        if (kdVar41 == null) {
                            try {
                                objF34 = new lh7(q40.H(kz4.e), up.y);
                            } catch (Throwable th511) {
                                objF34 = tn2.f(th511);
                            }
                            if (a56.b(objF34)) {
                                objF34 = null;
                            }
                            lh7VarG29 = (lh7) objF34;
                            if (lh7VarG29 == null) {
                                lh7VarG29 = x78.G(iz5.d(cls7));
                            }
                            kdVar41 = new kd(lh7VarG29, ih7VarH10);
                        }
                        kd[] kdVarArr314 = {kdVar1311, kdVar41};
                        h56Var27 = (h56) j56.a().get(wb3.class);
                        if (h56Var27 == null) {
                            x93VarS27 = un2.s(wb3.class);
                            if (x93VarS27 == null) {
                                x93VarS27 = un2.w(wb3.class, null);
                            }
                            h56 h56Var1014 = new h56(x93VarS27);
                            j56.a().put(wb3.class, h56Var1014);
                            h56Var27 = h56Var1014;
                        }
                        ih0Var2.j().put("setPlaybackRate", new u47("setPlaybackRate", kdVarArr314, h56Var27, new tp(this, 9)));
                        ih7VarH11 = ih0Var2.h();
                        Map map318 = od.a;
                        kdVar42 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar42 == null) {
                            try {
                                objF91 = new lh7(q40.H(kz4.a(cls2, false, null)), up.z);
                            } catch (Throwable th512) {
                                objF91 = tn2.f(th512);
                            }
                            if (a56.b(objF91)) {
                                objF91 = null;
                            }
                            lh7VarG86 = (lh7) objF91;
                            if (lh7VarG86 == null) {
                                lh7VarG86 = x78.G(iz5.d(cls2));
                            }
                            kdVar42 = new kd(lh7VarG86, ih7VarH11);
                        }
                        kd[] kdVarArr315 = {kdVar42};
                        h56Var28 = (h56) j56.a().get(Unit.class);
                        if (h56Var28 == null) {
                            x93VarS28 = un2.s(Unit.class);
                            if (x93VarS28 == null) {
                                x93VarS28 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1015 = new h56(x93VarS28);
                            j56.a().put(Unit.class, h56Var1015);
                            h56Var28 = h56Var1015;
                        }
                        ih0Var2.j().put("remove", new u47("remove", kdVarArr315, h56Var28, new tp(this, 10)));
                        lf4Var.n().add(ih0Var2.l());
                        nh3VarA2 = iz5.a(AudioRecorder.class);
                        hf4VarP2 = lf4Var.p();
                        if (hf4VarP2 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext5 = hf4VarP2.getAppContext();
                        String simpleName5 = yh7.q(nh3VarA2).getSimpleName();
                        Map map319 = od.a;
                        kdVar43 = (kd) od.a().get(new Pair(iz5.a(AudioRecorder.class), Boolean.FALSE));
                        if (kdVar43 != null) {
                            kdVar44 = kdVar43;
                            cls9 = AudioRecorder.class;
                        } else {
                            cls9 = AudioRecorder.class;
                            try {
                                objF35 = new lh7(q40.H(kz4.a(cls9, false, null)), op.D);
                            } catch (Throwable th513) {
                                objF35 = tn2.f(th513);
                            }
                            if (a56.b(objF35)) {
                                objF35 = null;
                            }
                            lh7VarG30 = (lh7) objF35;
                            if (lh7VarG30 == null) {
                                lh7VarG30 = x78.G(iz5.d(cls9));
                            }
                            kdVar44 = new kd(lh7VarG30, null);
                        }
                        ih0Var = new ih0(appContext5, simpleName5, nh3VarA2, kdVar44, lf4Var.h());
                        ih7VarH12 = ih0Var.h();
                        Map map410 = od.a;
                        kdVar45 = (kd) od.a().get(new Pair(iz5.a(RecordingOptions.class), Boolean.FALSE));
                        if (kdVar45 != null) {
                            cls10 = RecordingOptions.class;
                        } else {
                            try {
                                cls10 = RecordingOptions.class;
                                try {
                                    objF36 = new lh7(q40.H(kz4.a(cls10, false, gw5.a)), up.L);
                                } catch (Throwable th514) {
                                    th4 = th514;
                                    objF36 = tn2.f(th4);
                                }
                            } catch (Throwable th515) {
                                th4 = th515;
                                cls10 = RecordingOptions.class;
                            }
                            if (a56.b(objF36)) {
                                objF36 = null;
                            }
                            lh7VarG31 = (lh7) objF36;
                            if (lh7VarG31 == null) {
                                lh7VarG31 = x78.G(iz5.d(cls10));
                            }
                            kdVar45 = new kd(lh7VarG31, ih7VarH12);
                        }
                        kd[] kdVarArr316 = {kdVar45};
                        h56Var29 = (h56) j56.a().get(Object.class);
                        if (h56Var29 == null) {
                            x93VarS29 = un2.s(Object.class);
                            if (x93VarS29 == null) {
                                x93VarS29 = un2.w(Object.class, null);
                            }
                            h56 h56Var1016 = new h56(x93VarS29);
                            j56.a().put(Object.class, h56Var1016);
                            h56Var29 = h56Var1016;
                        }
                        cls11 = cls7;
                        ih0Var.n(new u47("constructor", kdVarArr316, h56Var29, new tp(this, 27)));
                        qd5 qd5Var110 = new qd5(ih0Var.m().a(), "id");
                        kd[] kdVarArr317 = {new kd(qd5Var110.c())};
                        h56Var30 = (h56) j56.a().get(String.class);
                        if (h56Var30 != null) {
                            cls6 = cls6;
                        } else {
                            x93VarS30 = un2.s(String.class);
                            if (x93VarS30 == null) {
                                x93VarS30 = un2.w(String.class, null);
                            }
                            h56 h56Var1017 = new h56(x93VarS30);
                            j56.a().put(String.class, h56Var1017);
                            h56Var30 = h56Var1017;
                        }
                        cls12 = cls5;
                        u47 u47Var110 = new u47("get", kdVarArr317, h56Var30, new pi(25));
                        u47Var110.f(qd5Var110.c());
                        u47Var110.e();
                        qd5Var110.a(u47Var110);
                        ih0Var.i().put("id", qd5Var110);
                        qd5 qd5Var111 = new qd5(ih0Var.m().a(), "uri");
                        kd[] kdVarArr410 = {new kd(qd5Var111.c())};
                        h56Var31 = (h56) j56.a().get(String.class);
                        if (h56Var31 == null) {
                            x93VarS31 = un2.s(String.class);
                            if (x93VarS31 == null) {
                                x93VarS31 = un2.w(String.class, null);
                            }
                            h56 h56Var1018 = new h56(x93VarS31);
                            j56.a().put(String.class, h56Var1018);
                            h56Var31 = h56Var1018;
                        }
                        u47 u47Var210 = new u47("get", kdVarArr410, h56Var31, new pi(26));
                        u47Var210.f(qd5Var111.c());
                        u47Var210.e();
                        qd5Var111.a(u47Var210);
                        ih0Var.i().put("uri", qd5Var111);
                        qd5 qd5Var112 = new qd5(ih0Var.m().a(), "isRecording");
                        kd[] kdVarArr411 = {new kd(qd5Var112.c())};
                        h56Var32 = (h56) j56.a().get(Boolean.class);
                        if (h56Var32 == null) {
                            x93VarS32 = un2.s(Boolean.class);
                            if (x93VarS32 == null) {
                                x93VarS32 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1110 = new h56(x93VarS32);
                            j56.a().put(Boolean.class, h56Var1110);
                            h56Var32 = h56Var1110;
                        }
                        u47 u47Var211 = new u47("get", kdVarArr411, h56Var32, new pi(27));
                        u47Var211.f(qd5Var112.c());
                        u47Var211.e();
                        qd5Var112.a(u47Var211);
                        ih0Var.i().put("isRecording", qd5Var112);
                        qd5 qd5Var113 = new qd5(ih0Var.m().a(), "currentTime");
                        kd[] kdVarArr412 = {new kd(qd5Var113.c())};
                        h56Var33 = (h56) j56.a().get(Double.class);
                        if (h56Var33 == null) {
                            x93VarS33 = un2.s(Double.class);
                            if (x93VarS33 == null) {
                                x93VarS33 = un2.w(Double.class, null);
                            }
                            h56 h56Var1111 = new h56(x93VarS33);
                            j56.a().put(Double.class, h56Var1111);
                            h56Var33 = h56Var1111;
                        }
                        u47 u47Var212 = new u47("get", kdVarArr412, h56Var33, new pi(28));
                        u47Var212.f(qd5Var113.c());
                        u47Var212.e();
                        qd5Var113.a(u47Var212);
                        ih0Var.i().put("currentTime", qd5Var113);
                        em emVarA8 = ih0Var.a("prepareToRecordAsync");
                        String strB7 = emVarA8.b();
                        ih7VarA2 = emVarA8.a();
                        Map map411 = od.a;
                        kdVar46 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar46 == null) {
                            try {
                                objF37 = new lh7(q40.H(kz4.a(cls9, false, null)), up.M);
                            } catch (Throwable th516) {
                                objF37 = tn2.f(th516);
                            }
                            if (a56.b(objF37)) {
                                objF37 = null;
                            }
                            lh7VarG32 = (lh7) objF37;
                            if (lh7VarG32 == null) {
                                lh7VarG32 = x78.G(iz5.d(cls9));
                            }
                            kdVar46 = new kd(lh7VarG32, ih7VarA2);
                        }
                        kd kdVar1312 = kdVar46;
                        Map map412 = od.a;
                        kdVar47 = (kd) od.a().get(new Pair(iz5.a(cls10), Boolean.TRUE));
                        if (kdVar47 == null) {
                            try {
                                objF38 = new lh7(q40.H(kz4.a(cls10, true, gw5.a)), up.N);
                            } catch (Throwable th517) {
                                objF38 = tn2.f(th517);
                            }
                            if (a56.b(objF38)) {
                                objF38 = null;
                            }
                            lh7VarG33 = (lh7) objF38;
                            if (lh7VarG33 == null) {
                                lh7VarG33 = x78.G(iz5.b(cls10));
                            }
                            kdVar47 = new kd(lh7VarG33, ih7VarA2);
                        }
                        emVarA8.c(new f47(strB7, new kd[]{kdVar1312, kdVar47}, new pp(1, this, null)));
                        ih7VarH13 = ih0Var.h();
                        Map map413 = od.a;
                        kdVar48 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar48 != null) {
                            kdVar49 = kdVar48;
                        } else {
                            try {
                                objF39 = new lh7(q40.H(kz4.a(cls9, false, null)), up.T);
                            } catch (Throwable th518) {
                                objF39 = tn2.f(th518);
                            }
                            if (a56.b(objF39)) {
                                objF39 = null;
                            }
                            lh7VarG34 = (lh7) objF39;
                            if (lh7VarG34 == null) {
                                lh7VarG34 = x78.G(iz5.d(cls9));
                            }
                            kdVar49 = new kd(lh7VarG34, ih7VarH13);
                        }
                        Map map414 = od.a;
                        kdVar50 = (kd) od.a().get(new Pair(iz5.a(RecordOptions.class), Boolean.TRUE));
                        if (kdVar50 == null) {
                            try {
                                cls13 = RecordOptions.class;
                                try {
                                    objF40 = new lh7(q40.H(kz4.a(cls13, true, fw5.a)), up.U);
                                } catch (Throwable th519) {
                                    th5 = th519;
                                    objF40 = tn2.f(th5);
                                }
                            } catch (Throwable th610) {
                                th5 = th610;
                                cls13 = RecordOptions.class;
                            }
                            if (a56.b(objF40)) {
                                objF40 = null;
                            }
                            lh7VarG35 = (lh7) objF40;
                            if (lh7VarG35 == null) {
                                lh7VarG35 = x78.G(iz5.b(cls13));
                            }
                            kdVar50 = new kd(lh7VarG35, ih7VarH13);
                        }
                        kd[] kdVarArr413 = {kdVar49, kdVar50};
                        h56Var34 = (h56) j56.a().get(Unit.class);
                        if (h56Var34 == null) {
                            x93VarS34 = un2.s(Unit.class);
                            if (x93VarS34 == null) {
                                x93VarS34 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1112 = new h56(x93VarS34);
                            j56.a().put(Unit.class, h56Var1112);
                            h56Var34 = h56Var1112;
                        }
                        ih0Var.j().put("record", new u47("record", kdVarArr413, h56Var34, new vp(this, 1)));
                        ih7VarH14 = ih0Var.h();
                        Map map415 = od.a;
                        kdVar51 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar51 != null) {
                            kdVar52 = kdVar51;
                        } else {
                            try {
                                objF41 = new lh7(q40.H(kz4.a(cls9, false, null)), up.V);
                            } catch (Throwable th611) {
                                objF41 = tn2.f(th611);
                            }
                            if (a56.b(objF41)) {
                                objF41 = null;
                            }
                            lh7VarG36 = (lh7) objF41;
                            if (lh7VarG36 == null) {
                                lh7VarG36 = x78.G(iz5.d(cls9));
                            }
                            kdVar52 = new kd(lh7VarG36, ih7VarH14);
                        }
                        Map map416 = od.a;
                        kdVar53 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar53 == null) {
                            try {
                                objF42 = new lh7(q40.H(kz4.g), up.W);
                            } catch (Throwable th612) {
                                objF42 = tn2.f(th612);
                            }
                            if (a56.b(objF42)) {
                                objF42 = null;
                            }
                            lh7VarG37 = (lh7) objF42;
                            if (lh7VarG37 == null) {
                                lh7VarG37 = x78.G(iz5.d(cls6));
                            }
                            kdVar53 = new kd(lh7VarG37, ih7VarH14);
                        }
                        kd[] kdVarArr414 = {kdVar52, kdVar53};
                        h56Var35 = (h56) j56.a().get(Unit.class);
                        if (h56Var35 == null) {
                            x93VarS35 = un2.s(Unit.class);
                            if (x93VarS35 == null) {
                                x93VarS35 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1113 = new h56(x93VarS35);
                            j56.a().put(Unit.class, h56Var1113);
                            h56Var35 = h56Var1113;
                        }
                        ih0Var.j().put("recordForDuration", new u47("recordForDuration", kdVarArr414, h56Var35, new vp(this, 2)));
                        ih7VarH15 = ih0Var.h();
                        Map map417 = od.a;
                        kdVar54 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar54 == null) {
                            try {
                                objF90 = new lh7(q40.H(kz4.a(cls9, false, null)), up.X);
                            } catch (Throwable th613) {
                                objF90 = tn2.f(th613);
                            }
                            if (a56.b(objF90)) {
                                objF90 = null;
                            }
                            lh7VarG85 = (lh7) objF90;
                            if (lh7VarG85 == null) {
                                lh7VarG85 = x78.G(iz5.d(cls9));
                            }
                            kdVar54 = new kd(lh7VarG85, ih7VarH15);
                        }
                        kd[] kdVarArr415 = {kdVar54};
                        h56Var36 = (h56) j56.a().get(Unit.class);
                        if (h56Var36 == null) {
                            x93VarS36 = un2.s(Unit.class);
                            if (x93VarS36 == null) {
                                x93VarS36 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1114 = new h56(x93VarS36);
                            j56.a().put(Unit.class, h56Var1114);
                            h56Var36 = h56Var1114;
                        }
                        ih0Var.j().put("pause", new u47("pause", kdVarArr415, h56Var36, new vp(this, 3)));
                        obj2 = obj;
                        if (t73.d(cls9, obj2)) {
                            j30Var6 = new im("stop", new kd[0], new np(this, 5), 0);
                            cls16 = cls11;
                            cls15 = cls6;
                            cls14 = cls12;
                        } else {
                            ih7VarH16 = ih0Var.h();
                            Map map418 = od.a;
                            kdVar55 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                            if (kdVar55 == null) {
                                try {
                                    objF43 = new lh7(q40.H(kz4.a(cls9, false, null)), up.J);
                                } catch (Throwable th614) {
                                    objF43 = tn2.f(th614);
                                }
                                if (a56.b(objF43)) {
                                    objF43 = null;
                                }
                                lh7VarG38 = (lh7) objF43;
                                if (lh7VarG38 == null) {
                                    lh7VarG38 = x78.G(iz5.d(cls9));
                                }
                                kdVar55 = new kd(lh7VarG38, ih7VarH16);
                            }
                            kdVarArr2 = new kd[]{kdVar55};
                            tpVar = new tp(this, 25);
                            if (t73.d(Bundle.class, cls31)) {
                                j30Var6 = new j30("stop", kdVarArr2, tpVar, 3);
                                cls16 = cls11;
                                cls15 = cls6;
                                cls14 = cls12;
                            } else {
                                cls14 = cls12;
                                if (t73.d(Bundle.class, cls14)) {
                                    str3 = "currentTime";
                                    str2 = "pause";
                                    j30Var6 = new j30("stop", kdVarArr2, tpVar, 0);
                                    cls16 = cls11;
                                    cls15 = cls6;
                                } else {
                                    cls15 = cls6;
                                    if (t73.d(Bundle.class, cls15)) {
                                        str2 = "pause";
                                        str3 = "currentTime";
                                        j30Var6 = new j30("stop", kdVarArr2, tpVar, 1);
                                        cls16 = cls11;
                                    } else {
                                        str2 = "pause";
                                        cls16 = cls11;
                                        if (t73.d(Bundle.class, cls16)) {
                                            str3 = "currentTime";
                                            j30Var6 = new j30("stop", kdVarArr2, tpVar, 2);
                                        } else {
                                            str3 = "currentTime";
                                            if (t73.d(Bundle.class, String.class)) {
                                                imVar7 = new j30("stop", kdVarArr2, tpVar, 4);
                                            } else {
                                                imVar7 = new im("stop", kdVarArr2, tpVar, 1);
                                            }
                                            j30Var6 = imVar7;
                                        }
                                    }
                                }
                            }
                        }
                        ih0Var.f().put("stop", j30Var6);
                        ih7VarH17 = ih0Var.h();
                        Map map419 = od.a;
                        kdVar56 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar56 == null) {
                            try {
                                objF89 = new lh7(q40.H(kz4.a(cls9, false, null)), up.Y);
                            } catch (Throwable th615) {
                                objF89 = tn2.f(th615);
                            }
                            if (a56.b(objF89)) {
                                objF89 = null;
                            }
                            lh7VarG84 = (lh7) objF89;
                            if (lh7VarG84 == null) {
                                lh7VarG84 = x78.G(iz5.d(cls9));
                            }
                            kdVar56 = new kd(lh7VarG84, ih7VarH17);
                        }
                        kd[] kdVarArr416 = {kdVar56};
                        h56Var37 = (h56) j56.a().get(Bundle.class);
                        if (h56Var37 == null) {
                            x93VarS37 = un2.s(Bundle.class);
                            if (x93VarS37 == null) {
                                x93VarS37 = un2.w(Bundle.class, null);
                            }
                            h56 h56Var1115 = new h56(x93VarS37);
                            j56.a().put(Bundle.class, h56Var1115);
                            h56Var37 = h56Var1115;
                        }
                        ih0Var.j().put("getStatus", new u47("getStatus", kdVarArr416, h56Var37, new pi(24)));
                        if (t73.d(cls9, obj2)) {
                            imVar9 = new im("getCurrentInput", new kd[0], new np(this, 6), 0);
                        } else {
                            ih7VarH18 = ih0Var.h();
                            Map map510 = od.a;
                            kdVar57 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                            if (kdVar57 == null) {
                                try {
                                    objF44 = new lh7(q40.H(kz4.a(cls9, false, null)), up.K);
                                } catch (Throwable th616) {
                                    objF44 = tn2.f(th616);
                                }
                                if (a56.b(objF44)) {
                                    objF44 = null;
                                }
                                lh7VarG39 = (lh7) objF44;
                                if (lh7VarG39 == null) {
                                    lh7VarG39 = x78.G(iz5.d(cls9));
                                }
                                kdVar57 = new kd(lh7VarG39, ih7VarH18);
                            }
                            kdVarArr3 = new kd[]{kdVar57};
                            tpVar2 = new tp(this, 26);
                            if (t73.d(Bundle.class, cls31)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 3);
                            } else if (t73.d(Bundle.class, cls14)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 0);
                            } else if (t73.d(Bundle.class, cls15)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 1);
                            } else if (t73.d(Bundle.class, cls16)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 2);
                            } else if (t73.d(Bundle.class, String.class)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 4);
                            } else {
                                imVar8 = new im("getCurrentInput", kdVarArr3, tpVar2, 1);
                            }
                            imVar9 = imVar8;
                        }
                        ih0Var.f().put("getCurrentInput", imVar9);
                        ih7VarH19 = ih0Var.h();
                        Map map511 = od.a;
                        kdVar58 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar58 == null) {
                            try {
                                objF88 = new lh7(q40.H(kz4.a(cls9, false, null)), up.O);
                            } catch (Throwable th617) {
                                objF88 = tn2.f(th617);
                            }
                            if (a56.b(objF88)) {
                                objF88 = null;
                            }
                            lh7VarG83 = (lh7) objF88;
                            if (lh7VarG83 == null) {
                                lh7VarG83 = x78.G(iz5.d(cls9));
                            }
                            kdVar58 = new kd(lh7VarG83, ih7VarH19);
                        }
                        kd[] kdVarArr417 = {kdVar58};
                        h56Var38 = (h56) j56.a().get(List.class);
                        if (h56Var38 == null) {
                            x93VarS38 = un2.s(List.class);
                            if (x93VarS38 == null) {
                                x93VarS38 = un2.w(List.class, null);
                            }
                            h56 h56Var1116 = new h56(x93VarS38);
                            j56.a().put(List.class, h56Var1116);
                            h56Var38 = h56Var1116;
                        }
                        ih0Var.j().put("getAvailableInputs", new u47("getAvailableInputs", kdVarArr417, h56Var38, new tp(this, 28)));
                        ih7VarH20 = ih0Var.h();
                        Map map512 = od.a;
                        kdVar59 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar59 != null) {
                            kdVar60 = kdVar59;
                        } else {
                            try {
                                objF45 = new lh7(q40.H(kz4.a(cls9, false, null)), up.P);
                            } catch (Throwable th618) {
                                objF45 = tn2.f(th618);
                            }
                            if (a56.b(objF45)) {
                                objF45 = null;
                            }
                            lh7VarG40 = (lh7) objF45;
                            if (lh7VarG40 == null) {
                                lh7VarG40 = x78.G(iz5.d(cls9));
                            }
                            kdVar60 = new kd(lh7VarG40, ih7VarH20);
                        }
                        Map map513 = od.a;
                        kdVar61 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                        if (kdVar61 == null) {
                            try {
                                objF46 = new lh7(q40.H(kz4.i), up.Q);
                            } catch (Throwable th619) {
                                objF46 = tn2.f(th619);
                            }
                            if (a56.b(objF46)) {
                                objF46 = null;
                            }
                            lh7VarG41 = (lh7) objF46;
                            if (lh7VarG41 == null) {
                                lh7VarG41 = x78.G(iz5.d(String.class));
                            }
                            kdVar61 = new kd(lh7VarG41, ih7VarH20);
                        }
                        kd[] kdVarArr418 = {kdVar60, kdVar61};
                        h56Var39 = (h56) j56.a().get(Unit.class);
                        if (h56Var39 == null) {
                            x93VarS39 = un2.s(Unit.class);
                            if (x93VarS39 == null) {
                                x93VarS39 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1117 = new h56(x93VarS39);
                            j56.a().put(Unit.class, h56Var1117);
                            h56Var39 = h56Var1117;
                        }
                        ih0Var.j().put("setInput", new u47("setInput", kdVarArr418, h56Var39, new tp(this, 29)));
                        ih7VarH21 = ih0Var.h();
                        Map map514 = od.a;
                        kdVar62 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar62 != null) {
                            kdVar63 = kdVar62;
                        } else {
                            try {
                                objF47 = new lh7(q40.H(kz4.a(cls9, false, null)), up.R);
                            } catch (Throwable th710) {
                                objF47 = tn2.f(th710);
                            }
                            if (a56.b(objF47)) {
                                objF47 = null;
                            }
                            lh7VarG42 = (lh7) objF47;
                            if (lh7VarG42 == null) {
                                lh7VarG42 = x78.G(iz5.d(cls9));
                            }
                            kdVar63 = new kd(lh7VarG42, ih7VarH21);
                        }
                        Map map515 = od.a;
                        kdVar64 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar64 == null) {
                            try {
                                objF48 = new lh7(q40.H(kz4.g), up.S);
                            } catch (Throwable th711) {
                                objF48 = tn2.f(th711);
                            }
                            if (a56.b(objF48)) {
                                objF48 = null;
                            }
                            lh7VarG43 = (lh7) objF48;
                            if (lh7VarG43 == null) {
                                lh7VarG43 = x78.G(iz5.d(cls15));
                            }
                            kdVar64 = new kd(lh7VarG43, ih7VarH21);
                        }
                        kd[] kdVarArr419 = {kdVar63, kdVar64};
                        h56Var40 = (h56) j56.a().get(Unit.class);
                        if (h56Var40 == null) {
                            x93VarS40 = un2.s(Unit.class);
                            if (x93VarS40 == null) {
                                x93VarS40 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1118 = new h56(x93VarS40);
                            j56.a().put(Unit.class, h56Var1118);
                            h56Var40 = h56Var1118;
                        }
                        ih0Var.j().put("startRecordingAtTime", new u47("startRecordingAtTime", kdVarArr419, h56Var40, new vp(this, 0)));
                        lf4Var.n().add(ih0Var.l());
                        nh3VarA3 = iz5.a(AudioStream.class);
                        hf4VarP3 = lf4Var.p();
                        if (hf4VarP3 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext6 = hf4VarP3.getAppContext();
                        String simpleName6 = yh7.q(nh3VarA3).getSimpleName();
                        Map map516 = od.a;
                        kdVar65 = (kd) od.a().get(new Pair(iz5.a(AudioStream.class), Boolean.FALSE));
                        if (kdVar65 != null) {
                            kdVar66 = kdVar65;
                            cls17 = AudioStream.class;
                        } else {
                            cls17 = AudioStream.class;
                            try {
                                objF49 = new lh7(q40.H(kz4.a(cls17, false, null)), op.E);
                            } catch (Throwable th712) {
                                objF49 = tn2.f(th712);
                            }
                            if (a56.b(objF49)) {
                                objF49 = null;
                            }
                            lh7VarG44 = (lh7) objF49;
                            if (lh7VarG44 == null) {
                                lh7VarG44 = x78.G(iz5.d(cls17));
                            }
                            kdVar66 = new kd(lh7VarG44, null);
                        }
                        ih0 ih0Var5 = new ih0(appContext6, simpleName6, nh3VarA3, kdVar66, lf4Var.h());
                        ih7VarH22 = ih0Var5.h();
                        Map map517 = od.a;
                        kdVar67 = (kd) od.a().get(new Pair(iz5.a(AudioStreamOptions.class), Boolean.FALSE));
                        if (kdVar67 == null) {
                            try {
                                cls18 = AudioStreamOptions.class;
                                try {
                                    objF50 = new lh7(q40.H(kz4.a(cls18, false, vr.a)), up.Z);
                                } catch (Throwable th713) {
                                    th6 = th713;
                                    objF50 = tn2.f(th6);
                                }
                            } catch (Throwable th714) {
                                th6 = th714;
                                cls18 = AudioStreamOptions.class;
                            }
                            if (a56.b(objF50)) {
                                objF50 = null;
                            }
                            lh7VarG45 = (lh7) objF50;
                            if (lh7VarG45 == null) {
                                lh7VarG45 = x78.G(iz5.d(cls18));
                            }
                            kdVar67 = new kd(lh7VarG45, ih7VarH22);
                        }
                        kd[] kdVarArr510 = {kdVar67};
                        h56Var41 = (h56) j56.a().get(Object.class);
                        if (h56Var41 == null) {
                            x93VarS41 = un2.s(Object.class);
                            if (x93VarS41 == null) {
                                x93VarS41 = un2.w(Object.class, null);
                            }
                            h56 h56Var1119 = new h56(x93VarS41);
                            j56.a().put(Object.class, h56Var1119);
                            h56Var41 = h56Var1119;
                        }
                        cls19 = cls16;
                        ih0Var5.n(new u47("constructor", kdVarArr510, h56Var41, new vp(this, 4)));
                        qd5 qd5Var114 = new qd5(ih0Var5.m().a(), "id");
                        cls20 = cls15;
                        kd[] kdVarArr511 = {new kd(qd5Var114.c())};
                        h56Var42 = (h56) j56.a().get(String.class);
                        if (h56Var42 != null) {
                            cls14 = cls14;
                        } else {
                            x93VarS42 = un2.s(String.class);
                            if (x93VarS42 == null) {
                                x93VarS42 = un2.w(String.class, null);
                            }
                            h56 h56Var1210 = new h56(x93VarS42);
                            j56.a().put(String.class, h56Var1210);
                            h56Var42 = h56Var1210;
                        }
                        u47 u47Var213 = new u47("get", kdVarArr511, h56Var42, new zp(0));
                        u47Var213.f(qd5Var114.c());
                        u47Var213.e();
                        qd5Var114.a(u47Var213);
                        ih0Var5.i().put("id", qd5Var114);
                        qd5 qd5Var210 = new qd5(ih0Var5.m().a(), "sampleRate");
                        kd[] kdVarArr512 = {new kd(qd5Var210.c())};
                        h56Var43 = (h56) j56.a().get(Integer.class);
                        if (h56Var43 == null) {
                            x93VarS43 = un2.s(Integer.class);
                            if (x93VarS43 == null) {
                                x93VarS43 = un2.w(Integer.class, null);
                            }
                            h56 h56Var1211 = new h56(x93VarS43);
                            j56.a().put(Integer.class, h56Var1211);
                            h56Var43 = h56Var1211;
                        }
                        u47 u47Var214 = new u47("get", kdVarArr512, h56Var43, new zp(1));
                        u47Var214.f(qd5Var210.c());
                        u47Var214.e();
                        qd5Var210.a(u47Var214);
                        ih0Var5.i().put("sampleRate", qd5Var210);
                        qd5 qd5Var211 = new qd5(ih0Var5.m().a(), "channels");
                        kd[] kdVarArr513 = {new kd(qd5Var211.c())};
                        h56Var44 = (h56) j56.a().get(Integer.class);
                        if (h56Var44 == null) {
                            x93VarS44 = un2.s(Integer.class);
                            if (x93VarS44 == null) {
                                x93VarS44 = un2.w(Integer.class, null);
                            }
                            h56 h56Var1212 = new h56(x93VarS44);
                            j56.a().put(Integer.class, h56Var1212);
                            h56Var44 = h56Var1212;
                        }
                        u47 u47Var215 = new u47("get", kdVarArr513, h56Var44, new zp(2));
                        u47Var215.f(qd5Var211.c());
                        u47Var215.e();
                        qd5Var211.a(u47Var215);
                        ih0Var5.i().put("channels", qd5Var211);
                        qd5 qd5Var212 = new qd5(ih0Var5.m().a(), "isStreaming");
                        kd[] kdVarArr514 = {new kd(qd5Var212.c())};
                        h56Var45 = (h56) j56.a().get(Boolean.class);
                        if (h56Var45 == null) {
                            x93VarS45 = un2.s(Boolean.class);
                            if (x93VarS45 == null) {
                                x93VarS45 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1213 = new h56(x93VarS45);
                            j56.a().put(Boolean.class, h56Var1213);
                            h56Var45 = h56Var1213;
                        }
                        u47 u47Var216 = new u47("get", kdVarArr514, h56Var45, new zp(3));
                        u47Var216.f(qd5Var212.c());
                        u47Var216.e();
                        qd5Var212.a(u47Var216);
                        ih0Var5.i().put("isStreaming", qd5Var212);
                        em emVarA9 = ih0Var5.a("start");
                        String strB8 = emVarA9.b();
                        ih7VarA3 = emVarA9.a();
                        Map map518 = od.a;
                        kdVar68 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar68 == null) {
                            try {
                                objF87 = new lh7(q40.H(kz4.a(cls17, false, null)), up.a0);
                            } catch (Throwable th715) {
                                objF87 = tn2.f(th715);
                            }
                            if (a56.b(objF87)) {
                                objF87 = null;
                            }
                            lh7VarG82 = (lh7) objF87;
                            if (lh7VarG82 == null) {
                                lh7VarG82 = x78.G(iz5.d(cls17));
                            }
                            kdVar68 = new kd(lh7VarG82, ih7VarA3);
                        }
                        emVarA9.c(new f47(strB8, new kd[]{kdVar68}, new wp(null, this)));
                        ih7VarH23 = ih0Var5.h();
                        Map map519 = od.a;
                        kdVar69 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar69 == null) {
                            try {
                                objF86 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.A);
                            } catch (Throwable th716) {
                                objF86 = tn2.f(th716);
                            }
                            if (a56.b(objF86)) {
                                objF86 = null;
                            }
                            lh7VarG81 = (lh7) objF86;
                            if (lh7VarG81 == null) {
                                lh7VarG81 = x78.G(iz5.d(cls17));
                            }
                            kdVar69 = new kd(lh7VarG81, ih7VarH23);
                        }
                        kd[] kdVarArr515 = {kdVar69};
                        h56Var46 = (h56) j56.a().get(Unit.class);
                        if (h56Var46 == null) {
                            x93VarS46 = un2.s(Unit.class);
                            if (x93VarS46 == null) {
                                x93VarS46 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1214 = new h56(x93VarS46);
                            j56.a().put(Unit.class, h56Var1214);
                            h56Var46 = h56Var1214;
                        }
                        ih0Var5.j().put("stop", new u47("stop", kdVarArr515, h56Var46, new pi(29)));
                        em emVarA10 = ih0Var5.a("startFileRecordingAsync");
                        String strB9 = emVarA10.b();
                        ih7VarA4 = emVarA10.a();
                        Map map610 = od.a;
                        kdVar70 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar70 != null) {
                            kdVar71 = kdVar70;
                        } else {
                            try {
                                objF51 = new lh7(q40.H(kz4.a(cls17, false, null)), up.b0);
                            } catch (Throwable th717) {
                                objF51 = tn2.f(th717);
                            }
                            if (a56.b(objF51)) {
                                objF51 = null;
                            }
                            lh7VarG46 = (lh7) objF51;
                            if (lh7VarG46 == null) {
                                lh7VarG46 = x78.G(iz5.d(cls17));
                            }
                            kdVar71 = new kd(lh7VarG46, ih7VarA4);
                        }
                        Map map611 = od.a;
                        kdVar72 = (kd) od.a().get(new Pair(iz5.a(cls28), Boolean.TRUE));
                        if (kdVar72 == null) {
                            try {
                                try {
                                    em5 em5VarH4 = q40.H(kz4.a(cls28, true, qr.a));
                                    cls28 = cls28;
                                    objF52 = new lh7(em5VarH4, xp.y);
                                } catch (Throwable th718) {
                                    th7 = th718;
                                    cls28 = cls28;
                                    objF52 = tn2.f(th7);
                                }
                            } catch (Throwable th719) {
                                th7 = th719;
                            }
                            if (a56.b(objF52)) {
                                objF52 = null;
                            }
                            lh7VarG47 = (lh7) objF52;
                            if (lh7VarG47 == null) {
                                lh7VarG47 = x78.G(iz5.b(cls28));
                            }
                            kdVar72 = new kd(lh7VarG47, ih7VarA4);
                        }
                        emVarA10.c(new f47(strB9, new kd[]{kdVar71, kdVar72}, new yp(null, ih0Var5, this)));
                        em emVarA11 = ih0Var5.a("stopFileRecordingAsync");
                        String strB10 = emVarA11.b();
                        ih7VarA5 = emVarA11.a();
                        Map map612 = od.a;
                        kdVar73 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar73 == null) {
                            try {
                                objF85 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.z);
                            } catch (Throwable th810) {
                                objF85 = tn2.f(th810);
                            }
                            if (a56.b(objF85)) {
                                objF85 = null;
                            }
                            lh7VarG80 = (lh7) objF85;
                            if (lh7VarG80 == null) {
                                lh7VarG80 = x78.G(iz5.d(cls17));
                            }
                            kdVar73 = new kd(lh7VarG80, ih7VarA5);
                        }
                        emVarA11.c(new f47(strB10, new kd[]{kdVar73}, new qp(1)));
                        lf4Var.n().add(ih0Var5.l());
                        nh3VarA4 = iz5.a(AudioPlaylist.class);
                        hf4VarP4 = lf4Var.p();
                        if (hf4VarP4 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext7 = hf4VarP4.getAppContext();
                        String simpleName7 = yh7.q(nh3VarA4).getSimpleName();
                        Map map613 = od.a;
                        kdVar74 = (kd) od.a().get(new Pair(iz5.a(AudioPlaylist.class), Boolean.FALSE));
                        if (kdVar74 != null) {
                            kdVar75 = kdVar74;
                            cls21 = AudioPlaylist.class;
                        } else {
                            cls21 = AudioPlaylist.class;
                            try {
                                objF53 = new lh7(q40.H(kz4.a(cls21, false, null)), op.F);
                            } catch (Throwable th811) {
                                objF53 = tn2.f(th811);
                            }
                            if (a56.b(objF53)) {
                                objF53 = null;
                            }
                            lh7VarG48 = (lh7) objF53;
                            if (lh7VarG48 == null) {
                                lh7VarG48 = x78.G(iz5.d(cls21));
                            }
                            kdVar75 = new kd(lh7VarG48, null);
                        }
                        ih0 ih0Var6 = new ih0(appContext7, simpleName7, nh3VarA4, kdVar75, lf4Var.h());
                        ih7VarH24 = ih0Var6.h();
                        Map map614 = od.a;
                        kdVar76 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
                        if (kdVar76 != null) {
                            kdVar77 = kdVar76;
                            cls22 = cls4;
                        } else {
                            try {
                                cls22 = cls4;
                                try {
                                    objF54 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.a(cls22, false, nr.a)))), op.L);
                                } catch (Throwable th812) {
                                    th8 = th812;
                                    objF54 = tn2.f(th8);
                                }
                            } catch (Throwable th813) {
                                th8 = th813;
                                cls22 = cls4;
                            }
                            if (a56.b(objF54)) {
                                objF54 = null;
                            }
                            lh7VarG49 = (lh7) objF54;
                            if (lh7VarG49 == null) {
                                lk3 lk3Var2 = lk3.c;
                                lh7VarG49 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls22))));
                            }
                            kdVar77 = new kd(lh7VarG49, ih7VarH24);
                        }
                        Map map615 = od.a;
                        kdVar78 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar78 != null) {
                            kdVar79 = kdVar78;
                        } else {
                            try {
                                objF55 = new lh7(q40.H(kz4.g), op.M);
                            } catch (Throwable th814) {
                                objF55 = tn2.f(th814);
                            }
                            if (a56.b(objF55)) {
                                objF55 = null;
                            }
                            lh7VarG50 = (lh7) objF55;
                            if (lh7VarG50 == null) {
                                lh7VarG50 = x78.G(iz5.d(cls20));
                            }
                            kdVar79 = new kd(lh7VarG50, ih7VarH24);
                        }
                        Map map616 = od.a;
                        kdVar80 = (kd) od.a().get(new Pair(iz5.a(LoopMode.class), Boolean.FALSE));
                        if (kdVar80 != null) {
                            cls23 = LoopMode.class;
                        } else {
                            cls23 = LoopMode.class;
                            try {
                                objF56 = new lh7(q40.H(kz4.a(cls23, false, null)), op.N);
                            } catch (Throwable th815) {
                                objF56 = tn2.f(th815);
                            }
                            if (a56.b(objF56)) {
                                objF56 = null;
                            }
                            lh7VarG51 = (lh7) objF56;
                            if (lh7VarG51 == null) {
                                lh7VarG51 = x78.G(iz5.d(cls23));
                            }
                            kdVar80 = new kd(lh7VarG51, ih7VarH24);
                        }
                        kd[] kdVarArr516 = {kdVar77, kdVar79, kdVar80};
                        h56Var47 = (h56) j56.a().get(Object.class);
                        if (h56Var47 == null) {
                            x93VarS47 = un2.s(Object.class);
                            if (x93VarS47 == null) {
                                x93VarS47 = un2.w(Object.class, null);
                            }
                            h56 h56Var1215 = new h56(x93VarS47);
                            j56.a().put(Object.class, h56Var1215);
                            h56Var47 = h56Var1215;
                        }
                        ih0Var6.n(new u47("constructor", kdVarArr516, h56Var47, new bp(this, 8)));
                        qd5 qd5Var213 = new qd5(ih0Var6.m().a(), "id");
                        kd[] kdVarArr517 = {new kd(qd5Var213.c())};
                        h56Var48 = (h56) j56.a().get(String.class);
                        if (h56Var48 == null) {
                            x93VarS48 = un2.s(String.class);
                            if (x93VarS48 == null) {
                                x93VarS48 = un2.w(String.class, null);
                            }
                            h56 h56Var1216 = new h56(x93VarS48);
                            j56.a().put(String.class, h56Var1216);
                            h56Var48 = h56Var1216;
                        }
                        u47 u47Var217 = new u47("get", kdVarArr517, h56Var48, new pi(11));
                        u47Var217.f(qd5Var213.c());
                        u47Var217.e();
                        qd5Var213.a(u47Var217);
                        ih0Var6.i().put("id", qd5Var213);
                        qd5 qd5Var214 = new qd5(ih0Var6.m().a(), "currentIndex");
                        kd[] kdVarArr518 = {new kd(qd5Var214.c())};
                        h56Var49 = (h56) j56.a().get(Integer.class);
                        if (h56Var49 == null) {
                            x93VarS49 = un2.s(Integer.class);
                            if (x93VarS49 == null) {
                                x93VarS49 = un2.w(Integer.class, null);
                            }
                            h56 h56Var1217 = new h56(x93VarS49);
                            j56.a().put(Integer.class, h56Var1217);
                            h56Var49 = h56Var1217;
                        }
                        u47 u47Var218 = new u47("get", kdVarArr518, h56Var49, new bp(this, 26));
                        u47Var218.f(qd5Var214.c());
                        u47Var218.e();
                        qd5Var214.a(u47Var218);
                        ih0Var6.i().put("currentIndex", qd5Var214);
                        qd5 qd5Var215 = new qd5(ih0Var6.m().a(), "trackCount");
                        kd[] kdVarArr519 = {new kd(qd5Var215.c())};
                        h56Var50 = (h56) j56.a().get(Integer.class);
                        if (h56Var50 == null) {
                            x93VarS50 = un2.s(Integer.class);
                            if (x93VarS50 == null) {
                                x93VarS50 = un2.w(Integer.class, null);
                            }
                            h56 h56Var1218 = new h56(x93VarS50);
                            j56.a().put(Integer.class, h56Var1218);
                            h56Var50 = h56Var1218;
                        }
                        u47 u47Var219 = new u47("get", kdVarArr519, h56Var50, new bp(this, 27));
                        u47Var219.f(qd5Var215.c());
                        u47Var219.e();
                        qd5Var215.a(u47Var219);
                        ih0Var6.i().put("trackCount", qd5Var215);
                        qd5 qd5Var216 = new qd5(ih0Var6.m().a(), "sources");
                        kd[] kdVarArr610 = {new kd(qd5Var216.c())};
                        h56Var51 = (h56) j56.a().get(List.class);
                        if (h56Var51 == null) {
                            x93VarS51 = un2.s(List.class);
                            if (x93VarS51 == null) {
                                x93VarS51 = un2.w(List.class, null);
                            }
                            h56 h56Var1219 = new h56(x93VarS51);
                            j56.a().put(List.class, h56Var1219);
                            h56Var51 = h56Var1219;
                        }
                        u47 u47Var310 = new u47("get", kdVarArr610, h56Var51, new pi(12));
                        u47Var310.f(qd5Var216.c());
                        u47Var310.e();
                        qd5Var216.a(u47Var310);
                        ih0Var6.i().put("sources", qd5Var216);
                        qd5 qd5Var217 = new qd5(ih0Var6.m().a(), "playing");
                        kd[] kdVarArr611 = {new kd(qd5Var217.c())};
                        h56Var52 = (h56) j56.a().get(Boolean.class);
                        if (h56Var52 == null) {
                            x93VarS52 = un2.s(Boolean.class);
                            if (x93VarS52 == null) {
                                x93VarS52 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1310 = new h56(x93VarS52);
                            j56.a().put(Boolean.class, h56Var1310);
                            h56Var52 = h56Var1310;
                        }
                        u47 u47Var311 = new u47("get", kdVarArr611, h56Var52, new bp(this, 28));
                        u47Var311.f(qd5Var217.c());
                        u47Var311.e();
                        qd5Var217.a(u47Var311);
                        ih0Var6.i().put("playing", qd5Var217);
                        qd5 qd5Var218 = new qd5(ih0Var6.m().a(), "muted");
                        kd[] kdVarArr612 = {new kd(qd5Var218.c())};
                        h56Var53 = (h56) j56.a().get(Boolean.class);
                        if (h56Var53 == null) {
                            x93VarS53 = un2.s(Boolean.class);
                            if (x93VarS53 == null) {
                                x93VarS53 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1311 = new h56(x93VarS53);
                            j56.a().put(Boolean.class, h56Var1311);
                            h56Var53 = h56Var1311;
                        }
                        u47 u47Var312 = new u47("get", kdVarArr612, h56Var53, new pi(13));
                        u47Var312.f(qd5Var218.c());
                        u47Var312.e();
                        qd5Var218.a(u47Var312);
                        ih0Var6.i().put("muted", qd5Var218);
                        kd kdVar1313 = new kd(qd5Var218.c());
                        Map map617 = od.a;
                        kdVar81 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                        if (kdVar81 == null) {
                            try {
                                objF57 = new lh7(q40.H(kz4.l), sp.G);
                            } catch (Throwable th816) {
                                objF57 = tn2.f(th816);
                            }
                            if (a56.b(objF57)) {
                                objF57 = null;
                            }
                            lh7VarG52 = (lh7) objF57;
                            if (lh7VarG52 == null) {
                                lh7VarG52 = x78.G(iz5.b(Boolean.class));
                            }
                            kdVar81 = new kd(lh7VarG52, null);
                        }
                        kd[] kdVarArr613 = {kdVar1313, kdVar81};
                        h56Var54 = (h56) j56.a().get(Unit.class);
                        if (h56Var54 == null) {
                            x93VarS54 = un2.s(Unit.class);
                            if (x93VarS54 == null) {
                                x93VarS54 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1312 = new h56(x93VarS54);
                            j56.a().put(Unit.class, h56Var1312);
                            h56Var54 = h56Var1312;
                        }
                        String str7 = str;
                        u47 u47Var313 = new u47(str7, kdVarArr613, h56Var54, new pi(14));
                        u47Var313.f(qd5Var218.c());
                        u47Var313.e();
                        qd5Var218.b(u47Var313);
                        qd5 qd5Var219 = new qd5(ih0Var6.m().a(), "isLoaded");
                        kd[] kdVarArr614 = {new kd(qd5Var219.c())};
                        h56Var55 = (h56) j56.a().get(Boolean.class);
                        if (h56Var55 == null) {
                            x93VarS55 = un2.s(Boolean.class);
                            if (x93VarS55 == null) {
                                x93VarS55 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1313 = new h56(x93VarS55);
                            j56.a().put(Boolean.class, h56Var1313);
                            h56Var55 = h56Var1313;
                        }
                        u47 u47Var314 = new u47("get", kdVarArr614, h56Var55, new bp(this, 29));
                        u47Var314.f(qd5Var219.c());
                        u47Var314.e();
                        qd5Var219.a(u47Var314);
                        ih0Var6.i().put("isLoaded", qd5Var219);
                        qd5 qd5Var37 = new qd5(ih0Var6.m().a(), "isBuffering");
                        kd[] kdVarArr615 = {new kd(qd5Var37.c())};
                        h56Var56 = (h56) j56.a().get(Boolean.class);
                        if (h56Var56 == null) {
                            x93VarS56 = un2.s(Boolean.class);
                            if (x93VarS56 == null) {
                                x93VarS56 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var1314 = new h56(x93VarS56);
                            j56.a().put(Boolean.class, h56Var1314);
                            h56Var56 = h56Var1314;
                        }
                        u47 u47Var315 = new u47("get", kdVarArr615, h56Var56, new tp(this, 0));
                        u47Var315.f(qd5Var37.c());
                        u47Var315.e();
                        qd5Var37.a(u47Var315);
                        ih0Var6.i().put("isBuffering", qd5Var37);
                        String str8 = str3;
                        qd5 qd5Var38 = new qd5(ih0Var6.m().a(), str8);
                        kd[] kdVarArr616 = {new kd(qd5Var38.c())};
                        h56Var57 = (h56) j56.a().get(Double.class);
                        if (h56Var57 == null) {
                            x93VarS57 = un2.s(Double.class);
                            if (x93VarS57 == null) {
                                x93VarS57 = un2.w(Double.class, null);
                            }
                            h56 h56Var1315 = new h56(x93VarS57);
                            j56.a().put(Double.class, h56Var1315);
                            h56Var57 = h56Var1315;
                        }
                        u47 u47Var316 = new u47("get", kdVarArr616, h56Var57, new tp(this, 1));
                        u47Var316.f(qd5Var38.c());
                        u47Var316.e();
                        qd5Var38.a(u47Var316);
                        ih0Var6.i().put(str8, qd5Var38);
                        qd5 qd5Var39 = new qd5(ih0Var6.m().a(), "duration");
                        kd[] kdVarArr617 = {new kd(qd5Var39.c())};
                        h56Var58 = (h56) j56.a().get(Double.class);
                        if (h56Var58 == null) {
                            x93VarS58 = un2.s(Double.class);
                            if (x93VarS58 == null) {
                                x93VarS58 = un2.w(Double.class, null);
                            }
                            h56 h56Var1316 = new h56(x93VarS58);
                            j56.a().put(Double.class, h56Var1316);
                            h56Var58 = h56Var1316;
                        }
                        u47 u47Var317 = new u47("get", kdVarArr617, h56Var58, new bp(this, 22));
                        u47Var317.f(qd5Var39.c());
                        u47Var317.e();
                        qd5Var39.a(u47Var317);
                        ih0Var6.i().put("duration", qd5Var39);
                        qd5 qd5Var310 = new qd5(ih0Var6.m().a(), "volume");
                        kd[] kdVarArr618 = {new kd(qd5Var310.c())};
                        h56Var59 = (h56) j56.a().get(Float.class);
                        if (h56Var59 == null) {
                            x93VarS59 = un2.s(Float.class);
                            if (x93VarS59 == null) {
                                x93VarS59 = un2.w(Float.class, null);
                            }
                            h56 h56Var1317 = new h56(x93VarS59);
                            j56.a().put(Float.class, h56Var1317);
                            h56Var59 = h56Var1317;
                        }
                        u47 u47Var318 = new u47("get", kdVarArr618, h56Var59, new bp(this, 23));
                        u47Var318.f(qd5Var310.c());
                        u47Var318.e();
                        qd5Var310.a(u47Var318);
                        ih0Var6.i().put("volume", qd5Var310);
                        kd kdVar1314 = new kd(qd5Var310.c());
                        Map map618 = od.a;
                        kdVar82 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
                        if (kdVar82 == null) {
                            try {
                                objF58 = new lh7(q40.H(kz4.f), sp.H);
                            } catch (Throwable th817) {
                                objF58 = tn2.f(th817);
                            }
                            if (a56.b(objF58)) {
                                objF58 = null;
                            }
                            lh7VarG53 = (lh7) objF58;
                            if (lh7VarG53 == null) {
                                lh7VarG53 = x78.G(iz5.b(Float.class));
                            }
                            kdVar82 = new kd(lh7VarG53, null);
                        }
                        kd[] kdVarArr619 = {kdVar1314, kdVar82};
                        h56Var60 = (h56) j56.a().get(Unit.class);
                        if (h56Var60 == null) {
                            x93VarS60 = un2.s(Unit.class);
                            if (x93VarS60 == null) {
                                x93VarS60 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1318 = new h56(x93VarS60);
                            j56.a().put(Unit.class, h56Var1318);
                            h56Var60 = h56Var1318;
                        }
                        u47 u47Var319 = new u47(str7, kdVarArr619, h56Var60, new pi(15));
                        u47Var319.f(qd5Var310.c());
                        u47Var319.e();
                        qd5Var310.b(u47Var319);
                        qd5 qd5Var311 = new qd5(ih0Var6.m().a(), "playbackRate");
                        kd[] kdVarArr710 = {new kd(qd5Var311.c())};
                        h56Var61 = (h56) j56.a().get(Float.class);
                        if (h56Var61 == null) {
                            x93VarS61 = un2.s(Float.class);
                            if (x93VarS61 == null) {
                                x93VarS61 = un2.w(Float.class, null);
                            }
                            h56 h56Var1319 = new h56(x93VarS61);
                            j56.a().put(Float.class, h56Var1319);
                            h56Var61 = h56Var1319;
                        }
                        u47 u47Var45 = new u47("get", kdVarArr710, h56Var61, new bp(this, 24));
                        u47Var45.f(qd5Var311.c());
                        u47Var45.e();
                        qd5Var311.a(u47Var45);
                        ih0Var6.i().put("playbackRate", qd5Var311);
                        kd kdVar1315 = new kd(qd5Var311.c());
                        Map map619 = od.a;
                        kdVar83 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                        if (kdVar83 == null) {
                            try {
                                objF59 = new lh7(q40.H(kz4.e), sp.I);
                            } catch (Throwable th818) {
                                objF59 = tn2.f(th818);
                            }
                            if (a56.b(objF59)) {
                                objF59 = null;
                            }
                            lh7VarG54 = (lh7) objF59;
                            if (lh7VarG54 == null) {
                                lh7VarG54 = x78.G(iz5.d(cls19));
                            }
                            kdVar83 = new kd(lh7VarG54, null);
                        }
                        kd[] kdVarArr711 = {kdVar1315, kdVar83};
                        h56Var62 = (h56) j56.a().get(Unit.class);
                        if (h56Var62 == null) {
                            x93VarS62 = un2.s(Unit.class);
                            if (x93VarS62 == null) {
                                x93VarS62 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1410 = new h56(x93VarS62);
                            j56.a().put(Unit.class, h56Var1410);
                            h56Var62 = h56Var1410;
                        }
                        u47 u47Var46 = new u47(str7, kdVarArr711, h56Var62, new tp(this, 2));
                        u47Var46.f(qd5Var311.c());
                        u47Var46.e();
                        qd5Var311.b(u47Var46);
                        qd5 qd5Var312 = new qd5(ih0Var6.m().a(), "loop");
                        kd[] kdVarArr712 = {new kd(qd5Var312.c())};
                        h56Var63 = (h56) j56.a().get(String.class);
                        if (h56Var63 == null) {
                            x93VarS63 = un2.s(String.class);
                            if (x93VarS63 == null) {
                                x93VarS63 = un2.w(String.class, null);
                            }
                            h56 h56Var1411 = new h56(x93VarS63);
                            j56.a().put(String.class, h56Var1411);
                            h56Var63 = h56Var1411;
                        }
                        u47 u47Var47 = new u47("get", kdVarArr712, h56Var63, new pi(10));
                        u47Var47.f(qd5Var312.c());
                        u47Var47.e();
                        qd5Var312.a(u47Var47);
                        ih0Var6.i().put("loop", qd5Var312);
                        kd kdVar1316 = new kd(qd5Var312.c());
                        Map map710 = od.a;
                        kdVar84 = (kd) od.a().get(new Pair(iz5.a(cls23), Boolean.FALSE));
                        if (kdVar84 == null) {
                            try {
                                objF84 = new lh7(q40.H(kz4.a(cls23, false, null)), sp.J);
                            } catch (Throwable th819) {
                                objF84 = tn2.f(th819);
                            }
                            if (a56.b(objF84)) {
                                objF84 = null;
                            }
                            lh7VarG79 = (lh7) objF84;
                            if (lh7VarG79 == null) {
                                lh7VarG79 = x78.G(iz5.d(cls23));
                            }
                            kdVar84 = new kd(lh7VarG79, null);
                        }
                        kd[] kdVarArr713 = {kdVar1316, kdVar84};
                        h56Var64 = (h56) j56.a().get(Unit.class);
                        if (h56Var64 == null) {
                            x93VarS64 = un2.s(Unit.class);
                            if (x93VarS64 == null) {
                                x93VarS64 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1412 = new h56(x93VarS64);
                            j56.a().put(Unit.class, h56Var1412);
                            h56Var64 = h56Var1412;
                        }
                        u47 u47Var48 = new u47(str7, kdVarArr713, h56Var64, new tp(this, 3));
                        u47Var48.f(qd5Var312.c());
                        u47Var48.e();
                        qd5Var312.b(u47Var48);
                        qd5 qd5Var313 = new qd5(ih0Var6.m().a(), "currentStatus");
                        kd[] kdVarArr714 = {new kd(qd5Var313.c())};
                        h56Var65 = (h56) j56.a().get(Map.class);
                        if (h56Var65 == null) {
                            x93VarS65 = un2.s(Map.class);
                            if (x93VarS65 == null) {
                                x93VarS65 = un2.w(Map.class, null);
                            }
                            h56 h56Var1413 = new h56(x93VarS65);
                            j56.a().put(Map.class, h56Var1413);
                            h56Var65 = h56Var1413;
                        }
                        u47 u47Var49 = new u47("get", kdVarArr714, h56Var65, new bp(this, 25));
                        u47Var49.f(qd5Var313.c());
                        u47Var49.e();
                        qd5Var313.a(u47Var49);
                        ih0Var6.i().put("currentStatus", qd5Var313);
                        ih7VarH25 = ih0Var6.h();
                        Map map711 = od.a;
                        kdVar85 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar85 == null) {
                            try {
                                objF83 = new lh7(q40.H(kz4.a(cls21, false, null)), op.V);
                            } catch (Throwable th910) {
                                objF83 = tn2.f(th910);
                            }
                            if (a56.b(objF83)) {
                                objF83 = null;
                            }
                            lh7VarG78 = (lh7) objF83;
                            if (lh7VarG78 == null) {
                                lh7VarG78 = x78.G(iz5.d(cls21));
                            }
                            kdVar85 = new kd(lh7VarG78, ih7VarH25);
                        }
                        kd[] kdVarArr715 = {kdVar85};
                        h56Var66 = (h56) j56.a().get(Unit.class);
                        if (h56Var66 == null) {
                            x93VarS66 = un2.s(Unit.class);
                            if (x93VarS66 == null) {
                                x93VarS66 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1414 = new h56(x93VarS66);
                            j56.a().put(Unit.class, h56Var1414);
                            h56Var66 = h56Var1414;
                        }
                        ih0Var6.j().put("play", new u47("play", kdVarArr715, h56Var66, new bp(this, 15)));
                        ih7VarH26 = ih0Var6.h();
                        Map map712 = od.a;
                        kdVar86 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar86 == null) {
                            try {
                                objF82 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.C);
                            } catch (Throwable th911) {
                                objF82 = tn2.f(th911);
                            }
                            if (a56.b(objF82)) {
                                objF82 = null;
                            }
                            lh7VarG77 = (lh7) objF82;
                            if (lh7VarG77 == null) {
                                lh7VarG77 = x78.G(iz5.d(cls21));
                            }
                            kdVar86 = new kd(lh7VarG77, ih7VarH26);
                        }
                        kd[] kdVarArr716 = {kdVar86};
                        h56Var67 = (h56) j56.a().get(Unit.class);
                        if (h56Var67 == null) {
                            x93VarS67 = un2.s(Unit.class);
                            if (x93VarS67 == null) {
                                x93VarS67 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1415 = new h56(x93VarS67);
                            j56.a().put(Unit.class, h56Var1415);
                            h56Var67 = h56Var1415;
                        }
                        String str9 = str2;
                        ih0Var6.j().put(str9, new u47(str9, kdVarArr716, h56Var67, new bp(this, 19)));
                        ih7VarH27 = ih0Var6.h();
                        Map map713 = od.a;
                        kdVar87 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar87 == null) {
                            try {
                                objF81 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.D);
                            } catch (Throwable th912) {
                                objF81 = tn2.f(th912);
                            }
                            if (a56.b(objF81)) {
                                objF81 = null;
                            }
                            lh7VarG76 = (lh7) objF81;
                            if (lh7VarG76 == null) {
                                lh7VarG76 = x78.G(iz5.d(cls21));
                            }
                            kdVar87 = new kd(lh7VarG76, ih7VarH27);
                        }
                        kd[] kdVarArr717 = {kdVar87};
                        h56Var68 = (h56) j56.a().get(Unit.class);
                        if (h56Var68 == null) {
                            x93VarS68 = un2.s(Unit.class);
                            if (x93VarS68 == null) {
                                x93VarS68 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1416 = new h56(x93VarS68);
                            j56.a().put(Unit.class, h56Var1416);
                            h56Var68 = h56Var1416;
                        }
                        ih0Var6.j().put("next", new u47("next", kdVarArr717, h56Var68, new bp(this, 20)));
                        ih7VarH28 = ih0Var6.h();
                        Map map714 = od.a;
                        kdVar88 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar88 == null) {
                            try {
                                objF80 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.E);
                            } catch (Throwable th913) {
                                objF80 = tn2.f(th913);
                            }
                            if (a56.b(objF80)) {
                                objF80 = null;
                            }
                            lh7VarG75 = (lh7) objF80;
                            if (lh7VarG75 == null) {
                                lh7VarG75 = x78.G(iz5.d(cls21));
                            }
                            kdVar88 = new kd(lh7VarG75, ih7VarH28);
                        }
                        kd[] kdVarArr718 = {kdVar88};
                        h56Var69 = (h56) j56.a().get(Unit.class);
                        if (h56Var69 == null) {
                            x93VarS69 = un2.s(Unit.class);
                            if (x93VarS69 == null) {
                                x93VarS69 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1417 = new h56(x93VarS69);
                            j56.a().put(Unit.class, h56Var1417);
                            h56Var69 = h56Var1417;
                        }
                        ih0Var6.j().put("previous", new u47("previous", kdVarArr718, h56Var69, new bp(this, 21)));
                        ih7VarH29 = ih0Var6.h();
                        Map map715 = od.a;
                        kdVar89 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar89 != null) {
                            kdVar90 = kdVar89;
                        } else {
                            try {
                                objF60 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.F);
                            } catch (Throwable th914) {
                                objF60 = tn2.f(th914);
                            }
                            if (a56.b(objF60)) {
                                objF60 = null;
                            }
                            lh7VarG55 = (lh7) objF60;
                            if (lh7VarG55 == null) {
                                lh7VarG55 = x78.G(iz5.d(cls21));
                            }
                            kdVar90 = new kd(lh7VarG55, ih7VarH29);
                        }
                        Map map716 = od.a;
                        kdVar91 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar91 == null) {
                            try {
                                objF61 = new lh7(q40.H(kz4.a), op.O);
                            } catch (Throwable th915) {
                                objF61 = tn2.f(th915);
                            }
                            if (a56.b(objF61)) {
                                objF61 = null;
                            }
                            lh7VarG56 = (lh7) objF61;
                            if (lh7VarG56 == null) {
                                lh7VarG56 = x78.G(iz5.d(cls31));
                            }
                            kdVar91 = new kd(lh7VarG56, ih7VarH29);
                        }
                        kd[] kdVarArr719 = {kdVar90, kdVar91};
                        h56Var70 = (h56) j56.a().get(Unit.class);
                        if (h56Var70 == null) {
                            x93VarS70 = un2.s(Unit.class);
                            if (x93VarS70 == null) {
                                x93VarS70 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1418 = new h56(x93VarS70);
                            j56.a().put(Unit.class, h56Var1418);
                            h56Var70 = h56Var1418;
                        }
                        ih0Var6.j().put("skipTo", new u47("skipTo", kdVarArr719, h56Var70, new bp(this, 9)));
                        ih7VarH30 = ih0Var6.h();
                        Map map717 = od.a;
                        kdVar92 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar92 != null) {
                            kdVar93 = kdVar92;
                        } else {
                            try {
                                objF62 = new lh7(q40.H(kz4.a(cls21, false, null)), op.J);
                            } catch (Throwable th916) {
                                objF62 = tn2.f(th916);
                            }
                            if (a56.b(objF62)) {
                                objF62 = null;
                            }
                            lh7VarG57 = (lh7) objF62;
                            if (lh7VarG57 == null) {
                                lh7VarG57 = x78.G(iz5.d(cls21));
                            }
                            kdVar93 = new kd(lh7VarG57, ih7VarH30);
                        }
                        Map map718 = od.a;
                        kdVar94 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar94 == null) {
                            try {
                                objF63 = new lh7(q40.H(kz4.g), op.K);
                            } catch (Throwable th917) {
                                objF63 = tn2.f(th917);
                            }
                            if (a56.b(objF63)) {
                                objF63 = null;
                            }
                            lh7VarG58 = (lh7) objF63;
                            if (lh7VarG58 == null) {
                                lh7VarG58 = x78.G(iz5.d(cls20));
                            }
                            kdVar94 = new kd(lh7VarG58, ih7VarH30);
                        }
                        kdVarArr4 = new kd[]{kdVar93, kdVar94};
                        piVar2 = new pi(9);
                        if (t73.d(Unit.class, cls31)) {
                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 3);
                            cls24 = cls14;
                        } else {
                            cls24 = cls14;
                            if (t73.d(Unit.class, cls24)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 0);
                            } else if (t73.d(Unit.class, cls20)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 1);
                            } else if (t73.d(Unit.class, cls19)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 2);
                            } else if (t73.d(Unit.class, String.class)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 4);
                            } else {
                                imVar10 = new im("seekTo", kdVarArr4, piVar2, 1);
                            }
                        }
                        ih0Var6.f().put("seekTo", imVar10);
                        imVar10.g();
                        ih7VarH31 = ih0Var6.h();
                        Map map719 = od.a;
                        kdVar95 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar95 != null) {
                            kdVar96 = kdVar95;
                        } else {
                            try {
                                objF64 = new lh7(q40.H(kz4.a(cls21, false, null)), op.P);
                            } catch (Throwable th918) {
                                objF64 = tn2.f(th918);
                            }
                            if (a56.b(objF64)) {
                                objF64 = null;
                            }
                            lh7VarG59 = (lh7) objF64;
                            if (lh7VarG59 == null) {
                                lh7VarG59 = x78.G(iz5.d(cls21));
                            }
                            kdVar96 = new kd(lh7VarG59, ih7VarH31);
                        }
                        Map map810 = od.a;
                        kdVar97 = (kd) od.a().get(new Pair(iz5.a(cls22), Boolean.FALSE));
                        if (kdVar97 != null) {
                            cls25 = cls22;
                        } else {
                            try {
                                cls25 = cls22;
                                try {
                                    objF65 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.Q);
                                } catch (Throwable th919) {
                                    th9 = th919;
                                    objF65 = tn2.f(th9);
                                }
                            } catch (Throwable th1010) {
                                th9 = th1010;
                                cls25 = cls22;
                            }
                            if (a56.b(objF65)) {
                                objF65 = null;
                            }
                            lh7VarG60 = (lh7) objF65;
                            if (lh7VarG60 == null) {
                                lh7VarG60 = x78.G(iz5.d(cls25));
                            }
                            kdVar97 = new kd(lh7VarG60, ih7VarH31);
                        }
                        kd[] kdVarArr88 = {kdVar96, kdVar97};
                        h56Var71 = (h56) j56.a().get(Unit.class);
                        if (h56Var71 == null) {
                            x93VarS71 = un2.s(Unit.class);
                            if (x93VarS71 == null) {
                                x93VarS71 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1419 = new h56(x93VarS71);
                            j56.a().put(Unit.class, h56Var1419);
                            h56Var71 = h56Var1419;
                        }
                        ih0Var6.j().put("add", new u47("add", kdVarArr88, h56Var71, new bp(this, 10)));
                        ih7VarH32 = ih0Var6.h();
                        Map map811 = od.a;
                        kdVar98 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar98 != null) {
                            kdVar99 = kdVar98;
                        } else {
                            try {
                                objF66 = new lh7(q40.H(kz4.a(cls21, false, null)), op.R);
                            } catch (Throwable th1011) {
                                objF66 = tn2.f(th1011);
                            }
                            if (a56.b(objF66)) {
                                objF66 = null;
                            }
                            lh7VarG61 = (lh7) objF66;
                            if (lh7VarG61 == null) {
                                lh7VarG61 = x78.G(iz5.d(cls21));
                            }
                            kdVar99 = new kd(lh7VarG61, ih7VarH32);
                        }
                        Map map812 = od.a;
                        kdVar100 = (kd) od.a().get(new Pair(iz5.a(cls25), Boolean.FALSE));
                        if (kdVar100 != null) {
                            kdVar101 = kdVar100;
                        } else {
                            try {
                                objF67 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.S);
                            } catch (Throwable th1012) {
                                objF67 = tn2.f(th1012);
                            }
                            if (a56.b(objF67)) {
                                objF67 = null;
                            }
                            lh7VarG62 = (lh7) objF67;
                            if (lh7VarG62 == null) {
                                lh7VarG62 = x78.G(iz5.d(cls25));
                            }
                            kdVar101 = new kd(lh7VarG62, ih7VarH32);
                        }
                        Map map813 = od.a;
                        kdVar102 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar102 == null) {
                            try {
                                objF68 = new lh7(q40.H(kz4.a), op.T);
                            } catch (Throwable th1013) {
                                objF68 = tn2.f(th1013);
                            }
                            if (a56.b(objF68)) {
                                objF68 = null;
                            }
                            lh7VarG63 = (lh7) objF68;
                            if (lh7VarG63 == null) {
                                lh7VarG63 = x78.G(iz5.d(cls31));
                            }
                            kdVar102 = new kd(lh7VarG63, ih7VarH32);
                        }
                        kd[] kdVarArr89 = {kdVar99, kdVar101, kdVar102};
                        h56Var72 = (h56) j56.a().get(Unit.class);
                        if (h56Var72 == null) {
                            x93VarS72 = un2.s(Unit.class);
                            if (x93VarS72 == null) {
                                x93VarS72 = un2.w(Unit.class, null);
                            }
                            h56 h56Var157 = new h56(x93VarS72);
                            j56.a().put(Unit.class, h56Var157);
                            h56Var72 = h56Var157;
                        }
                        ih0Var6.j().put("insert", new u47("insert", kdVarArr89, h56Var72, new bp(this, 11)));
                        ih7VarH33 = ih0Var6.h();
                        Map map814 = od.a;
                        kdVar103 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar103 != null) {
                            kdVar104 = kdVar103;
                        } else {
                            try {
                                objF69 = new lh7(q40.H(kz4.a(cls21, false, null)), op.U);
                            } catch (Throwable th1014) {
                                objF69 = tn2.f(th1014);
                            }
                            if (a56.b(objF69)) {
                                objF69 = null;
                            }
                            lh7VarG64 = (lh7) objF69;
                            if (lh7VarG64 == null) {
                                lh7VarG64 = x78.G(iz5.d(cls21));
                            }
                            kdVar104 = new kd(lh7VarG64, ih7VarH33);
                        }
                        Map map815 = od.a;
                        kdVar105 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar105 == null) {
                            try {
                                objF70 = new lh7(q40.H(kz4.a), op.W);
                            } catch (Throwable th1015) {
                                objF70 = tn2.f(th1015);
                            }
                            if (a56.b(objF70)) {
                                objF70 = null;
                            }
                            lh7VarG65 = (lh7) objF70;
                            if (lh7VarG65 == null) {
                                lh7VarG65 = x78.G(iz5.d(cls31));
                            }
                            kdVar105 = new kd(lh7VarG65, ih7VarH33);
                        }
                        kd[] kdVarArr810 = {kdVar104, kdVar105};
                        h56Var73 = (h56) j56.a().get(Unit.class);
                        if (h56Var73 == null) {
                            x93VarS73 = un2.s(Unit.class);
                            if (x93VarS73 == null) {
                                x93VarS73 = un2.w(Unit.class, null);
                            }
                            h56 h56Var158 = new h56(x93VarS73);
                            j56.a().put(Unit.class, h56Var158);
                            h56Var73 = h56Var158;
                        }
                        ih0Var6.j().put("remove", new u47("remove", kdVarArr810, h56Var73, new bp(this, 12)));
                        ih7VarH34 = ih0Var6.h();
                        Map map816 = od.a;
                        kdVar106 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar106 == null) {
                            try {
                                objF79 = new lh7(q40.H(kz4.a(cls21, false, null)), op.X);
                            } catch (Throwable th1016) {
                                objF79 = tn2.f(th1016);
                            }
                            if (a56.b(objF79)) {
                                objF79 = null;
                            }
                            lh7VarG74 = (lh7) objF79;
                            if (lh7VarG74 == null) {
                                lh7VarG74 = x78.G(iz5.d(cls21));
                            }
                            kdVar106 = new kd(lh7VarG74, ih7VarH34);
                        }
                        kd[] kdVarArr811 = {kdVar106};
                        h56Var74 = (h56) j56.a().get(Unit.class);
                        if (h56Var74 == null) {
                            x93VarS74 = un2.s(Unit.class);
                            if (x93VarS74 == null) {
                                x93VarS74 = un2.w(Unit.class, null);
                            }
                            h56 h56Var159 = new h56(x93VarS74);
                            j56.a().put(Unit.class, h56Var159);
                            h56Var74 = h56Var159;
                        }
                        ih0Var6.j().put("clear", new u47("clear", kdVarArr811, h56Var74, new bp(this, 13)));
                        ih7VarH35 = ih0Var6.h();
                        Map map817 = od.a;
                        kdVar107 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar107 != null) {
                            kdVar108 = kdVar107;
                        } else {
                            try {
                                objF71 = new lh7(q40.H(kz4.a(cls21, false, null)), op.Y);
                            } catch (Throwable th1017) {
                                objF71 = tn2.f(th1017);
                            }
                            if (a56.b(objF71)) {
                                objF71 = null;
                            }
                            lh7VarG66 = (lh7) objF71;
                            if (lh7VarG66 == null) {
                                lh7VarG66 = x78.G(iz5.d(cls21));
                            }
                            kdVar108 = new kd(lh7VarG66, ih7VarH35);
                        }
                        Map map818 = od.a;
                        kdVar109 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar109 != null) {
                            kdVar110 = kdVar109;
                        } else {
                            try {
                                objF72 = new lh7(q40.H(kz4.k), op.Z);
                            } catch (Throwable th1018) {
                                objF72 = tn2.f(th1018);
                            }
                            if (a56.b(objF72)) {
                                objF72 = null;
                            }
                            lh7VarG67 = (lh7) objF72;
                            if (lh7VarG67 == null) {
                                lh7VarG67 = x78.G(iz5.d(cls24));
                            }
                            kdVar110 = new kd(lh7VarG67, ih7VarH35);
                        }
                        Map map819 = od.a;
                        kdVar111 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                        if (kdVar111 != null) {
                            kdVar112 = kdVar111;
                            cls26 = cls8;
                        } else {
                            try {
                                cls26 = cls8;
                                try {
                                    objF73 = new lh7(q40.H(kz4.a(cls26, true, gd4.a)), op.a0);
                                } catch (Throwable th1019) {
                                    th10 = th1019;
                                    objF73 = tn2.f(th10);
                                }
                            } catch (Throwable th118) {
                                th10 = th118;
                                cls26 = cls8;
                            }
                            if (a56.b(objF73)) {
                                objF73 = null;
                            }
                            lh7VarG68 = (lh7) objF73;
                            if (lh7VarG68 == null) {
                                lh7VarG68 = x78.G(iz5.b(cls26));
                            }
                            kdVar112 = new kd(lh7VarG68, ih7VarH35);
                        }
                        Map map95 = od.a;
                        kdVar113 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                        if (kdVar113 == null) {
                            try {
                                cls27 = cls29;
                                try {
                                    objF74 = new lh7(q40.H(kz4.a(cls27, true, so.a)), op.b0);
                                } catch (Throwable th119) {
                                    th11 = th119;
                                    objF74 = tn2.f(th11);
                                }
                            } catch (Throwable th1110) {
                                th11 = th1110;
                                cls27 = cls29;
                            }
                            if (a56.b(objF74)) {
                                objF74 = null;
                            }
                            lh7VarG69 = (lh7) objF74;
                            if (lh7VarG69 == null) {
                                lh7VarG69 = x78.G(iz5.b(cls27));
                            }
                            kdVar113 = new kd(lh7VarG69, ih7VarH35);
                        }
                        kd[] kdVarArr812 = {kdVar108, kdVar110, kdVar112, kdVar113};
                        h56Var75 = (h56) j56.a().get(Unit.class);
                        if (h56Var75 == null) {
                            x93VarS75 = un2.s(Unit.class);
                            if (x93VarS75 == null) {
                                x93VarS75 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1510 = new h56(x93VarS75);
                            j56.a().put(Unit.class, h56Var1510);
                            h56Var75 = h56Var1510;
                        }
                        ih0Var6.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr812, h56Var75, new bp(this, 14)));
                        ih7VarH36 = ih0Var6.h();
                        Map map96 = od.a;
                        kdVar114 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar114 != null) {
                            kdVar115 = kdVar114;
                        } else {
                            try {
                                objF75 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.y);
                            } catch (Throwable th1111) {
                                objF75 = tn2.f(th1111);
                            }
                            if (a56.b(objF75)) {
                                objF75 = null;
                            }
                            lh7VarG70 = (lh7) objF75;
                            if (lh7VarG70 == null) {
                                lh7VarG70 = x78.G(iz5.d(cls21));
                            }
                            kdVar115 = new kd(lh7VarG70, ih7VarH36);
                        }
                        Map map97 = od.a;
                        kdVar116 = (kd) od.a().get(new Pair(iz5.a(cls26), Boolean.FALSE));
                        if (kdVar116 == null) {
                            try {
                                objF76 = new lh7(q40.H(kz4.a(cls26, false, gd4.a)), sp.z);
                            } catch (Throwable th1112) {
                                objF76 = tn2.f(th1112);
                            }
                            if (a56.b(objF76)) {
                                objF76 = null;
                            }
                            lh7VarG71 = (lh7) objF76;
                            if (lh7VarG71 == null) {
                                lh7VarG71 = x78.G(iz5.d(cls26));
                            }
                            kdVar116 = new kd(lh7VarG71, ih7VarH36);
                        }
                        kd[] kdVarArr813 = {kdVar115, kdVar116};
                        h56Var76 = (h56) j56.a().get(Unit.class);
                        if (h56Var76 == null) {
                            x93VarS76 = un2.s(Unit.class);
                            if (x93VarS76 == null) {
                                x93VarS76 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1511 = new h56(x93VarS76);
                            j56.a().put(Unit.class, h56Var1511);
                            h56Var76 = h56Var1511;
                        }
                        ih0Var6.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr813, h56Var76, new bp(this, 16)));
                        ih7VarH37 = ih0Var6.h();
                        Map map98 = od.a;
                        kdVar117 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar117 == null) {
                            try {
                                objF78 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.A);
                            } catch (Throwable th1113) {
                                objF78 = tn2.f(th1113);
                            }
                            if (a56.b(objF78)) {
                                objF78 = null;
                            }
                            lh7VarG73 = (lh7) objF78;
                            if (lh7VarG73 == null) {
                                lh7VarG73 = x78.G(iz5.d(cls21));
                            }
                            kdVar117 = new kd(lh7VarG73, ih7VarH37);
                        }
                        kd[] kdVarArr814 = {kdVar117};
                        h56Var77 = (h56) j56.a().get(Unit.class);
                        if (h56Var77 == null) {
                            x93VarS77 = un2.s(Unit.class);
                            if (x93VarS77 == null) {
                                x93VarS77 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1512 = new h56(x93VarS77);
                            j56.a().put(Unit.class, h56Var1512);
                            h56Var77 = h56Var1512;
                        }
                        ih0Var6.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr814, h56Var77, new bp(this, 17)));
                        ih7VarH38 = ih0Var6.h();
                        Map map99 = od.a;
                        kdVar118 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar118 == null) {
                            try {
                                objF77 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.B);
                            } catch (Throwable th1114) {
                                objF77 = tn2.f(th1114);
                            }
                            if (a56.b(objF77)) {
                                objF77 = null;
                            }
                            lh7VarG72 = (lh7) objF77;
                            if (lh7VarG72 == null) {
                                lh7VarG72 = x78.G(iz5.d(cls21));
                            }
                            kdVar118 = new kd(lh7VarG72, ih7VarH38);
                        }
                        kd[] kdVarArr815 = {kdVar118};
                        h56Var78 = (h56) j56.a().get(Unit.class);
                        if (h56Var78 == null) {
                            x93VarS78 = un2.s(Unit.class);
                            if (x93VarS78 == null) {
                                x93VarS78 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1513 = new h56(x93VarS78);
                            j56.a().put(Unit.class, h56Var1513);
                            h56Var78 = h56Var1513;
                        }
                        ih0Var6.j().put("destroy", new u47("destroy", kdVarArr815, h56Var78, new bp(this, 18)));
                        lf4Var.n().add(ih0Var6.l());
                        mf4 mf4VarM2 = lf4Var.m();
                        xq7.w();
                        return mf4VarM2;
                    }
                } catch (Throwable th120) {
                    th = th120;
                    cls = AudioSource.class;
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7VarG = (lh7) objF6;
                if (lh7VarG != null) {
                    lh7VarG = x78.G(iz5.d(cls));
                }
                kdVar = new kd(lh7VarG, ih7VarA6);
            }
            Map map100 = od.a;
            kdVar2 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar2 == null) {
                try {
                    objF7 = new lh7(q40.H(kz4.g), op.H);
                } catch (Throwable th121) {
                    objF7 = tn2.f(th121);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7VarG2 = (lh7) objF7;
                if (lh7VarG2 != null) {
                    lh7VarG2 = x78.G(iz5.d(cls33));
                }
                kdVar2 = new kd(lh7VarG2, ih7VarA6);
            }
            emVarA.c(new f47(strB, new kd[]{kdVar, kdVar2}, new pp(0, this, null)));
            em emVarA12 = lf4Var.a("clearPreloadedSource");
            String strB11 = emVarA12.b();
            ih7VarA = emVarA12.a();
            Map map101 = od.a;
            kdVar3 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.FALSE));
            if (kdVar3 == null) {
                try {
                    objF8 = new lh7(q40.H(kz4.a(cls, false, nr.a)), op.I);
                } catch (Throwable th210) {
                    objF8 = tn2.f(th210);
                }
                if (a56.b(objF8)) {
                    objF8 = null;
                }
                lh7VarG3 = (lh7) objF8;
                if (lh7VarG3 != null) {
                    lh7VarG3 = x78.G(iz5.d(cls));
                }
                kdVar3 = new kd(lh7VarG3, ih7VarA);
            }
            emVarA12.c(new f47(strB11, new kd[]{kdVar3}, new qp(0)));
            em emVarA13 = lf4Var.a("clearAllPreloadedSources");
            emVarA13.c(new f47(emVarA13.b(), new kd[0], new rp()));
            lf4Var.f().put("getPreloadedSources", new im("getPreloadedSources", new kd[0], new pi(8), 1));
            LinkedHashMap linkedHashMapO5 = lf4Var.o();
            fv1 fv1Var5 = fv1.A;
            linkedHashMapO5.put(fv1Var5, new fz(fv1Var5, new mp(this, 2)));
            LinkedHashMap linkedHashMapO6 = lf4Var.o();
            fv1 fv1Var6 = fv1.z;
            linkedHashMapO6.put(fv1Var6, new fz(fv1Var6, new mp(this, 3)));
            LinkedHashMap linkedHashMapO7 = lf4Var.o();
            fv1 fv1Var7 = fv1.y;
            linkedHashMapO7.put(fv1Var7, new fz(fv1Var7, new mp(this, 5)));
            nh3VarA = iz5.a(AudioPlayer.class);
            hf4VarP = lf4Var.p();
            if (hf4VarP != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext8 = hf4VarP.getAppContext();
            String simpleName8 = yh7.q(nh3VarA).getSimpleName();
            Map map102 = od.a;
            kdVar4 = (kd) od.a().get(new Pair(iz5.a(AudioPlayer.class), Boolean.FALSE));
            if (kdVar4 != null) {
                kdVar5 = kdVar4;
                cls2 = AudioPlayer.class;
            } else {
                cls2 = AudioPlayer.class;
                try {
                    objF9 = new lh7(q40.H(kz4.a(cls2, false, null)), op.C);
                } catch (Throwable th211) {
                    objF9 = tn2.f(th211);
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7VarG4 = (lh7) objF9;
                if (lh7VarG4 != null) {
                    lh7VarG4 = x78.G(iz5.d(cls2));
                }
                kdVar5 = new kd(lh7VarG4, null);
            }
            ih0 ih0Var7 = new ih0(appContext8, simpleName8, nh3VarA, kdVar5, lf4Var.h());
            ih7VarH = ih0Var7.h();
            Map map110 = od.a;
            kdVar6 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.TRUE));
            if (kdVar6 == null) {
                try {
                    objF10 = new lh7(q40.H(kz4.a(cls, true, nr.a)), sp.O);
                } catch (Throwable th212) {
                    objF10 = tn2.f(th212);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7VarG5 = (lh7) objF10;
                if (lh7VarG5 != null) {
                    lh7VarG5 = x78.G(iz5.b(cls));
                }
                kdVar6 = new kd(lh7VarG5, ih7VarH);
            }
            kd kdVar1210 = kdVar6;
            Map map111 = od.a;
            kdVar7 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar7 == null) {
                try {
                    objF11 = new lh7(q40.H(kz4.g), sp.P);
                } catch (Throwable th213) {
                    objF11 = tn2.f(th213);
                }
                if (a56.b(objF11)) {
                    objF11 = null;
                }
                lh7VarG6 = (lh7) objF11;
                if (lh7VarG6 != null) {
                    lh7VarG6 = x78.G(iz5.d(cls33));
                }
                kdVar7 = new kd(lh7VarG6, ih7VarH);
            }
            kd kdVar1211 = kdVar7;
            Map map112 = od.a;
            kdVar8 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    objF12 = new lh7(q40.H(kz4.k), sp.Q);
                } catch (Throwable th214) {
                    objF12 = tn2.f(th214);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7VarG7 = (lh7) objF12;
                if (lh7VarG7 != null) {
                    lh7VarG7 = x78.G(iz5.d(cls32));
                }
                kdVar8 = new kd(lh7VarG7, ih7VarH);
            }
            kd kdVar1212 = kdVar8;
            Map map113 = od.a;
            kdVar9 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar9 == null) {
                try {
                    objF13 = new lh7(q40.H(kz4.g), sp.R);
                } catch (Throwable th215) {
                    objF13 = tn2.f(th215);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7VarG8 = (lh7) objF13;
                if (lh7VarG8 != null) {
                    lh7VarG8 = x78.G(iz5.d(cls33));
                }
                kdVar9 = new kd(lh7VarG8, ih7VarH);
            }
            kd kdVar1213 = kdVar9;
            Map map114 = od.a;
            kdVar10 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar10 == null) {
                try {
                    objF14 = new lh7(q40.H(kz4.l), sp.S);
                } catch (Throwable th216) {
                    objF14 = tn2.f(th216);
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7VarG9 = (lh7) objF14;
                if (lh7VarG9 != null) {
                    lh7VarG9 = x78.G(iz5.b(Boolean.class));
                }
                kdVar10 = new kd(lh7VarG9, ih7VarH);
            }
            kd[] kdVarArr110 = {kdVar1210, kdVar1211, kdVar1212, kdVar1213, kdVar10};
            h56Var = (h56) j56.a().get(Object.class);
            if (h56Var == null) {
                x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var710 = new h56(x93VarS);
                j56.a().put(Object.class, h56Var710);
                h56Var = h56Var710;
            }
            ih0Var7.n(new u47("constructor", kdVarArr110, h56Var, new tp(this, 4)));
            qd5 qd5Var40 = new qd5(ih0Var7.m().a(), "id");
            kd[] kdVarArr111 = {new kd(qd5Var40.c())};
            h56Var2 = (h56) j56.a().get(String.class);
            if (h56Var2 == null) {
                x93VarS2 = un2.s(String.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(String.class, null);
                }
                h56 h56Var810 = new h56(x93VarS2);
                j56.a().put(String.class, h56Var810);
                h56Var2 = h56Var810;
            }
            u47 u47Var50 = new u47("get", kdVarArr111, h56Var2, new pi(18));
            u47Var50.f(qd5Var40.c());
            u47Var50.e();
            qd5Var40.a(u47Var50);
            ih0Var7.i().put("id", qd5Var40);
            qd5 qd5Var41 = new qd5(ih0Var7.m().a(), "isBuffering");
            kd[] kdVarArr112 = {new kd(qd5Var41.c())};
            h56Var3 = (h56) j56.a().get(Boolean.class);
            if (h56Var3 == null) {
                x93VarS3 = un2.s(Boolean.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Boolean.class, null);
                }
                h56 h56Var811 = new h56(x93VarS3);
                j56.a().put(Boolean.class, h56Var811);
                h56Var3 = h56Var811;
            }
            u47 u47Var51 = new u47("get", kdVarArr112, h56Var3, new tp(this, 18));
            u47Var51.f(qd5Var41.c());
            u47Var51.e();
            qd5Var41.a(u47Var51);
            ih0Var7.i().put("isBuffering", qd5Var41);
            qd5 qd5Var42 = new qd5(ih0Var7.m().a(), "currentStatus");
            kd[] kdVarArr113 = {new kd(qd5Var42.c())};
            h56Var4 = (h56) j56.a().get(Map.class);
            if (h56Var4 == null) {
                x93VarS4 = un2.s(Map.class);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(Map.class, null);
                }
                h56 h56Var812 = new h56(x93VarS4);
                j56.a().put(Map.class, h56Var812);
                h56Var4 = h56Var812;
            }
            u47 u47Var52 = new u47("get", kdVarArr113, h56Var4, new tp(this, 19));
            u47Var52.f(qd5Var42.c());
            u47Var52.e();
            qd5Var42.a(u47Var52);
            ih0Var7.i().put("currentStatus", qd5Var42);
            qd5 qd5Var43 = new qd5(ih0Var7.m().a(), "isAudioSamplingSupported");
            kd[] kdVarArr114 = {new kd(qd5Var43.c())};
            h56Var5 = (h56) j56.a().get(Boolean.class);
            if (h56Var5 == null) {
                x93VarS5 = un2.s(Boolean.class);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(Boolean.class, null);
                }
                h56 h56Var813 = new h56(x93VarS5);
                j56.a().put(Boolean.class, h56Var813);
                h56Var5 = h56Var813;
            }
            u47 u47Var53 = new u47("get", kdVarArr114, h56Var5, new pi(19));
            u47Var53.f(qd5Var43.c());
            u47Var53.e();
            qd5Var43.a(u47Var53);
            ih0Var7.i().put("isAudioSamplingSupported", qd5Var43);
            qd5 qd5Var44 = new qd5(ih0Var7.m().a(), "loop");
            kd[] kdVarArr115 = {new kd(qd5Var44.c())};
            h56Var6 = (h56) j56.a().get(Boolean.class);
            if (h56Var6 == null) {
                x93VarS6 = un2.s(Boolean.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(Boolean.class, null);
                }
                h56 h56Var814 = new h56(x93VarS6);
                j56.a().put(Boolean.class, h56Var814);
                h56Var6 = h56Var814;
            }
            u47 u47Var54 = new u47("get", kdVarArr115, h56Var6, new tp(this, 20));
            u47Var54.f(qd5Var44.c());
            u47Var54.e();
            qd5Var44.a(u47Var54);
            ih0Var7.i().put("loop", qd5Var44);
            kd kdVar1214 = new kd(qd5Var44.c());
            Map map115 = od.a;
            kdVar11 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar11 == null) {
                try {
                    objF15 = new lh7(q40.H(kz4.k), up.F);
                } catch (Throwable th217) {
                    objF15 = tn2.f(th217);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7VarG10 = (lh7) objF15;
                if (lh7VarG10 != null) {
                    lh7VarG10 = x78.G(iz5.d(cls32));
                }
                kdVar11 = new kd(lh7VarG10, null);
            }
            kd[] kdVarArr116 = {kdVar1214, kdVar11};
            h56Var7 = (h56) j56.a().get(Unit.class);
            if (h56Var7 == null) {
                x93VarS7 = un2.s(Unit.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Unit.class, null);
                }
                h56 h56Var815 = new h56(x93VarS7);
                j56.a().put(Unit.class, h56Var815);
                h56Var7 = h56Var815;
            }
            u47 u47Var55 = new u47("set", kdVarArr116, h56Var7, new tp(this, 24));
            u47Var55.f(qd5Var44.c());
            u47Var55.e();
            qd5Var44.b(u47Var55);
            qd5 qd5Var45 = new qd5(ih0Var7.m().a(), "isLoaded");
            kd[] kdVarArr117 = {new kd(qd5Var45.c())};
            h56Var8 = (h56) j56.a().get(Boolean.class);
            if (h56Var8 == null) {
                x93VarS8 = un2.s(Boolean.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Boolean.class, null);
                }
                h56 h56Var816 = new h56(x93VarS8);
                j56.a().put(Boolean.class, h56Var816);
                h56Var8 = h56Var816;
            }
            u47 u47Var56 = new u47("get", kdVarArr117, h56Var8, new tp(this, 21));
            u47Var56.f(qd5Var45.c());
            u47Var56.e();
            qd5Var45.a(u47Var56);
            ih0Var7.i().put("isLoaded", qd5Var45);
            qd5 qd5Var46 = new qd5(ih0Var7.m().a(), "playing");
            kd[] kdVarArr118 = {new kd(qd5Var46.c())};
            h56Var9 = (h56) j56.a().get(Boolean.class);
            if (h56Var9 == null) {
                x93VarS9 = un2.s(Boolean.class);
                if (x93VarS9 == null) {
                    x93VarS9 = un2.w(Boolean.class, null);
                }
                h56 h56Var817 = new h56(x93VarS9);
                j56.a().put(Boolean.class, h56Var817);
                h56Var9 = h56Var817;
            }
            u47 u47Var57 = new u47("get", kdVarArr118, h56Var9, new tp(this, 22));
            u47Var57.f(qd5Var46.c());
            u47Var57.e();
            qd5Var46.a(u47Var57);
            ih0Var7.i().put("playing", qd5Var46);
            qd5 qd5Var47 = new qd5(ih0Var7.m().a(), "paused");
            kd[] kdVarArr119 = {new kd(qd5Var47.c())};
            h56Var10 = (h56) j56.a().get(Boolean.class);
            if (h56Var10 == null) {
                x93VarS10 = un2.s(Boolean.class);
                if (x93VarS10 == null) {
                    x93VarS10 = un2.w(Boolean.class, null);
                }
                h56 h56Var818 = new h56(x93VarS10);
                j56.a().put(Boolean.class, h56Var818);
                h56Var10 = h56Var818;
            }
            u47 u47Var58 = new u47("get", kdVarArr119, h56Var10, new tp(this, 23));
            u47Var58.f(qd5Var47.c());
            u47Var58.e();
            qd5Var47.a(u47Var58);
            ih0Var7.i().put("paused", qd5Var47);
            qd5 qd5Var48 = new qd5(ih0Var7.m().a(), "muted");
            kd[] kdVarArr210 = {new kd(qd5Var48.c())};
            h56Var11 = (h56) j56.a().get(Boolean.class);
            if (h56Var11 == null) {
                x93VarS11 = un2.s(Boolean.class);
                if (x93VarS11 == null) {
                    x93VarS11 = un2.w(Boolean.class, null);
                }
                h56 h56Var819 = new h56(x93VarS11);
                j56.a().put(Boolean.class, h56Var819);
                h56Var11 = h56Var819;
            }
            u47 u47Var111 = new u47("get", kdVarArr210, h56Var11, new pi(20));
            u47Var111.f(qd5Var48.c());
            u47Var111.e();
            qd5Var48.a(u47Var111);
            ih0Var7.i().put("muted", qd5Var48);
            kd kdVar1317 = new kd(qd5Var48.c());
            Map map116 = od.a;
            kdVar12 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar12 == null) {
                try {
                    objF16 = new lh7(q40.H(kz4.l), up.G);
                } catch (Throwable th218) {
                    objF16 = tn2.f(th218);
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7VarG11 = (lh7) objF16;
                if (lh7VarG11 != null) {
                    lh7VarG11 = x78.G(iz5.b(Boolean.class));
                }
                kdVar12 = new kd(lh7VarG11, null);
            }
            kd[] kdVarArr211 = {kdVar1317, kdVar12};
            h56Var12 = (h56) j56.a().get(Unit.class);
            if (h56Var12 == null) {
                x93VarS12 = un2.s(Unit.class);
                if (x93VarS12 == null) {
                    x93VarS12 = un2.w(Unit.class, null);
                }
                h56 h56Var910 = new h56(x93VarS12);
                j56.a().put(Unit.class, h56Var910);
                h56Var12 = h56Var910;
            }
            u47 u47Var112 = new u47("set", kdVarArr211, h56Var12, new pi(21));
            u47Var112.f(qd5Var48.c());
            u47Var112.e();
            qd5Var48.b(u47Var112);
            qd5 qd5Var115 = new qd5(ih0Var7.m().a(), "shouldCorrectPitch");
            kd[] kdVarArr212 = {new kd(qd5Var115.c())};
            h56Var13 = (h56) j56.a().get(Boolean.class);
            if (h56Var13 == null) {
                x93VarS13 = un2.s(Boolean.class);
                if (x93VarS13 == null) {
                    x93VarS13 = un2.w(Boolean.class, null);
                }
                h56 h56Var911 = new h56(x93VarS13);
                j56.a().put(Boolean.class, h56Var911);
                h56Var13 = h56Var911;
            }
            u47 u47Var113 = new u47("get", kdVarArr212, h56Var13, new pi(17));
            u47Var113.f(qd5Var115.c());
            u47Var113.e();
            qd5Var115.a(u47Var113);
            ih0Var7.i().put("shouldCorrectPitch", qd5Var115);
            kd kdVar1318 = new kd(qd5Var115.c());
            Map map117 = od.a;
            kdVar13 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar13 == null) {
                try {
                    objF17 = new lh7(q40.H(kz4.k), up.H);
                } catch (Throwable th219) {
                    objF17 = tn2.f(th219);
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7VarG12 = (lh7) objF17;
                if (lh7VarG12 != null) {
                    lh7VarG12 = x78.G(iz5.d(cls32));
                }
                kdVar13 = new kd(lh7VarG12, null);
            }
            kd[] kdVarArr213 = {kdVar1318, kdVar13};
            h56Var14 = (h56) j56.a().get(Unit.class);
            if (h56Var14 == null) {
                x93VarS14 = un2.s(Unit.class);
                if (x93VarS14 == null) {
                    x93VarS14 = un2.w(Unit.class, null);
                }
                h56 h56Var912 = new h56(x93VarS14);
                j56.a().put(Unit.class, h56Var912);
                h56Var14 = h56Var912;
            }
            u47 u47Var114 = new u47("set", kdVarArr213, h56Var14, new pi(22));
            u47Var114.f(qd5Var115.c());
            u47Var114.e();
            qd5Var115.b(u47Var114);
            qd5 qd5Var116 = new qd5(ih0Var7.m().a(), "currentTime");
            kd[] kdVarArr214 = {new kd(qd5Var116.c())};
            h56Var15 = (h56) j56.a().get(Double.class);
            if (h56Var15 == null) {
                x93VarS15 = un2.s(Double.class);
                if (x93VarS15 == null) {
                    x93VarS15 = un2.w(Double.class, null);
                }
                h56 h56Var913 = new h56(x93VarS15);
                j56.a().put(Double.class, h56Var913);
                h56Var15 = h56Var913;
            }
            u47 u47Var115 = new u47("get", kdVarArr214, h56Var15, new tp(this, 14));
            u47Var115.f(qd5Var116.c());
            u47Var115.e();
            qd5Var116.a(u47Var115);
            ih0Var7.i().put("currentTime", qd5Var116);
            qd5 qd5Var117 = new qd5(ih0Var7.m().a(), "duration");
            kd[] kdVarArr215 = {new kd(qd5Var117.c())};
            h56Var16 = (h56) j56.a().get(Double.class);
            if (h56Var16 == null) {
                x93VarS16 = un2.s(Double.class);
                if (x93VarS16 == null) {
                    x93VarS16 = un2.w(Double.class, null);
                }
                h56 h56Var914 = new h56(x93VarS16);
                j56.a().put(Double.class, h56Var914);
                h56Var16 = h56Var914;
            }
            u47 u47Var116 = new u47("get", kdVarArr215, h56Var16, new tp(this, 15));
            u47Var116.f(qd5Var117.c());
            u47Var116.e();
            qd5Var117.a(u47Var116);
            ih0Var7.i().put("duration", qd5Var117);
            qd5 qd5Var118 = new qd5(ih0Var7.m().a(), "playbackRate");
            kd[] kdVarArr216 = {new kd(qd5Var118.c())};
            h56Var17 = (h56) j56.a().get(Float.class);
            if (h56Var17 == null) {
                x93VarS17 = un2.s(Float.class);
                if (x93VarS17 == null) {
                    x93VarS17 = un2.w(Float.class, null);
                }
                h56 h56Var915 = new h56(x93VarS17);
                j56.a().put(Float.class, h56Var915);
                h56Var17 = h56Var915;
            }
            u47 u47Var117 = new u47("get", kdVarArr216, h56Var17, new tp(this, 16));
            u47Var117.f(qd5Var118.c());
            u47Var117.e();
            qd5Var118.a(u47Var117);
            ih0Var7.i().put("playbackRate", qd5Var118);
            qd5 qd5Var119 = new qd5(ih0Var7.m().a(), "volume");
            kd[] kdVarArr217 = {new kd(qd5Var119.c())};
            h56Var18 = (h56) j56.a().get(Float.class);
            if (h56Var18 == null) {
                x93VarS18 = un2.s(Float.class);
                if (x93VarS18 == null) {
                    x93VarS18 = un2.w(Float.class, null);
                }
                h56 h56Var916 = new h56(x93VarS18);
                j56.a().put(Float.class, h56Var916);
                h56Var18 = h56Var916;
            }
            u47 u47Var118 = new u47("get", kdVarArr217, h56Var18, new tp(this, 17));
            u47Var118.f(qd5Var119.c());
            u47Var118.e();
            qd5Var119.a(u47Var118);
            ih0Var7.i().put("volume", qd5Var119);
            kd kdVar1319 = new kd(qd5Var119.c());
            Map map118 = od.a;
            kdVar14 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
            if (kdVar14 == null) {
                try {
                    objF18 = new lh7(q40.H(kz4.f), up.I);
                } catch (Throwable th311) {
                    objF18 = tn2.f(th311);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7VarG13 = (lh7) objF18;
                if (lh7VarG13 != null) {
                    lh7VarG13 = x78.G(iz5.b(Float.class));
                }
                kdVar14 = new kd(lh7VarG13, null);
            }
            kd[] kdVarArr218 = {kdVar1319, kdVar14};
            h56Var19 = (h56) j56.a().get(Unit.class);
            if (h56Var19 == null) {
                x93VarS19 = un2.s(Unit.class);
                if (x93VarS19 == null) {
                    x93VarS19 = un2.w(Unit.class, null);
                }
                h56 h56Var917 = new h56(x93VarS19);
                j56.a().put(Unit.class, h56Var917);
                h56Var19 = h56Var917;
            }
            u47 u47Var119 = new u47("set", kdVarArr218, h56Var19, new pi(23));
            u47Var119.f(qd5Var119.c());
            u47Var119.e();
            qd5Var119.b(u47Var119);
            ih7VarH2 = ih0Var7.h();
            Map map119 = od.a;
            kdVar15 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar15 == null) {
                try {
                    objF94 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.a0);
                } catch (Throwable th312) {
                    objF94 = tn2.f(th312);
                }
                if (a56.b(objF94)) {
                    objF94 = null;
                }
                lh7VarG89 = (lh7) objF94;
                if (lh7VarG89 != null) {
                    lh7VarG89 = x78.G(iz5.d(cls2));
                }
                kdVar15 = new kd(lh7VarG89, ih7VarH2);
            }
            kd[] kdVarArr219 = {kdVar15};
            h56Var20 = (h56) j56.a().get(Unit.class);
            if (h56Var20 == null) {
                x93VarS20 = un2.s(Unit.class);
                if (x93VarS20 == null) {
                    x93VarS20 = un2.w(Unit.class, null);
                }
                h56 h56Var918 = new h56(x93VarS20);
                j56.a().put(Unit.class, h56Var918);
                h56Var20 = h56Var918;
            }
            ih0Var7.j().put("play", new u47("play", kdVarArr219, h56Var20, new tp(this, 11)));
            ih7VarH3 = ih0Var7.h();
            Map map214 = od.a;
            kdVar16 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar16 == null) {
                try {
                    objF93 = new lh7(q40.H(kz4.a(cls2, false, null)), up.A);
                } catch (Throwable th313) {
                    objF93 = tn2.f(th313);
                }
                if (a56.b(objF93)) {
                    objF93 = null;
                }
                lh7VarG88 = (lh7) objF93;
                if (lh7VarG88 != null) {
                    lh7VarG88 = x78.G(iz5.d(cls2));
                }
                kdVar16 = new kd(lh7VarG88, ih7VarH3);
            }
            kd[] kdVarArr318 = {kdVar16};
            h56Var21 = (h56) j56.a().get(Unit.class);
            if (h56Var21 == null) {
                x93VarS21 = un2.s(Unit.class);
                if (x93VarS21 == null) {
                    x93VarS21 = un2.w(Unit.class, null);
                }
                h56 h56Var919 = new h56(x93VarS21);
                j56.a().put(Unit.class, h56Var919);
                h56Var21 = h56Var919;
            }
            ih0Var7.j().put("pause", new u47("pause", kdVarArr318, h56Var21, new tp(this, 12)));
            ih7VarH4 = ih0Var7.h();
            Map map215 = od.a;
            kdVar17 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar17 != null) {
                kdVar18 = kdVar17;
            } else {
                try {
                    objF19 = new lh7(q40.H(kz4.a(cls2, false, null)), up.B);
                } catch (Throwable th314) {
                    objF19 = tn2.f(th314);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7VarG14 = (lh7) objF19;
                if (lh7VarG14 != null) {
                    lh7VarG14 = x78.G(iz5.d(cls2));
                }
                kdVar18 = new kd(lh7VarG14, ih7VarH4);
            }
            Map map216 = od.a;
            kdVar19 = (kd) od.a().get(new Pair(iz5.a(cls), Boolean.TRUE));
            if (kdVar19 == null) {
                try {
                    objF20 = new lh7(q40.H(kz4.a(cls, true, nr.a)), up.C);
                } catch (Throwable th315) {
                    objF20 = tn2.f(th315);
                }
                if (a56.b(objF20)) {
                    objF20 = null;
                }
                lh7VarG15 = (lh7) objF20;
                if (lh7VarG15 != null) {
                    lh7VarG15 = x78.G(iz5.b(cls));
                }
                kdVar19 = new kd(lh7VarG15, ih7VarH4);
            }
            kd[] kdVarArr319 = {kdVar18, kdVar19};
            h56Var22 = (h56) j56.a().get(Unit.class);
            if (h56Var22 == null) {
                x93VarS22 = un2.s(Unit.class);
                if (x93VarS22 == null) {
                    x93VarS22 = un2.w(Unit.class, null);
                }
                h56 h56Var1019 = new h56(x93VarS22);
                j56.a().put(Unit.class, h56Var1019);
                h56Var22 = h56Var1019;
            }
            ih0Var7.j().put("replace", new u47("replace", kdVarArr319, h56Var22, new tp(this, 13)));
            ih7VarH5 = ih0Var7.h();
            Map map217 = od.a;
            kdVar20 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar20 != null) {
                kdVar21 = kdVar20;
            } else {
                try {
                    objF21 = new lh7(q40.H(kz4.a(cls2, false, null)), up.D);
                } catch (Throwable th316) {
                    objF21 = tn2.f(th316);
                }
                if (a56.b(objF21)) {
                    objF21 = null;
                }
                lh7VarG16 = (lh7) objF21;
                if (lh7VarG16 != null) {
                    lh7VarG16 = x78.G(iz5.d(cls2));
                }
                kdVar21 = new kd(lh7VarG16, ih7VarH5);
            }
            Map map218 = od.a;
            kdVar22 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar22 != null) {
                kdVar23 = kdVar22;
            } else {
                try {
                    objF22 = new lh7(q40.H(kz4.k), up.E);
                } catch (Throwable th317) {
                    objF22 = tn2.f(th317);
                }
                if (a56.b(objF22)) {
                    objF22 = null;
                }
                lh7VarG17 = (lh7) objF22;
                if (lh7VarG17 != null) {
                    lh7VarG17 = x78.G(iz5.d(cls32));
                }
                kdVar23 = new kd(lh7VarG17, ih7VarH5);
            }
            Map map219 = od.a;
            kdVar24 = (kd) od.a().get(new Pair(iz5.a(expo.modules.audio.Metadata.class), Boolean.TRUE));
            if (kdVar24 != null) {
                cls3 = expo.modules.audio.Metadata.class;
                str = "set";
            } else {
                try {
                    cls3 = expo.modules.audio.Metadata.class;
                    try {
                        str = "set";
                        try {
                            objF23 = new lh7(q40.H(kz4.a(cls3, true, gd4.a)), sp.T);
                        } catch (Throwable th318) {
                            th2 = th318;
                            objF23 = tn2.f(th2);
                        }
                    } catch (Throwable th319) {
                        th2 = th319;
                        str = "set";
                        objF23 = tn2.f(th2);
                        if (a56.b(objF23)) {
                            objF23 = null;
                        }
                        lh7VarG18 = (lh7) objF23;
                        if (lh7VarG18 == null) {
                            lh7VarG18 = x78.G(iz5.b(cls3));
                        }
                        kdVar24 = new kd(lh7VarG18, ih7VarH5);
                        kd kdVar13110 = kdVar24;
                        Map map2110 = od.a;
                        cls4 = cls;
                        kdVar25 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                        if (kdVar25 == null) {
                            try {
                                try {
                                    em5 em5VarH5 = q40.H(kz4.a(cls29, true, so.a));
                                    cls29 = cls29;
                                    objF24 = new lh7(em5VarH5, sp.U);
                                } catch (Throwable th3110) {
                                    th3 = th3110;
                                    cls29 = cls29;
                                    objF24 = tn2.f(th3);
                                }
                            } catch (Throwable th4110) {
                                th3 = th4110;
                            }
                            if (a56.b(objF24)) {
                                objF24 = null;
                            }
                            lh7VarG19 = (lh7) objF24;
                            if (lh7VarG19 == null) {
                                lh7VarG19 = x78.G(iz5.b(cls29));
                            }
                            kdVar25 = new kd(lh7VarG19, ih7VarH5);
                        }
                        kd[] kdVarArr3110 = {kdVar21, kdVar23, kdVar13110, kdVar25};
                        h56Var23 = (h56) j56.a().get(Unit.class);
                        if (h56Var23 == null) {
                            x93VarS23 = un2.s(Unit.class);
                            if (x93VarS23 == null) {
                                x93VarS23 = un2.w(Unit.class, null);
                            }
                            h56 h56Var10110 = new h56(x93VarS23);
                            j56.a().put(Unit.class, h56Var10110);
                            h56Var23 = h56Var10110;
                        }
                        ih0Var7.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr3110, h56Var23, new tp(this, 5)));
                        ih7VarH6 = ih0Var7.h();
                        Map map2111 = od.a;
                        kdVar26 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar26 != null) {
                            kdVar27 = kdVar26;
                        } else {
                            try {
                                objF25 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.V);
                            } catch (Throwable th4111) {
                                objF25 = tn2.f(th4111);
                            }
                            if (a56.b(objF25)) {
                                objF25 = null;
                            }
                            lh7VarG20 = (lh7) objF25;
                            if (lh7VarG20 == null) {
                                lh7VarG20 = x78.G(iz5.d(cls2));
                            }
                            kdVar27 = new kd(lh7VarG20, ih7VarH6);
                        }
                        Map map2112 = od.a;
                        kdVar28 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
                        if (kdVar28 == null) {
                            try {
                                objF26 = new lh7(q40.H(kz4.a(cls3, false, gd4.a)), sp.W);
                            } catch (Throwable th4112) {
                                objF26 = tn2.f(th4112);
                            }
                            if (a56.b(objF26)) {
                                objF26 = null;
                            }
                            lh7VarG21 = (lh7) objF26;
                            if (lh7VarG21 == null) {
                                lh7VarG21 = x78.G(iz5.d(cls3));
                            }
                            kdVar28 = new kd(lh7VarG21, ih7VarH6);
                        }
                        kd[] kdVarArr3111 = {kdVar27, kdVar28};
                        h56Var24 = (h56) j56.a().get(Unit.class);
                        if (h56Var24 == null) {
                            x93VarS24 = un2.s(Unit.class);
                            if (x93VarS24 == null) {
                                x93VarS24 = un2.w(Unit.class, null);
                            }
                            h56 h56Var10111 = new h56(x93VarS24);
                            j56.a().put(Unit.class, h56Var10111);
                            h56Var24 = h56Var10111;
                        }
                        ih0Var7.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr3111, h56Var24, new tp(this, 6)));
                        ih7VarH7 = ih0Var7.h();
                        Map map2113 = od.a;
                        kdVar29 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar29 == null) {
                            try {
                                objF92 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.X);
                            } catch (Throwable th4113) {
                                objF92 = tn2.f(th4113);
                            }
                            if (a56.b(objF92)) {
                                objF92 = null;
                            }
                            lh7VarG87 = (lh7) objF92;
                            if (lh7VarG87 == null) {
                                lh7VarG87 = x78.G(iz5.d(cls2));
                            }
                            kdVar29 = new kd(lh7VarG87, ih7VarH7);
                        }
                        kd[] kdVarArr3112 = {kdVar29};
                        h56Var25 = (h56) j56.a().get(Unit.class);
                        if (h56Var25 == null) {
                            x93VarS25 = un2.s(Unit.class);
                            if (x93VarS25 == null) {
                                x93VarS25 = un2.w(Unit.class, null);
                            }
                            h56 h56Var10112 = new h56(x93VarS25);
                            j56.a().put(Unit.class, h56Var10112);
                            h56Var25 = h56Var10112;
                        }
                        ih0Var7.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr3112, h56Var25, new tp(this, 7)));
                        ih7VarH8 = ih0Var7.h();
                        Map map3110 = od.a;
                        kdVar30 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar30 != null) {
                            kdVar31 = kdVar30;
                        } else {
                            try {
                                objF27 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.Y);
                            } catch (Throwable th4114) {
                                objF27 = tn2.f(th4114);
                            }
                            if (a56.b(objF27)) {
                                objF27 = null;
                            }
                            lh7VarG22 = (lh7) objF27;
                            if (lh7VarG22 == null) {
                                lh7VarG22 = x78.G(iz5.d(cls2));
                            }
                            kdVar31 = new kd(lh7VarG22, ih7VarH8);
                        }
                        Map map3111 = od.a;
                        kdVar32 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar32 == null) {
                            try {
                                objF28 = new lh7(q40.H(kz4.k), sp.Z);
                            } catch (Throwable th4115) {
                                objF28 = tn2.f(th4115);
                            }
                            if (a56.b(objF28)) {
                                objF28 = null;
                            }
                            lh7VarG23 = (lh7) objF28;
                            if (lh7VarG23 == null) {
                                lh7VarG23 = x78.G(iz5.d(cls32));
                            }
                            kdVar32 = new kd(lh7VarG23, ih7VarH8);
                        }
                        kd[] kdVarArr3113 = {kdVar31, kdVar32};
                        h56Var26 = (h56) j56.a().get(Unit.class);
                        if (h56Var26 == null) {
                            x93VarS26 = un2.s(Unit.class);
                            if (x93VarS26 == null) {
                                x93VarS26 = un2.w(Unit.class, null);
                            }
                            h56 h56Var10113 = new h56(x93VarS26);
                            j56.a().put(Unit.class, h56Var10113);
                            h56Var26 = h56Var10113;
                        }
                        ih0Var7.j().put("setAudioSamplingEnabled", new u47("setAudioSamplingEnabled", kdVarArr3113, h56Var26, new tp(this, 8)));
                        ih7VarH9 = ih0Var7.h();
                        Map map3112 = od.a;
                        kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar33 != null) {
                            kdVar34 = kdVar33;
                        } else {
                            try {
                                objF29 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.K);
                            } catch (Throwable th4116) {
                                objF29 = tn2.f(th4116);
                            }
                            if (a56.b(objF29)) {
                                objF29 = null;
                            }
                            lh7VarG24 = (lh7) objF29;
                            if (lh7VarG24 == null) {
                                lh7VarG24 = x78.G(iz5.d(cls2));
                            }
                            kdVar34 = new kd(lh7VarG24, ih7VarH9);
                        }
                        Map map3113 = od.a;
                        kdVar35 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar35 != null) {
                            kdVar36 = kdVar35;
                        } else {
                            try {
                                objF30 = new lh7(q40.H(kz4.g), sp.L);
                            } catch (Throwable th4117) {
                                objF30 = tn2.f(th4117);
                            }
                            if (a56.b(objF30)) {
                                objF30 = null;
                            }
                            lh7VarG25 = (lh7) objF30;
                            if (lh7VarG25 == null) {
                                lh7VarG25 = x78.G(iz5.d(cls33));
                            }
                            kdVar36 = new kd(lh7VarG25, ih7VarH9);
                        }
                        Map map3114 = od.a;
                        kdVar37 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                        if (kdVar37 != null) {
                            kdVar38 = kdVar37;
                        } else {
                            try {
                                objF31 = new lh7(q40.H(kz4.h), sp.M);
                            } catch (Throwable th4118) {
                                objF31 = tn2.f(th4118);
                            }
                            if (a56.b(objF31)) {
                                objF31 = null;
                            }
                            lh7VarG26 = (lh7) objF31;
                            if (lh7VarG26 == null) {
                                lh7VarG26 = x78.G(iz5.b(Double.class));
                            }
                            kdVar38 = new kd(lh7VarG26, ih7VarH9);
                        }
                        Map map3115 = od.a;
                        kdVar39 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
                        if (kdVar39 == null) {
                            try {
                                objF32 = new lh7(q40.H(kz4.h), sp.N);
                            } catch (Throwable th4119) {
                                objF32 = tn2.f(th4119);
                            }
                            if (a56.b(objF32)) {
                                objF32 = null;
                            }
                            lh7VarG27 = (lh7) objF32;
                            if (lh7VarG27 == null) {
                                lh7VarG27 = x78.G(iz5.b(Double.class));
                            }
                            kdVar39 = new kd(lh7VarG27, ih7VarH9);
                        }
                        kdVarArr = new kd[]{kdVar34, kdVar36, kdVar38, kdVar39};
                        piVar = new pi(16);
                        if (t73.d(Unit.class, cls31)) {
                            imVar6 = new j30("seekTo", kdVarArr, piVar, 3);
                            cls7 = cls30;
                            cls6 = cls33;
                            cls5 = cls32;
                        } else {
                            cls5 = cls32;
                            if (t73.d(Unit.class, cls5)) {
                                imVar6 = new j30("seekTo", kdVarArr, piVar, 0);
                                cls7 = cls30;
                                cls6 = cls33;
                            } else {
                                cls6 = cls33;
                                if (t73.d(Unit.class, cls6)) {
                                    imVar6 = new j30("seekTo", kdVarArr, piVar, 1);
                                    cls7 = cls30;
                                } else {
                                    cls7 = cls30;
                                    if (t73.d(Unit.class, cls7)) {
                                        imVar6 = new j30("seekTo", kdVarArr, piVar, 2);
                                    } else if (t73.d(Unit.class, String.class)) {
                                        imVar6 = new j30("seekTo", kdVarArr, piVar, 4);
                                    } else {
                                        imVar6 = new im("seekTo", kdVarArr, piVar, 1);
                                    }
                                }
                            }
                        }
                        ih0Var7.f().put("seekTo", imVar6);
                        imVar6.g();
                        ih7VarH10 = ih0Var7.h();
                        Map map3116 = od.a;
                        kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar40 == null) {
                            try {
                                objF33 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.b0);
                            } catch (Throwable th5110) {
                                objF33 = tn2.f(th5110);
                            }
                            if (a56.b(objF33)) {
                                objF33 = null;
                            }
                            lh7VarG28 = (lh7) objF33;
                            if (lh7VarG28 == null) {
                                lh7VarG28 = x78.G(iz5.d(cls2));
                            }
                            kdVar40 = new kd(lh7VarG28, ih7VarH10);
                        }
                        kd kdVar13111 = kdVar40;
                        Map map3117 = od.a;
                        cls8 = cls3;
                        kdVar41 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                        if (kdVar41 == null) {
                            try {
                                objF34 = new lh7(q40.H(kz4.e), up.y);
                            } catch (Throwable th5111) {
                                objF34 = tn2.f(th5111);
                            }
                            if (a56.b(objF34)) {
                                objF34 = null;
                            }
                            lh7VarG29 = (lh7) objF34;
                            if (lh7VarG29 == null) {
                                lh7VarG29 = x78.G(iz5.d(cls7));
                            }
                            kdVar41 = new kd(lh7VarG29, ih7VarH10);
                        }
                        kd[] kdVarArr3114 = {kdVar13111, kdVar41};
                        h56Var27 = (h56) j56.a().get(wb3.class);
                        if (h56Var27 == null) {
                            x93VarS27 = un2.s(wb3.class);
                            if (x93VarS27 == null) {
                                x93VarS27 = un2.w(wb3.class, null);
                            }
                            h56 h56Var10114 = new h56(x93VarS27);
                            j56.a().put(wb3.class, h56Var10114);
                            h56Var27 = h56Var10114;
                        }
                        ih0Var7.j().put("setPlaybackRate", new u47("setPlaybackRate", kdVarArr3114, h56Var27, new tp(this, 9)));
                        ih7VarH11 = ih0Var7.h();
                        Map map3118 = od.a;
                        kdVar42 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
                        if (kdVar42 == null) {
                            try {
                                objF91 = new lh7(q40.H(kz4.a(cls2, false, null)), up.z);
                            } catch (Throwable th5112) {
                                objF91 = tn2.f(th5112);
                            }
                            if (a56.b(objF91)) {
                                objF91 = null;
                            }
                            lh7VarG86 = (lh7) objF91;
                            if (lh7VarG86 == null) {
                                lh7VarG86 = x78.G(iz5.d(cls2));
                            }
                            kdVar42 = new kd(lh7VarG86, ih7VarH11);
                        }
                        kd[] kdVarArr3115 = {kdVar42};
                        h56Var28 = (h56) j56.a().get(Unit.class);
                        if (h56Var28 == null) {
                            x93VarS28 = un2.s(Unit.class);
                            if (x93VarS28 == null) {
                                x93VarS28 = un2.w(Unit.class, null);
                            }
                            h56 h56Var10115 = new h56(x93VarS28);
                            j56.a().put(Unit.class, h56Var10115);
                            h56Var28 = h56Var10115;
                        }
                        ih0Var7.j().put("remove", new u47("remove", kdVarArr3115, h56Var28, new tp(this, 10)));
                        lf4Var.n().add(ih0Var7.l());
                        nh3VarA2 = iz5.a(AudioRecorder.class);
                        hf4VarP2 = lf4Var.p();
                        if (hf4VarP2 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext9 = hf4VarP2.getAppContext();
                        String simpleName9 = yh7.q(nh3VarA2).getSimpleName();
                        Map map3119 = od.a;
                        kdVar43 = (kd) od.a().get(new Pair(iz5.a(AudioRecorder.class), Boolean.FALSE));
                        if (kdVar43 != null) {
                            kdVar44 = kdVar43;
                            cls9 = AudioRecorder.class;
                        } else {
                            cls9 = AudioRecorder.class;
                            try {
                                objF35 = new lh7(q40.H(kz4.a(cls9, false, null)), op.D);
                            } catch (Throwable th5113) {
                                objF35 = tn2.f(th5113);
                            }
                            if (a56.b(objF35)) {
                                objF35 = null;
                            }
                            lh7VarG30 = (lh7) objF35;
                            if (lh7VarG30 == null) {
                                lh7VarG30 = x78.G(iz5.d(cls9));
                            }
                            kdVar44 = new kd(lh7VarG30, null);
                        }
                        ih0Var = new ih0(appContext9, simpleName9, nh3VarA2, kdVar44, lf4Var.h());
                        ih7VarH12 = ih0Var.h();
                        Map map4110 = od.a;
                        kdVar45 = (kd) od.a().get(new Pair(iz5.a(RecordingOptions.class), Boolean.FALSE));
                        if (kdVar45 != null) {
                            cls10 = RecordingOptions.class;
                        } else {
                            try {
                                cls10 = RecordingOptions.class;
                                try {
                                    objF36 = new lh7(q40.H(kz4.a(cls10, false, gw5.a)), up.L);
                                } catch (Throwable th5114) {
                                    th4 = th5114;
                                    objF36 = tn2.f(th4);
                                }
                            } catch (Throwable th5115) {
                                th4 = th5115;
                                cls10 = RecordingOptions.class;
                            }
                            if (a56.b(objF36)) {
                                objF36 = null;
                            }
                            lh7VarG31 = (lh7) objF36;
                            if (lh7VarG31 == null) {
                                lh7VarG31 = x78.G(iz5.d(cls10));
                            }
                            kdVar45 = new kd(lh7VarG31, ih7VarH12);
                        }
                        kd[] kdVarArr3116 = {kdVar45};
                        h56Var29 = (h56) j56.a().get(Object.class);
                        if (h56Var29 == null) {
                            x93VarS29 = un2.s(Object.class);
                            if (x93VarS29 == null) {
                                x93VarS29 = un2.w(Object.class, null);
                            }
                            h56 h56Var10116 = new h56(x93VarS29);
                            j56.a().put(Object.class, h56Var10116);
                            h56Var29 = h56Var10116;
                        }
                        cls11 = cls7;
                        ih0Var.n(new u47("constructor", kdVarArr3116, h56Var29, new tp(this, 27)));
                        qd5 qd5Var1110 = new qd5(ih0Var.m().a(), "id");
                        kd[] kdVarArr3117 = {new kd(qd5Var1110.c())};
                        h56Var30 = (h56) j56.a().get(String.class);
                        if (h56Var30 != null) {
                            cls6 = cls6;
                        } else {
                            x93VarS30 = un2.s(String.class);
                            if (x93VarS30 == null) {
                                x93VarS30 = un2.w(String.class, null);
                            }
                            h56 h56Var10117 = new h56(x93VarS30);
                            j56.a().put(String.class, h56Var10117);
                            h56Var30 = h56Var10117;
                        }
                        cls12 = cls5;
                        u47 u47Var1110 = new u47("get", kdVarArr3117, h56Var30, new pi(25));
                        u47Var1110.f(qd5Var1110.c());
                        u47Var1110.e();
                        qd5Var1110.a(u47Var1110);
                        ih0Var.i().put("id", qd5Var1110);
                        qd5 qd5Var1111 = new qd5(ih0Var.m().a(), "uri");
                        kd[] kdVarArr4110 = {new kd(qd5Var1111.c())};
                        h56Var31 = (h56) j56.a().get(String.class);
                        if (h56Var31 == null) {
                            x93VarS31 = un2.s(String.class);
                            if (x93VarS31 == null) {
                                x93VarS31 = un2.w(String.class, null);
                            }
                            h56 h56Var10118 = new h56(x93VarS31);
                            j56.a().put(String.class, h56Var10118);
                            h56Var31 = h56Var10118;
                        }
                        u47 u47Var2110 = new u47("get", kdVarArr4110, h56Var31, new pi(26));
                        u47Var2110.f(qd5Var1111.c());
                        u47Var2110.e();
                        qd5Var1111.a(u47Var2110);
                        ih0Var.i().put("uri", qd5Var1111);
                        qd5 qd5Var1112 = new qd5(ih0Var.m().a(), "isRecording");
                        kd[] kdVarArr4111 = {new kd(qd5Var1112.c())};
                        h56Var32 = (h56) j56.a().get(Boolean.class);
                        if (h56Var32 == null) {
                            x93VarS32 = un2.s(Boolean.class);
                            if (x93VarS32 == null) {
                                x93VarS32 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var11110 = new h56(x93VarS32);
                            j56.a().put(Boolean.class, h56Var11110);
                            h56Var32 = h56Var11110;
                        }
                        u47 u47Var2111 = new u47("get", kdVarArr4111, h56Var32, new pi(27));
                        u47Var2111.f(qd5Var1112.c());
                        u47Var2111.e();
                        qd5Var1112.a(u47Var2111);
                        ih0Var.i().put("isRecording", qd5Var1112);
                        qd5 qd5Var1113 = new qd5(ih0Var.m().a(), "currentTime");
                        kd[] kdVarArr4112 = {new kd(qd5Var1113.c())};
                        h56Var33 = (h56) j56.a().get(Double.class);
                        if (h56Var33 == null) {
                            x93VarS33 = un2.s(Double.class);
                            if (x93VarS33 == null) {
                                x93VarS33 = un2.w(Double.class, null);
                            }
                            h56 h56Var11111 = new h56(x93VarS33);
                            j56.a().put(Double.class, h56Var11111);
                            h56Var33 = h56Var11111;
                        }
                        u47 u47Var2112 = new u47("get", kdVarArr4112, h56Var33, new pi(28));
                        u47Var2112.f(qd5Var1113.c());
                        u47Var2112.e();
                        qd5Var1113.a(u47Var2112);
                        ih0Var.i().put("currentTime", qd5Var1113);
                        em emVarA14 = ih0Var.a("prepareToRecordAsync");
                        String strB12 = emVarA14.b();
                        ih7VarA2 = emVarA14.a();
                        Map map4111 = od.a;
                        kdVar46 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar46 == null) {
                            try {
                                objF37 = new lh7(q40.H(kz4.a(cls9, false, null)), up.M);
                            } catch (Throwable th5116) {
                                objF37 = tn2.f(th5116);
                            }
                            if (a56.b(objF37)) {
                                objF37 = null;
                            }
                            lh7VarG32 = (lh7) objF37;
                            if (lh7VarG32 == null) {
                                lh7VarG32 = x78.G(iz5.d(cls9));
                            }
                            kdVar46 = new kd(lh7VarG32, ih7VarA2);
                        }
                        kd kdVar13112 = kdVar46;
                        Map map4112 = od.a;
                        kdVar47 = (kd) od.a().get(new Pair(iz5.a(cls10), Boolean.TRUE));
                        if (kdVar47 == null) {
                            try {
                                objF38 = new lh7(q40.H(kz4.a(cls10, true, gw5.a)), up.N);
                            } catch (Throwable th5117) {
                                objF38 = tn2.f(th5117);
                            }
                            if (a56.b(objF38)) {
                                objF38 = null;
                            }
                            lh7VarG33 = (lh7) objF38;
                            if (lh7VarG33 == null) {
                                lh7VarG33 = x78.G(iz5.b(cls10));
                            }
                            kdVar47 = new kd(lh7VarG33, ih7VarA2);
                        }
                        emVarA14.c(new f47(strB12, new kd[]{kdVar13112, kdVar47}, new pp(1, this, null)));
                        ih7VarH13 = ih0Var.h();
                        Map map4113 = od.a;
                        kdVar48 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar48 != null) {
                            kdVar49 = kdVar48;
                        } else {
                            try {
                                objF39 = new lh7(q40.H(kz4.a(cls9, false, null)), up.T);
                            } catch (Throwable th5118) {
                                objF39 = tn2.f(th5118);
                            }
                            if (a56.b(objF39)) {
                                objF39 = null;
                            }
                            lh7VarG34 = (lh7) objF39;
                            if (lh7VarG34 == null) {
                                lh7VarG34 = x78.G(iz5.d(cls9));
                            }
                            kdVar49 = new kd(lh7VarG34, ih7VarH13);
                        }
                        Map map4114 = od.a;
                        kdVar50 = (kd) od.a().get(new Pair(iz5.a(RecordOptions.class), Boolean.TRUE));
                        if (kdVar50 == null) {
                            try {
                                cls13 = RecordOptions.class;
                                try {
                                    objF40 = new lh7(q40.H(kz4.a(cls13, true, fw5.a)), up.U);
                                } catch (Throwable th5119) {
                                    th5 = th5119;
                                    objF40 = tn2.f(th5);
                                }
                            } catch (Throwable th6110) {
                                th5 = th6110;
                                cls13 = RecordOptions.class;
                            }
                            if (a56.b(objF40)) {
                                objF40 = null;
                            }
                            lh7VarG35 = (lh7) objF40;
                            if (lh7VarG35 == null) {
                                lh7VarG35 = x78.G(iz5.b(cls13));
                            }
                            kdVar50 = new kd(lh7VarG35, ih7VarH13);
                        }
                        kd[] kdVarArr4113 = {kdVar49, kdVar50};
                        h56Var34 = (h56) j56.a().get(Unit.class);
                        if (h56Var34 == null) {
                            x93VarS34 = un2.s(Unit.class);
                            if (x93VarS34 == null) {
                                x93VarS34 = un2.w(Unit.class, null);
                            }
                            h56 h56Var11112 = new h56(x93VarS34);
                            j56.a().put(Unit.class, h56Var11112);
                            h56Var34 = h56Var11112;
                        }
                        ih0Var.j().put("record", new u47("record", kdVarArr4113, h56Var34, new vp(this, 1)));
                        ih7VarH14 = ih0Var.h();
                        Map map4115 = od.a;
                        kdVar51 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar51 != null) {
                            kdVar52 = kdVar51;
                        } else {
                            try {
                                objF41 = new lh7(q40.H(kz4.a(cls9, false, null)), up.V);
                            } catch (Throwable th6111) {
                                objF41 = tn2.f(th6111);
                            }
                            if (a56.b(objF41)) {
                                objF41 = null;
                            }
                            lh7VarG36 = (lh7) objF41;
                            if (lh7VarG36 == null) {
                                lh7VarG36 = x78.G(iz5.d(cls9));
                            }
                            kdVar52 = new kd(lh7VarG36, ih7VarH14);
                        }
                        Map map4116 = od.a;
                        kdVar53 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar53 == null) {
                            try {
                                objF42 = new lh7(q40.H(kz4.g), up.W);
                            } catch (Throwable th6112) {
                                objF42 = tn2.f(th6112);
                            }
                            if (a56.b(objF42)) {
                                objF42 = null;
                            }
                            lh7VarG37 = (lh7) objF42;
                            if (lh7VarG37 == null) {
                                lh7VarG37 = x78.G(iz5.d(cls6));
                            }
                            kdVar53 = new kd(lh7VarG37, ih7VarH14);
                        }
                        kd[] kdVarArr4114 = {kdVar52, kdVar53};
                        h56Var35 = (h56) j56.a().get(Unit.class);
                        if (h56Var35 == null) {
                            x93VarS35 = un2.s(Unit.class);
                            if (x93VarS35 == null) {
                                x93VarS35 = un2.w(Unit.class, null);
                            }
                            h56 h56Var11113 = new h56(x93VarS35);
                            j56.a().put(Unit.class, h56Var11113);
                            h56Var35 = h56Var11113;
                        }
                        ih0Var.j().put("recordForDuration", new u47("recordForDuration", kdVarArr4114, h56Var35, new vp(this, 2)));
                        ih7VarH15 = ih0Var.h();
                        Map map4117 = od.a;
                        kdVar54 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar54 == null) {
                            try {
                                objF90 = new lh7(q40.H(kz4.a(cls9, false, null)), up.X);
                            } catch (Throwable th6113) {
                                objF90 = tn2.f(th6113);
                            }
                            if (a56.b(objF90)) {
                                objF90 = null;
                            }
                            lh7VarG85 = (lh7) objF90;
                            if (lh7VarG85 == null) {
                                lh7VarG85 = x78.G(iz5.d(cls9));
                            }
                            kdVar54 = new kd(lh7VarG85, ih7VarH15);
                        }
                        kd[] kdVarArr4115 = {kdVar54};
                        h56Var36 = (h56) j56.a().get(Unit.class);
                        if (h56Var36 == null) {
                            x93VarS36 = un2.s(Unit.class);
                            if (x93VarS36 == null) {
                                x93VarS36 = un2.w(Unit.class, null);
                            }
                            h56 h56Var11114 = new h56(x93VarS36);
                            j56.a().put(Unit.class, h56Var11114);
                            h56Var36 = h56Var11114;
                        }
                        ih0Var.j().put("pause", new u47("pause", kdVarArr4115, h56Var36, new vp(this, 3)));
                        obj2 = obj;
                        if (t73.d(cls9, obj2)) {
                            j30Var6 = new im("stop", new kd[0], new np(this, 5), 0);
                            cls16 = cls11;
                            cls15 = cls6;
                            cls14 = cls12;
                        } else {
                            ih7VarH16 = ih0Var.h();
                            Map map4118 = od.a;
                            kdVar55 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                            if (kdVar55 == null) {
                                try {
                                    objF43 = new lh7(q40.H(kz4.a(cls9, false, null)), up.J);
                                } catch (Throwable th6114) {
                                    objF43 = tn2.f(th6114);
                                }
                                if (a56.b(objF43)) {
                                    objF43 = null;
                                }
                                lh7VarG38 = (lh7) objF43;
                                if (lh7VarG38 == null) {
                                    lh7VarG38 = x78.G(iz5.d(cls9));
                                }
                                kdVar55 = new kd(lh7VarG38, ih7VarH16);
                            }
                            kdVarArr2 = new kd[]{kdVar55};
                            tpVar = new tp(this, 25);
                            if (t73.d(Bundle.class, cls31)) {
                                j30Var6 = new j30("stop", kdVarArr2, tpVar, 3);
                                cls16 = cls11;
                                cls15 = cls6;
                                cls14 = cls12;
                            } else {
                                cls14 = cls12;
                                if (t73.d(Bundle.class, cls14)) {
                                    str3 = "currentTime";
                                    str2 = "pause";
                                    j30Var6 = new j30("stop", kdVarArr2, tpVar, 0);
                                    cls16 = cls11;
                                    cls15 = cls6;
                                } else {
                                    cls15 = cls6;
                                    if (t73.d(Bundle.class, cls15)) {
                                        str2 = "pause";
                                        str3 = "currentTime";
                                        j30Var6 = new j30("stop", kdVarArr2, tpVar, 1);
                                        cls16 = cls11;
                                    } else {
                                        str2 = "pause";
                                        cls16 = cls11;
                                        if (t73.d(Bundle.class, cls16)) {
                                            str3 = "currentTime";
                                            j30Var6 = new j30("stop", kdVarArr2, tpVar, 2);
                                        } else {
                                            str3 = "currentTime";
                                            if (t73.d(Bundle.class, String.class)) {
                                                imVar7 = new j30("stop", kdVarArr2, tpVar, 4);
                                            } else {
                                                imVar7 = new im("stop", kdVarArr2, tpVar, 1);
                                            }
                                            j30Var6 = imVar7;
                                        }
                                    }
                                }
                            }
                        }
                        ih0Var.f().put("stop", j30Var6);
                        ih7VarH17 = ih0Var.h();
                        Map map4119 = od.a;
                        kdVar56 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar56 == null) {
                            try {
                                objF89 = new lh7(q40.H(kz4.a(cls9, false, null)), up.Y);
                            } catch (Throwable th6115) {
                                objF89 = tn2.f(th6115);
                            }
                            if (a56.b(objF89)) {
                                objF89 = null;
                            }
                            lh7VarG84 = (lh7) objF89;
                            if (lh7VarG84 == null) {
                                lh7VarG84 = x78.G(iz5.d(cls9));
                            }
                            kdVar56 = new kd(lh7VarG84, ih7VarH17);
                        }
                        kd[] kdVarArr4116 = {kdVar56};
                        h56Var37 = (h56) j56.a().get(Bundle.class);
                        if (h56Var37 == null) {
                            x93VarS37 = un2.s(Bundle.class);
                            if (x93VarS37 == null) {
                                x93VarS37 = un2.w(Bundle.class, null);
                            }
                            h56 h56Var11115 = new h56(x93VarS37);
                            j56.a().put(Bundle.class, h56Var11115);
                            h56Var37 = h56Var11115;
                        }
                        ih0Var.j().put("getStatus", new u47("getStatus", kdVarArr4116, h56Var37, new pi(24)));
                        if (t73.d(cls9, obj2)) {
                            imVar9 = new im("getCurrentInput", new kd[0], new np(this, 6), 0);
                        } else {
                            ih7VarH18 = ih0Var.h();
                            Map map5110 = od.a;
                            kdVar57 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                            if (kdVar57 == null) {
                                try {
                                    objF44 = new lh7(q40.H(kz4.a(cls9, false, null)), up.K);
                                } catch (Throwable th6116) {
                                    objF44 = tn2.f(th6116);
                                }
                                if (a56.b(objF44)) {
                                    objF44 = null;
                                }
                                lh7VarG39 = (lh7) objF44;
                                if (lh7VarG39 == null) {
                                    lh7VarG39 = x78.G(iz5.d(cls9));
                                }
                                kdVar57 = new kd(lh7VarG39, ih7VarH18);
                            }
                            kdVarArr3 = new kd[]{kdVar57};
                            tpVar2 = new tp(this, 26);
                            if (t73.d(Bundle.class, cls31)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 3);
                            } else if (t73.d(Bundle.class, cls14)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 0);
                            } else if (t73.d(Bundle.class, cls15)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 1);
                            } else if (t73.d(Bundle.class, cls16)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 2);
                            } else if (t73.d(Bundle.class, String.class)) {
                                imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 4);
                            } else {
                                imVar8 = new im("getCurrentInput", kdVarArr3, tpVar2, 1);
                            }
                            imVar9 = imVar8;
                        }
                        ih0Var.f().put("getCurrentInput", imVar9);
                        ih7VarH19 = ih0Var.h();
                        Map map5111 = od.a;
                        kdVar58 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar58 == null) {
                            try {
                                objF88 = new lh7(q40.H(kz4.a(cls9, false, null)), up.O);
                            } catch (Throwable th6117) {
                                objF88 = tn2.f(th6117);
                            }
                            if (a56.b(objF88)) {
                                objF88 = null;
                            }
                            lh7VarG83 = (lh7) objF88;
                            if (lh7VarG83 == null) {
                                lh7VarG83 = x78.G(iz5.d(cls9));
                            }
                            kdVar58 = new kd(lh7VarG83, ih7VarH19);
                        }
                        kd[] kdVarArr4117 = {kdVar58};
                        h56Var38 = (h56) j56.a().get(List.class);
                        if (h56Var38 == null) {
                            x93VarS38 = un2.s(List.class);
                            if (x93VarS38 == null) {
                                x93VarS38 = un2.w(List.class, null);
                            }
                            h56 h56Var11116 = new h56(x93VarS38);
                            j56.a().put(List.class, h56Var11116);
                            h56Var38 = h56Var11116;
                        }
                        ih0Var.j().put("getAvailableInputs", new u47("getAvailableInputs", kdVarArr4117, h56Var38, new tp(this, 28)));
                        ih7VarH20 = ih0Var.h();
                        Map map5112 = od.a;
                        kdVar59 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar59 != null) {
                            kdVar60 = kdVar59;
                        } else {
                            try {
                                objF45 = new lh7(q40.H(kz4.a(cls9, false, null)), up.P);
                            } catch (Throwable th6118) {
                                objF45 = tn2.f(th6118);
                            }
                            if (a56.b(objF45)) {
                                objF45 = null;
                            }
                            lh7VarG40 = (lh7) objF45;
                            if (lh7VarG40 == null) {
                                lh7VarG40 = x78.G(iz5.d(cls9));
                            }
                            kdVar60 = new kd(lh7VarG40, ih7VarH20);
                        }
                        Map map5113 = od.a;
                        kdVar61 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
                        if (kdVar61 == null) {
                            try {
                                objF46 = new lh7(q40.H(kz4.i), up.Q);
                            } catch (Throwable th6119) {
                                objF46 = tn2.f(th6119);
                            }
                            if (a56.b(objF46)) {
                                objF46 = null;
                            }
                            lh7VarG41 = (lh7) objF46;
                            if (lh7VarG41 == null) {
                                lh7VarG41 = x78.G(iz5.d(String.class));
                            }
                            kdVar61 = new kd(lh7VarG41, ih7VarH20);
                        }
                        kd[] kdVarArr4118 = {kdVar60, kdVar61};
                        h56Var39 = (h56) j56.a().get(Unit.class);
                        if (h56Var39 == null) {
                            x93VarS39 = un2.s(Unit.class);
                            if (x93VarS39 == null) {
                                x93VarS39 = un2.w(Unit.class, null);
                            }
                            h56 h56Var11117 = new h56(x93VarS39);
                            j56.a().put(Unit.class, h56Var11117);
                            h56Var39 = h56Var11117;
                        }
                        ih0Var.j().put("setInput", new u47("setInput", kdVarArr4118, h56Var39, new tp(this, 29)));
                        ih7VarH21 = ih0Var.h();
                        Map map5114 = od.a;
                        kdVar62 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                        if (kdVar62 != null) {
                            kdVar63 = kdVar62;
                        } else {
                            try {
                                objF47 = new lh7(q40.H(kz4.a(cls9, false, null)), up.R);
                            } catch (Throwable th7110) {
                                objF47 = tn2.f(th7110);
                            }
                            if (a56.b(objF47)) {
                                objF47 = null;
                            }
                            lh7VarG42 = (lh7) objF47;
                            if (lh7VarG42 == null) {
                                lh7VarG42 = x78.G(iz5.d(cls9));
                            }
                            kdVar63 = new kd(lh7VarG42, ih7VarH21);
                        }
                        Map map5115 = od.a;
                        kdVar64 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar64 == null) {
                            try {
                                objF48 = new lh7(q40.H(kz4.g), up.S);
                            } catch (Throwable th7111) {
                                objF48 = tn2.f(th7111);
                            }
                            if (a56.b(objF48)) {
                                objF48 = null;
                            }
                            lh7VarG43 = (lh7) objF48;
                            if (lh7VarG43 == null) {
                                lh7VarG43 = x78.G(iz5.d(cls15));
                            }
                            kdVar64 = new kd(lh7VarG43, ih7VarH21);
                        }
                        kd[] kdVarArr4119 = {kdVar63, kdVar64};
                        h56Var40 = (h56) j56.a().get(Unit.class);
                        if (h56Var40 == null) {
                            x93VarS40 = un2.s(Unit.class);
                            if (x93VarS40 == null) {
                                x93VarS40 = un2.w(Unit.class, null);
                            }
                            h56 h56Var11118 = new h56(x93VarS40);
                            j56.a().put(Unit.class, h56Var11118);
                            h56Var40 = h56Var11118;
                        }
                        ih0Var.j().put("startRecordingAtTime", new u47("startRecordingAtTime", kdVarArr4119, h56Var40, new vp(this, 0)));
                        lf4Var.n().add(ih0Var.l());
                        nh3VarA3 = iz5.a(AudioStream.class);
                        hf4VarP3 = lf4Var.p();
                        if (hf4VarP3 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext10 = hf4VarP3.getAppContext();
                        String simpleName10 = yh7.q(nh3VarA3).getSimpleName();
                        Map map5116 = od.a;
                        kdVar65 = (kd) od.a().get(new Pair(iz5.a(AudioStream.class), Boolean.FALSE));
                        if (kdVar65 != null) {
                            kdVar66 = kdVar65;
                            cls17 = AudioStream.class;
                        } else {
                            cls17 = AudioStream.class;
                            try {
                                objF49 = new lh7(q40.H(kz4.a(cls17, false, null)), op.E);
                            } catch (Throwable th7112) {
                                objF49 = tn2.f(th7112);
                            }
                            if (a56.b(objF49)) {
                                objF49 = null;
                            }
                            lh7VarG44 = (lh7) objF49;
                            if (lh7VarG44 == null) {
                                lh7VarG44 = x78.G(iz5.d(cls17));
                            }
                            kdVar66 = new kd(lh7VarG44, null);
                        }
                        ih0 ih0Var8 = new ih0(appContext10, simpleName10, nh3VarA3, kdVar66, lf4Var.h());
                        ih7VarH22 = ih0Var8.h();
                        Map map5117 = od.a;
                        kdVar67 = (kd) od.a().get(new Pair(iz5.a(AudioStreamOptions.class), Boolean.FALSE));
                        if (kdVar67 == null) {
                            try {
                                cls18 = AudioStreamOptions.class;
                                try {
                                    objF50 = new lh7(q40.H(kz4.a(cls18, false, vr.a)), up.Z);
                                } catch (Throwable th7113) {
                                    th6 = th7113;
                                    objF50 = tn2.f(th6);
                                }
                            } catch (Throwable th7114) {
                                th6 = th7114;
                                cls18 = AudioStreamOptions.class;
                            }
                            if (a56.b(objF50)) {
                                objF50 = null;
                            }
                            lh7VarG45 = (lh7) objF50;
                            if (lh7VarG45 == null) {
                                lh7VarG45 = x78.G(iz5.d(cls18));
                            }
                            kdVar67 = new kd(lh7VarG45, ih7VarH22);
                        }
                        kd[] kdVarArr5110 = {kdVar67};
                        h56Var41 = (h56) j56.a().get(Object.class);
                        if (h56Var41 == null) {
                            x93VarS41 = un2.s(Object.class);
                            if (x93VarS41 == null) {
                                x93VarS41 = un2.w(Object.class, null);
                            }
                            h56 h56Var11119 = new h56(x93VarS41);
                            j56.a().put(Object.class, h56Var11119);
                            h56Var41 = h56Var11119;
                        }
                        cls19 = cls16;
                        ih0Var8.n(new u47("constructor", kdVarArr5110, h56Var41, new vp(this, 4)));
                        qd5 qd5Var1114 = new qd5(ih0Var8.m().a(), "id");
                        cls20 = cls15;
                        kd[] kdVarArr5111 = {new kd(qd5Var1114.c())};
                        h56Var42 = (h56) j56.a().get(String.class);
                        if (h56Var42 != null) {
                            cls14 = cls14;
                        } else {
                            x93VarS42 = un2.s(String.class);
                            if (x93VarS42 == null) {
                                x93VarS42 = un2.w(String.class, null);
                            }
                            h56 h56Var12110 = new h56(x93VarS42);
                            j56.a().put(String.class, h56Var12110);
                            h56Var42 = h56Var12110;
                        }
                        u47 u47Var2113 = new u47("get", kdVarArr5111, h56Var42, new zp(0));
                        u47Var2113.f(qd5Var1114.c());
                        u47Var2113.e();
                        qd5Var1114.a(u47Var2113);
                        ih0Var8.i().put("id", qd5Var1114);
                        qd5 qd5Var2110 = new qd5(ih0Var8.m().a(), "sampleRate");
                        kd[] kdVarArr5112 = {new kd(qd5Var2110.c())};
                        h56Var43 = (h56) j56.a().get(Integer.class);
                        if (h56Var43 == null) {
                            x93VarS43 = un2.s(Integer.class);
                            if (x93VarS43 == null) {
                                x93VarS43 = un2.w(Integer.class, null);
                            }
                            h56 h56Var12111 = new h56(x93VarS43);
                            j56.a().put(Integer.class, h56Var12111);
                            h56Var43 = h56Var12111;
                        }
                        u47 u47Var2114 = new u47("get", kdVarArr5112, h56Var43, new zp(1));
                        u47Var2114.f(qd5Var2110.c());
                        u47Var2114.e();
                        qd5Var2110.a(u47Var2114);
                        ih0Var8.i().put("sampleRate", qd5Var2110);
                        qd5 qd5Var2111 = new qd5(ih0Var8.m().a(), "channels");
                        kd[] kdVarArr5113 = {new kd(qd5Var2111.c())};
                        h56Var44 = (h56) j56.a().get(Integer.class);
                        if (h56Var44 == null) {
                            x93VarS44 = un2.s(Integer.class);
                            if (x93VarS44 == null) {
                                x93VarS44 = un2.w(Integer.class, null);
                            }
                            h56 h56Var12112 = new h56(x93VarS44);
                            j56.a().put(Integer.class, h56Var12112);
                            h56Var44 = h56Var12112;
                        }
                        u47 u47Var2115 = new u47("get", kdVarArr5113, h56Var44, new zp(2));
                        u47Var2115.f(qd5Var2111.c());
                        u47Var2115.e();
                        qd5Var2111.a(u47Var2115);
                        ih0Var8.i().put("channels", qd5Var2111);
                        qd5 qd5Var2112 = new qd5(ih0Var8.m().a(), "isStreaming");
                        kd[] kdVarArr5114 = {new kd(qd5Var2112.c())};
                        h56Var45 = (h56) j56.a().get(Boolean.class);
                        if (h56Var45 == null) {
                            x93VarS45 = un2.s(Boolean.class);
                            if (x93VarS45 == null) {
                                x93VarS45 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var12113 = new h56(x93VarS45);
                            j56.a().put(Boolean.class, h56Var12113);
                            h56Var45 = h56Var12113;
                        }
                        u47 u47Var2116 = new u47("get", kdVarArr5114, h56Var45, new zp(3));
                        u47Var2116.f(qd5Var2112.c());
                        u47Var2116.e();
                        qd5Var2112.a(u47Var2116);
                        ih0Var8.i().put("isStreaming", qd5Var2112);
                        em emVarA15 = ih0Var8.a("start");
                        String strB13 = emVarA15.b();
                        ih7VarA3 = emVarA15.a();
                        Map map5118 = od.a;
                        kdVar68 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar68 == null) {
                            try {
                                objF87 = new lh7(q40.H(kz4.a(cls17, false, null)), up.a0);
                            } catch (Throwable th7115) {
                                objF87 = tn2.f(th7115);
                            }
                            if (a56.b(objF87)) {
                                objF87 = null;
                            }
                            lh7VarG82 = (lh7) objF87;
                            if (lh7VarG82 == null) {
                                lh7VarG82 = x78.G(iz5.d(cls17));
                            }
                            kdVar68 = new kd(lh7VarG82, ih7VarA3);
                        }
                        emVarA15.c(new f47(strB13, new kd[]{kdVar68}, new wp(null, this)));
                        ih7VarH23 = ih0Var8.h();
                        Map map5119 = od.a;
                        kdVar69 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar69 == null) {
                            try {
                                objF86 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.A);
                            } catch (Throwable th7116) {
                                objF86 = tn2.f(th7116);
                            }
                            if (a56.b(objF86)) {
                                objF86 = null;
                            }
                            lh7VarG81 = (lh7) objF86;
                            if (lh7VarG81 == null) {
                                lh7VarG81 = x78.G(iz5.d(cls17));
                            }
                            kdVar69 = new kd(lh7VarG81, ih7VarH23);
                        }
                        kd[] kdVarArr5115 = {kdVar69};
                        h56Var46 = (h56) j56.a().get(Unit.class);
                        if (h56Var46 == null) {
                            x93VarS46 = un2.s(Unit.class);
                            if (x93VarS46 == null) {
                                x93VarS46 = un2.w(Unit.class, null);
                            }
                            h56 h56Var12114 = new h56(x93VarS46);
                            j56.a().put(Unit.class, h56Var12114);
                            h56Var46 = h56Var12114;
                        }
                        ih0Var8.j().put("stop", new u47("stop", kdVarArr5115, h56Var46, new pi(29)));
                        em emVarA16 = ih0Var8.a("startFileRecordingAsync");
                        String strB14 = emVarA16.b();
                        ih7VarA4 = emVarA16.a();
                        Map map6110 = od.a;
                        kdVar70 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar70 != null) {
                            kdVar71 = kdVar70;
                        } else {
                            try {
                                objF51 = new lh7(q40.H(kz4.a(cls17, false, null)), up.b0);
                            } catch (Throwable th7117) {
                                objF51 = tn2.f(th7117);
                            }
                            if (a56.b(objF51)) {
                                objF51 = null;
                            }
                            lh7VarG46 = (lh7) objF51;
                            if (lh7VarG46 == null) {
                                lh7VarG46 = x78.G(iz5.d(cls17));
                            }
                            kdVar71 = new kd(lh7VarG46, ih7VarA4);
                        }
                        Map map6111 = od.a;
                        kdVar72 = (kd) od.a().get(new Pair(iz5.a(cls28), Boolean.TRUE));
                        if (kdVar72 == null) {
                            try {
                                try {
                                    em5 em5VarH6 = q40.H(kz4.a(cls28, true, qr.a));
                                    cls28 = cls28;
                                    objF52 = new lh7(em5VarH6, xp.y);
                                } catch (Throwable th7118) {
                                    th7 = th7118;
                                    cls28 = cls28;
                                    objF52 = tn2.f(th7);
                                }
                            } catch (Throwable th7119) {
                                th7 = th7119;
                            }
                            if (a56.b(objF52)) {
                                objF52 = null;
                            }
                            lh7VarG47 = (lh7) objF52;
                            if (lh7VarG47 == null) {
                                lh7VarG47 = x78.G(iz5.b(cls28));
                            }
                            kdVar72 = new kd(lh7VarG47, ih7VarA4);
                        }
                        emVarA16.c(new f47(strB14, new kd[]{kdVar71, kdVar72}, new yp(null, ih0Var8, this)));
                        em emVarA17 = ih0Var8.a("stopFileRecordingAsync");
                        String strB15 = emVarA17.b();
                        ih7VarA5 = emVarA17.a();
                        Map map6112 = od.a;
                        kdVar73 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
                        if (kdVar73 == null) {
                            try {
                                objF85 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.z);
                            } catch (Throwable th8110) {
                                objF85 = tn2.f(th8110);
                            }
                            if (a56.b(objF85)) {
                                objF85 = null;
                            }
                            lh7VarG80 = (lh7) objF85;
                            if (lh7VarG80 == null) {
                                lh7VarG80 = x78.G(iz5.d(cls17));
                            }
                            kdVar73 = new kd(lh7VarG80, ih7VarA5);
                        }
                        emVarA17.c(new f47(strB15, new kd[]{kdVar73}, new qp(1)));
                        lf4Var.n().add(ih0Var8.l());
                        nh3VarA4 = iz5.a(AudioPlaylist.class);
                        hf4VarP4 = lf4Var.p();
                        if (hf4VarP4 == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        mh appContext11 = hf4VarP4.getAppContext();
                        String simpleName11 = yh7.q(nh3VarA4).getSimpleName();
                        Map map6113 = od.a;
                        kdVar74 = (kd) od.a().get(new Pair(iz5.a(AudioPlaylist.class), Boolean.FALSE));
                        if (kdVar74 != null) {
                            kdVar75 = kdVar74;
                            cls21 = AudioPlaylist.class;
                        } else {
                            cls21 = AudioPlaylist.class;
                            try {
                                objF53 = new lh7(q40.H(kz4.a(cls21, false, null)), op.F);
                            } catch (Throwable th8111) {
                                objF53 = tn2.f(th8111);
                            }
                            if (a56.b(objF53)) {
                                objF53 = null;
                            }
                            lh7VarG48 = (lh7) objF53;
                            if (lh7VarG48 == null) {
                                lh7VarG48 = x78.G(iz5.d(cls21));
                            }
                            kdVar75 = new kd(lh7VarG48, null);
                        }
                        ih0 ih0Var9 = new ih0(appContext11, simpleName11, nh3VarA4, kdVar75, lf4Var.h());
                        ih7VarH24 = ih0Var9.h();
                        Map map6114 = od.a;
                        kdVar76 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
                        if (kdVar76 != null) {
                            kdVar77 = kdVar76;
                            cls22 = cls4;
                        } else {
                            try {
                                cls22 = cls4;
                                try {
                                    objF54 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.a(cls22, false, nr.a)))), op.L);
                                } catch (Throwable th8112) {
                                    th8 = th8112;
                                    objF54 = tn2.f(th8);
                                }
                            } catch (Throwable th8113) {
                                th8 = th8113;
                                cls22 = cls4;
                            }
                            if (a56.b(objF54)) {
                                objF54 = null;
                            }
                            lh7VarG49 = (lh7) objF54;
                            if (lh7VarG49 == null) {
                                lk3 lk3Var3 = lk3.c;
                                lh7VarG49 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls22))));
                            }
                            kdVar77 = new kd(lh7VarG49, ih7VarH24);
                        }
                        Map map6115 = od.a;
                        kdVar78 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar78 != null) {
                            kdVar79 = kdVar78;
                        } else {
                            try {
                                objF55 = new lh7(q40.H(kz4.g), op.M);
                            } catch (Throwable th8114) {
                                objF55 = tn2.f(th8114);
                            }
                            if (a56.b(objF55)) {
                                objF55 = null;
                            }
                            lh7VarG50 = (lh7) objF55;
                            if (lh7VarG50 == null) {
                                lh7VarG50 = x78.G(iz5.d(cls20));
                            }
                            kdVar79 = new kd(lh7VarG50, ih7VarH24);
                        }
                        Map map6116 = od.a;
                        kdVar80 = (kd) od.a().get(new Pair(iz5.a(LoopMode.class), Boolean.FALSE));
                        if (kdVar80 != null) {
                            cls23 = LoopMode.class;
                        } else {
                            cls23 = LoopMode.class;
                            try {
                                objF56 = new lh7(q40.H(kz4.a(cls23, false, null)), op.N);
                            } catch (Throwable th8115) {
                                objF56 = tn2.f(th8115);
                            }
                            if (a56.b(objF56)) {
                                objF56 = null;
                            }
                            lh7VarG51 = (lh7) objF56;
                            if (lh7VarG51 == null) {
                                lh7VarG51 = x78.G(iz5.d(cls23));
                            }
                            kdVar80 = new kd(lh7VarG51, ih7VarH24);
                        }
                        kd[] kdVarArr5116 = {kdVar77, kdVar79, kdVar80};
                        h56Var47 = (h56) j56.a().get(Object.class);
                        if (h56Var47 == null) {
                            x93VarS47 = un2.s(Object.class);
                            if (x93VarS47 == null) {
                                x93VarS47 = un2.w(Object.class, null);
                            }
                            h56 h56Var12115 = new h56(x93VarS47);
                            j56.a().put(Object.class, h56Var12115);
                            h56Var47 = h56Var12115;
                        }
                        ih0Var9.n(new u47("constructor", kdVarArr5116, h56Var47, new bp(this, 8)));
                        qd5 qd5Var2113 = new qd5(ih0Var9.m().a(), "id");
                        kd[] kdVarArr5117 = {new kd(qd5Var2113.c())};
                        h56Var48 = (h56) j56.a().get(String.class);
                        if (h56Var48 == null) {
                            x93VarS48 = un2.s(String.class);
                            if (x93VarS48 == null) {
                                x93VarS48 = un2.w(String.class, null);
                            }
                            h56 h56Var12116 = new h56(x93VarS48);
                            j56.a().put(String.class, h56Var12116);
                            h56Var48 = h56Var12116;
                        }
                        u47 u47Var2117 = new u47("get", kdVarArr5117, h56Var48, new pi(11));
                        u47Var2117.f(qd5Var2113.c());
                        u47Var2117.e();
                        qd5Var2113.a(u47Var2117);
                        ih0Var9.i().put("id", qd5Var2113);
                        qd5 qd5Var2114 = new qd5(ih0Var9.m().a(), "currentIndex");
                        kd[] kdVarArr5118 = {new kd(qd5Var2114.c())};
                        h56Var49 = (h56) j56.a().get(Integer.class);
                        if (h56Var49 == null) {
                            x93VarS49 = un2.s(Integer.class);
                            if (x93VarS49 == null) {
                                x93VarS49 = un2.w(Integer.class, null);
                            }
                            h56 h56Var12117 = new h56(x93VarS49);
                            j56.a().put(Integer.class, h56Var12117);
                            h56Var49 = h56Var12117;
                        }
                        u47 u47Var2118 = new u47("get", kdVarArr5118, h56Var49, new bp(this, 26));
                        u47Var2118.f(qd5Var2114.c());
                        u47Var2118.e();
                        qd5Var2114.a(u47Var2118);
                        ih0Var9.i().put("currentIndex", qd5Var2114);
                        qd5 qd5Var2115 = new qd5(ih0Var9.m().a(), "trackCount");
                        kd[] kdVarArr5119 = {new kd(qd5Var2115.c())};
                        h56Var50 = (h56) j56.a().get(Integer.class);
                        if (h56Var50 == null) {
                            x93VarS50 = un2.s(Integer.class);
                            if (x93VarS50 == null) {
                                x93VarS50 = un2.w(Integer.class, null);
                            }
                            h56 h56Var12118 = new h56(x93VarS50);
                            j56.a().put(Integer.class, h56Var12118);
                            h56Var50 = h56Var12118;
                        }
                        u47 u47Var2119 = new u47("get", kdVarArr5119, h56Var50, new bp(this, 27));
                        u47Var2119.f(qd5Var2115.c());
                        u47Var2119.e();
                        qd5Var2115.a(u47Var2119);
                        ih0Var9.i().put("trackCount", qd5Var2115);
                        qd5 qd5Var2116 = new qd5(ih0Var9.m().a(), "sources");
                        kd[] kdVarArr6110 = {new kd(qd5Var2116.c())};
                        h56Var51 = (h56) j56.a().get(List.class);
                        if (h56Var51 == null) {
                            x93VarS51 = un2.s(List.class);
                            if (x93VarS51 == null) {
                                x93VarS51 = un2.w(List.class, null);
                            }
                            h56 h56Var12119 = new h56(x93VarS51);
                            j56.a().put(List.class, h56Var12119);
                            h56Var51 = h56Var12119;
                        }
                        u47 u47Var3110 = new u47("get", kdVarArr6110, h56Var51, new pi(12));
                        u47Var3110.f(qd5Var2116.c());
                        u47Var3110.e();
                        qd5Var2116.a(u47Var3110);
                        ih0Var9.i().put("sources", qd5Var2116);
                        qd5 qd5Var2117 = new qd5(ih0Var9.m().a(), "playing");
                        kd[] kdVarArr6111 = {new kd(qd5Var2117.c())};
                        h56Var52 = (h56) j56.a().get(Boolean.class);
                        if (h56Var52 == null) {
                            x93VarS52 = un2.s(Boolean.class);
                            if (x93VarS52 == null) {
                                x93VarS52 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var13110 = new h56(x93VarS52);
                            j56.a().put(Boolean.class, h56Var13110);
                            h56Var52 = h56Var13110;
                        }
                        u47 u47Var3111 = new u47("get", kdVarArr6111, h56Var52, new bp(this, 28));
                        u47Var3111.f(qd5Var2117.c());
                        u47Var3111.e();
                        qd5Var2117.a(u47Var3111);
                        ih0Var9.i().put("playing", qd5Var2117);
                        qd5 qd5Var2118 = new qd5(ih0Var9.m().a(), "muted");
                        kd[] kdVarArr6112 = {new kd(qd5Var2118.c())};
                        h56Var53 = (h56) j56.a().get(Boolean.class);
                        if (h56Var53 == null) {
                            x93VarS53 = un2.s(Boolean.class);
                            if (x93VarS53 == null) {
                                x93VarS53 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var13111 = new h56(x93VarS53);
                            j56.a().put(Boolean.class, h56Var13111);
                            h56Var53 = h56Var13111;
                        }
                        u47 u47Var3112 = new u47("get", kdVarArr6112, h56Var53, new pi(13));
                        u47Var3112.f(qd5Var2118.c());
                        u47Var3112.e();
                        qd5Var2118.a(u47Var3112);
                        ih0Var9.i().put("muted", qd5Var2118);
                        kd kdVar13113 = new kd(qd5Var2118.c());
                        Map map6117 = od.a;
                        kdVar81 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
                        if (kdVar81 == null) {
                            try {
                                objF57 = new lh7(q40.H(kz4.l), sp.G);
                            } catch (Throwable th8116) {
                                objF57 = tn2.f(th8116);
                            }
                            if (a56.b(objF57)) {
                                objF57 = null;
                            }
                            lh7VarG52 = (lh7) objF57;
                            if (lh7VarG52 == null) {
                                lh7VarG52 = x78.G(iz5.b(Boolean.class));
                            }
                            kdVar81 = new kd(lh7VarG52, null);
                        }
                        kd[] kdVarArr6113 = {kdVar13113, kdVar81};
                        h56Var54 = (h56) j56.a().get(Unit.class);
                        if (h56Var54 == null) {
                            x93VarS54 = un2.s(Unit.class);
                            if (x93VarS54 == null) {
                                x93VarS54 = un2.w(Unit.class, null);
                            }
                            h56 h56Var13112 = new h56(x93VarS54);
                            j56.a().put(Unit.class, h56Var13112);
                            h56Var54 = h56Var13112;
                        }
                        String str10 = str;
                        u47 u47Var3113 = new u47(str10, kdVarArr6113, h56Var54, new pi(14));
                        u47Var3113.f(qd5Var2118.c());
                        u47Var3113.e();
                        qd5Var2118.b(u47Var3113);
                        qd5 qd5Var2119 = new qd5(ih0Var9.m().a(), "isLoaded");
                        kd[] kdVarArr6114 = {new kd(qd5Var2119.c())};
                        h56Var55 = (h56) j56.a().get(Boolean.class);
                        if (h56Var55 == null) {
                            x93VarS55 = un2.s(Boolean.class);
                            if (x93VarS55 == null) {
                                x93VarS55 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var13113 = new h56(x93VarS55);
                            j56.a().put(Boolean.class, h56Var13113);
                            h56Var55 = h56Var13113;
                        }
                        u47 u47Var3114 = new u47("get", kdVarArr6114, h56Var55, new bp(this, 29));
                        u47Var3114.f(qd5Var2119.c());
                        u47Var3114.e();
                        qd5Var2119.a(u47Var3114);
                        ih0Var9.i().put("isLoaded", qd5Var2119);
                        qd5 qd5Var314 = new qd5(ih0Var9.m().a(), "isBuffering");
                        kd[] kdVarArr6115 = {new kd(qd5Var314.c())};
                        h56Var56 = (h56) j56.a().get(Boolean.class);
                        if (h56Var56 == null) {
                            x93VarS56 = un2.s(Boolean.class);
                            if (x93VarS56 == null) {
                                x93VarS56 = un2.w(Boolean.class, null);
                            }
                            h56 h56Var13114 = new h56(x93VarS56);
                            j56.a().put(Boolean.class, h56Var13114);
                            h56Var56 = h56Var13114;
                        }
                        u47 u47Var3115 = new u47("get", kdVarArr6115, h56Var56, new tp(this, 0));
                        u47Var3115.f(qd5Var314.c());
                        u47Var3115.e();
                        qd5Var314.a(u47Var3115);
                        ih0Var9.i().put("isBuffering", qd5Var314);
                        String str11 = str3;
                        qd5 qd5Var315 = new qd5(ih0Var9.m().a(), str11);
                        kd[] kdVarArr6116 = {new kd(qd5Var315.c())};
                        h56Var57 = (h56) j56.a().get(Double.class);
                        if (h56Var57 == null) {
                            x93VarS57 = un2.s(Double.class);
                            if (x93VarS57 == null) {
                                x93VarS57 = un2.w(Double.class, null);
                            }
                            h56 h56Var13115 = new h56(x93VarS57);
                            j56.a().put(Double.class, h56Var13115);
                            h56Var57 = h56Var13115;
                        }
                        u47 u47Var3116 = new u47("get", kdVarArr6116, h56Var57, new tp(this, 1));
                        u47Var3116.f(qd5Var315.c());
                        u47Var3116.e();
                        qd5Var315.a(u47Var3116);
                        ih0Var9.i().put(str11, qd5Var315);
                        qd5 qd5Var316 = new qd5(ih0Var9.m().a(), "duration");
                        kd[] kdVarArr6117 = {new kd(qd5Var316.c())};
                        h56Var58 = (h56) j56.a().get(Double.class);
                        if (h56Var58 == null) {
                            x93VarS58 = un2.s(Double.class);
                            if (x93VarS58 == null) {
                                x93VarS58 = un2.w(Double.class, null);
                            }
                            h56 h56Var13116 = new h56(x93VarS58);
                            j56.a().put(Double.class, h56Var13116);
                            h56Var58 = h56Var13116;
                        }
                        u47 u47Var3117 = new u47("get", kdVarArr6117, h56Var58, new bp(this, 22));
                        u47Var3117.f(qd5Var316.c());
                        u47Var3117.e();
                        qd5Var316.a(u47Var3117);
                        ih0Var9.i().put("duration", qd5Var316);
                        qd5 qd5Var317 = new qd5(ih0Var9.m().a(), "volume");
                        kd[] kdVarArr6118 = {new kd(qd5Var317.c())};
                        h56Var59 = (h56) j56.a().get(Float.class);
                        if (h56Var59 == null) {
                            x93VarS59 = un2.s(Float.class);
                            if (x93VarS59 == null) {
                                x93VarS59 = un2.w(Float.class, null);
                            }
                            h56 h56Var13117 = new h56(x93VarS59);
                            j56.a().put(Float.class, h56Var13117);
                            h56Var59 = h56Var13117;
                        }
                        u47 u47Var3118 = new u47("get", kdVarArr6118, h56Var59, new bp(this, 23));
                        u47Var3118.f(qd5Var317.c());
                        u47Var3118.e();
                        qd5Var317.a(u47Var3118);
                        ih0Var9.i().put("volume", qd5Var317);
                        kd kdVar13114 = new kd(qd5Var317.c());
                        Map map6118 = od.a;
                        kdVar82 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
                        if (kdVar82 == null) {
                            try {
                                objF58 = new lh7(q40.H(kz4.f), sp.H);
                            } catch (Throwable th8117) {
                                objF58 = tn2.f(th8117);
                            }
                            if (a56.b(objF58)) {
                                objF58 = null;
                            }
                            lh7VarG53 = (lh7) objF58;
                            if (lh7VarG53 == null) {
                                lh7VarG53 = x78.G(iz5.b(Float.class));
                            }
                            kdVar82 = new kd(lh7VarG53, null);
                        }
                        kd[] kdVarArr6119 = {kdVar13114, kdVar82};
                        h56Var60 = (h56) j56.a().get(Unit.class);
                        if (h56Var60 == null) {
                            x93VarS60 = un2.s(Unit.class);
                            if (x93VarS60 == null) {
                                x93VarS60 = un2.w(Unit.class, null);
                            }
                            h56 h56Var13118 = new h56(x93VarS60);
                            j56.a().put(Unit.class, h56Var13118);
                            h56Var60 = h56Var13118;
                        }
                        u47 u47Var3119 = new u47(str10, kdVarArr6119, h56Var60, new pi(15));
                        u47Var3119.f(qd5Var317.c());
                        u47Var3119.e();
                        qd5Var317.b(u47Var3119);
                        qd5 qd5Var318 = new qd5(ih0Var9.m().a(), "playbackRate");
                        kd[] kdVarArr7110 = {new kd(qd5Var318.c())};
                        h56Var61 = (h56) j56.a().get(Float.class);
                        if (h56Var61 == null) {
                            x93VarS61 = un2.s(Float.class);
                            if (x93VarS61 == null) {
                                x93VarS61 = un2.w(Float.class, null);
                            }
                            h56 h56Var13119 = new h56(x93VarS61);
                            j56.a().put(Float.class, h56Var13119);
                            h56Var61 = h56Var13119;
                        }
                        u47 u47Var410 = new u47("get", kdVarArr7110, h56Var61, new bp(this, 24));
                        u47Var410.f(qd5Var318.c());
                        u47Var410.e();
                        qd5Var318.a(u47Var410);
                        ih0Var9.i().put("playbackRate", qd5Var318);
                        kd kdVar13115 = new kd(qd5Var318.c());
                        Map map6119 = od.a;
                        kdVar83 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
                        if (kdVar83 == null) {
                            try {
                                objF59 = new lh7(q40.H(kz4.e), sp.I);
                            } catch (Throwable th8118) {
                                objF59 = tn2.f(th8118);
                            }
                            if (a56.b(objF59)) {
                                objF59 = null;
                            }
                            lh7VarG54 = (lh7) objF59;
                            if (lh7VarG54 == null) {
                                lh7VarG54 = x78.G(iz5.d(cls19));
                            }
                            kdVar83 = new kd(lh7VarG54, null);
                        }
                        kd[] kdVarArr7111 = {kdVar13115, kdVar83};
                        h56Var62 = (h56) j56.a().get(Unit.class);
                        if (h56Var62 == null) {
                            x93VarS62 = un2.s(Unit.class);
                            if (x93VarS62 == null) {
                                x93VarS62 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14110 = new h56(x93VarS62);
                            j56.a().put(Unit.class, h56Var14110);
                            h56Var62 = h56Var14110;
                        }
                        u47 u47Var411 = new u47(str10, kdVarArr7111, h56Var62, new tp(this, 2));
                        u47Var411.f(qd5Var318.c());
                        u47Var411.e();
                        qd5Var318.b(u47Var411);
                        qd5 qd5Var319 = new qd5(ih0Var9.m().a(), "loop");
                        kd[] kdVarArr7112 = {new kd(qd5Var319.c())};
                        h56Var63 = (h56) j56.a().get(String.class);
                        if (h56Var63 == null) {
                            x93VarS63 = un2.s(String.class);
                            if (x93VarS63 == null) {
                                x93VarS63 = un2.w(String.class, null);
                            }
                            h56 h56Var14111 = new h56(x93VarS63);
                            j56.a().put(String.class, h56Var14111);
                            h56Var63 = h56Var14111;
                        }
                        u47 u47Var412 = new u47("get", kdVarArr7112, h56Var63, new pi(10));
                        u47Var412.f(qd5Var319.c());
                        u47Var412.e();
                        qd5Var319.a(u47Var412);
                        ih0Var9.i().put("loop", qd5Var319);
                        kd kdVar13116 = new kd(qd5Var319.c());
                        Map map7110 = od.a;
                        kdVar84 = (kd) od.a().get(new Pair(iz5.a(cls23), Boolean.FALSE));
                        if (kdVar84 == null) {
                            try {
                                objF84 = new lh7(q40.H(kz4.a(cls23, false, null)), sp.J);
                            } catch (Throwable th8119) {
                                objF84 = tn2.f(th8119);
                            }
                            if (a56.b(objF84)) {
                                objF84 = null;
                            }
                            lh7VarG79 = (lh7) objF84;
                            if (lh7VarG79 == null) {
                                lh7VarG79 = x78.G(iz5.d(cls23));
                            }
                            kdVar84 = new kd(lh7VarG79, null);
                        }
                        kd[] kdVarArr7113 = {kdVar13116, kdVar84};
                        h56Var64 = (h56) j56.a().get(Unit.class);
                        if (h56Var64 == null) {
                            x93VarS64 = un2.s(Unit.class);
                            if (x93VarS64 == null) {
                                x93VarS64 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14112 = new h56(x93VarS64);
                            j56.a().put(Unit.class, h56Var14112);
                            h56Var64 = h56Var14112;
                        }
                        u47 u47Var413 = new u47(str10, kdVarArr7113, h56Var64, new tp(this, 3));
                        u47Var413.f(qd5Var319.c());
                        u47Var413.e();
                        qd5Var319.b(u47Var413);
                        qd5 qd5Var3110 = new qd5(ih0Var9.m().a(), "currentStatus");
                        kd[] kdVarArr7114 = {new kd(qd5Var3110.c())};
                        h56Var65 = (h56) j56.a().get(Map.class);
                        if (h56Var65 == null) {
                            x93VarS65 = un2.s(Map.class);
                            if (x93VarS65 == null) {
                                x93VarS65 = un2.w(Map.class, null);
                            }
                            h56 h56Var14113 = new h56(x93VarS65);
                            j56.a().put(Map.class, h56Var14113);
                            h56Var65 = h56Var14113;
                        }
                        u47 u47Var414 = new u47("get", kdVarArr7114, h56Var65, new bp(this, 25));
                        u47Var414.f(qd5Var3110.c());
                        u47Var414.e();
                        qd5Var3110.a(u47Var414);
                        ih0Var9.i().put("currentStatus", qd5Var3110);
                        ih7VarH25 = ih0Var9.h();
                        Map map7111 = od.a;
                        kdVar85 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar85 == null) {
                            try {
                                objF83 = new lh7(q40.H(kz4.a(cls21, false, null)), op.V);
                            } catch (Throwable th9110) {
                                objF83 = tn2.f(th9110);
                            }
                            if (a56.b(objF83)) {
                                objF83 = null;
                            }
                            lh7VarG78 = (lh7) objF83;
                            if (lh7VarG78 == null) {
                                lh7VarG78 = x78.G(iz5.d(cls21));
                            }
                            kdVar85 = new kd(lh7VarG78, ih7VarH25);
                        }
                        kd[] kdVarArr7115 = {kdVar85};
                        h56Var66 = (h56) j56.a().get(Unit.class);
                        if (h56Var66 == null) {
                            x93VarS66 = un2.s(Unit.class);
                            if (x93VarS66 == null) {
                                x93VarS66 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14114 = new h56(x93VarS66);
                            j56.a().put(Unit.class, h56Var14114);
                            h56Var66 = h56Var14114;
                        }
                        ih0Var9.j().put("play", new u47("play", kdVarArr7115, h56Var66, new bp(this, 15)));
                        ih7VarH26 = ih0Var9.h();
                        Map map7112 = od.a;
                        kdVar86 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar86 == null) {
                            try {
                                objF82 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.C);
                            } catch (Throwable th9111) {
                                objF82 = tn2.f(th9111);
                            }
                            if (a56.b(objF82)) {
                                objF82 = null;
                            }
                            lh7VarG77 = (lh7) objF82;
                            if (lh7VarG77 == null) {
                                lh7VarG77 = x78.G(iz5.d(cls21));
                            }
                            kdVar86 = new kd(lh7VarG77, ih7VarH26);
                        }
                        kd[] kdVarArr7116 = {kdVar86};
                        h56Var67 = (h56) j56.a().get(Unit.class);
                        if (h56Var67 == null) {
                            x93VarS67 = un2.s(Unit.class);
                            if (x93VarS67 == null) {
                                x93VarS67 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14115 = new h56(x93VarS67);
                            j56.a().put(Unit.class, h56Var14115);
                            h56Var67 = h56Var14115;
                        }
                        String str12 = str2;
                        ih0Var9.j().put(str12, new u47(str12, kdVarArr7116, h56Var67, new bp(this, 19)));
                        ih7VarH27 = ih0Var9.h();
                        Map map7113 = od.a;
                        kdVar87 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar87 == null) {
                            try {
                                objF81 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.D);
                            } catch (Throwable th9112) {
                                objF81 = tn2.f(th9112);
                            }
                            if (a56.b(objF81)) {
                                objF81 = null;
                            }
                            lh7VarG76 = (lh7) objF81;
                            if (lh7VarG76 == null) {
                                lh7VarG76 = x78.G(iz5.d(cls21));
                            }
                            kdVar87 = new kd(lh7VarG76, ih7VarH27);
                        }
                        kd[] kdVarArr7117 = {kdVar87};
                        h56Var68 = (h56) j56.a().get(Unit.class);
                        if (h56Var68 == null) {
                            x93VarS68 = un2.s(Unit.class);
                            if (x93VarS68 == null) {
                                x93VarS68 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14116 = new h56(x93VarS68);
                            j56.a().put(Unit.class, h56Var14116);
                            h56Var68 = h56Var14116;
                        }
                        ih0Var9.j().put("next", new u47("next", kdVarArr7117, h56Var68, new bp(this, 20)));
                        ih7VarH28 = ih0Var9.h();
                        Map map7114 = od.a;
                        kdVar88 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar88 == null) {
                            try {
                                objF80 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.E);
                            } catch (Throwable th9113) {
                                objF80 = tn2.f(th9113);
                            }
                            if (a56.b(objF80)) {
                                objF80 = null;
                            }
                            lh7VarG75 = (lh7) objF80;
                            if (lh7VarG75 == null) {
                                lh7VarG75 = x78.G(iz5.d(cls21));
                            }
                            kdVar88 = new kd(lh7VarG75, ih7VarH28);
                        }
                        kd[] kdVarArr7118 = {kdVar88};
                        h56Var69 = (h56) j56.a().get(Unit.class);
                        if (h56Var69 == null) {
                            x93VarS69 = un2.s(Unit.class);
                            if (x93VarS69 == null) {
                                x93VarS69 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14117 = new h56(x93VarS69);
                            j56.a().put(Unit.class, h56Var14117);
                            h56Var69 = h56Var14117;
                        }
                        ih0Var9.j().put("previous", new u47("previous", kdVarArr7118, h56Var69, new bp(this, 21)));
                        ih7VarH29 = ih0Var9.h();
                        Map map7115 = od.a;
                        kdVar89 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar89 != null) {
                            kdVar90 = kdVar89;
                        } else {
                            try {
                                objF60 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.F);
                            } catch (Throwable th9114) {
                                objF60 = tn2.f(th9114);
                            }
                            if (a56.b(objF60)) {
                                objF60 = null;
                            }
                            lh7VarG55 = (lh7) objF60;
                            if (lh7VarG55 == null) {
                                lh7VarG55 = x78.G(iz5.d(cls21));
                            }
                            kdVar90 = new kd(lh7VarG55, ih7VarH29);
                        }
                        Map map7116 = od.a;
                        kdVar91 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar91 == null) {
                            try {
                                objF61 = new lh7(q40.H(kz4.a), op.O);
                            } catch (Throwable th9115) {
                                objF61 = tn2.f(th9115);
                            }
                            if (a56.b(objF61)) {
                                objF61 = null;
                            }
                            lh7VarG56 = (lh7) objF61;
                            if (lh7VarG56 == null) {
                                lh7VarG56 = x78.G(iz5.d(cls31));
                            }
                            kdVar91 = new kd(lh7VarG56, ih7VarH29);
                        }
                        kd[] kdVarArr7119 = {kdVar90, kdVar91};
                        h56Var70 = (h56) j56.a().get(Unit.class);
                        if (h56Var70 == null) {
                            x93VarS70 = un2.s(Unit.class);
                            if (x93VarS70 == null) {
                                x93VarS70 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14118 = new h56(x93VarS70);
                            j56.a().put(Unit.class, h56Var14118);
                            h56Var70 = h56Var14118;
                        }
                        ih0Var9.j().put("skipTo", new u47("skipTo", kdVarArr7119, h56Var70, new bp(this, 9)));
                        ih7VarH30 = ih0Var9.h();
                        Map map7117 = od.a;
                        kdVar92 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar92 != null) {
                            kdVar93 = kdVar92;
                        } else {
                            try {
                                objF62 = new lh7(q40.H(kz4.a(cls21, false, null)), op.J);
                            } catch (Throwable th9116) {
                                objF62 = tn2.f(th9116);
                            }
                            if (a56.b(objF62)) {
                                objF62 = null;
                            }
                            lh7VarG57 = (lh7) objF62;
                            if (lh7VarG57 == null) {
                                lh7VarG57 = x78.G(iz5.d(cls21));
                            }
                            kdVar93 = new kd(lh7VarG57, ih7VarH30);
                        }
                        Map map7118 = od.a;
                        kdVar94 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
                        if (kdVar94 == null) {
                            try {
                                objF63 = new lh7(q40.H(kz4.g), op.K);
                            } catch (Throwable th9117) {
                                objF63 = tn2.f(th9117);
                            }
                            if (a56.b(objF63)) {
                                objF63 = null;
                            }
                            lh7VarG58 = (lh7) objF63;
                            if (lh7VarG58 == null) {
                                lh7VarG58 = x78.G(iz5.d(cls20));
                            }
                            kdVar94 = new kd(lh7VarG58, ih7VarH30);
                        }
                        kdVarArr4 = new kd[]{kdVar93, kdVar94};
                        piVar2 = new pi(9);
                        if (t73.d(Unit.class, cls31)) {
                            imVar10 = new j30("seekTo", kdVarArr4, piVar2, 3);
                            cls24 = cls14;
                        } else {
                            cls24 = cls14;
                            if (t73.d(Unit.class, cls24)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 0);
                            } else if (t73.d(Unit.class, cls20)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 1);
                            } else if (t73.d(Unit.class, cls19)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 2);
                            } else if (t73.d(Unit.class, String.class)) {
                                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 4);
                            } else {
                                imVar10 = new im("seekTo", kdVarArr4, piVar2, 1);
                            }
                        }
                        ih0Var9.f().put("seekTo", imVar10);
                        imVar10.g();
                        ih7VarH31 = ih0Var9.h();
                        Map map7119 = od.a;
                        kdVar95 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar95 != null) {
                            kdVar96 = kdVar95;
                        } else {
                            try {
                                objF64 = new lh7(q40.H(kz4.a(cls21, false, null)), op.P);
                            } catch (Throwable th9118) {
                                objF64 = tn2.f(th9118);
                            }
                            if (a56.b(objF64)) {
                                objF64 = null;
                            }
                            lh7VarG59 = (lh7) objF64;
                            if (lh7VarG59 == null) {
                                lh7VarG59 = x78.G(iz5.d(cls21));
                            }
                            kdVar96 = new kd(lh7VarG59, ih7VarH31);
                        }
                        Map map8110 = od.a;
                        kdVar97 = (kd) od.a().get(new Pair(iz5.a(cls22), Boolean.FALSE));
                        if (kdVar97 != null) {
                            cls25 = cls22;
                        } else {
                            try {
                                cls25 = cls22;
                                try {
                                    objF65 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.Q);
                                } catch (Throwable th9119) {
                                    th9 = th9119;
                                    objF65 = tn2.f(th9);
                                }
                            } catch (Throwable th10110) {
                                th9 = th10110;
                                cls25 = cls22;
                            }
                            if (a56.b(objF65)) {
                                objF65 = null;
                            }
                            lh7VarG60 = (lh7) objF65;
                            if (lh7VarG60 == null) {
                                lh7VarG60 = x78.G(iz5.d(cls25));
                            }
                            kdVar97 = new kd(lh7VarG60, ih7VarH31);
                        }
                        kd[] kdVarArr816 = {kdVar96, kdVar97};
                        h56Var71 = (h56) j56.a().get(Unit.class);
                        if (h56Var71 == null) {
                            x93VarS71 = un2.s(Unit.class);
                            if (x93VarS71 == null) {
                                x93VarS71 = un2.w(Unit.class, null);
                            }
                            h56 h56Var14119 = new h56(x93VarS71);
                            j56.a().put(Unit.class, h56Var14119);
                            h56Var71 = h56Var14119;
                        }
                        ih0Var9.j().put("add", new u47("add", kdVarArr816, h56Var71, new bp(this, 10)));
                        ih7VarH32 = ih0Var9.h();
                        Map map8111 = od.a;
                        kdVar98 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar98 != null) {
                            kdVar99 = kdVar98;
                        } else {
                            try {
                                objF66 = new lh7(q40.H(kz4.a(cls21, false, null)), op.R);
                            } catch (Throwable th10111) {
                                objF66 = tn2.f(th10111);
                            }
                            if (a56.b(objF66)) {
                                objF66 = null;
                            }
                            lh7VarG61 = (lh7) objF66;
                            if (lh7VarG61 == null) {
                                lh7VarG61 = x78.G(iz5.d(cls21));
                            }
                            kdVar99 = new kd(lh7VarG61, ih7VarH32);
                        }
                        Map map8112 = od.a;
                        kdVar100 = (kd) od.a().get(new Pair(iz5.a(cls25), Boolean.FALSE));
                        if (kdVar100 != null) {
                            kdVar101 = kdVar100;
                        } else {
                            try {
                                objF67 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.S);
                            } catch (Throwable th10112) {
                                objF67 = tn2.f(th10112);
                            }
                            if (a56.b(objF67)) {
                                objF67 = null;
                            }
                            lh7VarG62 = (lh7) objF67;
                            if (lh7VarG62 == null) {
                                lh7VarG62 = x78.G(iz5.d(cls25));
                            }
                            kdVar101 = new kd(lh7VarG62, ih7VarH32);
                        }
                        Map map8113 = od.a;
                        kdVar102 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar102 == null) {
                            try {
                                objF68 = new lh7(q40.H(kz4.a), op.T);
                            } catch (Throwable th10113) {
                                objF68 = tn2.f(th10113);
                            }
                            if (a56.b(objF68)) {
                                objF68 = null;
                            }
                            lh7VarG63 = (lh7) objF68;
                            if (lh7VarG63 == null) {
                                lh7VarG63 = x78.G(iz5.d(cls31));
                            }
                            kdVar102 = new kd(lh7VarG63, ih7VarH32);
                        }
                        kd[] kdVarArr817 = {kdVar99, kdVar101, kdVar102};
                        h56Var72 = (h56) j56.a().get(Unit.class);
                        if (h56Var72 == null) {
                            x93VarS72 = un2.s(Unit.class);
                            if (x93VarS72 == null) {
                                x93VarS72 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1514 = new h56(x93VarS72);
                            j56.a().put(Unit.class, h56Var1514);
                            h56Var72 = h56Var1514;
                        }
                        ih0Var9.j().put("insert", new u47("insert", kdVarArr817, h56Var72, new bp(this, 11)));
                        ih7VarH33 = ih0Var9.h();
                        Map map8114 = od.a;
                        kdVar103 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar103 != null) {
                            kdVar104 = kdVar103;
                        } else {
                            try {
                                objF69 = new lh7(q40.H(kz4.a(cls21, false, null)), op.U);
                            } catch (Throwable th10114) {
                                objF69 = tn2.f(th10114);
                            }
                            if (a56.b(objF69)) {
                                objF69 = null;
                            }
                            lh7VarG64 = (lh7) objF69;
                            if (lh7VarG64 == null) {
                                lh7VarG64 = x78.G(iz5.d(cls21));
                            }
                            kdVar104 = new kd(lh7VarG64, ih7VarH33);
                        }
                        Map map8115 = od.a;
                        kdVar105 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
                        if (kdVar105 == null) {
                            try {
                                objF70 = new lh7(q40.H(kz4.a), op.W);
                            } catch (Throwable th10115) {
                                objF70 = tn2.f(th10115);
                            }
                            if (a56.b(objF70)) {
                                objF70 = null;
                            }
                            lh7VarG65 = (lh7) objF70;
                            if (lh7VarG65 == null) {
                                lh7VarG65 = x78.G(iz5.d(cls31));
                            }
                            kdVar105 = new kd(lh7VarG65, ih7VarH33);
                        }
                        kd[] kdVarArr818 = {kdVar104, kdVar105};
                        h56Var73 = (h56) j56.a().get(Unit.class);
                        if (h56Var73 == null) {
                            x93VarS73 = un2.s(Unit.class);
                            if (x93VarS73 == null) {
                                x93VarS73 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1515 = new h56(x93VarS73);
                            j56.a().put(Unit.class, h56Var1515);
                            h56Var73 = h56Var1515;
                        }
                        ih0Var9.j().put("remove", new u47("remove", kdVarArr818, h56Var73, new bp(this, 12)));
                        ih7VarH34 = ih0Var9.h();
                        Map map8116 = od.a;
                        kdVar106 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar106 == null) {
                            try {
                                objF79 = new lh7(q40.H(kz4.a(cls21, false, null)), op.X);
                            } catch (Throwable th10116) {
                                objF79 = tn2.f(th10116);
                            }
                            if (a56.b(objF79)) {
                                objF79 = null;
                            }
                            lh7VarG74 = (lh7) objF79;
                            if (lh7VarG74 == null) {
                                lh7VarG74 = x78.G(iz5.d(cls21));
                            }
                            kdVar106 = new kd(lh7VarG74, ih7VarH34);
                        }
                        kd[] kdVarArr819 = {kdVar106};
                        h56Var74 = (h56) j56.a().get(Unit.class);
                        if (h56Var74 == null) {
                            x93VarS74 = un2.s(Unit.class);
                            if (x93VarS74 == null) {
                                x93VarS74 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1516 = new h56(x93VarS74);
                            j56.a().put(Unit.class, h56Var1516);
                            h56Var74 = h56Var1516;
                        }
                        ih0Var9.j().put("clear", new u47("clear", kdVarArr819, h56Var74, new bp(this, 13)));
                        ih7VarH35 = ih0Var9.h();
                        Map map8117 = od.a;
                        kdVar107 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar107 != null) {
                            kdVar108 = kdVar107;
                        } else {
                            try {
                                objF71 = new lh7(q40.H(kz4.a(cls21, false, null)), op.Y);
                            } catch (Throwable th10117) {
                                objF71 = tn2.f(th10117);
                            }
                            if (a56.b(objF71)) {
                                objF71 = null;
                            }
                            lh7VarG66 = (lh7) objF71;
                            if (lh7VarG66 == null) {
                                lh7VarG66 = x78.G(iz5.d(cls21));
                            }
                            kdVar108 = new kd(lh7VarG66, ih7VarH35);
                        }
                        Map map8118 = od.a;
                        kdVar109 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
                        if (kdVar109 != null) {
                            kdVar110 = kdVar109;
                        } else {
                            try {
                                objF72 = new lh7(q40.H(kz4.k), op.Z);
                            } catch (Throwable th10118) {
                                objF72 = tn2.f(th10118);
                            }
                            if (a56.b(objF72)) {
                                objF72 = null;
                            }
                            lh7VarG67 = (lh7) objF72;
                            if (lh7VarG67 == null) {
                                lh7VarG67 = x78.G(iz5.d(cls24));
                            }
                            kdVar110 = new kd(lh7VarG67, ih7VarH35);
                        }
                        Map map8119 = od.a;
                        kdVar111 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
                        if (kdVar111 != null) {
                            kdVar112 = kdVar111;
                            cls26 = cls8;
                        } else {
                            try {
                                cls26 = cls8;
                                try {
                                    objF73 = new lh7(q40.H(kz4.a(cls26, true, gd4.a)), op.a0);
                                } catch (Throwable th10119) {
                                    th10 = th10119;
                                    objF73 = tn2.f(th10);
                                }
                            } catch (Throwable th1115) {
                                th10 = th1115;
                                cls26 = cls8;
                            }
                            if (a56.b(objF73)) {
                                objF73 = null;
                            }
                            lh7VarG68 = (lh7) objF73;
                            if (lh7VarG68 == null) {
                                lh7VarG68 = x78.G(iz5.b(cls26));
                            }
                            kdVar112 = new kd(lh7VarG68, ih7VarH35);
                        }
                        Map map910 = od.a;
                        kdVar113 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
                        if (kdVar113 == null) {
                            try {
                                cls27 = cls29;
                                try {
                                    objF74 = new lh7(q40.H(kz4.a(cls27, true, so.a)), op.b0);
                                } catch (Throwable th1116) {
                                    th11 = th1116;
                                    objF74 = tn2.f(th11);
                                }
                            } catch (Throwable th1117) {
                                th11 = th1117;
                                cls27 = cls29;
                            }
                            if (a56.b(objF74)) {
                                objF74 = null;
                            }
                            lh7VarG69 = (lh7) objF74;
                            if (lh7VarG69 == null) {
                                lh7VarG69 = x78.G(iz5.b(cls27));
                            }
                            kdVar113 = new kd(lh7VarG69, ih7VarH35);
                        }
                        kd[] kdVarArr8110 = {kdVar108, kdVar110, kdVar112, kdVar113};
                        h56Var75 = (h56) j56.a().get(Unit.class);
                        if (h56Var75 == null) {
                            x93VarS75 = un2.s(Unit.class);
                            if (x93VarS75 == null) {
                                x93VarS75 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1517 = new h56(x93VarS75);
                            j56.a().put(Unit.class, h56Var1517);
                            h56Var75 = h56Var1517;
                        }
                        ih0Var9.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr8110, h56Var75, new bp(this, 14)));
                        ih7VarH36 = ih0Var9.h();
                        Map map911 = od.a;
                        kdVar114 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar114 != null) {
                            kdVar115 = kdVar114;
                        } else {
                            try {
                                objF75 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.y);
                            } catch (Throwable th1118) {
                                objF75 = tn2.f(th1118);
                            }
                            if (a56.b(objF75)) {
                                objF75 = null;
                            }
                            lh7VarG70 = (lh7) objF75;
                            if (lh7VarG70 == null) {
                                lh7VarG70 = x78.G(iz5.d(cls21));
                            }
                            kdVar115 = new kd(lh7VarG70, ih7VarH36);
                        }
                        Map map912 = od.a;
                        kdVar116 = (kd) od.a().get(new Pair(iz5.a(cls26), Boolean.FALSE));
                        if (kdVar116 == null) {
                            try {
                                objF76 = new lh7(q40.H(kz4.a(cls26, false, gd4.a)), sp.z);
                            } catch (Throwable th1119) {
                                objF76 = tn2.f(th1119);
                            }
                            if (a56.b(objF76)) {
                                objF76 = null;
                            }
                            lh7VarG71 = (lh7) objF76;
                            if (lh7VarG71 == null) {
                                lh7VarG71 = x78.G(iz5.d(cls26));
                            }
                            kdVar116 = new kd(lh7VarG71, ih7VarH36);
                        }
                        kd[] kdVarArr8111 = {kdVar115, kdVar116};
                        h56Var76 = (h56) j56.a().get(Unit.class);
                        if (h56Var76 == null) {
                            x93VarS76 = un2.s(Unit.class);
                            if (x93VarS76 == null) {
                                x93VarS76 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1518 = new h56(x93VarS76);
                            j56.a().put(Unit.class, h56Var1518);
                            h56Var76 = h56Var1518;
                        }
                        ih0Var9.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr8111, h56Var76, new bp(this, 16)));
                        ih7VarH37 = ih0Var9.h();
                        Map map913 = od.a;
                        kdVar117 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar117 == null) {
                            try {
                                objF78 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.A);
                            } catch (Throwable th11110) {
                                objF78 = tn2.f(th11110);
                            }
                            if (a56.b(objF78)) {
                                objF78 = null;
                            }
                            lh7VarG73 = (lh7) objF78;
                            if (lh7VarG73 == null) {
                                lh7VarG73 = x78.G(iz5.d(cls21));
                            }
                            kdVar117 = new kd(lh7VarG73, ih7VarH37);
                        }
                        kd[] kdVarArr8112 = {kdVar117};
                        h56Var77 = (h56) j56.a().get(Unit.class);
                        if (h56Var77 == null) {
                            x93VarS77 = un2.s(Unit.class);
                            if (x93VarS77 == null) {
                                x93VarS77 = un2.w(Unit.class, null);
                            }
                            h56 h56Var1519 = new h56(x93VarS77);
                            j56.a().put(Unit.class, h56Var1519);
                            h56Var77 = h56Var1519;
                        }
                        ih0Var9.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr8112, h56Var77, new bp(this, 17)));
                        ih7VarH38 = ih0Var9.h();
                        Map map914 = od.a;
                        kdVar118 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
                        if (kdVar118 == null) {
                            try {
                                objF77 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.B);
                            } catch (Throwable th11111) {
                                objF77 = tn2.f(th11111);
                            }
                            if (a56.b(objF77)) {
                                objF77 = null;
                            }
                            lh7VarG72 = (lh7) objF77;
                            if (lh7VarG72 == null) {
                                lh7VarG72 = x78.G(iz5.d(cls21));
                            }
                            kdVar118 = new kd(lh7VarG72, ih7VarH38);
                        }
                        kd[] kdVarArr8113 = {kdVar118};
                        h56Var78 = (h56) j56.a().get(Unit.class);
                        if (h56Var78 == null) {
                            x93VarS78 = un2.s(Unit.class);
                            if (x93VarS78 == null) {
                                x93VarS78 = un2.w(Unit.class, null);
                            }
                            h56 h56Var15110 = new h56(x93VarS78);
                            j56.a().put(Unit.class, h56Var15110);
                            h56Var78 = h56Var15110;
                        }
                        ih0Var9.j().put("destroy", new u47("destroy", kdVarArr8113, h56Var78, new bp(this, 18)));
                        lf4Var.n().add(ih0Var9.l());
                        mf4 mf4VarM3 = lf4Var.m();
                        xq7.w();
                        return mf4VarM3;
                    }
                } catch (Throwable th1120) {
                    th2 = th1120;
                    cls3 = expo.modules.audio.Metadata.class;
                }
                if (a56.b(objF23)) {
                    objF23 = null;
                }
                lh7VarG18 = (lh7) objF23;
                if (lh7VarG18 == null) {
                    lh7VarG18 = x78.G(iz5.b(cls3));
                }
                kdVar24 = new kd(lh7VarG18, ih7VarH5);
            }
            kd kdVar13117 = kdVar24;
            Map map2114 = od.a;
            cls4 = cls;
            kdVar25 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
            if (kdVar25 == null) {
                try {
                    try {
                        em5 em5VarH7 = q40.H(kz4.a(cls29, true, so.a));
                        cls29 = cls29;
                        objF24 = new lh7(em5VarH7, sp.U);
                    } catch (Throwable th3111) {
                        th3 = th3111;
                        cls29 = cls29;
                        objF24 = tn2.f(th3);
                    }
                } catch (Throwable th41110) {
                    th3 = th41110;
                }
                if (a56.b(objF24)) {
                    objF24 = null;
                }
                lh7VarG19 = (lh7) objF24;
                if (lh7VarG19 == null) {
                    lh7VarG19 = x78.G(iz5.b(cls29));
                }
                kdVar25 = new kd(lh7VarG19, ih7VarH5);
            }
            kd[] kdVarArr3118 = {kdVar21, kdVar23, kdVar13117, kdVar25};
            h56Var23 = (h56) j56.a().get(Unit.class);
            if (h56Var23 == null) {
                x93VarS23 = un2.s(Unit.class);
                if (x93VarS23 == null) {
                    x93VarS23 = un2.w(Unit.class, null);
                }
                h56 h56Var10119 = new h56(x93VarS23);
                j56.a().put(Unit.class, h56Var10119);
                h56Var23 = h56Var10119;
            }
            ih0Var7.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr3118, h56Var23, new tp(this, 5)));
            ih7VarH6 = ih0Var7.h();
            Map map2115 = od.a;
            kdVar26 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar26 != null) {
                kdVar27 = kdVar26;
            } else {
                try {
                    objF25 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.V);
                } catch (Throwable th41111) {
                    objF25 = tn2.f(th41111);
                }
                if (a56.b(objF25)) {
                    objF25 = null;
                }
                lh7VarG20 = (lh7) objF25;
                if (lh7VarG20 == null) {
                    lh7VarG20 = x78.G(iz5.d(cls2));
                }
                kdVar27 = new kd(lh7VarG20, ih7VarH6);
            }
            Map map2116 = od.a;
            kdVar28 = (kd) od.a().get(new Pair(iz5.a(cls3), Boolean.FALSE));
            if (kdVar28 == null) {
                try {
                    objF26 = new lh7(q40.H(kz4.a(cls3, false, gd4.a)), sp.W);
                } catch (Throwable th41112) {
                    objF26 = tn2.f(th41112);
                }
                if (a56.b(objF26)) {
                    objF26 = null;
                }
                lh7VarG21 = (lh7) objF26;
                if (lh7VarG21 == null) {
                    lh7VarG21 = x78.G(iz5.d(cls3));
                }
                kdVar28 = new kd(lh7VarG21, ih7VarH6);
            }
            kd[] kdVarArr3119 = {kdVar27, kdVar28};
            h56Var24 = (h56) j56.a().get(Unit.class);
            if (h56Var24 == null) {
                x93VarS24 = un2.s(Unit.class);
                if (x93VarS24 == null) {
                    x93VarS24 = un2.w(Unit.class, null);
                }
                h56 h56Var101110 = new h56(x93VarS24);
                j56.a().put(Unit.class, h56Var101110);
                h56Var24 = h56Var101110;
            }
            ih0Var7.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr3119, h56Var24, new tp(this, 6)));
            ih7VarH7 = ih0Var7.h();
            Map map2117 = od.a;
            kdVar29 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar29 == null) {
                try {
                    objF92 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.X);
                } catch (Throwable th41113) {
                    objF92 = tn2.f(th41113);
                }
                if (a56.b(objF92)) {
                    objF92 = null;
                }
                lh7VarG87 = (lh7) objF92;
                if (lh7VarG87 == null) {
                    lh7VarG87 = x78.G(iz5.d(cls2));
                }
                kdVar29 = new kd(lh7VarG87, ih7VarH7);
            }
            kd[] kdVarArr31110 = {kdVar29};
            h56Var25 = (h56) j56.a().get(Unit.class);
            if (h56Var25 == null) {
                x93VarS25 = un2.s(Unit.class);
                if (x93VarS25 == null) {
                    x93VarS25 = un2.w(Unit.class, null);
                }
                h56 h56Var101111 = new h56(x93VarS25);
                j56.a().put(Unit.class, h56Var101111);
                h56Var25 = h56Var101111;
            }
            ih0Var7.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr31110, h56Var25, new tp(this, 7)));
            ih7VarH8 = ih0Var7.h();
            Map map31110 = od.a;
            kdVar30 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar30 != null) {
                kdVar31 = kdVar30;
            } else {
                try {
                    objF27 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.Y);
                } catch (Throwable th41114) {
                    objF27 = tn2.f(th41114);
                }
                if (a56.b(objF27)) {
                    objF27 = null;
                }
                lh7VarG22 = (lh7) objF27;
                if (lh7VarG22 == null) {
                    lh7VarG22 = x78.G(iz5.d(cls2));
                }
                kdVar31 = new kd(lh7VarG22, ih7VarH8);
            }
            Map map31111 = od.a;
            kdVar32 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar32 == null) {
                try {
                    objF28 = new lh7(q40.H(kz4.k), sp.Z);
                } catch (Throwable th41115) {
                    objF28 = tn2.f(th41115);
                }
                if (a56.b(objF28)) {
                    objF28 = null;
                }
                lh7VarG23 = (lh7) objF28;
                if (lh7VarG23 == null) {
                    lh7VarG23 = x78.G(iz5.d(cls32));
                }
                kdVar32 = new kd(lh7VarG23, ih7VarH8);
            }
            kd[] kdVarArr31111 = {kdVar31, kdVar32};
            h56Var26 = (h56) j56.a().get(Unit.class);
            if (h56Var26 == null) {
                x93VarS26 = un2.s(Unit.class);
                if (x93VarS26 == null) {
                    x93VarS26 = un2.w(Unit.class, null);
                }
                h56 h56Var101112 = new h56(x93VarS26);
                j56.a().put(Unit.class, h56Var101112);
                h56Var26 = h56Var101112;
            }
            ih0Var7.j().put("setAudioSamplingEnabled", new u47("setAudioSamplingEnabled", kdVarArr31111, h56Var26, new tp(this, 8)));
            ih7VarH9 = ih0Var7.h();
            Map map31112 = od.a;
            kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar33 != null) {
                kdVar34 = kdVar33;
            } else {
                try {
                    objF29 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.K);
                } catch (Throwable th41116) {
                    objF29 = tn2.f(th41116);
                }
                if (a56.b(objF29)) {
                    objF29 = null;
                }
                lh7VarG24 = (lh7) objF29;
                if (lh7VarG24 == null) {
                    lh7VarG24 = x78.G(iz5.d(cls2));
                }
                kdVar34 = new kd(lh7VarG24, ih7VarH9);
            }
            Map map31113 = od.a;
            kdVar35 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar35 != null) {
                kdVar36 = kdVar35;
            } else {
                try {
                    objF30 = new lh7(q40.H(kz4.g), sp.L);
                } catch (Throwable th41117) {
                    objF30 = tn2.f(th41117);
                }
                if (a56.b(objF30)) {
                    objF30 = null;
                }
                lh7VarG25 = (lh7) objF30;
                if (lh7VarG25 == null) {
                    lh7VarG25 = x78.G(iz5.d(cls33));
                }
                kdVar36 = new kd(lh7VarG25, ih7VarH9);
            }
            Map map31114 = od.a;
            kdVar37 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
            if (kdVar37 != null) {
                kdVar38 = kdVar37;
            } else {
                try {
                    objF31 = new lh7(q40.H(kz4.h), sp.M);
                } catch (Throwable th41118) {
                    objF31 = tn2.f(th41118);
                }
                if (a56.b(objF31)) {
                    objF31 = null;
                }
                lh7VarG26 = (lh7) objF31;
                if (lh7VarG26 == null) {
                    lh7VarG26 = x78.G(iz5.b(Double.class));
                }
                kdVar38 = new kd(lh7VarG26, ih7VarH9);
            }
            Map map31115 = od.a;
            kdVar39 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.TRUE));
            if (kdVar39 == null) {
                try {
                    objF32 = new lh7(q40.H(kz4.h), sp.N);
                } catch (Throwable th41119) {
                    objF32 = tn2.f(th41119);
                }
                if (a56.b(objF32)) {
                    objF32 = null;
                }
                lh7VarG27 = (lh7) objF32;
                if (lh7VarG27 == null) {
                    lh7VarG27 = x78.G(iz5.b(Double.class));
                }
                kdVar39 = new kd(lh7VarG27, ih7VarH9);
            }
            kdVarArr = new kd[]{kdVar34, kdVar36, kdVar38, kdVar39};
            piVar = new pi(16);
            if (t73.d(Unit.class, cls31)) {
                imVar6 = new j30("seekTo", kdVarArr, piVar, 3);
                cls7 = cls30;
                cls6 = cls33;
                cls5 = cls32;
            } else {
                cls5 = cls32;
                if (t73.d(Unit.class, cls5)) {
                    imVar6 = new j30("seekTo", kdVarArr, piVar, 0);
                    cls7 = cls30;
                    cls6 = cls33;
                } else {
                    cls6 = cls33;
                    if (t73.d(Unit.class, cls6)) {
                        imVar6 = new j30("seekTo", kdVarArr, piVar, 1);
                        cls7 = cls30;
                    } else {
                        cls7 = cls30;
                        if (t73.d(Unit.class, cls7)) {
                            imVar6 = new j30("seekTo", kdVarArr, piVar, 2);
                        } else if (t73.d(Unit.class, String.class)) {
                            imVar6 = new j30("seekTo", kdVarArr, piVar, 4);
                        } else {
                            imVar6 = new im("seekTo", kdVarArr, piVar, 1);
                        }
                    }
                }
            }
            ih0Var7.f().put("seekTo", imVar6);
            imVar6.g();
            ih7VarH10 = ih0Var7.h();
            Map map31116 = od.a;
            kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar40 == null) {
                try {
                    objF33 = new lh7(q40.H(kz4.a(cls2, false, null)), sp.b0);
                } catch (Throwable th51110) {
                    objF33 = tn2.f(th51110);
                }
                if (a56.b(objF33)) {
                    objF33 = null;
                }
                lh7VarG28 = (lh7) objF33;
                if (lh7VarG28 == null) {
                    lh7VarG28 = x78.G(iz5.d(cls2));
                }
                kdVar40 = new kd(lh7VarG28, ih7VarH10);
            }
            kd kdVar13118 = kdVar40;
            Map map31117 = od.a;
            cls8 = cls3;
            kdVar41 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar41 == null) {
                try {
                    objF34 = new lh7(q40.H(kz4.e), up.y);
                } catch (Throwable th51111) {
                    objF34 = tn2.f(th51111);
                }
                if (a56.b(objF34)) {
                    objF34 = null;
                }
                lh7VarG29 = (lh7) objF34;
                if (lh7VarG29 == null) {
                    lh7VarG29 = x78.G(iz5.d(cls7));
                }
                kdVar41 = new kd(lh7VarG29, ih7VarH10);
            }
            kd[] kdVarArr31112 = {kdVar13118, kdVar41};
            h56Var27 = (h56) j56.a().get(wb3.class);
            if (h56Var27 == null) {
                x93VarS27 = un2.s(wb3.class);
                if (x93VarS27 == null) {
                    x93VarS27 = un2.w(wb3.class, null);
                }
                h56 h56Var101113 = new h56(x93VarS27);
                j56.a().put(wb3.class, h56Var101113);
                h56Var27 = h56Var101113;
            }
            ih0Var7.j().put("setPlaybackRate", new u47("setPlaybackRate", kdVarArr31112, h56Var27, new tp(this, 9)));
            ih7VarH11 = ih0Var7.h();
            Map map31118 = od.a;
            kdVar42 = (kd) od.a().get(new Pair(iz5.a(cls2), Boolean.FALSE));
            if (kdVar42 == null) {
                try {
                    objF91 = new lh7(q40.H(kz4.a(cls2, false, null)), up.z);
                } catch (Throwable th51112) {
                    objF91 = tn2.f(th51112);
                }
                if (a56.b(objF91)) {
                    objF91 = null;
                }
                lh7VarG86 = (lh7) objF91;
                if (lh7VarG86 == null) {
                    lh7VarG86 = x78.G(iz5.d(cls2));
                }
                kdVar42 = new kd(lh7VarG86, ih7VarH11);
            }
            kd[] kdVarArr31113 = {kdVar42};
            h56Var28 = (h56) j56.a().get(Unit.class);
            if (h56Var28 == null) {
                x93VarS28 = un2.s(Unit.class);
                if (x93VarS28 == null) {
                    x93VarS28 = un2.w(Unit.class, null);
                }
                h56 h56Var101114 = new h56(x93VarS28);
                j56.a().put(Unit.class, h56Var101114);
                h56Var28 = h56Var101114;
            }
            ih0Var7.j().put("remove", new u47("remove", kdVarArr31113, h56Var28, new tp(this, 10)));
            lf4Var.n().add(ih0Var7.l());
            nh3VarA2 = iz5.a(AudioRecorder.class);
            hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext12 = hf4VarP2.getAppContext();
            String simpleName12 = yh7.q(nh3VarA2).getSimpleName();
            Map map31119 = od.a;
            kdVar43 = (kd) od.a().get(new Pair(iz5.a(AudioRecorder.class), Boolean.FALSE));
            if (kdVar43 != null) {
                kdVar44 = kdVar43;
                cls9 = AudioRecorder.class;
            } else {
                cls9 = AudioRecorder.class;
                try {
                    objF35 = new lh7(q40.H(kz4.a(cls9, false, null)), op.D);
                } catch (Throwable th51113) {
                    objF35 = tn2.f(th51113);
                }
                if (a56.b(objF35)) {
                    objF35 = null;
                }
                lh7VarG30 = (lh7) objF35;
                if (lh7VarG30 == null) {
                    lh7VarG30 = x78.G(iz5.d(cls9));
                }
                kdVar44 = new kd(lh7VarG30, null);
            }
            ih0Var = new ih0(appContext12, simpleName12, nh3VarA2, kdVar44, lf4Var.h());
            ih7VarH12 = ih0Var.h();
            Map map41110 = od.a;
            kdVar45 = (kd) od.a().get(new Pair(iz5.a(RecordingOptions.class), Boolean.FALSE));
            if (kdVar45 != null) {
                cls10 = RecordingOptions.class;
            } else {
                try {
                    cls10 = RecordingOptions.class;
                    try {
                        objF36 = new lh7(q40.H(kz4.a(cls10, false, gw5.a)), up.L);
                    } catch (Throwable th51114) {
                        th4 = th51114;
                        objF36 = tn2.f(th4);
                    }
                } catch (Throwable th51115) {
                    th4 = th51115;
                    cls10 = RecordingOptions.class;
                }
                if (a56.b(objF36)) {
                    objF36 = null;
                }
                lh7VarG31 = (lh7) objF36;
                if (lh7VarG31 == null) {
                    lh7VarG31 = x78.G(iz5.d(cls10));
                }
                kdVar45 = new kd(lh7VarG31, ih7VarH12);
            }
            kd[] kdVarArr31114 = {kdVar45};
            h56Var29 = (h56) j56.a().get(Object.class);
            if (h56Var29 == null) {
                x93VarS29 = un2.s(Object.class);
                if (x93VarS29 == null) {
                    x93VarS29 = un2.w(Object.class, null);
                }
                h56 h56Var101115 = new h56(x93VarS29);
                j56.a().put(Object.class, h56Var101115);
                h56Var29 = h56Var101115;
            }
            cls11 = cls7;
            ih0Var.n(new u47("constructor", kdVarArr31114, h56Var29, new tp(this, 27)));
            qd5 qd5Var1115 = new qd5(ih0Var.m().a(), "id");
            kd[] kdVarArr31115 = {new kd(qd5Var1115.c())};
            h56Var30 = (h56) j56.a().get(String.class);
            if (h56Var30 != null) {
                cls6 = cls6;
            } else {
                x93VarS30 = un2.s(String.class);
                if (x93VarS30 == null) {
                    x93VarS30 = un2.w(String.class, null);
                }
                h56 h56Var101116 = new h56(x93VarS30);
                j56.a().put(String.class, h56Var101116);
                h56Var30 = h56Var101116;
            }
            cls12 = cls5;
            u47 u47Var1111 = new u47("get", kdVarArr31115, h56Var30, new pi(25));
            u47Var1111.f(qd5Var1115.c());
            u47Var1111.e();
            qd5Var1115.a(u47Var1111);
            ih0Var.i().put("id", qd5Var1115);
            qd5 qd5Var1116 = new qd5(ih0Var.m().a(), "uri");
            kd[] kdVarArr41110 = {new kd(qd5Var1116.c())};
            h56Var31 = (h56) j56.a().get(String.class);
            if (h56Var31 == null) {
                x93VarS31 = un2.s(String.class);
                if (x93VarS31 == null) {
                    x93VarS31 = un2.w(String.class, null);
                }
                h56 h56Var101117 = new h56(x93VarS31);
                j56.a().put(String.class, h56Var101117);
                h56Var31 = h56Var101117;
            }
            u47 u47Var21110 = new u47("get", kdVarArr41110, h56Var31, new pi(26));
            u47Var21110.f(qd5Var1116.c());
            u47Var21110.e();
            qd5Var1116.a(u47Var21110);
            ih0Var.i().put("uri", qd5Var1116);
            qd5 qd5Var1117 = new qd5(ih0Var.m().a(), "isRecording");
            kd[] kdVarArr41111 = {new kd(qd5Var1117.c())};
            h56Var32 = (h56) j56.a().get(Boolean.class);
            if (h56Var32 == null) {
                x93VarS32 = un2.s(Boolean.class);
                if (x93VarS32 == null) {
                    x93VarS32 = un2.w(Boolean.class, null);
                }
                h56 h56Var111110 = new h56(x93VarS32);
                j56.a().put(Boolean.class, h56Var111110);
                h56Var32 = h56Var111110;
            }
            u47 u47Var21111 = new u47("get", kdVarArr41111, h56Var32, new pi(27));
            u47Var21111.f(qd5Var1117.c());
            u47Var21111.e();
            qd5Var1117.a(u47Var21111);
            ih0Var.i().put("isRecording", qd5Var1117);
            qd5 qd5Var1118 = new qd5(ih0Var.m().a(), "currentTime");
            kd[] kdVarArr41112 = {new kd(qd5Var1118.c())};
            h56Var33 = (h56) j56.a().get(Double.class);
            if (h56Var33 == null) {
                x93VarS33 = un2.s(Double.class);
                if (x93VarS33 == null) {
                    x93VarS33 = un2.w(Double.class, null);
                }
                h56 h56Var111111 = new h56(x93VarS33);
                j56.a().put(Double.class, h56Var111111);
                h56Var33 = h56Var111111;
            }
            u47 u47Var21112 = new u47("get", kdVarArr41112, h56Var33, new pi(28));
            u47Var21112.f(qd5Var1118.c());
            u47Var21112.e();
            qd5Var1118.a(u47Var21112);
            ih0Var.i().put("currentTime", qd5Var1118);
            em emVarA18 = ih0Var.a("prepareToRecordAsync");
            String strB16 = emVarA18.b();
            ih7VarA2 = emVarA18.a();
            Map map41111 = od.a;
            kdVar46 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar46 == null) {
                try {
                    objF37 = new lh7(q40.H(kz4.a(cls9, false, null)), up.M);
                } catch (Throwable th51116) {
                    objF37 = tn2.f(th51116);
                }
                if (a56.b(objF37)) {
                    objF37 = null;
                }
                lh7VarG32 = (lh7) objF37;
                if (lh7VarG32 == null) {
                    lh7VarG32 = x78.G(iz5.d(cls9));
                }
                kdVar46 = new kd(lh7VarG32, ih7VarA2);
            }
            kd kdVar13119 = kdVar46;
            Map map41112 = od.a;
            kdVar47 = (kd) od.a().get(new Pair(iz5.a(cls10), Boolean.TRUE));
            if (kdVar47 == null) {
                try {
                    objF38 = new lh7(q40.H(kz4.a(cls10, true, gw5.a)), up.N);
                } catch (Throwable th51117) {
                    objF38 = tn2.f(th51117);
                }
                if (a56.b(objF38)) {
                    objF38 = null;
                }
                lh7VarG33 = (lh7) objF38;
                if (lh7VarG33 == null) {
                    lh7VarG33 = x78.G(iz5.b(cls10));
                }
                kdVar47 = new kd(lh7VarG33, ih7VarA2);
            }
            emVarA18.c(new f47(strB16, new kd[]{kdVar13119, kdVar47}, new pp(1, this, null)));
            ih7VarH13 = ih0Var.h();
            Map map41113 = od.a;
            kdVar48 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar48 != null) {
                kdVar49 = kdVar48;
            } else {
                try {
                    objF39 = new lh7(q40.H(kz4.a(cls9, false, null)), up.T);
                } catch (Throwable th51118) {
                    objF39 = tn2.f(th51118);
                }
                if (a56.b(objF39)) {
                    objF39 = null;
                }
                lh7VarG34 = (lh7) objF39;
                if (lh7VarG34 == null) {
                    lh7VarG34 = x78.G(iz5.d(cls9));
                }
                kdVar49 = new kd(lh7VarG34, ih7VarH13);
            }
            Map map41114 = od.a;
            kdVar50 = (kd) od.a().get(new Pair(iz5.a(RecordOptions.class), Boolean.TRUE));
            if (kdVar50 == null) {
                try {
                    cls13 = RecordOptions.class;
                    try {
                        objF40 = new lh7(q40.H(kz4.a(cls13, true, fw5.a)), up.U);
                    } catch (Throwable th51119) {
                        th5 = th51119;
                        objF40 = tn2.f(th5);
                    }
                } catch (Throwable th61110) {
                    th5 = th61110;
                    cls13 = RecordOptions.class;
                }
                if (a56.b(objF40)) {
                    objF40 = null;
                }
                lh7VarG35 = (lh7) objF40;
                if (lh7VarG35 == null) {
                    lh7VarG35 = x78.G(iz5.b(cls13));
                }
                kdVar50 = new kd(lh7VarG35, ih7VarH13);
            }
            kd[] kdVarArr41113 = {kdVar49, kdVar50};
            h56Var34 = (h56) j56.a().get(Unit.class);
            if (h56Var34 == null) {
                x93VarS34 = un2.s(Unit.class);
                if (x93VarS34 == null) {
                    x93VarS34 = un2.w(Unit.class, null);
                }
                h56 h56Var111112 = new h56(x93VarS34);
                j56.a().put(Unit.class, h56Var111112);
                h56Var34 = h56Var111112;
            }
            ih0Var.j().put("record", new u47("record", kdVarArr41113, h56Var34, new vp(this, 1)));
            ih7VarH14 = ih0Var.h();
            Map map41115 = od.a;
            kdVar51 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar51 != null) {
                kdVar52 = kdVar51;
            } else {
                try {
                    objF41 = new lh7(q40.H(kz4.a(cls9, false, null)), up.V);
                } catch (Throwable th61111) {
                    objF41 = tn2.f(th61111);
                }
                if (a56.b(objF41)) {
                    objF41 = null;
                }
                lh7VarG36 = (lh7) objF41;
                if (lh7VarG36 == null) {
                    lh7VarG36 = x78.G(iz5.d(cls9));
                }
                kdVar52 = new kd(lh7VarG36, ih7VarH14);
            }
            Map map41116 = od.a;
            kdVar53 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar53 == null) {
                try {
                    objF42 = new lh7(q40.H(kz4.g), up.W);
                } catch (Throwable th61112) {
                    objF42 = tn2.f(th61112);
                }
                if (a56.b(objF42)) {
                    objF42 = null;
                }
                lh7VarG37 = (lh7) objF42;
                if (lh7VarG37 == null) {
                    lh7VarG37 = x78.G(iz5.d(cls6));
                }
                kdVar53 = new kd(lh7VarG37, ih7VarH14);
            }
            kd[] kdVarArr41114 = {kdVar52, kdVar53};
            h56Var35 = (h56) j56.a().get(Unit.class);
            if (h56Var35 == null) {
                x93VarS35 = un2.s(Unit.class);
                if (x93VarS35 == null) {
                    x93VarS35 = un2.w(Unit.class, null);
                }
                h56 h56Var111113 = new h56(x93VarS35);
                j56.a().put(Unit.class, h56Var111113);
                h56Var35 = h56Var111113;
            }
            ih0Var.j().put("recordForDuration", new u47("recordForDuration", kdVarArr41114, h56Var35, new vp(this, 2)));
            ih7VarH15 = ih0Var.h();
            Map map41117 = od.a;
            kdVar54 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar54 == null) {
                try {
                    objF90 = new lh7(q40.H(kz4.a(cls9, false, null)), up.X);
                } catch (Throwable th61113) {
                    objF90 = tn2.f(th61113);
                }
                if (a56.b(objF90)) {
                    objF90 = null;
                }
                lh7VarG85 = (lh7) objF90;
                if (lh7VarG85 == null) {
                    lh7VarG85 = x78.G(iz5.d(cls9));
                }
                kdVar54 = new kd(lh7VarG85, ih7VarH15);
            }
            kd[] kdVarArr41115 = {kdVar54};
            h56Var36 = (h56) j56.a().get(Unit.class);
            if (h56Var36 == null) {
                x93VarS36 = un2.s(Unit.class);
                if (x93VarS36 == null) {
                    x93VarS36 = un2.w(Unit.class, null);
                }
                h56 h56Var111114 = new h56(x93VarS36);
                j56.a().put(Unit.class, h56Var111114);
                h56Var36 = h56Var111114;
            }
            ih0Var.j().put("pause", new u47("pause", kdVarArr41115, h56Var36, new vp(this, 3)));
            obj2 = obj;
            if (t73.d(cls9, obj2)) {
                j30Var6 = new im("stop", new kd[0], new np(this, 5), 0);
                cls16 = cls11;
                cls15 = cls6;
                cls14 = cls12;
            } else {
                ih7VarH16 = ih0Var.h();
                Map map41118 = od.a;
                kdVar55 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                if (kdVar55 == null) {
                    try {
                        objF43 = new lh7(q40.H(kz4.a(cls9, false, null)), up.J);
                    } catch (Throwable th61114) {
                        objF43 = tn2.f(th61114);
                    }
                    if (a56.b(objF43)) {
                        objF43 = null;
                    }
                    lh7VarG38 = (lh7) objF43;
                    if (lh7VarG38 == null) {
                        lh7VarG38 = x78.G(iz5.d(cls9));
                    }
                    kdVar55 = new kd(lh7VarG38, ih7VarH16);
                }
                kdVarArr2 = new kd[]{kdVar55};
                tpVar = new tp(this, 25);
                if (t73.d(Bundle.class, cls31)) {
                    j30Var6 = new j30("stop", kdVarArr2, tpVar, 3);
                    cls16 = cls11;
                    cls15 = cls6;
                    cls14 = cls12;
                } else {
                    cls14 = cls12;
                    if (t73.d(Bundle.class, cls14)) {
                        str3 = "currentTime";
                        str2 = "pause";
                        j30Var6 = new j30("stop", kdVarArr2, tpVar, 0);
                        cls16 = cls11;
                        cls15 = cls6;
                    } else {
                        cls15 = cls6;
                        if (t73.d(Bundle.class, cls15)) {
                            str2 = "pause";
                            str3 = "currentTime";
                            j30Var6 = new j30("stop", kdVarArr2, tpVar, 1);
                            cls16 = cls11;
                        } else {
                            str2 = "pause";
                            cls16 = cls11;
                            if (t73.d(Bundle.class, cls16)) {
                                str3 = "currentTime";
                                j30Var6 = new j30("stop", kdVarArr2, tpVar, 2);
                            } else {
                                str3 = "currentTime";
                                if (t73.d(Bundle.class, String.class)) {
                                    imVar7 = new j30("stop", kdVarArr2, tpVar, 4);
                                } else {
                                    imVar7 = new im("stop", kdVarArr2, tpVar, 1);
                                }
                                j30Var6 = imVar7;
                            }
                        }
                    }
                }
            }
            ih0Var.f().put("stop", j30Var6);
            ih7VarH17 = ih0Var.h();
            Map map41119 = od.a;
            kdVar56 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar56 == null) {
                try {
                    objF89 = new lh7(q40.H(kz4.a(cls9, false, null)), up.Y);
                } catch (Throwable th61115) {
                    objF89 = tn2.f(th61115);
                }
                if (a56.b(objF89)) {
                    objF89 = null;
                }
                lh7VarG84 = (lh7) objF89;
                if (lh7VarG84 == null) {
                    lh7VarG84 = x78.G(iz5.d(cls9));
                }
                kdVar56 = new kd(lh7VarG84, ih7VarH17);
            }
            kd[] kdVarArr41116 = {kdVar56};
            h56Var37 = (h56) j56.a().get(Bundle.class);
            if (h56Var37 == null) {
                x93VarS37 = un2.s(Bundle.class);
                if (x93VarS37 == null) {
                    x93VarS37 = un2.w(Bundle.class, null);
                }
                h56 h56Var111115 = new h56(x93VarS37);
                j56.a().put(Bundle.class, h56Var111115);
                h56Var37 = h56Var111115;
            }
            ih0Var.j().put("getStatus", new u47("getStatus", kdVarArr41116, h56Var37, new pi(24)));
            if (t73.d(cls9, obj2)) {
                imVar9 = new im("getCurrentInput", new kd[0], new np(this, 6), 0);
            } else {
                ih7VarH18 = ih0Var.h();
                Map map51110 = od.a;
                kdVar57 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
                if (kdVar57 == null) {
                    try {
                        objF44 = new lh7(q40.H(kz4.a(cls9, false, null)), up.K);
                    } catch (Throwable th61116) {
                        objF44 = tn2.f(th61116);
                    }
                    if (a56.b(objF44)) {
                        objF44 = null;
                    }
                    lh7VarG39 = (lh7) objF44;
                    if (lh7VarG39 == null) {
                        lh7VarG39 = x78.G(iz5.d(cls9));
                    }
                    kdVar57 = new kd(lh7VarG39, ih7VarH18);
                }
                kdVarArr3 = new kd[]{kdVar57};
                tpVar2 = new tp(this, 26);
                if (t73.d(Bundle.class, cls31)) {
                    imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 3);
                } else if (t73.d(Bundle.class, cls14)) {
                    imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 0);
                } else if (t73.d(Bundle.class, cls15)) {
                    imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 1);
                } else if (t73.d(Bundle.class, cls16)) {
                    imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 2);
                } else if (t73.d(Bundle.class, String.class)) {
                    imVar8 = new j30("getCurrentInput", kdVarArr3, tpVar2, 4);
                } else {
                    imVar8 = new im("getCurrentInput", kdVarArr3, tpVar2, 1);
                }
                imVar9 = imVar8;
            }
            ih0Var.f().put("getCurrentInput", imVar9);
            ih7VarH19 = ih0Var.h();
            Map map51111 = od.a;
            kdVar58 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar58 == null) {
                try {
                    objF88 = new lh7(q40.H(kz4.a(cls9, false, null)), up.O);
                } catch (Throwable th61117) {
                    objF88 = tn2.f(th61117);
                }
                if (a56.b(objF88)) {
                    objF88 = null;
                }
                lh7VarG83 = (lh7) objF88;
                if (lh7VarG83 == null) {
                    lh7VarG83 = x78.G(iz5.d(cls9));
                }
                kdVar58 = new kd(lh7VarG83, ih7VarH19);
            }
            kd[] kdVarArr41117 = {kdVar58};
            h56Var38 = (h56) j56.a().get(List.class);
            if (h56Var38 == null) {
                x93VarS38 = un2.s(List.class);
                if (x93VarS38 == null) {
                    x93VarS38 = un2.w(List.class, null);
                }
                h56 h56Var111116 = new h56(x93VarS38);
                j56.a().put(List.class, h56Var111116);
                h56Var38 = h56Var111116;
            }
            ih0Var.j().put("getAvailableInputs", new u47("getAvailableInputs", kdVarArr41117, h56Var38, new tp(this, 28)));
            ih7VarH20 = ih0Var.h();
            Map map51112 = od.a;
            kdVar59 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar59 != null) {
                kdVar60 = kdVar59;
            } else {
                try {
                    objF45 = new lh7(q40.H(kz4.a(cls9, false, null)), up.P);
                } catch (Throwable th61118) {
                    objF45 = tn2.f(th61118);
                }
                if (a56.b(objF45)) {
                    objF45 = null;
                }
                lh7VarG40 = (lh7) objF45;
                if (lh7VarG40 == null) {
                    lh7VarG40 = x78.G(iz5.d(cls9));
                }
                kdVar60 = new kd(lh7VarG40, ih7VarH20);
            }
            Map map51113 = od.a;
            kdVar61 = (kd) od.a().get(new Pair(iz5.a(String.class), Boolean.FALSE));
            if (kdVar61 == null) {
                try {
                    objF46 = new lh7(q40.H(kz4.i), up.Q);
                } catch (Throwable th61119) {
                    objF46 = tn2.f(th61119);
                }
                if (a56.b(objF46)) {
                    objF46 = null;
                }
                lh7VarG41 = (lh7) objF46;
                if (lh7VarG41 == null) {
                    lh7VarG41 = x78.G(iz5.d(String.class));
                }
                kdVar61 = new kd(lh7VarG41, ih7VarH20);
            }
            kd[] kdVarArr41118 = {kdVar60, kdVar61};
            h56Var39 = (h56) j56.a().get(Unit.class);
            if (h56Var39 == null) {
                x93VarS39 = un2.s(Unit.class);
                if (x93VarS39 == null) {
                    x93VarS39 = un2.w(Unit.class, null);
                }
                h56 h56Var111117 = new h56(x93VarS39);
                j56.a().put(Unit.class, h56Var111117);
                h56Var39 = h56Var111117;
            }
            ih0Var.j().put("setInput", new u47("setInput", kdVarArr41118, h56Var39, new tp(this, 29)));
            ih7VarH21 = ih0Var.h();
            Map map51114 = od.a;
            kdVar62 = (kd) od.a().get(new Pair(iz5.a(cls9), Boolean.FALSE));
            if (kdVar62 != null) {
                kdVar63 = kdVar62;
            } else {
                try {
                    objF47 = new lh7(q40.H(kz4.a(cls9, false, null)), up.R);
                } catch (Throwable th71110) {
                    objF47 = tn2.f(th71110);
                }
                if (a56.b(objF47)) {
                    objF47 = null;
                }
                lh7VarG42 = (lh7) objF47;
                if (lh7VarG42 == null) {
                    lh7VarG42 = x78.G(iz5.d(cls9));
                }
                kdVar63 = new kd(lh7VarG42, ih7VarH21);
            }
            Map map51115 = od.a;
            kdVar64 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar64 == null) {
                try {
                    objF48 = new lh7(q40.H(kz4.g), up.S);
                } catch (Throwable th71111) {
                    objF48 = tn2.f(th71111);
                }
                if (a56.b(objF48)) {
                    objF48 = null;
                }
                lh7VarG43 = (lh7) objF48;
                if (lh7VarG43 == null) {
                    lh7VarG43 = x78.G(iz5.d(cls15));
                }
                kdVar64 = new kd(lh7VarG43, ih7VarH21);
            }
            kd[] kdVarArr41119 = {kdVar63, kdVar64};
            h56Var40 = (h56) j56.a().get(Unit.class);
            if (h56Var40 == null) {
                x93VarS40 = un2.s(Unit.class);
                if (x93VarS40 == null) {
                    x93VarS40 = un2.w(Unit.class, null);
                }
                h56 h56Var111118 = new h56(x93VarS40);
                j56.a().put(Unit.class, h56Var111118);
                h56Var40 = h56Var111118;
            }
            ih0Var.j().put("startRecordingAtTime", new u47("startRecordingAtTime", kdVarArr41119, h56Var40, new vp(this, 0)));
            lf4Var.n().add(ih0Var.l());
            nh3VarA3 = iz5.a(AudioStream.class);
            hf4VarP3 = lf4Var.p();
            if (hf4VarP3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext13 = hf4VarP3.getAppContext();
            String simpleName13 = yh7.q(nh3VarA3).getSimpleName();
            Map map51116 = od.a;
            kdVar65 = (kd) od.a().get(new Pair(iz5.a(AudioStream.class), Boolean.FALSE));
            if (kdVar65 != null) {
                kdVar66 = kdVar65;
                cls17 = AudioStream.class;
            } else {
                cls17 = AudioStream.class;
                try {
                    objF49 = new lh7(q40.H(kz4.a(cls17, false, null)), op.E);
                } catch (Throwable th71112) {
                    objF49 = tn2.f(th71112);
                }
                if (a56.b(objF49)) {
                    objF49 = null;
                }
                lh7VarG44 = (lh7) objF49;
                if (lh7VarG44 == null) {
                    lh7VarG44 = x78.G(iz5.d(cls17));
                }
                kdVar66 = new kd(lh7VarG44, null);
            }
            ih0 ih0Var10 = new ih0(appContext13, simpleName13, nh3VarA3, kdVar66, lf4Var.h());
            ih7VarH22 = ih0Var10.h();
            Map map51117 = od.a;
            kdVar67 = (kd) od.a().get(new Pair(iz5.a(AudioStreamOptions.class), Boolean.FALSE));
            if (kdVar67 == null) {
                try {
                    cls18 = AudioStreamOptions.class;
                    try {
                        objF50 = new lh7(q40.H(kz4.a(cls18, false, vr.a)), up.Z);
                    } catch (Throwable th71113) {
                        th6 = th71113;
                        objF50 = tn2.f(th6);
                    }
                } catch (Throwable th71114) {
                    th6 = th71114;
                    cls18 = AudioStreamOptions.class;
                }
                if (a56.b(objF50)) {
                    objF50 = null;
                }
                lh7VarG45 = (lh7) objF50;
                if (lh7VarG45 == null) {
                    lh7VarG45 = x78.G(iz5.d(cls18));
                }
                kdVar67 = new kd(lh7VarG45, ih7VarH22);
            }
            kd[] kdVarArr51110 = {kdVar67};
            h56Var41 = (h56) j56.a().get(Object.class);
            if (h56Var41 == null) {
                x93VarS41 = un2.s(Object.class);
                if (x93VarS41 == null) {
                    x93VarS41 = un2.w(Object.class, null);
                }
                h56 h56Var111119 = new h56(x93VarS41);
                j56.a().put(Object.class, h56Var111119);
                h56Var41 = h56Var111119;
            }
            cls19 = cls16;
            ih0Var10.n(new u47("constructor", kdVarArr51110, h56Var41, new vp(this, 4)));
            qd5 qd5Var1119 = new qd5(ih0Var10.m().a(), "id");
            cls20 = cls15;
            kd[] kdVarArr51111 = {new kd(qd5Var1119.c())};
            h56Var42 = (h56) j56.a().get(String.class);
            if (h56Var42 != null) {
                cls14 = cls14;
            } else {
                x93VarS42 = un2.s(String.class);
                if (x93VarS42 == null) {
                    x93VarS42 = un2.w(String.class, null);
                }
                h56 h56Var121110 = new h56(x93VarS42);
                j56.a().put(String.class, h56Var121110);
                h56Var42 = h56Var121110;
            }
            u47 u47Var21113 = new u47("get", kdVarArr51111, h56Var42, new zp(0));
            u47Var21113.f(qd5Var1119.c());
            u47Var21113.e();
            qd5Var1119.a(u47Var21113);
            ih0Var10.i().put("id", qd5Var1119);
            qd5 qd5Var21110 = new qd5(ih0Var10.m().a(), "sampleRate");
            kd[] kdVarArr51112 = {new kd(qd5Var21110.c())};
            h56Var43 = (h56) j56.a().get(Integer.class);
            if (h56Var43 == null) {
                x93VarS43 = un2.s(Integer.class);
                if (x93VarS43 == null) {
                    x93VarS43 = un2.w(Integer.class, null);
                }
                h56 h56Var121111 = new h56(x93VarS43);
                j56.a().put(Integer.class, h56Var121111);
                h56Var43 = h56Var121111;
            }
            u47 u47Var21114 = new u47("get", kdVarArr51112, h56Var43, new zp(1));
            u47Var21114.f(qd5Var21110.c());
            u47Var21114.e();
            qd5Var21110.a(u47Var21114);
            ih0Var10.i().put("sampleRate", qd5Var21110);
            qd5 qd5Var21111 = new qd5(ih0Var10.m().a(), "channels");
            kd[] kdVarArr51113 = {new kd(qd5Var21111.c())};
            h56Var44 = (h56) j56.a().get(Integer.class);
            if (h56Var44 == null) {
                x93VarS44 = un2.s(Integer.class);
                if (x93VarS44 == null) {
                    x93VarS44 = un2.w(Integer.class, null);
                }
                h56 h56Var121112 = new h56(x93VarS44);
                j56.a().put(Integer.class, h56Var121112);
                h56Var44 = h56Var121112;
            }
            u47 u47Var21115 = new u47("get", kdVarArr51113, h56Var44, new zp(2));
            u47Var21115.f(qd5Var21111.c());
            u47Var21115.e();
            qd5Var21111.a(u47Var21115);
            ih0Var10.i().put("channels", qd5Var21111);
            qd5 qd5Var21112 = new qd5(ih0Var10.m().a(), "isStreaming");
            kd[] kdVarArr51114 = {new kd(qd5Var21112.c())};
            h56Var45 = (h56) j56.a().get(Boolean.class);
            if (h56Var45 == null) {
                x93VarS45 = un2.s(Boolean.class);
                if (x93VarS45 == null) {
                    x93VarS45 = un2.w(Boolean.class, null);
                }
                h56 h56Var121113 = new h56(x93VarS45);
                j56.a().put(Boolean.class, h56Var121113);
                h56Var45 = h56Var121113;
            }
            u47 u47Var21116 = new u47("get", kdVarArr51114, h56Var45, new zp(3));
            u47Var21116.f(qd5Var21112.c());
            u47Var21116.e();
            qd5Var21112.a(u47Var21116);
            ih0Var10.i().put("isStreaming", qd5Var21112);
            em emVarA19 = ih0Var10.a("start");
            String strB17 = emVarA19.b();
            ih7VarA3 = emVarA19.a();
            Map map51118 = od.a;
            kdVar68 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
            if (kdVar68 == null) {
                try {
                    objF87 = new lh7(q40.H(kz4.a(cls17, false, null)), up.a0);
                } catch (Throwable th71115) {
                    objF87 = tn2.f(th71115);
                }
                if (a56.b(objF87)) {
                    objF87 = null;
                }
                lh7VarG82 = (lh7) objF87;
                if (lh7VarG82 == null) {
                    lh7VarG82 = x78.G(iz5.d(cls17));
                }
                kdVar68 = new kd(lh7VarG82, ih7VarA3);
            }
            emVarA19.c(new f47(strB17, new kd[]{kdVar68}, new wp(null, this)));
            ih7VarH23 = ih0Var10.h();
            Map map51119 = od.a;
            kdVar69 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
            if (kdVar69 == null) {
                try {
                    objF86 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.A);
                } catch (Throwable th71116) {
                    objF86 = tn2.f(th71116);
                }
                if (a56.b(objF86)) {
                    objF86 = null;
                }
                lh7VarG81 = (lh7) objF86;
                if (lh7VarG81 == null) {
                    lh7VarG81 = x78.G(iz5.d(cls17));
                }
                kdVar69 = new kd(lh7VarG81, ih7VarH23);
            }
            kd[] kdVarArr51115 = {kdVar69};
            h56Var46 = (h56) j56.a().get(Unit.class);
            if (h56Var46 == null) {
                x93VarS46 = un2.s(Unit.class);
                if (x93VarS46 == null) {
                    x93VarS46 = un2.w(Unit.class, null);
                }
                h56 h56Var121114 = new h56(x93VarS46);
                j56.a().put(Unit.class, h56Var121114);
                h56Var46 = h56Var121114;
            }
            ih0Var10.j().put("stop", new u47("stop", kdVarArr51115, h56Var46, new pi(29)));
            em emVarA110 = ih0Var10.a("startFileRecordingAsync");
            String strB18 = emVarA110.b();
            ih7VarA4 = emVarA110.a();
            Map map61110 = od.a;
            kdVar70 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
            if (kdVar70 != null) {
                kdVar71 = kdVar70;
            } else {
                try {
                    objF51 = new lh7(q40.H(kz4.a(cls17, false, null)), up.b0);
                } catch (Throwable th71117) {
                    objF51 = tn2.f(th71117);
                }
                if (a56.b(objF51)) {
                    objF51 = null;
                }
                lh7VarG46 = (lh7) objF51;
                if (lh7VarG46 == null) {
                    lh7VarG46 = x78.G(iz5.d(cls17));
                }
                kdVar71 = new kd(lh7VarG46, ih7VarA4);
            }
            Map map61111 = od.a;
            kdVar72 = (kd) od.a().get(new Pair(iz5.a(cls28), Boolean.TRUE));
            if (kdVar72 == null) {
                try {
                    try {
                        em5 em5VarH8 = q40.H(kz4.a(cls28, true, qr.a));
                        cls28 = cls28;
                        objF52 = new lh7(em5VarH8, xp.y);
                    } catch (Throwable th71118) {
                        th7 = th71118;
                        cls28 = cls28;
                        objF52 = tn2.f(th7);
                    }
                } catch (Throwable th71119) {
                    th7 = th71119;
                }
                if (a56.b(objF52)) {
                    objF52 = null;
                }
                lh7VarG47 = (lh7) objF52;
                if (lh7VarG47 == null) {
                    lh7VarG47 = x78.G(iz5.b(cls28));
                }
                kdVar72 = new kd(lh7VarG47, ih7VarA4);
            }
            emVarA110.c(new f47(strB18, new kd[]{kdVar71, kdVar72}, new yp(null, ih0Var10, this)));
            em emVarA111 = ih0Var10.a("stopFileRecordingAsync");
            String strB19 = emVarA111.b();
            ih7VarA5 = emVarA111.a();
            Map map61112 = od.a;
            kdVar73 = (kd) od.a().get(new Pair(iz5.a(cls17), Boolean.FALSE));
            if (kdVar73 == null) {
                try {
                    objF85 = new lh7(q40.H(kz4.a(cls17, false, null)), xp.z);
                } catch (Throwable th81110) {
                    objF85 = tn2.f(th81110);
                }
                if (a56.b(objF85)) {
                    objF85 = null;
                }
                lh7VarG80 = (lh7) objF85;
                if (lh7VarG80 == null) {
                    lh7VarG80 = x78.G(iz5.d(cls17));
                }
                kdVar73 = new kd(lh7VarG80, ih7VarA5);
            }
            emVarA111.c(new f47(strB19, new kd[]{kdVar73}, new qp(1)));
            lf4Var.n().add(ih0Var10.l());
            nh3VarA4 = iz5.a(AudioPlaylist.class);
            hf4VarP4 = lf4Var.p();
            if (hf4VarP4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext14 = hf4VarP4.getAppContext();
            String simpleName14 = yh7.q(nh3VarA4).getSimpleName();
            Map map61113 = od.a;
            kdVar74 = (kd) od.a().get(new Pair(iz5.a(AudioPlaylist.class), Boolean.FALSE));
            if (kdVar74 != null) {
                kdVar75 = kdVar74;
                cls21 = AudioPlaylist.class;
            } else {
                cls21 = AudioPlaylist.class;
                try {
                    objF53 = new lh7(q40.H(kz4.a(cls21, false, null)), op.F);
                } catch (Throwable th81111) {
                    objF53 = tn2.f(th81111);
                }
                if (a56.b(objF53)) {
                    objF53 = null;
                }
                lh7VarG48 = (lh7) objF53;
                if (lh7VarG48 == null) {
                    lh7VarG48 = x78.G(iz5.d(cls21));
                }
                kdVar75 = new kd(lh7VarG48, null);
            }
            ih0 ih0Var11 = new ih0(appContext14, simpleName14, nh3VarA4, kdVar75, lf4Var.h());
            ih7VarH24 = ih0Var11.h();
            Map map61114 = od.a;
            kdVar76 = (kd) od.a().get(new Pair(iz5.a(List.class), Boolean.FALSE));
            if (kdVar76 != null) {
                kdVar77 = kdVar76;
                cls22 = cls4;
            } else {
                try {
                    cls22 = cls4;
                    try {
                        objF54 = new lh7(q40.H(kz4.b(List.class, false, Arrays.asList(kz4.a(cls22, false, nr.a)))), op.L);
                    } catch (Throwable th81112) {
                        th8 = th81112;
                        objF54 = tn2.f(th8);
                    }
                } catch (Throwable th81113) {
                    th8 = th81113;
                    cls22 = cls4;
                }
                if (a56.b(objF54)) {
                    objF54 = null;
                }
                lh7VarG49 = (lh7) objF54;
                if (lh7VarG49 == null) {
                    lk3 lk3Var4 = lk3.c;
                    lh7VarG49 = x78.G(iz5.e(List.class, ek8.s(iz5.d(cls22))));
                }
                kdVar77 = new kd(lh7VarG49, ih7VarH24);
            }
            Map map61115 = od.a;
            kdVar78 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar78 != null) {
                kdVar79 = kdVar78;
            } else {
                try {
                    objF55 = new lh7(q40.H(kz4.g), op.M);
                } catch (Throwable th81114) {
                    objF55 = tn2.f(th81114);
                }
                if (a56.b(objF55)) {
                    objF55 = null;
                }
                lh7VarG50 = (lh7) objF55;
                if (lh7VarG50 == null) {
                    lh7VarG50 = x78.G(iz5.d(cls20));
                }
                kdVar79 = new kd(lh7VarG50, ih7VarH24);
            }
            Map map61116 = od.a;
            kdVar80 = (kd) od.a().get(new Pair(iz5.a(LoopMode.class), Boolean.FALSE));
            if (kdVar80 != null) {
                cls23 = LoopMode.class;
            } else {
                cls23 = LoopMode.class;
                try {
                    objF56 = new lh7(q40.H(kz4.a(cls23, false, null)), op.N);
                } catch (Throwable th81115) {
                    objF56 = tn2.f(th81115);
                }
                if (a56.b(objF56)) {
                    objF56 = null;
                }
                lh7VarG51 = (lh7) objF56;
                if (lh7VarG51 == null) {
                    lh7VarG51 = x78.G(iz5.d(cls23));
                }
                kdVar80 = new kd(lh7VarG51, ih7VarH24);
            }
            kd[] kdVarArr51116 = {kdVar77, kdVar79, kdVar80};
            h56Var47 = (h56) j56.a().get(Object.class);
            if (h56Var47 == null) {
                x93VarS47 = un2.s(Object.class);
                if (x93VarS47 == null) {
                    x93VarS47 = un2.w(Object.class, null);
                }
                h56 h56Var121115 = new h56(x93VarS47);
                j56.a().put(Object.class, h56Var121115);
                h56Var47 = h56Var121115;
            }
            ih0Var11.n(new u47("constructor", kdVarArr51116, h56Var47, new bp(this, 8)));
            qd5 qd5Var21113 = new qd5(ih0Var11.m().a(), "id");
            kd[] kdVarArr51117 = {new kd(qd5Var21113.c())};
            h56Var48 = (h56) j56.a().get(String.class);
            if (h56Var48 == null) {
                x93VarS48 = un2.s(String.class);
                if (x93VarS48 == null) {
                    x93VarS48 = un2.w(String.class, null);
                }
                h56 h56Var121116 = new h56(x93VarS48);
                j56.a().put(String.class, h56Var121116);
                h56Var48 = h56Var121116;
            }
            u47 u47Var21117 = new u47("get", kdVarArr51117, h56Var48, new pi(11));
            u47Var21117.f(qd5Var21113.c());
            u47Var21117.e();
            qd5Var21113.a(u47Var21117);
            ih0Var11.i().put("id", qd5Var21113);
            qd5 qd5Var21114 = new qd5(ih0Var11.m().a(), "currentIndex");
            kd[] kdVarArr51118 = {new kd(qd5Var21114.c())};
            h56Var49 = (h56) j56.a().get(Integer.class);
            if (h56Var49 == null) {
                x93VarS49 = un2.s(Integer.class);
                if (x93VarS49 == null) {
                    x93VarS49 = un2.w(Integer.class, null);
                }
                h56 h56Var121117 = new h56(x93VarS49);
                j56.a().put(Integer.class, h56Var121117);
                h56Var49 = h56Var121117;
            }
            u47 u47Var21118 = new u47("get", kdVarArr51118, h56Var49, new bp(this, 26));
            u47Var21118.f(qd5Var21114.c());
            u47Var21118.e();
            qd5Var21114.a(u47Var21118);
            ih0Var11.i().put("currentIndex", qd5Var21114);
            qd5 qd5Var21115 = new qd5(ih0Var11.m().a(), "trackCount");
            kd[] kdVarArr51119 = {new kd(qd5Var21115.c())};
            h56Var50 = (h56) j56.a().get(Integer.class);
            if (h56Var50 == null) {
                x93VarS50 = un2.s(Integer.class);
                if (x93VarS50 == null) {
                    x93VarS50 = un2.w(Integer.class, null);
                }
                h56 h56Var121118 = new h56(x93VarS50);
                j56.a().put(Integer.class, h56Var121118);
                h56Var50 = h56Var121118;
            }
            u47 u47Var21119 = new u47("get", kdVarArr51119, h56Var50, new bp(this, 27));
            u47Var21119.f(qd5Var21115.c());
            u47Var21119.e();
            qd5Var21115.a(u47Var21119);
            ih0Var11.i().put("trackCount", qd5Var21115);
            qd5 qd5Var21116 = new qd5(ih0Var11.m().a(), "sources");
            kd[] kdVarArr61110 = {new kd(qd5Var21116.c())};
            h56Var51 = (h56) j56.a().get(List.class);
            if (h56Var51 == null) {
                x93VarS51 = un2.s(List.class);
                if (x93VarS51 == null) {
                    x93VarS51 = un2.w(List.class, null);
                }
                h56 h56Var121119 = new h56(x93VarS51);
                j56.a().put(List.class, h56Var121119);
                h56Var51 = h56Var121119;
            }
            u47 u47Var31110 = new u47("get", kdVarArr61110, h56Var51, new pi(12));
            u47Var31110.f(qd5Var21116.c());
            u47Var31110.e();
            qd5Var21116.a(u47Var31110);
            ih0Var11.i().put("sources", qd5Var21116);
            qd5 qd5Var21117 = new qd5(ih0Var11.m().a(), "playing");
            kd[] kdVarArr61111 = {new kd(qd5Var21117.c())};
            h56Var52 = (h56) j56.a().get(Boolean.class);
            if (h56Var52 == null) {
                x93VarS52 = un2.s(Boolean.class);
                if (x93VarS52 == null) {
                    x93VarS52 = un2.w(Boolean.class, null);
                }
                h56 h56Var131110 = new h56(x93VarS52);
                j56.a().put(Boolean.class, h56Var131110);
                h56Var52 = h56Var131110;
            }
            u47 u47Var31111 = new u47("get", kdVarArr61111, h56Var52, new bp(this, 28));
            u47Var31111.f(qd5Var21117.c());
            u47Var31111.e();
            qd5Var21117.a(u47Var31111);
            ih0Var11.i().put("playing", qd5Var21117);
            qd5 qd5Var21118 = new qd5(ih0Var11.m().a(), "muted");
            kd[] kdVarArr61112 = {new kd(qd5Var21118.c())};
            h56Var53 = (h56) j56.a().get(Boolean.class);
            if (h56Var53 == null) {
                x93VarS53 = un2.s(Boolean.class);
                if (x93VarS53 == null) {
                    x93VarS53 = un2.w(Boolean.class, null);
                }
                h56 h56Var131111 = new h56(x93VarS53);
                j56.a().put(Boolean.class, h56Var131111);
                h56Var53 = h56Var131111;
            }
            u47 u47Var31112 = new u47("get", kdVarArr61112, h56Var53, new pi(13));
            u47Var31112.f(qd5Var21118.c());
            u47Var31112.e();
            qd5Var21118.a(u47Var31112);
            ih0Var11.i().put("muted", qd5Var21118);
            kd kdVar131110 = new kd(qd5Var21118.c());
            Map map61117 = od.a;
            kdVar81 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.TRUE));
            if (kdVar81 == null) {
                try {
                    objF57 = new lh7(q40.H(kz4.l), sp.G);
                } catch (Throwable th81116) {
                    objF57 = tn2.f(th81116);
                }
                if (a56.b(objF57)) {
                    objF57 = null;
                }
                lh7VarG52 = (lh7) objF57;
                if (lh7VarG52 == null) {
                    lh7VarG52 = x78.G(iz5.b(Boolean.class));
                }
                kdVar81 = new kd(lh7VarG52, null);
            }
            kd[] kdVarArr61113 = {kdVar131110, kdVar81};
            h56Var54 = (h56) j56.a().get(Unit.class);
            if (h56Var54 == null) {
                x93VarS54 = un2.s(Unit.class);
                if (x93VarS54 == null) {
                    x93VarS54 = un2.w(Unit.class, null);
                }
                h56 h56Var131112 = new h56(x93VarS54);
                j56.a().put(Unit.class, h56Var131112);
                h56Var54 = h56Var131112;
            }
            String str13 = str;
            u47 u47Var31113 = new u47(str13, kdVarArr61113, h56Var54, new pi(14));
            u47Var31113.f(qd5Var21118.c());
            u47Var31113.e();
            qd5Var21118.b(u47Var31113);
            qd5 qd5Var21119 = new qd5(ih0Var11.m().a(), "isLoaded");
            kd[] kdVarArr61114 = {new kd(qd5Var21119.c())};
            h56Var55 = (h56) j56.a().get(Boolean.class);
            if (h56Var55 == null) {
                x93VarS55 = un2.s(Boolean.class);
                if (x93VarS55 == null) {
                    x93VarS55 = un2.w(Boolean.class, null);
                }
                h56 h56Var131113 = new h56(x93VarS55);
                j56.a().put(Boolean.class, h56Var131113);
                h56Var55 = h56Var131113;
            }
            u47 u47Var31114 = new u47("get", kdVarArr61114, h56Var55, new bp(this, 29));
            u47Var31114.f(qd5Var21119.c());
            u47Var31114.e();
            qd5Var21119.a(u47Var31114);
            ih0Var11.i().put("isLoaded", qd5Var21119);
            qd5 qd5Var3111 = new qd5(ih0Var11.m().a(), "isBuffering");
            kd[] kdVarArr61115 = {new kd(qd5Var3111.c())};
            h56Var56 = (h56) j56.a().get(Boolean.class);
            if (h56Var56 == null) {
                x93VarS56 = un2.s(Boolean.class);
                if (x93VarS56 == null) {
                    x93VarS56 = un2.w(Boolean.class, null);
                }
                h56 h56Var131114 = new h56(x93VarS56);
                j56.a().put(Boolean.class, h56Var131114);
                h56Var56 = h56Var131114;
            }
            u47 u47Var31115 = new u47("get", kdVarArr61115, h56Var56, new tp(this, 0));
            u47Var31115.f(qd5Var3111.c());
            u47Var31115.e();
            qd5Var3111.a(u47Var31115);
            ih0Var11.i().put("isBuffering", qd5Var3111);
            String str14 = str3;
            qd5 qd5Var3112 = new qd5(ih0Var11.m().a(), str14);
            kd[] kdVarArr61116 = {new kd(qd5Var3112.c())};
            h56Var57 = (h56) j56.a().get(Double.class);
            if (h56Var57 == null) {
                x93VarS57 = un2.s(Double.class);
                if (x93VarS57 == null) {
                    x93VarS57 = un2.w(Double.class, null);
                }
                h56 h56Var131115 = new h56(x93VarS57);
                j56.a().put(Double.class, h56Var131115);
                h56Var57 = h56Var131115;
            }
            u47 u47Var31116 = new u47("get", kdVarArr61116, h56Var57, new tp(this, 1));
            u47Var31116.f(qd5Var3112.c());
            u47Var31116.e();
            qd5Var3112.a(u47Var31116);
            ih0Var11.i().put(str14, qd5Var3112);
            qd5 qd5Var3113 = new qd5(ih0Var11.m().a(), "duration");
            kd[] kdVarArr61117 = {new kd(qd5Var3113.c())};
            h56Var58 = (h56) j56.a().get(Double.class);
            if (h56Var58 == null) {
                x93VarS58 = un2.s(Double.class);
                if (x93VarS58 == null) {
                    x93VarS58 = un2.w(Double.class, null);
                }
                h56 h56Var131116 = new h56(x93VarS58);
                j56.a().put(Double.class, h56Var131116);
                h56Var58 = h56Var131116;
            }
            u47 u47Var31117 = new u47("get", kdVarArr61117, h56Var58, new bp(this, 22));
            u47Var31117.f(qd5Var3113.c());
            u47Var31117.e();
            qd5Var3113.a(u47Var31117);
            ih0Var11.i().put("duration", qd5Var3113);
            qd5 qd5Var3114 = new qd5(ih0Var11.m().a(), "volume");
            kd[] kdVarArr61118 = {new kd(qd5Var3114.c())};
            h56Var59 = (h56) j56.a().get(Float.class);
            if (h56Var59 == null) {
                x93VarS59 = un2.s(Float.class);
                if (x93VarS59 == null) {
                    x93VarS59 = un2.w(Float.class, null);
                }
                h56 h56Var131117 = new h56(x93VarS59);
                j56.a().put(Float.class, h56Var131117);
                h56Var59 = h56Var131117;
            }
            u47 u47Var31118 = new u47("get", kdVarArr61118, h56Var59, new bp(this, 23));
            u47Var31118.f(qd5Var3114.c());
            u47Var31118.e();
            qd5Var3114.a(u47Var31118);
            ih0Var11.i().put("volume", qd5Var3114);
            kd kdVar131111 = new kd(qd5Var3114.c());
            Map map61118 = od.a;
            kdVar82 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.TRUE));
            if (kdVar82 == null) {
                try {
                    objF58 = new lh7(q40.H(kz4.f), sp.H);
                } catch (Throwable th81117) {
                    objF58 = tn2.f(th81117);
                }
                if (a56.b(objF58)) {
                    objF58 = null;
                }
                lh7VarG53 = (lh7) objF58;
                if (lh7VarG53 == null) {
                    lh7VarG53 = x78.G(iz5.b(Float.class));
                }
                kdVar82 = new kd(lh7VarG53, null);
            }
            kd[] kdVarArr61119 = {kdVar131111, kdVar82};
            h56Var60 = (h56) j56.a().get(Unit.class);
            if (h56Var60 == null) {
                x93VarS60 = un2.s(Unit.class);
                if (x93VarS60 == null) {
                    x93VarS60 = un2.w(Unit.class, null);
                }
                h56 h56Var131118 = new h56(x93VarS60);
                j56.a().put(Unit.class, h56Var131118);
                h56Var60 = h56Var131118;
            }
            u47 u47Var31119 = new u47(str13, kdVarArr61119, h56Var60, new pi(15));
            u47Var31119.f(qd5Var3114.c());
            u47Var31119.e();
            qd5Var3114.b(u47Var31119);
            qd5 qd5Var3115 = new qd5(ih0Var11.m().a(), "playbackRate");
            kd[] kdVarArr71110 = {new kd(qd5Var3115.c())};
            h56Var61 = (h56) j56.a().get(Float.class);
            if (h56Var61 == null) {
                x93VarS61 = un2.s(Float.class);
                if (x93VarS61 == null) {
                    x93VarS61 = un2.w(Float.class, null);
                }
                h56 h56Var131119 = new h56(x93VarS61);
                j56.a().put(Float.class, h56Var131119);
                h56Var61 = h56Var131119;
            }
            u47 u47Var415 = new u47("get", kdVarArr71110, h56Var61, new bp(this, 24));
            u47Var415.f(qd5Var3115.c());
            u47Var415.e();
            qd5Var3115.a(u47Var415);
            ih0Var11.i().put("playbackRate", qd5Var3115);
            kd kdVar131112 = new kd(qd5Var3115.c());
            Map map61119 = od.a;
            kdVar83 = (kd) od.a().get(new Pair(iz5.a(Float.class), Boolean.FALSE));
            if (kdVar83 == null) {
                try {
                    objF59 = new lh7(q40.H(kz4.e), sp.I);
                } catch (Throwable th81118) {
                    objF59 = tn2.f(th81118);
                }
                if (a56.b(objF59)) {
                    objF59 = null;
                }
                lh7VarG54 = (lh7) objF59;
                if (lh7VarG54 == null) {
                    lh7VarG54 = x78.G(iz5.d(cls19));
                }
                kdVar83 = new kd(lh7VarG54, null);
            }
            kd[] kdVarArr71111 = {kdVar131112, kdVar83};
            h56Var62 = (h56) j56.a().get(Unit.class);
            if (h56Var62 == null) {
                x93VarS62 = un2.s(Unit.class);
                if (x93VarS62 == null) {
                    x93VarS62 = un2.w(Unit.class, null);
                }
                h56 h56Var141110 = new h56(x93VarS62);
                j56.a().put(Unit.class, h56Var141110);
                h56Var62 = h56Var141110;
            }
            u47 u47Var416 = new u47(str13, kdVarArr71111, h56Var62, new tp(this, 2));
            u47Var416.f(qd5Var3115.c());
            u47Var416.e();
            qd5Var3115.b(u47Var416);
            qd5 qd5Var3116 = new qd5(ih0Var11.m().a(), "loop");
            kd[] kdVarArr71112 = {new kd(qd5Var3116.c())};
            h56Var63 = (h56) j56.a().get(String.class);
            if (h56Var63 == null) {
                x93VarS63 = un2.s(String.class);
                if (x93VarS63 == null) {
                    x93VarS63 = un2.w(String.class, null);
                }
                h56 h56Var141111 = new h56(x93VarS63);
                j56.a().put(String.class, h56Var141111);
                h56Var63 = h56Var141111;
            }
            u47 u47Var417 = new u47("get", kdVarArr71112, h56Var63, new pi(10));
            u47Var417.f(qd5Var3116.c());
            u47Var417.e();
            qd5Var3116.a(u47Var417);
            ih0Var11.i().put("loop", qd5Var3116);
            kd kdVar131113 = new kd(qd5Var3116.c());
            Map map71110 = od.a;
            kdVar84 = (kd) od.a().get(new Pair(iz5.a(cls23), Boolean.FALSE));
            if (kdVar84 == null) {
                try {
                    objF84 = new lh7(q40.H(kz4.a(cls23, false, null)), sp.J);
                } catch (Throwable th81119) {
                    objF84 = tn2.f(th81119);
                }
                if (a56.b(objF84)) {
                    objF84 = null;
                }
                lh7VarG79 = (lh7) objF84;
                if (lh7VarG79 == null) {
                    lh7VarG79 = x78.G(iz5.d(cls23));
                }
                kdVar84 = new kd(lh7VarG79, null);
            }
            kd[] kdVarArr71113 = {kdVar131113, kdVar84};
            h56Var64 = (h56) j56.a().get(Unit.class);
            if (h56Var64 == null) {
                x93VarS64 = un2.s(Unit.class);
                if (x93VarS64 == null) {
                    x93VarS64 = un2.w(Unit.class, null);
                }
                h56 h56Var141112 = new h56(x93VarS64);
                j56.a().put(Unit.class, h56Var141112);
                h56Var64 = h56Var141112;
            }
            u47 u47Var418 = new u47(str13, kdVarArr71113, h56Var64, new tp(this, 3));
            u47Var418.f(qd5Var3116.c());
            u47Var418.e();
            qd5Var3116.b(u47Var418);
            qd5 qd5Var3117 = new qd5(ih0Var11.m().a(), "currentStatus");
            kd[] kdVarArr71114 = {new kd(qd5Var3117.c())};
            h56Var65 = (h56) j56.a().get(Map.class);
            if (h56Var65 == null) {
                x93VarS65 = un2.s(Map.class);
                if (x93VarS65 == null) {
                    x93VarS65 = un2.w(Map.class, null);
                }
                h56 h56Var141113 = new h56(x93VarS65);
                j56.a().put(Map.class, h56Var141113);
                h56Var65 = h56Var141113;
            }
            u47 u47Var419 = new u47("get", kdVarArr71114, h56Var65, new bp(this, 25));
            u47Var419.f(qd5Var3117.c());
            u47Var419.e();
            qd5Var3117.a(u47Var419);
            ih0Var11.i().put("currentStatus", qd5Var3117);
            ih7VarH25 = ih0Var11.h();
            Map map71111 = od.a;
            kdVar85 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar85 == null) {
                try {
                    objF83 = new lh7(q40.H(kz4.a(cls21, false, null)), op.V);
                } catch (Throwable th91110) {
                    objF83 = tn2.f(th91110);
                }
                if (a56.b(objF83)) {
                    objF83 = null;
                }
                lh7VarG78 = (lh7) objF83;
                if (lh7VarG78 == null) {
                    lh7VarG78 = x78.G(iz5.d(cls21));
                }
                kdVar85 = new kd(lh7VarG78, ih7VarH25);
            }
            kd[] kdVarArr71115 = {kdVar85};
            h56Var66 = (h56) j56.a().get(Unit.class);
            if (h56Var66 == null) {
                x93VarS66 = un2.s(Unit.class);
                if (x93VarS66 == null) {
                    x93VarS66 = un2.w(Unit.class, null);
                }
                h56 h56Var141114 = new h56(x93VarS66);
                j56.a().put(Unit.class, h56Var141114);
                h56Var66 = h56Var141114;
            }
            ih0Var11.j().put("play", new u47("play", kdVarArr71115, h56Var66, new bp(this, 15)));
            ih7VarH26 = ih0Var11.h();
            Map map71112 = od.a;
            kdVar86 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar86 == null) {
                try {
                    objF82 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.C);
                } catch (Throwable th91111) {
                    objF82 = tn2.f(th91111);
                }
                if (a56.b(objF82)) {
                    objF82 = null;
                }
                lh7VarG77 = (lh7) objF82;
                if (lh7VarG77 == null) {
                    lh7VarG77 = x78.G(iz5.d(cls21));
                }
                kdVar86 = new kd(lh7VarG77, ih7VarH26);
            }
            kd[] kdVarArr71116 = {kdVar86};
            h56Var67 = (h56) j56.a().get(Unit.class);
            if (h56Var67 == null) {
                x93VarS67 = un2.s(Unit.class);
                if (x93VarS67 == null) {
                    x93VarS67 = un2.w(Unit.class, null);
                }
                h56 h56Var141115 = new h56(x93VarS67);
                j56.a().put(Unit.class, h56Var141115);
                h56Var67 = h56Var141115;
            }
            String str15 = str2;
            ih0Var11.j().put(str15, new u47(str15, kdVarArr71116, h56Var67, new bp(this, 19)));
            ih7VarH27 = ih0Var11.h();
            Map map71113 = od.a;
            kdVar87 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar87 == null) {
                try {
                    objF81 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.D);
                } catch (Throwable th91112) {
                    objF81 = tn2.f(th91112);
                }
                if (a56.b(objF81)) {
                    objF81 = null;
                }
                lh7VarG76 = (lh7) objF81;
                if (lh7VarG76 == null) {
                    lh7VarG76 = x78.G(iz5.d(cls21));
                }
                kdVar87 = new kd(lh7VarG76, ih7VarH27);
            }
            kd[] kdVarArr71117 = {kdVar87};
            h56Var68 = (h56) j56.a().get(Unit.class);
            if (h56Var68 == null) {
                x93VarS68 = un2.s(Unit.class);
                if (x93VarS68 == null) {
                    x93VarS68 = un2.w(Unit.class, null);
                }
                h56 h56Var141116 = new h56(x93VarS68);
                j56.a().put(Unit.class, h56Var141116);
                h56Var68 = h56Var141116;
            }
            ih0Var11.j().put("next", new u47("next", kdVarArr71117, h56Var68, new bp(this, 20)));
            ih7VarH28 = ih0Var11.h();
            Map map71114 = od.a;
            kdVar88 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar88 == null) {
                try {
                    objF80 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.E);
                } catch (Throwable th91113) {
                    objF80 = tn2.f(th91113);
                }
                if (a56.b(objF80)) {
                    objF80 = null;
                }
                lh7VarG75 = (lh7) objF80;
                if (lh7VarG75 == null) {
                    lh7VarG75 = x78.G(iz5.d(cls21));
                }
                kdVar88 = new kd(lh7VarG75, ih7VarH28);
            }
            kd[] kdVarArr71118 = {kdVar88};
            h56Var69 = (h56) j56.a().get(Unit.class);
            if (h56Var69 == null) {
                x93VarS69 = un2.s(Unit.class);
                if (x93VarS69 == null) {
                    x93VarS69 = un2.w(Unit.class, null);
                }
                h56 h56Var141117 = new h56(x93VarS69);
                j56.a().put(Unit.class, h56Var141117);
                h56Var69 = h56Var141117;
            }
            ih0Var11.j().put("previous", new u47("previous", kdVarArr71118, h56Var69, new bp(this, 21)));
            ih7VarH29 = ih0Var11.h();
            Map map71115 = od.a;
            kdVar89 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar89 != null) {
                kdVar90 = kdVar89;
            } else {
                try {
                    objF60 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.F);
                } catch (Throwable th91114) {
                    objF60 = tn2.f(th91114);
                }
                if (a56.b(objF60)) {
                    objF60 = null;
                }
                lh7VarG55 = (lh7) objF60;
                if (lh7VarG55 == null) {
                    lh7VarG55 = x78.G(iz5.d(cls21));
                }
                kdVar90 = new kd(lh7VarG55, ih7VarH29);
            }
            Map map71116 = od.a;
            kdVar91 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
            if (kdVar91 == null) {
                try {
                    objF61 = new lh7(q40.H(kz4.a), op.O);
                } catch (Throwable th91115) {
                    objF61 = tn2.f(th91115);
                }
                if (a56.b(objF61)) {
                    objF61 = null;
                }
                lh7VarG56 = (lh7) objF61;
                if (lh7VarG56 == null) {
                    lh7VarG56 = x78.G(iz5.d(cls31));
                }
                kdVar91 = new kd(lh7VarG56, ih7VarH29);
            }
            kd[] kdVarArr71119 = {kdVar90, kdVar91};
            h56Var70 = (h56) j56.a().get(Unit.class);
            if (h56Var70 == null) {
                x93VarS70 = un2.s(Unit.class);
                if (x93VarS70 == null) {
                    x93VarS70 = un2.w(Unit.class, null);
                }
                h56 h56Var141118 = new h56(x93VarS70);
                j56.a().put(Unit.class, h56Var141118);
                h56Var70 = h56Var141118;
            }
            ih0Var11.j().put("skipTo", new u47("skipTo", kdVarArr71119, h56Var70, new bp(this, 9)));
            ih7VarH30 = ih0Var11.h();
            Map map71117 = od.a;
            kdVar92 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar92 != null) {
                kdVar93 = kdVar92;
            } else {
                try {
                    objF62 = new lh7(q40.H(kz4.a(cls21, false, null)), op.J);
                } catch (Throwable th91116) {
                    objF62 = tn2.f(th91116);
                }
                if (a56.b(objF62)) {
                    objF62 = null;
                }
                lh7VarG57 = (lh7) objF62;
                if (lh7VarG57 == null) {
                    lh7VarG57 = x78.G(iz5.d(cls21));
                }
                kdVar93 = new kd(lh7VarG57, ih7VarH30);
            }
            Map map71118 = od.a;
            kdVar94 = (kd) od.a().get(new Pair(iz5.a(Double.class), Boolean.FALSE));
            if (kdVar94 == null) {
                try {
                    objF63 = new lh7(q40.H(kz4.g), op.K);
                } catch (Throwable th91117) {
                    objF63 = tn2.f(th91117);
                }
                if (a56.b(objF63)) {
                    objF63 = null;
                }
                lh7VarG58 = (lh7) objF63;
                if (lh7VarG58 == null) {
                    lh7VarG58 = x78.G(iz5.d(cls20));
                }
                kdVar94 = new kd(lh7VarG58, ih7VarH30);
            }
            kdVarArr4 = new kd[]{kdVar93, kdVar94};
            piVar2 = new pi(9);
            if (t73.d(Unit.class, cls31)) {
                imVar10 = new j30("seekTo", kdVarArr4, piVar2, 3);
                cls24 = cls14;
            } else {
                cls24 = cls14;
                if (t73.d(Unit.class, cls24)) {
                    imVar10 = new j30("seekTo", kdVarArr4, piVar2, 0);
                } else if (t73.d(Unit.class, cls20)) {
                    imVar10 = new j30("seekTo", kdVarArr4, piVar2, 1);
                } else if (t73.d(Unit.class, cls19)) {
                    imVar10 = new j30("seekTo", kdVarArr4, piVar2, 2);
                } else if (t73.d(Unit.class, String.class)) {
                    imVar10 = new j30("seekTo", kdVarArr4, piVar2, 4);
                } else {
                    imVar10 = new im("seekTo", kdVarArr4, piVar2, 1);
                }
            }
            ih0Var11.f().put("seekTo", imVar10);
            imVar10.g();
            ih7VarH31 = ih0Var11.h();
            Map map71119 = od.a;
            kdVar95 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar95 != null) {
                kdVar96 = kdVar95;
            } else {
                try {
                    objF64 = new lh7(q40.H(kz4.a(cls21, false, null)), op.P);
                } catch (Throwable th91118) {
                    objF64 = tn2.f(th91118);
                }
                if (a56.b(objF64)) {
                    objF64 = null;
                }
                lh7VarG59 = (lh7) objF64;
                if (lh7VarG59 == null) {
                    lh7VarG59 = x78.G(iz5.d(cls21));
                }
                kdVar96 = new kd(lh7VarG59, ih7VarH31);
            }
            Map map81110 = od.a;
            kdVar97 = (kd) od.a().get(new Pair(iz5.a(cls22), Boolean.FALSE));
            if (kdVar97 != null) {
                cls25 = cls22;
            } else {
                try {
                    cls25 = cls22;
                    try {
                        objF65 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.Q);
                    } catch (Throwable th91119) {
                        th9 = th91119;
                        objF65 = tn2.f(th9);
                    }
                } catch (Throwable th101110) {
                    th9 = th101110;
                    cls25 = cls22;
                }
                if (a56.b(objF65)) {
                    objF65 = null;
                }
                lh7VarG60 = (lh7) objF65;
                if (lh7VarG60 == null) {
                    lh7VarG60 = x78.G(iz5.d(cls25));
                }
                kdVar97 = new kd(lh7VarG60, ih7VarH31);
            }
            kd[] kdVarArr8114 = {kdVar96, kdVar97};
            h56Var71 = (h56) j56.a().get(Unit.class);
            if (h56Var71 == null) {
                x93VarS71 = un2.s(Unit.class);
                if (x93VarS71 == null) {
                    x93VarS71 = un2.w(Unit.class, null);
                }
                h56 h56Var141119 = new h56(x93VarS71);
                j56.a().put(Unit.class, h56Var141119);
                h56Var71 = h56Var141119;
            }
            ih0Var11.j().put("add", new u47("add", kdVarArr8114, h56Var71, new bp(this, 10)));
            ih7VarH32 = ih0Var11.h();
            Map map81111 = od.a;
            kdVar98 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar98 != null) {
                kdVar99 = kdVar98;
            } else {
                try {
                    objF66 = new lh7(q40.H(kz4.a(cls21, false, null)), op.R);
                } catch (Throwable th101111) {
                    objF66 = tn2.f(th101111);
                }
                if (a56.b(objF66)) {
                    objF66 = null;
                }
                lh7VarG61 = (lh7) objF66;
                if (lh7VarG61 == null) {
                    lh7VarG61 = x78.G(iz5.d(cls21));
                }
                kdVar99 = new kd(lh7VarG61, ih7VarH32);
            }
            Map map81112 = od.a;
            kdVar100 = (kd) od.a().get(new Pair(iz5.a(cls25), Boolean.FALSE));
            if (kdVar100 != null) {
                kdVar101 = kdVar100;
            } else {
                try {
                    objF67 = new lh7(q40.H(kz4.a(cls25, false, nr.a)), op.S);
                } catch (Throwable th101112) {
                    objF67 = tn2.f(th101112);
                }
                if (a56.b(objF67)) {
                    objF67 = null;
                }
                lh7VarG62 = (lh7) objF67;
                if (lh7VarG62 == null) {
                    lh7VarG62 = x78.G(iz5.d(cls25));
                }
                kdVar101 = new kd(lh7VarG62, ih7VarH32);
            }
            Map map81113 = od.a;
            kdVar102 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
            if (kdVar102 == null) {
                try {
                    objF68 = new lh7(q40.H(kz4.a), op.T);
                } catch (Throwable th101113) {
                    objF68 = tn2.f(th101113);
                }
                if (a56.b(objF68)) {
                    objF68 = null;
                }
                lh7VarG63 = (lh7) objF68;
                if (lh7VarG63 == null) {
                    lh7VarG63 = x78.G(iz5.d(cls31));
                }
                kdVar102 = new kd(lh7VarG63, ih7VarH32);
            }
            kd[] kdVarArr8115 = {kdVar99, kdVar101, kdVar102};
            h56Var72 = (h56) j56.a().get(Unit.class);
            if (h56Var72 == null) {
                x93VarS72 = un2.s(Unit.class);
                if (x93VarS72 == null) {
                    x93VarS72 = un2.w(Unit.class, null);
                }
                h56 h56Var15111 = new h56(x93VarS72);
                j56.a().put(Unit.class, h56Var15111);
                h56Var72 = h56Var15111;
            }
            ih0Var11.j().put("insert", new u47("insert", kdVarArr8115, h56Var72, new bp(this, 11)));
            ih7VarH33 = ih0Var11.h();
            Map map81114 = od.a;
            kdVar103 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar103 != null) {
                kdVar104 = kdVar103;
            } else {
                try {
                    objF69 = new lh7(q40.H(kz4.a(cls21, false, null)), op.U);
                } catch (Throwable th101114) {
                    objF69 = tn2.f(th101114);
                }
                if (a56.b(objF69)) {
                    objF69 = null;
                }
                lh7VarG64 = (lh7) objF69;
                if (lh7VarG64 == null) {
                    lh7VarG64 = x78.G(iz5.d(cls21));
                }
                kdVar104 = new kd(lh7VarG64, ih7VarH33);
            }
            Map map81115 = od.a;
            kdVar105 = (kd) od.a().get(new Pair(iz5.a(Integer.class), Boolean.FALSE));
            if (kdVar105 == null) {
                try {
                    objF70 = new lh7(q40.H(kz4.a), op.W);
                } catch (Throwable th101115) {
                    objF70 = tn2.f(th101115);
                }
                if (a56.b(objF70)) {
                    objF70 = null;
                }
                lh7VarG65 = (lh7) objF70;
                if (lh7VarG65 == null) {
                    lh7VarG65 = x78.G(iz5.d(cls31));
                }
                kdVar105 = new kd(lh7VarG65, ih7VarH33);
            }
            kd[] kdVarArr8116 = {kdVar104, kdVar105};
            h56Var73 = (h56) j56.a().get(Unit.class);
            if (h56Var73 == null) {
                x93VarS73 = un2.s(Unit.class);
                if (x93VarS73 == null) {
                    x93VarS73 = un2.w(Unit.class, null);
                }
                h56 h56Var15112 = new h56(x93VarS73);
                j56.a().put(Unit.class, h56Var15112);
                h56Var73 = h56Var15112;
            }
            ih0Var11.j().put("remove", new u47("remove", kdVarArr8116, h56Var73, new bp(this, 12)));
            ih7VarH34 = ih0Var11.h();
            Map map81116 = od.a;
            kdVar106 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar106 == null) {
                try {
                    objF79 = new lh7(q40.H(kz4.a(cls21, false, null)), op.X);
                } catch (Throwable th101116) {
                    objF79 = tn2.f(th101116);
                }
                if (a56.b(objF79)) {
                    objF79 = null;
                }
                lh7VarG74 = (lh7) objF79;
                if (lh7VarG74 == null) {
                    lh7VarG74 = x78.G(iz5.d(cls21));
                }
                kdVar106 = new kd(lh7VarG74, ih7VarH34);
            }
            kd[] kdVarArr8117 = {kdVar106};
            h56Var74 = (h56) j56.a().get(Unit.class);
            if (h56Var74 == null) {
                x93VarS74 = un2.s(Unit.class);
                if (x93VarS74 == null) {
                    x93VarS74 = un2.w(Unit.class, null);
                }
                h56 h56Var15113 = new h56(x93VarS74);
                j56.a().put(Unit.class, h56Var15113);
                h56Var74 = h56Var15113;
            }
            ih0Var11.j().put("clear", new u47("clear", kdVarArr8117, h56Var74, new bp(this, 13)));
            ih7VarH35 = ih0Var11.h();
            Map map81117 = od.a;
            kdVar107 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar107 != null) {
                kdVar108 = kdVar107;
            } else {
                try {
                    objF71 = new lh7(q40.H(kz4.a(cls21, false, null)), op.Y);
                } catch (Throwable th101117) {
                    objF71 = tn2.f(th101117);
                }
                if (a56.b(objF71)) {
                    objF71 = null;
                }
                lh7VarG66 = (lh7) objF71;
                if (lh7VarG66 == null) {
                    lh7VarG66 = x78.G(iz5.d(cls21));
                }
                kdVar108 = new kd(lh7VarG66, ih7VarH35);
            }
            Map map81118 = od.a;
            kdVar109 = (kd) od.a().get(new Pair(iz5.a(Boolean.class), Boolean.FALSE));
            if (kdVar109 != null) {
                kdVar110 = kdVar109;
            } else {
                try {
                    objF72 = new lh7(q40.H(kz4.k), op.Z);
                } catch (Throwable th101118) {
                    objF72 = tn2.f(th101118);
                }
                if (a56.b(objF72)) {
                    objF72 = null;
                }
                lh7VarG67 = (lh7) objF72;
                if (lh7VarG67 == null) {
                    lh7VarG67 = x78.G(iz5.d(cls24));
                }
                kdVar110 = new kd(lh7VarG67, ih7VarH35);
            }
            Map map81119 = od.a;
            kdVar111 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
            if (kdVar111 != null) {
                kdVar112 = kdVar111;
                cls26 = cls8;
            } else {
                try {
                    cls26 = cls8;
                    try {
                        objF73 = new lh7(q40.H(kz4.a(cls26, true, gd4.a)), op.a0);
                    } catch (Throwable th101119) {
                        th10 = th101119;
                        objF73 = tn2.f(th10);
                    }
                } catch (Throwable th11112) {
                    th10 = th11112;
                    cls26 = cls8;
                }
                if (a56.b(objF73)) {
                    objF73 = null;
                }
                lh7VarG68 = (lh7) objF73;
                if (lh7VarG68 == null) {
                    lh7VarG68 = x78.G(iz5.b(cls26));
                }
                kdVar112 = new kd(lh7VarG68, ih7VarH35);
            }
            Map map915 = od.a;
            kdVar113 = (kd) od.a().get(new Pair(iz5.a(cls29), Boolean.TRUE));
            if (kdVar113 == null) {
                try {
                    cls27 = cls29;
                    try {
                        objF74 = new lh7(q40.H(kz4.a(cls27, true, so.a)), op.b0);
                    } catch (Throwable th11113) {
                        th11 = th11113;
                        objF74 = tn2.f(th11);
                    }
                } catch (Throwable th11114) {
                    th11 = th11114;
                    cls27 = cls29;
                }
                if (a56.b(objF74)) {
                    objF74 = null;
                }
                lh7VarG69 = (lh7) objF74;
                if (lh7VarG69 == null) {
                    lh7VarG69 = x78.G(iz5.b(cls27));
                }
                kdVar113 = new kd(lh7VarG69, ih7VarH35);
            }
            kd[] kdVarArr8118 = {kdVar108, kdVar110, kdVar112, kdVar113};
            h56Var75 = (h56) j56.a().get(Unit.class);
            if (h56Var75 == null) {
                x93VarS75 = un2.s(Unit.class);
                if (x93VarS75 == null) {
                    x93VarS75 = un2.w(Unit.class, null);
                }
                h56 h56Var15114 = new h56(x93VarS75);
                j56.a().put(Unit.class, h56Var15114);
                h56Var75 = h56Var15114;
            }
            ih0Var11.j().put("setActiveForLockScreen", new u47("setActiveForLockScreen", kdVarArr8118, h56Var75, new bp(this, 14)));
            ih7VarH36 = ih0Var11.h();
            Map map916 = od.a;
            kdVar114 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar114 != null) {
                kdVar115 = kdVar114;
            } else {
                try {
                    objF75 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.y);
                } catch (Throwable th11115) {
                    objF75 = tn2.f(th11115);
                }
                if (a56.b(objF75)) {
                    objF75 = null;
                }
                lh7VarG70 = (lh7) objF75;
                if (lh7VarG70 == null) {
                    lh7VarG70 = x78.G(iz5.d(cls21));
                }
                kdVar115 = new kd(lh7VarG70, ih7VarH36);
            }
            Map map917 = od.a;
            kdVar116 = (kd) od.a().get(new Pair(iz5.a(cls26), Boolean.FALSE));
            if (kdVar116 == null) {
                try {
                    objF76 = new lh7(q40.H(kz4.a(cls26, false, gd4.a)), sp.z);
                } catch (Throwable th11116) {
                    objF76 = tn2.f(th11116);
                }
                if (a56.b(objF76)) {
                    objF76 = null;
                }
                lh7VarG71 = (lh7) objF76;
                if (lh7VarG71 == null) {
                    lh7VarG71 = x78.G(iz5.d(cls26));
                }
                kdVar116 = new kd(lh7VarG71, ih7VarH36);
            }
            kd[] kdVarArr8119 = {kdVar115, kdVar116};
            h56Var76 = (h56) j56.a().get(Unit.class);
            if (h56Var76 == null) {
                x93VarS76 = un2.s(Unit.class);
                if (x93VarS76 == null) {
                    x93VarS76 = un2.w(Unit.class, null);
                }
                h56 h56Var15115 = new h56(x93VarS76);
                j56.a().put(Unit.class, h56Var15115);
                h56Var76 = h56Var15115;
            }
            ih0Var11.j().put("updateLockScreenMetadata", new u47("updateLockScreenMetadata", kdVarArr8119, h56Var76, new bp(this, 16)));
            ih7VarH37 = ih0Var11.h();
            Map map918 = od.a;
            kdVar117 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar117 == null) {
                try {
                    objF78 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.A);
                } catch (Throwable th11117) {
                    objF78 = tn2.f(th11117);
                }
                if (a56.b(objF78)) {
                    objF78 = null;
                }
                lh7VarG73 = (lh7) objF78;
                if (lh7VarG73 == null) {
                    lh7VarG73 = x78.G(iz5.d(cls21));
                }
                kdVar117 = new kd(lh7VarG73, ih7VarH37);
            }
            kd[] kdVarArr81110 = {kdVar117};
            h56Var77 = (h56) j56.a().get(Unit.class);
            if (h56Var77 == null) {
                x93VarS77 = un2.s(Unit.class);
                if (x93VarS77 == null) {
                    x93VarS77 = un2.w(Unit.class, null);
                }
                h56 h56Var15116 = new h56(x93VarS77);
                j56.a().put(Unit.class, h56Var15116);
                h56Var77 = h56Var15116;
            }
            ih0Var11.j().put("clearLockScreenControls", new u47("clearLockScreenControls", kdVarArr81110, h56Var77, new bp(this, 17)));
            ih7VarH38 = ih0Var11.h();
            Map map919 = od.a;
            kdVar118 = (kd) od.a().get(new Pair(iz5.a(cls21), Boolean.FALSE));
            if (kdVar118 == null) {
                try {
                    objF77 = new lh7(q40.H(kz4.a(cls21, false, null)), sp.B);
                } catch (Throwable th11118) {
                    objF77 = tn2.f(th11118);
                }
                if (a56.b(objF77)) {
                    objF77 = null;
                }
                lh7VarG72 = (lh7) objF77;
                if (lh7VarG72 == null) {
                    lh7VarG72 = x78.G(iz5.d(cls21));
                }
                kdVar118 = new kd(lh7VarG72, ih7VarH38);
            }
            kd[] kdVarArr81111 = {kdVar118};
            h56Var78 = (h56) j56.a().get(Unit.class);
            if (h56Var78 == null) {
                x93VarS78 = un2.s(Unit.class);
                if (x93VarS78 == null) {
                    x93VarS78 = un2.w(Unit.class, null);
                }
                h56 h56Var15117 = new h56(x93VarS78);
                j56.a().put(Unit.class, h56Var15117);
                h56Var78 = h56Var15117;
            }
            ih0Var11.j().put("destroy", new u47("destroy", kdVarArr81111, h56Var78, new bp(this, 18)));
            lf4Var.n().add(ih0Var11.l());
            mf4 mf4VarM4 = lf4Var.m();
            xq7.w();
            return mf4VarM4;
        } catch (Throwable th122) {
            xq7.w();
            throw th122;
        }
    }

    public final b82 g() {
        Collection collectionValues = this.c.values();
        collectionValues.getClass();
        cl clVar = new cl(1, collectionValues);
        Collection collectionValues2 = this.e.values();
        collectionValues2.getClass();
        return ij6.R(zk.Q(new dj6[]{clVar, new cl(1, collectionValues2)}));
    }

    public final ReactApplicationContext h() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final Uri i(String str) {
        if (h().getResources().getIdentifier(str, "raw", h().getPackageName()) == 0) {
            Uri uriFromFile = Uri.fromFile(new File(str));
            uriFromFile.getClass();
            return uriFromFile;
        }
        Uri uriBuild = new Uri.Builder().scheme("android.resource").authority(h().getPackageName()).appendPath("raw").appendPath(str).build();
        uriBuild.getClass();
        return uriBuild;
    }

    public final void l() {
        if (Build.VERSION.SDK_INT >= 26) {
            AudioFocusRequest audioFocusRequest = this.m;
            if (audioFocusRequest != null) {
                AudioManager audioManager = this.a;
                if (audioManager == null) {
                    t73.J("audioManager");
                    throw null;
                }
                jm.C(audioManager, audioFocusRequest);
            }
            this.m = null;
        } else if (this.n) {
            AudioManager audioManager2 = this.a;
            if (audioManager2 == null) {
                t73.J("audioManager");
                throw null;
            }
            audioManager2.abandonAudioFocus(this.r);
        }
        this.n = false;
        this.o = null;
        this.p = false;
        this.h = false;
    }

    public final void m() {
        if (this.n && this.q.isEmpty()) {
            if (this.h) {
                on1 on1Var = new on1(g());
                while (on1Var.hasNext()) {
                    BaseAudioPlayer baseAudioPlayer = (BaseAudioPlayer) ((r45) on1Var.next());
                    if (baseAudioPlayer.G0() || j(baseAudioPlayer)) {
                        return;
                    }
                }
            } else {
                on1 on1Var2 = new on1(g());
                while (on1Var2.hasNext()) {
                    r45 r45Var = (r45) on1Var2.next();
                    if (((BaseAudioPlayer) r45Var).E || j(r45Var)) {
                        return;
                    }
                }
            }
            l();
        }
    }

    public final xo n() {
        Integer numF;
        int iRequestAudioFocus;
        boolean z = this.h;
        xo xoVar = xo.x;
        if (z) {
            return xoVar;
        }
        boolean z2 = this.g;
        xo xoVar2 = xo.A;
        if (!z2 || (numF = f(this.i)) == null) {
            return xoVar2;
        }
        int iIntValue = numF.intValue();
        int i = Build.VERSION.SDK_INT;
        ho hoVar = this.r;
        if (i >= 26) {
            AudioFocusRequest.Builder builderG = jm.g(iIntValue);
            jm.x(builderG, new AudioAttributes.Builder().setContentType(2).build());
            jm.u(builderG);
            jm.v(builderG, hoVar);
            AudioFocusRequest audioFocusRequestA = jm.A(builderG);
            this.m = audioFocusRequestA;
            if (audioFocusRequestA != null) {
                AudioManager audioManager = this.a;
                if (audioManager == null) {
                    t73.J("audioManager");
                    throw null;
                }
                iRequestAudioFocus = jm.D(audioManager, audioFocusRequestA);
            } else {
                iRequestAudioFocus = 0;
            }
        } else {
            AudioManager audioManager2 = this.a;
            if (audioManager2 == null) {
                t73.J("audioManager");
                throw null;
            }
            iRequestAudioFocus = audioManager2.requestAudioFocus(hoVar, 3, iIntValue);
        }
        if (iRequestAudioFocus == 1) {
            this.p = false;
            this.n = true;
            this.o = numF;
            this.h = true;
            return xoVar;
        }
        if (iRequestAudioFocus != 2) {
            lx3 lx3VarF = getAppContext().f();
            if (lx3VarF != null) {
                lx3VarF.b(ix3.C, "expo-audio couldn't acquire audio focus, so playback won't start. On Android an app can't play in the background without an active media playback foreground service. Call setActiveForLockScreen(true) on the player to keep playback alive in the background.", null);
            }
            return xo.z;
        }
        this.p = false;
        this.n = true;
        this.o = numF;
        this.h = false;
        return xo.y;
    }

    public final Object o(pj2 pj2Var) {
        return qj8.y(getAppContext().h.x, new aq(0, null, pj2Var));
    }

    public final boolean p() {
        if (this.k) {
            return true;
        }
        AudioManager audioManager = this.a;
        if (audioManager != null) {
            return audioManager.getRingerMode() == 2;
        }
        t73.J("audioManager");
        throw null;
    }
}
