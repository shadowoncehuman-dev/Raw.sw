package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import androidx.work.impl.WorkDatabase;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.firebase.components.ComponentRegistrar;
import expo.modules.updates.db.UpdatesDatabase;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.security.cert.CertificateException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class bo0 implements vn0, v27, ln3, n12 {
    public static final zn0 E = new zn0(0);
    public static final byte[] F = {0, 7, 8, 15};
    public static final byte[] G = {0, 119, -120, -1};
    public static final byte[] H = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public final Object A;
    public final Object B;
    public final Object C;
    public Object D;
    public final Object x;
    public final Object y;
    public final Object z;

    public bo0(ArrayList arrayList, ArrayList arrayList2, to4 to4Var) {
        ok7 ok7Var = ok7.x;
        this.x = new HashMap();
        this.y = new HashMap();
        this.z = new HashMap();
        this.A = new HashSet();
        this.C = new AtomicReference();
        lu1 lu1Var = new lu1();
        this.B = lu1Var;
        this.D = to4Var;
        ArrayList<kn0> arrayList3 = new ArrayList();
        arrayList3.add(kn0.c(lu1Var, lu1.class, new Class[]{i27.class, gh5.class}));
        final int i = 0;
        arrayList3.add(kn0.c(this, bo0.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            kn0 kn0Var = (kn0) it.next();
            if (kn0Var != null) {
                arrayList3.add(kn0Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((wg5) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((to4) this.D).v(componentRegistrar));
                        it3.remove();
                    }
                } catch (n83 e) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                for (Object obj : ((kn0) it4.next()).b.toArray()) {
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) this.A).contains(obj.toString())) {
                            it4.remove();
                            break;
                        }
                        ((HashSet) this.A).add(obj.toString());
                    }
                }
            }
            if (((HashMap) this.x).isEmpty()) {
                pb6.k(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.x).keySet());
                arrayList6.addAll(arrayList3);
                pb6.k(arrayList6);
            }
            for (final kn0 kn0Var2 : arrayList3) {
                ((HashMap) this.x).put(kn0Var2, new ro3(new wg5() { // from class: ao0
                    @Override // defpackage.wg5
                    public final Object get() {
                        int i2 = i;
                        Object obj2 = kn0Var2;
                        Object obj3 = this;
                        switch (i2) {
                            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                                kn0 kn0Var3 = (kn0) obj2;
                                return kn0Var3.f.d(new sa6(kn0Var3, (bo0) obj3));
                            case 1:
                                return new ur2((Context) obj3, (String) obj2);
                            default:
                                l92 l92Var = (l92) obj3;
                                return new e21((Context) obj2, l92Var.f(), (gh5) l92Var.d.a(gh5.class));
                        }
                    }
                }));
            }
            arrayList5.addAll(O(arrayList3));
            arrayList5.addAll(P());
            N();
        }
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            ((Runnable) it5.next()).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.C).get();
        if (bool != null) {
            s((HashMap) this.x, bool.booleanValue());
        }
    }

    public static int[] B() {
        int[] iArr = new int[IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER];
        iArr[0] = 0;
        for (int i = 0; i < 256; i++) {
            int i2 = JfifUtil.MARKER_FIRST_BYTE;
            if (i < 8) {
                int i3 = (i & 1) != 0 ? 255 : 0;
                int i4 = (i & 2) != 0 ? 255 : 0;
                if ((i & 4) == 0) {
                    i2 = 0;
                }
                iArr[i] = C(63, i3, i4, i2);
            } else {
                int i5 = i & 136;
                if (i5 == 0) {
                    iArr[i] = C(JfifUtil.MARKER_FIRST_BYTE, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i5 == 8) {
                    iArr[i] = C(127, ((i & 1) != 0 ? 85 : 0) + ((i & 16) != 0 ? 170 : 0), ((i & 2) != 0 ? 85 : 0) + ((i & 32) != 0 ? 170 : 0), ((i & 4) == 0 ? 0 : 85) + ((i & 64) == 0 ? 0 : 170));
                } else if (i5 == 128) {
                    iArr[i] = C(JfifUtil.MARKER_FIRST_BYTE, ((i & 1) != 0 ? 43 : 0) + 127 + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + 127 + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + 127 + ((i & 64) == 0 ? 0 : 85));
                } else if (i5 == 136) {
                    iArr[i] = C(JfifUtil.MARKER_FIRST_BYTE, ((i & 1) != 0 ? 43 : 0) + ((i & 16) != 0 ? 85 : 0), ((i & 2) != 0 ? 43 : 0) + ((i & 32) != 0 ? 85 : 0), ((i & 4) == 0 ? 0 : 43) + ((i & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    public static int C(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:119:0x0203 */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff */
    public static void F(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        char c;
        char c2;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        be0 be0Var = new be0(bArr, bArr.length);
        int i11 = i2;
        int i12 = i3;
        byte[] bArrO = null;
        byte[] bArrO2 = null;
        byte[] bArrO3 = null;
        while (be0Var.b() != 0) {
            int i13 = 8;
            int i14 = be0Var.i(8);
            if (i14 != 240) {
                int i15 = 3;
                int i16 = 2;
                int i17 = 4;
                switch (i14) {
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        if (i == 3) {
                            bArr2 = bArrO == null ? G : bArrO;
                        } else if (i == 2) {
                            bArr2 = bArrO3 == null ? F : bArrO3;
                        } else {
                            bArr2 = null;
                        }
                        boolean z3 = false;
                        while (true) {
                            int i18 = be0Var.i(2);
                            if (i18 != 0) {
                                i4 = i18;
                                i5 = 1;
                            } else {
                                if (be0Var.h()) {
                                    int i19 = be0Var.i(3) + 3;
                                    i4 = be0Var.i(2);
                                    i5 = i19;
                                } else {
                                    if (be0Var.h()) {
                                        i5 = 1;
                                        c = '\b';
                                        c2 = 4;
                                    } else {
                                        int i20 = be0Var.i(2);
                                        if (i20 == 0) {
                                            c = '\b';
                                            c2 = 4;
                                            z3 = true;
                                        } else if (i20 == 1) {
                                            c = '\b';
                                            c2 = 4;
                                            i5 = 2;
                                        } else if (i20 == 2) {
                                            c = '\b';
                                            c2 = 4;
                                            i5 = be0Var.i(4) + 12;
                                            i4 = be0Var.i(2);
                                            z3 = z3;
                                        } else if (i20 != 3) {
                                            z3 = z3;
                                            c = '\b';
                                            c2 = 4;
                                        } else {
                                            c = '\b';
                                            int i21 = be0Var.i(8) + 29;
                                            i4 = be0Var.i(2);
                                            z3 = z3;
                                            i5 = i21;
                                            c2 = 4;
                                        }
                                        i4 = 0;
                                        i5 = 0;
                                    }
                                    i4 = 0;
                                }
                                if (i5 == 0 && paint != null) {
                                    if (bArr2 != 0) {
                                        i4 = bArr2[i4];
                                    }
                                    paint.setColor(iArr[i4]);
                                    canvas.drawRect(i11, i12, i11 + i5, i12 + 1, paint);
                                }
                                i11 += i5;
                                if (z3) {
                                    be0Var.c();
                                } else {
                                    paint = paint;
                                    z3 = z3;
                                }
                            }
                            c = '\b';
                            c2 = 4;
                            if (i5 == 0) {
                            }
                            i11 += i5;
                            if (z3) {
                                be0Var.c();
                            } else {
                                paint = paint;
                                z3 = z3;
                            }
                            break;
                        }
                        break;
                    case 17:
                        byte[] bArr3 = i == 3 ? bArrO2 == null ? H : bArrO2 : null;
                        boolean z4 = false;
                        while (true) {
                            int i22 = be0Var.i(i17);
                            if (i22 != 0) {
                                z = z4;
                                i8 = i22;
                                i6 = 1;
                            } else if (be0Var.h()) {
                                if (be0Var.h()) {
                                    int i23 = be0Var.i(i16);
                                    if (i23 == 0) {
                                        z = z4;
                                        i6 = 1;
                                    } else if (i23 != 1) {
                                        if (i23 == i16) {
                                            i6 = be0Var.i(i17) + 9;
                                            i7 = be0Var.i(i17);
                                        } else if (i23 != i15) {
                                            z = z4;
                                            i6 = 0;
                                        } else {
                                            i6 = be0Var.i(i13) + 25;
                                            i7 = be0Var.i(i17);
                                        }
                                        i8 = i7;
                                    } else {
                                        z = z4;
                                        i6 = i16;
                                    }
                                    i8 = 0;
                                } else {
                                    i6 = be0Var.i(i16) + 4;
                                    i8 = be0Var.i(i17);
                                }
                                z = z4;
                            } else {
                                int i24 = be0Var.i(i15);
                                if (i24 != 0) {
                                    i6 = i24 + 2;
                                    z = z4;
                                } else {
                                    z = true;
                                    i6 = 0;
                                }
                                i8 = 0;
                            }
                            if (i6 == 0 || paint == null) {
                                i9 = i16;
                            } else {
                                if (bArr3 != 0) {
                                    i8 = bArr3[i8];
                                }
                                paint.setColor(iArr[i8]);
                                i9 = 2;
                                canvas.drawRect(i11, i12, i11 + i6, i12 + 1, paint);
                            }
                            i11 += i6;
                            if (z) {
                                be0Var.c();
                            } else {
                                z4 = z;
                                i15 = i15;
                                i16 = i9;
                                i17 = 4;
                                i13 = 8;
                            }
                            break;
                        }
                        break;
                    case 18:
                        boolean z5 = false;
                        while (true) {
                            int i25 = be0Var.i(8);
                            if (i25 != 0) {
                                z2 = z5;
                                i10 = 1;
                            } else if (be0Var.h()) {
                                z2 = z5;
                                i10 = be0Var.i(7);
                                i25 = be0Var.i(8);
                            } else {
                                int i26 = be0Var.i(7);
                                if (i26 != 0) {
                                    z2 = z5;
                                    i10 = i26;
                                    i25 = 0;
                                } else {
                                    z2 = true;
                                    i25 = 0;
                                    i10 = 0;
                                }
                            }
                            if (i10 != 0 && paint != null) {
                                paint.setColor(iArr[i25]);
                                canvas.drawRect(i11, i12, i11 + i10, i12 + 1, paint);
                            }
                            i11 += i10;
                            if (!z2) {
                                z5 = z2;
                            }
                            break;
                        }
                        break;
                    default:
                        switch (i14) {
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                                bArrO3 = o(4, 4, be0Var);
                                break;
                            case 33:
                                bArrO = o(4, 8, be0Var);
                                break;
                            case 34:
                                bArrO2 = o(16, 8, be0Var);
                                break;
                        }
                        break;
                }
            } else {
                i12 += 2;
                i11 = i2;
            }
        }
    }

    public static co1 G(be0 be0Var, int i) {
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 8;
        int i8 = be0Var.i(8);
        be0Var.t(8);
        int i9 = 2;
        int i10 = i - 2;
        int i11 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] iArrZ = z();
        int[] iArrB = B();
        while (i10 > 0) {
            int i12 = be0Var.i(i7);
            int i13 = be0Var.i(i7);
            if ((i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
                iArr = iArr2;
            } else {
                iArr = (i13 & 64) != 0 ? iArrZ : iArrB;
            }
            if ((i13 & 1) != 0) {
                i5 = be0Var.i(i7);
                i6 = be0Var.i(i7);
                i2 = be0Var.i(i7);
                i4 = be0Var.i(i7);
                i3 = i10 - 6;
            } else {
                int i14 = be0Var.i(6) << i9;
                int i15 = be0Var.i(4) << 4;
                i2 = be0Var.i(4) << 4;
                i3 = i10 - 4;
                i4 = be0Var.i(i9) << 6;
                i5 = i14;
                i6 = i15;
            }
            if (i5 == 0) {
                i6 = i11;
                i2 = i6;
                i4 = 255;
            }
            double d = i5;
            double d2 = i6 - 128;
            double d3 = i2 - 128;
            iArr[i12] = C((byte) (255 - (i4 & JfifUtil.MARKER_FIRST_BYTE)), sq7.j((int) ((1.402d * d2) + d), 0, JfifUtil.MARKER_FIRST_BYTE), sq7.j((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, JfifUtil.MARKER_FIRST_BYTE), sq7.j((int) ((d3 * 1.772d) + d), 0, JfifUtil.MARKER_FIRST_BYTE));
            i10 = i3;
            i11 = 0;
            i8 = i8;
            iArrB = iArrB;
            i7 = 8;
            i9 = 2;
        }
        return new co1(i8, iArr2, iArrZ, iArrB);
    }

    public static eo1 I(be0 be0Var) {
        byte[] bArr;
        int i = be0Var.i(16);
        be0Var.t(4);
        int i2 = be0Var.i(2);
        boolean zH = be0Var.h();
        be0Var.t(1);
        byte[] bArr2 = sq7.b;
        if (i2 != 1) {
            if (i2 == 0) {
                int i3 = be0Var.i(16);
                int i4 = be0Var.i(16);
                if (i3 > 0) {
                    bArr2 = new byte[i3];
                    be0Var.l(bArr2, i3);
                }
                if (i4 > 0) {
                    bArr = new byte[i4];
                    be0Var.l(bArr, i4);
                }
            }
            return new eo1(i, zH, bArr2, bArr);
        }
        be0Var.t(be0Var.i(8) * 16);
        bArr = bArr2;
        return new eo1(i, zH, bArr2, bArr);
    }

    public static d42 J(m46 m46Var) {
        fr2 fr2Var = m46Var.C;
        String strA = fr2Var.a("im");
        if (strA == null) {
            strA = null;
        }
        boolean z = false;
        if (strA != null) {
            List listE0 = m17.E0(strA, new char[]{','});
            ArrayList arrayList = new ArrayList(il0.j0(listE0, 10));
            Iterator it = listE0.iterator();
            while (it.hasNext()) {
                arrayList.add(m17.O0((String) it.next()).toString());
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (u17.b0((String) it2.next(), "bsdiff", true)) {
                        z = true;
                        break;
                    }
                }
            }
        }
        int i = m46Var.A;
        if (!z && i != 226) {
            return null;
        }
        String strA2 = fr2Var.a("expo-base-update-id");
        return new d42(strA2 != null ? strA2 : null, i, z);
    }

    public static void d(nc1 nc1Var, JSONObject jSONObject) throws JSONException {
        Object jSONObject2;
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        for (String str : (rq0) ij6.N(itKeys)) {
            str.getClass();
            if (Object.class.equals(String.class)) {
                jSONObject2 = jSONObject.getString(str);
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Any");
                    return;
                }
            } else if (Object.class.equals(Double.class)) {
                jSONObject2 = Double.valueOf(jSONObject.getDouble(str));
            } else if (Object.class.equals(Integer.class)) {
                jSONObject2 = Integer.valueOf(jSONObject.getInt(str));
            } else if (Object.class.equals(Long.class)) {
                jSONObject2 = Long.valueOf(jSONObject.getLong(str));
            } else if (Object.class.equals(Boolean.class)) {
                jSONObject2 = Boolean.valueOf(jSONObject.getBoolean(str));
            } else if (Object.class.equals(JSONArray.class)) {
                jSONObject2 = jSONObject.getJSONArray(str);
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Any");
                    return;
                }
            } else if (Object.class.equals(JSONObject.class)) {
                jSONObject2 = jSONObject.getJSONObject(str);
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Any");
                    return;
                }
            } else {
                jSONObject2 = jSONObject.get(str);
                if (jSONObject2 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.Any");
                    return;
                }
            }
            nc1Var.l(str, jSONObject2.toString());
        }
    }

    public static byte[] o(int i, int i2, be0 be0Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) be0Var.i(i2);
        }
        return bArr;
    }

    public static int[] z() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i = 1; i < 16; i++) {
            if (i < 8) {
                iArr[i] = C(JfifUtil.MARKER_FIRST_BYTE, (i & 1) != 0 ? 255 : 0, (i & 2) != 0 ? 255 : 0, (i & 4) != 0 ? 255 : 0);
            } else {
                iArr[i] = C(JfifUtil.MARKER_FIRST_BYTE, (i & 1) != 0 ? 127 : 0, (i & 2) != 0 ? 127 : 0, (i & 4) == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    @Override // defpackage.ln3
    public mn3 A(vi4 vi4Var) {
        sa6 sa6Var = (sa6) this.y;
        fk6 fk6Var = new fk6();
        fk6Var.y = sa6Var;
        fk6Var.z = vi4Var;
        fk6Var.A = this;
        fk6Var.x = new ArrayList();
        return fk6Var;
    }

    public Integer D(int i) {
        Integer num = (Integer) ((LinkedHashMap) this.C).get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        bo0 bo0Var = (bo0) this.A;
        if (bo0Var != null) {
            return bo0Var.D(i);
        }
        return null;
    }

    @Override // defpackage.ln3
    public void E(vi4 vi4Var, uh0 uh0Var, vi4 vi4Var2) {
        ((HashMap) this.x).put(vi4Var, new zs1(uh0Var, vi4Var2));
    }

    public un7 H(s46 s46Var, JSONObject jSONObject, String str) throws Exception {
        String str2 = s46Var.c;
        JSONObject jSONObject2 = new JSONObject(str2);
        q46 q46Var = s46Var.a;
        r46 r46Var = s46Var.b;
        bo7 bo7Var = (bo7) this.z;
        ax5 ax5Var = (ax5) this.A;
        jSONObject2.put("isVerified", false);
        try {
            kk0 kk0Var = (kk0) bo7Var.t.getValue();
            if (kk0Var != null) {
                String str3 = r46Var.a;
                byte[] bytes = str2.getBytes(qf0.a);
                bytes.getClass();
                jp6 jp6VarA = kk0Var.a(bytes, str3, str);
                kr7 kr7Var = jp6VarA.a;
                if (kr7Var == kr7.y) {
                    throw new IOException("Incorrect signature");
                }
                if (kr7Var != kr7.z) {
                    yp1 yp1Var = qs5.q(jSONObject2, q46Var, jSONObject, bo7Var).a;
                    c02 c02Var = jp6VarA.b;
                    if (c02Var != null && (!t73.d(c02Var.a, yp1Var.i1()) || !t73.d(c02Var.b, yp1Var.l1()))) {
                        throw new CertificateException("Code signing certificate project ID or scope key does not match project ID or scope key in response");
                    }
                    ax5.d(ax5Var, "Manifest code signing signature verified successfully");
                    jSONObject2.put("isVerified", true);
                }
            }
            i02 i02VarQ = qs5.q(jSONObject2, q46Var, jSONObject, bo7Var);
            rn7 rn7VarD = i02VarQ.d();
            rn7VarD.getClass();
            if (vv.y(rn7VarD, q46Var.a())) {
                return new un7(i02VarQ);
            }
            throw new Exception("Manifest filters do not match manifest content for downloaded manifest");
        } catch (Exception e) {
            ax5Var.getClass();
            ax5Var.b("Code signing verification failed for manifest", e, ho7.A, null);
            throw new IOException("Code signing verification failed for manifest", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01b7 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [un7] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r10v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r18v0, types: [bo0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ax5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12, types: [s46] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [s46] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7, types: [tn7] */
    /* JADX WARN: Type inference failed for: r9v8, types: [tn7] */
    /* JADX WARN: Type inference failed for: r9v9 */
    public sn7 K(m46 m46Var) throws IOException {
        Pair pair;
        String strQ;
        String strQ2;
        Pair pair2;
        boolean z;
        String strE;
        ?? jSONObject;
        ?? r2 = (ax5) this.A;
        fr2 fr2Var = m46Var.C;
        q46 q46Var = new q46(fr2Var.a("expo-protocol-version"), fr2Var.a("expo-server-defined-headers"), fr2Var.a("expo-manifest-filters"));
        o46 o46Var = m46Var.D;
        int i = m46Var.A;
        ho7 ho7Var = ho7.B;
        boolean z2 = false;
        ?? tn7Var = 0;
        if (i == 204 || o46Var == null) {
            Integer num = q46Var.d;
            if (num != null && num.intValue() > 0) {
                return new sn7(q46Var, null, null);
            }
            IOException iOException = new IOException("Empty body");
            r2.getClass();
            r2.b("Invalid update response", iOException, ho7Var, null);
            throw new IOException("Invalid update response", iOException);
        }
        t94 t94VarW = o46Var.w();
        if (!t73.d(t94VarW != null ? t94VarW.b : null, "multipart")) {
            return new sn7(q46Var, H(new s46(q46Var, new r46(fr2Var.a("expo-signature")), o46Var.G()), null, null), null);
        }
        bo7 bo7Var = (bo7) this.z;
        boolean z3 = bo7Var.o;
        mv5 mv5VarPeek = o46Var.B().peek();
        v50 v50Var = new v50();
        mv5VarPeek.f0(1L);
        long jMin = Math.min(1L, mv5VarPeek.y.y);
        while (jMin > 0) {
            long j = mv5VarPeek.read(v50Var, jMin);
            if (j == -1) {
                p70.p();
                return null;
            }
            jMin -= j;
        }
        if (new wv5(o46Var.w(), v50Var.y, v50Var, 1).i().length != 0) {
            try {
                ai4 ai4Var = new ai4(o46Var);
                pair = null;
                strQ = null;
                strQ2 = null;
                pair2 = null;
                while (true) {
                    try {
                        o42 o42VarI = ai4Var.i();
                        if (o42VarI == null) {
                            ai4Var.close();
                            tn7Var = z2;
                        } else {
                            try {
                                fr2 fr2Var2 = (fr2) o42VarI.y;
                                mv5 mv5Var = (mv5) o42VarI.z;
                                bo7 bo7Var2 = bo7Var;
                                String strA = fr2Var2.a("content-disposition");
                                if (strA != null && (strE = tp7.e(strA)) != null) {
                                    switch (strE.hashCode()) {
                                        case -1809421292:
                                            z = z3;
                                            if (strE.equals("extensions")) {
                                                strQ = mv5Var.q();
                                            }
                                            break;
                                        case -1044926951:
                                            z = z3;
                                            if (strE.equals("certificate_chain")) {
                                                strQ2 = mv5Var.q();
                                            }
                                            break;
                                        case -962590641:
                                            z = z3;
                                            if (strE.equals("directive")) {
                                                pair2 = new Pair(mv5Var.q(), fr2Var2);
                                            }
                                            break;
                                        case 130625071:
                                            z = z3;
                                            if (strE.equals("manifest")) {
                                                pair = new Pair(mv5Var.q(), fr2Var2);
                                            }
                                            break;
                                        default:
                                            z = z3;
                                            break;
                                    }
                                } else {
                                    z = z3;
                                }
                                o42VarI.close();
                                bo7Var = bo7Var2;
                                z3 = z;
                                z2 = false;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    qj8.f(o42VarI, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            qj8.f(ai4Var, th3);
                            throw th4;
                        }
                    }
                    r2.getClass();
                    r2.b("Error while reading multipart remote update response", e, ho7Var, null);
                    throw new IOException("Error while reading multipart remote update response", e);
                }
            } catch (Exception e) {
                r2.getClass();
                r2.b("Error while reading multipart remote update response", e, ho7Var, null);
                throw new IOException("Error while reading multipart remote update response", e);
            }
        }
        pair = null;
        strQ = null;
        strQ2 = null;
        pair2 = null;
        if (strQ != null) {
            try {
                jSONObject = new JSONObject(strQ);
            } catch (Exception e2) {
                r2.getClass();
                r2.b("Failed to parse multipart remote update extensions part", e2, ho7Var, tn7Var);
                throw new IOException("Failed to parse multipart remote update extensions part", e2);
            }
        } else {
            jSONObject = tn7Var;
        }
        if (z3 && pair == null) {
            IOException iOException2 = new IOException("Multipart response missing manifest part. Manifest is required in version 0 of the expo-updates protocol. This may be due to the response being for a different protocol version.");
            r2.getClass();
            r2.b("Invalid update response", iOException2, ho7Var, tn7Var);
            throw new IOException("Invalid update response", iOException2);
        }
        ?? s46Var = pair != null ? new s46(q46Var, new r46(((fr2) pair.y).a("expo-signature")), (String) pair.x) : tn7Var;
        ?? s46Var2 = (z3 || pair2 == null) ? tn7Var : new s46(q46Var, new r46(((fr2) pair2.y).a("expo-signature")), (String) pair2.x);
        ?? H2 = s46Var != 0 ? H(s46Var, jSONObject, strQ2) : tn7Var;
        if (s46Var2 != 0) {
            String str = ((s46) s46Var2).c;
            try {
                kk0 kk0Var = (kk0) bo7Var.t.getValue();
                if (kk0Var != null) {
                    String str2 = ((s46) s46Var2).b.a;
                    byte[] bytes = str.getBytes(qf0.a);
                    bytes.getClass();
                    jp6 jp6VarA = kk0Var.a(bytes, str2, strQ2);
                    kr7 kr7Var = jp6VarA.a;
                    if (kr7Var == kr7.y) {
                        throw new IOException("Incorrect signature");
                    }
                    if (kr7Var != kr7.z) {
                        kp6 kp6Var = (kp6) hm5.P(str).y;
                        c02 c02Var = jp6VarA.b;
                        if (c02Var != null) {
                            if (!t73.d(c02Var.a, kp6Var != null ? kp6Var.a : tn7Var) || !t73.d(c02Var.b, kp6Var.b)) {
                                throw new CertificateException("Code signing certificate project ID or scope key does not match project ID or scope key in response part");
                            }
                        }
                    }
                }
                tn7Var = new tn7(hm5.P(str));
            } catch (Exception e3) {
                r2.getClass();
                r2.b("Code signing verification failed for directive", e3, ho7.A, tn7Var);
                throw new IOException("Code signing verification failed for directive", e3);
            }
        }
        return new sn7(q46Var, H2, tn7Var);
    }

    public c42 L(ql qlVar, File file, File file2, rn7 rn7Var, Function2 function2) throws IOException {
        File file3;
        boolean z = qlVar.m;
        String str = qlVar.a;
        String str2 = null;
        if (!z) {
            c82.l(dr0.i("Received patch for non-launch asset ", str));
            return null;
        }
        UUID uuid = rn7Var.a;
        ql qlVarD = ((UpdatesDatabase) this.B).y().d(uuid);
        if (qlVarD == null) {
            x61.g(uuid, "Launch asset not found for current update ");
            return null;
        }
        String str3 = qlVarD.i;
        if (str3 == null) {
            a66.j(uuid, " is missing a relative path", "Launch asset for update ");
            return null;
        }
        boolean z2 = u17.h0(str3, "file:///android_res/", false) || u17.h0(str3, "file:///android_asset/", false);
        if (!z2) {
            file3 = new File(file2, str3);
        } else {
            if (function2 == null) {
                c82.l("The launch asset lives in the app binary and cannot be extracted without an extractor");
                return null;
            }
            file3 = new File(dr0.t(file.getAbsolutePath(), ".base"));
            try {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                function2.invoke(qlVarD, file3);
            } catch (Exception e) {
                file3.delete();
                IOException iOException = e instanceof IOException ? (IOException) e : null;
                if (iOException != null) {
                    throw iOException;
                }
                throw new IOException("Failed to extract the embedded launch asset", e);
            }
        }
        if (!file3.exists()) {
            a66.j(file3, " is missing; cannot apply patch", "Base asset ");
            return null;
        }
        String str4 = qlVarD.k;
        if (str4 != null) {
            try {
                String strEncodeToString = Base64.encodeToString(tp7.g(file3), 11);
                strEncodeToString.getClass();
                str2 = strEncodeToString;
            } catch (Exception unused) {
            }
            if (str2 != null && !str4.equals(str2)) {
                ((ax5) this.A).u("Asset hash mismatch for update " + uuid + "; expected=" + str4 + " actual=" + str2, ho7.C, uuid.toString(), str);
                if (z2) {
                    file3.delete();
                }
                throw new IOException("Asset hash mismatch for update " + uuid + "; expected=" + str4 + " actual=" + str2);
            }
        }
        return new c42(file3, z2);
    }

    @Override // defpackage.ln3
    public ln3 M(uh0 uh0Var, vi4 vi4Var) {
        ArrayList arrayList = new ArrayList();
        return new k71(((sa6) this.y).i0(uh0Var, dt6.l, arrayList), this, vi4Var, arrayList);
    }

    public void N() {
        for (kn0 kn0Var : ((HashMap) this.x).keySet()) {
            for (xd1 xd1Var : kn0Var.c) {
                if (xd1Var.b == 2 && !((HashMap) this.z).containsKey(xd1Var.a)) {
                    HashMap map = (HashMap) this.z;
                    nh5 nh5Var = xd1Var.a;
                    Set set = Collections.EMPTY_SET;
                    aq3 aq3Var = new aq3();
                    aq3Var.b = null;
                    aq3Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    aq3Var.a.addAll(set);
                    map.put(nh5Var, aq3Var);
                } else if (((HashMap) this.y).containsKey(xd1Var.a)) {
                    continue;
                } else {
                    int i = xd1Var.b;
                    if (i == 1) {
                        throw new oe4("Unsatisfied dependency for component " + kn0Var + ": " + xd1Var.a);
                    }
                    if (i != 2) {
                        HashMap map2 = (HashMap) this.y;
                        nh5 nh5Var2 = xd1Var.a;
                        jf4 jf4Var = fy4.c;
                        zn0 zn0Var = fy4.d;
                        fy4 fy4Var = new fy4();
                        fy4Var.a = jf4Var;
                        fy4Var.b = zn0Var;
                        map2.put(nh5Var2, fy4Var);
                    }
                }
            }
        }
    }

    public ArrayList O(ArrayList arrayList) {
        HashMap map = (HashMap) this.y;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kn0 kn0Var = (kn0) it.next();
            if (kn0Var.e == 0) {
                wg5 wg5Var = (wg5) ((HashMap) this.x).get(kn0Var);
                for (nh5 nh5Var : kn0Var.b) {
                    if (map.containsKey(nh5Var)) {
                        arrayList2.add(new e((fy4) ((wg5) map.get(nh5Var)), 12, wg5Var));
                    } else {
                        map.put(nh5Var, wg5Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public ArrayList P() {
        HashMap map = (HashMap) this.z;
        ArrayList arrayList = new ArrayList();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.x).entrySet()) {
            kn0 kn0Var = (kn0) entry.getKey();
            if (kn0Var.e != 0) {
                wg5 wg5Var = (wg5) entry.getValue();
                for (nh5 nh5Var : kn0Var.b) {
                    if (!map2.containsKey(nh5Var)) {
                        map2.put(nh5Var, new HashSet());
                    }
                    ((Set) map2.get(nh5Var)).add(wg5Var);
                }
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (map.containsKey(entry2.getKey())) {
                aq3 aq3Var = (aq3) map.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new e(aq3Var, 13, (wg5) it.next()));
                }
            } else {
                nh5 nh5Var2 = (nh5) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                aq3 aq3Var2 = new aq3();
                aq3Var2.b = null;
                aq3Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                aq3Var2.a.addAll(set);
                map.put(nh5Var2, aq3Var2);
            }
        }
        return arrayList;
    }

    public bo0 Q(List list) {
        list.getClass();
        bo0 bo0Var = new bo0((wi4) this.x, (ki7) this.y, (et7) this.z, this, (List) this.B);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xf5 xf5Var = (xf5) it.next();
            ((LinkedHashMap) bo0Var.C).put(Integer.valueOf(xf5Var.B), Integer.valueOf(xf5Var.A));
        }
        return bo0Var;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f7 */
    /* JADX WARN: Code duplicated, block: B:103:0x02fb */
    /* JADX WARN: Code duplicated, block: B:106:0x0310 */
    /* JADX WARN: Code duplicated, block: B:108:0x0316 */
    /* JADX WARN: Code duplicated, block: B:110:0x0319 */
    /* JADX WARN: Code duplicated, block: B:111:0x031c */
    /* JADX WARN: Code duplicated, block: B:113:0x0340 */
    /* JADX WARN: Code duplicated, block: B:117:0x036c */
    /* JADX WARN: Code duplicated, block: B:119:0x0371 */
    /* JADX WARN: Code duplicated, block: B:120:0x0379 */
    /* JADX WARN: Code duplicated, block: B:122:0x037c */
    /* JADX WARN: Code duplicated, block: B:123:0x0383 */
    /* JADX WARN: Code duplicated, block: B:125:0x03a0 */
    /* JADX WARN: Code duplicated, block: B:86:0x0270 */
    /* JADX WARN: Code duplicated, block: B:94:0x02cd */
    /* JADX WARN: Code duplicated, block: B:96:0x02e7 */
    /* JADX WARN: Code duplicated, block: B:99:0x02f3 */
    @Override // defpackage.v27
    public void f(byte[] bArr, int i, int i2, u27 u27Var, bs0 bs0Var) {
        int i3;
        ArrayList arrayList;
        SparseArray sparseArray;
        int i4;
        oy0 oy0Var;
        go1 go1Var;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        co1 co1Var;
        SparseArray sparseArray2;
        int i11;
        go1 go1Var2;
        int i12;
        int i13;
        char c;
        char c2;
        int i14;
        int i15;
        char c3;
        int i16;
        int iKeyAt;
        ho1 ho1Var;
        eo1 eo1Var;
        eo1 eo1Var2;
        Paint paint;
        int i17;
        int[] iArr;
        go1 go1Var3;
        int i18;
        int i19;
        int i20;
        int i21;
        be0 be0Var = new be0(bArr, i + i2);
        be0Var.q(i);
        Paint paint2 = (Paint) this.y;
        Canvas canvas = (Canvas) this.z;
        io1 io1Var = (io1) this.C;
        while (be0Var.b() >= 48 && be0Var.i(8) == 15) {
            int i22 = be0Var.i(8);
            int i23 = 16;
            int i24 = be0Var.i(16);
            int i25 = be0Var.i(16);
            int iF = be0Var.f() + i25;
            if (i25 * 8 > be0Var.b()) {
                q40.I("DvbParser", "Data field length exceeds limit");
                be0Var.t(be0Var.b());
            } else {
                int i26 = 4;
                switch (i22) {
                    case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                        if (i24 == io1Var.a) {
                            qv4 qv4Var = io1Var.i;
                            int i27 = 8;
                            be0Var.i(8);
                            int i28 = be0Var.i(4);
                            int i29 = be0Var.i(2);
                            be0Var.t(2);
                            int i30 = i25 - 2;
                            SparseArray sparseArray3 = new SparseArray();
                            while (i30 > 0) {
                                int i31 = be0Var.i(i27);
                                be0Var.t(i27);
                                i30 -= 6;
                                sparseArray3.put(i31, new fo1(be0Var.i(16), be0Var.i(16)));
                                i27 = 8;
                            }
                            qv4 qv4Var2 = new qv4(i28, i29, sparseArray3);
                            if (i29 != 0) {
                                io1Var.i = qv4Var2;
                                io1Var.c.clear();
                                io1Var.d.clear();
                                io1Var.e.clear();
                            } else if (qv4Var != null && qv4Var.x != i28) {
                                io1Var.i = qv4Var2;
                            }
                        }
                        break;
                    case 17:
                        qv4 qv4Var3 = io1Var.i;
                        SparseArray sparseArray4 = io1Var.c;
                        if (i24 == io1Var.a && qv4Var3 != null) {
                            int i32 = be0Var.i(8);
                            be0Var.t(4);
                            boolean zH = be0Var.h();
                            be0Var.t(3);
                            int i33 = be0Var.i(16);
                            int i34 = be0Var.i(16);
                            be0Var.i(3);
                            int i35 = be0Var.i(3);
                            be0Var.t(2);
                            int i36 = be0Var.i(8);
                            int i37 = be0Var.i(8);
                            int i38 = be0Var.i(4);
                            int i39 = be0Var.i(2);
                            be0Var.t(2);
                            int i40 = i25 - 10;
                            SparseArray sparseArray5 = new SparseArray();
                            while (i40 > 0) {
                                int i41 = be0Var.i(i23);
                                int i42 = be0Var.i(2);
                                be0Var.i(2);
                                int i43 = be0Var.i(12);
                                be0Var.t(i26);
                                int i44 = be0Var.i(12);
                                int i45 = i40 - 6;
                                if (i42 == 1 || i42 == 2) {
                                    be0Var.i(8);
                                    be0Var.i(8);
                                    i40 -= 8;
                                } else {
                                    i40 = i45;
                                }
                                sparseArray5.put(i41, new ho1(i43, i44));
                                i26 = 4;
                                i23 = 16;
                            }
                            go1 go1Var4 = new go1(i32, zH, i33, i34, i35, i36, i37, i38, i39, sparseArray5);
                            if (qv4Var3.y == 0 && (go1Var3 = (go1) sparseArray4.get(i32)) != null) {
                                SparseArray sparseArray6 = go1Var3.j;
                                for (int i46 = 0; i46 < sparseArray6.size(); i46++) {
                                    go1Var4.j.put(sparseArray6.keyAt(i46), (ho1) sparseArray6.valueAt(i46));
                                }
                            }
                            sparseArray4.put(go1Var4.a, go1Var4);
                        }
                        break;
                    case 18:
                        if (i24 == io1Var.a) {
                            co1 co1VarG = G(be0Var, i25);
                            io1Var.d.put(co1VarG.a, co1VarG);
                        } else if (i24 == io1Var.b) {
                            co1 co1VarG2 = G(be0Var, i25);
                            io1Var.f.put(co1VarG2.a, co1VarG2);
                        }
                        break;
                    case 19:
                        if (i24 == io1Var.a) {
                            eo1 eo1VarI = I(be0Var);
                            io1Var.e.put(eo1VarI.a, eo1VarI);
                        } else if (i24 == io1Var.b) {
                            eo1 eo1VarI2 = I(be0Var);
                            io1Var.g.put(eo1VarI2.a, eo1VarI2);
                        }
                        break;
                    case 20:
                        if (i24 == io1Var.a) {
                            be0Var.t(4);
                            boolean zH2 = be0Var.h();
                            be0Var.t(3);
                            int i47 = be0Var.i(16);
                            int i48 = be0Var.i(16);
                            if (zH2) {
                                int i49 = be0Var.i(16);
                                i18 = be0Var.i(16);
                                i21 = be0Var.i(16);
                                i19 = be0Var.i(16);
                                i20 = i49;
                            } else {
                                i18 = i47;
                                i19 = i48;
                                i20 = 0;
                                i21 = 0;
                            }
                            io1Var.h = new do1(i47, i48, i20, i18, i21, i19);
                        }
                        break;
                }
                be0Var.u(iF - be0Var.f());
            }
        }
        qv4 qv4Var4 = io1Var.i;
        if (qv4Var4 == null) {
            c33 c33Var = e33.y;
            oy0Var = new oy0(-9223372036854775807L, -9223372036854775807L, g06.B);
        } else {
            do1 do1Var = io1Var.h;
            if (do1Var == null) {
                do1Var = (do1) this.A;
            }
            Bitmap bitmap = (Bitmap) this.D;
            if (bitmap != null) {
                i3 = 1;
                if (do1Var.a + 1 != bitmap.getWidth() || do1Var.b + 1 != ((Bitmap) this.D).getHeight()) {
                }
                arrayList = new ArrayList();
                sparseArray = (SparseArray) qv4Var4.z;
                i4 = 0;
                while (i4 < sparseArray.size()) {
                    canvas.save();
                    fo1 fo1Var = (fo1) sparseArray.valueAt(i4);
                    go1Var = (go1) io1Var.c.get(sparseArray.keyAt(i4));
                    i5 = fo1Var.a + do1Var.c;
                    i6 = fo1Var.b + do1Var.e;
                    i7 = go1Var.c;
                    int i50 = go1Var.f;
                    i8 = go1Var.d;
                    i9 = i5 + i7;
                    i10 = i6 + i8;
                    SparseArray sparseArray7 = sparseArray;
                    canvas.clipRect(i5, i6, Math.min(i9, do1Var.d), Math.min(i10, do1Var.f));
                    co1Var = (co1) io1Var.d.get(i50);
                    if (co1Var == null && (co1Var = (co1) io1Var.f.get(i50)) == null) {
                        co1Var = (co1) this.B;
                    }
                    sparseArray2 = go1Var.j;
                    i11 = 0;
                    while (i11 < sparseArray2.size()) {
                        iKeyAt = sparseArray2.keyAt(i11);
                        int i51 = i4;
                        ho1Var = (ho1) sparseArray2.valueAt(i11);
                        SparseArray sparseArray8 = sparseArray2;
                        eo1Var = (eo1) io1Var.e.get(iKeyAt);
                        if (eo1Var == null) {
                            eo1Var = (eo1) io1Var.g.get(iKeyAt);
                        }
                        eo1Var2 = eo1Var;
                        if (eo1Var2 == null) {
                            if (eo1Var2.b) {
                                paint = null;
                            } else {
                                paint = (Paint) this.x;
                            }
                            int i52 = i5;
                            i17 = go1Var.e;
                            int i53 = i52 + ho1Var.a;
                            int i54 = ho1Var.b + i6;
                            if (i17 == 3) {
                                iArr = co1Var.d;
                            } else if (i17 == 2) {
                                iArr = co1Var.c;
                            } else {
                                iArr = co1Var.b;
                            }
                            Paint paint3 = paint;
                            int[] iArr2 = iArr;
                            F(eo1Var2.c, iArr2, i17, i53, i54, paint3, canvas);
                            F(eo1Var2.d, iArr2, i17, i53, i54 + 1, paint3, canvas);
                        }
                        i11++;
                        go1Var = go1Var;
                        i5 = i5;
                        sparseArray2 = sparseArray8;
                        i4 = i51;
                        io1Var = io1Var;
                        i7 = i7;
                        i8 = i8;
                    }
                    io1 io1Var2 = io1Var;
                    int i55 = i4;
                    go1Var2 = go1Var;
                    i12 = i5;
                    int i56 = i7;
                    int i57 = i8;
                    if (go1Var2.b) {
                        i15 = go1Var2.e;
                        if (i15 == 3) {
                            i16 = co1Var.d[go1Var2.g];
                            c3 = 2;
                        } else {
                            c3 = 2;
                            if (i15 == 2) {
                                i16 = co1Var.c[go1Var2.h];
                            } else {
                                i16 = co1Var.b[go1Var2.i];
                            }
                        }
                        paint2.setColor(i16);
                        i13 = i12;
                        c2 = c3;
                        i14 = 0;
                        c = 3;
                        canvas.drawRect(i13, i6, i9, i10, paint2);
                    } else {
                        i13 = i12;
                        c = 3;
                        c2 = 2;
                        i14 = 0;
                    }
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) this.D, i13, i6, i56, i57);
                    float f = do1Var.a;
                    float f2 = i6;
                    float f3 = do1Var.b;
                    arrayList.add(new ly0(null, null, null, bitmapCreateBitmap, f2 / f3, 0, 0, i13 / f, 0, Integer.MIN_VALUE, -3.4028235E38f, i56 / f, i57 / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                    canvas.drawColor(i14, PorterDuff.Mode.CLEAR);
                    canvas.restore();
                    i4 = i55 + 1;
                    do1Var = do1Var;
                    arrayList = arrayList;
                    sparseArray = sparseArray7;
                    io1Var = io1Var2;
                }
                oy0Var = new oy0(-9223372036854775807L, -9223372036854775807L, arrayList);
            } else {
                i3 = 1;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(do1Var.a + i3, do1Var.b + i3, Bitmap.Config.ARGB_8888);
            this.D = bitmapCreateBitmap2;
            canvas.setBitmap(bitmapCreateBitmap2);
            arrayList = new ArrayList();
            sparseArray = (SparseArray) qv4Var4.z;
            i4 = 0;
            while (i4 < sparseArray.size()) {
                canvas.save();
                fo1 fo1Var2 = (fo1) sparseArray.valueAt(i4);
                go1Var = (go1) io1Var.c.get(sparseArray.keyAt(i4));
                i5 = fo1Var2.a + do1Var.c;
                i6 = fo1Var2.b + do1Var.e;
                i7 = go1Var.c;
                int i58 = go1Var.f;
                i8 = go1Var.d;
                i9 = i5 + i7;
                i10 = i6 + i8;
                SparseArray sparseArray9 = sparseArray;
                canvas.clipRect(i5, i6, Math.min(i9, do1Var.d), Math.min(i10, do1Var.f));
                co1Var = (co1) io1Var.d.get(i58);
                if (co1Var == null) {
                    co1Var = (co1) this.B;
                }
                sparseArray2 = go1Var.j;
                i11 = 0;
                while (i11 < sparseArray2.size()) {
                    iKeyAt = sparseArray2.keyAt(i11);
                    int i59 = i4;
                    ho1Var = (ho1) sparseArray2.valueAt(i11);
                    SparseArray sparseArray10 = sparseArray2;
                    eo1Var = (eo1) io1Var.e.get(iKeyAt);
                    if (eo1Var == null) {
                        eo1Var = (eo1) io1Var.g.get(iKeyAt);
                    }
                    eo1Var2 = eo1Var;
                    if (eo1Var2 == null) {
                        if (eo1Var2.b) {
                            paint = null;
                        } else {
                            paint = (Paint) this.x;
                        }
                        int i510 = i5;
                        i17 = go1Var.e;
                        int i511 = i510 + ho1Var.a;
                        int i512 = ho1Var.b + i6;
                        if (i17 == 3) {
                            iArr = co1Var.d;
                        } else if (i17 == 2) {
                            iArr = co1Var.c;
                        } else {
                            iArr = co1Var.b;
                        }
                        Paint paint4 = paint;
                        int[] iArr3 = iArr;
                        F(eo1Var2.c, iArr3, i17, i511, i512, paint4, canvas);
                        F(eo1Var2.d, iArr3, i17, i511, i512 + 1, paint4, canvas);
                    }
                    i11++;
                    go1Var = go1Var;
                    i5 = i5;
                    sparseArray2 = sparseArray10;
                    i4 = i59;
                    io1Var = io1Var;
                    i7 = i7;
                    i8 = i8;
                }
                io1 io1Var3 = io1Var;
                int i513 = i4;
                go1Var2 = go1Var;
                i12 = i5;
                int i514 = i7;
                int i515 = i8;
                if (go1Var2.b) {
                    i15 = go1Var2.e;
                    if (i15 == 3) {
                        i16 = co1Var.d[go1Var2.g];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        if (i15 == 2) {
                            i16 = co1Var.c[go1Var2.h];
                        } else {
                            i16 = co1Var.b[go1Var2.i];
                        }
                    }
                    paint2.setColor(i16);
                    i13 = i12;
                    c2 = c3;
                    i14 = 0;
                    c = 3;
                    canvas.drawRect(i13, i6, i9, i10, paint2);
                } else {
                    i13 = i12;
                    c = 3;
                    c2 = 2;
                    i14 = 0;
                }
                Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) this.D, i13, i6, i514, i515);
                float f4 = do1Var.a;
                float f5 = i6;
                float f6 = do1Var.b;
                arrayList.add(new ly0(null, null, null, bitmapCreateBitmap3, f5 / f6, 0, 0, i13 / f4, 0, Integer.MIN_VALUE, -3.4028235E38f, i514 / f4, i515 / f6, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(i14, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i4 = i513 + 1;
                do1Var = do1Var;
                arrayList = arrayList;
                sparseArray = sparseArray9;
                io1Var = io1Var3;
            }
            oy0Var = new oy0(-9223372036854775807L, -9223372036854775807L, arrayList);
        }
        bs0Var.accept(oy0Var);
    }

    @Override // defpackage.v27
    public int g() {
        return 2;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new yh((Context) ((Provider) this.x).get(), (kd4) ((Provider) this.y).get(), (b86) ((Provider) this.z).get(), (n21) ((zu4) this.A).get(), (Executor) ((Provider) this.B).get(), (b86) ((Provider) this.C).get(), new ck4(11), new ck4(10), (b86) ((Provider) this.D).get());
    }

    public byte[] h(File file, o46 o46Var, File file2, String str, ql qlVar, String str2) {
        ax5 ax5Var = (ax5) this.A;
        o46Var.getClass();
        file2.getClass();
        qlVar.getClass();
        String str3 = qlVar.a;
        File file3 = new File(dr0.t(file2.getAbsolutePath(), ".patch"));
        File file4 = new File(dr0.t(file2.getAbsolutePath(), ".patched"));
        try {
            try {
                File parentFile = file3.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File parentFile2 = file4.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
                InputStream inputStreamE = o46Var.e();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        a51.d(inputStreamE, fileOutputStream, 8192);
                        fileOutputStream.close();
                        inputStreamE.close();
                        y32 y32Var = (y32) this.D;
                        String absolutePath = file.getAbsolutePath();
                        absolutePath.getClass();
                        String absolutePath2 = file4.getAbsolutePath();
                        absolutePath2.getClass();
                        String absolutePath3 = file3.getAbsolutePath();
                        absolutePath3.getClass();
                        int iIntValue = ((Number) y32Var.g(absolutePath, absolutePath2, absolutePath3)).intValue();
                        if (iIntValue != 0) {
                            throw new IOException("BSPatch exited with code " + iIntValue + " while applying patch");
                        }
                        FileInputStream fileInputStream = new FileInputStream(file4);
                        try {
                            byte[] bArrH = tp7.h(fileInputStream, file2, str);
                            ax5Var.c("Applied diff for asset " + str3, ho7.y, str2, str3);
                            fileInputStream.close();
                            if (file3.exists()) {
                                file3.delete();
                            }
                            if (file4.exists()) {
                                file4.delete();
                            }
                            return bArrH;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(fileInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            qj8.f(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        qj8.f(inputStreamE, th5);
                        throw th6;
                    }
                }
            } catch (Exception e) {
                IOException iOException = e instanceof IOException ? (IOException) e : null;
                if (iOException == null) {
                    iOException = new IOException("Failed to apply patch", e);
                }
                ho7 ho7Var = ho7.C;
                ax5Var.getClass();
                ax5Var.b("Failed to apply patch for asset " + str3, iOException, ho7Var, null);
                throw iOException;
            }
        } catch (Throwable th7) {
            if (file3.exists()) {
                file3.delete();
            }
            if (file4.exists()) {
                file4.delete();
            }
            throw th7;
        }
    }

    public byte[] i(ql qlVar, o46 o46Var, File file, File file2, rn7 rn7Var, rn7 rn7Var2, String str, Function2 function2) throws Exception {
        qlVar.getClass();
        o46Var.getClass();
        file.getClass();
        file2.getClass();
        rn7Var.getClass();
        try {
            c42 c42VarL = L(qlVar, file, file2, rn7Var, function2);
            try {
                byte[] bArrH = h(c42VarL.a, o46Var, file, str, qlVar, rn7Var2 != null ? rn7Var2.a.toString() : null);
                if (c42VarL.b) {
                }
                return bArrH;
            } finally {
                if (c42VarL.b) {
                    c42VarL.a.delete();
                }
            }
        } catch (Exception e) {
            o46Var.close();
            if (e instanceof IOException) {
                throw e;
            }
            throw new IOException("Failed to prepare asset for diff", e);
        }
    }

    @Override // defpackage.ln3
    public void j() {
        sa6 sa6Var = (sa6) this.z;
        uh0 uh0Var = (uh0) this.B;
        HashMap map = (HashMap) this.x;
        map.getClass();
        boolean zF0 = false;
        if (uh0Var.equals(bu6.b)) {
            Object obj = map.get(vi4.e("value"));
            yh3 yh3Var = obj instanceof yh3 ? (yh3) obj : null;
            if (yh3Var != null) {
                Object obj2 = ((pq0) yh3Var).a;
                wh3 wh3Var = obj2 instanceof wh3 ? (wh3) obj2 : null;
                if (wh3Var != null) {
                    zF0 = sa6Var.f0(wh3Var.a.a);
                }
            }
        }
        if (zF0 || sa6Var.f0(uh0Var)) {
            return;
        }
        ((List) this.C).add(new sc(((if4) this.A).Z(), map, (dt6) this.D));
    }

    @Override // defpackage.ln3
    public void k(vi4 vi4Var, Object obj) {
        pq0 pq0VarO = to4.o((of4) ((sa6) this.y).A, obj);
        if (pq0VarO == null) {
            pq0VarO = new bu1("Unsupported annotation argument: " + vi4Var);
        }
        ((HashMap) this.x).put(vi4Var, pq0VarO);
    }

    @Override // defpackage.vn0
    public synchronized wg5 l(nh5 nh5Var) {
        aq3 aq3Var = (aq3) ((HashMap) this.z).get(nh5Var);
        if (aq3Var != null) {
            return aq3Var;
        }
        return E;
    }

    @Override // defpackage.vn0
    public synchronized wg5 m(nh5 nh5Var) {
        oc8.f(nh5Var, "Null interface requested.");
        return (wg5) ((HashMap) this.y).get(nh5Var);
    }

    public sa6 p(ql qlVar, JSONObject jSONObject, bo7 bo7Var, boolean z) throws JSONException {
        qlVar.getClass();
        jSONObject.getClass();
        nc1 nc1Var = new nc1(5);
        Uri uri = qlVar.d;
        uri.getClass();
        String string = uri.toString();
        string.getClass();
        nc1Var.r(string);
        d(nc1Var, qlVar.f);
        d(nc1Var, jSONObject);
        nc1Var.l("Expo-Platform", "android");
        nc1Var.l("Expo-Protocol-Version", "1");
        nc1Var.l("Expo-API-Version", "1");
        nc1Var.l("Expo-Updates-Environment", "BARE");
        nc1Var.l("EAS-Client-ID", (String) this.y);
        boolean z2 = z && qlVar.m && bo7Var.p && qlVar.k != null;
        jSONObject.optString("Expo-Current-Update-ID", "");
        jSONObject.optString("Expo-Requested-Update-ID", "");
        nc1Var.l("Accept", "*/*");
        if (z2) {
            nc1Var.l("A-IM", "bsdiff");
        } else {
            ((rr5) nc1Var.A).S("A-IM");
        }
        String str = bo7Var.d;
        if (str != null && str.length() != 0) {
            nc1Var.l("Expo-Runtime-Version", str);
        }
        for (Map.Entry entry : bo7Var.i.entrySet()) {
            nc1Var.l((String) entry.getKey(), (String) entry.getValue());
        }
        return nc1Var.c();
    }

    public sa6 q(JSONObject jSONObject, bo7 bo7Var, ax5 ax5Var) throws JSONException {
        ax5Var.getClass();
        nc1 nc1Var = new nc1(5);
        String string = bo7Var.b.toString();
        string.getClass();
        nc1Var.r(string);
        d(nc1Var, jSONObject);
        nc1Var.l("Accept", "multipart/mixed,application/expo+json,application/json");
        nc1Var.l("Expo-Platform", "android");
        nc1Var.l("Expo-Protocol-Version", "1");
        nc1Var.l("Expo-API-Version", "1");
        nc1Var.l("Expo-Updates-Environment", "BARE");
        nc1Var.l("Expo-JSON-Error", "true");
        nc1Var.l("EAS-Client-ID", (String) this.y);
        String str = bo7Var.d;
        if (str != null && str.length() != 0) {
            nc1Var.l("Expo-Runtime-Version", str);
        }
        String str2 = null;
        try {
            File file = new File((File) this.x, "expo-error.log");
            if (file.exists()) {
                String strN = k82.N(file, qf0.a);
                file.delete();
                str2 = strN;
            }
        } catch (Exception e) {
            ax5Var.b("Failed to read error log", e, ho7.y, null);
        }
        if (str2 != null) {
            nc1Var.l("Expo-Fatal-Error", str2.substring(0, Math.min(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, str2.length())));
        }
        for (Map.Entry entry : bo7Var.i.entrySet()) {
            nc1Var.l((String) entry.getKey(), (String) entry.getValue());
        }
        kk0 kk0Var = (kk0) bo7Var.t.getValue();
        if (kk0Var != null) {
            Pair pair = new Pair("sig", m30.z);
            Pair pair2 = new Pair("keyid", c17.b((String) kk0Var.f.getValue()));
            ((ik0) kk0Var.e.getValue()).getClass();
            Map mapU = x14.U(new Pair[]{pair, pair2, new Pair("alg", c17.b("rsa-v1_5-sha256"))});
            Iterator it = mapU.keySet().iterator();
            while (it.hasNext()) {
                vj8.c((String) it.next());
            }
            Map mapUnmodifiableMap = Collections.unmodifiableMap(mapU);
            StringBuilder sb = new StringBuilder();
            String str3 = "";
            for (Map.Entry entry2 : mapUnmodifiableMap.entrySet()) {
                sb.append(str3);
                String str4 = (String) entry2.getKey();
                ps3 ps3Var = (ps3) entry2.getValue();
                sb.append(str4);
                if (Boolean.TRUE.equals(ps3Var.get())) {
                    ps3Var.a().a(sb);
                } else {
                    sb.append("=");
                    ps3Var.l(sb);
                }
                str3 = ", ";
            }
            nc1Var.l("expo-expect-signature", sb.toString());
        }
        return nc1Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058 */
    public String r(m46 m46Var) {
        String strG;
        String str;
        try {
            o46 o46Var = m46Var.D;
            if (o46Var != null) {
                strG = o46Var.G();
            } else {
                strG = null;
            }
        } catch (IOException e) {
            ax5 ax5Var = (ax5) this.A;
            String strConcat = "Could not read body of unsuccessful remote update response: ".concat(qs5.A(e));
            ax5Var.getClass();
            ax5Var.u(strConcat, ho7.B, null, null);
        }
        if (strG == null) {
            str = "Unknown error";
        } else {
            str = m17.s0(strG) ? null : strG;
            if (str == null) {
                str = "Unknown error";
            } else if (str.length() > 512) {
                str = m17.M0(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, str) + "… (truncated, " + str.length() + " characters total)";
            }
        }
        return "HTTP " + m46Var.A + ": " + str;
    }

    @Override // defpackage.v27
    public void reset() {
        io1 io1Var = (io1) this.C;
        io1Var.c.clear();
        io1Var.d.clear();
        io1Var.e.clear();
        io1Var.f.clear();
        io1Var.g.clear();
        io1Var.h = null;
        io1Var.i = null;
    }

    public void s(HashMap map, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : map.entrySet()) {
            kn0 kn0Var = (kn0) entry.getKey();
            wg5 wg5Var = (wg5) entry.getValue();
            int i = kn0Var.d;
            if (i == 1 || (i == 2 && z)) {
                wg5Var.get();
            }
        }
        lu1 lu1Var = (lu1) this.B;
        synchronized (lu1Var) {
            try {
                arrayDeque = lu1Var.b;
                if (arrayDeque != null) {
                    lu1Var.b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                lu1Var.a((iu1) it.next());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0025 */
    public Object t(ql qlVar, File file, JSONObject jSONObject, rn7 rn7Var, rn7 rn7Var2, sw0 sw0Var, a02 a02Var, tt0 tt0Var) throws IOException {
        e42 e42Var;
        Exception e;
        ax5 ax5Var;
        boolean z;
        String str;
        ql qlVar2 = qlVar;
        ax5 ax5Var2 = (ax5) this.A;
        if (tt0Var instanceof e42) {
            e42Var = (e42) tt0Var;
            int i = e42Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                e42Var.B = i - Integer.MIN_VALUE;
            } else {
                e42Var = new e42(this, tt0Var);
            }
        } else {
            e42Var = new e42(this, tt0Var);
        }
        e42 e42Var2 = e42Var;
        Object objU = e42Var2.z;
        int i2 = e42Var2.B;
        ho7 ho7Var = ho7.C;
        try {
            if (i2 == 0) {
                tn2.C(objU);
                Uri uri = qlVar2.d;
                String str2 = qlVar2.a;
                if (uri == null) {
                    String strI = dr0.i("Failed to download asset ", str2);
                    Exception exc = new Exception("Asset missing URL");
                    ax5Var2.getClass();
                    ax5Var2.b(strI, exc, ho7Var, null);
                    throw new IOException(strI, exc);
                }
                String strA = tp7.a(qlVar2);
                if (!tp7.d(strA)) {
                    String strI2 = dr0.i("Failed to download asset ", str2);
                    IOException iOException = new IOException(dr0.j("Asset filename \"", strA, "\" would resolve outside the updates directory"));
                    ax5Var2.getClass();
                    ax5Var2.b(strI2, iOException, ho7Var, null);
                    throw new IOException(strI2, iOException);
                }
                File file2 = new File(file, strA);
                if (file2.exists()) {
                    qlVar2.i = strA;
                    return new a42(qlVar2, false);
                }
                boolean z2 = (!qlVar2.m || rn7Var == null || rn7Var2 == null || rn7Var.a.equals(rn7Var2.a)) ? false : true;
                try {
                    sa6 sa6VarP = p(qlVar2, jSONObject, (bo7) this.z, z2);
                    String str3 = qlVar2.k;
                    i42 i42Var = sw0Var != null ? new i42(new z32(0, sw0Var)) : null;
                    e42Var2.x = qlVar2;
                    e42Var2.y = strA;
                    e42Var2.B = 1;
                    ax5Var = ax5Var2;
                    z = true;
                    try {
                        objU = u(qlVar2, jSONObject, sa6VarP, str3, file2, file, i42Var, z2, rn7Var, rn7Var2, a02Var, e42Var2);
                        Object obj = ov0.x;
                        if (objU == obj) {
                            return obj;
                        }
                        qlVar2 = qlVar;
                        str = strA;
                    } catch (Exception e2) {
                        e = e2;
                        qlVar2 = qlVar;
                        String str4 = "Failed to download asset " + qlVar2.a;
                        ax5Var.getClass();
                        ax5Var.b(str4, e, ho7Var, null);
                        throw new IOException(str4, e);
                    }
                } catch (Exception e3) {
                    e = e3;
                    ax5Var = ax5Var2;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = e42Var2.y;
                qlVar2 = e42Var2.x;
                tn2.C(objU);
                ax5Var = ax5Var2;
                z = true;
            }
            try {
                qlVar2.h = new Date();
                qlVar2.i = str;
                qlVar2.j = ((b42) objU).b;
                return new a42(qlVar2, z);
            } catch (Exception e4) {
                e = e4;
                String str5 = "Failed to download asset " + qlVar2.a;
                ax5Var.getClass();
                ax5Var.b(str5, e, ho7Var, null);
                throw new IOException(str5, e);
            }
        } catch (Exception e5) {
            e = e5;
            ax5Var = ax5Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r18v0, types: [bo0] */
    /* JADX WARN: Type inference failed for: r1v10, types: [rn7] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r20v1, types: [ql] */
    /* JADX WARN: Type inference failed for: r20v2, types: [ql] */
    /* JADX WARN: Type inference failed for: r20v3, types: [ql] */
    /* JADX WARN: Type inference failed for: r20v4, types: [ql] */
    /* JADX WARN: Type inference failed for: r25v2, types: [rn7] */
    /* JADX WARN: Type inference failed for: r2v0, types: [sa6] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v5, types: [sa6] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [ql] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [sa6] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    public Object u(ql qlVar, JSONObject jSONObject, sa6 sa6Var, String str, File file, File file2, i42 i42Var, boolean z, rn7 rn7Var, rn7 rn7Var2, Function2 function2, tt0 tt0Var) throws IOException {
        f42 f42Var;
        IOException e;
        Throwable th;
        ?? r12;
        ?? r13;
        ?? r5;
        ?? r2;
        Throwable th2;
        Throwable th3;
        ?? r8;
        ?? r6;
        ?? r3;
        ?? r9;
        ?? r7;
        String str2;
        File file3;
        File file4;
        i42 i42Var2;
        rn7 rn7Var3;
        Function2 function3;
        ?? r17;
        JSONObject jSONObject2;
        ?? r1;
        boolean z2;
        ?? r4;
        m46 m46Var;
        ?? r14;
        String str3;
        i42 i42Var3;
        boolean z3;
        ?? r10;
        m46 m46Var2;
        ?? r11;
        File file5;
        String lowerCase;
        String lowerCase2;
        Object z46Var;
        ?? r15;
        m46 m46Var3;
        ?? r16;
        File file6;
        ?? r18;
        m46 m46Var4;
        ?? r19;
        m46 m46Var5;
        o46 o46Var;
        ?? r20;
        String string;
        byte[] bArrH;
        ?? r21;
        o46 o46Var2;
        byte[] bArr;
        ?? r22;
        m46 m46Var6;
        o46 o46Var3;
        o46 o46Var4;
        m46 m46Var7;
        o46 o46Var5;
        o46 o46Var6;
        ?? r23 = sa6Var;
        ax5 ax5Var = (ax5) this.A;
        String str4 = "Patch application failed for asset ";
        if (tt0Var instanceof f42) {
            f42Var = (f42) tt0Var;
            int i = f42Var.M;
            if ((i & Integer.MIN_VALUE) != 0) {
                f42Var.M = i - Integer.MIN_VALUE;
            } else {
                f42Var = new f42(this, tt0Var);
            }
        } else {
            f42Var = new f42(this, tt0Var);
        }
        ?? r24 = f42Var.K;
        int i2 = f42Var.M;
        ho7 ho7Var = ho7.C;
        ov0 ov0Var = ov0.x;
        try {
            try {
                try {
                    try {
                        if (i2 == 0) {
                            tn2.C(r24);
                            f42Var.x = qlVar;
                            f42Var.y = jSONObject;
                            f42Var.z = r23;
                            str2 = str;
                            f42Var.A = str2;
                            file3 = file;
                            f42Var.B = file3;
                            file4 = file2;
                            f42Var.C = file4;
                            f42Var.D = i42Var;
                            f42Var.E = rn7Var;
                            f42Var.F = rn7Var2;
                            f42Var.G = function2;
                            f42Var.J = z;
                            f42Var.M = 1;
                            Object objV = v(r23, i42Var, f42Var);
                            if (objV != ov0Var) {
                                i42Var2 = i42Var;
                                rn7Var3 = rn7Var;
                                function3 = function2;
                                r17 = objV;
                                jSONObject2 = jSONObject;
                                r1 = rn7Var2;
                                z2 = z;
                                r4 = r23;
                                r23 = qlVar;
                            }
                            return ov0Var;
                        }
                        if (i2 != 1) {
                            if (i2 == 2) {
                                o46 o46Var7 = f42Var.I;
                                m46 m46Var8 = f42Var.H;
                                file5 = f42Var.B;
                                sa6 sa6Var2 = f42Var.z;
                                tn2.C(r24);
                                o46Var2 = o46Var7;
                                m46Var2 = m46Var8;
                                r11 = r24;
                                r10 = sa6Var2;
                                bArr = (byte[]) r11;
                                o46Var3 = o46Var2;
                                m46Var6 = m46Var2;
                                r22 = r10;
                                file3 = file5;
                                o46Var4 = o46Var3;
                                m46Var7 = m46Var6;
                                bArrH = bArr;
                                r21 = r22;
                                try {
                                    qj8.f(o46Var4, null);
                                    try {
                                        qj8.f(m46Var7, null);
                                        return new b42(file3, bArrH);
                                    } catch (IOException e2) {
                                        e = e2;
                                        r23 = r21;
                                        String str5 = "Failed to download asset from URL " + ((jv2) ((sa6) r23).y);
                                        ax5Var.getClass();
                                        ax5Var.b(str5, e, ho7Var, null);
                                        throw new IOException(str5, e);
                                    }
                                } catch (Throwable th4) {
                                    th3 = th4;
                                    r7 = r21;
                                    r8 = m46Var7;
                                    r24 = r7;
                                    r9 = r8;
                                    try {
                                        throw th3;
                                    } catch (Throwable th5) {
                                        qj8.f(r9, th3);
                                        throw th5;
                                    }
                                }
                            }
                            if (i2 == 3) {
                                o46 o46Var8 = f42Var.I;
                                m46 m46Var9 = f42Var.H;
                                file5 = f42Var.B;
                                sa6 sa6Var3 = f42Var.z;
                                tn2.C(r24);
                                o46Var = o46Var8;
                                m46Var5 = m46Var9;
                                r20 = r24;
                                r19 = sa6Var3;
                                bArr = (byte[]) r20;
                                o46Var3 = o46Var;
                                m46Var6 = m46Var5;
                                r22 = r19;
                                file3 = file5;
                                o46Var4 = o46Var3;
                                m46Var7 = m46Var6;
                                bArrH = bArr;
                                r21 = r22;
                                try {
                                    qj8.f(o46Var4, null);
                                    try {
                                        qj8.f(m46Var7, null);
                                        return new b42(file3, bArrH);
                                    } catch (IOException e3) {
                                        e = e3;
                                        r23 = r21;
                                        String str6 = "Failed to download asset from URL " + ((jv2) ((sa6) r23).y);
                                        ax5Var.getClass();
                                        ax5Var.b(str6, e, ho7Var, null);
                                        throw new IOException(str6, e);
                                    }
                                } catch (Throwable th6) {
                                    th3 = th6;
                                    r7 = r21;
                                    r8 = m46Var7;
                                    r24 = r7;
                                    r9 = r8;
                                    try {
                                        throw th3;
                                    } catch (Throwable th7) {
                                        qj8.f(r9, th3);
                                        throw th7;
                                    }
                                }
                            }
                            if (i2 != 4) {
                                a66.m("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            o46 o46Var9 = f42Var.I;
                            m46 m46Var10 = f42Var.H;
                            file6 = f42Var.B;
                            sa6 sa6Var4 = f42Var.z;
                            tn2.C(r24);
                            o46Var6 = o46Var9;
                            m46Var3 = m46Var10;
                            r16 = r24;
                            r15 = sa6Var4;
                            file3 = file6;
                            z46Var = (byte[]) r16;
                            o46Var5 = o46Var6;
                            m46Var4 = m46Var3;
                            r18 = r15;
                            bArrH = (byte[]) z46Var;
                            o46Var4 = o46Var5;
                            m46Var7 = m46Var4;
                            r21 = r18;
                            try {
                                qj8.f(o46Var4, null);
                                try {
                                    qj8.f(m46Var7, null);
                                    return new b42(file3, bArrH);
                                } catch (IOException e4) {
                                    e = e4;
                                    r23 = r21;
                                    String str7 = "Failed to download asset from URL " + ((jv2) ((sa6) r23).y);
                                    ax5Var.getClass();
                                    ax5Var.b(str7, e, ho7Var, null);
                                    throw new IOException(str7, e);
                                }
                            } catch (Throwable th8) {
                                th3 = th8;
                                r7 = r21;
                                r8 = m46Var7;
                                r24 = r7;
                                r9 = r8;
                                try {
                                    throw th3;
                                } catch (Throwable th9) {
                                    qj8.f(r9, th3);
                                    throw th9;
                                }
                            }
                        }
                        boolean z4 = f42Var.J;
                        Function2 function4 = f42Var.G;
                        rn7 rn7Var4 = f42Var.F;
                        rn7 rn7Var5 = f42Var.E;
                        i42 i42Var4 = f42Var.D;
                        File file7 = f42Var.C;
                        File file8 = f42Var.B;
                        String str8 = f42Var.A;
                        sa6 sa6Var5 = f42Var.z;
                        jSONObject2 = f42Var.y;
                        ql qlVar2 = f42Var.x;
                        tn2.C(r24);
                        i42Var2 = i42Var4;
                        str2 = str8;
                        function3 = function4;
                        r17 = r24;
                        r1 = rn7Var4;
                        r4 = sa6Var5;
                        r23 = qlVar2;
                        rn7Var3 = rn7Var5;
                        file4 = file7;
                        file3 = file8;
                        z2 = z4;
                        boolean zI = m46Var.i();
                        File file9 = file4;
                        o46 o46Var10 = m46Var.D;
                        if (!zI) {
                            IOException iOException = new IOException(o46Var10 != null ? o46Var10.G() : "Unknown error");
                            ax5Var.getClass();
                            ax5Var.b("Asset download request not successful", iOException, ho7Var, null);
                            throw new IOException("Asset download request not successful", iOException);
                        }
                        if (o46Var10 == null) {
                            throw new IOException("Asset download response from " + ((jv2) ((sa6) r4).y) + " had no body");
                        }
                        try {
                            d42 d42VarJ = J(m46Var);
                            try {
                                if (d42VarJ == null) {
                                    InputStream inputStreamE = o46Var10.e();
                                    try {
                                        bArrH = tp7.h(inputStreamE, file3, str2);
                                        inputStreamE.close();
                                        r21 = r4;
                                        m46Var7 = m46Var;
                                        o46Var4 = o46Var10;
                                    } catch (Throwable th10) {
                                        try {
                                            throw th10;
                                        } catch (Throwable th11) {
                                            qj8.f(inputStreamE, th10);
                                            throw th11;
                                        }
                                    }
                                } else {
                                    String string2 = r1 != 0 ? ((rn7) r1).a.toString() : null;
                                    if (rn7Var3 == null || r1 == 0) {
                                        str3 = "Patch application failed for asset ";
                                        i42Var3 = i42Var2;
                                        z3 = false;
                                    } else {
                                        i42Var3 = i42Var2;
                                        str3 = "Patch application failed for asset ";
                                        if (rn7Var3.a.equals(((rn7) r1).a)) {
                                            z3 = false;
                                        } else {
                                            z3 = true;
                                        }
                                    }
                                    try {
                                        if (z2 && ((ql) r23).m && z3 && str2 != null) {
                                            try {
                                                if (rn7Var3 == null || (string = rn7Var3.a.toString()) == null) {
                                                    lowerCase = null;
                                                } else {
                                                    lowerCase = string.toLowerCase(Locale.ROOT);
                                                    lowerCase.getClass();
                                                }
                                                String str9 = d42VarJ.c;
                                                if (str9 != null) {
                                                    lowerCase2 = str9.toLowerCase(Locale.ROOT);
                                                    lowerCase2.getClass();
                                                } else {
                                                    lowerCase2 = null;
                                                }
                                                if ((d42VarJ.a || d42VarJ.b == 226) && lowerCase2 != null && (lowerCase == null || lowerCase2.equals(lowerCase))) {
                                                    JSONObject jSONObject3 = jSONObject2;
                                                    i42 i42Var5 = i42Var3;
                                                    try {
                                                        z46Var = i(r23, o46Var10, file3, file9, rn7Var3, r1, str2, function3);
                                                    } catch (Throwable th12) {
                                                        z46Var = new z46(th12);
                                                    }
                                                    if (a56.a(z46Var) == null) {
                                                        r18 = r4;
                                                        m46Var4 = m46Var;
                                                        o46Var5 = o46Var10;
                                                    } else {
                                                        ax5Var.u(str3 + ((ql) r23).a + "; retrying with full asset download", ho7Var, string2, ((ql) r23).a);
                                                        f42Var.x = null;
                                                        f42Var.y = null;
                                                        f42Var.z = r4;
                                                        f42Var.A = null;
                                                        f42Var.B = file3;
                                                        f42Var.C = null;
                                                        f42Var.D = null;
                                                        f42Var.E = null;
                                                        f42Var.F = null;
                                                        f42Var.G = null;
                                                        f42Var.H = m46Var;
                                                        f42Var.I = o46Var10;
                                                        f42Var.J = z2;
                                                        f42Var.M = 4;
                                                        File file10 = file3;
                                                        Serializable serializableY = y(r23, jSONObject3, i42Var5, file10, str2, f42Var);
                                                        if (serializableY != ov0Var) {
                                                            r15 = r4;
                                                            m46Var3 = m46Var;
                                                            r16 = serializableY;
                                                            file6 = file10;
                                                            o46Var6 = o46Var10;
                                                            file3 = file6;
                                                            z46Var = (byte[]) r16;
                                                            o46Var5 = o46Var6;
                                                            m46Var4 = m46Var3;
                                                            r18 = r15;
                                                        }
                                                    }
                                                    bArrH = (byte[]) z46Var;
                                                    o46Var4 = o46Var5;
                                                    m46Var7 = m46Var4;
                                                    r21 = r18;
                                                } else {
                                                    ax5Var.u("Patch response missing required headers or had mismatched identifiers; retrying with full asset download", ho7Var, string2, ((ql) r23).a);
                                                    f42Var.x = null;
                                                    f42Var.y = null;
                                                    f42Var.z = r4;
                                                    f42Var.A = null;
                                                    f42Var.B = file3;
                                                    f42Var.C = null;
                                                    f42Var.D = null;
                                                    f42Var.E = null;
                                                    f42Var.F = null;
                                                    f42Var.G = null;
                                                    f42Var.H = m46Var;
                                                    f42Var.I = o46Var10;
                                                    f42Var.J = z2;
                                                    f42Var.M = 3;
                                                    File file11 = file3;
                                                    Serializable serializableY2 = y(r23, jSONObject2, i42Var3, file11, str2, f42Var);
                                                    if (serializableY2 != ov0Var) {
                                                        r19 = r4;
                                                        m46Var5 = m46Var;
                                                        o46Var = o46Var10;
                                                        r20 = serializableY2;
                                                        file5 = file11;
                                                        bArr = (byte[]) r20;
                                                        o46Var3 = o46Var;
                                                        m46Var6 = m46Var5;
                                                        r22 = r19;
                                                        file3 = file5;
                                                        o46Var4 = o46Var3;
                                                        m46Var7 = m46Var6;
                                                        bArrH = bArr;
                                                        r21 = r22;
                                                    }
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                r1 = o46Var10;
                                                r14 = r1;
                                                r6 = r4;
                                                r3 = m46Var;
                                                r12 = r14;
                                                th2 = th;
                                                r2 = r3;
                                                r5 = r6;
                                                r13 = r12;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th14) {
                                                    try {
                                                        qj8.f(r13, th2);
                                                        throw th14;
                                                    } catch (Throwable th15) {
                                                        th3 = th15;
                                                        r8 = r2;
                                                        r7 = r5;
                                                        r24 = r7;
                                                        r9 = r8;
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th16) {
                                                            qj8.f(r9, th3);
                                                            throw th16;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            JSONObject jSONObject4 = jSONObject2;
                                            i42 i42Var6 = i42Var3;
                                            String str10 = str2;
                                            o46 o46Var11 = o46Var10;
                                            ax5Var.u("Received patch response even though patch application is disabled; retrying with full asset download", ho7Var, string2, ((ql) r23).a);
                                            f42Var.x = null;
                                            f42Var.y = null;
                                            f42Var.z = r4;
                                            f42Var.A = null;
                                            f42Var.B = file3;
                                            f42Var.C = null;
                                            f42Var.D = null;
                                            f42Var.E = null;
                                            f42Var.F = null;
                                            f42Var.G = null;
                                            f42Var.H = m46Var;
                                            f42Var.I = o46Var11;
                                            f42Var.J = z2;
                                            f42Var.M = 2;
                                            File file12 = file3;
                                            Serializable serializableY3 = y(r23, jSONObject4, i42Var6, file12, str10, f42Var);
                                            if (serializableY3 != ov0Var) {
                                                r10 = r4;
                                                m46Var2 = m46Var;
                                                r11 = serializableY3;
                                                file5 = file12;
                                                o46Var2 = o46Var11;
                                                bArr = (byte[]) r11;
                                                o46Var3 = o46Var2;
                                                m46Var6 = m46Var2;
                                                r22 = r10;
                                                file3 = file5;
                                                o46Var4 = o46Var3;
                                                m46Var7 = m46Var6;
                                                bArrH = bArr;
                                                r21 = r22;
                                            }
                                        }
                                        return ov0Var;
                                    } catch (Throwable th17) {
                                        th = th17;
                                    }
                                }
                                try {
                                    qj8.f(o46Var4, null);
                                    try {
                                        qj8.f(m46Var7, null);
                                        return new b42(file3, bArrH);
                                    } catch (IOException e5) {
                                        e = e5;
                                        r23 = r21;
                                        String str11 = "Failed to download asset from URL " + ((jv2) ((sa6) r23).y);
                                        ax5Var.getClass();
                                        ax5Var.b(str11, e, ho7Var, null);
                                        throw new IOException(str11, e);
                                    }
                                } catch (Throwable th18) {
                                    th3 = th18;
                                    r7 = r21;
                                    r8 = m46Var7;
                                    r24 = r7;
                                    r9 = r8;
                                    try {
                                        throw th3;
                                    } catch (Throwable th19) {
                                        qj8.f(r9, th3);
                                        throw th19;
                                    }
                                }
                            } catch (Throwable th20) {
                                th2 = th20;
                                r5 = r4;
                                r2 = m46Var;
                                r13 = o46Var10;
                                try {
                                    throw th2;
                                } catch (Throwable th110) {
                                    try {
                                        qj8.f(r13, th2);
                                        throw th110;
                                    } catch (Throwable th111) {
                                        th3 = th111;
                                        r8 = r2;
                                        r7 = r5;
                                        r24 = r7;
                                        r9 = r8;
                                        try {
                                            throw th3;
                                        } catch (Throwable th112) {
                                            qj8.f(r9, th3);
                                            throw th112;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            r14 = o46Var10;
                        }
                    } catch (Throwable th22) {
                        th3 = th22;
                        r24 = r4;
                        r9 = m46Var;
                        try {
                            throw th3;
                        } catch (Throwable th113) {
                            qj8.f(r9, th3);
                            throw th113;
                        }
                    }
                    m46Var = (m46) r17;
                } catch (Throwable th23) {
                    th = th23;
                    r12 = this;
                    r3 = r23;
                    r6 = str4;
                }
            } catch (IOException e6) {
                e = e6;
                r23 = r24;
            }
        } catch (IOException e7) {
            e = e7;
        }
    }

    public Object v(sa6 sa6Var, i42 i42Var, tt0 tt0Var) {
        o46 o46Var;
        xc0 xc0Var = new xc0(1, ej2.u(tt0Var));
        xc0Var.u();
        yv4 yv4Var = (yv4) this.C;
        yv4Var.getClass();
        sa6Var.getClass();
        qv5 qv5Var = new qv5(yv4Var, sa6Var, false);
        xc0Var.w(new c1(15, qv5Var));
        try {
            m46 m46VarE = qv5Var.e();
            m46 m46VarA = null;
            if (i42Var != null && (o46Var = m46VarE.D) != null) {
                x32 x32Var = new x32(o46Var, i42Var);
                k46 k46VarP = m46VarE.p();
                k46VarP.g = x32Var;
                m46VarA = k46VarP.a();
            }
            if (m46VarA != null) {
                m46VarE = m46VarA;
            }
            xc0Var.resumeWith(m46VarE);
        } catch (Exception e) {
            xc0Var.resumeWith(new z46(e));
        }
        return xc0Var.s();
    }

    @Override // defpackage.ln3
    public void w(vi4 vi4Var, xh0 xh0Var) {
        ((HashMap) this.x).put(vi4Var, new yh3(new wh3(xh0Var)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017 */
    public Object x(JSONObject jSONObject, tt0 tt0Var) throws IOException {
        g42 g42Var;
        ax5 ax5Var = (ax5) this.A;
        if (tt0Var instanceof g42) {
            g42Var = (g42) tt0Var;
            int i = g42Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                g42Var.z = i - Integer.MIN_VALUE;
            } else {
                g42Var = new g42(this, tt0Var);
            }
        } else {
            g42Var = new g42(this, tt0Var);
        }
        Object objV = g42Var.x;
        int i2 = g42Var.z;
        ho7 ho7Var = ho7.B;
        try {
            if (i2 == 0) {
                tn2.C(objV);
                sa6 sa6VarQ = q(jSONObject, (bo7) this.z, ax5Var);
                g42Var.z = 1;
                objV = v(sa6VarQ, null, g42Var);
                Object obj = ov0.x;
                if (objV == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    a66.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tn2.C(objV);
            }
            m46 m46Var = (m46) objV;
            if (m46Var.i()) {
                return K(m46Var);
            }
            Exception iOException = new IOException(r(m46Var));
            ax5Var.getClass();
            ax5Var.b("Remote update request not successful", iOException, ho7Var, null);
            throw new IOException("Remote update request not successful", iOException);
        } catch (Exception e) {
            ax5Var.getClass();
            ax5Var.b("Failed to download remote update", e, ho7Var, null);
            throw new IOException("Failed to download remote update", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015 */
    /* JADX WARN: Type inference failed for: r7v4, types: [byte[], java.io.Serializable] */
    public Serializable y(ql qlVar, JSONObject jSONObject, i42 i42Var, File file, String str, tt0 tt0Var) throws JSONException {
        h42 h42Var;
        sa6 sa6Var;
        if (tt0Var instanceof h42) {
            h42Var = (h42) tt0Var;
            int i = h42Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                h42Var.C = i - Integer.MIN_VALUE;
            } else {
                h42Var = new h42(this, tt0Var);
            }
        } else {
            h42Var = new h42(this, tt0Var);
        }
        Object objV = h42Var.A;
        int i2 = h42Var.C;
        if (i2 == 0) {
            tn2.C(objV);
            sa6 sa6VarP = p(qlVar, jSONObject, (bo7) this.z, false);
            h42Var.x = file;
            h42Var.y = str;
            h42Var.z = sa6VarP;
            h42Var.C = 1;
            objV = v(sa6VarP, i42Var, h42Var);
            ov0 ov0Var = ov0.x;
            if (objV == ov0Var) {
                return ov0Var;
            }
            sa6Var = sa6VarP;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sa6Var = h42Var.z;
            str = h42Var.y;
            file = h42Var.x;
            tn2.C(objV);
        }
        m46 m46Var = (m46) objV;
        try {
            o46 o46Var = m46Var.D;
            if (o46Var == null) {
                throw new IOException("Fallback asset download response from " + ((jv2) sa6Var.y) + " had no body");
            }
            try {
                if (!m46Var.i()) {
                    throw new IOException(o46Var.G());
                }
                InputStream inputStreamE = o46Var.e();
                try {
                    ?? H2 = tp7.h(inputStreamE, file, str);
                    inputStreamE.close();
                    o46Var.close();
                    m46Var.close();
                    return H2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(inputStreamE, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(o46Var, th3);
                    throw th4;
                }
            }
            try {
                throw th;
            } catch (Throwable th5) {
                qj8.f(m46Var, th);
                throw th5;
            }
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                qj8.f(m46Var, th6);
                throw th7;
            }
        }
    }

    public bo0(Provider provider, Provider provider2, Provider provider3, zu4 zu4Var, Provider provider4, Provider provider5, Provider provider6) {
        this.x = provider;
        this.y = provider2;
        this.z = provider3;
        this.A = zu4Var;
        this.B = provider4;
        this.C = provider5;
        this.D = provider6;
    }

    public bo0(File file, String str, bo7 bo7Var, ax5 ax5Var, UpdatesDatabase updatesDatabase) {
        ax5Var.getClass();
        updatesDatabase.getClass();
        this.x = file;
        this.y = str;
        this.z = bo7Var;
        this.A = ax5Var;
        this.B = updatesDatabase;
        yv4 yv4VarA = zv4.b;
        if (yv4VarA == null) {
            yv4VarA = zv4.a();
            zv4.b = yv4VarA;
        }
        xv4 xv4VarA = yv4VarA.a();
        xv4VarA.k = new x90(new File(file, "okhttp"), 52428800L);
        long j = bo7Var.e;
        long jMax = Math.max(j, 10000L);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        xv4VarA.a(jMax, timeUnit);
        xv4VarA.z = rq7.b(Math.max(j, 10000L), timeUnit);
        xv4VarA.c.add(wo0.b);
        this.C = new yv4(xv4VarA);
        this.D = new y32(0);
    }

    public bo0(wi4 wi4Var, ki7 ki7Var, et7 et7Var, bo0 bo0Var, List list) {
        wi4Var.getClass();
        list.getClass();
        this.x = wi4Var;
        this.y = ki7Var;
        this.z = et7Var;
        this.A = bo0Var;
        this.B = list;
        this.C = new LinkedHashMap();
        nd4.a.getClass();
        this.D = md4.a();
    }

    public bo0(List list) {
        y05 y05Var = new y05((byte[]) list.get(0));
        int iH = y05Var.H();
        int iH2 = y05Var.H();
        Paint paint = new Paint();
        this.x = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.y = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.z = new Canvas();
        this.A = new do1(719, 575, 0, 719, 0, 575);
        this.B = new co1(0, new int[]{0, -1, -16777216, -8421505}, z(), B());
        this.C = new io1(iH, iH2);
    }

    public bo0(sa6 sa6Var, if4 if4Var, uh0 uh0Var, List list, dt6 dt6Var) {
        this.z = sa6Var;
        this.A = if4Var;
        this.B = uh0Var;
        this.C = list;
        this.D = dt6Var;
        this.y = sa6Var;
        this.x = new HashMap();
    }

    public bo0(Context context, hp0 hp0Var, fk6 fk6Var, sb5 sb5Var, WorkDatabase workDatabase, y58 y58Var, ArrayList arrayList) {
        new dz6(4);
        this.x = context.getApplicationContext();
        this.z = fk6Var;
        this.y = sb5Var;
        this.A = hp0Var;
        this.B = workDatabase;
        this.C = y58Var;
        this.D = arrayList;
    }
}
