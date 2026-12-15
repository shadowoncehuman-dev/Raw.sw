package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.components.ComponentRegistrar;
import expo.modules.securestore.SecureStoreOptions;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class to4 implements EventDispatcher, yp6, cs7, x93, f46, sk3, ou4, sr7, q12 {
    public static final /* synthetic */ int K = 0;
    public static to4 y;
    public final /* synthetic */ int x;
    public static final to4 z = new to4(1);
    public static final to4 A = new to4(3);
    public static final to4 B = new to4(4);
    public static final to4 C = new to4(5);
    public static final to4 D = new to4(6);
    public static final to4 E = new to4(7);
    public static final to4 F = new to4(8);
    public static final to4 G = new to4(9);
    public static final to4 H = new to4(10);
    public static final to4 I = new to4(11);
    public static final to4 J = new to4(12);

    public to4() {
        this.x = 15;
        new LinkedHashSet(20);
    }

    public static final void i(String str, w75 w75Var, MotionEvent motionEvent, ArrayList arrayList, EventDispatcher eventDispatcher) {
        int[] iArr = s93.j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int i = ((cd7) it.next()).a;
            d95 d95Var = x75.h;
            eventDispatcher.e(g07.u(str, i, w75Var, motionEvent, null));
        }
    }

    public static final ArrayList j(List list, y75 y75Var, y75 y75Var2, boolean z2) {
        int[] iArr = s93.j;
        ArrayList arrayList = new ArrayList(list);
        if (!z2) {
            boolean z3 = false;
            for (int size = list.size() - 1; -1 < size; size--) {
                View view = ((cd7) list.get(size)).b;
                if (!z3 && !yh7.A(view, y75Var2) && !yh7.A(view, y75Var)) {
                    arrayList.remove(size);
                } else if (!z3 && yh7.A(view, y75Var2)) {
                    z3 = true;
                }
            }
        }
        return arrayList;
    }

    public static final boolean k(List list, y75 y75Var, y75 y75Var2) {
        int[] iArr = s93.j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cd7 cd7Var = (cd7) it.next();
            if (yh7.A(cd7Var.b, y75Var) || yh7.A(cd7Var.b, y75Var2)) {
                return true;
            }
        }
        return false;
    }

    public static final String l(int i) {
        z47 z47Var = z80.c;
        return i == Integer.MAX_VALUE ? "" : String.valueOf(i);
    }

    public static byte[] m(ql qlVar, File file, Context context) throws Exception {
        qlVar.getClass();
        context.getClass();
        if (qlVar.n == null) {
            if (qlVar.o == null || qlVar.p == null) {
                p70.g(dr0.j("Failed to copy embedded asset ", qlVar.a, " from APK assets or resources because not enough information was provided."));
                return null;
            }
            try {
                InputStream inputStreamOpenRawResource = context.getResources().openRawResource(context.getResources().getIdentifier(qlVar.o, qlVar.p, context.getPackageName()));
                try {
                    z47 z47Var = tp7.a;
                    inputStreamOpenRawResource.getClass();
                    byte[] bArrH = tp7.h(inputStreamOpenRawResource, file, null);
                    inputStreamOpenRawResource.close();
                    return bArrH;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        qj8.f(inputStreamOpenRawResource, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.e("to4", pa3.l("Failed to copy resource asset ", qlVar.p, "/", qlVar.n), e);
                throw e;
            }
        }
        try {
            AssetManager assets = context.getAssets();
            String str = qlVar.n;
            str.getClass();
            InputStream inputStreamOpen = assets.open(str);
            try {
                z47 z47Var2 = tp7.a;
                inputStreamOpen.getClass();
                byte[] bArrH2 = tp7.h(inputStreamOpen, file, null);
                inputStreamOpen.close();
                return bArrH2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    qj8.f(inputStreamOpen, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            Log.e("to4", "Failed to copy asset " + qlVar.n, e2);
            throw e2;
        }
    }

    public static xk n(List list, nf4 nf4Var, db5 db5Var) {
        List listB1 = gl0.b1(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB1.iterator();
        while (it.hasNext()) {
            pq0 pq0VarO = o(null, it.next());
            if (pq0VarO != null) {
                arrayList.add(pq0VarO);
            }
        }
        return nf4Var != null ? new vi7(arrayList, nf4Var.g().r(db5Var)) : new xk(arrayList, new c1(11, db5Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [dr1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    public static pq0 o(of4 of4Var, Object obj) {
        if (obj instanceof Byte) {
            return new y80(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new yo6(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new o63(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new ly3(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new of0((Character) obj);
        }
        if (obj instanceof Float) {
            return new o30(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new o30(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new o30((Boolean) obj);
        }
        if (obj instanceof String) {
            return new i17((String) obj);
        }
        if (obj instanceof byte[]) {
            return n(zk.s0((byte[]) obj), of4Var, db5.E);
        }
        boolean z2 = obj instanceof short[];
        ?? S = dr1.x;
        int i = 0;
        if (z2) {
            short[] sArr = (short[]) obj;
            int length = sArr.length;
            if (length != 0) {
                if (length != 1) {
                    S = new ArrayList(sArr.length);
                    int length2 = sArr.length;
                    while (i < length2) {
                        S.add(Short.valueOf(sArr[i]));
                        i++;
                    }
                } else {
                    S = hl0.S(Short.valueOf(sArr[0]));
                }
            }
            return n(S, of4Var, db5.F);
        }
        if (obj instanceof int[]) {
            return n(zk.v0((int[]) obj), of4Var, db5.G);
        }
        if (obj instanceof long[]) {
            return n(zk.w0((long[]) obj), of4Var, db5.I);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int length3 = cArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    S = new ArrayList(cArr.length);
                    int length4 = cArr.length;
                    while (i < length4) {
                        S.add(Character.valueOf(cArr[i]));
                        i++;
                    }
                } else {
                    S = hl0.S(Character.valueOf(cArr[0]));
                }
            }
            return n(S, of4Var, db5.D);
        }
        if (obj instanceof float[]) {
            return n(zk.u0((float[]) obj), of4Var, db5.H);
        }
        if (obj instanceof double[]) {
            return n(zk.t0((double[]) obj), of4Var, db5.J);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new vq4(null);
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        int length5 = zArr.length;
        if (length5 != 0) {
            if (length5 != 1) {
                S = new ArrayList(zArr.length);
                int length6 = zArr.length;
                while (i < length6) {
                    S.add(Boolean.valueOf(zArr[i]));
                    i++;
                }
            } else {
                S = hl0.S(Boolean.valueOf(zArr[0]));
            }
        }
        return n(S, of4Var, db5.C);
    }

    public static byte[] r(e33 e33Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(e33Var.size());
        Iterator it = e33Var.iterator();
        while (it.hasNext()) {
            ly0 ly0Var = (ly0) it.next();
            Bundle bundleB = ly0Var.b();
            Bitmap bitmap = ly0Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                t78.s(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                bundleB.putByteArray(ly0.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(bundleB);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static boolean s(Context context, File file, String str) {
        context.getClass();
        if (str == null) {
            return false;
        }
        ra raVarV = vj8.v(str);
        String str2 = raVarV.a;
        String str3 = raVarV.b;
        String str4 = raVarV.c;
        if (str2 != null) {
            try {
                context.getAssets().open(str2).close();
                return true;
            } catch (IOException unused) {
            }
        } else if (str3 != null && str4 != null && context.getResources().getIdentifier(str4, str3, context.getPackageName()) != 0) {
            return true;
        }
        return new File(file, str).exists();
    }

    public static z80 t(String str) {
        if (str == null) {
            return null;
        }
        try {
            Object value = z80.c.getValue();
            value.getClass();
            String[] strArrSplit = ((Pattern) value).split(str);
            q58.s(Boolean.valueOf(strArrSplit.length == 4));
            q58.s(Boolean.valueOf(t73.d(strArrSplit[0], "bytes")));
            String str2 = strArrSplit[1];
            str2.getClass();
            int i = Integer.parseInt(str2);
            String str3 = strArrSplit[2];
            str3.getClass();
            int i2 = Integer.parseInt(str3);
            String str4 = strArrSplit[3];
            str4.getClass();
            int i3 = Integer.parseInt(str4);
            q58.s(Boolean.valueOf(i2 > i));
            q58.s(Boolean.valueOf(i3 > i2));
            return i2 < i3 - 1 ? new z80(i, i2) : new z80(i, Integer.MAX_VALUE);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1)), e);
        }
    }

    public Object A0(se3 se3Var, float f) {
        switch (this.x) {
            case 4:
                return Float.valueOf(bf3.d(se3Var) * f);
            default:
                int iP = se3Var.p();
                if (iP == 1) {
                    return bf3.b(se3Var, f);
                }
                if (iP == 3) {
                    return bf3.b(se3Var, f);
                }
                if (iP != 7) {
                    p70.s("Cannot convert json to point. Next token is ".concat(pa3.p(iP)));
                    return null;
                }
                PointF pointF = new PointF(((float) se3Var.nextDouble()) * f, ((float) se3Var.nextDouble()) * f);
                while (se3Var.hasNext()) {
                    se3Var.x();
                }
                return pointF;
        }
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                Bundle bundle = (Bundle) obj;
                if (bundle != null) {
                    return un2.U(bundle, E);
                }
                return null;
            default:
                return obj;
        }
    }

    public String b(SecureStoreOptions secureStoreOptions) {
        secureStoreOptions.getClass();
        return dr0.i("AES/GCM/NoPadding:", secureStoreOptions.getKeychainService());
    }

    public KeyStore.Entry c(KeyStore keyStore, SecureStoreOptions secureStoreOptions) throws NoSuchAlgorithmException, KeyStoreException, InvalidAlgorithmParameterException, UnrecoverableEntryException {
        keyStore.getClass();
        secureStoreOptions.getClass();
        String strD = d(secureStoreOptions, secureStoreOptions.getRequireAuthentication());
        KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(strD, 3).setKeySize(256).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setUserAuthenticationRequired(secureStoreOptions.getRequireAuthentication()).build();
        keyGenParameterSpecBuild.getClass();
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", keyStore.getProvider());
        keyGenerator.init(keyGenParameterSpecBuild);
        keyGenerator.generateKey();
        KeyStore.Entry entry = keyStore.getEntry(strD, null);
        KeyStore.SecretKeyEntry secretKeyEntry = entry instanceof KeyStore.SecretKeyEntry ? (KeyStore.SecretKeyEntry) entry : null;
        if (secretKeyEntry != null) {
            return secretKeyEntry;
        }
        throw new UnrecoverableEntryException("Could not retrieve the newly generated secret key entry");
    }

    public String d(SecureStoreOptions secureStoreOptions, boolean z2) {
        secureStoreOptions.getClass();
        return bv0.i(b(secureStoreOptions), ":", z2 ? "keystoreAuthenticated" : "keystoreUnauthenticated");
    }

    public void e(ku1 ku1Var) {
        g12.a("BlackHoleEventDispatcher", "Trying to emit event to JS, but the React instance isn't ready. Event: " + ku1Var.getEventName());
    }

    @Override // defpackage.sr7
    public int g(Object obj) {
        return ((wa4) obj).q();
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.D;
            default:
                return i56.F;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object p(String str, KeyStore.SecretKeyEntry secretKeyEntry, SecureStoreOptions secureStoreOptions, wq6 wq6Var, tt0 tt0Var) throws JSONException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        i iVar;
        GCMParameterSpec gCMParameterSpec;
        if (tt0Var instanceof i) {
            iVar = (i) tt0Var;
            int i = iVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                iVar.B = i - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, tt0Var);
            }
        } else {
            iVar = new i(this, tt0Var);
        }
        Object obj = iVar.z;
        int i2 = iVar.B;
        if (i2 == 0) {
            tn2.C(obj);
            Key secretKey = secretKeyEntry.getSecretKey();
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKey);
            GCMParameterSpec gCMParameterSpec2 = (GCMParameterSpec) cipher.getParameters().getParameterSpec(GCMParameterSpec.class);
            vs vsVar = new vs(secureStoreOptions.getAuthenticationPrompt(), secureStoreOptions.getRequireAuthentication(), secureStoreOptions.getRequireConfirmation());
            iVar.x = str;
            iVar.y = gCMParameterSpec2;
            iVar.B = 1;
            Object objB = wq6Var.b(cipher, vsVar, iVar);
            Object obj2 = ov0.x;
            if (objB == obj2) {
                return obj2;
            }
            gCMParameterSpec = gCMParameterSpec2;
            obj = objB;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            GCMParameterSpec gCMParameterSpec3 = iVar.y;
            String str2 = iVar.x;
            tn2.C(obj);
            gCMParameterSpec = gCMParameterSpec3;
            str = str2;
        }
        Cipher cipher2 = (Cipher) obj;
        gCMParameterSpec.getClass();
        str.getClass();
        cipher2.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = str.getBytes(charset);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(cipher2.doFinal(bytes), 2);
        String strEncodeToString2 = Base64.encodeToString(gCMParameterSpec.getIV(), 2);
        JSONObject jSONObjectPut = new JSONObject().put("ct", strEncodeToString).put("iv", strEncodeToString2).put("tlen", gCMParameterSpec.getTLen());
        jSONObjectPut.getClass();
        return jSONObjectPut;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    public Object q(String str, JSONObject jSONObject, KeyStore.SecretKeyEntry secretKeyEntry, SecureStoreOptions secureStoreOptions, wq6 wq6Var, tt0 tt0Var) throws BadPaddingException, JSONException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, n61, InvalidKeyException, InvalidAlgorithmParameterException {
        j jVar;
        byte[] bArr;
        if (tt0Var instanceof j) {
            jVar = (j) tt0Var;
            int i = jVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                jVar.A = i - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, tt0Var);
            }
        } else {
            jVar = new j(this, tt0Var);
        }
        Object obj = jVar.y;
        int i2 = jVar.A;
        if (i2 == 0) {
            tn2.C(obj);
            String string = jSONObject.getString("ct");
            String string2 = jSONObject.getString("iv");
            int i3 = jSONObject.getInt("tlen");
            byte[] bArrDecode = Base64.decode(string, 0);
            AlgorithmParameterSpec gCMParameterSpec = new GCMParameterSpec(i3, Base64.decode(string2, 0));
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            boolean zOptBoolean = jSONObject.optBoolean("requireAuthentication");
            if (i3 < 96) {
                throw new n61("Authentication tag length must be at least 96 bits long", str, secureStoreOptions.getKeychainService(), null);
            }
            cipher.init(2, secretKeyEntry.getSecretKey(), gCMParameterSpec);
            secureStoreOptions.getClass();
            vs vsVar = new vs(secureStoreOptions.getAuthenticationPrompt(), zOptBoolean, secureStoreOptions.getRequireConfirmation());
            jVar.x = bArrDecode;
            jVar.A = 1;
            Object objB = wq6Var.b(cipher, vsVar, jVar);
            Object obj2 = ov0.x;
            if (objB == obj2) {
                return obj2;
            }
            bArr = bArrDecode;
            obj = objB;
        } else {
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bArr = jVar.x;
            tn2.C(obj);
        }
        byte[] bArrDoFinal = ((Cipher) obj).doFinal(bArr);
        bArrDoFinal.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        return new String(bArrDoFinal, charset);
    }

    public Object t0() {
        return new TreeMap();
    }

    public jj1 u(mi1 mi1Var) {
        oo1 oo1Var = new oo1(mi1Var.a, mi1Var.c, mi1Var.b, mi1Var.h);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        long j = mi1Var.f;
        long j2 = mi1Var.e;
        long j3 = mi1Var.d;
        v40 v40Var = new v40();
        v40Var.a = j2;
        v40Var.b = j3;
        return new jj1(oo1Var, mi1Var.g, v40Var, mi1Var.i, mi1Var.h, executorServiceNewSingleThreadExecutor);
    }

    public List v(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (kn0 kn0Var : componentRegistrar.getComponents()) {
            String str = kn0Var.a;
            if (str != null) {
                kn0Var = new kn0(str, kn0Var.b, kn0Var.c, kn0Var.d, kn0Var.e, new m60(str, 1, kn0Var), kn0Var.g);
            }
            arrayList.add(kn0Var);
        }
        return arrayList;
    }

    public /* synthetic */ to4(int i) {
        this.x = i;
    }

    public void lock() {
    }

    public void unlock() {
    }

    public void a(mu1 mu1Var) {
    }

    @Override // defpackage.q12
    public void f(Object obj) {
    }

    public void h(mu1 mu1Var) {
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        return p36Var;
    }
}
