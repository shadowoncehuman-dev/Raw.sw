package defpackage;

import android.net.Uri;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.swmansion.rnscreens.ScreenFragment;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class w53 implements Function1 {
    public final /* synthetic */ int x;

    public /* synthetic */ w53(int i) {
        this.x = i;
    }

    public final Object invoke(Object obj) throws Exception {
        String strDecode;
        Long lValueOf = null;
        int i = 0;
        z = false;
        boolean z = false;
        switch (this.x) {
            case 0:
                char cCharValue = ((Character) obj).charValue();
                return Boolean.valueOf(cCharValue == 'T' || cCharValue == 't');
            case 1:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case 2:
                return Boolean.valueOf(((Character) obj).charValue() == ':');
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                char cCharValue2 = ((Character) obj).charValue();
                if ('0' <= cCharValue2 && cCharValue2 < ':') {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                qf4 qf4Var = (qf4) obj;
                qf4Var.getClass();
                return qf4Var.c.f;
            case 5:
                File file = (File) obj;
                file.getClass();
                return new ma3(Uri.fromFile(file));
            case 6:
                ci0 ci0Var = (ci0) obj;
                ci0Var.getClass();
                ci0.a(ci0Var, "JsonPrimitive", new rd3(new u7(23)));
                ci0.a(ci0Var, "JsonNull", new rd3(new u7(24)));
                ci0.a(ci0Var, "JsonLiteral", new rd3(new u7(25)));
                ci0.a(ci0Var, "JsonObject", new rd3(new u7(26)));
                ci0.a(ci0Var, "JsonArray", new rd3(new u7(27)));
                return Unit.INSTANCE;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                md3 md3Var = (md3) entry.getValue();
                StringBuilder sb = new StringBuilder();
                e17.a(sb, str);
                sb.append(':');
                sb.append(md3Var);
                return sb.toString();
            case 8:
                ((sn7) obj).getClass();
                return new ku3(true);
            case 9:
                w76 w76Var = (w76) obj;
                w76Var.getClass();
                j86 j86VarB0 = w76Var.B0("SELECT MAX(id) FROM logs");
                try {
                    if (j86VarB0.v0() && !j86VarB0.isNull(0)) {
                        lValueOf = Long.valueOf(j86VarB0.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    j86VarB0.close();
                }
            case 10:
                w76 w76Var2 = (w76) obj;
                w76Var2.getClass();
                j86 j86VarB1 = w76Var2.B0("SELECT MAX(id) FROM metrics");
                try {
                    if (j86VarB1.v0() && !j86VarB1.isNull(0)) {
                        lValueOf = Long.valueOf(j86VarB1.getLong(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    j86VarB1.close();
                }
            case 11:
                u46 u46Var = (u46) obj;
                u46Var.getClass();
                return String.valueOf(u46Var.x);
            case 12:
                WeakReference weakReference = (WeakReference) obj;
                weakReference.getClass();
                return Boolean.valueOf(weakReference.get() == null);
            case 13:
                WeakReference weakReference2 = (WeakReference) obj;
                weakReference2.getClass();
                return Boolean.valueOf(weakReference2.get() == null);
            case 14:
                String str2 = (String) obj;
                str2.getClass();
                int iP0 = m17.p0(str2, '=', 0, 6);
                if (iP0 < 0) {
                    return str2;
                }
                String strSubstring = str2.substring(0, iP0);
                try {
                    strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                    break;
                } catch (IllegalArgumentException unused) {
                    strDecode = strSubstring;
                }
                Set set = kn4.b;
                strDecode.getClass();
                String lowerCase = strDecode.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return set.contains(lowerCase) ? strSubstring.concat("=REDACTED") : str2;
            case 15:
                zc3 zc3Var = (zc3) obj;
                zc3Var.getClass();
                zc3Var.c = true;
                return Unit.INSTANCE;
            case 16:
                zc3 zc3Var2 = (zc3) obj;
                zc3Var2.getClass();
                zc3Var2.c = true;
                return Unit.INSTANCE;
            case 17:
                zc3 zc3Var3 = (zc3) obj;
                zc3Var3.getClass();
                zc3Var3.c = true;
                return Unit.INSTANCE;
            case 18:
                Class cls = (Class) obj;
                cls.getClass();
                return new fz4(new k66(cls), false, null);
            case 19:
                Class cls2 = (Class) obj;
                cls2.getClass();
                return new fz4(new k66(cls2), true, null);
            case 20:
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 21:
                ((Class) obj).getClass();
                return new ConcurrentHashMap();
            case 22:
                Map map = (Map) obj;
                map.getClass();
                return map;
            case 23:
                return Unit.INSTANCE;
            case 24:
                ((cn5) obj).getClass();
                return null;
            case 25:
                ((cn5) obj).getClass();
                return null;
            case 26:
                fv5 fv5Var = (fv5) obj;
                f14[] f14VarArr = ReadableMapBuffer.A;
                fv5Var.getClass();
                StringBuilder sb2 = new StringBuilder();
                int i2 = fv5Var.a;
                ReadableMapBuffer readableMapBuffer = fv5Var.b;
                ByteBuffer byteBuffer = readableMapBuffer.x;
                sb2.append(readableMapBuffer.x.getShort(i2) & 65535);
                sb2.append('=');
                switch (fv5Var.f().ordinal()) {
                    case 0:
                        fv5Var.a(f14.x);
                        sb2.append(readableMapBuffer.x.getInt(i2 + 4) == 1);
                        break;
                    case 1:
                        sb2.append(fv5Var.c());
                        break;
                    case 2:
                        sb2.append(fv5Var.b());
                        break;
                    case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                        sb2.append('\"');
                        sb2.append(fv5Var.e());
                        sb2.append('\"');
                        break;
                    case 4:
                        sb2.append(fv5Var.d().toString());
                        break;
                    case 5:
                        fv5Var.a(f14.C);
                        sb2.append(byteBuffer.getLong(i2 + 4));
                        break;
                    case 6:
                        fv5Var.a(f14.D);
                        int i3 = byteBuffer.getInt(i2 + 4) + readableMapBuffer.c(readableMapBuffer.z);
                        int[] iArr = new int[byteBuffer.getInt(i2 + 8) / 4];
                        ByteBuffer byteBufferOrder = byteBuffer.duplicate().order(byteBuffer.order());
                        byteBufferOrder.position(i3);
                        byteBufferOrder.asIntBuffer().get(iArr);
                        String string = Arrays.toString(iArr);
                        string.getClass();
                        sb2.append(string);
                        break;
                    case 7:
                        fv5Var.a(f14.E);
                        int i4 = byteBuffer.getInt(i2 + 4) + readableMapBuffer.c(readableMapBuffer.z);
                        double[] dArr = new double[byteBuffer.getInt(i2 + 8) / 8];
                        ByteBuffer byteBufferOrder2 = byteBuffer.duplicate().order(byteBuffer.order());
                        byteBufferOrder2.position(i4);
                        byteBufferOrder2.asDoubleBuffer().get(dArr);
                        String string2 = Arrays.toString(dArr);
                        string2.getClass();
                        sb2.append(string2);
                        break;
                    case 8:
                        fv5Var.a(f14.F);
                        ArrayList arrayList = new ArrayList();
                        int i5 = byteBuffer.getInt(i2 + 4) + readableMapBuffer.c(readableMapBuffer.z);
                        int i6 = byteBuffer.getInt(i2 + 8);
                        while (i < i6) {
                            int i7 = byteBuffer.getInt(i5 + i);
                            int i8 = i + 4;
                            arrayList.add(readableMapBuffer.a(i5 + i8));
                            i = i8 + i7;
                        }
                        sb2.append(arrayList.toString());
                        break;
                    default:
                        c82.b();
                        return null;
                }
                return sb2;
            case 27:
                ((sn7) obj).getClass();
                return new ku3(true);
            case 28:
                af6 af6Var = (af6) obj;
                af6Var.getClass();
                return Boolean.valueOf(((ScreenFragment) af6Var).e0().getActivityState() == ae6.x);
            default:
                af6 af6Var2 = (af6) obj;
                af6Var2.getClass();
                return Boolean.valueOf(af6Var2.b());
        }
    }

    public /* synthetic */ w53(bn5 bn5Var, int i) {
        this.x = i;
    }
}
