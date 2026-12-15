package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Gainmap;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.Xml;
import android.view.ViewGroup;
import com.facebook.imageutils.JfifUtil;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class bj2 {
    public static d45 a = null;
    public static volatile boolean b = false;
    public static final Object c = new Object();
    public static final ic3 d = new ic3("NO_OWNER", 1);
    public static final v22 e;
    public static final v22[] f;
    public static Field g = null;
    public static boolean h = false;
    public static Class i = null;
    public static boolean j = false;
    public static Field k = null;
    public static boolean l = false;
    public static Field m = null;
    public static boolean n = false;
    public static boolean o = true;

    static {
        v22 v22Var = new v22(9L, "auth_api_credentials_begin_sign_in", true, -1);
        v22 v22Var2 = new v22(2L, "auth_api_credentials_sign_out", true, -1);
        v22 v22Var3 = new v22(1L, "auth_api_credentials_authorize", true, -1);
        v22 v22Var4 = new v22(1L, "auth_api_credentials_revoke_access", true, -1);
        v22 v22Var5 = new v22(1L, "auth_api_credentials_clear_token", true, -1);
        v22 v22Var6 = new v22(4L, "auth_api_credentials_save_password", true, -1);
        v22 v22Var7 = new v22(6L, "auth_api_credentials_get_sign_in_intent", true, -1);
        v22 v22Var8 = new v22(3L, "auth_api_credentials_save_account_linking_token", true, -1);
        v22 v22Var9 = new v22(3L, "auth_api_credentials_get_phone_number_hint_intent", true, -1);
        e = v22Var9;
        f = new v22[]{v22Var, v22Var2, v22Var3, v22Var4, v22Var5, v22Var6, v22Var7, v22Var8, v22Var9, new v22(1L, "auth_api_credentials_verify_with_google", true, -1), new v22(1L, "auth_api_credentials_credential_provider", true, -1), new v22(1L, "auth_api_credentials_save_webauthn_credential_specifics", true, -1), new v22(1L, "auth_api_credentials_delete_webauthn_credential_specifics", false, -1), new v22(1L, "auth_api_credentials_list_webauthn_credential_specifics", true, -1), new v22(2L, "auth_api_credentials_get_google_passkey_for_export", true, -1), new v22(1L, "auth_api_credentials_get_authentication_intent", true, -1), new v22(1L, "auth_api_credentials_get_registration_intent", true, -1), new v22(1L, "auth_api_credentials_check_key_availability", true, -1), new v22(1L, "auth_api_credentials_has_discoverable_key", true, -1), new v22(1L, "auth_api_credentials_validate_calling_browser", true, -1), new v22(1L, "auth_api_credentials_validate_rp_id_and_calling_package", true, -1), new v22(1L, "auth_api_credentials_get_credential_list_for_browser", true, -1), new v22(1L, "auth_api_credentials_update_webauthn_credential_specifics", true, -1)};
    }

    public static final ExecutorService a(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ip0(z));
        executorServiceNewFixedThreadPool.getClass();
        return executorServiceNewFixedThreadPool;
    }

    public static final bq6 b(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        bq6 bq6Var = ln7VarD0 instanceof bq6 ? (bq6) ln7VarD0 : null;
        if (bq6Var != null) {
            return bq6Var;
        }
        c82.q(vn3Var, "This is should be simple type: ");
        return null;
    }

    public static byte[] c(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static void d(long j2, v50 v50Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            p70.s("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((x80) arrayList4.get(i9)).c() < i8) {
                p70.s("Failed requirement.");
                return;
            }
        }
        x80 x80Var = (x80) arrayList.get(i3);
        x80 x80Var2 = (x80) arrayList4.get(i4 - 1);
        if (i8 == x80Var.c()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            x80 x80Var3 = (x80) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            x80Var = x80Var3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (x80Var.f(i8) == x80Var2.f(i8)) {
            int iMin = Math.min(x80Var.c(), x80Var2.c());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && x80Var.f(i12) == x80Var2.f(i12); i12++) {
                i11++;
            }
            long j4 = (v50Var.y / 4) + j2 + 2 + ((long) i11) + 1;
            v50Var.I0(-i11);
            v50Var.I0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                v50Var.I0(x80Var.f(i8) & JfifUtil.MARKER_FIRST_BYTE);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((x80) arrayList4.get(i5)).c()) {
                    v50Var.I0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    a66.m("Check failed.");
                    return;
                }
            }
            v50 v50Var2 = new v50();
            v50Var.I0(((int) ((v50Var2.y / 4) + j4)) * (-1));
            d(j4, v50Var2, i13, arrayList4, i5, i4, arrayList5);
            v50Var.D(v50Var2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((x80) arrayList4.get(i15 - 1)).f(i8) != ((x80) arrayList4.get(i15)).f(i8)) {
                i14++;
            }
        }
        long j5 = (v50Var.y / 4) + j2 + 2 + ((long) (i14 * 2));
        v50Var.I0(i14);
        v50Var.I0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int iF = ((x80) arrayList4.get(i16)).f(i8);
            if (i16 == i5 || iF != ((x80) arrayList4.get(i16 - 1)).f(i8)) {
                v50Var.I0(iF & JfifUtil.MARKER_FIRST_BYTE);
            }
        }
        v50 v50Var3 = new v50();
        int i17 = i5;
        while (i17 < i4) {
            byte bF = ((x80) arrayList4.get(i17)).f(i8);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i4) {
                    i19 = i4;
                    break;
                } else if (bF != ((x80) arrayList4.get(i19)).f(i8)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i8 + 1 == ((x80) arrayList4.get(i17)).c()) {
                v50Var.I0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
            } else {
                v50Var.I0(((int) ((v50Var3.y / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
                d(j3, v50Var3, i8 + 1, arrayList, i17, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i17 = i7;
            arrayList5 = arrayList3;
        }
        v50Var.D(v50Var3);
    }

    public static final n60 e(d23 d23Var, n60 n60Var, n60 n60Var2, j33 j33Var) {
        d23Var.getClass();
        b23 b23Var = d23Var.a;
        if (b23Var == b23.x) {
            return n60Var;
        }
        if (b23Var == b23.y) {
            return n60Var2;
        }
        return null;
    }

    public static byte[] f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static Bitmap g(InputStream inputStream, BitmapFactory.Options options, y13 y13Var) throws Throwable {
        Throwable th;
        Bitmap bitmap = null;
        if (Build.VERSION.SDK_INT != 34 || !oc8.b(options) || !k(y13Var)) {
            return BitmapFactory.decodeStream(inputStream, null, options);
        }
        xq7.g("", options.inPreferredConfig == Bitmap.Config.HARDWARE);
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
            if (bitmapDecodeStream == null) {
                if (bitmapDecodeStream != null) {
                    bitmapDecodeStream.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return null;
            }
            try {
                Bitmap bitmapV = v(bitmapDecodeStream);
                bitmapDecodeStream.recycle();
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                return bitmapV;
            } catch (Throwable th2) {
                th = th2;
                bitmap = bitmapDecodeStream;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                options.inPreferredConfig = Bitmap.Config.HARDWARE;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void h(gw2 gw2Var) {
        if (gw2Var != null) {
            try {
                fw2 fw2Var = (fw2) gw2Var;
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(0);
                    fw2Var.g.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public static int j(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i2 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i2;
            }
            i2 = (i2 * 257) ^ bArr[length];
        }
    }

    public static boolean k(y13 y13Var) {
        try {
            boolean zL = y13Var.l();
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return zL;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap=" + zL);
            return zL;
        } catch (IOException e2) {
            if (!Log.isLoggable("GlideBitmapFactory", 2)) {
                return false;
            }
            Log.v("GlideBitmapFactory", "isLikelyToContainGainmap failed", e2);
            return false;
        }
    }

    public static boolean l(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static boolean m(int i2, String str) {
        int i3;
        if (i2 < str.length() && (i3 = i2 + 1) >= 3 && i3 <= 8) {
            for (int i4 = 0; i4 <= i2; i4++) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= '0' && cCharAt <= '9'))) {
                }
            }
            return true;
        }
        return false;
    }

    public static gy4 n(x80... x80VarArr) {
        int i2;
        if (x80VarArr.length == 0) {
            return new gy4(new x80[0], new int[]{0, -1});
        }
        ArrayList arrayListY0 = zk.y0(x80VarArr);
        if (arrayListY0.size() > 1) {
            Collections.sort(arrayListY0);
        }
        int size = arrayListY0.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(-1);
        }
        int length = x80VarArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            x80 x80Var = x80VarArr[i4];
            int i6 = i5 + 1;
            int size2 = arrayListY0.size();
            int size3 = arrayListY0.size();
            if (size2 < 0) {
                p70.s(bv0.g("fromIndex (0) is greater than toIndex (", size2, ")."));
                return null;
            }
            if (size2 > size3) {
                jf4.k(dr0.f(size2, "toIndex (", size3, ") is greater than size (", ")."));
                return null;
            }
            int i7 = size2 - 1;
            int i8 = 0;
            while (true) {
                if (i8 > i7) {
                    i2 = -(i8 + 1);
                    break;
                }
                i2 = (i8 + i7) >>> 1;
                int iC = a51.c((Comparable) arrayListY0.get(i2), x80Var);
                if (iC >= 0) {
                    if (iC <= 0) {
                        break;
                    }
                    i7 = i2 - 1;
                } else {
                    i8 = i2 + 1;
                }
            }
            arrayList.set(i2, Integer.valueOf(i5));
            i4++;
            i5 = i6;
        }
        if (((x80) arrayListY0.get(0)).c() <= 0) {
            p70.s("the empty byte string is not a supported option");
            return null;
        }
        int i9 = 0;
        while (i9 < arrayListY0.size()) {
            x80 x80Var2 = (x80) arrayListY0.get(i9);
            int i10 = i9 + 1;
            int i11 = i10;
            while (i11 < arrayListY0.size()) {
                x80 x80Var3 = (x80) arrayListY0.get(i11);
                x80Var3.getClass();
                x80Var2.getClass();
                if (!x80Var3.h(x80Var2, x80Var2.c())) {
                    break;
                }
                if (x80Var3.c() == x80Var2.c()) {
                    jf4.o(x80Var3, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList.get(i11)).intValue() > ((Number) arrayList.get(i9)).intValue()) {
                    arrayListY0.remove(i11);
                    ((Number) arrayList.remove(i11)).intValue();
                } else {
                    i11++;
                }
            }
            i9 = i10;
        }
        v50 v50Var = new v50();
        d(0L, v50Var, 0, arrayListY0, 0, arrayListY0.size(), arrayList);
        int i12 = (int) (v50Var.y / 4);
        int[] iArr = new int[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i13] = v50Var.readInt();
        }
        return new gy4((x80[]) Arrays.copyOf(x80VarArr, x80VarArr.length), iArr);
    }

    public static mr8 o(byte[] bArr) {
        UUID[] uuidArr;
        y05 y05Var = new y05(bArr);
        if (y05Var.c < 32) {
            return null;
        }
        y05Var.N(0);
        int iA = y05Var.a();
        int iM = y05Var.m();
        if (iM != iA) {
            q40.I("PsshAtomUtil", "Advertised atom size (" + iM + ") does not match buffer size: " + iA);
            return null;
        }
        int iM2 = y05Var.m();
        if (iM2 != 1886614376) {
            bv0.t("Atom type is not pssh: ", iM2, "PsshAtomUtil");
            return null;
        }
        int iE = b50.e(y05Var.m());
        if (iE > 1) {
            bv0.t("Unsupported pssh version: ", iE, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(y05Var.u(), y05Var.u());
        if (iE == 1) {
            int iE2 = y05Var.E();
            uuidArr = new UUID[iE2];
            for (int i2 = 0; i2 < iE2; i2++) {
                uuidArr[i2] = new UUID(y05Var.u(), y05Var.u());
            }
        } else {
            uuidArr = null;
        }
        int iE3 = y05Var.E();
        int iA2 = y05Var.a();
        if (iE3 != iA2) {
            q40.I("PsshAtomUtil", "Atom data size (" + iE3 + ") does not match the bytes left: " + iA2);
            return null;
        }
        byte[] bArr2 = new byte[iE3];
        y05Var.k(bArr2, 0, iE3);
        mr8 mr8Var = new mr8();
        mr8Var.b = uuid;
        mr8Var.a = iE;
        mr8Var.c = bArr2;
        mr8Var.d = uuidArr;
        return mr8Var;
    }

    public static byte[] p(UUID uuid, byte[] bArr) {
        mr8 mr8VarO = o(bArr);
        if (mr8VarO == null) {
            return null;
        }
        UUID uuid2 = (UUID) mr8VarO.b;
        if (uuid.equals(uuid2)) {
            return (byte[]) mr8VarO.c;
        }
        q40.I("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + uuid2 + ".");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x003e */
    public static void q(Context context, String str) {
        synchronized (c) {
            if (str.equals("")) {
                context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                return;
            }
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales in storage ", e2);
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused3) {
                        }
                    }
                }
            } catch (FileNotFoundException unused4) {
                Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0046 */
    public static String r(Context context) {
        String attributeValue;
        synchronized (c) {
            attributeValue = "";
            try {
                FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        int depth = xmlPullParserNewPullParser.getDepth();
                        while (true) {
                            int next = xmlPullParserNewPullParser.next();
                            if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                                if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                    attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (IOException | XmlPullParserException unused2) {
                        Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused3) {
                            }
                        }
                    }
                    if (attributeValue.isEmpty()) {
                        context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    }
                } catch (Throwable th) {
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused5) {
                return "";
            }
        }
        return attributeValue;
    }

    public static final bq6 s(bq6 bq6Var, List list, zg7 zg7Var) {
        bq6Var.getClass();
        list.getClass();
        zg7Var.getClass();
        if (list.isEmpty() && zg7Var == bq6Var.J()) {
            return bq6Var;
        }
        if (list.isEmpty()) {
            return bq6Var.q0(zg7Var);
        }
        if (!(bq6Var instanceof xt1)) {
            return l70.G(zg7Var, bq6Var.L(), list, bq6Var.N());
        }
        xt1 xt1Var = (xt1) bq6Var;
        eh7 eh7Var = xt1Var.y;
        ut1 ut1Var = xt1Var.z;
        zt1 zt1Var = xt1Var.A;
        boolean z = xt1Var.C;
        String[] strArr = xt1Var.D;
        return new xt1(eh7Var, ut1Var, zt1Var, list, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static vn3 t(vn3 vn3Var, List list, cd cdVar, int i2) {
        if ((i2 & 2) != 0) {
            cdVar = vn3Var.getAnnotations();
        }
        vn3Var.getClass();
        if ((list.isEmpty() || list == vn3Var.z()) && cdVar == vn3Var.getAnnotations()) {
            return vn3Var;
        }
        zg7 zg7VarJ = vn3Var.J();
        if ((cdVar instanceof w82) && ((w82) cdVar).isEmpty()) {
            cdVar = pr2.y;
        }
        zg7 zg7VarZ = hl0.Z(zg7VarJ, cdVar);
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof ab2) {
            ab2 ab2Var = (ab2) ln7VarD0;
            return l70.k(s(ab2Var.y, list, zg7VarZ), s(ab2Var.z, list, zg7VarZ));
        }
        if (ln7VarD0 instanceof bq6) {
            return s((bq6) ln7VarD0, list, zg7VarZ);
        }
        c82.b();
        return null;
    }

    public static /* synthetic */ bq6 u(bq6 bq6Var, List list, zg7 zg7Var, int i2) {
        if ((i2 & 1) != 0) {
            list = bq6Var.z();
        }
        if ((i2 & 2) != 0) {
            zg7Var = bq6Var.J();
        }
        return s(bq6Var, list, zg7Var);
    }

    public static Bitmap v(Bitmap bitmap) {
        Gainmap gainmapG = is.g(bitmap);
        if (gainmapG != null) {
            Bitmap.Config config = is.f(gainmapG).getConfig();
            Bitmap.Config config2 = Bitmap.Config.ALPHA_8;
            if (config == config2) {
                ColorMatrixColorFilter colorMatrixColorFilter = rn2.a;
                Bitmap bitmapF = is.f(gainmapG);
                if (bitmapF.getConfig() == config2) {
                    xq7.g("", bitmapF.getConfig() == config2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapF.getWidth(), bitmapF.getHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setColorFilter(rn2.a);
                    canvas.drawBitmap(bitmapF, 0.0f, 0.0f, paint);
                    canvas.setBitmap(null);
                    Gainmap gainmapU = is.u(bitmapCreateBitmap);
                    float[] fArrB = is.B(gainmapG);
                    is.A(gainmapU, fArrB[0], fArrB[1], fArrB[2]);
                    float[] fArrD = is.D(gainmapG);
                    is.C(gainmapU, fArrD[0], fArrD[1], fArrD[2]);
                    float[] fArrR = is.r(gainmapG);
                    is.o(gainmapU, fArrR[0], fArrR[1], fArrR[2]);
                    float[] fArrX = is.x(gainmapG);
                    is.w(gainmapU, fArrX[0], fArrX[1], fArrX[2]);
                    float[] fArrZ = is.z(gainmapG);
                    is.y(gainmapU, fArrZ[0], fArrZ[1], fArrZ[2]);
                    is.n(gainmapU, is.a(gainmapG));
                    is.v(gainmapU, is.s(gainmapG));
                    gainmapG = gainmapU;
                }
                is.m(bitmap, gainmapG);
            }
        }
        return bitmap.copy(Bitmap.Config.HARDWARE, false);
    }

    public static final qm3 w(Collection collection, rm3 rm3Var) {
        Iterator it = collection.iterator();
        qm3 qm3Var = null;
        while (it.hasNext()) {
            qm3 qm3Var2 = (qm3) it.next();
            if (t73.d(qm3Var2.getType(), rm3Var)) {
                if (qm3Var != null) {
                    p70.r(rm3Var, "Multiple extensions handle the same extension type: ");
                    return null;
                }
                qm3Var = qm3Var2;
            }
        }
        if (qm3Var != null) {
            return qm3Var;
        }
        p70.r(rm3Var, "No extensions handle the extension type: ");
        return null;
    }

    public static void x(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            yi.s(viewGroup, z);
        } else if (o) {
            try {
                yi.s(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                o = false;
            }
        }
    }

    public static final long y(String str, long j2, long j3, long j4) {
        String property;
        int i2 = y57.a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j2;
        }
        Long lZ = t17.Z(property);
        if (lZ == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lZ.longValue();
        if (j3 <= jLongValue && jLongValue <= j4) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j3 + ".." + j4 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int z(int i2, int i3, String str) {
        return (int) y(str, i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    public abstract Object i(Class cls);
}
