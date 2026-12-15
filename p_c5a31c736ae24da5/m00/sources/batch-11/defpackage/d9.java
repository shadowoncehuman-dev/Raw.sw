package defpackage;

import android.util.Base64;
import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.enums.KeyEncoding;
import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.crypto.aes.objects.SealedData;
import expo.modules.crypto.aes.records.CiphertextOptions;
import expo.modules.crypto.aes.records.DecryptOptions;
import expo.modules.crypto.aes.records.EncryptOptions;
import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.types.Either;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ld9;", "Lhf4;", "<init>", "()V", "Lmf4;", "definition", "()Lmf4;", "expo-crypto_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d9 extends hf4 {
    public final z47 a = new z47(new u7(1));

    public static byte[] a(Either either) {
        jz5 jz5Var = iz5.a;
        jz5Var.b(byte[].class);
        either.getClass();
        if (either.b(0)) {
            jz5Var.b(byte[].class);
            return (byte[]) either.a(0);
        }
        jz5Var.b(String.class);
        byte[] bArrDecode = Base64.decode((String) either.a(1), 2);
        bArrDecode.getClass();
        return bArrDecode;
    }

    public final mf4 definition() {
        Object objF;
        kd kdVar;
        Object objF2;
        Object objF3;
        tw j30Var;
        Object objF4;
        kd kdVar2;
        Object objF5;
        kd kdVar3;
        Object objF6;
        tw j30Var2;
        Object objF7;
        kd kdVar4;
        ih0 ih0Var;
        im j30Var3;
        im imVar;
        Object objF8;
        Class cls;
        Throwable th;
        Class cls2;
        Class cls3;
        Object objF9;
        kd kdVar5;
        Class cls4;
        Object objF10;
        tw j30Var4;
        im j30Var5;
        im imVar2;
        Object objF11;
        Object objF12;
        kd kdVar6;
        tw j30Var6;
        Class cls5;
        Object objF13;
        kd kdVar7;
        Throwable th2;
        ih0 ih0Var2;
        Class cls6;
        Object objF14;
        kd kdVar8;
        Object objF15;
        kd kdVar9;
        Object objF16;
        kd kdVar10;
        Throwable th3;
        Class cls7;
        Object objF17;
        Object objF18;
        kd kdVar11;
        Class cls8;
        Object objF19;
        Object obj;
        tw j30Var7;
        tw j30Var8;
        Object objF20;
        kd kdVar12;
        tw j30Var9;
        Object objF21;
        kd kdVar13;
        tw j30Var10;
        Object objF22;
        kd kdVar14;
        Throwable th4;
        Class cls9;
        Object objF23;
        tw j30Var11;
        Object objF24;
        Object objF25;
        Object objF26;
        Object objF27;
        Class cls10 = Integer.TYPE;
        xq7.f("[ExpoModulesCore] ".concat(d9.class + ".ModuleDefinition"));
        try {
            lf4 lf4Var = new lf4(this);
            lf4Var.k("ExpoCryptoAES");
            ih7 ih7VarH = lf4Var.h();
            Map map = od.a;
            kd kdVar15 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.FALSE));
            if (kdVar15 != null) {
                kdVar = kdVar15;
            } else {
                try {
                    objF = new lh7(q40.H(kz4.b(Either.class, false, Arrays.asList(kz4.a(byte[].class, false, null), kz4.i))), c9.y);
                } catch (Throwable th5) {
                    objF = tn2.f(th5);
                }
                if (a56.b(objF)) {
                    objF = null;
                }
                lh7 lh7VarG = (lh7) objF;
                if (lh7VarG == null) {
                    lk3 lk3Var = lk3.c;
                    lh7VarG = x78.G(iz5.f(Either.class, ek8.s(iz5.d(byte[].class)), ek8.s(iz5.d(String.class))));
                }
                kdVar = new kd(lh7VarG, ih7VarH);
            }
            Map map2 = od.a;
            kd kdVar16 = (kd) od.a().get(new Pair(iz5.a(EncryptionKey.class), Boolean.FALSE));
            if (kdVar16 == null) {
                try {
                    objF2 = new lh7(q40.H(kz4.a(EncryptionKey.class, false, null)), c9.z);
                } catch (Throwable th6) {
                    objF2 = tn2.f(th6);
                }
                if (a56.b(objF2)) {
                    objF2 = null;
                }
                lh7 lh7VarG2 = (lh7) objF2;
                if (lh7VarG2 == null) {
                    lh7VarG2 = x78.G(iz5.d(EncryptionKey.class));
                }
                kdVar16 = new kd(lh7VarG2, ih7VarH);
            }
            kd kdVar17 = kdVar16;
            Map map3 = od.a;
            kd kdVar18 = (kd) od.a().get(new Pair(iz5.a(EncryptOptions.class), Boolean.TRUE));
            if (kdVar18 == null) {
                try {
                    objF3 = new lh7(q40.H(kz4.a(EncryptOptions.class, true, bs1.a)), c9.A);
                } catch (Throwable th7) {
                    objF3 = tn2.f(th7);
                }
                if (a56.b(objF3)) {
                    objF3 = null;
                }
                lh7 lh7VarG3 = (lh7) objF3;
                if (lh7VarG3 == null) {
                    lh7VarG3 = x78.G(iz5.b(EncryptOptions.class));
                }
                kdVar18 = new kd(lh7VarG3, ih7VarH);
            }
            kd[] kdVarArr = {kdVar, kdVar17, kdVar18};
            c1 c1Var = new c1(6, this);
            boolean zD = t73.d(SealedData.class, cls10);
            Class cls11 = Float.TYPE;
            Class cls12 = Double.TYPE;
            Class cls13 = Boolean.TYPE;
            if (zD) {
                j30Var = new j30("encryptAsync", kdVarArr, c1Var, 3);
            } else if (t73.d(SealedData.class, cls13)) {
                j30Var = new j30("encryptAsync", kdVarArr, c1Var, 0);
            } else if (t73.d(SealedData.class, cls12)) {
                j30Var = new j30("encryptAsync", kdVarArr, c1Var, 1);
            } else if (t73.d(SealedData.class, cls11)) {
                j30Var = new j30("encryptAsync", kdVarArr, c1Var, 2);
            } else {
                j30Var = t73.d(SealedData.class, String.class) ? new j30("encryptAsync", kdVarArr, c1Var, 4) : new im("encryptAsync", kdVarArr, c1Var, 1);
            }
            lf4Var.f().put("encryptAsync", j30Var);
            ih7 ih7VarH2 = lf4Var.h();
            Map map4 = od.a;
            kd kdVar19 = (kd) od.a().get(new Pair(iz5.a(SealedData.class), Boolean.FALSE));
            if (kdVar19 != null) {
                kdVar2 = kdVar19;
            } else {
                try {
                    objF4 = new lh7(q40.H(kz4.a(SealedData.class, false, null)), c9.B);
                } catch (Throwable th8) {
                    objF4 = tn2.f(th8);
                }
                if (a56.b(objF4)) {
                    objF4 = null;
                }
                lh7 lh7VarG4 = (lh7) objF4;
                if (lh7VarG4 == null) {
                    lh7VarG4 = x78.G(iz5.d(SealedData.class));
                }
                kdVar2 = new kd(lh7VarG4, ih7VarH2);
            }
            Map map5 = od.a;
            kd kdVar20 = (kd) od.a().get(new Pair(iz5.a(EncryptionKey.class), Boolean.FALSE));
            if (kdVar20 != null) {
                kdVar3 = kdVar20;
            } else {
                try {
                    objF5 = new lh7(q40.H(kz4.a(EncryptionKey.class, false, null)), c9.C);
                } catch (Throwable th9) {
                    objF5 = tn2.f(th9);
                }
                if (a56.b(objF5)) {
                    objF5 = null;
                }
                lh7 lh7VarG5 = (lh7) objF5;
                if (lh7VarG5 == null) {
                    lh7VarG5 = x78.G(iz5.d(EncryptionKey.class));
                }
                kdVar3 = new kd(lh7VarG5, ih7VarH2);
            }
            Map map6 = od.a;
            kd kdVar21 = (kd) od.a().get(new Pair(iz5.a(DecryptOptions.class), Boolean.TRUE));
            if (kdVar21 == null) {
                try {
                    objF6 = new lh7(q40.H(kz4.a(DecryptOptions.class, true, o61.a)), c9.D);
                } catch (Throwable th10) {
                    objF6 = tn2.f(th10);
                }
                if (a56.b(objF6)) {
                    objF6 = null;
                }
                lh7 lh7VarG6 = (lh7) objF6;
                if (lh7VarG6 == null) {
                    lh7VarG6 = x78.G(iz5.b(DecryptOptions.class));
                }
                kdVar21 = new kd(lh7VarG6, ih7VarH2);
            }
            kd[] kdVarArr2 = {kdVar2, kdVar3, kdVar21};
            st6 st6Var = new st6(12, this);
            if (t73.d(Object.class, cls10)) {
                j30Var2 = new j30("decryptAsync", kdVarArr2, st6Var, 3);
            } else if (t73.d(Object.class, cls13)) {
                j30Var2 = new j30("decryptAsync", kdVarArr2, st6Var, 0);
            } else if (t73.d(Object.class, cls12)) {
                j30Var2 = new j30("decryptAsync", kdVarArr2, st6Var, 1);
            } else if (t73.d(Object.class, cls11)) {
                j30Var2 = new j30("decryptAsync", kdVarArr2, st6Var, 2);
            } else {
                j30Var2 = t73.d(Object.class, String.class) ? new j30("decryptAsync", kdVarArr2, st6Var, 4) : new im("decryptAsync", kdVarArr2, st6Var, 1);
            }
            lf4Var.f().put("decryptAsync", j30Var2);
            nh3 nh3VarA = iz5.a(EncryptionKey.class);
            hf4 hf4VarP = lf4Var.p();
            if (hf4VarP == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext = hf4VarP.getAppContext();
            Map map7 = od.a;
            kd kdVar22 = (kd) od.a().get(new Pair(iz5.a(EncryptionKey.class), Boolean.FALSE));
            if (kdVar22 != null) {
                kdVar4 = kdVar22;
            } else {
                try {
                    objF7 = new lh7(q40.H(kz4.a(EncryptionKey.class, false, null)), c9.E);
                } catch (Throwable th11) {
                    objF7 = tn2.f(th11);
                }
                if (a56.b(objF7)) {
                    objF7 = null;
                }
                lh7 lh7VarG7 = (lh7) objF7;
                if (lh7VarG7 == null) {
                    lh7VarG7 = x78.G(iz5.d(EncryptionKey.class));
                }
                kdVar4 = new kd(lh7VarG7, null);
            }
            ih0 ih0Var3 = new ih0(appContext, "EncryptionKey", nh3VarA, kdVar4, lf4Var.h());
            LinkedHashMap linkedHashMap = ih0Var3.r;
            kd[] kdVarArr3 = new kd[0];
            h56 h56Var = (h56) j56.a().get(Object.class);
            if (h56Var == null) {
                x93 x93VarS = un2.s(Object.class);
                if (x93VarS == null) {
                    x93VarS = un2.w(Object.class, null);
                }
                h56 h56Var2 = new h56(x93VarS);
                j56.a().put(Object.class, h56Var2);
                h56Var = h56Var2;
            }
            ih0Var3.n(new u47("constructor", kdVarArr3, h56Var, new st6(25)));
            if (t73.d(KeySize.class, cd5.class)) {
                ih0Var = ih0Var3;
                imVar = new im("generate", new kd[0], new ru7(4), 0);
            } else {
                ih0Var = ih0Var3;
                ih7 ih7VarH3 = ih0Var.h();
                Map map8 = od.a;
                kd kdVar23 = (kd) od.a().get(new Pair(iz5.a(KeySize.class), Boolean.TRUE));
                if (kdVar23 == null) {
                    try {
                        objF8 = new lh7(q40.H(kz4.a(KeySize.class, true, null)), c9.W);
                    } catch (Throwable th12) {
                        objF8 = tn2.f(th12);
                    }
                    if (a56.b(objF8)) {
                        objF8 = null;
                    }
                    lh7 lh7VarG8 = (lh7) objF8;
                    if (lh7VarG8 == null) {
                        lh7VarG8 = x78.G(iz5.b(KeySize.class));
                    }
                    kdVar23 = new kd(lh7VarG8, ih7VarH3);
                }
                kd[] kdVarArr4 = {kdVar23};
                st6 st6Var2 = new st6(27);
                if (t73.d(EncryptionKey.class, cls10)) {
                    j30Var3 = new j30("generate", kdVarArr4, st6Var2, 3);
                } else if (t73.d(EncryptionKey.class, cls13)) {
                    j30Var3 = new j30("generate", kdVarArr4, st6Var2, 0);
                } else if (t73.d(EncryptionKey.class, cls12)) {
                    j30Var3 = new j30("generate", kdVarArr4, st6Var2, 1);
                } else if (t73.d(EncryptionKey.class, cls11)) {
                    j30Var3 = new j30("generate", kdVarArr4, st6Var2, 2);
                } else {
                    j30Var3 = t73.d(EncryptionKey.class, String.class) ? new j30("generate", kdVarArr4, st6Var2, 4) : new im("generate", kdVarArr4, st6Var2, 1);
                }
                imVar = j30Var3;
            }
            linkedHashMap.put("generate", imVar);
            ih7 ih7VarH4 = ih0Var.h();
            Map map9 = od.a;
            kd kdVar24 = (kd) od.a().get(new Pair(iz5.a(Either.class), Boolean.FALSE));
            if (kdVar24 != null) {
                cls2 = Object.class;
                cls3 = Either.class;
                cls = byte[].class;
                kdVar5 = kdVar24;
            } else {
                cls = byte[].class;
                try {
                    cls3 = Either.class;
                    try {
                        cls2 = Object.class;
                        try {
                            objF9 = new lh7(q40.H(kz4.b(cls3, false, Arrays.asList(kz4.a(cls, false, null), kz4.i))), c9.X);
                        } catch (Throwable th13) {
                            th = th13;
                            objF9 = tn2.f(th);
                        }
                    } catch (Throwable th14) {
                        th = th14;
                        cls2 = Object.class;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    cls2 = Object.class;
                    cls3 = Either.class;
                }
                if (a56.b(objF9)) {
                    objF9 = null;
                }
                lh7 lh7VarG9 = (lh7) objF9;
                if (lh7VarG9 == null) {
                    lk3 lk3Var2 = lk3.c;
                    lh7VarG9 = x78.G(iz5.f(cls3, ek8.s(iz5.d(cls)), ek8.s(iz5.d(String.class))));
                }
                kdVar5 = new kd(lh7VarG9, ih7VarH4);
            }
            Map map10 = od.a;
            Class cls14 = cls3;
            kd kdVar25 = (kd) od.a().get(new Pair(iz5.a(KeyEncoding.class), Boolean.TRUE));
            if (kdVar25 != null) {
                cls4 = KeyEncoding.class;
            } else {
                cls4 = KeyEncoding.class;
                try {
                    objF10 = new lh7(q40.H(kz4.a(cls4, true, null)), c9.Y);
                } catch (Throwable th16) {
                    objF10 = tn2.f(th16);
                }
                if (a56.b(objF10)) {
                    objF10 = null;
                }
                lh7 lh7VarG10 = (lh7) objF10;
                if (lh7VarG10 == null) {
                    lh7VarG10 = x78.G(iz5.b(cls4));
                }
                kdVar25 = new kd(lh7VarG10, ih7VarH4);
            }
            kd[] kdVarArr5 = {kdVar5, kdVar25};
            st6 st6Var3 = new st6(28);
            if (t73.d(EncryptionKey.class, cls10)) {
                j30Var4 = new j30("import", kdVarArr5, st6Var3, 3);
            } else if (t73.d(EncryptionKey.class, cls13)) {
                j30Var4 = new j30("import", kdVarArr5, st6Var3, 0);
            } else if (t73.d(EncryptionKey.class, cls12)) {
                j30Var4 = new j30("import", kdVarArr5, st6Var3, 1);
            } else if (t73.d(EncryptionKey.class, cls11)) {
                j30Var4 = new j30("import", kdVarArr5, st6Var3, 2);
            } else {
                j30Var4 = t73.d(EncryptionKey.class, String.class) ? new j30("import", kdVarArr5, st6Var3, 4) : new im("import", kdVarArr5, st6Var3, 1);
            }
            linkedHashMap.put("import", j30Var4);
            if (t73.d(EncryptionKey.class, cd5.class)) {
                imVar2 = new im("bytes", new kd[0], new ru7(3), 0);
            } else {
                ih7 ih7VarH5 = ih0Var.h();
                Map map11 = od.a;
                kd kdVar26 = (kd) od.a().get(new Pair(iz5.a(EncryptionKey.class), Boolean.FALSE));
                if (kdVar26 == null) {
                    try {
                        objF11 = new lh7(q40.H(kz4.a(EncryptionKey.class, false, null)), c9.T);
                    } catch (Throwable th17) {
                        objF11 = tn2.f(th17);
                    }
                    if (a56.b(objF11)) {
                        objF11 = null;
                    }
                    lh7 lh7VarG11 = (lh7) objF11;
                    if (lh7VarG11 == null) {
                        lh7VarG11 = x78.G(iz5.d(EncryptionKey.class));
                    }
                    kdVar26 = new kd(lh7VarG11, ih7VarH5);
                }
                kd[] kdVarArr6 = {kdVar26};
                st6 st6Var4 = new st6(23);
                if (t73.d(cls, cls10)) {
                    j30Var5 = new j30("bytes", kdVarArr6, st6Var4, 3);
                } else if (t73.d(cls, cls13)) {
                    j30Var5 = new j30("bytes", kdVarArr6, st6Var4, 0);
                } else if (t73.d(cls, cls12)) {
                    j30Var5 = new j30("bytes", kdVarArr6, st6Var4, 1);
                } else if (t73.d(cls, cls11)) {
                    j30Var5 = new j30("bytes", kdVarArr6, st6Var4, 2);
                } else {
                    j30Var5 = t73.d(cls, String.class) ? new j30("bytes", kdVarArr6, st6Var4, 4) : new im("bytes", kdVarArr6, st6Var4, 1);
                }
                imVar2 = j30Var5;
            }
            ih0Var.f().put("bytes", imVar2);
            ih7 ih7VarH6 = ih0Var.h();
            Map map12 = od.a;
            kd kdVar27 = (kd) od.a().get(new Pair(iz5.a(EncryptionKey.class), Boolean.FALSE));
            if (kdVar27 != null) {
                kdVar6 = kdVar27;
            } else {
                try {
                    objF12 = new lh7(q40.H(kz4.a(EncryptionKey.class, false, null)), c9.U);
                } catch (Throwable th18) {
                    objF12 = tn2.f(th18);
                }
                if (a56.b(objF12)) {
                    objF12 = null;
                }
                lh7 lh7VarG12 = (lh7) objF12;
                if (lh7VarG12 == null) {
                    lh7VarG12 = x78.G(iz5.d(EncryptionKey.class));
                }
                kdVar6 = new kd(lh7VarG12, ih7VarH6);
            }
            Map map13 = od.a;
            kd kdVar28 = (kd) od.a().get(new Pair(iz5.a(cls4), Boolean.FALSE));
            if (kdVar28 == null) {
                try {
                    objF27 = new lh7(q40.H(kz4.a(cls4, false, null)), c9.V);
                } catch (Throwable th19) {
                    objF27 = tn2.f(th19);
                }
                if (a56.b(objF27)) {
                    objF27 = null;
                }
                lh7 lh7VarG13 = (lh7) objF27;
                if (lh7VarG13 == null) {
                    lh7VarG13 = x78.G(iz5.d(cls4));
                }
                kdVar28 = new kd(lh7VarG13, ih7VarH6);
            }
            kd[] kdVarArr7 = {kdVar6, kdVar28};
            st6 st6Var5 = new st6(24);
            if (t73.d(String.class, cls10)) {
                j30Var6 = new j30("encoded", kdVarArr7, st6Var5, 3);
            } else if (t73.d(String.class, cls13)) {
                j30Var6 = new j30("encoded", kdVarArr7, st6Var5, 0);
            } else if (t73.d(String.class, cls12)) {
                j30Var6 = new j30("encoded", kdVarArr7, st6Var5, 1);
            } else if (t73.d(String.class, cls11)) {
                j30Var6 = new j30("encoded", kdVarArr7, st6Var5, 2);
            } else {
                j30Var6 = t73.d(String.class, String.class) ? new j30("encoded", kdVarArr7, st6Var5, 4) : new im("encoded", kdVarArr7, st6Var5, 1);
            }
            ih0Var.f().put("encoded", j30Var6);
            qd5 qd5Var = new qd5(ih0Var.m().a(), "size");
            kd[] kdVarArr8 = {new kd(qd5Var.c())};
            h56 h56Var3 = (h56) j56.a().get(KeySize.class);
            if (h56Var3 == null) {
                x93 x93VarS2 = un2.s(KeySize.class);
                if (x93VarS2 == null) {
                    x93VarS2 = un2.w(KeySize.class, null);
                }
                h56 h56Var4 = new h56(x93VarS2);
                j56.a().put(KeySize.class, h56Var4);
                h56Var3 = h56Var4;
            }
            u47 u47Var = new u47("get", kdVarArr8, h56Var3, new st6(26));
            u47Var.f(qd5Var.c());
            u47Var.e();
            qd5Var.a(u47Var);
            ih0Var.i().put("size", qd5Var);
            lf4Var.n().add(ih0Var.l());
            nh3 nh3VarA2 = iz5.a(SealedData.class);
            hf4 hf4VarP2 = lf4Var.p();
            if (hf4VarP2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            mh appContext2 = hf4VarP2.getAppContext();
            Map map14 = od.a;
            kd kdVar29 = (kd) od.a().get(new Pair(iz5.a(SealedData.class), Boolean.FALSE));
            if (kdVar29 != null) {
                kdVar7 = kdVar29;
                cls5 = SealedData.class;
            } else {
                cls5 = SealedData.class;
                try {
                    objF13 = new lh7(q40.H(kz4.a(cls5, false, null)), c9.F);
                } catch (Throwable th20) {
                    objF13 = tn2.f(th20);
                }
                if (a56.b(objF13)) {
                    objF13 = null;
                }
                lh7 lh7VarG14 = (lh7) objF13;
                if (lh7VarG14 == null) {
                    lh7VarG14 = x78.G(iz5.d(cls5));
                }
                kdVar7 = new kd(lh7VarG14, null);
            }
            ih0 ih0Var4 = new ih0(appContext2, "SealedData", nh3VarA2, kdVar7, lf4Var.h());
            LinkedHashMap linkedHashMap2 = ih0Var4.p;
            kd[] kdVarArr9 = new kd[0];
            Class cls15 = cls2;
            h56 h56Var5 = (h56) j56.a().get(cls15);
            if (h56Var5 == null) {
                x93 x93VarS3 = un2.s(cls15);
                if (x93VarS3 == null) {
                    x93VarS3 = un2.w(cls15, null);
                }
                h56 h56Var6 = new h56(x93VarS3);
                j56.a().put(cls15, h56Var6);
                h56Var5 = h56Var6;
            }
            ih0Var4.n(new u47("constructor", kdVarArr9, h56Var5, new st6(17)));
            ih7 ih7VarH7 = ih0Var4.h();
            Map map15 = od.a;
            kd kdVar30 = (kd) od.a().get(new Pair(iz5.a(cls14), Boolean.FALSE));
            if (kdVar30 != null) {
                ih0Var2 = ih0Var4;
                cls6 = cls14;
                kdVar8 = kdVar30;
            } else {
                try {
                    cls6 = cls14;
                    try {
                        ih0Var2 = ih0Var4;
                        try {
                            objF14 = new lh7(q40.H(kz4.b(cls6, false, Arrays.asList(kz4.a(cls, false, null), kz4.i))), c9.O);
                        } catch (Throwable th21) {
                            th2 = th21;
                            objF14 = tn2.f(th2);
                        }
                    } catch (Throwable th22) {
                        th2 = th22;
                        ih0Var2 = ih0Var4;
                    }
                } catch (Throwable th23) {
                    th2 = th23;
                    ih0Var2 = ih0Var4;
                    cls6 = cls14;
                }
                if (a56.b(objF14)) {
                    objF14 = null;
                }
                lh7 lh7VarG15 = (lh7) objF14;
                if (lh7VarG15 == null) {
                    lk3 lk3Var3 = lk3.c;
                    lh7VarG15 = x78.G(iz5.f(cls6, ek8.s(iz5.d(cls)), ek8.s(iz5.d(String.class))));
                }
                kdVar8 = new kd(lh7VarG15, ih7VarH7);
            }
            Map map16 = od.a;
            kd kdVar31 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.FALSE));
            if (kdVar31 != null) {
                kdVar9 = kdVar31;
            } else {
                try {
                    objF15 = new lh7(q40.H(kz4.b(cls6, false, Arrays.asList(kz4.a(cls, false, null), kz4.i))), c9.P);
                } catch (Throwable th24) {
                    objF15 = tn2.f(th24);
                }
                if (a56.b(objF15)) {
                    objF15 = null;
                }
                lh7 lh7VarG16 = (lh7) objF15;
                if (lh7VarG16 == null) {
                    lk3 lk3Var4 = lk3.c;
                    lh7VarG16 = x78.G(iz5.f(cls6, ek8.s(iz5.d(cls)), ek8.s(iz5.d(String.class))));
                }
                kdVar9 = new kd(lh7VarG16, ih7VarH7);
            }
            Map map17 = od.a;
            kd kdVar32 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.TRUE));
            if (kdVar32 == null) {
                try {
                    objF26 = new lh7(q40.H(kz4.b(cls6, true, Arrays.asList(kz4.a(cls, false, null), kz4.a))), c9.Q);
                } catch (Throwable th25) {
                    objF26 = tn2.f(th25);
                }
                if (a56.b(objF26)) {
                    objF26 = null;
                }
                lh7 lh7VarG17 = (lh7) objF26;
                if (lh7VarG17 == null) {
                    lk3 lk3Var5 = lk3.c;
                    lh7VarG17 = x78.G(iz5.c(cls6, ek8.s(iz5.d(cls)), ek8.s(iz5.d(cls10))));
                }
                kdVar32 = new kd(lh7VarG17, ih7VarH7);
            }
            kd[] kdVarArr10 = {kdVar8, kdVar9, kdVar32};
            h56 h56Var7 = (h56) j56.a().get(cls5);
            if (h56Var7 == null) {
                x93 x93VarS4 = un2.s(cls5);
                if (x93VarS4 == null) {
                    x93VarS4 = un2.w(cls5, null);
                }
                h56 h56Var8 = new h56(x93VarS4);
                j56.a().put(cls5, h56Var8);
                h56Var7 = h56Var8;
            }
            linkedHashMap2.put("fromParts", new u47("fromParts", kdVarArr10, h56Var7, new st6(21, this)));
            ih7 ih7VarH8 = ih0Var2.h();
            Map map18 = od.a;
            kd kdVar33 = (kd) od.a().get(new Pair(iz5.a(cls6), Boolean.FALSE));
            if (kdVar33 != null) {
                kdVar10 = kdVar33;
            } else {
                try {
                    objF16 = new lh7(q40.H(kz4.b(cls6, false, Arrays.asList(kz4.a(cls, false, null), kz4.i))), c9.R);
                } catch (Throwable th26) {
                    objF16 = tn2.f(th26);
                }
                if (a56.b(objF16)) {
                    objF16 = null;
                }
                lh7 lh7VarG18 = (lh7) objF16;
                if (lh7VarG18 == null) {
                    lk3 lk3Var6 = lk3.c;
                    lh7VarG18 = x78.G(iz5.f(cls6, ek8.s(iz5.d(cls)), ek8.s(iz5.d(String.class))));
                }
                kdVar10 = new kd(lh7VarG18, ih7VarH8);
            }
            Map map19 = od.a;
            kd kdVar34 = (kd) od.a().get(new Pair(iz5.a(SealedDataConfig.class), Boolean.TRUE));
            if (kdVar34 == null) {
                try {
                    cls7 = SealedDataConfig.class;
                    try {
                        objF17 = new lh7(q40.H(kz4.a(cls7, true, ug6.a)), c9.S);
                    } catch (Throwable th27) {
                        th3 = th27;
                        objF17 = tn2.f(th3);
                    }
                } catch (Throwable th28) {
                    th3 = th28;
                    cls7 = SealedDataConfig.class;
                }
                if (a56.b(objF17)) {
                    objF17 = null;
                }
                lh7 lh7VarG19 = (lh7) objF17;
                if (lh7VarG19 == null) {
                    lh7VarG19 = x78.G(iz5.b(cls7));
                }
                kdVar34 = new kd(lh7VarG19, ih7VarH8);
            }
            kd[] kdVarArr11 = {kdVar10, kdVar34};
            h56 h56Var9 = (h56) j56.a().get(cls5);
            if (h56Var9 == null) {
                x93 x93VarS5 = un2.s(cls5);
                if (x93VarS5 == null) {
                    x93VarS5 = un2.w(cls5, null);
                }
                h56 h56Var10 = new h56(x93VarS5);
                j56.a().put(cls5, h56Var10);
                h56Var9 = h56Var10;
            }
            linkedHashMap2.put("fromCombined", new u47("fromCombined", kdVarArr11, h56Var9, new st6(22, this)));
            ih7 ih7VarH9 = ih0Var2.h();
            Map map20 = od.a;
            kd kdVar35 = (kd) od.a().get(new Pair(iz5.a(cls5), Boolean.FALSE));
            if (kdVar35 != null) {
                kdVar11 = kdVar35;
            } else {
                try {
                    objF18 = new lh7(q40.H(kz4.a(cls5, false, null)), c9.I);
                } catch (Throwable th29) {
                    objF18 = tn2.f(th29);
                }
                if (a56.b(objF18)) {
                    objF18 = null;
                }
                lh7 lh7VarG20 = (lh7) objF18;
                if (lh7VarG20 == null) {
                    lh7VarG20 = x78.G(iz5.d(cls5));
                }
                kdVar11 = new kd(lh7VarG20, ih7VarH9);
            }
            Map map21 = od.a;
            kd kdVar36 = (kd) od.a().get(new Pair(iz5.a(DataFormat.class), Boolean.TRUE));
            if (kdVar36 != null) {
                cls8 = DataFormat.class;
            } else {
                cls8 = DataFormat.class;
                try {
                    objF19 = new lh7(q40.H(kz4.a(cls8, true, null)), c9.J);
                } catch (Throwable th30) {
                    objF19 = tn2.f(th30);
                }
                if (a56.b(objF19)) {
                    objF19 = null;
                }
                lh7 lh7VarG21 = (lh7) objF19;
                if (lh7VarG21 == null) {
                    lh7VarG21 = x78.G(iz5.b(cls8));
                }
                kdVar36 = new kd(lh7VarG21, ih7VarH9);
            }
            kd[] kdVarArr12 = {kdVar11, kdVar36};
            st6 st6Var6 = new st6(14);
            if (t73.d(cls15, cls10)) {
                j30Var8 = new j30("iv", kdVarArr12, st6Var6, 3);
                j30Var7 = j30Var8;
                obj = String.class;
            } else if (t73.d(cls15, cls13)) {
                j30Var8 = new j30("iv", kdVarArr12, st6Var6, 0);
                j30Var7 = j30Var8;
                obj = String.class;
            } else if (t73.d(cls15, cls12)) {
                j30Var8 = new j30("iv", kdVarArr12, st6Var6, 1);
                j30Var7 = j30Var8;
                obj = String.class;
            } else if (t73.d(cls15, cls11)) {
                j30Var8 = new j30("iv", kdVarArr12, st6Var6, 2);
                j30Var7 = j30Var8;
                obj = String.class;
            } else {
                obj = String.class;
                j30Var7 = t73.d(cls15, obj) ? new j30("iv", kdVarArr12, st6Var6, 4) : new im("iv", kdVarArr12, st6Var6, 1);
            }
            ih0Var2.f().put("iv", j30Var7);
            ih7 ih7VarH10 = ih0Var2.h();
            Map map22 = od.a;
            kd kdVar37 = (kd) od.a().get(new Pair(iz5.a(cls5), Boolean.FALSE));
            if (kdVar37 != null) {
                kdVar12 = kdVar37;
            } else {
                try {
                    objF20 = new lh7(q40.H(kz4.a(cls5, false, null)), c9.K);
                } catch (Throwable th31) {
                    objF20 = tn2.f(th31);
                }
                if (a56.b(objF20)) {
                    objF20 = null;
                }
                lh7 lh7VarG22 = (lh7) objF20;
                if (lh7VarG22 == null) {
                    lh7VarG22 = x78.G(iz5.d(cls5));
                }
                kdVar12 = new kd(lh7VarG22, ih7VarH10);
            }
            Map map23 = od.a;
            kd kdVar38 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
            if (kdVar38 == null) {
                try {
                    objF25 = new lh7(q40.H(kz4.a(cls8, true, null)), c9.L);
                } catch (Throwable th32) {
                    objF25 = tn2.f(th32);
                }
                if (a56.b(objF25)) {
                    objF25 = null;
                }
                lh7 lh7VarG23 = (lh7) objF25;
                if (lh7VarG23 == null) {
                    lh7VarG23 = x78.G(iz5.b(cls8));
                }
                kdVar38 = new kd(lh7VarG23, ih7VarH10);
            }
            kd[] kdVarArr13 = {kdVar12, kdVar38};
            st6 st6Var7 = new st6(15);
            if (t73.d(cls15, cls10)) {
                j30Var9 = new j30("tag", kdVarArr13, st6Var7, 3);
            } else if (t73.d(cls15, cls13)) {
                j30Var9 = new j30("tag", kdVarArr13, st6Var7, 0);
            } else if (t73.d(cls15, cls12)) {
                j30Var9 = new j30("tag", kdVarArr13, st6Var7, 1);
            } else if (t73.d(cls15, cls11)) {
                j30Var9 = new j30("tag", kdVarArr13, st6Var7, 2);
            } else {
                j30Var9 = t73.d(cls15, obj) ? new j30("tag", kdVarArr13, st6Var7, 4) : new im("tag", kdVarArr13, st6Var7, 1);
            }
            ih0Var2.f().put("tag", j30Var9);
            ih7 ih7VarH11 = ih0Var2.h();
            Map map24 = od.a;
            kd kdVar39 = (kd) od.a().get(new Pair(iz5.a(cls5), Boolean.FALSE));
            if (kdVar39 != null) {
                kdVar13 = kdVar39;
            } else {
                try {
                    objF21 = new lh7(q40.H(kz4.a(cls5, false, null)), c9.M);
                } catch (Throwable th33) {
                    objF21 = tn2.f(th33);
                }
                if (a56.b(objF21)) {
                    objF21 = null;
                }
                lh7 lh7VarG24 = (lh7) objF21;
                if (lh7VarG24 == null) {
                    lh7VarG24 = x78.G(iz5.d(cls5));
                }
                kdVar13 = new kd(lh7VarG24, ih7VarH11);
            }
            Map map25 = od.a;
            kd kdVar40 = (kd) od.a().get(new Pair(iz5.a(cls8), Boolean.TRUE));
            if (kdVar40 == null) {
                try {
                    objF24 = new lh7(q40.H(kz4.a(cls8, true, null)), c9.N);
                } catch (Throwable th34) {
                    objF24 = tn2.f(th34);
                }
                if (a56.b(objF24)) {
                    objF24 = null;
                }
                lh7 lh7VarG25 = (lh7) objF24;
                if (lh7VarG25 == null) {
                    lh7VarG25 = x78.G(iz5.b(cls8));
                }
                kdVar40 = new kd(lh7VarG25, ih7VarH11);
            }
            kd[] kdVarArr14 = {kdVar13, kdVar40};
            st6 st6Var8 = new st6(16);
            if (t73.d(cls15, cls10)) {
                j30Var10 = new j30("combined", kdVarArr14, st6Var8, 3);
            } else if (t73.d(cls15, cls13)) {
                j30Var10 = new j30("combined", kdVarArr14, st6Var8, 0);
            } else if (t73.d(cls15, cls12)) {
                j30Var10 = new j30("combined", kdVarArr14, st6Var8, 1);
            } else if (t73.d(cls15, cls11)) {
                j30Var10 = new j30("combined", kdVarArr14, st6Var8, 2);
            } else {
                j30Var10 = t73.d(cls15, obj) ? new j30("combined", kdVarArr14, st6Var8, 4) : new im("combined", kdVarArr14, st6Var8, 1);
            }
            ih0Var2.f().put("combined", j30Var10);
            ih7 ih7VarH12 = ih0Var2.h();
            Map map26 = od.a;
            kd kdVar41 = (kd) od.a().get(new Pair(iz5.a(cls5), Boolean.FALSE));
            if (kdVar41 != null) {
                kdVar14 = kdVar41;
            } else {
                try {
                    objF22 = new lh7(q40.H(kz4.a(cls5, false, null)), c9.G);
                } catch (Throwable th35) {
                    objF22 = tn2.f(th35);
                }
                if (a56.b(objF22)) {
                    objF22 = null;
                }
                lh7 lh7VarG26 = (lh7) objF22;
                if (lh7VarG26 == null) {
                    lh7VarG26 = x78.G(iz5.d(cls5));
                }
                kdVar14 = new kd(lh7VarG26, ih7VarH12);
            }
            Map map27 = od.a;
            kd kdVar42 = (kd) od.a().get(new Pair(iz5.a(CiphertextOptions.class), Boolean.TRUE));
            if (kdVar42 == null) {
                try {
                    cls9 = CiphertextOptions.class;
                    try {
                        objF23 = new lh7(q40.H(kz4.a(cls9, true, vg0.a)), c9.H);
                    } catch (Throwable th36) {
                        th4 = th36;
                        objF23 = tn2.f(th4);
                    }
                } catch (Throwable th37) {
                    th4 = th37;
                    cls9 = CiphertextOptions.class;
                }
                if (a56.b(objF23)) {
                    objF23 = null;
                }
                lh7 lh7VarG27 = (lh7) objF23;
                if (lh7VarG27 == null) {
                    lh7VarG27 = x78.G(iz5.b(cls9));
                }
                kdVar42 = new kd(lh7VarG27, ih7VarH12);
            }
            kd[] kdVarArr15 = {kdVar14, kdVar42};
            st6 st6Var9 = new st6(13);
            if (t73.d(cls15, cls10)) {
                j30Var11 = new j30("ciphertext", kdVarArr15, st6Var9, 3);
            } else if (t73.d(cls15, cls13)) {
                j30Var11 = new j30("ciphertext", kdVarArr15, st6Var9, 0);
            } else if (t73.d(cls15, cls12)) {
                j30Var11 = new j30("ciphertext", kdVarArr15, st6Var9, 1);
            } else if (t73.d(cls15, cls11)) {
                j30Var11 = new j30("ciphertext", kdVarArr15, st6Var9, 2);
            } else {
                j30Var11 = t73.d(cls15, obj) ? new j30("ciphertext", kdVarArr15, st6Var9, 4) : new im("ciphertext", kdVarArr15, st6Var9, 1);
            }
            ih0Var2.f().put("ciphertext", j30Var11);
            qd5 qd5Var2 = new qd5(ih0Var2.m().a(), "combinedSize");
            kd[] kdVarArr16 = {new kd(qd5Var2.c())};
            h56 h56Var11 = (h56) j56.a().get(Integer.class);
            if (h56Var11 == null) {
                x93 x93VarS6 = un2.s(Integer.class);
                if (x93VarS6 == null) {
                    x93VarS6 = un2.w(Integer.class, null);
                }
                h56 h56Var12 = new h56(x93VarS6);
                j56.a().put(Integer.class, h56Var12);
                h56Var11 = h56Var12;
            }
            u47 u47Var2 = new u47("get", kdVarArr16, h56Var11, new st6(18));
            u47Var2.f(qd5Var2.c());
            u47Var2.e();
            qd5Var2.a(u47Var2);
            ih0Var2.i().put("combinedSize", qd5Var2);
            qd5 qd5Var3 = new qd5(ih0Var2.m().a(), "ivSize");
            kd[] kdVarArr17 = {new kd(qd5Var3.c())};
            h56 h56Var13 = (h56) j56.a().get(Integer.class);
            if (h56Var13 == null) {
                x93 x93VarS7 = un2.s(Integer.class);
                if (x93VarS7 == null) {
                    x93VarS7 = un2.w(Integer.class, null);
                }
                h56 h56Var14 = new h56(x93VarS7);
                j56.a().put(Integer.class, h56Var14);
                h56Var13 = h56Var14;
            }
            u47 u47Var3 = new u47("get", kdVarArr17, h56Var13, new st6(19));
            u47Var3.f(qd5Var3.c());
            u47Var3.e();
            qd5Var3.a(u47Var3);
            ih0Var2.i().put("ivSize", qd5Var3);
            qd5 qd5Var4 = new qd5(ih0Var2.m().a(), "tagSize");
            kd[] kdVarArr18 = {new kd(qd5Var4.c())};
            h56 h56Var15 = (h56) j56.a().get(Integer.class);
            if (h56Var15 == null) {
                x93 x93VarS8 = un2.s(Integer.class);
                if (x93VarS8 == null) {
                    x93VarS8 = un2.w(Integer.class, null);
                }
                h56 h56Var16 = new h56(x93VarS8);
                j56.a().put(Integer.class, h56Var16);
                h56Var15 = h56Var16;
            }
            u47 u47Var4 = new u47("get", kdVarArr18, h56Var15, new st6(20));
            u47Var4.f(qd5Var4.c());
            u47Var4.e();
            qd5Var4.a(u47Var4);
            ih0Var2.i().put("tagSize", qd5Var4);
            lf4Var.n().add(ih0Var2.l());
            mf4 mf4VarM = lf4Var.m();
            xq7.w();
            return mf4VarM;
        } catch (Throwable th38) {
            xq7.w();
            throw th38;
        }
    }
}
