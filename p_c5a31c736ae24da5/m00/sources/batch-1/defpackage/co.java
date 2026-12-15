package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class co {
    public static final co c = new co(e33.o(bo.d));
    public static final g06 d;
    public static final i33 e;
    public final SparseArray a = new SparseArray();
    public final int b;

    static {
        Object[] objArr = {2, 5, 6};
        vj8.b(3, objArr);
        d = e33.i(3, objArr);
        qi2 qi2Var = new qi2(4);
        qi2Var.Q(5, 6);
        qi2Var.Q(17, 6);
        qi2Var.Q(7, 6);
        qi2Var.Q(30, 10);
        qi2Var.Q(18, 6);
        qi2Var.Q(6, 8);
        qi2Var.Q(8, 8);
        qi2Var.Q(14, 8);
        e = qi2Var.h(true);
    }

    public co(g06 g06Var) {
        for (int i = 0; i < g06Var.A; i++) {
            bo boVar = (bo) g06Var.get(i);
            this.a.put(boVar.a, boVar);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((bo) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
    }

    public static g06 a(int i, int[] iArr) {
        b33 b33VarJ = e33.j();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            b33VarJ.c(new bo(i2, i));
        }
        return b33VarJ.g();
    }

    public static co b(Context context, yn ynVar, AudioDeviceInfo audioDeviceInfo) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ynVar, audioDeviceInfo);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a */
    /* JADX WARN: Code duplicated, block: B:84:0x0219 */
    /* JADX WARN: Code duplicated, block: B:86:0x0221 */
    public static co c(Context context, Intent intent, yn ynVar, AudioDeviceInfo audioDeviceInfo) {
        AudioManager audioManagerM = to.m(context);
        if (audioDeviceInfo == null) {
            if (Build.VERSION.SDK_INT >= 33) {
                List listU = o5.u(audioManagerM, ynVar.b());
                if (listU.isEmpty()) {
                    audioDeviceInfo = null;
                } else {
                    audioDeviceInfo = (AudioDeviceInfo) listU.get(0);
                }
            } else {
                audioDeviceInfo = null;
            }
        }
        int i = Build.VERSION.SDK_INT;
        i33 i33Var = e;
        if (i >= 33 && (sq7.M(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List listC = o5.C(audioManagerM, ynVar.b());
            HashMap map = new HashMap();
            map.put(2, new HashSet(ml6.a(new int[]{12})));
            for (int i2 = 0; i2 < listC.size(); i2++) {
                AudioProfile audioProfileJ = ym.j(listC.get(i2));
                if (ym.b(audioProfileJ) != 1) {
                    int iA = ym.A(audioProfileJ);
                    if (sq7.J(iA) || i33Var.containsKey(Integer.valueOf(iA))) {
                        if (map.containsKey(Integer.valueOf(iA))) {
                            Set set = (Set) map.get(Integer.valueOf(iA));
                            set.getClass();
                            set.addAll(ml6.a(ym.z(audioProfileJ)));
                        } else {
                            map.put(Integer.valueOf(iA), new HashSet(ml6.a(ym.z(audioProfileJ))));
                        }
                    }
                }
            }
            b33 b33VarJ = e33.j();
            for (Map.Entry entry : map.entrySet()) {
                b33VarJ.c(new bo(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new co(b33VarJ.g());
        }
        AudioDeviceInfo[] devices = audioDeviceInfo == null ? audioManagerM.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo};
        r33 r33Var = new r33(4);
        r33Var.d(8, 7);
        if (i >= 31) {
            r33Var.d(26, 27);
        }
        if (i >= 33) {
            r33Var.c(30);
        }
        s33 s33VarG = r33Var.g();
        for (AudioDeviceInfo audioDeviceInfo2 : devices) {
            if (s33VarG.contains(Integer.valueOf(audioDeviceInfo2.getType()))) {
                return c;
            }
        }
        r33 r33Var2 = new r33(4);
        r33Var2.c(2);
        if (Build.VERSION.SDK_INT >= 29 && (sq7.M(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            b33 b33VarJ2 = e33.j();
            s33 s33VarC = i33Var.y;
            if (s33VarC == null) {
                s33VarC = i33Var.c();
                i33Var.y = s33VarC;
            }
            em7 em7VarH = s33VarC.h();
            while (em7VarH.hasNext()) {
                Integer num = (Integer) em7VarH.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= sq7.r(iIntValue) && g5.q(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), ynVar.b())) {
                    b33VarJ2.c(num);
                }
            }
            b33VarJ2.c(2);
            g06 g06VarG = b33VarJ2.g();
            g06VarG.getClass();
            r33Var2.e(g06VarG);
            return new co(a(10, ml6.P(r33Var2.g())));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    g06 g06Var = d;
                    g06Var.getClass();
                    r33Var2.e(g06Var);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            g06 g06Var2 = d;
            g06Var2.getClass();
            r33Var2.e(g06Var2);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new co(a(10, ml6.P(r33Var2.g())));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List listA = ml6.a(intArrayExtra);
            listA.getClass();
            r33Var2.e(listA);
        }
        return new co(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), ml6.P(r33Var2.g())));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x00f8 */
    public final Pair d(ue2 ue2Var, yn ynVar) {
        String str = ue2Var.n;
        str.getClass();
        int iD = je4.d(str, ue2Var.k);
        Integer numValueOf = Integer.valueOf(iD);
        i33 i33Var = e;
        if (!i33Var.containsKey(numValueOf)) {
            return null;
        }
        int i = 6;
        SparseArray sparseArray = this.a;
        if (iD == 18 && !sq7.l(sparseArray, 18)) {
            iD = 6;
        } else if ((iD == 8 && !sq7.l(sparseArray, 8)) || (iD == 30 && !sq7.l(sparseArray, 30))) {
            iD = 7;
        }
        if (!sq7.l(sparseArray, iD)) {
            return null;
        }
        bo boVar = (bo) sparseArray.get(iD);
        boVar.getClass();
        int iIntValue = boVar.b;
        s33 s33Var = boVar.c;
        int i2 = ue2Var.F;
        boolean zContains = false;
        if (i2 == -1 || iD == 18) {
            int i3 = ue2Var.G;
            if (i3 == -1) {
                i3 = 48000;
            }
            int i4 = boVar.a;
            if (s33Var == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    iIntValue = 10;
                    while (true) {
                        if (iIntValue <= 0) {
                            iIntValue = 0;
                            break;
                        }
                        int iS = sq7.s(iIntValue);
                        if (iS != 0 && g5.q(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i3).setChannelMask(iS).build(), ynVar.b())) {
                            break;
                        }
                        iIntValue--;
                    }
                } else {
                    Object obj = i33Var.get(Integer.valueOf(i4));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i2 = iIntValue;
        } else if (!ue2Var.n.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (s33Var != null) {
                int iS2 = sq7.s(i2);
                if (iS2 != 0) {
                    zContains = s33Var.contains(Integer.valueOf(iS2));
                }
            } else if (i2 <= iIntValue) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (i2 > 10) {
            return null;
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 > 28) {
            i = i2;
        } else if (i2 == 7) {
            i = 8;
        } else if (i2 != 3 && i2 != 4 && i2 != 5) {
            i = i2;
        }
        if (i5 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        int iS3 = sq7.s(i);
        if (iS3 == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iD), Integer.valueOf(iS3));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0018 */
    public final boolean equals(Object obj) {
        boolean zS;
        if (this != obj) {
            if (obj instanceof co) {
                co coVar = (co) obj;
                SparseArray sparseArray = coVar.a;
                String str = sq7.a;
                SparseArray sparseArray2 = this.a;
                if (sparseArray2 == null) {
                    if (sparseArray == null) {
                        zS = true;
                    } else {
                        zS = false;
                    }
                } else if (sparseArray == null) {
                    zS = false;
                } else if (Build.VERSION.SDK_INT >= 31) {
                    zS = y66.s(sparseArray2, sparseArray);
                } else {
                    int size = sparseArray2.size();
                    if (size == sparseArray.size()) {
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                if (Objects.equals(sparseArray2.valueAt(i), sparseArray.get(sparseArray2.keyAt(i)))) {
                                    i++;
                                }
                            } else {
                                zS = true;
                            }
                        }
                    }
                    zS = false;
                }
                if (!zS || this.b != coVar.b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode;
        String str = sq7.a;
        int i = Build.VERSION.SDK_INT;
        SparseArray sparseArray = this.a;
        if (i >= 31) {
            iHashCode = y66.b(sparseArray);
        } else {
            iHashCode = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i2)) + ((sparseArray.keyAt(i2) + (iHashCode * 31)) * 31);
            }
        }
        return (iHashCode * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + "]";
    }
}
