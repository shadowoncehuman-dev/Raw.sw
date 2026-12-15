package defpackage;

import android.graphics.PointF;
import android.util.Log;
import com.swmansion.reanimated.nativeProxy.EventHandler;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.crypto.CryptoModule;
import io.github.expo.modules.v2.types.TypeDescriptor;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class ul implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ ul(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws Exception {
        boolean z = false;
        switch (this.x) {
            case 0:
                Byte b = (Byte) obj;
                b.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b}, 1));
            case 1:
                String str = (String) obj;
                str.getClass();
                return "`" + str + "`";
            case 2:
                r45 r45Var = (r45) obj;
                r45Var.getClass();
                return Boolean.valueOf(bq.j(r45Var));
            case 3:
                r45 r45Var2 = (r45) obj;
                return Boolean.valueOf(((BaseAudioPlayer) r45Var2).E || bq.j(r45Var2));
            case 4:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case 5:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b3}, 1));
            case 6:
                ((Object[]) obj).getClass();
                return Unit.INSTANCE;
            case 7:
                Byte b4 = (Byte) obj;
                b4.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b4}, 1));
            case 8:
                Byte b5 = (Byte) obj;
                b5.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b5}, 1));
            case 9:
                dv0 dv0Var = (dv0) obj;
                if (dv0Var instanceof hv0) {
                    return (hv0) dv0Var;
                }
                return null;
            case 10:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.b = true;
                zc3Var.a = false;
                return Unit.INSTANCE;
            case 11:
                zc3 zc3Var2 = (zc3) obj;
                zc3Var2.getClass();
                zc3Var2.b = true;
                zc3Var2.a = false;
                return Unit.INSTANCE;
            case 12:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("DELETE FROM crash_reports");
                try {
                    j86VarB0.v0();
                    return Unit.INSTANCE;
                } finally {
                    j86VarB0.close();
                }
            case 13:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                j86 j86VarB1 = w76Var2.B0("SELECT * FROM crash_reports ORDER BY createdAt DESC");
                try {
                    int iN = qs5.n(j86VarB1, "id");
                    int iN2 = qs5.n(j86VarB1, "sessionId");
                    int iN3 = qs5.n(j86VarB1, "payload");
                    int iN4 = qs5.n(j86VarB1, "createdAt");
                    ArrayList arrayList = new ArrayList();
                    while (j86VarB1.v0()) {
                        arrayList.add(new ww0(j86VarB1.d0(iN), j86VarB1.isNull(iN2) ? null : j86VarB1.d0(iN2), j86VarB1.d0(iN3), j86VarB1.d0(iN4)));
                        break;
                    }
                    return arrayList;
                } finally {
                    j86VarB1.close();
                }
            case 14:
                byte bByteValue = ((Byte) obj).byteValue();
                TypeDescriptor.Simple simple = CryptoModule.b;
                f66.i(16);
                String string = Integer.toString((bByteValue & 255) + 256, 16);
                string.getClass();
                return string.substring(1);
            case 15:
                zc3 zc3Var3 = (zc3) obj;
                zc3Var3.getClass();
                zc3Var3.b = true;
                return Unit.INSTANCE;
            case 16:
                lh7 lh7Var = (lh7) obj;
                lh7Var.getClass();
                return lh7Var.toString();
            case 17:
                Exception exc = (Exception) obj;
                if (exc != null) {
                    Log.e("expo-updates", "UpdatesLogReader: error in purgeLogEntries", exc);
                }
                return Unit.INSTANCE;
            case 18:
                Enum r11 = (Enum) obj;
                int i = xs1.x;
                r11.getClass();
                return dr0.j("'", r11.name(), "'");
            case 19:
                return EventHandler.c((pj2) obj);
            case 20:
                ((tr5) obj).getClass();
                return null;
            case 21:
                tr5 tr5Var = (tr5) obj;
                tr5Var.getClass();
                return tr5Var.a();
            case 22:
                tr5 tr5Var2 = (tr5) obj;
                tr5Var2.getClass();
                return tr5Var2.b();
            case 23:
                ol7 ol7Var = (ol7) obj;
                ol7Var.getClass();
                return Boolean.valueOf(ol7Var.isFile());
            case 24:
                Pair pair = (Pair) obj;
                pair.getClass();
                File file = (File) pair.x;
                String path = ((File) pair.y).getPath();
                path.getClass();
                return Boolean.valueOf(u17.h0(path, file.getCanonicalPath() + "/", false));
            case 25:
                Byte b6 = (Byte) obj;
                b6.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b6}, 1));
            case 26:
                mm2 mm2Var = (mm2) obj;
                mm2Var.getClass();
                PointF pointF = om2.p;
                if (o71.c(mm2Var.h) && !mm2Var.M) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 27:
                return obj;
            case 28:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
            default:
                return Boolean.valueOf(((Character) obj).charValue() == '-');
        }
    }

    public /* synthetic */ ul(int i, Object obj) {
        this.x = i;
    }
}
