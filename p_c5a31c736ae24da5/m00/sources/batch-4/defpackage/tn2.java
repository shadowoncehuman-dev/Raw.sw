package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.video.VideoView;
import io.sentry.a2;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class tn2 {
    public static final Object[] a = new Object[0];
    public static final boolean[] b = new boolean[3];
    public static final String[] c = {"ga_conversion", "engagement_time_msec", "exposure_time", "ad_event_id", "ad_unit_id", "ga_error", "ga_error_value", "ga_error_length", "ga_event_origin", "ga_screen", "ga_screen_class", "ga_screen_id", "ga_previous_screen", "ga_previous_class", "ga_previous_id", "manual_tracking", "message_device_time", "message_id", "message_name", "message_time", "message_tracking_id", "message_type", "previous_app_version", "previous_os_version", "topic", "update_with_analytics", "previous_first_open_count", "system_app", "system_app_update", "previous_install_count", "ga_event_id", "ga_extra_params_ct", "ga_group_name", "ga_list_length", "ga_index", "ga_event_name", "campaign_info_source", "cached_campaign", "deferred_analytics_collection", "ga_session_number", "ga_session_id", "campaign_extra_referrer", "app_in_background", "firebase_feature_rollouts", "customer_type", "firebase_conversion", "firebase_error", "firebase_error_value", "firebase_error_length", "firebase_event_origin", "firebase_screen", "firebase_screen_class", "firebase_screen_id", "firebase_previous_screen", "firebase_previous_class", "firebase_previous_id", "session_number", "session_id"};
    public static final String[] d = {"_c", "_et", "_xt", "_aeid", "_ai", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_mst", "_ndt", "_nmid", "_nmn", "_nmt", "_nmtid", "_nmc", "_pv", "_po", "_nt", "_uwa", "_pfo", "_sys", "_sysu", "_pin", "_eid", "_epc", "_gn", "_ll", "_i", "_en", "_cis", "_cc", "_dac", "_sno", "_sid", "_cer", "_aib", "_ffr", "_ct", "_c", "_err", "_ev", "_el", "_o", "_sn", "_sc", "_si", "_pn", "_pc", "_pi", "_sno", "_sid"};
    public static final String[] e = {"items"};
    public static final String[] f = {"affiliation", "coupon", "creative_name", "creative_slot", "currency", "_ct", "discount", "index", "item_id", "item_brand", "item_category", "item_category2", "item_category3", "item_category4", "item_category5", "item_list_name", "item_list_id", "item_name", "item_variant", "location_id", "payment_type", "price", "promotion_id", "promotion_name", "quantity", "shipping", "shipping_tier", "tax", "transaction_id", "value", "item_list", "checkout_step", "checkout_option", "item_location_id"};
    public static Intent g;

    public static int A(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int B(Object obj) {
        return A(obj == null ? 0 : obj.hashCode());
    }

    public static final void C(Object obj) throws Throwable {
        if (obj instanceof z46) {
            throw ((z46) obj).x;
        }
    }

    public static final Object[] D(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArrCopyOf = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArrCopyOf, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final Object[] E(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        int size = collection.size();
        int i = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArrCopyOf[i] = it.next();
                    if (i2 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i2);
                        }
                        objArr[i2] = null;
                        return objArr;
                    }
                    i = i2;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051 */
    public static void F(l27 l27Var, u27 u27Var, bs0 bs0Var) {
        int iD;
        boolean z;
        long j = u27Var.b;
        if (j == -9223372036854775807L) {
            iD = 0;
        } else {
            iD = l27Var.d(j);
            if (iD == -1) {
                iD = l27Var.j();
            }
            if (iD > 0 && l27Var.e(iD - 1) == j) {
                iD--;
            }
        }
        if (j == -9223372036854775807L || iD >= l27Var.j()) {
            z = false;
        } else {
            List listH = l27Var.h(j);
            long jE = l27Var.e(iD);
            if (listH.isEmpty()) {
                z = false;
            } else {
                long j2 = u27Var.b;
                if (j2 < jE) {
                    bs0Var.accept(new oy0(j2, jE - j2, listH));
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        for (int i = iD; i < l27Var.j(); i++) {
            v(l27Var, i, bs0Var);
        }
        if (u27Var.a) {
            if (z) {
                iD--;
            }
            for (int i2 = 0; i2 < iD; i2++) {
                v(l27Var, i2, bs0Var);
            }
            if (z) {
                bs0Var.accept(new oy0(l27Var.e(iD), j - l27Var.e(iD), l27Var.h(j)));
            }
        }
    }

    public static final LinkedHashMap G(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        dj6 dj6VarN = ij6.N(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : (rq0) dj6VarN) {
            Object objG = jSONObject.get((String) obj);
            if (objG instanceof JSONObject) {
                objG = G((JSONObject) objG);
            }
            linkedHashMap.put(obj, objG);
        }
        return linkedHashMap;
    }

    public static final float I(VideoView videoView) {
        videoView.getClass();
        Rect rect = new Rect();
        if (!videoView.getGlobalVisibleRect(rect)) {
            return 0.0f;
        }
        int iWidth = rect.width() * rect.height();
        int width = videoView.getWidth() * videoView.getHeight();
        if (width == 0) {
            return 0.0f;
        }
        return (iWidth * 100.0f) / width;
    }

    public static final void a(r77 r77Var, d87 d87Var, String str) {
        e87 e87Var = e87.h;
        e87.i.fine(d87Var.b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + r77Var.a);
    }

    public static String b(int i) {
        String[] strArr = new String[i];
        Arrays.fill(strArr, "?");
        return bv0.j(new StringBuilder("key IN ("), TextUtils.join(", ", strArr), ")");
    }

    public static boolean c(ReactApplicationContext reactApplicationContext, Uri uri) throws Throwable {
        if (reactApplicationContext.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strY = y(reactApplicationContext, uri, "mime_type");
        int iX = (int) x(reactApplicationContext, uri, "flags", 0L);
        if (TextUtils.isEmpty(strY)) {
            return false;
        }
        if ((iX & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strY) || (iX & 8) == 0) {
            return (TextUtils.isEmpty(strY) || (iX & 2) == 0) ? false : true;
        }
        return true;
    }

    public static void d(pr0 pr0Var, as3 as3Var, or0 or0Var) {
        or0Var.o = -1;
        sq0 sq0Var = or0Var.M;
        int[] iArr = or0Var.p0;
        sq0 sq0Var2 = or0Var.L;
        sq0 sq0Var3 = or0Var.J;
        sq0 sq0Var4 = or0Var.K;
        sq0 sq0Var5 = or0Var.I;
        or0Var.p = -1;
        int[] iArr2 = ((or0) pr0Var).p0;
        if (iArr2[0] != 2 && iArr[0] == 4) {
            int i = sq0Var5.g;
            int iQ = pr0Var.q() - sq0Var4.g;
            sq0Var5.i = as3Var.k(sq0Var5);
            sq0Var4.i = as3Var.k(sq0Var4);
            as3Var.d(sq0Var5.i, i);
            as3Var.d(sq0Var4.i, iQ);
            or0Var.o = 2;
            or0Var.Y = i;
            int i2 = iQ - i;
            or0Var.U = i2;
            int i3 = or0Var.b0;
            if (i2 < i3) {
                or0Var.U = i3;
            }
        }
        if (iArr2[1] == 2 || iArr[1] != 4) {
            return;
        }
        int i4 = sq0Var3.g;
        int iK = pr0Var.k() - sq0Var2.g;
        sq0Var3.i = as3Var.k(sq0Var3);
        sq0Var2.i = as3Var.k(sq0Var2);
        as3Var.d(sq0Var3.i, i4);
        as3Var.d(sq0Var2.i, iK);
        if (or0Var.a0 > 0 || or0Var.g0 == 8) {
            ts6 ts6VarK = as3Var.k(sq0Var);
            sq0Var.i = ts6VarK;
            as3Var.d(ts6VarK, or0Var.a0 + i4);
        }
        or0Var.p = 2;
        or0Var.Z = i4;
        int i5 = iK - i4;
        or0Var.V = i5;
        int i6 = or0Var.c0;
        if (i5 < i6) {
            or0Var.V = i6;
        }
    }

    public static void e(Cursor cursor) {
        if (cursor != null) {
            try {
                dr0.p(cursor);
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static final z46 f(Throwable th) {
        th.getClass();
        return new z46(th);
    }

    public static void g(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(next);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
                jSONObject.put(next, jSONObject2.get(next));
            } else {
                g(jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
                jSONObject.put(next, jSONObjectOptJSONObject2);
            }
        }
    }

    public static final boolean h(int i, int i2) {
        return (i & i2) == i2;
    }

    public static boolean i(ReactApplicationContext reactApplicationContext, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = reactApplicationContext.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e2) {
            Log.w("DocumentFile", "Failed query: " + e2);
            return false;
        } finally {
            e(cursorQuery);
        }
    }

    public static wj5 j(hj5 hj5Var) {
        wj5 wj5Var = null;
        for (ViewParent parent = hj5Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof wj5) {
                wj5Var = (wj5) parent;
                if (wj5Var.y) {
                    return wj5Var;
                }
            }
        }
        return wj5Var;
    }

    public static FileSystemFileHandle k(Uri uri, FileMode fileMode, ContentResolver contentResolver) throws gn7, FileNotFoundException, tv1, sv1 {
        FileChannel channel;
        uri.getClass();
        if (fileMode == FileMode.READ_WRITE) {
            throw new gn7();
        }
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, fileMode.getDescriptor());
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw new tv1(d37.j(uri, "Could not open file descriptor for uri: "), null);
        }
        int i = a62.a[fileMode.ordinal()];
        if (i == 1 || i == 2) {
            channel = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
        } else if (i != 3) {
            if (i != 4) {
                throw new sv1("Unsupported file mode: '" + fileMode + "'", null);
            }
            channel = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
        } else {
            channel = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
        }
        channel.getClass();
        return new FileSystemFileHandle(channel, fileMode, parcelFileDescriptorOpenFileDescriptor);
    }

    public static final String l(long j) {
        String strM;
        if (j <= -999500000) {
            strM = pa3.m(new StringBuilder(), (j - 500000000) / 1000000000, " s ");
        } else if (j <= -999500) {
            strM = pa3.m(new StringBuilder(), (j - 500000) / 1000000, " ms");
        } else if (j <= 0) {
            strM = pa3.m(new StringBuilder(), (j - 500) / 1000, " µs");
        } else if (j < 999500) {
            strM = pa3.m(new StringBuilder(), (j + 500) / 1000, " µs");
        } else {
            strM = j < 999500000 ? pa3.m(new StringBuilder(), (j + 500000) / 1000000, " ms") : pa3.m(new StringBuilder(), (j + 500000000) / 1000000000, " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{strM}, 1));
    }

    public static la4 m(eo7 eo7Var) {
        if (eo7Var instanceof eg3) {
            eg3 eg3Var = (eg3) eo7Var;
            String str = eg3Var.e;
            String str2 = eg3Var.f;
            str.getClass();
            str2.getClass();
            return new la4(str.concat(str2));
        }
        if (!(eo7Var instanceof dg3)) {
            c82.b();
            return null;
        }
        dg3 dg3Var = (dg3) eo7Var;
        String str3 = dg3Var.e;
        String str4 = dg3Var.f;
        str3.getClass();
        str4.getClass();
        return new la4(str3 + '#' + str4);
    }

    public static qi2 o(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        qi2 qi2VarK;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new qi2(null, null, typedValue.data);
            }
            try {
                qi2VarK = qi2.k(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception e2) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e2);
                qi2VarK = null;
            }
            if (qi2VarK != null) {
                return qi2VarK;
            }
        }
        return new qi2(null, null, 0);
    }

    public static boolean p(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0031 */
    /* JADX WARN: Code duplicated, block: B:26:0x003b */
    public static boolean q(m46 m46Var, sa6 sa6Var) {
        String strA;
        sa6Var.getClass();
        int i = m46Var.A;
        if (i != 200 && i != 410 && i != 414 && i != 501 && i != 203 && i != 204) {
            if (i == 307) {
                strA = m46Var.C.a("Expires");
                if (strA == null) {
                    strA = null;
                }
                if (strA == null && m46Var.e().c == -1 && !m46Var.e().f && !m46Var.e().e) {
                    return false;
                }
            } else if (i != 308 && i != 404 && i != 405) {
                switch (i) {
                    case 300:
                    case 301:
                        break;
                    case 302:
                        strA = m46Var.C.a("Expires");
                        if (strA == null) {
                            strA = null;
                        }
                        if (strA == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        if (m46Var.e().b) {
            return false;
        }
        aa0 aa0VarC = (aa0) sa6Var.D;
        if (aa0VarC == null) {
            int i2 = aa0.n;
            aa0VarC = ej2.C((fr2) sa6Var.A);
            sa6Var.D = aa0VarC;
        }
        return !aa0VarC.b;
    }

    public static boolean r(SQLiteDatabase sQLiteDatabase, String str, String str2) throws JSONException {
        String string;
        Cursor cursorQuery = sQLiteDatabase.query("catalystLocalStorage", new String[]{"value"}, "key=?", new String[]{str}, null, null, null);
        try {
            if (cursorQuery.moveToFirst()) {
                string = cursorQuery.getString(0);
                cursorQuery.close();
            } else {
                cursorQuery.close();
                string = null;
            }
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                g(jSONObject, new JSONObject(str2));
                str2 = jSONObject.toString();
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", str);
            contentValues.put("value", str2);
            return -1 != sQLiteDatabase.insertWithOnConflict("catalystLocalStorage", null, contentValues, 5);
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public static Comparable t(tn2 tn2Var, jg1 jg1Var, tt0 tt0Var) throws Throwable {
        ou0 ou0Var;
        if (tt0Var instanceof ou0) {
            ou0Var = (ou0) tt0Var;
            int i = ou0Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                ou0Var.A = i - Integer.MIN_VALUE;
            } else {
                ou0Var = new ou0(tn2Var, tt0Var);
            }
        } else {
            ou0Var = new ou0(tn2Var, tt0Var);
        }
        Object objV = ou0Var.y;
        int i2 = ou0Var.A;
        if (i2 == 0) {
            C(objV);
            ol7 ol7VarN = tn2Var.n();
            jg1Var.getClass();
            ol7VarN.getClass();
            l70 l70VarW = jg1Var.a.f().w(ol7VarN, jg1Var);
            Uri uriH = tn2Var.H(l70VarW);
            if (uriH != null) {
                return uriH;
            }
            ol7 ol7VarN2 = tn2Var.n();
            ou0Var.x = tn2Var;
            ou0Var.A = 1;
            objV = l70VarW.v(ol7VarN2, ou0Var);
            ov0 ov0Var = ov0.x;
            if (objV == ov0Var) {
                return ov0Var;
            }
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tn2Var = ou0Var.x;
            C(objV);
        }
        Uri uri = (Uri) objV;
        if (tn2Var.n().j()) {
            return uri;
        }
        throw new fl7("Failed to delete source after move");
    }

    public static TypedArray u(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static void v(l27 l27Var, int i, bs0 bs0Var) {
        long jE = l27Var.e(i);
        List listH = l27Var.h(jE);
        if (listH.isEmpty()) {
            return;
        }
        if (i == l27Var.j() - 1) {
            a2.f();
            return;
        }
        long jE2 = l27Var.e(i + 1) - l27Var.e(i);
        if (jE2 > 0) {
            bs0Var.accept(new oy0(jE, jE2, listH));
        }
    }

    public static long x(Context context, Uri uri, String str, long j) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j : cursorQuery.getLong(0);
        } catch (Exception e2) {
            Log.w("DocumentFile", "Failed query: " + e2);
            return j;
        } finally {
        }
        e(cursorQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    public static String y(Context context, Uri uri, String str) throws Throwable {
        ?? r10;
        Throwable th;
        Exception exc;
        try {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) {
                        e(cursorQuery);
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    e(cursorQuery);
                    return string;
                } catch (Exception e2) {
                    exc = e2;
                    uri = cursorQuery;
                    Log.w("DocumentFile", "Failed query: " + exc);
                    e(uri);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r10 = uri;
                e(r10);
                throw th;
            }
        } catch (Exception e3) {
            exc = e3;
            uri = 0;
        } catch (Throwable th3) {
            r10 = 0;
            th = th3;
            e(r10);
            throw th;
        }
    }

    public static void z(int i, eo3 eo3Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            yi.o(eo3Var, i != 0 ? yi.i(i) : null);
        } else if (i == 0) {
            eo3Var.setXfermode(null);
        } else {
            PorterDuff.Mode modeD = yh7.D(i);
            eo3Var.setXfermode(modeD != null ? new PorterDuffXfermode(modeD) : null);
        }
    }

    public Uri H(l70 l70Var) {
        l70Var.getClass();
        return null;
    }

    public abstract ol7 n();

    public Object s(jg1 jg1Var, f72 f72Var) {
        return t(this, jg1Var, f72Var);
    }

    public abstract l70 w(ol7 ol7Var, jg1 jg1Var);
}
