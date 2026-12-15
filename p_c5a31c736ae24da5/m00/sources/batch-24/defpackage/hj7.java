package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.SoftAssertions;
import expo.modules.updates.db.UpdatesDatabase;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.File;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class hj7 {
    public static final ic3 a = new ic3("REMOVED_TASK", 1);
    public static final ic3 b = new ic3("CLOSED_EMPTY", 1);
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static boolean e;
    public static long f;
    public static final /* synthetic */ int g = 0;

    public static boolean A(char[] cArr, int i) {
        if (4 + i <= cArr.length) {
            for (int i2 = 0; i2 < 4; i2++) {
                if (f66.m(cArr[i + i2], "var(".charAt(i2), true)) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(ViewGroup viewGroup, MotionEvent motionEvent) {
        m66 m66Var;
        View view = viewGroup;
        while (true) {
            if (view instanceof m66) {
                m66Var = (m66) view;
                break;
            }
            Object parent = view.getParent();
            if (parent == null) {
                m66Var = null;
                break;
            } else {
                sn2.a(parent instanceof View);
                view = (View) parent;
            }
        }
        if (m66Var != null) {
            m66Var.b(viewGroup, motionEvent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(ViewGroup viewGroup, MotionEvent motionEvent) {
        m66 m66Var;
        View view = viewGroup;
        while (true) {
            if (view instanceof m66) {
                m66Var = (m66) view;
                break;
            }
            Object parent = view.getParent();
            if (parent == null) {
                m66Var = null;
                break;
            } else {
                sn2.a(parent instanceof View);
                view = (View) parent;
            }
        }
        if (m66Var != null) {
            m66Var.a(viewGroup, motionEvent);
        }
    }

    public static wc7 D(int i, int i2, yc7 yc7Var, MotionEvent motionEvent, long j, float f2, float f3, xc7 xc7Var) {
        xc7Var.getClass();
        SparseIntArray sparseIntArray = xc7Var.a;
        wc7 wc7Var = (wc7) wc7.f.f();
        if (wc7Var == null) {
            wc7Var = new wc7();
        }
        sn2.c(motionEvent);
        wc7Var.init(i, i2, motionEvent.getEventTime());
        short s = 0;
        SoftAssertions.assertCondition(j != Long.MIN_VALUE, "Gesture start time must be initialized");
        int action = motionEvent.getAction() & BinaryTag.TAGGED;
        if (action == 0) {
            sparseIntArray.put((int) j, 0);
        } else if (action == 1) {
            sparseIntArray.delete((int) j);
        } else if (action == 2) {
            int i3 = sparseIntArray.get((int) j, -1);
            if (i3 == -1) {
                of7.n("Tried to get non-existent cookie");
                return null;
            }
            s = (short) (i3 & 65535);
        } else if (action == 3) {
            sparseIntArray.delete((int) j);
        } else if (action == 5 || action == 6) {
            int i4 = (int) j;
            int i5 = sparseIntArray.get(i4, -1);
            if (i5 == -1) {
                of7.n("Tried to increment non-existent cookie");
                return null;
            }
            sparseIntArray.put(i4, i5 + 1);
        }
        wc7Var.a = MotionEvent.obtain(motionEvent);
        wc7Var.b = yc7Var;
        wc7Var.c = s;
        wc7Var.d = f2;
        wc7Var.e = f3;
        return wc7Var;
    }

    public static long G(byte[] bArr, int i) {
        int i2 = bArr[i];
        int i3 = bArr[i + 1];
        int i4 = bArr[i + 2];
        int i5 = bArr[i + 3];
        if ((i2 & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i2 = (i2 & 127) + StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        if ((i3 & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i3 = (i3 & 127) + StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        if ((i4 & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i4 = (i4 & 127) + StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        if ((i5 & StringScratchKt.STRING_SCRATCH_MIN_CAPACITY) == 128) {
            i5 = (i5 & 127) + StringScratchKt.STRING_SCRATCH_MIN_CAPACITY;
        }
        return (((long) i2) << 24) + (((long) i3) << 16) + (((long) i4) << 8) + ((long) i5);
    }

    public static final ol3 H(he5 he5Var, wi4 wi4Var) {
        he5Var.getClass();
        wi4Var.getClass();
        String strP = p(wi4Var, he5Var.z);
        List<fe5> list = he5Var.A;
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (fe5 fe5Var : list) {
            ee5 ee5Var = fe5Var.A;
            ee5Var.getClass();
            im3 im3VarI = I(ee5Var, wi4Var);
            Pair pair = im3VarI != null ? new Pair(wi4Var.getString(fe5Var.z), im3VarI) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return new ol3(strP, x14.a0(arrayList));
    }

    public static final im3 I(ee5 ee5Var, wi4 wi4Var) {
        ee5Var.getClass();
        wi4Var.getClass();
        boolean zBooleanValue = ya2.P.d(ee5Var.J).booleanValue();
        de5 de5Var = ee5Var.z;
        if (zBooleanValue) {
            int i = de5Var != null ? dv5.a[de5Var.ordinal()] : -1;
            if (i == 1) {
                return new em3((byte) ee5Var.A);
            }
            if (i == 2) {
                return new hm3((short) ee5Var.A);
            }
            if (i == 3) {
                return new fm3((int) ee5Var.A);
            }
            if (i == 4) {
                return new gm3(ee5Var.A);
            }
            jf4.q(ee5Var.z, "Cannot read value of unsigned type: ");
            return null;
        }
        switch (de5Var != null ? dv5.a[de5Var.ordinal()] : -1) {
            case -1:
                return null;
            case BinaryTag.BOOLEAN /* 0 */:
            default:
                c82.b();
                return null;
            case 1:
                return new tl3((byte) ee5Var.A);
            case BinaryTag.INT /* 2 */:
                return new cm3((short) ee5Var.A);
            case BinaryTag.LONG /* 3 */:
                return new yl3((int) ee5Var.A);
            case BinaryTag.FLOAT /* 4 */:
                return new bm3(ee5Var.A);
            case BinaryTag.DOUBLE /* 5 */:
                return new ul3((char) ee5Var.A);
            case BinaryTag.LIST /* 6 */:
                return new xl3(ee5Var.B);
            case BinaryTag.MAP /* 7 */:
                return new vl3(ee5Var.C);
            case 8:
                return new sl3(ee5Var.A != 0);
            case BinaryTag.BYTE_ARRAY /* 9 */:
                return new dm3(wi4Var.getString(ee5Var.D));
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                String strP = p(wi4Var, ee5Var.E);
                int i2 = ee5Var.I;
                return i2 == 0 ? new zl3(strP) : new ql3(strP, i2);
            case 11:
                return new wl3(p(wi4Var, ee5Var.E), wi4Var.getString(ee5Var.F));
            case 12:
                he5 he5Var = ee5Var.G;
                he5Var.getClass();
                return new pl3(H(he5Var, wi4Var));
            case 13:
                List<ee5> list = ee5Var.H;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (ee5 ee5Var2 : list) {
                    ee5Var2.getClass();
                    im3 im3VarI = I(ee5Var2, wi4Var);
                    if (im3VarI != null) {
                        arrayList.add(im3VarI);
                    }
                }
                return new rl3(arrayList);
        }
    }

    public static long J(byte[] bArr, int i) {
        long jG = G(bArr, i);
        long jG2 = G(bArr, i + 4);
        if (jG == 0 && jG2 == 0) {
            return 0L;
        }
        return ((jG2 * 1000) / 4294967296L) + ((jG - 2208988800L) * 1000);
    }

    public static void M(UpdatesDatabase updatesDatabase, bo7 bo7Var, String str, String str2) {
        updatesDatabase.getClass();
        str.getClass();
        o93 o93VarX = updatesDatabase.x();
        o93VarX.getClass();
        m93 m93Var = m93.z;
        String str3 = bo7Var.a;
        w04 w04Var = new w04(str2, 0, str);
        str3.getClass();
        e66 e66Var = o93VarX.a;
        e66Var.c();
        try {
            String strD = o93VarX.d(m93Var, str3);
            o93VarX.a("extraParams", str3);
            o93VarX.c(new p93("extraParams", (String) w04Var.invoke(strD), new Date(), str3));
            e66Var.u();
        } finally {
            e66Var.h();
        }
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:118:0x0130
     case -1811142715: goto B:113:0x0123
     case -1811142714: goto B:108:0x0116
     case -1811142713: goto B:103:0x0109
     case -1811142712: goto B:98:0x00fc
     case -1811142711: goto B:93:0x00ef
     case -1811142710: goto B:88:0x00e2
     case -1811142709: goto B:83:0x00d5
     case -1811142708: goto B:78:0x00c8
     case -1811142707: goto B:73:0x00bb
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:68:0x00ae
     case -1811142684: goto B:63:0x00a1
     case -1811142683: goto B:58:0x0094
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:53:0x0087
     case 80123372: goto B:48:0x007a
     case 80123373: goto B:43:0x006d
     case 80123374: goto B:38:0x0060
     case 80123375: goto B:33:0x0053
     case 80123376: goto B:28:0x0046
     case 80123377: goto B:23:0x0039
     case 80123378: goto B:18:0x002c
     case 80123379: goto B:13:0x001f
     case 80123380: goto B:8:0x0012
     default: goto B:313:? A[RegionRef:SW:6] (LINE:14)
    	at Oo00oo0OoO0o00.O0oooooOOOo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
    	at Oo00oo0OoO0o00.OOoOo000o000o.ooOOOOOOOO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOoOo000o000o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:4)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OO00oOoO0Oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:35)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:284)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:154)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.O0OOo00OooOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:12)
    	at oO0OO0ooooo000o.O0OO00O0oooo0o.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:19)
    	at oO0OO0ooooo000o.O0OO00O0oooo0o.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:16)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String N(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "Companion";
            case "java.lang.Integer":
                return "Int";
            case "java.lang.Cloneable":
                return "Cloneable";
            case "java.lang.annotation.Annotation":
                return "Annotation";
            case "java.lang.Comparable":
                return "Comparable";
            case "java.util.Map":
                return "Map";
            case "java.util.Set":
                return "Set";
            case "double":
                return "Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "Companion";
            case "java.lang.CharSequence":
                return "CharSequence";
            case "java.util.Collection":
                return "Collection";
            case "java.lang.Float":
                return "Float";
            case "java.lang.Short":
                return "Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "Companion";
            case "java.util.Map$Entry":
                return "Entry";
            case "int":
                return "Int";
            case "byte":
                return "Byte";
            case "char":
                return "Char";
            case "long":
                return "Long";
            case "boolean":
                return "Boolean";
            case "java.util.List":
                return "List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "Companion";
            case "float":
                return "Float";
            case "short":
                return "Short";
            case "java.lang.Character":
                return "Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "Companion";
            case "java.lang.Boolean":
                return "Boolean";
            case "java.lang.Byte":
                return "Byte";
            case "java.lang.Enum":
                return "Enum";
            case "java.lang.Long":
                return "Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "Companion";
            case "java.util.Iterator":
                return "Iterator";
            case "java.util.ListIterator":
                return "ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "Companion";
            case "java.lang.Double":
                return "Double";
            case "java.lang.Number":
                return "Number";
            case "java.lang.Object":
                return "Any";
            case "java.lang.String":
                return "String";
            case "java.lang.Iterable":
                return "Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "Companion";
            case "java.lang.Throwable":
                return "Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x01fa */
    /* JADX WARN: Code duplicated, block: B:157:0x0217 */
    /* JADX WARN: Code duplicated, block: B:160:0x021b */
    /* JADX WARN: Code duplicated, block: B:163:0x0231 */
    /* JADX WARN: Code duplicated, block: B:164:0x0234 */
    /* JADX WARN: Code duplicated, block: B:166:0x0239 */
    /* JADX WARN: Code duplicated, block: B:168:0x023d */
    /* JADX WARN: Code duplicated, block: B:171:0x0244 */
    /* JADX WARN: Code duplicated, block: B:175:0x024d */
    /* JADX WARN: Code duplicated, block: B:176:0x024f */
    /* JADX WARN: Code duplicated, block: B:177:0x0252 */
    /* JADX WARN: Code duplicated, block: B:187:0x020f */
    /* JADX WARN: Code duplicated, block: B:226:0x0239 */
    /* JADX WARN: Code duplicated, block: B:227:0x0237 */
    /* JADX WARN: Code duplicated, block: B:229:0x024b */
    /* JADX WARN: Code duplicated, block: B:230:0x0252 */
    /* JADX WARN: Code duplicated, block: B:99:0x0127 */
    public static String O(String str, Map map) {
        String str2;
        int i;
        int length;
        char c2;
        int length2;
        String string;
        int i2;
        int length3;
        int length4;
        int length5;
        int i3;
        int i4;
        int i5;
        char c3;
        char c4;
        gb6 gb6Var;
        char c5;
        char c6;
        char[] charArray = str.toCharArray();
        charArray.getClass();
        StringBuilder sb = new StringBuilder(charArray.length);
        int i6 = 0;
        while (i6 < charArray.length) {
            char c7 = charArray[i6];
            if (c7 != '<') {
                sb.append(c7);
                i6++;
            } else {
                if (z(i6, "<!--", charArray)) {
                    str2 = "-->";
                } else if (z(i6, "<![CDATA[", charArray)) {
                    str2 = "]]>";
                } else if (z(i6, "<?", charArray)) {
                    str2 = "?>";
                } else {
                    str2 = z(i6, "<!", charArray) ? ">" : null;
                }
                if (str2 != null) {
                    int length6 = charArray.length - str2.length();
                    if (i6 > length6) {
                        i = -1;
                        break;
                    }
                    i = i6;
                    while (!z(i, str2, charArray)) {
                        if (i == length6) {
                            i = -1;
                            break;
                        }
                        i++;
                    }
                    length = i == -1 ? charArray.length : str2.length() + i;
                    sb.append(charArray, i6, length - i6);
                } else {
                    int i7 = i6 + 1;
                    int i8 = i7;
                    while (true) {
                        c2 = '>';
                        if (i8 >= charArray.length || f66.u(charArray[i8]) || (c6 = charArray[i8]) == '>' || c6 == '/') {
                            break;
                        }
                        i8++;
                    }
                    String lowerCase = new String(charArray, i7, i8 - i7).toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    int i9 = i7;
                    Character chValueOf = null;
                    while (true) {
                        if (i9 >= charArray.length) {
                            length2 = charArray.length;
                            break;
                        }
                        char c8 = charArray[i9];
                        if (chValueOf == null) {
                            if (c8 != '\"' && c8 != '\'') {
                                if (c8 == '>') {
                                    length2 = i9 + 1;
                                    break;
                                }
                            } else {
                                chValueOf = Character.valueOf(c8);
                            }
                        } else if (c8 == chValueOf.charValue()) {
                            chValueOf = null;
                        }
                        i9++;
                    }
                    int i10 = length2;
                    while (i7 < i10 && !f66.u(charArray[i7])) {
                        char c9 = charArray[i7];
                        if (c9 == '>' || c9 == '/') {
                            break;
                        }
                        i7++;
                    }
                    ArrayList<gb6> arrayList = new ArrayList();
                    int i11 = i7;
                    while (true) {
                        hb6 hb6Var = hb6.y;
                        if (i11 < i10) {
                            int i12 = i11;
                            while (i12 < i10 && f66.u(charArray[i12])) {
                                i12++;
                            }
                            if (i12 < i10 && (c3 = charArray[i12]) != c2 && c3 != '/') {
                                int i13 = i11;
                                while (i13 < i10 && f66.u(charArray[i13])) {
                                    i13++;
                                }
                                int i14 = i13;
                                while (i14 < i10 && !f66.u(charArray[i14]) && (c5 = charArray[i14]) != '=' && c5 != c2 && c5 != '/') {
                                    i14++;
                                }
                                if (i14 == i13) {
                                    gb6Var = null;
                                } else {
                                    int i15 = i14;
                                    while (i15 < i10 && f66.u(charArray[i15])) {
                                        i15++;
                                    }
                                    if (i15 >= i10 || charArray[i15] != '=') {
                                        gb6Var = null;
                                    } else {
                                        do {
                                            i15++;
                                            if (i15 >= i10) {
                                                break;
                                            }
                                        } while (f66.u(charArray[i15]));
                                        if (i15 >= i10 || !((c4 = charArray[i15]) == '\"' || c4 == '\'')) {
                                            gb6Var = null;
                                        } else {
                                            int i16 = i15 + 1;
                                            int i17 = i16;
                                            while (i17 < i10 && charArray[i17] != c4) {
                                                i17++;
                                            }
                                            if (i17 >= i10) {
                                                gb6Var = null;
                                            } else {
                                                gb6Var = new gb6(new String(charArray, i13, i14 - i13), i11, i17 + 1, i16, i17);
                                            }
                                        }
                                    }
                                }
                                if (gb6Var == null) {
                                    string = new String(charArray, i6, i10 - i6);
                                } else {
                                    arrayList.add(gb6Var);
                                    i11 = gb6Var.c;
                                    c2 = '>';
                                }
                            }
                            sb.append(string);
                            if (lowerCase.equals("style")) {
                                i2 = i10 - 2;
                                while (i2 >= 0 && f66.u(charArray[i2])) {
                                    i2--;
                                }
                                if (i2 >= 0 || charArray[i2] != '/') {
                                    length3 = charArray.length - 7;
                                    if (i10 <= length3) {
                                        length4 = -1;
                                        break;
                                    }
                                    length4 = i10;
                                    while (true) {
                                        i5 = 0;
                                        while (true) {
                                            if (i5 >= 7) {
                                                break;
                                            }
                                            if (Character.toLowerCase(charArray[length4 + i5]) != Character.toLowerCase("</style".charAt(i5))) {
                                                break;
                                            }
                                            i5++;
                                        }
                                        if (length4 != length3) {
                                            length4 = -1;
                                            break;
                                        }
                                        length4++;
                                    }
                                    if (length4 == -1) {
                                        length4 = charArray.length;
                                    }
                                    length = length4;
                                    length5 = charArray.length - 9;
                                    if (i10 <= length5) {
                                        i3 = -1;
                                        break;
                                    }
                                    i4 = i10;
                                    while (true) {
                                        if (z(i4, "<![CDATA[", charArray)) {
                                            i3 = i4;
                                            break;
                                        }
                                        if (i4 != length5) {
                                            i3 = -1;
                                            break;
                                        }
                                        i4++;
                                    }
                                    if (i10 <= i3 && i3 < length) {
                                        hb6Var = hb6.z;
                                    }
                                    sb.append(P(charArray, i10, length, map, hb6Var, 0).c);
                                }
                            }
                            i6 = i10;
                        }
                        int i18 = i11;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(charArray, i6, i7 - i6);
                        for (gb6 gb6Var2 : arrayList) {
                            y8 y8VarP = P(charArray, gb6Var2.d, gb6Var2.e, map, gb6Var2.a.equalsIgnoreCase("style") ? hb6Var : hb6.x, 0);
                            if (!y8VarP.b) {
                                int i19 = gb6Var2.b;
                                sb2.append(charArray, i19, gb6Var2.d - i19);
                                sb2.append(y8VarP.c);
                                int i20 = gb6Var2.e;
                                sb2.append(charArray, i20, gb6Var2.c - i20);
                            }
                        }
                        sb2.append(charArray, i18, i10 - i18);
                        string = sb2.toString();
                        sb.append(string);
                        if (lowerCase.equals("style")) {
                            i2 = i10 - 2;
                            while (i2 >= 0) {
                                i2--;
                            }
                            if (i2 >= 0) {
                            }
                            length3 = charArray.length - 7;
                            if (i10 <= length3) {
                                length4 = -1;
                                break;
                            }
                            length4 = i10;
                            while (true) {
                                i5 = 0;
                                while (true) {
                                    if (i5 >= 7) {
                                        break;
                                        break;
                                    }
                                    if (Character.toLowerCase(charArray[length4 + i5]) != Character.toLowerCase("</style".charAt(i5))) {
                                        break;
                                    }
                                    i5++;
                                }
                                if (length4 != length3) {
                                    length4 = -1;
                                    break;
                                }
                                length4++;
                            }
                            if (length4 == -1) {
                                length4 = charArray.length;
                            }
                            length = length4;
                            length5 = charArray.length - 9;
                            if (i10 <= length5) {
                                i3 = -1;
                                break;
                            }
                            i4 = i10;
                            while (true) {
                                if (z(i4, "<![CDATA[", charArray)) {
                                    i3 = i4;
                                    break;
                                }
                                if (i4 != length5) {
                                    i3 = -1;
                                    break;
                                }
                                i4++;
                            }
                            if (i10 <= i3) {
                                hb6Var = hb6.z;
                            }
                            sb.append(P(charArray, i10, length, map, hb6Var, 0).c);
                        }
                        i6 = i10;
                    }
                }
                i6 = length;
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:151:0x00bc */
    /* JADX WARN: Code duplicated, block: B:152:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:64:0x00cb */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2 */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8 */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8 */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0 */
    /* JADX WARN: Code duplicated, block: B:76:0x00f4 */
    /* JADX WARN: Code duplicated, block: B:78:0x00f8 */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc */
    /* JADX WARN: Code duplicated, block: B:82:0x0100 */
    /* JADX WARN: Code duplicated, block: B:83:0x0104 */
    /* JADX WARN: Code duplicated, block: B:84:0x010a */
    /* JADX WARN: Code duplicated, block: B:85:0x0110 */
    /* JADX WARN: Code duplicated, block: B:86:0x0116 */
    /* JADX WARN: Code duplicated, block: B:87:0x011c */
    public static y8 P(char[] cArr, int i, int i2, Map map, hb6 hb6Var, int i3) {
        boolean z;
        int i4;
        int i5;
        char[] charArray;
        int length;
        int i6;
        StringBuilder sb;
        int length2;
        int i7;
        char cCharAt;
        char[] cArr2 = cArr;
        hb6 hb6Var2 = hb6Var;
        StringBuilder sb2 = new StringBuilder();
        int i8 = -1;
        int i9 = i;
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        while (i9 < i2) {
            char c2 = ')';
            if (!A(cArr2, i9) || (i4 = i9 + 3) >= i2 || cArr2[i4] != '(') {
                i4 = i8;
                break;
            }
            int i13 = 0;
            while (true) {
                if (i4 >= i2) {
                    i4 = i8;
                    break;
                }
                char c3 = cArr2[i4];
                if (c3 != '(') {
                    if (c3 == ')' && (i13 = i13 - 1) == 0) {
                        break;
                    }
                } else {
                    i13++;
                }
                i4++;
            }
            if (i4 == i8) {
                sb2.append(cArr2[i9]);
                i9++;
            } else {
                int i14 = i9 + 4;
                yh7 ib6Var = kb6.e;
                yh7 yh7Var = jb6.e;
                int i15 = i14;
                int i16 = 0;
                while (true) {
                    if (i15 >= i4) {
                        i15 = -1;
                        break;
                    }
                    char c4 = cArr2[i15];
                    if (c4 == '(') {
                        i16++;
                    } else if (c4 != c2) {
                        if (c4 == ',' && i16 == 0) {
                            break;
                        }
                    } else {
                        i16--;
                    }
                    i15++;
                    c2 = ')';
                }
                String string = m17.O0(new String(cArr2, i14, (i15 == -1 ? i4 : i15) - i14)).toString();
                if (u17.h0(string, "--", false)) {
                    String string2 = (String) map.get(string);
                    if (string2 != null) {
                        hb6 hb6Var3 = hb6.y;
                        hb6 hb6Var4 = hb6.z;
                        if (hb6Var2 == hb6Var3 || hb6Var2 == hb6Var4) {
                            int i17 = 0;
                            while (true) {
                                if (i17 >= string2.length()) {
                                    charArray = string2.toCharArray();
                                    charArray.getClass();
                                    length = charArray.length;
                                    i6 = 0;
                                    while (true) {
                                        if (i6 < length) {
                                            if (hb6Var2 != hb6Var4) {
                                                break;
                                            }
                                            sb = new StringBuilder(string2.length());
                                            length2 = string2.length();
                                            while (i7 < length2) {
                                                cCharAt = string2.charAt(i7);
                                                if (cCharAt != '\"') {
                                                    sb.append("&quot;");
                                                } else if (cCharAt != '<') {
                                                    sb.append("&lt;");
                                                } else if (cCharAt != '>') {
                                                    sb.append("&gt;");
                                                } else if (cCharAt != '&') {
                                                    sb.append("&amp;");
                                                } else if (cCharAt != '\'') {
                                                    sb.append(cCharAt);
                                                } else {
                                                    sb.append("&apos;");
                                                }
                                            }
                                            string2 = sb.toString();
                                            break;
                                        }
                                        if (!A(charArray, i6)) {
                                            i6++;
                                        }
                                    }
                                } else {
                                    char cCharAt2 = string2.charAt(i17);
                                    if (cCharAt2 != '{' && cCharAt2 != '}' && cCharAt2 != ';') {
                                        i17++;
                                        continue;
                                    }
                                }
                                string2 = null;
                                break;
                            }
                        } else {
                            charArray = string2.toCharArray();
                            charArray.getClass();
                            length = charArray.length;
                            i6 = 0;
                            while (true) {
                                if (i6 < length) {
                                    if (hb6Var2 != hb6Var4) {
                                        break;
                                    }
                                    sb = new StringBuilder(string2.length());
                                    length2 = string2.length();
                                    for (i7 = 0; i7 < length2; i7++) {
                                        cCharAt = string2.charAt(i7);
                                        if (cCharAt != '\"') {
                                            sb.append("&quot;");
                                        } else if (cCharAt != '<') {
                                            sb.append("&lt;");
                                        } else if (cCharAt != '>') {
                                            sb.append("&gt;");
                                        } else if (cCharAt != '&') {
                                            sb.append("&amp;");
                                        } else if (cCharAt != '\'') {
                                            sb.append(cCharAt);
                                        } else {
                                            sb.append("&apos;");
                                        }
                                    }
                                    string2 = sb.toString();
                                    break;
                                }
                                if (!A(charArray, i6)) {
                                    string2 = null;
                                    break;
                                }
                                i6++;
                            }
                        }
                        if (string2 != null) {
                            ib6Var = new ib6(string2);
                            cArr2 = cArr;
                            i5 = i4;
                        }
                        cArr2 = cArr;
                        i5 = i4;
                        ib6Var = yh7Var;
                    } else {
                        if (i15 == -1) {
                            cArr2 = cArr;
                            i5 = i4;
                        } else if (i3 >= 32) {
                            cArr2 = cArr;
                            i5 = i4;
                        } else {
                            cArr2 = cArr;
                            i5 = i4;
                            y8 y8VarP = P(cArr2, i15 + 1, i5, map, hb6Var2, i3 + 1);
                            if (!y8VarP.b) {
                                ib6Var = new ib6(m17.O0(y8VarP.c).toString());
                            }
                        }
                        ib6Var = yh7Var;
                    }
                } else {
                    i5 = i4;
                }
                if (ib6Var instanceof ib6) {
                    sb2.append(((ib6) ib6Var).e);
                    i12++;
                } else if (ib6Var instanceof jb6) {
                    i12++;
                    i11 = i5 + 1;
                    i10 = i9;
                } else {
                    if (!(ib6Var instanceof kb6)) {
                        c82.b();
                        return null;
                    }
                    sb2.append(cArr2, i9, (i5 + 1) - i9);
                }
                i9 = i5 + 1;
                hb6Var2 = hb6Var;
                i8 = -1;
            }
        }
        if (i12 != 1 || i10 == -1) {
            z = false;
            break;
        }
        int i18 = i;
        while (true) {
            if (i18 >= i2) {
                z = true;
                break;
            }
            if ((i18 < i10 || i18 >= i11) && !f66.u(cArr2[i18])) {
                z = false;
                break;
            }
            i18++;
        }
        return new y8(sb2.toString(), z, 3);
    }

    public static final File Q(Uri uri) {
        if (!t73.d(uri.getScheme(), "file")) {
            p70.q(d37.j(uri, "Uri lacks 'file' scheme: "));
            return null;
        }
        String path = uri.getPath();
        if (path != null) {
            return new File(path);
        }
        p70.q(d37.j(uri, "Uri path is null: "));
        return null;
    }

    public static final Object R(ex6 ex6Var) {
        ex6Var.getClass();
        if (ex6Var.equals(cx6.a)) {
            return null;
        }
        if (ex6Var instanceof dx6) {
            return ((dx6) ex6Var).a;
        }
        c82.b();
        return null;
    }

    public static void T(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                of7.p(dr0.m(new StringBuilder(String.valueOf(i2).length() + 9), "at index ", i2));
                return;
            }
        }
    }

    public static long a() {
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            Object obj = d;
            synchronized (obj) {
            }
            datagramSocket.setSoTimeout(1000);
            synchronized (obj) {
            }
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b2 = 0;
            SocketTimeoutException socketTimeoutException = null;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i], 123);
                bArr2[b2] = 27;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jCurrentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b2);
                    bArr = bArr2;
                } else {
                    long j = jCurrentTimeMillis / 1000;
                    long j2 = jCurrentTimeMillis - (j * 1000);
                    long j3 = j + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j3 >> 24);
                    bArr[41] = (byte) (j3 >> 16);
                    bArr[42] = (byte) (j3 >> 8);
                    bArr[43] = (byte) j3;
                    long j4 = (j2 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j4 >> 24);
                    bArr[45] = (byte) (j4 >> 16);
                    bArr[46] = (byte) (j4 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j5 = (jElapsedRealtime2 - jElapsedRealtime) + jCurrentTimeMillis;
                    byte b3 = bArr3[b2];
                    byte b4 = (byte) ((b3 >> 6) & 3);
                    byte b5 = (byte) (b3 & 7);
                    int i3 = bArr3[1] & 255;
                    long J = J(bArr3, 24);
                    long J2 = J(bArr3, 32);
                    long J3 = J(bArr3, 40);
                    if (b4 == 3) {
                        c82.l("SNTP: Unsynchronized server");
                    } else if (b5 != 4 && b5 != 5) {
                        c82.l(pa3.g(b5, "SNTP: Untrusted mode: "));
                    } else if (i3 == 0 || i3 > 15) {
                        c82.l(pa3.g(i3, "SNTP: Untrusted stratum: "));
                    } else if (J3 == 0) {
                        c82.l("SNTP: Zero transmitTime");
                    }
                    long j6 = (j5 + (((J3 - j5) + (J2 - J)) / 2)) - jElapsedRealtime2;
                    datagramSocket.close();
                    return j6;
                } catch (SocketTimeoutException e2) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException = e2;
                    } else {
                        SocketTimeoutException socketTimeoutException2 = socketTimeoutException;
                        socketTimeoutException2.addSuppressed(e2);
                        socketTimeoutException = socketTimeoutException2;
                    }
                    int i4 = i2 + 1;
                    if (i2 >= 10) {
                        socketTimeoutException.getClass();
                        throw socketTimeoutException;
                    }
                    i++;
                    i2 = i4;
                    b2 = b2;
                }
            }
            socketTimeoutException.getClass();
            throw socketTimeoutException;
        } catch (Throwable th) {
            try {
                datagramSocket.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static final String b(Type type) {
        if (!(type instanceof Class)) {
            return type.toString();
        }
        Class cls = (Class) type;
        if (!cls.isArray()) {
            return cls.getName();
        }
        dj6 dj6VarT = ij6.T(type, gj7.x);
        StringBuilder sb = new StringBuilder();
        Iterator it = dj6VarT.iterator();
        if (!it.hasNext()) {
            a66.k("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        sb.append(((Class) next).getName());
        sb.append(u17.d0(ij6.O(dj6VarT), "[]"));
        return sb.toString();
    }

    public static k14 d(JSONObject jSONObject) throws JSONException {
        String string;
        k14 k14Var = new k14();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        for (String str : (rq0) ij6.N(itKeys)) {
            str.getClass();
            if (String.class.equals(String.class)) {
                string = jSONObject.getString(str);
                if (string == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
            } else if (String.class.equals(Double.class)) {
                string = (String) Double.valueOf(jSONObject.getDouble(str));
            } else if (String.class.equals(Integer.class)) {
                string = (String) Integer.valueOf(jSONObject.getInt(str));
            } else if (String.class.equals(Long.class)) {
                string = (String) Long.valueOf(jSONObject.getLong(str));
            } else if (String.class.equals(Boolean.class)) {
                string = (String) Boolean.valueOf(jSONObject.getBoolean(str));
            } else if (String.class.equals(JSONArray.class)) {
                Object jSONArray = jSONObject.getJSONArray(str);
                if (jSONArray == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                string = (String) jSONArray;
            } else if (String.class.equals(JSONObject.class)) {
                Object jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                string = (String) jSONObject2;
            } else {
                Object obj = jSONObject.get(str);
                if (obj == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                string = (String) obj;
            }
            k14Var.put(str, string);
        }
        return k14Var.b();
    }

    public static final String h(sc3 sc3Var, pj6 pj6Var) {
        pj6Var.getClass();
        sc3Var.getClass();
        for (Annotation annotation : pj6Var.getAnnotations()) {
            if (annotation instanceof ad3) {
                return ((ad3) annotation).discriminator();
            }
        }
        return sc3Var.a.e;
    }

    /* JADX WARN: Failed to clean up code after switch over string restore
    ooo0oOOo0o0Oo.OOOO000oooO0O: Can't remove SSA var: r0v0 int, still in use, count: 3, list:
      (r0v0 int) from 0x0007: SWITCH (r0v0 int)
     case -1811142716: goto B:118:0x0130
     case -1811142715: goto B:113:0x0123
     case -1811142714: goto B:108:0x0116
     case -1811142713: goto B:103:0x0109
     case -1811142712: goto B:98:0x00fc
     case -1811142711: goto B:93:0x00ef
     case -1811142710: goto B:88:0x00e2
     case -1811142709: goto B:83:0x00d5
     case -1811142708: goto B:78:0x00c8
     case -1811142707: goto B:73:0x00bb
     default: goto B:5:0x000a A[RegionRef:SW:4] (LINE:8)
      (r0v0 int) from 0x000a: SWITCH (r0v0 int)
     case -1811142685: goto B:68:0x00ae
     case -1811142684: goto B:63:0x00a1
     case -1811142683: goto B:58:0x0094
     default: goto B:6:0x000d A[RegionRef:SW:5] (LINE:11)
      (r0v0 int) from 0x000d: SWITCH (r0v0 int)
     case 80123371: goto B:53:0x0087
     case 80123372: goto B:48:0x007a
     case 80123373: goto B:43:0x006d
     case 80123374: goto B:38:0x0060
     case 80123375: goto B:33:0x0053
     case 80123376: goto B:28:0x0046
     case 80123377: goto B:23:0x0039
     case 80123378: goto B:18:0x002c
     case 80123379: goto B:13:0x001f
     case 80123380: goto B:8:0x0012
     default: goto B:331:? A[RegionRef:SW:6] (LINE:14)
    	at Oo00oo0OoO0o00.O0oooooOOOo.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
    	at Oo00oo0OoO0o00.OOoOo000o000o.ooOOOOOOOO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:157)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOoOo000o000o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOOO00oOO0O0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:4)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OO00oOoO0Oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:35)
    	at Oo00oo0OoO0o00.OOoOo000o000o.OOoo0o0ooo0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:22)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.o000O0OOoo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:284)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.OOO0OooOo0O000(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:154)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.O0OOo00OooOo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:12)
    	at oO0OO0ooooo000o.O0OO00O0oooo0o.OOOO000oooO0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:19)
    	at oO0OO0ooooo000o.O0OO00O0oooo0o.oOooOO00oo0(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:16)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:10)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String i(String str) {
        switch (str) {
            case "kotlin.jvm.internal.DoubleCompanionObject":
                return "kotlin.Double.Companion";
            case "java.lang.Integer":
                return "kotlin.Int";
            case "java.lang.Cloneable":
                return "kotlin.Cloneable";
            case "java.lang.annotation.Annotation":
                return "kotlin.Annotation";
            case "java.lang.Comparable":
                return "kotlin.Comparable";
            case "java.util.Map":
                return "kotlin.collections.Map";
            case "java.util.Set":
                return "kotlin.collections.Set";
            case "double":
                return "kotlin.Double";
            case "kotlin.jvm.internal.ByteCompanionObject":
                return "kotlin.Byte.Companion";
            case "java.lang.CharSequence":
                return "kotlin.CharSequence";
            case "java.util.Collection":
                return "kotlin.collections.Collection";
            case "java.lang.Float":
                return "kotlin.Float";
            case "java.lang.Short":
                return "kotlin.Short";
            case "kotlin.jvm.internal.CharCompanionObject":
                return "kotlin.Char.Companion";
            case "kotlin.jvm.internal.LongCompanionObject":
                return "kotlin.Long.Companion";
            case "java.util.Map$Entry":
                return "kotlin.collections.Map.Entry";
            case "int":
                return "kotlin.Int";
            case "byte":
                return "kotlin.Byte";
            case "char":
                return "kotlin.Char";
            case "long":
                return "kotlin.Long";
            case "boolean":
                return "kotlin.Boolean";
            case "java.util.List":
                return "kotlin.collections.List";
            case "kotlin.jvm.internal.ShortCompanionObject":
                return "kotlin.Short.Companion";
            case "float":
                return "kotlin.Float";
            case "short":
                return "kotlin.Short";
            case "java.lang.Character":
                return "kotlin.Char";
            case "kotlin.jvm.internal.EnumCompanionObject":
                return "kotlin.Enum.Companion";
            case "java.lang.Boolean":
                return "kotlin.Boolean";
            case "java.lang.Byte":
                return "kotlin.Byte";
            case "java.lang.Enum":
                return "kotlin.Enum";
            case "java.lang.Long":
                return "kotlin.Long";
            case "kotlin.jvm.internal.FloatCompanionObject":
                return "kotlin.Float.Companion";
            case "java.util.Iterator":
                return "kotlin.collections.Iterator";
            case "java.util.ListIterator":
                return "kotlin.collections.ListIterator";
            case "kotlin.jvm.internal.StringCompanionObject":
                return "kotlin.String.Companion";
            case "java.lang.Double":
                return "kotlin.Double";
            case "java.lang.Number":
                return "kotlin.Number";
            case "java.lang.Object":
                return "kotlin.Any";
            case "java.lang.String":
                return "kotlin.String";
            case "java.lang.Iterable":
                return "kotlin.collections.Iterable";
            case "kotlin.jvm.internal.BooleanCompanionObject":
                return "kotlin.Boolean.Companion";
            case "java.lang.Throwable":
                return "kotlin.Throwable";
            case "kotlin.jvm.internal.IntCompanionObject":
                return "kotlin.Int.Companion";
            default:
                switch (str) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (str) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (str) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final Type j(fk3 fk3Var, boolean z) {
        zh3 zh3VarL = fk3Var.l();
        if (zh3VarL instanceof ik3) {
            return new pi7((ik3) zh3VarL);
        }
        if (!(zh3VarL instanceof nh3)) {
            of7.m(fk3Var, "Unsupported type classifier: ");
            return null;
        }
        nh3 nh3Var = (nh3) zh3VarL;
        Class clsR = z ? yh7.r(nh3Var) : yh7.q(nh3Var);
        List listK = fk3Var.k();
        if (listK.isEmpty()) {
            return clsR;
        }
        if (!clsR.isArray()) {
            return k(clsR, listK);
        }
        if (clsR.getComponentType().isPrimitive()) {
            return clsR;
        }
        lk3 lk3Var = (lk3) gl0.T0(listK);
        if (lk3Var == null) {
            c82.k(fk3Var, "kotlin.Array must have exactly one type argument: ");
            return null;
        }
        mk3 mk3Var = lk3Var.a;
        fk3 fk3Var2 = lk3Var.b;
        int i = mk3Var == null ? -1 : fj7.a[mk3Var.ordinal()];
        if (i == -1 || i == 1) {
            return clsR;
        }
        if (i != 2 && i != 3) {
            c82.b();
            return null;
        }
        fk3Var2.getClass();
        Type typeJ = j(fk3Var2, false);
        return typeJ instanceof Class ? clsR : new bm2(typeJ);
    }

    public static final s05 k(Class cls, List list) {
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ArrayList arrayList = new ArrayList(il0.j0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(s((lk3) it.next()));
            }
            return new s05(cls, null, arrayList);
        }
        if (Modifier.isStatic(cls.getModifiers())) {
            ArrayList arrayList2 = new ArrayList(il0.j0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(s((lk3) it2.next()));
            }
            return new s05(cls, declaringClass, arrayList2);
        }
        int length = cls.getTypeParameters().length;
        s05 s05VarK = k(declaringClass, list.subList(length, list.size()));
        List listSubList = list.subList(0, length);
        ArrayList arrayList3 = new ArrayList(il0.j0(listSubList, 10));
        Iterator it3 = listSubList.iterator();
        while (it3.hasNext()) {
            arrayList3.add(s((lk3) it3.next()));
        }
        return new s05(cls, s05VarK, arrayList3);
    }

    public static Object l(List list, e11 e11Var, yh7 yh7Var) {
        k66 k66Var = new k66(9);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            m(it.next(), e11Var, k66Var, yh7Var);
        }
        return yh7Var.F();
    }

    public static void m(Object obj, e11 e11Var, k66 k66Var, yh7 yh7Var) {
        if (obj != null) {
            if (((HashSet) k66Var.x).add(obj) && yh7Var.i(obj)) {
                Iterator it = e11Var.e(obj).iterator();
                while (it.hasNext()) {
                    m(it.next(), e11Var, k66Var, yh7Var);
                }
                yh7Var.b(obj);
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        switch (22) {
            case 1:
            case BinaryTag.DOUBLE /* 5 */:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case BinaryTag.INT /* 2 */:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case BinaryTag.LONG /* 3 */:
            case BinaryTag.LIST /* 6 */:
            case 13:
            case 25:
                objArr[0] = "handler";
                break;
            case BinaryTag.FLOAT /* 4 */:
            case BinaryTag.MAP /* 7 */:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[0] = "predicate";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (22) {
            case BinaryTag.MAP /* 7 */:
            case 8:
            case BinaryTag.BYTE_ARRAY /* 9 */:
                objArr[2] = "ifAny";
                break;
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b */
    /* JADX WARN: Code duplicated, block: B:28:0x006c */
    /* JADX WARN: Code duplicated, block: B:31:0x0077 */
    /* JADX WARN: Code duplicated, block: B:34:0x008c */
    /* JADX WARN: Code duplicated, block: B:35:0x008e */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (r1.d(r10, r0) == r5) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0089 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object n(defpackage.ub2 r7, vb5 r8, boolean r9, defpackage.tt0 r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof wb2
            if (r0 == 0) goto L13
            r0 = r10
            wb2 r0 = (wb2) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.C = r1
            goto L18
        L13:
            wb2 r0 = new wb2
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.B
            int r1 = r0.C
            r2 = 0
            r3 = 2
            r4 = 1
            ov0 r5 = ov0.x
            if (r1 == 0) goto L4a
            if (r1 == r4) goto L3e
            if (r1 != r3) goto L38
            boolean r9 = r0.A
            d60 r7 = r0.z
            re0 r8 = r0.y
            ub2 r1 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L36
        L32:
            r6 = r1
            r1 = r7
            r7 = r6
            goto L5b
        L36:
            r7 = move-exception
            goto L94
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r7)
            return r2
        L3e:
            boolean r9 = r0.A
            d60 r7 = r0.z
            re0 r8 = r0.y
            ub2 r1 = r0.x
            tn2.C(r10)     // Catch: java.lang.Throwable -> L36
            goto L6f
        L4a:
            tn2.C(r10)
            boolean r10 = r7 instanceof ma7
            if (r10 != 0) goto Laf
            g60 r10 = r8.C     // Catch: java.lang.Throwable -> L36
            r10.getClass()     // Catch: java.lang.Throwable -> L36
            d60 r1 = new d60     // Catch: java.lang.Throwable -> L36
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L36
        L5b:
            r0.x = r7     // Catch: java.lang.Throwable -> L36
            r0.y = r8     // Catch: java.lang.Throwable -> L36
            r0.z = r1     // Catch: java.lang.Throwable -> L36
            r0.A = r9     // Catch: java.lang.Throwable -> L36
            r0.C = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.b(r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r5) goto L6c
            goto L8b
        L6c:
            r6 = r1
            r1 = r7
            r7 = r6
        L6f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L36
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r10 == 0) goto L8c
            java.lang.Object r10 = r7.c()     // Catch: java.lang.Throwable -> L36
            r0.x = r1     // Catch: java.lang.Throwable -> L36
            r0.y = r8     // Catch: java.lang.Throwable -> L36
            r0.z = r7     // Catch: java.lang.Throwable -> L36
            r0.A = r9     // Catch: java.lang.Throwable -> L36
            r0.C = r3     // Catch: java.lang.Throwable -> L36
            java.lang.Object r10 = r1.d(r10, r0)     // Catch: java.lang.Throwable -> L36
            if (r10 != r5) goto L32
        L8b:
            return r5
        L8c:
            if (r9 == 0) goto L91
            r8.i(r2)
        L91:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L94:
            throw r7     // Catch: java.lang.Throwable -> L95
        L95:
            r10 = move-exception
            if (r9 == 0) goto Lae
            boolean r9 = r7 instanceof java.util.concurrent.CancellationException
            if (r9 == 0) goto L9f
            r2 = r7
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L9f:
            if (r2 != 0) goto Lab
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r9 = "Channel was consumed, consumer had failed"
            r2.<init>(r9)
            r2.initCause(r7)
        Lab:
            r8.i(r2)
        Lae:
            throw r10
        Laf:
            ma7 r7 = (ma7) r7
            java.lang.Throwable r7 = r7.x
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.n(ub2, vb5, boolean, tt0):java.lang.Object");
    }

    public static String o(int i, int i2) {
        String str = "";
        int i3 = 1;
        if (1 <= i2) {
            while (true) {
                str = str + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz#$%*+,-.:;=?@[]^_{|}~".charAt((int) ((i / ((float) Math.pow(83.0d, i2 - i3))) % 83.0f));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return str;
    }

    public static final String p(wi4 wi4Var, int i) {
        wi4Var.getClass();
        String strG = wi4Var.G(i);
        return wi4Var.S(i) ? ".".concat(strG) : strG;
    }

    public static JSONObject r(m93 m93Var, UpdatesDatabase updatesDatabase, bo7 bo7Var) {
        try {
            o93 o93VarX = updatesDatabase.x();
            o93VarX.getClass();
            String strD = o93VarX.d(m93Var, bo7Var.a);
            if (strD != null) {
                return new JSONObject(strD);
            }
            return null;
        } catch (Exception e2) {
            Log.e("hj7", "Error retrieving " + m93Var + " from database", e2);
            return null;
        }
    }

    public static final Type s(lk3 lk3Var) {
        mk3 mk3Var = lk3Var.a;
        if (mk3Var == null) {
            return x28.z;
        }
        fk3 fk3Var = lk3Var.b;
        fk3Var.getClass();
        int iOrdinal = mk3Var.ordinal();
        if (iOrdinal == 0) {
            return j(fk3Var, true);
        }
        if (iOrdinal == 1) {
            return new x28(null, j(fk3Var, true));
        }
        if (iOrdinal == 2) {
            return new x28(j(fk3Var, true), null);
        }
        c82.b();
        return null;
    }

    public static int t(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return lt0.g(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    public static String u(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return lt0.h(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        }
    }

    public static int v(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return lt0.p(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        }
    }

    public static Uri w(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return lt0.q(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    public static Boolean x(List list, e11 e11Var, Function1 function1) {
        return (Boolean) l(list, e11Var, new d11(function1, new boolean[1], 0));
    }

    public static boolean z(int i, String str, char[] cArr) {
        if (str.length() + i <= cArr.length) {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (cArr[i + i2] == str.charAt(i2)) {
                }
            }
            return true;
        }
        return false;
    }

    public abstract void E(g4 g4Var, g4 g4Var2);

    public abstract void F(g4 g4Var, Thread thread);

    public abstract void K(boolean z);

    public abstract void L(boolean z);

    public abstract TransformationMethod S(TransformationMethod transformationMethod);

    public abstract String c();

    public abstract boolean e(h4 h4Var, d4 d4Var, d4 d4Var2);

    public abstract boolean f(h4 h4Var, Object obj, Object obj2);

    public abstract boolean g(h4 h4Var, g4 g4Var, g4 g4Var2);

    public abstract InputFilter[] q(InputFilter[] inputFilterArr);

    public abstract boolean y();
}
