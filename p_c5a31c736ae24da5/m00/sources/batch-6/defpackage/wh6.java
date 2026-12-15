package defpackage;

import android.content.SharedPreferences;
import android.os.Trace;
import android.preference.PreferenceManager;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.securestore.SecureStoreOptions;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableEntryException;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.BadPaddingException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lwh6;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-secure-store_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class wh6 extends hf4 {
    public final to4 a = new to4(13);
    public KeyStore b;
    public k66 c;
    public wq6 d;

    public static final Object a(wh6 wh6Var, String str, SecureStoreOptions secureStoreOptions, i47 i47Var) {
        SharedPreferences sharedPreferencesH = wh6Var.h();
        if (sharedPreferencesH.contains(b(str, secureStoreOptions.getKeychainService()))) {
            return wh6Var.i(str, sharedPreferencesH, secureStoreOptions, i47Var);
        }
        if (sharedPreferencesH.contains(str)) {
            return wh6Var.i(str, sharedPreferencesH, secureStoreOptions, i47Var);
        }
        return null;
    }

    public static String b(String str, String str2) {
        return bv0.i(str2, "-", str);
    }

    public static void k(JSONObject jSONObject, SharedPreferences sharedPreferences, String str, boolean z, String str2) throws JSONException, q68 {
        jSONObject.put("usesKeystoreSuffix", true);
        jSONObject.put("keystoreAlias", str2);
        jSONObject.put("requireAuthentication", z);
        String string = jSONObject.toString();
        string.getClass();
        if (string.length() == 0) {
            throw new q68(dr0.j("Could not JSON-encode the encrypted item for SecureStore - the string ", string, " is null or empty"), str, str2, null);
        }
        sharedPreferences.edit().putString(str, string).commit();
    }

    public final void c(String str, SecureStoreOptions secureStoreOptions) throws od1 {
        SharedPreferences sharedPreferencesH = h();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(g());
        defaultSharedPreferences.getClass();
        String strB = b(str, secureStoreOptions.getKeychainService());
        str.getClass();
        boolean zCommit = sharedPreferencesH.edit().remove(strB).remove(str).commit();
        boolean zCommit2 = defaultSharedPreferences.edit().remove(str).commit();
        if (!zCommit || !zCommit2) {
            throw new od1("Could not delete the item from SecureStore", str, secureStoreOptions.getKeychainService(), null);
        }
    }

    public final KeyStore.Entry d(Class cls, sk3 sk3Var, SecureStoreOptions secureStoreOptions, boolean z) throws NoSuchAlgorithmException, bl3, KeyStoreException, UnrecoverableEntryException {
        String strD = sk3Var.d(secureStoreOptions, z);
        KeyStore keyStore = this.b;
        if (keyStore == null) {
            t73.J("keyStore");
            throw null;
        }
        if (!keyStore.containsAlias(strD)) {
            return null;
        }
        KeyStore keyStore2 = this.b;
        if (keyStore2 == null) {
            t73.J("keyStore");
            throw null;
        }
        KeyStore.Entry entry = keyStore2.getEntry(strD, null);
        if (!cls.isInstance(entry)) {
            throw new bl3(pa3.l("The entry for the keystore alias \"", strD, "\" is not a ", cls.getSimpleName()));
        }
        KeyStore.Entry entry2 = (KeyStore.Entry) cls.cast(entry);
        if (entry2 != null) {
            return entry2;
        }
        throw new bl3(dr0.j("The entry for the keystore alias \"", strD, "\" couldn't be cast to the correct class"));
    }

    public final mf4 definition() {
        Object z46Var;
        Object z46Var2;
        Object z46Var3;
        Object z46Var4;
        Object z46Var5;
        Object z46Var6;
        Object z46Var7;
        Object z46Var8;
        Object z46Var9;
        Object z46Var10;
        Object z46Var11;
        Object z46Var12;
        String str;
        im imVar;
        j30 j30Var;
        bv0.u(".ModuleDefinition", "[ExpoModulesCore] ", getClass());
        try {
            lf4 lf4Var = new lf4(this, false);
            LinkedHashMap linkedHashMap = ((ru4) lf4Var).d;
            ih7 ih7Var = ((ru4) lf4Var).a;
            lf4Var.l = "ExpoSecureStore";
            em emVarA = lf4Var.a("setValueWithKeyAsync");
            String str2 = emVarA.a;
            ih7 ih7Var2 = emVarA.b;
            Map map = od.a;
            kd kdVar = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar == null) {
                try {
                    z46Var = new lh7(q40.H(kz4.j), ld4.O);
                } catch (Throwable th) {
                    z46Var = new z46(th);
                }
                if (z46Var instanceof z46) {
                    z46Var = null;
                }
                lh7 lh7VarG = (lh7) z46Var;
                if (lh7VarG == null) {
                    lh7VarG = x78.G(iz5.b(String.class));
                }
                kdVar = new kd(lh7VarG, ih7Var2);
            }
            kd kdVar2 = kdVar;
            Map map2 = od.a;
            kd kdVar3 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar3 == null) {
                try {
                    z46Var2 = new lh7(q40.H(kz4.j), ld4.P);
                } catch (Throwable th2) {
                    z46Var2 = new z46(th2);
                }
                if (z46Var2 instanceof z46) {
                    z46Var2 = null;
                }
                lh7 lh7VarG2 = (lh7) z46Var2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.b(String.class));
                }
                kdVar3 = new kd(lh7VarG2, ih7Var2);
            }
            kd kdVar4 = kdVar3;
            Map map3 = od.a;
            kd kdVar5 = (kd) od.a.get(new Pair(iz5.a.b(SecureStoreOptions.class), Boolean.FALSE));
            if (kdVar5 == null) {
                try {
                    z46Var3 = new lh7(q40.H(kz4.a(SecureStoreOptions.class, false, xh6.a)), ld4.Q);
                } catch (Throwable th3) {
                    z46Var3 = new z46(th3);
                }
                if (z46Var3 instanceof z46) {
                    z46Var3 = null;
                }
                lh7 lh7VarG3 = (lh7) z46Var3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.d(SecureStoreOptions.class));
                }
                kdVar5 = new kd(lh7VarG3, ih7Var2);
            }
            emVarA.c = new f47(str2, new kd[]{kdVar2, kdVar4, kdVar5}, new sh6(null, this, 0));
            em emVarA2 = lf4Var.a("getValueWithKeyAsync");
            String str3 = emVarA2.a;
            ih7 ih7Var3 = emVarA2.b;
            Map map4 = od.a;
            kd kdVar6 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar6 == null) {
                try {
                    z46Var4 = new lh7(q40.H(kz4.i), ld4.R);
                } catch (Throwable th4) {
                    z46Var4 = new z46(th4);
                }
                if (z46Var4 instanceof z46) {
                    z46Var4 = null;
                }
                lh7 lh7VarG4 = (lh7) z46Var4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(String.class));
                }
                kdVar6 = new kd(lh7VarG4, ih7Var3);
            }
            kd kdVar7 = kdVar6;
            Map map5 = od.a;
            kd kdVar8 = (kd) od.a.get(new Pair(iz5.a.b(SecureStoreOptions.class), Boolean.FALSE));
            if (kdVar8 == null) {
                try {
                    z46Var5 = new lh7(q40.H(kz4.a(SecureStoreOptions.class, false, xh6.a)), ld4.S);
                } catch (Throwable th5) {
                    z46Var5 = new z46(th5);
                }
                if (z46Var5 instanceof z46) {
                    z46Var5 = null;
                }
                lh7 lh7VarG5 = (lh7) z46Var5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(SecureStoreOptions.class));
                }
                kdVar8 = new kd(lh7VarG5, ih7Var3);
            }
            emVarA2.c = new f47(str3, new kd[]{kdVar7, kdVar8}, new sh6(null, this, 1));
            Map map6 = od.a;
            kd kdVar9 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar9 == null) {
                try {
                    z46Var6 = new lh7(q40.H(kz4.j), ld4.T);
                } catch (Throwable th6) {
                    z46Var6 = new z46(th6);
                }
                if (z46Var6 instanceof z46) {
                    z46Var6 = null;
                }
                lh7 lh7VarG6 = (lh7) z46Var6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(String.class));
                }
                kdVar9 = new kd(lh7VarG6, ih7Var);
            }
            kd kdVar10 = kdVar9;
            Map map7 = od.a;
            kd kdVar11 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.TRUE));
            if (kdVar11 == null) {
                try {
                    z46Var7 = new lh7(q40.H(kz4.j), ld4.U);
                } catch (Throwable th7) {
                    z46Var7 = new z46(th7);
                }
                if (z46Var7 instanceof z46) {
                    z46Var7 = null;
                }
                lh7 lh7VarG7 = (lh7) z46Var7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.b(String.class));
                }
                kdVar11 = new kd(lh7VarG7, ih7Var);
            }
            kd kdVar12 = kdVar11;
            Map map8 = od.a;
            kd kdVar13 = (kd) od.a.get(new Pair(iz5.a.b(SecureStoreOptions.class), Boolean.FALSE));
            if (kdVar13 == null) {
                try {
                    z46Var8 = new lh7(q40.H(kz4.a(SecureStoreOptions.class, false, xh6.a)), ld4.V);
                } catch (Throwable th8) {
                    z46Var8 = new z46(th8);
                }
                if (z46Var8 instanceof z46) {
                    z46Var8 = null;
                }
                lh7 lh7VarG8 = (lh7) z46Var8;
                if (lh7VarG8 == null) {
                    lh7VarG8 = x78.G(iz5.d(SecureStoreOptions.class));
                }
                kdVar13 = new kd(lh7VarG8, ih7Var);
            }
            kd[] kdVarArr = {kdVar10, kdVar12, kdVar13};
            LinkedHashMap linkedHashMap2 = j56.a;
            h56 h56Var = (h56) linkedHashMap2.get(Unit.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Unit.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Unit.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                linkedHashMap2.put(Unit.class, h56Var2);
                h56Var = h56Var2;
            }
            linkedHashMap.put("setValueWithKeySync", new u47("setValueWithKeySync", kdVarArr, h56Var, new rh6(this, 1)));
            Map map9 = od.a;
            kd kdVar14 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar14 == null) {
                try {
                    z46Var9 = new lh7(q40.H(kz4.i), ld4.W);
                } catch (Throwable th9) {
                    z46Var9 = new z46(th9);
                }
                if (z46Var9 instanceof z46) {
                    z46Var9 = null;
                }
                lh7 lh7VarG9 = (lh7) z46Var9;
                if (lh7VarG9 == null) {
                    lh7VarG9 = x78.G(iz5.d(String.class));
                }
                kdVar14 = new kd(lh7VarG9, ih7Var);
            }
            kd kdVar15 = kdVar14;
            Map map10 = od.a;
            kd kdVar16 = (kd) od.a.get(new Pair(iz5.a.b(SecureStoreOptions.class), Boolean.FALSE));
            if (kdVar16 == null) {
                try {
                    z46Var10 = new lh7(q40.H(kz4.a(SecureStoreOptions.class, false, xh6.a)), ld4.X);
                } catch (Throwable th10) {
                    z46Var10 = new z46(th10);
                }
                if (z46Var10 instanceof z46) {
                    z46Var10 = null;
                }
                lh7 lh7VarG10 = (lh7) z46Var10;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.d(SecureStoreOptions.class));
                }
                kdVar16 = new kd(lh7VarG10, ih7Var);
            }
            kd[] kdVarArr2 = {kdVar15, kdVar16};
            LinkedHashMap linkedHashMap3 = j56.a;
            h56 h56Var3 = (h56) linkedHashMap3.get(String.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(String.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(String.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                linkedHashMap3.put(String.class, h56Var4);
                h56Var3 = h56Var4;
            }
            linkedHashMap.put("getValueWithKeySync", new u47("getValueWithKeySync", kdVarArr2, h56Var3, new rh6(this, 2)));
            Map map11 = od.a;
            kd kdVar17 = (kd) od.a.get(new Pair(iz5.a.b(String.class), Boolean.FALSE));
            if (kdVar17 == null) {
                try {
                    z46Var11 = new lh7(q40.H(kz4.i), ld4.M);
                } catch (Throwable th11) {
                    z46Var11 = new z46(th11);
                }
                if (z46Var11 instanceof z46) {
                    z46Var11 = null;
                }
                lh7 lh7VarG11 = (lh7) z46Var11;
                if (lh7VarG11 == null) {
                    lh7VarG11 = x78.G(iz5.d(String.class));
                }
                kdVar17 = new kd(lh7VarG11, ih7Var);
            }
            kd kdVar18 = kdVar17;
            Map map12 = od.a;
            kd kdVar19 = (kd) od.a.get(new Pair(iz5.a.b(SecureStoreOptions.class), Boolean.FALSE));
            if (kdVar19 == null) {
                try {
                    z46Var12 = new lh7(q40.H(kz4.a(SecureStoreOptions.class, false, xh6.a)), ld4.N);
                } catch (Throwable th12) {
                    z46Var12 = new z46(th12);
                }
                if (z46Var12 instanceof z46) {
                    z46Var12 = null;
                }
                lh7 lh7VarG12 = (lh7) z46Var12;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(SecureStoreOptions.class));
                }
                kdVar19 = new kd(lh7VarG12, ih7Var);
            }
            kd[] kdVarArr3 = {kdVar18, kdVar19};
            rh6 rh6Var = new rh6(this, 0);
            if (Unit.class.equals(Integer.TYPE)) {
                j30Var = new j30("deleteValueWithKeyAsync", kdVarArr3, rh6Var, false, 3);
                imVar = j30Var;
                str = "deleteValueWithKeyAsync";
            } else if (Unit.class.equals(Boolean.TYPE)) {
                j30Var = new j30("deleteValueWithKeyAsync", kdVarArr3, rh6Var, false, 0);
                imVar = j30Var;
                str = "deleteValueWithKeyAsync";
            } else if (Unit.class.equals(Double.TYPE)) {
                j30Var = new j30("deleteValueWithKeyAsync", kdVarArr3, rh6Var, false, 1);
                imVar = j30Var;
                str = "deleteValueWithKeyAsync";
            } else if (Unit.class.equals(Float.TYPE)) {
                j30Var = new j30("deleteValueWithKeyAsync", kdVarArr3, rh6Var, false, 2);
                imVar = j30Var;
                str = "deleteValueWithKeyAsync";
            } else if (Unit.class.equals(String.class)) {
                str = "deleteValueWithKeyAsync";
                imVar = new j30("deleteValueWithKeyAsync", kdVarArr3, rh6Var, false, 4);
            } else {
                str = "deleteValueWithKeyAsync";
                imVar = new im(str, kdVarArr3, rh6Var, 1);
            }
            ((ru4) lf4Var).f.put(str, imVar);
            kd[] kdVarArr4 = new kd[0];
            LinkedHashMap linkedHashMap4 = j56.a;
            h56 h56Var5 = (h56) linkedHashMap4.get(Object.class);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(Object.class);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(Object.class, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                linkedHashMap4.put(Object.class, h56Var6);
                h56Var5 = h56Var6;
            }
            linkedHashMap.put("canUseBiometricAuthentication", new u47("canUseBiometricAuthentication", kdVarArr4, h56Var5, new rh6(this, 3)));
            LinkedHashMap linkedHashMap5 = lf4Var.n;
            fv1 fv1Var = fv1.x;
            linkedHashMap5.put(fv1Var, new fz(fv1Var, new th6(0, this)));
            mf4 mf4VarM = lf4Var.m();
            Trace.endSection();
            return mf4VarM;
        } catch (Throwable th13) {
            Trace.endSection();
            throw th13;
        }
    }

    public final KeyStore.Entry e(Class cls, sk3 sk3Var, SecureStoreOptions secureStoreOptions, boolean z, boolean z2) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        if (z2) {
            return d(cls, sk3Var, secureStoreOptions, z);
        }
        String strB = sk3Var.b(secureStoreOptions);
        KeyStore keyStore = this.b;
        if (keyStore == null) {
            t73.J("keyStore");
            throw null;
        }
        if (keyStore.containsAlias(sk3Var.b(secureStoreOptions))) {
            KeyStore keyStore2 = this.b;
            if (keyStore2 == null) {
                t73.J("keyStore");
                throw null;
            }
            KeyStore.Entry entry = keyStore2.getEntry(strB, null);
            if (cls.isInstance(entry)) {
                return (KeyStore.Entry) cls.cast(entry);
            }
        }
        return null;
    }

    public final KeyStore.Entry f(sk3 sk3Var, SecureStoreOptions secureStoreOptions, boolean z) throws NoSuchAlgorithmException, bl3, KeyStoreException, UnrecoverableEntryException {
        KeyStore.Entry entryD = d(KeyStore.SecretKeyEntry.class, sk3Var, secureStoreOptions, z);
        if (entryD != null) {
            return entryD;
        }
        if (z) {
            wq6 wq6Var = this.d;
            if (wq6Var == null) {
                t73.J("authenticationHelper");
                throw null;
            }
            wq6Var.a();
        }
        KeyStore keyStore = this.b;
        if (keyStore != null) {
            return sk3Var.c(keyStore, secureStoreOptions);
        }
        t73.J("keyStore");
        throw null;
    }

    public final ReactApplicationContext g() {
        ReactApplicationContext reactApplicationContextF = getAppContext().b.f();
        if (reactApplicationContextF != null) {
            return reactApplicationContextF;
        }
        of7.o();
        return null;
    }

    public final SharedPreferences h() {
        SharedPreferences sharedPreferences = g().getSharedPreferences("SecureStore", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v7, types: [wh6] */
    public final Object i(String str, SharedPreferences sharedPreferences, SecureStoreOptions secureStoreOptions, tt0 tt0Var) throws CodedException {
        uh6 uh6Var;
        Object obj;
        Exception e;
        GeneralSecurityException e2;
        SecureStoreOptions secureStoreOptions2;
        wh6 wh6Var;
        String str2 = str;
        if (tt0Var instanceof uh6) {
            uh6Var = (uh6) tt0Var;
            int i = uh6Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                uh6Var.B = i - Integer.MIN_VALUE;
            } else {
                uh6Var = new uh6(this, tt0Var);
            }
        } else {
            uh6Var = new uh6(this, tt0Var);
        }
        uh6 uh6Var2 = uh6Var;
        Object obj2 = uh6Var2.z;
        int i2 = uh6Var2.B;
        try {
            try {
                if (i2 == 0) {
                    tn2.C(obj2);
                    String strB = b(str2, secureStoreOptions.getKeychainService());
                    String string = sharedPreferences.getString(str2, null);
                    String string2 = sharedPreferences.getString(strB, null);
                    if (string2 != null) {
                        string = string2;
                    }
                    if (string == null) {
                        return null;
                    }
                    try {
                        ?? jSONObject = new JSONObject(string);
                        String strOptString = jSONObject.optString("scheme");
                        strOptString.getClass();
                        if (strOptString.length() <= 0) {
                            strOptString = null;
                        }
                        if (strOptString == null) {
                            throw new n61(dr0.i("Could not find the encryption scheme used for key: ", str2), str2, secureStoreOptions.getKeychainService(), null);
                        }
                        boolean zOptBoolean = jSONObject.optBoolean("requireAuthentication", false);
                        boolean zOptBoolean2 = jSONObject.optBoolean("usesKeystoreSuffix", false);
                        try {
                            try {
                                boolean zEquals = strOptString.equals("aes");
                                ov0 ov0Var = ov0.x;
                                try {
                                    try {
                                        if (zEquals) {
                                            try {
                                                secureStoreOptions2 = secureStoreOptions;
                                                try {
                                                    KeyStore.SecretKeyEntry secretKeyEntry = (KeyStore.SecretKeyEntry) e(KeyStore.SecretKeyEntry.class, this.a, secureStoreOptions2, zOptBoolean, zOptBoolean2);
                                                    if (secretKeyEntry == null) {
                                                        try {
                                                            Log.w("ExpoSecureStore", "An entry was found for key " + str2 + " under keychain " + secureStoreOptions2.getKeychainService() + ", but there is no corresponding KeyStore key. This situation occurs when the app is reinstalled. The value will be removed to avoid future errors. Returning null");
                                                            c(str2, secureStoreOptions2);
                                                            return null;
                                                        } catch (BadPaddingException unused) {
                                                            wh6Var = this;
                                                            Log.w("ExpoSecureStore", dr0.k("Failed to decrypt the entry for ", str2, " under keychain ", secureStoreOptions2.getKeychainService(), ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null."));
                                                            wh6Var.c(str2, secureStoreOptions2);
                                                            return null;
                                                        } catch (GeneralSecurityException e3) {
                                                            e2 = e3;
                                                            throw new n61(e2.getMessage(), str2, secureStoreOptions2.getKeychainService(), e2);
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            throw new n61(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                                        }
                                                    }
                                                    to4 to4Var = this.a;
                                                    wq6 wq6Var = this.d;
                                                    if (wq6Var == null) {
                                                        t73.J("authenticationHelper");
                                                        throw null;
                                                    }
                                                    uh6Var2.x = str2;
                                                    uh6Var2.y = secureStoreOptions2;
                                                    uh6Var2.B = 1;
                                                    strOptString = str2;
                                                    try {
                                                        Object objQ = to4Var.q(strOptString, jSONObject, secretKeyEntry, secureStoreOptions2, wq6Var, uh6Var2);
                                                        if (objQ != ov0Var) {
                                                            return objQ;
                                                        }
                                                    } catch (BadPaddingException unused2) {
                                                        str2 = strOptString;
                                                        secureStoreOptions2 = secureStoreOptions;
                                                        wh6Var = this;
                                                        Log.w("ExpoSecureStore", dr0.k("Failed to decrypt the entry for ", str2, " under keychain ", secureStoreOptions2.getKeychainService(), ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null."));
                                                        wh6Var.c(str2, secureStoreOptions2);
                                                        return null;
                                                    }
                                                } catch (BadPaddingException unused3) {
                                                }
                                            } catch (BadPaddingException unused4) {
                                                secureStoreOptions2 = secureStoreOptions;
                                                wh6Var = this;
                                            }
                                        } else {
                                            try {
                                                try {
                                                    if (!strOptString.equals("hybrid")) {
                                                        obj = null;
                                                        try {
                                                            throw new n61("The item for key " + str2 + " in SecureStore has an unknown encoding scheme " + strOptString, str2, secureStoreOptions.getKeychainService(), null);
                                                        } catch (KeyPermanentlyInvalidatedException unused5) {
                                                            Log.w("ExpoSecureStore", "The requested key has been permanently invalidated. Returning null");
                                                            return obj;
                                                        }
                                                    }
                                                    k66 k66Var = this.c;
                                                    if (k66Var == null) {
                                                        t73.J("hybridAESEncryptor");
                                                        throw null;
                                                    }
                                                    jSONObject = this;
                                                    KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) e(KeyStore.PrivateKeyEntry.class, k66Var, secureStoreOptions, zOptBoolean, zOptBoolean2);
                                                    if (privateKeyEntry == null) {
                                                        return null;
                                                    }
                                                    k66 k66Var2 = jSONObject.c;
                                                    if (k66Var2 == 0) {
                                                        t73.J("hybridAESEncryptor");
                                                        throw null;
                                                    }
                                                    wq6 wq6Var2 = jSONObject.d;
                                                    if (wq6Var2 == null) {
                                                        t73.J("authenticationHelper");
                                                        throw null;
                                                    }
                                                    uh6Var2.x = str2;
                                                    uh6Var2.y = secureStoreOptions;
                                                    uh6Var2.B = 2;
                                                    strOptString = str2;
                                                    try {
                                                        Object objP = k66Var2.p(strOptString, jSONObject, privateKeyEntry, secureStoreOptions, wq6Var2, uh6Var2);
                                                        if (objP != ov0Var) {
                                                            return objP;
                                                        }
                                                    } catch (BadPaddingException unused6) {
                                                        str2 = strOptString;
                                                    }
                                                    secureStoreOptions2 = secureStoreOptions;
                                                    wh6Var = jSONObject;
                                                    Log.w("ExpoSecureStore", dr0.k("Failed to decrypt the entry for ", str2, " under keychain ", secureStoreOptions2.getKeychainService(), ". The entry in shared preferences is out of sync with the keystore. It will be removed, returning null."));
                                                    wh6Var.c(str2, secureStoreOptions2);
                                                    return null;
                                                } catch (BadPaddingException unused7) {
                                                }
                                            } catch (KeyPermanentlyInvalidatedException unused8) {
                                                obj = null;
                                            }
                                        }
                                        return ov0Var;
                                    } catch (KeyPermanentlyInvalidatedException unused9) {
                                        obj = null;
                                    }
                                } catch (GeneralSecurityException e5) {
                                    e2 = e5;
                                    str2 = strOptString;
                                    secureStoreOptions2 = secureStoreOptions;
                                    throw new n61(e2.getMessage(), str2, secureStoreOptions2.getKeychainService(), e2);
                                } catch (Exception e6) {
                                    e = e6;
                                    str2 = strOptString;
                                    secureStoreOptions2 = secureStoreOptions;
                                    throw new n61(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                                }
                            } catch (BadPaddingException unused10) {
                                jSONObject = this;
                            }
                        } catch (GeneralSecurityException e7) {
                            e2 = e7;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (JSONException e9) {
                        throw new n61(dr0.i("Could not parse the encrypted JSON item in SecureStore: ", e9.getMessage()), str2, secureStoreOptions.getKeychainService(), e9);
                    }
                } else {
                    if (i2 != 1 && i2 != 2) {
                        a66.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    SecureStoreOptions secureStoreOptions3 = uh6Var2.y;
                    String str3 = uh6Var2.x;
                    try {
                        tn2.C(obj2);
                        return obj2;
                    } catch (BadPaddingException unused11) {
                        wh6Var = this;
                        str2 = str3;
                        secureStoreOptions2 = secureStoreOptions3;
                    } catch (GeneralSecurityException e10) {
                        e2 = e10;
                        str2 = str3;
                        secureStoreOptions2 = secureStoreOptions3;
                        throw new n61(e2.getMessage(), str2, secureStoreOptions2.getKeychainService(), e2);
                    } catch (Exception e11) {
                        e = e11;
                        str2 = str3;
                        secureStoreOptions2 = secureStoreOptions3;
                        throw new n61(e.getMessage(), str2, secureStoreOptions2.getKeychainService(), e);
                    }
                }
            } catch (CodedException e12) {
                throw e12;
            }
        } catch (KeyPermanentlyInvalidatedException unused12) {
            obj = null;
        }
    }

    public final void j(String str, String str2) throws KeyStoreException {
        KeyStore keyStore = this.b;
        if (keyStore == null) {
            t73.J("keyStore");
            throw null;
        }
        keyStore.deleteEntry(str);
        SharedPreferences sharedPreferencesH = h();
        Map<String, ?> all = sharedPreferencesH.getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            String str3 = value instanceof String ? (String) value : null;
            if (str3 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    String strOptString = jSONObject.optString("keystoreAlias");
                    if (strOptString != null && jSONObject.optBoolean("requireAuthentication", false) && t73.d(str2, strOptString)) {
                        sharedPreferencesH.edit().remove(key).apply();
                        Log.w("ExpoSecureStore", "Removing entry: " + key + " due to the encryption key being deleted");
                    }
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ff */
    /* JADX WARN: Code duplicated, block: B:77:0x0152 */
    /* JADX WARN: Code duplicated, block: B:82:0x0174 */
    /* JADX WARN: Code duplicated, block: B:8:0x001c */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016e, code lost:
    
        if (l(r4, r5, r6, true, r7) == r11) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(java.lang.String r15, java.lang.String r16, expo.modules.securestore.SecureStoreOptions r17, boolean r18, tt0 r19) throws expo.modules.kotlin.exception.CodedException {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh6.l(java.lang.String, java.lang.String, expo.modules.securestore.SecureStoreOptions, boolean, tt0):java.lang.Object");
    }
}
