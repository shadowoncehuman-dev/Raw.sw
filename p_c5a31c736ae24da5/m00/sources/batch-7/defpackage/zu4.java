package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.facebook.react.bridge.ReactApplicationContext;
import com.testranker.android.R;
import expo.modules.interfaces.constants.ConstantsInterface;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zu4 implements jb0, il2, n12, il8, ah8 {
    public Object A;
    public final /* synthetic */ int x;
    public Object y;
    public Object z;

    /* JADX WARN: Code duplicated, block: B:46:0x008b */
    public zu4(ReactApplicationContext reactApplicationContext, ConstantsInterface constantsInterface, sk6 sk6Var) {
        ge3 ge3Var;
        String strA;
        Object obj;
        Object z46Var;
        this.x = 1;
        this.y = reactApplicationContext;
        this.z = sk6Var;
        String strA2 = null;
        Map constants = constantsInterface != null ? constantsInterface.getConstants() : null;
        if (constants == null || (obj = constants.get("manifest")) == null) {
            Log.d("EasObserve", "Manifest is null in ConstantsInterface");
        } else {
            String str = obj instanceof String ? (String) obj : null;
            if (str == null) {
                Log.d("EasObserve", "Manifest value is not a String");
            } else {
                try {
                    rc3 rc3Var = sc3.d;
                    rc3Var.getClass();
                    md3 md3Var = (md3) rc3Var.b(qd3.a, str);
                    z46Var = md3Var instanceof ge3 ? (ge3) md3Var : null;
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                Throwable thA = a56.a(z46Var);
                if (thA != null) {
                    Log.d("EasObserve", "Failed to parse manifest", thA);
                }
                ge3Var = (ge3) (z46Var instanceof z46 ? null : z46Var);
                ge3Var = ge3Var == null ? null : ge3Var;
            }
        }
        if ((ge3Var != null ? new tz1(ge3Var) : null) == null) {
            a66.m("Manifest is required to initialize ObservabilityManager.");
            throw null;
        }
        md3 md3VarA = tz1.a(ge3Var, "extra.eas.projectId");
        if (md3VarA != null) {
            me3 me3VarE = od3.e(md3VarA);
            if (me3VarE instanceof ce3) {
                strA = null;
            } else {
                strA = me3VarE.a();
            }
        } else {
            strA = null;
        }
        if (strA == null) {
            a66.m("Project ID is required to send observability metrics. Make sure you have configured it correctly in app.json.");
            throw null;
        }
        md3 md3VarA2 = tz1.a(ge3Var, "extra.eas.observe.endpointUrl");
        if (md3VarA2 != null) {
            me3 me3VarE2 = od3.e(md3VarA2);
            if (!(me3VarE2 instanceof ce3)) {
                strA2 = me3VarE2.a();
            }
        }
        this.A = new fy((ReactApplicationContext) this.y, (sk6) this.z, strA, strA2 == null ? "https://o.expo.dev/" : strA2);
    }

    public static zu4 k(int i, int i2, Context context, AttributeSet attributeSet, int[] iArr) {
        return new zu4(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a */
    /* JADX WARN: Code duplicated, block: B:11:0x0033 */
    /* JADX WARN: Code duplicated, block: B:13:0x006a */
    /* JADX WARN: Code duplicated, block: B:14:0x006d */
    public void a(int i, Throwable th, byte[] bArr) {
        ml8 ml8Var;
        fl8 fl8Var = (fl8) this.y;
        fl8Var.f1();
        go8 go8Var = (go8) this.A;
        if (i == 200 || i == 204) {
            if (th == null) {
                yg8 yg8Var = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var);
                yg8Var.L.c(Long.valueOf(go8Var.x), "[sgtm] Upload succeeded for row_id");
                ml8Var = ml8.z;
            } else {
                yg8 yg8Var2 = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var2);
                yg8Var2.G.e(Long.valueOf(go8Var.x), Integer.valueOf(i), th, "[sgtm] Upload failed for row_id. response, exception");
                if (Arrays.asList(((String) xf8.u.a(null)).split(",")).contains(String.valueOf(i))) {
                    ml8Var = ml8.B;
                } else {
                    ml8Var = ml8.A;
                }
            }
        } else if (i == 304) {
            i = 304;
            if (th == null) {
                yg8 yg8Var3 = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var3);
                yg8Var3.L.c(Long.valueOf(go8Var.x), "[sgtm] Upload succeeded for row_id");
                ml8Var = ml8.z;
            } else {
                yg8 yg8Var4 = ((ni8) ((ko8) fl8Var).y).C;
                ni8.g(yg8Var4);
                yg8Var4.G.e(Long.valueOf(go8Var.x), Integer.valueOf(i), th, "[sgtm] Upload failed for row_id. response, exception");
                if (Arrays.asList(((String) xf8.u.a(null)).split(",")).contains(String.valueOf(i))) {
                    ml8Var = ml8.B;
                } else {
                    ml8Var = ml8.A;
                }
            }
        } else {
            yg8 yg8Var5 = ((ni8) ((ko8) fl8Var).y).C;
            ni8.g(yg8Var5);
            yg8Var5.G.e(Long.valueOf(go8Var.x), Integer.valueOf(i), th, "[sgtm] Upload failed for row_id. response, exception");
            if (Arrays.asList(((String) xf8.u.a(null)).split(",")).contains(String.valueOf(i))) {
                ml8Var = ml8.B;
            } else {
                ml8Var = ml8.A;
            }
        }
        AtomicReference atomicReference = (AtomicReference) this.z;
        bn8 bn8VarJ = ((ni8) ((ko8) fl8Var).y).j();
        long j = go8Var.x;
        bb8 bb8Var = new bb8(j, go8Var.C, ml8Var.x);
        bn8VarJ.f1();
        bn8VarJ.h1();
        bn8VarJ.u1(new cr0(bn8VarJ, bn8VarJ.w1(true), bb8Var, 20));
        yg8 yg8Var6 = ((ni8) ((ko8) fl8Var).y).C;
        ni8.g(yg8Var6);
        yg8Var6.L.d(Long.valueOf(j), ml8Var, "[sgtm] Updated status for row_id");
        synchronized (atomicReference) {
            atomicReference.set(ml8Var);
            atomicReference.notifyAll();
        }
    }

    public String b(long j, String str, long j2, int i) {
        ArrayList arrayList = (ArrayList) this.A;
        ArrayList arrayList2 = (ArrayList) this.z;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.y;
            if (i2 >= size) {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
            sb.append((String) arrayList3.get(i2));
            if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                sb.append(str);
            } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
            } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
            }
            i2++;
        }
    }

    public void c(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.y;
        tg5 tg5Var = new tg5(byteArrayOutputStream, map, (HashMap) this.z, (tu4) this.A);
        tu4 tu4Var = (tu4) map.get(obj.getClass());
        if (tu4Var != null) {
            tu4Var.a(obj, tg5Var);
            return;
        }
        throw new zr1("No encoder for " + obj.getClass());
    }

    public /* bridge */ /* synthetic */ Object clone() {
        switch (this.x) {
            case 13:
                zu4 zu4Var = new zu4(((na8) this.y).a());
                Iterator it = ((ArrayList) this.A).iterator();
                while (it.hasNext()) {
                    ((ArrayList) zu4Var.A).add(((na8) it.next()).a());
                }
                return zu4Var;
            default:
                return super.clone();
        }
    }

    public ColorStateList d(int i) {
        int resourceId;
        ColorStateList colorStateListY;
        TypedArray typedArray = (TypedArray) this.z;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListY = lq7.y((Context) this.y, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListY;
    }

    public Drawable e(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.z;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : l70.o((Context) this.y, resourceId);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c */
    /* JADX WARN: Code duplicated, block: B:15:0x0052 */
    /* JADX WARN: Code duplicated, block: B:17:0x005d */
    /* JADX WARN: Code duplicated, block: B:18:0x0061 */
    /* JADX WARN: Code duplicated, block: B:19:0x0065 */
    /* JADX WARN: Code duplicated, block: B:21:0x0088 */
    public void f(String str, int i, Throwable th, byte[] bArr, Map map) {
        dh8 dh8Var;
        ec8 ec8Var;
        String strSubstring;
        Object obj;
        long j = ((ip8) this.z).a;
        fp8 fp8Var = (fp8) this.A;
        String str2 = (String) this.y;
        fp8Var.z().f1();
        fp8Var.k0();
        try {
            if (bArr == null) {
                bArr = new byte[0];
            }
            if (i == 200) {
                if (th == null) {
                    ec8 ec8Var2 = fp8Var.z;
                    fp8.R(ec8Var2);
                    ec8Var2.n1(Long.valueOf(j));
                    fp8Var.q().L.d(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                    dh8Var = fp8Var.y;
                    fp8.R(dh8Var);
                    if (dh8Var.A1()) {
                        ec8Var = fp8Var.z;
                        fp8.R(ec8Var);
                        if (ec8Var.m1(str2)) {
                            fp8Var.o(str2);
                        } else {
                            fp8Var.K();
                        }
                    } else {
                        fp8Var.K();
                    }
                } else {
                    String str3 = new String(bArr, StandardCharsets.UTF_8);
                    strSubstring = str3.substring(0, Math.min(32, str3.length()));
                    a20 a20Var = fp8Var.q().I;
                    Integer numValueOf = Integer.valueOf(i);
                    obj = th;
                    if (th == null) {
                        obj = strSubstring;
                    }
                    a20Var.e(str2, numValueOf, obj, "Network upload failed. Will retry later. appId, status, error");
                    ec8 ec8Var3 = fp8Var.z;
                    fp8.R(ec8Var3);
                    ec8Var3.s1(Long.valueOf(j));
                    fp8Var.K();
                }
            } else if (i == 204) {
                i = 204;
                if (th == null) {
                    ec8 ec8Var4 = fp8Var.z;
                    fp8.R(ec8Var4);
                    ec8Var4.n1(Long.valueOf(j));
                    fp8Var.q().L.d(str2, Integer.valueOf(i), "Successfully uploaded batch from upload queue. appId, status");
                    dh8Var = fp8Var.y;
                    fp8.R(dh8Var);
                    if (dh8Var.A1()) {
                        ec8Var = fp8Var.z;
                        fp8.R(ec8Var);
                        if (ec8Var.m1(str2)) {
                            fp8Var.o(str2);
                        } else {
                            fp8Var.K();
                        }
                    } else {
                        fp8Var.K();
                    }
                } else {
                    String str4 = new String(bArr, StandardCharsets.UTF_8);
                    strSubstring = str4.substring(0, Math.min(32, str4.length()));
                    a20 a20Var2 = fp8Var.q().I;
                    Integer numValueOf2 = Integer.valueOf(i);
                    obj = th;
                    if (th == null) {
                        obj = strSubstring;
                    }
                    a20Var2.e(str2, numValueOf2, obj, "Network upload failed. Will retry later. appId, status, error");
                    ec8 ec8Var5 = fp8Var.z;
                    fp8.R(ec8Var5);
                    ec8Var5.s1(Long.valueOf(j));
                    fp8Var.K();
                }
            } else {
                String str5 = new String(bArr, StandardCharsets.UTF_8);
                strSubstring = str5.substring(0, Math.min(32, str5.length()));
                a20 a20Var3 = fp8Var.q().I;
                Integer numValueOf3 = Integer.valueOf(i);
                obj = th;
                if (th == null) {
                    obj = strSubstring;
                }
                a20Var3.e(str2, numValueOf3, obj, "Network upload failed. Will retry later. appId, status, error");
                ec8 ec8Var6 = fp8Var.z;
                fp8.R(ec8Var6);
                ec8Var6.s1(Long.valueOf(j));
                fp8Var.K();
            }
        } finally {
            fp8Var.R = false;
            fp8Var.M();
        }
    }

    public void g(Throwable th) {
        ((View) this.y).setVisibility(8);
    }

    public Object get() {
        switch (this.x) {
            case 6:
                return new n21((Context) ((Provider) this.y).get(), (b86) ((Provider) this.z).get(), (lu) ((xe4) this.A).get());
            default:
                return new pf7(new ck4(11), new ck4(10), (sa1) ((nc1) this.y).get(), (yh) ((bo0) this.z).get(), (fk6) ((r57) this.A).get());
        }
    }

    public Drawable h(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.z).hasValue(i) || (resourceId = ((TypedArray) this.z).getResourceId(i, 0)) == 0) {
            return null;
        }
        tf tfVarA = tf.a();
        Context context = (Context) this.y;
        synchronized (tfVarA) {
            drawableE = tfVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface i(int i, int i2, sg sgVar) {
        int resourceId = ((TypedArray) this.z).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.A) == null) {
            this.A = new TypedValue();
        }
        Context context = (Context) this.y;
        TypedValue typedValue = (TypedValue) this.A;
        ThreadLocal threadLocal = i46.a;
        if (context.isRestricted()) {
            return null;
        }
        return i46.a(context, resourceId, typedValue, i2, sgVar, true, false);
    }

    public EditText j() {
        View viewFindViewById = ((gz0) this.y).findViewById(R.id.search_src_text);
        if (viewFindViewById instanceof EditText) {
            return (EditText) viewFindViewById;
        }
        return null;
    }

    public void l() {
        ((TypedArray) this.z).recycle();
    }

    public boolean m(rn7 rn7Var, rn7 rn7Var2, JSONObject jSONObject) {
        bo7 bo7Var = (bo7) ((z98) this.z).y;
        Map map = bo7Var.i;
        Uri uri = bo7Var.b;
        if (rn7Var == null || !vv.y(rn7Var, jSONObject)) {
            return false;
        }
        if (rn7Var2 == null || !vv.y(rn7Var2, jSONObject)) {
            return true;
        }
        Uri uri2 = rn7Var.f;
        if (uri2 != null && !uri2.equals(uri)) {
            return false;
        }
        Map map2 = rn7Var.g;
        if (map2 != null && !map2.equals(map)) {
            return false;
        }
        Uri uri3 = rn7Var2.f;
        if (uri3 != null && !uri3.equals(uri)) {
            return true;
        }
        Map map3 = rn7Var2.g;
        if (map3 == null || map3.equals(map)) {
            return rn7Var.b.after(rn7Var2.b);
        }
        return true;
    }

    public boolean n(qn7 qn7Var, rn7 rn7Var, rn7 rn7Var2, JSONObject jSONObject) {
        qn7Var.getClass();
        rn7Var.getClass();
        if (!vv.y(rn7Var, jSONObject)) {
            return false;
        }
        if (rn7Var2 != null && vv.y(rn7Var2, jSONObject)) {
            return qn7Var.z.after(rn7Var2.b);
        }
        return true;
    }

    public void onFailure(ya0 ya0Var, IOException iOException) {
        dw4.d0((dw4) this.z, ya0Var, iOException, (s58) this.A);
    }

    public void onResponse(ya0 ya0Var, m46 m46Var) throws IOException {
        s58 s58Var = (s58) this.A;
        cw4 cw4Var = (cw4) this.y;
        cw4Var.g = SystemClock.elapsedRealtime();
        o46 o46Var = m46Var.D;
        dw4 dw4Var = (dw4) this.z;
        try {
            if (o46Var == null) {
                dw4.d0(dw4Var, ya0Var, new IOException("Response body null: " + m46Var, new ew4()), s58Var);
                return;
            }
            try {
                if (m46Var.i()) {
                    z47 z47Var = z80.c;
                    String strA = m46Var.C.a("Content-Range");
                    if (strA == null) {
                        strA = null;
                    }
                    z80 z80VarT = to4.t(strA);
                    if (z80VarT != null && (z80VarT.a != 0 || z80VarT.b != Integer.MAX_VALUE)) {
                        ((b32) cw4Var).e = z80VarT;
                        ((b32) cw4Var).d = 8;
                    }
                    s58Var.q(o46Var.e(), o46Var.q() < 0 ? 0 : (int) o46Var.q());
                } else {
                    dw4.d0(dw4Var, ya0Var, new IOException("Unexpected HTTP code " + m46Var, new ew4()), s58Var);
                }
            } catch (Exception e) {
                dw4.d0(dw4Var, ya0Var, e, s58Var);
            }
            o46Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                qj8.f(o46Var, th);
                throw th2;
            }
        }
    }

    public void onSuccess(Object obj) {
        View view = (View) obj;
        ViewGroup viewGroup = (ViewGroup) this.z;
        View view2 = (View) this.y;
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            a66.m("The media route button placeholder missing layout params.");
            return;
        }
        view.setId(R.id.exo_media_route_button_placeholder);
        view.setLayoutParams(layoutParams);
        int iIndexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeView(view2);
        viewGroup.addView(view, iIndexOfChild);
        view.setVisibility(0);
        ((e65) this.A).x.h(view, true);
    }

    public /* synthetic */ zu4(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.x = i;
        this.A = obj;
        this.y = obj2;
        this.z = obj3;
    }

    public /* synthetic */ zu4(Object obj, Object obj2, Object obj3, int i) {
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }

    public zu4(byte[] bArr, String str, String str2) {
        this.x = 14;
        this.z = bArr;
        this.y = str;
        this.A = str2;
    }

    public zu4() {
        this.x = 13;
        this.y = new na8("", 0L, null);
        this.z = new na8("", 0L, null);
        this.A = new ArrayList();
    }

    public zu4(na8 na8Var) {
        this.x = 13;
        this.y = na8Var;
        this.z = na8Var.a();
        this.A = new ArrayList();
    }

    public /* synthetic */ zu4(int i) {
        this.x = i;
    }

    public zu4(rf1 rf1Var, pm4 pm4Var) {
        this.x = 3;
        this.y = rf1Var;
        this.z = pm4Var;
        this.A = new ConcurrentHashMap();
    }

    public zu4(Context context, TypedArray typedArray) {
        this.x = 9;
        this.y = context;
        this.z = typedArray;
    }

    public zu4(l63 l63Var, List[] listArr, Method method) {
        this.x = 12;
        l63Var.getClass();
        this.y = l63Var;
        this.z = listArr;
        this.A = method;
    }
}
