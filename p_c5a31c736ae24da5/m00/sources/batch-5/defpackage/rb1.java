package defpackage;

import android.media.AudioFormat;
import android.media.Spatializer;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class rb1 implements s95 {
    public final /* synthetic */ cc1 x;
    public final /* synthetic */ wb1 y;

    public /* synthetic */ rb1(cc1 cc1Var, wb1 wb1Var) {
        this.x = cc1Var;
        this.y = wb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006c */
    /* JADX WARN: Code duplicated, block: B:50:0x0089 */
    /* JADX WARN: Code duplicated, block: B:52:0x009c */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab */
    /* JADX WARN: Code duplicated, block: B:56:0x00af */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:59:0x00ba */
    /* JADX WARN: Code duplicated, block: B:60:0x00bc */
    /* JADX WARN: Code duplicated, block: B:61:0x00be */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4 */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6 */
    /* JADX WARN: Code duplicated, block: B:73:0x00e7 */
    public final boolean apply(Object obj) {
        Boolean bool;
        cj2 cj2Var;
        Spatializer spatializer;
        Spatializer spatializer2;
        cj2 cj2Var2;
        yn ynVar;
        int i;
        int iS;
        AudioFormat.Builder channelMask;
        int i2;
        boolean zJ;
        cj2 cj2Var3;
        ue2 ue2Var = (ue2) obj;
        cc1 cc1Var = this.x;
        cc1Var.getClass();
        if (this.y.A0 && ((bool = cc1Var.j) == null || !bool.booleanValue())) {
            int i3 = ue2Var.F;
            String str = ue2Var.n;
            if (i3 != -1 && i3 > 2) {
                if (str == null) {
                    if (Build.VERSION.SDK_INT >= 32 && (cj2Var = cc1Var.h) != null && cj2Var.y) {
                        spatializer = (Spatializer) cj2Var.z;
                        spatializer.getClass();
                        if (n5.i(n5.c(spatializer))) {
                            spatializer2 = (Spatializer) cc1Var.h.z;
                            spatializer2.getClass();
                            if (n5.l(n5.c(spatializer2))) {
                                cj2Var2 = cc1Var.h;
                                ynVar = cc1Var.i;
                                cj2Var2.getClass();
                                i = ue2Var.F;
                                if (Objects.equals(str, "audio/eac3-joc")) {
                                    if (i == 16) {
                                        i = 12;
                                    }
                                } else if (Objects.equals(str, "audio/iamf")) {
                                    if (i == -1) {
                                        i = 6;
                                    }
                                } else if (Objects.equals(str, "audio/ac4") && (i == 18 || i == 21)) {
                                    i = 24;
                                }
                                iS = sq7.s(i);
                                if (iS == 0) {
                                    zJ = false;
                                } else {
                                    channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iS);
                                    i2 = ue2Var.G;
                                    if (i2 != -1) {
                                        channelMask.setSampleRate(i2);
                                    }
                                    Spatializer spatializer3 = (Spatializer) cj2Var2.z;
                                    spatializer3.getClass();
                                    zJ = n5.j(n5.c(spatializer3), ynVar.b(), channelMask.build());
                                }
                                if (zJ) {
                                }
                            }
                        }
                    }
                    return false;
                }
                switch (str) {
                    case "audio/eac3-joc":
                    case "audio/ac3":
                    case "audio/ac4":
                    case "audio/eac3":
                        if (Build.VERSION.SDK_INT >= 32 && (cj2Var3 = cc1Var.h) != null && cj2Var3.y) {
                        }
                    default:
                        if (Build.VERSION.SDK_INT >= 32) {
                            spatializer = (Spatializer) cj2Var.z;
                            spatializer.getClass();
                            if (n5.i(n5.c(spatializer))) {
                                spatializer2 = (Spatializer) cc1Var.h.z;
                                spatializer2.getClass();
                                if (n5.l(n5.c(spatializer2))) {
                                    cj2Var2 = cc1Var.h;
                                    ynVar = cc1Var.i;
                                    cj2Var2.getClass();
                                    i = ue2Var.F;
                                    if (Objects.equals(str, "audio/eac3-joc")) {
                                        if (i == 16) {
                                            i = 12;
                                        }
                                    } else if (Objects.equals(str, "audio/iamf")) {
                                        if (i == -1) {
                                            i = 6;
                                        }
                                    } else if (Objects.equals(str, "audio/ac4")) {
                                        i = 24;
                                    }
                                    iS = sq7.s(i);
                                    if (iS == 0) {
                                        zJ = false;
                                    } else {
                                        channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iS);
                                        i2 = ue2Var.G;
                                        if (i2 != -1) {
                                            channelMask.setSampleRate(i2);
                                        }
                                        Spatializer spatializer4 = (Spatializer) cj2Var2.z;
                                        spatializer4.getClass();
                                        zJ = n5.j(n5.c(spatializer4), ynVar.b(), channelMask.build());
                                    }
                                    if (zJ) {
                                    }
                                }
                            }
                        }
                        return false;
                }
            }
        }
        return true;
    }
}
