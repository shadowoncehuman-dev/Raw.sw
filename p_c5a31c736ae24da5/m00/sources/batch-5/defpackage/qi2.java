package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class qi2 implements ex1, il2, f00 {
    public static final c82 B = new c82(13);
    public Object A;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    public qi2(String str, String[] strArr) {
        String string;
        this.x = 10;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.A = string;
        this.z = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (!(length <= 23)) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i = 2;
        while (i <= 7 && !Log.isLoggable((String) this.z, i)) {
            i++;
        }
        this.y = i;
    }

    public static qi2 O(char c) {
        return new qi2(new jv6(new jf0(c, 0)));
    }

    public static qi2 P(String str) {
        t78.f("The separator may not be the empty string.", str.length() != 0);
        return str.length() == 1 ? O(str.charAt(0)) : new qi2(new g36(str));
    }

    public static qi2 k(Resources resources, int i, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        float f;
        float f2;
        Shader.TileMode tileMode;
        Shader radialGradient;
        Shader.TileMode tileMode2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = yl0.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new qi2((Shader) null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayU = tn2.u(resources, theme, attributeSetAsAttributeSet, yh5.e);
        float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? typedArrayU.getFloat(8, 0.0f) : 0.0f;
        float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? typedArrayU.getFloat(9, 0.0f) : 0.0f;
        float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? typedArrayU.getFloat(10, 0.0f) : 0.0f;
        float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? typedArrayU.getFloat(11, 0.0f) : 0.0f;
        float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? typedArrayU.getFloat(3, 0.0f) : 0.0f;
        float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? typedArrayU.getFloat(4, 0.0f) : 0.0f;
        int i2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "type") != null ? typedArrayU.getInt(2, 0) : 0;
        int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? typedArrayU.getColor(0, 0) : 0;
        boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
        int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? typedArrayU.getColor(7, 0) : 0;
        int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? typedArrayU.getColor(1, 0) : 0;
        int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null ? typedArrayU.getInt(6, 0) : 0;
        float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? typedArrayU.getFloat(5, 0.0f) : 0.0f;
        typedArrayU.recycle();
        int depth = xml.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        float f10 = f9;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            f = f5;
            if (next2 == 1) {
                f2 = f6;
                break;
            }
            int depth2 = xml.getDepth();
            f2 = f6;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayU2 = tn2.u(resources, theme, attributeSetAsAttributeSet, yh5.f);
                boolean zHasValue = typedArrayU2.hasValue(0);
                boolean zHasValue2 = typedArrayU2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color4 = typedArrayU2.getColor(0, 0);
                float f11 = typedArrayU2.getFloat(1, 0.0f);
                typedArrayU2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f11));
            }
            f5 = f;
            f6 = f2;
        }
        d74 d74Var = arrayList2.size() > 0 ? new d74(arrayList2, arrayList) : null;
        if (d74Var == null) {
            d74Var = z ? new d74(color, color2, color3) : new d74(color, color3);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                int[] iArr = (int[]) d74Var.y;
                float[] fArr = (float[]) d74Var.z;
                if (i3 != 1) {
                    tileMode2 = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
                } else {
                    tileMode2 = Shader.TileMode.REPEAT;
                }
                radialGradient = new LinearGradient(f3, f4, f, f2, iArr, fArr, tileMode2);
            } else {
                radialGradient = new SweepGradient(f7, f8, (int[]) d74Var.y, (float[]) d74Var.z);
            }
        } else {
            if (f10 <= 0.0f) {
                throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
            }
            int[] iArr2 = (int[]) d74Var.y;
            float[] fArr2 = (float[]) d74Var.z;
            if (i3 != 1) {
                tileMode = i3 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
            } else {
                tileMode = Shader.TileMode.REPEAT;
            }
            radialGradient = new RadialGradient(f7, f8, f10, iArr2, fArr2, tileMode);
        }
        return new qi2(radialGradient, (ColorStateList) null, 0);
    }

    public static void l(qi2 qi2Var, z00 z00Var) {
        int length = ((int[]) qi2Var.A).length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            ((int[]) qi2Var.A)[i2] = i;
            j93.J(qi2Var.y, (int[]) qi2Var.z, i, z00Var);
            i += 1080;
        }
    }

    public int A() {
        return 2;
    }

    public synchronized int B() {
        return this.y;
    }

    public void C(byte[] bArr, g75 g75Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                MediaDrm mediaDrm = (MediaDrm) this.A;
                LogSessionId logSessionIdA = g75Var.a();
                h64.g();
                if (h64.A(logSessionIdA)) {
                    return;
                }
                MediaDrm.PlaybackComponent playbackComponentH = n82.h(mediaDrm, bArr);
                playbackComponentH.getClass();
                n82.p(n82.i(playbackComponentH), logSessionIdA);
            } catch (UnsupportedOperationException unused) {
                q40.I("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    public boolean D(String str, byte[] bArr) throws Throwable {
        Throwable th;
        boolean zEquals;
        MediaDrm mediaDrm = (MediaDrm) this.A;
        UUID uuid = (UUID) this.z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            if (uuid.equals(a90.d)) {
                String propertyString = mediaDrm.getPropertyString("version");
                zEquals = (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
            } else {
                zEquals = uuid.equals(a90.c);
            }
            if (zEquals) {
                return n82.v(mediaDrm, str, l10.a(mediaDrm, bArr));
            }
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto((i >= 27 || !Objects.equals(uuid, a90.c)) ? uuid : a90.b, bArr);
                try {
                    boolean zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                    return zRequiresSecureDecoderComponent;
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    boolean z = !uuid.equals(a90.c);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (MediaCryptoException unused2) {
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [byte[][], java.io.Serializable] */
    public y E(int i) throws b0 {
        ?? r0 = (byte[][]) this.A;
        int i2 = this.y;
        or3 or3Var = (or3) this.z;
        if (or3Var instanceof j43) {
            j43 j43Var = (j43) or3Var;
            j43Var.C = false;
            j43Var.i();
        }
        int iG = d0.G(or3Var, i);
        int i3 = 1;
        int iW = d0.w(or3Var, i2, iG == 3 || iG == 4 || iG == 16 || iG == 17 || iG == 8);
        if (iW < 0) {
            if ((i & 32) == 0) {
                c82.l("indefinite-length primitive encoding encountered");
                return null;
            }
            qi2 qi2Var = new qi2(new j43(or3Var, i2), i2, r0, i3);
            int i4 = i & 192;
            if (i4 != 0) {
                return new mv(i4, iG, qi2Var);
            }
            if (iG == 3) {
                return new ev(qi2Var);
            }
            if (iG == 4) {
                return new hv(qi2Var);
            }
            if (iG == 8) {
                return new jv(qi2Var);
            }
            if (iG == 16) {
                jv jvVar = new jv(0);
                jvVar.y = qi2Var;
                return jvVar;
            }
            if (iG != 17) {
                p70.l(Integer.toHexString(iG), "unknown BER object encountered: 0x");
                return null;
            }
            jv jvVar2 = new jv(1);
            jvVar2.y = qi2Var;
            return jvVar2;
        }
        rc1 rc1Var = new rc1(or3Var, iW, i2);
        if ((i & 224) == 0) {
            if (iG == 3) {
                return new f11(rc1Var);
            }
            if (iG == 4) {
                hv hvVar = new hv();
                hvVar.y = rc1Var;
                return hvVar;
            }
            if (iG == 8) {
                throw new b0("externals must use constructed encoding (see X.690 8.18)");
            }
            if (iG == 16) {
                throw new b0("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
            }
            if (iG == 17) {
                throw new b0("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
            }
            try {
                return d0.i(iG, rc1Var, r0);
            } catch (IllegalArgumentException e) {
                throw new b0(e, "corrupted stream detected");
            }
        }
        qi2 qi2Var2 = new qi2(rc1Var, ((or3) rc1Var).y, r0, i3);
        int i5 = i & 192;
        if (i5 != 0) {
            return new i11(i5, iG, (i & 32) != 0, qi2Var2);
        }
        if (iG == 3) {
            return new ev(qi2Var2);
        }
        if (iG == 4) {
            return new hv(qi2Var2);
        }
        if (iG == 8) {
            return new jv(qi2Var2);
        }
        if (iG == 16) {
            jv jvVar3 = new jv(3);
            jvVar3.y = qi2Var2;
            return jvVar3;
        }
        if (iG != 17) {
            p70.l(Integer.toHexString(iG), "unknown DL object encountered: 0x");
            return null;
        }
        jv jvVar4 = new jv(4);
        jvVar4.y = qi2Var2;
        return jvVar4;
    }

    public boolean F() {
        ColorStateList colorStateList;
        return ((Shader) this.z) == null && (colorStateList = (ColorStateList) this.A) != null && colorStateList.isStateful();
    }

    public void G(au3 au3Var, int i, int i2, ue2 ue2Var, int i3, Object obj, long j, long j2) {
        m(new d94(this, au3Var, new b64(i, i2, ue2Var, i3, obj, sq7.c0(j), sq7.c0(j2)), 1));
    }

    public void H(au3 au3Var, int i) {
        I(au3Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void I(au3 au3Var, int i, int i2, ue2 ue2Var, int i3, Object obj, long j, long j2) {
        m(new d94(this, au3Var, new b64(i, i2, ue2Var, i3, obj, sq7.c0(j), sq7.c0(j2)), 0));
    }

    public void J(au3 au3Var, int i, int i2, ue2 ue2Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        m(new e94(this, au3Var, new b64(i, i2, ue2Var, i3, obj, sq7.c0(j), sq7.c0(j2)), iOException, z));
    }

    public void K(au3 au3Var, int i, IOException iOException, boolean z) {
        J(au3Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public void L(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.z;
        Context context = imageView.getContext();
        int[] iArr = fi5.f;
        zu4 zu4VarK = zu4.k(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) zu4VarK.z;
        nw7.o(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) zu4VarK.z, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = l70.o(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                zl1.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(zu4VarK.d(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(zl1.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            zu4VarK.l();
        }
    }

    public void M(au3 au3Var, int i, int i2, ue2 ue2Var, int i3, Object obj, long j, long j2, int i4) {
        m(new c94(this, au3Var, new b64(i, i2, ue2Var, i3, obj, sq7.c0(j), sq7.c0(j2)), i4));
    }

    public lv N(int i, int i2) throws IOException {
        z zVarU = U();
        int i3 = zVarU.a;
        if (i3 == 1) {
            return new lv(3, i, i2, zVarU.e(0), 0);
        }
        iv ivVar = fv.a;
        return new lv(4, i, i2, i3 < 1 ? fv.a : new iv(zVarU), 0);
    }

    public qi2 Q(Object obj, Object obj2) {
        int i = (this.y + 1) * 2;
        Object[] objArr = (Object[]) this.z;
        if (i > objArr.length) {
            this.z = Arrays.copyOf(objArr, x23.b(objArr.length, i));
        }
        ek8.d(obj, obj2);
        Object[] objArr2 = (Object[]) this.z;
        int i2 = this.y;
        int i3 = i2 * 2;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.y = i2 + 1;
        return this;
    }

    public synchronized void R(Object obj, Object obj2) {
        Object objRemove = ((LinkedHashMap) this.A).remove(obj);
        this.y -= objRemove == null ? 0 : ((no2) this.z).g(objRemove);
        ((LinkedHashMap) this.A).put(obj, obj2);
        this.y += ((no2) this.z).g(obj2);
    }

    public qi2 S(Iterable iterable) {
        if (iterable instanceof Collection) {
            int size = (((Collection) iterable).size() + this.y) * 2;
            Object[] objArr = (Object[]) this.z;
            if (size > objArr.length) {
                this.z = Arrays.copyOf(objArr, x23.b(objArr.length, size));
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Q(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public qi2 T(Map map) {
        return S(map.entrySet());
    }

    public z U() throws IOException {
        or3 or3Var = (or3) this.z;
        int i = or3Var.read();
        if (i < 0) {
            return new z(0);
        }
        z zVar = new z(0, false);
        do {
            y yVarE = E(i);
            zVar.d(yVarE instanceof w33 ? ((w33) yVarE).f() : yVarE.b());
            i = or3Var.read();
        } while (i >= 0);
        return zVar;
    }

    public synchronized Object V(Object obj) {
        Object objRemove;
        objRemove = ((LinkedHashMap) this.A).remove(obj);
        this.y -= objRemove == null ? 0 : ((no2) this.z).g(objRemove);
        return objRemove;
    }

    public synchronized ArrayList W(t95 t95Var) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.A).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (t95Var.apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i = this.y;
                Object value = entry.getValue();
                this.y = i - (value == null ? 0 : ((no2) this.z).g(value));
                it.remove();
            }
        }
        return arrayList;
    }

    public void X() {
        int i = this.y * 2;
        this.z = Arrays.copyOf((Object[]) this.z, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        zk.W(0, 14, (int[]) this.A, iArr);
        this.A = iArr;
    }

    public List Y(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itH = ((kv6) this.A).h(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (true) {
            iv6 iv6Var = (iv6) itH;
            if (!iv6Var.hasNext()) {
                return Collections.unmodifiableList(arrayList);
            }
            arrayList.add((String) iv6Var.next());
        }
    }

    public SharedObject Z(int i) {
        SharedObject sharedObject;
        synchronized (this) {
            Pair pair = (Pair) ((LinkedHashMap) this.A).get(new rn6(i));
            sharedObject = pair != null ? (SharedObject) pair.x : null;
        }
        return sharedObject;
    }

    public synchronized void a() {
        int i = this.y - 1;
        this.y = i;
        if (i == 0) {
            ((MediaDrm) this.A).release();
        }
    }

    public void a0(long j, long j2, int i) {
        b64 b64Var = new b64(1, i, null, 3, null, sq7.c0(j), sq7.c0(j2));
        z84 z84Var = (z84) this.z;
        z84Var.getClass();
        m(new fm(this, z84Var, b64Var, 8));
    }

    public e00 b(b12 b12Var, long j) {
        long j2;
        long position = b12Var.getPosition();
        int iMin = (int) Math.min(112800L, b12Var.getLength() - position);
        y05 y05Var = (y05) this.A;
        y05Var.K(iMin);
        b12Var.x(y05Var.a, 0, iMin);
        int i = y05Var.c;
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (true) {
            if (y05Var.a() < 188) {
                j2 = -9223372036854775807L;
                break;
            }
            byte[] bArr = y05Var.a;
            int i2 = y05Var.b;
            while (true) {
                if (i2 >= i) {
                    j2 = -9223372036854775807L;
                    break;
                }
                j2 = -9223372036854775807L;
                if (bArr[i2] == 71) {
                    break;
                }
                i2++;
            }
            int i3 = i2 + 188;
            if (i3 > i) {
                break;
            }
            long jX = vj8.x(y05Var, i2, this.y);
            if (jX != j2) {
                long jB = ((qb7) this.z).b(jX);
                if (jB > j) {
                    return j5 == j2 ? new e00(jB, position, -1) : new e00(-9223372036854775807L, position + j4, 0);
                }
                j5 = jB;
                if (100000 + j5 > j) {
                    return new e00(-9223372036854775807L, position + ((long) i2), 0);
                }
                j4 = i2;
            }
            y05Var.N(i3);
            j3 = i3;
        }
        return j5 != j2 ? new e00(j5, position + j3, -2) : e00.d;
    }

    public void b0(String str, h98 h98Var) {
        Map map = (Map) this.z;
        if (map.containsKey(str)) {
            p70.s(pa3.n(new StringBuilder(str.length() + 59), "LifecycleCallback with tag ", str, " already added to this fragment."));
            return;
        }
        map.put(str, h98Var);
        if (this.y > 0) {
            new nm5(Looper.getMainLooper(), 5).post(new cr0(11, this, h98Var, str, false));
        }
    }

    public void c() {
        zp0 zp0Var;
        ImageView imageView = (ImageView) this.z;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            zl1.a(drawable);
        }
        if (drawable == null || (zp0Var = (zp0) this.A) == null) {
            return;
        }
        tf.e(drawable, zp0Var, imageView.getDrawableState());
    }

    public void c0(Bundle bundle) {
        this.y = 1;
        this.A = bundle;
        for (Map.Entry entry : ((Map) this.z).entrySet()) {
            ((h98) entry.getValue()).c(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    public Map d(byte[] bArr) {
        return ((MediaDrm) this.A).queryKeyStatus(bArr);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007a */
    /* JADX WARN: Code duplicated, block: B:49:0x000c */
    public void d0(int i, int i2, Intent intent) {
        for (h98 h98Var : ((Map) this.z).values()) {
            AtomicReference atomicReference = h98Var.z;
            AtomicReference atomicReference2 = h98Var.z;
            c98 c98Var = (c98) atomicReference.get();
            if (i != 1) {
                if (i == 2) {
                    int iB = h98Var.B.b(h98Var.a(), wo2.a);
                    if (iB == 0) {
                        atomicReference2.set(null);
                        h98Var.i();
                    } else if (c98Var == null || (c98Var.b.y == 18 && iB == 18)) {
                    }
                }
                if (c98Var != null) {
                    xp0 xp0Var = c98Var.b;
                    int i3 = c98Var.a;
                    atomicReference2.set(null);
                    h98Var.h(xp0Var, i3);
                }
            } else if (i2 == -1) {
                atomicReference2.set(null);
                h98Var.i();
            } else if (i2 == 0) {
                if (c98Var != null) {
                    xp0 xp0Var2 = new xp0(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c98Var.b.toString());
                    int i4 = c98Var.a;
                    atomicReference2.set(null);
                    h98Var.h(xp0Var2, i4);
                }
            } else if (c98Var != null) {
                xp0 xp0Var3 = c98Var.b;
                int i5 = c98Var.a;
                atomicReference2.set(null);
                h98Var.h(xp0Var3, i5);
            }
        }
    }

    public void e() {
        y05 y05Var = (y05) this.A;
        byte[] bArr = sq7.b;
        y05Var.getClass();
        y05Var.L(bArr, bArr.length);
    }

    public void e0(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : ((Map) this.z).entrySet()) {
            Bundle bundle2 = new Bundle();
            c98 c98Var = (c98) ((h98) entry.getValue()).z.get();
            if (c98Var != null) {
                xp0 xp0Var = c98Var.b;
                bundle2.putBoolean("resolving_error", true);
                bundle2.putInt("failed_client_id", c98Var.a);
                bundle2.putInt("failed_status", xp0Var.y);
                bundle2.putParcelable("failed_resolution", xp0Var.z);
            }
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    public dx1 f() {
        MediaDrm.ProvisionRequest provisionRequest = ((MediaDrm) this.A).getProvisionRequest();
        return new dx1(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    public l06 h(boolean z) {
        h33 h33Var;
        h33 h33Var2;
        if (z && (h33Var2 = (h33) this.A) != null) {
            throw h33Var2.a();
        }
        l06 l06VarF = l06.f(this.y, (Object[]) this.z, this);
        if (!z || (h33Var = (h33) this.A) == null) {
            return l06VarF;
        }
        throw h33Var.a();
    }

    public i33 i() {
        return h(false);
    }

    public i33 j() {
        return h(true);
    }

    public void m(bs0 bs0Var) {
        for (f94 f94Var : (CopyOnWriteArrayList) this.A) {
            sq7.S(f94Var.a, new j03(bs0Var, 16, f94Var.b));
        }
    }

    public void n(final r21 r21Var) {
        ((MediaDrm) this.A).setOnEventListener(new MediaDrm.OnEventListener(this) { // from class: pi2
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                j9 j9Var = ((k81) r21Var.x).x;
                j9Var.getClass();
                j9Var.obtainMessage(i, bArr).sendToTarget();
            }
        });
    }

    public oi2 o(byte[] bArr) {
        UUID uuid = (UUID) this.z;
        if (Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, a90.c)) {
            uuid = a90.b;
        }
        return new oi2(uuid, bArr);
    }

    public void onSuccess(Object obj) {
        l74 l74Var = ((x74) this.A).g;
        Handler handler = l74Var.l;
        r64 r64Var = (r64) this.z;
        sq7.S(handler, new j03(l74Var, r64Var, new u74(this, this.y, (List) obj, r64Var)));
    }

    public byte[] p() {
        return ((MediaDrm) this.A).openSession();
    }

    public void q(int i, ue2 ue2Var, int i2, Object obj, long j) {
        m(new m60(this, 16, new b64(1, i, ue2Var, i2, obj, sq7.c0(j), -9223372036854775807L)));
    }

    public void r(byte[] bArr, byte[] bArr2) {
        ((MediaDrm) this.A).restoreKeys(bArr, bArr2);
    }

    public Object s(int i) {
        SparseArray sparseArray = (SparseArray) this.z;
        if (this.y == -1) {
            this.y = 0;
        }
        while (true) {
            int i2 = this.y;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.y--;
        }
        while (this.y < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.y + 1)) {
            this.y++;
        }
        return sparseArray.valueAt(this.y);
    }

    public void t(byte[] bArr) {
        ((MediaDrm) this.A).closeSession(bArr);
    }

    public String toString() {
        switch (this.x) {
            case 9:
                return z();
            case 17:
                StringBuilder sb = new StringBuilder();
                if (((vg5) this.z) == vg5.y) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.y);
                sb.append(' ');
                sb.append((String) this.A);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public byte[] u(byte[] bArr, byte[] bArr2) {
        if (a90.c.equals((UUID) this.z) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(sq7.q(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                q40.m("ClearKeyUtil", "Failed to adjust response data: ".concat(sq7.q(bArr2)), e);
            }
        }
        return ((MediaDrm) this.A).provideKeyResponse(bArr, bArr2);
    }

    public synchronized int v() {
        return ((LinkedHashMap) this.A).size();
    }

    public void w(byte[] bArr) throws DeniedByServerException {
        ((MediaDrm) this.A).provideProvisionResponse(bArr);
    }

    public synchronized ArrayList x(js jsVar) {
        ArrayList arrayList;
        arrayList = new ArrayList(((LinkedHashMap) this.A).entrySet().size());
        for (Map.Entry entry : ((LinkedHashMap) this.A).entrySet()) {
            if (jsVar.apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x00ab */
    /* JADX WARN: Code duplicated, block: B:123:0x00b0 */
    /* JADX WARN: Code duplicated, block: B:29:0x0094 */
    /* JADX WARN: Code duplicated, block: B:31:0x00a5 */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad */
    /* JADX WARN: Code duplicated, block: B:78:0x01ad */
    /* JADX WARN: Code duplicated, block: B:99:0x021e */
    public cx1 y(byte[] bArr, List list, int i, HashMap map) throws NotProvisionedException {
        byte[] bArr2;
        String str;
        int i2;
        qm1 qm1Var;
        qm1 qm1Var2;
        mr8 mr8VarO;
        int i3;
        byte[] bArrP;
        mr8 mr8VarO2;
        UUID uuid = (UUID) this.z;
        qm1 qm1Var3 = null;
        if (list != null) {
            if (!a90.d.equals(uuid)) {
                qm1Var = (qm1) list.get(0);
            } else if (Build.VERSION.SDK_INT < 28 || list.size() <= 1) {
                i2 = 0;
                while (true) {
                    if (i2 < list.size()) {
                        qm1Var = (qm1) list.get(0);
                        break;
                    }
                    qm1Var2 = (qm1) list.get(i2);
                    byte[] bArr3 = qm1Var2.B;
                    bArr3.getClass();
                    mr8VarO = bj2.o(bArr3);
                    if (mr8VarO == null) {
                        i3 = -1;
                    } else {
                        i3 = mr8VarO.a;
                    }
                    if (i3 == 1) {
                        qm1Var = qm1Var2;
                        break;
                    }
                    i2++;
                }
            } else {
                qm1 qm1Var4 = (qm1) list.get(0);
                int i4 = 0;
                int length = 0;
                while (true) {
                    if (i4 < list.size()) {
                        qm1 qm1Var5 = (qm1) list.get(i4);
                        byte[] bArr4 = qm1Var5.B;
                        bArr4.getClass();
                        if (Objects.equals(qm1Var5.A, qm1Var4.A) && Objects.equals(qm1Var5.z, qm1Var4.z) && bj2.o(bArr4) != null) {
                            length += bArr4.length;
                            i4++;
                        } else {
                            i2 = 0;
                            while (true) {
                                if (i2 < list.size()) {
                                    qm1Var = (qm1) list.get(0);
                                    break;
                                }
                                qm1Var2 = (qm1) list.get(i2);
                                byte[] bArr5 = qm1Var2.B;
                                bArr5.getClass();
                                mr8VarO = bj2.o(bArr5);
                                if (mr8VarO == null) {
                                    i3 = -1;
                                } else {
                                    i3 = mr8VarO.a;
                                }
                                if (i3 == 1) {
                                    qm1Var = qm1Var2;
                                    break;
                                }
                                i2++;
                            }
                        }
                    } else {
                        byte[] bArr6 = new byte[length];
                        int i5 = 0;
                        for (int i6 = 0; i6 < list.size(); i6++) {
                            byte[] bArr7 = ((qm1) list.get(i6)).B;
                            bArr7.getClass();
                            int length2 = bArr7.length;
                            System.arraycopy(bArr7, 0, bArr6, i5, length2);
                            i5 += length2;
                        }
                        qm1Var = new qm1(qm1Var4.y, qm1Var4.z, qm1Var4.A, bArr6);
                    }
                }
            }
            byte[] bArrC = qm1Var.B;
            bArrC.getClass();
            UUID uuid2 = a90.e;
            if (uuid2.equals(uuid)) {
                byte[] bArrP2 = bj2.p(uuid, bArrC);
                if (bArrP2 != null) {
                    bArrC = bArrP2;
                }
                y05 y05Var = new y05(bArrC);
                int iO = y05Var.o();
                short sQ = y05Var.q();
                short sQ2 = y05Var.q();
                if (sQ == 1 && sQ2 == 1) {
                    short sQ3 = y05Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String strY = y05Var.y(sQ3, charset);
                    if (!strY.contains("<LA_URL>")) {
                        int iIndexOf = strY.indexOf("</DATA>");
                        if (iIndexOf == -1) {
                            q40.I("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str2 = strY.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strY.substring(iIndexOf);
                        int i7 = iO + 52;
                        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i7);
                        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferAllocate.putInt(i7);
                        byteBufferAllocate.putShort(sQ);
                        byteBufferAllocate.putShort(sQ2);
                        byteBufferAllocate.putShort((short) (str2.length() * 2));
                        byteBufferAllocate.put(str2.getBytes(charset));
                        bArrC = byteBufferAllocate.array();
                    }
                } else {
                    q40.u("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArrC = bj2.c(uuid2, null, bArrC);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, a90.c) && (mr8VarO2 = bj2.o(bArrC)) != null) {
                bArrC = bj2.c(a90.b, (UUID[]) mr8VarO2.d, (byte[]) mr8VarO2.c);
            }
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str3 = Build.MODEL;
                if ((!"AFTB".equals(str3) && !"AFTS".equals(str3) && !"AFTM".equals(str3) && !"AFTT".equals(str3)) || (bArrP = bj2.p(uuid, bArrC)) == null) {
                    bArrP = bArrC;
                }
            } else {
                bArrP = bArrC;
            }
            String str4 = qm1Var.A;
            str = (i8 < 26 && a90.c.equals(uuid) && ("video/mp4".equals(str4) || "audio/mp4".equals(str4))) ? "cenc" : str4;
            bArr2 = bArrP;
            qm1Var3 = qm1Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = ((MediaDrm) this.A).getKeyRequest(bArr, bArr2, str, i, map);
        byte[] data = keyRequest.getData();
        if (a90.c.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = sq7.q(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            defaultUrl = "";
        } else if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
            String propertyString = ((MediaDrm) this.A).getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                defaultUrl = "";
            }
        }
        if (TextUtils.isEmpty(defaultUrl) && qm1Var3 != null) {
            String str5 = qm1Var3.z;
            if (!TextUtils.isEmpty(str5)) {
                defaultUrl = str5;
            }
        }
        keyRequest.getRequestType();
        return new cx1(defaultUrl, data);
    }

    public String z() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.y + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.z)[i2];
            if (obj instanceof pj6) {
                pj6 pj6Var = (pj6) obj;
                boolean zD = t73.d(pj6Var.k(), w17.s);
                int[] iArr = (int[]) this.A;
                if (!zD) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(pj6Var.e(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.A)[i2]);
                    sb.append("]");
                }
            } else if (obj != to4.F) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public void g(Throwable th) {
    }

    public /* synthetic */ qi2(Object obj, int i, Serializable serializable, int i2) {
        this.x = i2;
        this.z = obj;
        this.y = i;
        this.A = serializable;
    }

    public qi2() {
        this.x = 20;
        this.z = Collections.synchronizedMap(new ok(0));
        this.y = 0;
    }

    public /* synthetic */ qi2(int i, byte b) {
        this.x = i;
    }

    public qi2(no2 no2Var) {
        this.x = 4;
        this.A = new LinkedHashMap();
        this.y = 0;
        this.z = no2Var;
    }

    public qi2(p76 p76Var) {
        this.x = 14;
        this.z = new WeakReference(p76Var);
        this.y = 1;
        this.A = new LinkedHashMap();
    }

    public qi2(ImageView imageView) {
        this.x = 2;
        this.y = 0;
        this.z = imageView;
    }

    public qi2(a66 a66Var) {
        this.x = 15;
        this.z = new SparseArray();
        this.A = a66Var;
        this.y = -1;
    }

    public qi2(Shader shader, ColorStateList colorStateList, int i) {
        this.x = 3;
        this.z = shader;
        this.A = colorStateList;
        this.y = i;
    }

    public qi2(int i, qb7 qb7Var) {
        this.x = 18;
        this.y = i;
        this.z = qb7Var;
        this.A = new y05();
    }

    public qi2(t21 t21Var) {
        this.x = 5;
        y81 y81Var = new y81();
        y81Var.a = new v60(21);
        this.A = y81Var;
        this.z = t21Var;
        this.y = 1;
    }

    public qi2(UUID uuid) {
        this.x = 0;
        uuid.getClass();
        UUID uuid2 = a90.b;
        t78.f("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.z = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(a90.c)) ? uuid : uuid2);
        this.A = mediaDrm;
        this.y = 1;
        if (a90.d.equals(uuid) && "ASUS_Z00AD".equals(Build.MODEL)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    public qi2(kv6 kv6Var) {
        this.x = 16;
        gf0 gf0Var = gf0.C;
        this.A = kv6Var;
        this.z = gf0Var;
        this.y = Integer.MAX_VALUE;
    }

    public qi2(CopyOnWriteArrayList copyOnWriteArrayList, int i, z84 z84Var) {
        this.x = 13;
        this.A = copyOnWriteArrayList;
        this.y = i;
        this.z = z84Var;
    }

    public qi2(int i) {
        this.x = 8;
        this.z = new Object[i * 2];
        this.y = 0;
    }

    public qi2(ep2 ep2Var) {
        this.x = 6;
        this.A = lq7.M(150, new z98(16, this));
        this.z = ep2Var;
    }

    public qi2(x74 x74Var, r64 r64Var, int i) {
        this.x = 12;
        this.A = x74Var;
        this.z = r64Var;
        this.y = i;
    }
}
