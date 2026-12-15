package defpackage;

import android.R;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import expo.modules.sharing.ContentType;
import expo.modules.sharing.ResolvedSharePayload;
import expo.modules.sharing.ShareType;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a51 {
    public static final int[] b = {1, 2, 3, 6};
    public static final int[] c = {48000, 44100, 32000};
    public static final int[] d = {24000, 22050, 16000};
    public static final int[] e = {2, 1, 2, 3, 3, 4, 4, 5};
    public static final int[] f = {32, 40, 48, 56, 64, 80, 96, 112, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, 160, JfifUtil.MARKER_SOFn, 224, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, 320, 384, 448, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, 576, 640};
    public static final int[] g = {69, 87, 104, 121, 139, 174, JfifUtil.MARKER_RST0, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};
    public static final int[] h = {R.attr.theme, com.testranker.android.R.attr.theme};
    public static final int[] i = {com.testranker.android.R.attr.materialThemeOverlay};
    public static final String[] j = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] k = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] l = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
    public static ArrayList m;
    public static Boolean n;
    public static Boolean o;
    public static Boolean p;
    public static Boolean q;
    public final /* synthetic */ int a = 16;

    public static h37 a() {
        return new h37(null);
    }

    public static void b(tw4 tw4Var, Function1 function1) {
        tw4Var.getClass();
        tw4Var.b(new fz0(2, function1));
    }

    public static int c(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final long d(InputStream inputStream, OutputStream outputStream, int i2) throws IOException {
        inputStream.getClass();
        outputStream.getClass();
        byte[] bArr = new byte[i2];
        int i3 = inputStream.read(bArr);
        long j2 = 0;
        while (i3 >= 0) {
            outputStream.write(bArr, 0, i3);
            j2 += (long) i3;
            i3 = inputStream.read(bArr);
        }
        return j2;
    }

    public static ja4 e(String str, Collection collection) {
        ja4 ke0Var;
        collection.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((vn3) it.next()).I());
        }
        yr6 yr6VarU = vj8.u(arrayList);
        int i2 = yr6VarU.x;
        if (i2 != 0) {
            ke0Var = i2 != 1 ? new ke0(str, (ja4[]) yr6VarU.toArray(new ja4[0])) : (ja4) yr6VarU.get(0);
        } else {
            ke0Var = ia4.b;
        }
        return yr6VarU.x <= 1 ? ke0Var : new zp3(ke0Var);
    }

    public static boolean f(Context context) {
        Display.HdrCapabilities hdrCapabilities;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display != null && display.isHdr() && (hdrCapabilities = display.getHdrCapabilities()) != null) {
            for (int i2 : hdrCapabilities.getSupportedHdrTypes()) {
                if (i2 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static vg5 g(String str) throws IOException {
        if (str.equals("http/1.0")) {
            return vg5.y;
        }
        if (str.equals("http/1.1")) {
            return vg5.z;
        }
        if (str.equals("h2_prior_knowledge")) {
            return vg5.C;
        }
        if (str.equals("h2")) {
            return vg5.B;
        }
        if (str.equals("spdy/3.1")) {
            return vg5.A;
        }
        if (str.equals("quic")) {
            return vg5.D;
        }
        c82.l("Unexpected protocol: ".concat(str));
        return null;
    }

    public static int h(int i2, int i3) {
        int i4 = i3 / 2;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || i4 >= 19) {
            return -1;
        }
        int i5 = c[i2];
        if (i5 == 44100) {
            return ((i3 % 2) + g[i4]) * 2;
        }
        int i6 = f[i4];
        return i5 == 32000 ? i6 * 6 : i6 * 4;
    }

    public static final String i(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static float j(MotionEvent motionEvent, boolean z) {
        motionEvent.getClass();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i2 = pointerCount - 1;
            if (i2 == actionIndex) {
                i2 = pointerCount - 2;
            }
            return motionEvent.getX(i2);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float x = 0.0f;
        int i3 = 0;
        for (int i4 = 0; i4 < pointerCount2; i4++) {
            if (i4 != actionIndex) {
                i3++;
                x = motionEvent.getX(i4) + x;
            }
        }
        return x / i3;
    }

    public static float k(MotionEvent motionEvent, boolean z) {
        motionEvent.getClass();
        int actionIndex = motionEvent.getActionMasked() == 6 ? motionEvent.getActionIndex() : -1;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            int i2 = pointerCount - 1;
            if (i2 == actionIndex) {
                i2 = pointerCount - 2;
            }
            return motionEvent.getY(i2);
        }
        int pointerCount2 = motionEvent.getPointerCount();
        float y = 0.0f;
        int i3 = 0;
        for (int i4 = 0; i4 < pointerCount2; i4++) {
            if (i4 != actionIndex) {
                i3++;
                y = motionEvent.getY(i4) + y;
            }
        }
        return y / i3;
    }

    public static List l() {
        return (List) vz1.b.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0098 */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:27:0x00ae */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8 */
    /* JADX WARN: Code duplicated, block: B:31:0x00c2 */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc */
    public static Matrix m(RectF rectF, RectF rectF2, String str, int i2) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7 = rectF.left;
        double d8 = rectF.top;
        double dWidth = rectF.width();
        double dHeight = rectF.height();
        double d9 = rectF2.left;
        double d10 = rectF2.top;
        double dWidth2 = rectF2.width();
        double dHeight2 = rectF2.height();
        double dMax = dWidth2 / dWidth;
        double d11 = dHeight2 / dHeight;
        double d12 = d9 - (d7 * dMax);
        double d13 = d10 - (d8 * d11);
        if (i2 == 2) {
            dMax = Math.min(dMax, d11);
            if (dMax > 1.0d) {
                d4 = d12 - (((dWidth2 / dMax) - dWidth) / 2.0d);
                d6 = (dHeight2 / dMax) - dHeight;
            } else {
                d4 = d12 - ((dWidth2 - (dWidth * dMax)) / 2.0d);
                d6 = dHeight2 - (dHeight * dMax);
            }
            d5 = d13 - (d6 / 2.0d);
            d11 = dMax;
        } else {
            if (!str.equals("none") && i2 == 0) {
                dMax = Math.min(dMax, d11);
            } else if (str.equals("none") || i2 != 1) {
                d2 = d9 - (d7 * dMax);
                d3 = d10 - (d8 * d11);
                if (str.contains("xMid")) {
                    d2 += (dWidth2 - (dWidth * dMax)) / 2.0d;
                }
                if (str.contains("xMax")) {
                    d4 = (dWidth2 - (dWidth * dMax)) + d2;
                } else {
                    d4 = d2;
                }
                if (str.contains("YMid")) {
                    d5 = ((dHeight2 - (dHeight * d11)) / 2.0d) + d3;
                } else {
                    d5 = d3;
                }
                if (str.contains("YMax")) {
                    d5 = (dHeight2 - (dHeight * d11)) + d5;
                }
            } else {
                dMax = Math.max(dMax, d11);
            }
            d11 = dMax;
            d2 = d9 - (d7 * dMax);
            d3 = d10 - (d8 * d11);
            if (str.contains("xMid")) {
                d2 += (dWidth2 - (dWidth * dMax)) / 2.0d;
            }
            if (str.contains("xMax")) {
                d4 = (dWidth2 - (dWidth * dMax)) + d2;
            } else {
                d4 = d2;
            }
            if (str.contains("YMid")) {
                d5 = ((dHeight2 - (dHeight * d11)) / 2.0d) + d3;
            } else {
                d5 = d3;
            }
            if (str.contains("YMax")) {
                d5 = (dHeight2 - (dHeight * d11)) + d5;
            }
        }
        double d14 = d4;
        double d15 = d5;
        Matrix matrix = new Matrix();
        matrix.postTranslate((float) d14, (float) d15);
        matrix.preScale((float) dMax, (float) d11);
        return matrix;
    }

    public static final boolean n(vn3 vn3Var) {
        vn3Var.getClass();
        ln7 ln7VarD0 = vn3Var.d0();
        if (ln7VarD0 instanceof xt1) {
            return true;
        }
        return (ln7VarD0 instanceof ab2) && (((ab2) ln7VarD0).o0() instanceof xt1);
    }

    public static boolean o(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (n == null) {
            n = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        n.booleanValue();
        if (o == null) {
            o = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (o.booleanValue()) {
            return !v05.S() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    public static void p(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static void q(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static eg0 r(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!pb6.G(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw b15.a(null, "Couldn't find xmp metadata");
        }
        c33 c33Var = e33.y;
        g06 g06VarS = g06.B;
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (pb6.G(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strQ = pb6.q(xmlPullParserNewPullParser, j[i3]);
                    if (strQ != null) {
                        if (Integer.parseInt(strQ) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strQ2 = pb6.q(xmlPullParserNewPullParser, k[i4]);
                                if (strQ2 != null) {
                                    j2 = Long.parseLong(strQ2);
                                    if (j2 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j2 = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                c33 c33Var2 = e33.y;
                                g06VarS = g06.B;
                                break;
                            }
                            String strQ3 = pb6.q(xmlPullParserNewPullParser, l[i2]);
                            if (strQ3 != null) {
                                g06VarS = e33.r(new mg4(0L, "image/jpeg", 0L), new mg4(Long.parseLong(strQ3), "video/mp4", 0L));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (pb6.G(xmlPullParserNewPullParser, "Container:Directory")) {
                g06VarS = s(xmlPullParserNewPullParser, "Container", "Item");
            } else if (pb6.G(xmlPullParserNewPullParser, "GContainer:Directory")) {
                g06VarS = s(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!pb6.F(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (g06VarS.isEmpty()) {
            break loop0;
        }
        return new eg0(j2, g06VarS, 4);
        return null;
    }

    public static g06 s(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        b33 b33VarJ = e33.j();
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (pb6.G(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strQ = pb6.q(xmlPullParser, strConcat3);
                String strQ2 = pb6.q(xmlPullParser, strConcat4);
                String strQ3 = pb6.q(xmlPullParser, strConcat5);
                String strQ4 = pb6.q(xmlPullParser, strConcat6);
                if (strQ == null || strQ2 == null) {
                    return g06.B;
                }
                b33VarJ.c(new mg4(strQ3 != null ? Long.parseLong(strQ3) : 0L, strQ, strQ4 != null ? Long.parseLong(strQ4) : 0L));
            }
        } while (!pb6.F(xmlPullParser, strConcat2));
        return b33VarJ.g();
    }

    public static final byte[] t(InputStream inputStream) {
        inputStream.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        d(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArray.getClass();
        return byteArray;
    }

    public static ResolvedSharePayload u(ReactApplicationContext reactApplicationContext, Uri uri, String str) throws IOException {
        String string;
        ContentResolver contentResolver = reactApplicationContext.getContentResolver();
        contentResolver.getClass();
        Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
        Long lValueOf = null;
        if (cursorQuery != null) {
            try {
                Cursor cursor = cursorQuery.moveToFirst() ? cursorQuery : null;
                Integer numValueOf = cursor != null ? Integer.valueOf(cursor.getColumnIndex("_display_name")) : null;
                string = (numValueOf == null || numValueOf.intValue() == -1) ? null : cursorQuery.getString(numValueOf.intValue());
                cursorQuery.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    qj8.f(cursorQuery, th);
                    throw th2;
                }
            }
        } else {
            string = null;
        }
        if (string == null) {
            string = uri.getLastPathSegment();
        }
        if (string == null) {
            string = "unknown";
        }
        String str2 = string;
        Cursor cursorQuery2 = contentResolver.query(uri, null, null, null, null);
        if (cursorQuery2 != null) {
            try {
                Cursor cursor2 = cursorQuery2.moveToFirst() ? cursorQuery2 : null;
                Integer numValueOf2 = cursor2 != null ? Integer.valueOf(cursor2.getColumnIndex("_size")) : null;
                if (numValueOf2 != null && numValueOf2.intValue() != -1) {
                    lValueOf = Long.valueOf(cursorQuery2.getLong(numValueOf2.intValue()));
                }
                cursorQuery2.close();
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(cursorQuery2, th3);
                    throw th4;
                }
            }
        }
        String type = contentResolver.getType(uri);
        if (type == null) {
            type = str;
        }
        ShareType.Companion.getClass();
        ShareType shareTypeA = ln6.a(type);
        File file = new File(reactApplicationContext.getCacheDir(), str2);
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream != null) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        d(inputStreamOpenInputStream, fileOutputStream, 8192);
                        fileOutputStream.close();
                        inputStreamOpenInputStream.close();
                    } catch (Throwable th5) {
                        try {
                            throw th5;
                        } catch (Throwable th6) {
                            qj8.f(fileOutputStream, th5);
                            throw th6;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        qj8.f(inputStreamOpenInputStream, th7);
                        throw th8;
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        ResolvedSharePayload resolvedSharePayload = new ResolvedSharePayload(null, null, null, null, null, null, null, null, JfifUtil.MARKER_FIRST_BYTE, null);
        String string2 = uri.toString();
        string2.getClass();
        resolvedSharePayload.setValue(string2);
        resolvedSharePayload.setShareType(shareTypeA);
        resolvedSharePayload.setMimeType(type);
        resolvedSharePayload.setContentUri(file.toURI().toString());
        ContentType.Companion.getClass();
        resolvedSharePayload.setContentType(ht0.a(type));
        resolvedSharePayload.setContentSize(lValueOf);
        resolvedSharePayload.setContentMimeType(type);
        resolvedSharePayload.setOriginalName(str2);
        return resolvedSharePayload;
    }

    public static final String v(rt0 rt0Var) {
        Object z46Var;
        if (rt0Var instanceof tj1) {
            return ((tj1) rt0Var).toString();
        }
        try {
            z46Var = rt0Var + '@' + i(rt0Var);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (a56.a(z46Var) != null) {
            z46Var = rt0Var.getClass().getName() + '@' + i(rt0Var);
        }
        return (String) z46Var;
    }

    public static Context w(int i2, int i3, Context context, AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i, i2, i3);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i4 = iArr2[0];
        boolean z = (context instanceof ot0) && ((ot0) context).a == i4;
        if (i4 == 0 || z) {
            return context;
        }
        ot0 ot0Var = new ot0(context, i4);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i5 = 0; i5 < iArr.length; i5++) {
                iArr3[i5] = typedArrayObtainStyledAttributes2.getResourceId(i5, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = iArr3[i6];
            if (i7 != 0) {
                ot0Var.getTheme().applyStyle(i7, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, h);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            ot0Var.getTheme().applyStyle(resourceId, true);
        }
        return ot0Var;
    }

    public static Context x(Context context, AttributeSet attributeSet, int i2, int i3) {
        return w(i2, i3, context, attributeSet, new int[0]);
    }

    public static int y(int i2) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i3 = 0; i3 < 6; i3++) {
            int i4 = iArr[i3];
            int i5 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i5 == i2) {
                return i4;
            }
        }
        return 1;
    }

    public int hashCode() {
        switch (this.a) {
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
                String strJ = iz5.a.b(getClass()).j();
                strJ.getClass();
                return strJ;
            default:
                return super.toString();
        }
    }
}
