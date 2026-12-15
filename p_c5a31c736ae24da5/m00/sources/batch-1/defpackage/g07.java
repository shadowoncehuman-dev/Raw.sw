package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.imageutils.TiffUtil;
import com.google.android.material.appbar.MaterialToolbar;
import com.testranker.android.R;
import expo.modules.crypto.aes.objects.SealedData;
import expo.modules.crypto.aes.records.SealedDataConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class g07 {
    public static boolean a;
    public static final String[] b = {"standard", "accelerate", "decelerate", "linear"};
    public static final wr6 c = new wr6(1);
    public static final sr6 d = new sr6();

    public static final t96 A(t96 t96Var, int i) {
        if (t96Var instanceof o86) {
            return new n86(i);
        }
        if ((t96Var instanceof n86) && t96Var != n86.z) {
            ((n86) t96Var).x = i;
        }
        return t96Var;
    }

    public static final void B(k96 k96Var, int i) {
        if (k96Var == null) {
            return;
        }
        A(k96Var.H, i);
        k96Var.y = A(k96Var.y, i);
        k96Var.A = A(k96Var.A, i);
        k96Var.S = A(k96Var.S, i);
        k96Var.W = A(k96Var.W, i);
        k96Var.Y = A(k96Var.Y, i);
    }

    public static void C(int i, View view, boolean z) {
        view.getClass();
        if (nw7.f(view) != null) {
            return;
        }
        if (view.getTag(R.id.accessibility_role) == null && view.getTag(R.id.accessibility_state) == null && view.getTag(R.id.accessibility_actions) == null && view.getTag(R.id.react_test_id) == null && view.getTag(R.id.accessibility_collection_item) == null && view.getTag(R.id.accessibility_links) == null && view.getTag(R.id.role) == null) {
            return;
        }
        nw7.p(view, new ku5(i, view, z));
    }

    public static final Object D(tt0 tt0Var) {
        Object obj;
        fv0 context = tt0Var.getContext();
        qx4.l(context);
        rt0 rt0VarU = ej2.u(tt0Var);
        tj1 tj1Var = rt0VarU instanceof tj1 ? (tj1) rt0VarU : null;
        ov0 ov0Var = ov0.x;
        if (tj1Var == null) {
            obj = Unit.INSTANCE;
        } else {
            hv0 hv0Var = tj1Var.A;
            if (qs5.L(hv0Var, context)) {
                tj1Var.C = Unit.INSTANCE;
                ((vj1) tj1Var).z = 1;
                hv0Var.dispatchYield(context, tj1Var);
            } else {
                f78 f78Var = new f78(f78.y);
                fv0 fv0VarPlus = context.plus(f78Var);
                Unit unit = Unit.INSTANCE;
                tj1Var.C = unit;
                ((vj1) tj1Var).z = 1;
                hv0Var.dispatchYield(fv0VarPlus, tj1Var);
                if (f78Var.x) {
                    yu1 yu1VarA = ea7.a();
                    dk dkVar = yu1VarA.z;
                    if (!(dkVar != null ? dkVar.isEmpty() : true)) {
                        if (yu1VarA.x >= 4294967296L) {
                            tj1Var.C = unit;
                            ((vj1) tj1Var).z = 1;
                            yu1VarA.q0(tj1Var);
                        } else {
                            yu1VarA.u0(true);
                            try {
                                tj1Var.run();
                                do {
                                } while (yu1VarA.D0());
                            } catch (Throwable th) {
                                try {
                                    tj1Var.g(th);
                                } catch (Throwable th2) {
                                    yu1VarA.o0(true);
                                    throw th2;
                                }
                            }
                            yu1VarA.o0(true);
                        }
                    }
                    obj = Unit.INSTANCE;
                }
            }
            obj = ov0Var;
        }
        return obj == ov0Var ? obj : Unit.INSTANCE;
    }

    public static yd3 a(Function1 function1) {
        rc3 rc3Var = sc3.d;
        rc3Var.getClass();
        zc3 zc3Var = new zc3();
        bd3 bd3Var = ((sc3) rc3Var).a;
        zc3Var.a = bd3Var.c;
        zc3Var.b = bd3Var.a;
        zc3Var.c = bd3Var.b;
        String str = bd3Var.d;
        zc3Var.d = str;
        zc3Var.e = bd3Var.e;
        zc3Var.f = bd3Var.g;
        zc3Var.g = bd3Var.f;
        zc3Var.h = ((sc3) rc3Var).b;
        function1.invoke(zc3Var);
        if (zc3Var.c) {
            if (!t73.d(str, "    ")) {
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        p70.q("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str));
                        return null;
                    }
                }
            }
        } else if (!t73.d(str, "    ")) {
            p70.s("Indent should not be specified when default printing mode is used");
            return null;
        }
        bd3 bd3Var2 = new bd3(zc3Var.b, zc3Var.c, zc3Var.a, zc3Var.d, zc3Var.e, zc3Var.g, zc3Var.f);
        yk4 yk4Var = zc3Var.h;
        yk4Var.getClass();
        return new yd3(bd3Var2, yk4Var);
    }

    public static void b(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(s96 s96Var, int i, boolean z) {
        if (s96Var instanceof z86) {
            return;
        }
        if (s96Var instanceof q96) {
            z = z || q((q96) s96Var);
            q96 q96Var = (q96) s96Var;
            B(q96Var.e, i);
            B(q96Var.f, i);
            if (!z) {
                k96 k96Var = q96Var.f;
                if (k96Var == null) {
                    k96Var = new k96();
                    q96Var.f = k96Var;
                }
                n86 n86Var = new n86(i);
                if ((q96Var instanceof c96) || (q96Var instanceof l86) || (q96Var instanceof q86) || (q96Var instanceof h96) || (q96Var instanceof i96) || (q96Var instanceof x86) || (q96Var instanceof g96) || (q96Var instanceof f96)) {
                    k96Var.y = n86Var;
                    k96Var.x = 1L;
                } else if (q96Var instanceof ea6) {
                    k96Var.H = n86Var;
                    k96Var.x = 4096L;
                }
            }
        }
        if (s96Var instanceof o96) {
            for (s96 s96Var2 : ((o96) s96Var).a()) {
                s96Var2.getClass();
                c(s96Var2, i, z);
            }
        }
    }

    public static void d(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            du3.c(i3, dr0.n(i, "startIndex: ", i2, ", endIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            p70.s(bv0.f("startIndex: ", i, i2, " > endIndex: "));
        }
    }

    public static void e(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            du3.c(i3, dr0.n(i, "fromIndex: ", i2, ", toIndex: ", ", size: "));
        } else {
            if (i <= i2) {
                return;
            }
            p70.s(bv0.f("fromIndex: ", i, i2, " > toIndex: "));
        }
    }

    public static long[] f(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i = (int) length;
        t78.c(length, "the total number of elements (%s) in the arrays must fit in an int", length == ((long) i));
        long[] jArr3 = new long[i];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    public static yh4 g(String str, String str2, k26 k26Var) {
        str.getClass();
        k26Var.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("form-data; name=");
        t94 t94Var = zh4.e;
        pb6.g(sb, str);
        if (str2 != null) {
            sb.append("; filename=");
            pb6.g(sb, str2);
        }
        String string = sb.toString();
        rr5 rr5Var = new rr5(18);
        rr5Var.J("Content-Disposition", string);
        fr2 fr2VarK = rr5Var.K();
        if (fr2VarK.a("Content-Type") != null) {
            p70.s("Unexpected header: Content-Type");
            return null;
        }
        if (fr2VarK.a("Content-Length") == null) {
            return new yh4(fr2VarK, k26Var);
        }
        p70.s("Unexpected header: Content-Length");
        return null;
    }

    public static fw h(gs7 gs7Var) {
        long jI = 0;
        long jI2 = 0;
        String strF = "";
        String strF2 = strF;
        String strF3 = strF2;
        while (true) {
            int iG = gs7Var.g();
            if (iG == 0) {
                return new fw(jI, jI2, strF, strF2, strF3);
            }
            int i = iG >>> 3;
            int i2 = iG & 7;
            switch (i) {
                case 1:
                    gs7.b(i, 0, i2);
                    jI = gs7Var.i();
                    break;
                case 2:
                    gs7.b(i, 0, i2);
                    jI2 = gs7Var.i();
                    break;
                case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                    gs7.b(i, 0, i2);
                    gs7Var.i();
                    break;
                case 4:
                    gs7.b(i, 2, i2);
                    strF = gs7Var.f();
                    break;
                case 5:
                    gs7.b(i, 0, i2);
                    gs7Var.i();
                    break;
                case 6:
                    gs7.b(i, 2, i2);
                    strF2 = gs7Var.f();
                    break;
                case 7:
                    gs7.b(i, 0, i2);
                    gs7Var.i();
                    break;
                case 8:
                    gs7.b(i, 2, i2);
                    strF3 = gs7Var.f();
                    break;
                default:
                    gs7Var.j(i2);
                    break;
            }
        }
    }

    public static ra4 i(gs7 gs7Var) {
        while (true) {
            int iG = gs7Var.g();
            if (iG == 0) {
                return new ra4(0);
            }
            int i = iG >>> 3;
            int i2 = iG & 7;
            if (i == 1) {
                gs7.b(i, 2, i2);
                gs7Var.f();
            } else if (i == 2) {
                gs7.b(i, 2, i2);
                gs7Var.f();
            } else if (i == 3) {
                gs7.b(i, 0, i2);
                gs7Var.i();
            } else if (i == 4) {
                gs7.b(i, 2, i2);
                gs7Var.d();
            } else if (i != 6) {
                gs7Var.j(i2);
            } else {
                gs7.b(i, 2, i2);
                gs7 gs7VarE = gs7Var.e();
                while (true) {
                    int iG2 = gs7VarE.g();
                    if (iG2 != 0) {
                        int i3 = iG2 >>> 3;
                        int i4 = iG2 & 7;
                        if (i3 != 1) {
                            gs7VarE.j(i4);
                        } else {
                            gs7.b(i3, 2, i4);
                            gs7VarE.d();
                        }
                    }
                }
            }
        }
    }

    public static void j(gs7 gs7Var, HashMap map) {
        int i;
        int i2;
        gs7 gs7Var2;
        int i3 = 0;
        bc7 bc7Var = null;
        int i4 = 0;
        while (true) {
            int iG = gs7Var.g();
            if (iG == 0) {
                if (bc7Var != null) {
                    map.put(Integer.valueOf(i4), bc7Var);
                    return;
                }
                return;
            }
            int i5 = iG >>> 3;
            int i6 = iG & 7;
            int i7 = 1;
            if (i5 == 1) {
                i = i3;
                gs7.b(i5, i, i6);
                i4 = (int) gs7Var.i();
            } else if (i5 != 2) {
                gs7Var.j(i6);
                i = i3;
            } else {
                gs7.b(i5, 2, i6);
                gs7 gs7VarE = gs7Var.e();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i8 = i3;
                String strF = "";
                while (true) {
                    int iG2 = gs7VarE.g();
                    if (iG2 != 0) {
                        int i9 = iG2 >>> 3;
                        int i10 = iG2 & 7;
                        switch (i9) {
                            case 1:
                                i2 = i3;
                                gs7Var2 = gs7VarE;
                                gs7.b(i9, i2, i10);
                                i8 = (int) gs7Var2.i();
                                break;
                            case 2:
                                gs7Var2 = gs7VarE;
                                gs7.b(i9, 2, i10);
                                strF = gs7Var2.f();
                                i2 = 0;
                                break;
                            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                                gs7.b(i9, 2, i10);
                                gs7 gs7VarE2 = gs7VarE.e();
                                String strF2 = "";
                                long jI = 0;
                                while (true) {
                                    int iG3 = gs7VarE2.g();
                                    if (iG3 == 0) {
                                        gs7Var2 = gs7VarE;
                                        arrayList.add(new yz5(strF2, jI));
                                        i2 = 0;
                                    } else {
                                        int i11 = iG3 >>> 3;
                                        gs7 gs7Var3 = gs7VarE;
                                        int i12 = iG3 & 7;
                                        if (i11 == i7) {
                                            gs7.b(i11, 2, i12);
                                            strF2 = gs7VarE2.f();
                                        } else if (i11 != 2) {
                                            gs7VarE2.j(i12);
                                        } else {
                                            gs7.b(i11, 0, i12);
                                            jI = gs7VarE2.i();
                                        }
                                        gs7VarE = gs7Var3;
                                        i7 = 1;
                                    }
                                    break;
                                }
                                break;
                            case 4:
                                gs7.b(i9, 2, i10);
                                arrayList4.add(h(gs7VarE.e()));
                                gs7Var2 = gs7VarE;
                                i2 = 0;
                                break;
                            case 5:
                                gs7.b(i9, 2, i10);
                                arrayList5.add(i(gs7VarE.e()));
                                gs7Var2 = gs7VarE;
                                i2 = 0;
                                break;
                            case 6:
                                gs7.b(i9, i3, i10);
                                gs7VarE.i();
                                i2 = i3;
                                gs7Var2 = gs7VarE;
                                break;
                            case 7:
                                gs7.b(i9, 2, i10);
                                arrayList2.add(gs7VarE.f());
                                gs7Var2 = gs7VarE;
                                i2 = 0;
                                break;
                            case 8:
                                gs7.b(i9, i3, i10);
                                gs7VarE.i();
                                i2 = i3;
                                gs7Var2 = gs7VarE;
                                break;
                            case 9:
                                gs7.b(i9, 2, i10);
                                arrayList3.add(gs7VarE.f());
                                gs7Var2 = gs7VarE;
                                i2 = 0;
                                break;
                            default:
                                gs7VarE.j(i10);
                                gs7Var2 = gs7VarE;
                                i2 = 0;
                                break;
                        }
                        i3 = i2;
                        gs7VarE = gs7Var2;
                        i7 = 1;
                    } else {
                        i = i3;
                        bc7Var = new bc7(i8, strF, arrayList, arrayList2, arrayList3, arrayList4, arrayList5);
                    }
                }
            }
            i3 = i;
        }
    }

    public static final void k(w76 w76Var) {
        w76Var.getClass();
        ms3 ms3VarB = hl0.B();
        j86 j86VarB0 = w76Var.B0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (j86VarB0.v0()) {
            try {
                ms3VarB.add(j86VarB0.d0(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    j93.e(j86VarB0, th);
                    throw th2;
                }
            }
        }
        j93.e(j86VarB0, null);
        ListIterator listIterator = hl0.i(ms3VarB).listIterator(0);
        while (true) {
            ks3 ks3Var = (ks3) listIterator;
            if (!ks3Var.hasNext()) {
                return;
            }
            String str = (String) ks3Var.next();
            if (u17.h0(str, "room_fts_content_sync_", false)) {
                v05.K(w76Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final SealedData l(Cipher cipher, ByteBuffer byteBuffer) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        int iRemaining = byteBuffer.remaining();
        int outputSize = cipher.getOutputSize(iRemaining) - iRemaining;
        byte[] iv = cipher.getIV();
        iv.getClass();
        SealedDataConfig sealedDataConfig = new SealedDataConfig(iv.length, outputSize);
        byte[] bArr = new byte[iv.length + iRemaining + outputSize];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.getClass();
        byteBufferWrap.put(iv);
        SealedData sealedData = new SealedData(sealedDataConfig, bArr);
        cipher.doFinal(byteBuffer, sealedData.D0());
        return sealedData;
    }

    public static final synchronized void m() {
        if (!a) {
            ak4.t("static-webp");
            a = true;
        }
    }

    public static final boolean n(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) && Float.isNaN(f2);
        }
        return Math.abs(f2 - f) < 1.0E-5f;
    }

    public static final fv0 o(e66 e66Var, boolean z, tt0 tt0Var) {
        ae7 ae7Var = (ae7) tt0Var.getContext().get(ae7.y);
        fv0 fv0Var = ae7Var != null ? ae7Var.x : null;
        if (!e66Var.p()) {
            nt0 nt0Var = e66Var.a;
            if (nt0Var == null) {
                t73.J("coroutineScope");
                throw null;
            }
            fv0 fv0Var2 = nt0Var.x;
            if (fv0Var == null) {
                fv0Var = ar1.x;
            }
            return fv0Var2.plus(fv0Var);
        }
        if (fv0Var != null) {
            nt0 nt0Var2 = e66Var.a;
            if (nt0Var2 != null) {
                return nt0Var2.x.plus(fv0Var);
            }
            t73.J("coroutineScope");
            throw null;
        }
        if (z) {
            fv0 fv0Var3 = e66Var.b;
            if (fv0Var3 != null) {
                return fv0Var3;
            }
            t73.J("transactionContext");
            throw null;
        }
        nt0 nt0Var3 = e66Var.a;
        if (nt0Var3 != null) {
            return nt0Var3.x;
        }
        t73.J("coroutineScope");
        throw null;
    }

    public static final BitmapDrawable p(MaterialToolbar materialToolbar, Drawable drawable) {
        int i;
        drawable.getClass();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 24.0f, materialToolbar.getResources().getDisplayMetrics());
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            i = iApplyDimension;
        } else {
            i = (int) (iApplyDimension * (intrinsicWidth / intrinsicHeight));
        }
        Bitmap bitmapL = t73.L(drawable, i, iApplyDimension, 4);
        bitmapL.setDensity(materialToolbar.getResources().getDisplayMetrics().densityDpi);
        Resources resources = materialToolbar.getResources();
        resources.getClass();
        return new BitmapDrawable(resources, bitmapL);
    }

    public static final boolean q(q96 q96Var) {
        t96 t96Var;
        q96Var.getClass();
        k96 k96Var = q96Var.f;
        if (k96Var == null && q96Var.e == null) {
            return false;
        }
        if (k96Var != null && (k96Var.H != null || k96Var.y != null || (t96Var = k96Var.A) != null || t96Var != null || k96Var.S != null || k96Var.W != null)) {
            return true;
        }
        k96 k96Var2 = q96Var.e;
        if (k96Var2 == null) {
            return false;
        }
        return (k96Var2.H == null && k96Var2.y == null && k96Var2.A == null && k96Var2.Y == null && k96Var2.S == null && k96Var2.W == null) ? false : true;
    }

    public static int r(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static co7 s(Context context) throws JSONException {
        String string;
        JSONObject jSONObject;
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("dev.expo.updates.prefs", 0);
        LinkedHashMap linkedHashMap = null;
        String string2 = sharedPreferences != null ? sharedPreferences.getString("updatesConfigOverride", null) : null;
        if (string2 != null) {
            JSONObject jSONObject2 = new JSONObject(string2);
            if (!jSONObject2.has("updateUrl")) {
                string = null;
            } else if (String.class.equals(String.class)) {
                string = jSONObject2.getString("updateUrl");
                if (string == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
            } else if (String.class.equals(Double.class)) {
                string = (String) Double.valueOf(jSONObject2.getDouble("updateUrl"));
            } else if (String.class.equals(Integer.class)) {
                string = (String) Integer.valueOf(jSONObject2.getInt("updateUrl"));
            } else if (String.class.equals(Long.class)) {
                string = (String) Long.valueOf(jSONObject2.getLong("updateUrl"));
            } else if (String.class.equals(Boolean.class)) {
                string = (String) Boolean.valueOf(jSONObject2.getBoolean("updateUrl"));
            } else if (String.class.equals(JSONArray.class)) {
                Object jSONArray = jSONObject2.getJSONArray("updateUrl");
                if (jSONArray == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                string = (String) jSONArray;
            } else if (String.class.equals(JSONObject.class)) {
                Object jSONObject3 = jSONObject2.getJSONObject("updateUrl");
                if (jSONObject3 == null) {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                    return null;
                }
                string = (String) jSONObject3;
            } else {
                Object obj = jSONObject2.get("updateUrl");
                if (obj != null) {
                    string = (String) obj;
                } else {
                    of7.p("null cannot be cast to non-null type kotlin.String");
                }
            }
            Uri uri = string != null ? Uri.parse(string) : null;
            if (!jSONObject2.has("requestHeaders")) {
                jSONObject = null;
            } else if (JSONObject.class.equals(String.class)) {
                Object string3 = jSONObject2.getString("requestHeaders");
                if (string3 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject = (JSONObject) string3;
            } else if (JSONObject.class.equals(Double.class)) {
                jSONObject = (JSONObject) Double.valueOf(jSONObject2.getDouble("requestHeaders"));
            } else if (JSONObject.class.equals(Integer.class)) {
                jSONObject = (JSONObject) Integer.valueOf(jSONObject2.getInt("requestHeaders"));
            } else if (JSONObject.class.equals(Long.class)) {
                jSONObject = (JSONObject) Long.valueOf(jSONObject2.getLong("requestHeaders"));
            } else if (JSONObject.class.equals(Boolean.class)) {
                jSONObject = (JSONObject) Boolean.valueOf(jSONObject2.getBoolean("requestHeaders"));
            } else if (JSONObject.class.equals(JSONArray.class)) {
                Object jSONArray2 = jSONObject2.getJSONArray("requestHeaders");
                if (jSONArray2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject = (JSONObject) jSONArray2;
            } else if (JSONObject.class.equals(JSONObject.class)) {
                jSONObject = jSONObject2.getJSONObject("requestHeaders");
                if (jSONObject == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
            } else {
                Object obj2 = jSONObject2.get("requestHeaders");
                if (obj2 == null) {
                    of7.p("null cannot be cast to non-null type org.json.JSONObject");
                    return null;
                }
                jSONObject = (JSONObject) obj2;
            }
            if (jSONObject != null) {
                LinkedHashMap linkedHashMapG = tn2.G(jSONObject);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMapG.size()));
                for (Map.Entry entry : linkedHashMapG.entrySet()) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue().toString());
                }
                linkedHashMap = linkedHashMap2;
            }
            return new co7(uri, linkedHashMap);
        }
        return null;
    }

    public static final boolean t(ViewGroup viewGroup) {
        int i = 0;
        while (true) {
            if (!(i < viewGroup.getChildCount())) {
                break;
            }
            int i2 = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                a66.a();
                break;
            }
            if (childAt.getTag(R.id.mix_blend_mode) != null) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    public static x75 u(String str, int i, w75 w75Var, MotionEvent motionEvent, ArrayList arrayList) {
        x75 x75Var = (x75) x75.h.f();
        if (x75Var == null) {
            x75Var = new x75();
        }
        sn2.c(motionEvent);
        x75Var.init(w75Var.d, i, motionEvent.getEventTime());
        x75Var.b = str;
        x75Var.a = MotionEvent.obtain(motionEvent);
        x75Var.c = (short) 0;
        x75Var.e = w75Var;
        x75Var.f = arrayList;
        return x75Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static final Object x(e66 e66Var, w31 w31Var, tt0 tt0Var) {
        b01 b01Var;
        if (tt0Var instanceof b01) {
            b01Var = (b01) tt0Var;
            int i = b01Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                b01Var.A = i - Integer.MIN_VALUE;
            } else {
                b01Var = new b01(tt0Var);
            }
        } else {
            b01Var = new b01(tt0Var);
        }
        Object objO = b01Var.z;
        int i2 = b01Var.A;
        Object obj = ov0.x;
        if (i2 == 0) {
            tn2.C(objO);
            if (e66Var.p()) {
                e01 e01Var = new e01(0, null, e66Var, w31Var);
                b01Var.A = 1;
                Object objO2 = t73.O(b01Var, e66Var, e01Var);
                if (objO2 != obj) {
                    return objO2;
                }
            } else if (e66Var.p() && e66Var.s() && e66Var.q()) {
                d01 d01Var = new d01(1, null, e66Var, w31Var);
                b01Var.A = 2;
                Object objV = e66Var.v(false, d01Var, b01Var);
                if (objV != obj) {
                    return objV;
                }
            } else {
                b01Var.x = e66Var;
                b01Var.y = w31Var;
                b01Var.A = 3;
                objO = o(e66Var, true, b01Var);
                if (objO == obj) {
                }
            }
            return obj;
        }
        if (i2 == 1) {
            tn2.C(objO);
            return objO;
        }
        if (i2 == 2) {
            tn2.C(objO);
            return objO;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                tn2.C(objO);
                return objO;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        w31Var = b01Var.y;
        e66Var = b01Var.x;
        tn2.C(objO);
        ii iiVar = new ii(null, e66Var, w31Var);
        b01Var.x = null;
        b01Var.y = null;
        b01Var.A = 4;
        Object objF = qj8.F((fv0) objO, iiVar, b01Var);
        if (objF == obj) {
            return obj;
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014 */
    public static final Object y(rt0 rt0Var, e66 e66Var, Function1 function1, boolean z, boolean z2) {
        g01 g01Var;
        boolean z3;
        e66 e66Var2;
        boolean z4;
        Function1 function2;
        if (rt0Var instanceof g01) {
            g01Var = (g01) rt0Var;
            int i = g01Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                g01Var.C = i - Integer.MIN_VALUE;
            } else {
                g01Var = new g01(rt0Var);
            }
        } else {
            g01Var = new g01(rt0Var);
        }
        g01 g01Var2 = g01Var;
        Object obj = g01Var2.B;
        int i2 = g01Var2.C;
        ov0 ov0Var = ov0.x;
        if (i2 == 0) {
            tn2.C(obj);
            if (e66Var.p() && e66Var.s() && e66Var.q()) {
                i01 i01Var = new i01(null, e66Var, function1, z2, z);
                g01Var2.C = 1;
                Object objV = e66Var.v(z, i01Var, g01Var2);
                if (objV != ov0Var) {
                    return objV;
                }
            } else {
                z3 = z2;
                g01Var2.x = e66Var;
                g01Var2.y = function1;
                g01Var2.z = z;
                g01Var2.A = z3;
                g01Var2.C = 2;
                fv0 fv0VarO = o(e66Var, z3, g01Var2);
                if (fv0VarO != ov0Var) {
                    e66Var2 = e66Var;
                    obj = fv0VarO;
                    z4 = z;
                    function2 = function1;
                }
            }
            return ov0Var;
        }
        if (i2 == 1) {
            tn2.C(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                tn2.C(obj);
                return obj;
            }
            a66.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = g01Var2.A;
        boolean z5 = g01Var2.z;
        Function1 function3 = g01Var2.y;
        e66 e66Var3 = g01Var2.x;
        tn2.C(obj);
        z4 = z5;
        function2 = function3;
        e66Var2 = e66Var3;
        f01 f01Var = new f01(null, e66Var2, function2, z4, z3);
        g01Var2.x = null;
        g01Var2.y = null;
        g01Var2.C = 3;
        Object objF = qj8.F((fv0) obj, f01Var, g01Var2);
        if (objF == ov0Var) {
            return ov0Var;
        }
        return objF;
    }

    public static final Cursor z(e66 e66Var, i66 i66Var) {
        e66Var.getClass();
        e66Var.a();
        e66Var.b();
        return e66Var.k().V().G(i66Var);
    }

    public abstract void v(Throwable th);

    public abstract void w(r57 r57Var);
}
