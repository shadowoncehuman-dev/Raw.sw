package defpackage;

import android.util.Base64;
import expo.modules.crypto.aes.enums.DataFormat;
import expo.modules.crypto.aes.enums.KeyEncoding;
import expo.modules.crypto.aes.enums.KeySize;
import expo.modules.crypto.aes.objects.EncryptionKey;
import expo.modules.crypto.aes.objects.SealedData;
import expo.modules.crypto.aes.records.CiphertextOptions;
import expo.modules.crypto.aes.records.DecryptOptions;
import expo.modules.crypto.aes.records.SealedDataConfig;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.types.Either;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class st6 implements Function1 {
    public final /* synthetic */ int x;
    public static final st6 y = new st6(0);
    public static final st6 z = new st6(1);
    public static final st6 A = new st6(2);
    public static final st6 B = new st6(3);
    public static final st6 C = new st6(4);
    public static final st6 D = new st6(5);
    public static final st6 E = new st6(6);
    public static final st6 F = new st6(7);
    public static final st6 G = new st6(8);
    public static final st6 H = new st6(9);
    public static final st6 I = new st6(10);

    public /* synthetic */ st6(int i) {
        this.x = i;
    }

    /* JADX WARN: Code duplicated, block: B:220:0x058f */
    /* JADX WARN: Code duplicated, block: B:235:0x017a */
    /* JADX WARN: Code duplicated, block: B:236:0x01b3 */
    /* JADX WARN: Code duplicated, block: B:238:0x0149 */
    /* JADX WARN: Code duplicated, block: B:25:0x009b */
    /* JADX WARN: Code duplicated, block: B:38:0x00d7 */
    /* JADX WARN: Code duplicated, block: B:40:0x00db */
    /* JADX WARN: Code duplicated, block: B:42:0x0108 */
    /* JADX WARN: Code duplicated, block: B:43:0x010a */
    /* JADX WARN: Code duplicated, block: B:46:0x011e */
    /* JADX WARN: Code duplicated, block: B:48:0x0125 */
    /* JADX WARN: Code duplicated, block: B:50:0x012f */
    /* JADX WARN: Code duplicated, block: B:55:0x013c */
    /* JADX WARN: Code duplicated, block: B:56:0x013e */
    /* JADX WARN: Code duplicated, block: B:58:0x0144 */
    /* JADX WARN: Code duplicated, block: B:62:0x0160 */
    /* JADX WARN: Code duplicated, block: B:63:0x0162 */
    /* JADX WARN: Code duplicated, block: B:65:0x0165 */
    /* JADX WARN: Code duplicated, block: B:67:0x0177 */
    /* JADX WARN: Code duplicated, block: B:71:0x017e */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6 */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb */
    /* JADX WARN: Code duplicated, block: B:82:0x01bd */
    /* JADX WARN: Code duplicated, block: B:83:0x01c2 */
    public final Object invoke(Object obj) throws se4, CodedException, p61 {
        fb0 fb0VarB;
        String strM;
        Either additionalData;
        ByteBuffer byteBufferWrap;
        byte[] bArrDecode;
        boolean z2;
        long j;
        long jK;
        int i;
        int i2;
        byte[] bArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        byte[] bArr2;
        xt6 xt6Var = null;
        xt6Var = null;
        xt6Var = null;
        boolean z3 = true;
        switch (this.x) {
            case 0:
                fb0 fb0Var = (fb0) obj;
                fb0Var.getClass();
                int i10 = i70.l;
                wp6 wp6Var = (wp6) fb0Var;
                return Boolean.valueOf(gn3.A(wp6Var) && af1.b(wp6Var, new c1(8, wp6Var)) != null);
            case 1:
                fb0 fb0Var2 = (fb0) obj;
                fb0Var2.getClass();
                if (gn3.A(fb0Var2)) {
                    int i11 = j70.l;
                    if (au6.e.contains(fb0Var2.getName()) && (fb0VarB = af1.b(fb0Var2, qc.B)) != null && (strM = zj4.m(fb0VarB)) != null) {
                        xt6Var = au6.b.contains(strM) ? xt6.x : ((zt6) x14.S(au6.d, strM)) == zt6.y ? xt6.z : xt6.y;
                    }
                    z3 = xt6Var != null;
                }
                return Boolean.valueOf(z3);
            case 2:
                wp6 wp6Var2 = (wp6) obj;
                wp6Var2.getClass();
                return wp6Var2;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                rd5 rd5Var = (rd5) obj;
                rd5Var.getClass();
                return rd5Var;
            case 4:
                db0 db0Var = (db0) obj;
                db0Var.getClass();
                return db0Var;
            case 5:
                f51 f51Var = (f51) obj;
                f51Var.getClass();
                return Boolean.valueOf(f51Var instanceof db0);
            case 6:
                f51 f51Var2 = (f51) obj;
                f51Var2.getClass();
                return Boolean.valueOf(!(f51Var2 instanceof as0));
            case 7:
                f51 f51Var3 = (f51) obj;
                f51Var3.getClass();
                List typeParameters = ((db0) f51Var3).getTypeParameters();
                typeParameters.getClass();
                return new cl(1, typeParameters);
            case 8:
                ln7 ln7Var = (ln7) obj;
                ln7Var.getClass();
                li0 li0VarA = ln7Var.L().a();
                return Boolean.valueOf(li0VarA != null && (li0VarA instanceof ai7) && (((ai7) li0VarA).h() instanceof bg1));
            case 9:
                ln7 ln7Var2 = (ln7) obj;
                ln7Var2.getClass();
                li0 li0VarA2 = ln7Var2.L().a();
                if (li0VarA2 == null || (!(li0VarA2 instanceof bg1) && !(li0VarA2 instanceof ai7))) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 10:
                Exception exc = (Exception) obj;
                if (exc == null) {
                    return Unit.INSTANCE;
                }
                throw new CodedException("ERR_UPDATES_READ_LOGS", "There was an error when clearing the expo-updates log file", exc);
            case 11:
                ((bo3) obj).getClass();
                return null;
            case 12:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                DecryptOptions decryptOptions = (DecryptOptions) objArr[2];
                SealedData sealedData = (SealedData) obj2;
                SecretKey secretKey = ((EncryptionKey) obj3).A;
                try {
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    int tagLength = sealedData.z.getTagLength() * 8;
                    ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(sealedData.A, 0, sealedData.z.getIvLength());
                    byteBufferWrap2.getClass();
                    byte[] bArr3 = new byte[byteBufferWrap2.remaining()];
                    byteBufferWrap2.get(bArr3);
                    cipher.init(2, secretKey, new GCMParameterSpec(tagLength, bArr3));
                    if (decryptOptions != null && (additionalData = decryptOptions.getAdditionalData()) != null) {
                        cipher.updateAAD(d9.a(additionalData));
                    }
                    ByteBuffer byteBufferD0 = sealedData.D0();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(cipher.getOutputSize(byteBufferD0.remaining()));
                    cipher.doFinal(byteBufferD0, byteBufferAllocate);
                    byteBufferAllocate.getClass();
                    byte[] bArrArray = byteBufferAllocate.array();
                    bArrArray.getClass();
                    return x78.l(bArrArray, decryptOptions != null ? decryptOptions.getOutput() : null);
                } catch (Throwable th) {
                    throw new p61(dr0.i("AES decryption failed: ", th.getMessage()), th);
                }
            case 13:
                Object[] objArr2 = (Object[]) obj;
                objArr2.getClass();
                Object obj4 = objArr2[0];
                CiphertextOptions ciphertextOptions = (CiphertextOptions) objArr2[1];
                SealedData sealedData2 = (SealedData) obj4;
                if (ciphertextOptions == null) {
                    ciphertextOptions = new CiphertextOptions(false, null, 3, null);
                }
                boolean zComponent1 = ciphertextOptions.component1();
                DataFormat dataFormatComponent2 = ciphertextOptions.component2();
                if (zComponent1) {
                    byteBufferWrap = sealedData2.D0();
                } else {
                    byte[] bArr4 = sealedData2.A;
                    SealedDataConfig sealedDataConfig = sealedData2.z;
                    byteBufferWrap = ByteBuffer.wrap(bArr4, sealedDataConfig.getIvLength(), (sealedData2.A.length - sealedDataConfig.getIvLength()) - sealedDataConfig.getTagLength());
                    byteBufferWrap.getClass();
                }
                byte[] bArr5 = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr5);
                return x78.l(bArr5, dataFormatComponent2);
            case 14:
                Object[] objArr3 = (Object[]) obj;
                objArr3.getClass();
                Object obj5 = objArr3[0];
                DataFormat dataFormat = (DataFormat) objArr3[1];
                SealedData sealedData3 = (SealedData) obj5;
                ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(sealedData3.A, 0, sealedData3.z.getIvLength());
                byteBufferWrap3.getClass();
                byte[] bArr6 = new byte[byteBufferWrap3.remaining()];
                byteBufferWrap3.get(bArr6);
                return x78.l(bArr6, dataFormat);
            case 15:
                Object[] objArr4 = (Object[]) obj;
                objArr4.getClass();
                Object obj6 = objArr4[0];
                DataFormat dataFormat2 = (DataFormat) objArr4[1];
                SealedData sealedData4 = (SealedData) obj6;
                byte[] bArr7 = sealedData4.A;
                int length = bArr7.length;
                SealedDataConfig sealedDataConfig2 = sealedData4.z;
                ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(bArr7, length - sealedDataConfig2.getTagLength(), sealedDataConfig2.getTagLength());
                byteBufferWrap4.getClass();
                byte[] bArr8 = new byte[byteBufferWrap4.remaining()];
                byteBufferWrap4.get(bArr8);
                return x78.l(bArr8, dataFormat2);
            case 16:
                Object[] objArr5 = (Object[]) obj;
                objArr5.getClass();
                Object obj7 = objArr5[0];
                DataFormat dataFormat3 = (DataFormat) objArr5[1];
                ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(((SealedData) obj7).A);
                byteBufferWrap5.getClass();
                byte[] bArrArray2 = byteBufferWrap5.array();
                bArrArray2.getClass();
                return x78.l(bArrArray2, dataFormat3);
            case 17:
                ((Object[]) obj).getClass();
                throw new sv1("SealedData constructor cannot be used directly", null);
            case 18:
                Object[] objArr6 = (Object[]) obj;
                objArr6.getClass();
                return Integer.valueOf(((SealedData) objArr6[0]).A.length);
            case 19:
                Object[] objArr7 = (Object[]) obj;
                objArr7.getClass();
                return Integer.valueOf(((SealedData) objArr7[0]).z.getIvLength());
            case 20:
                Object[] objArr8 = (Object[]) obj;
                objArr8.getClass();
                return Integer.valueOf(((SealedData) objArr8[0]).z.getTagLength());
            case 21:
                Object[] objArr9 = (Object[]) obj;
                objArr9.getClass();
                Object obj8 = objArr9[0];
                Object obj9 = objArr9[1];
                Either either = (Either) objArr9[2];
                byte[] bArrA = d9.a((Either) obj8);
                byte[] bArrA2 = d9.a((Either) obj9);
                if (either != null) {
                    jz5 jz5Var = iz5.a;
                    Class cls = Integer.TYPE;
                    jz5Var.b(cls);
                    if (either.b(1)) {
                        jz5Var.b(cls);
                        return new SealedData(((Number) either.a(1)).intValue(), bArrA, bArrA2);
                    }
                }
                if (either != null) {
                    jz5 jz5Var2 = iz5.a;
                    jz5Var2.b(byte[].class);
                    if (either.b(0)) {
                        jz5Var2.b(byte[].class);
                        byte[] bArr9 = (byte[]) either.a(0);
                        return new SealedData(bArr9.length, bArrA, zk.n0(bArrA2, bArr9));
                    }
                }
                return new SealedData(16, bArrA, bArrA2);
            case 22:
                Object[] objArr10 = (Object[]) obj;
                objArr10.getClass();
                Object obj10 = objArr10[0];
                SealedDataConfig sealedDataConfig3 = (SealedDataConfig) objArr10[1];
                Either either2 = (Either) obj10;
                if (sealedDataConfig3 == null) {
                    sealedDataConfig3 = new SealedDataConfig(0, 0, 3, null);
                }
                return new SealedData(sealedDataConfig3, d9.a(either2));
            case 23:
                Object[] objArr11 = (Object[]) obj;
                objArr11.getClass();
                byte[] encoded = ((EncryptionKey) objArr11[0]).A.getEncoded();
                encoded.getClass();
                return encoded;
            case 24:
                Object[] objArr12 = (Object[]) obj;
                objArr12.getClass();
                Object obj11 = objArr12[0];
                KeyEncoding keyEncoding = (KeyEncoding) objArr12[1];
                byte[] encoded2 = ((EncryptionKey) obj11).A.getEncoded();
                encoded2.getClass();
                keyEncoding.getClass();
                int i12 = w70.a[keyEncoding.ordinal()];
                if (i12 == 1) {
                    return zk.j0(encoded2, "", new ul(4), 30);
                }
                if (i12 != 2) {
                    c82.b();
                    return null;
                }
                String strEncodeToString = Base64.encodeToString(encoded2, 2);
                strEncodeToString.getClass();
                return strEncodeToString;
            case 25:
                ((Object[]) obj).getClass();
                throw new sv1("EncryptionKey constructor cannot be used directly", null);
            case 26:
                Object[] objArr13 = (Object[]) obj;
                objArr13.getClass();
                return ((EncryptionKey) objArr13[0]).z;
            case 27:
                Object[] objArr14 = (Object[]) obj;
                objArr14.getClass();
                KeySize keySize = (KeySize) objArr14[0];
                if (keySize == null) {
                    keySize = KeySize.AES256;
                }
                return new EncryptionKey(keySize);
            case 28:
                Object[] objArr15 = (Object[]) obj;
                objArr15.getClass();
                Object obj12 = objArr15[0];
                KeyEncoding keyEncoding2 = (KeyEncoding) objArr15[1];
                Either either3 = (Either) obj12;
                jz5 jz5Var3 = iz5.a;
                jz5Var3.b(byte[].class);
                either3.getClass();
                if (either3.b(0)) {
                    jz5Var3.b(byte[].class);
                    bArrDecode = (byte[]) either3.a(0);
                } else {
                    jz5Var3.b(String.class);
                    String str = (String) either3.a(1);
                    int i13 = keyEncoding2 == null ? -1 : b9.a[keyEncoding2.ordinal()];
                    if (i13 == -1) {
                        throw new se4("'encoding' argument must be provided for string input");
                    }
                    if (i13 == 1) {
                        bArrDecode = Base64.decode(str, 2);
                    } else {
                        if (i13 != 2) {
                            c82.b();
                            return null;
                        }
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        String strG0 = m17.G0(lowerCase, "0x", lowerCase);
                        hs2 hs2Var = hs2.d;
                        int[] iArr = es2.a;
                        hs2Var.getClass();
                        int length2 = strG0.length();
                        g07.d(0, length2, strG0.length());
                        if (length2 == 0) {
                            bArrDecode = new byte[0];
                        } else {
                            fs2 fs2Var = hs2Var.b;
                            if (fs2Var.a) {
                                if (!fs2Var.b) {
                                    long j2 = length2;
                                    int i14 = (int) (j2 / 2);
                                    if (((long) i14) * 2 != j2) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = new byte[i14];
                                        int i15 = i14 - 1;
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17++) {
                                            bArr2[i17] = es2.e(i16, strG0);
                                            i16 += 2;
                                        }
                                        bArr2[i15] = es2.e(i16, strG0);
                                    }
                                } else if ((length2 & 1) != 0) {
                                    bArr2 = null;
                                } else {
                                    int i18 = length2 >> 1;
                                    bArr2 = new byte[i18];
                                    int i19 = 0;
                                    for (int i20 = 0; i20 < i18; i20++) {
                                        bArr2[i20] = es2.e(i19, strG0);
                                        i19 += 2;
                                    }
                                }
                                if (bArr2 != null) {
                                    bArrDecode = bArr2;
                                } else {
                                    z2 = fs2Var.c;
                                    if (length2 > 0) {
                                        p70.s("Failed requirement.");
                                        return null;
                                    }
                                    long j3 = length2;
                                    long jK2 = es2.k(j3, 4294967294L, 1);
                                    long j4 = j3 - (4294967295L * jK2);
                                    long jK3 = es2.k(j4, 4294967294L, 2);
                                    j = j4 - (4294967296L * jK3);
                                    jK = es2.k(j, 2L, 0);
                                    if (j - (2 * jK) > 0) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    i2 = (int) ((jK3 * 2147483647L) + (jK2 * 2147483647L) + jK + ((long) i));
                                    bArr = new byte[i2];
                                    i3 = 0;
                                    i4 = 0;
                                    i5 = 0;
                                    i6 = 0;
                                    while (i3 < length2) {
                                        if (i5 == Integer.MAX_VALUE) {
                                            if (strG0.charAt(i3) == '\r') {
                                                i9 = i3 + 1;
                                                if (i9 < length2) {
                                                    i3 = i9;
                                                } else {
                                                    i3 = i9;
                                                }
                                            } else {
                                                if (strG0.charAt(i3) == '\n') {
                                                    StringBuilder sbL = d37.l("Expected a new line at index ", i3, ", but was ");
                                                    sbL.append(strG0.charAt(i3));
                                                    throw new NumberFormatException(sbL.toString());
                                                }
                                                i3++;
                                            }
                                            i5 = 0;
                                            i6 = 0;
                                        } else if (i6 == Integer.MAX_VALUE) {
                                            for (i7 = 0; i7 < 2; i7++) {
                                                if (f66.m("  ".charAt(i7), strG0.charAt(i3 + i7), z2)) {
                                                    i8 = 2 + i3;
                                                    if (i8 <= length2) {
                                                        length2 = i8;
                                                    }
                                                    throw new NumberFormatException("Expected group separator \"  \" at index " + i3 + ", but was " + strG0.substring(i3, length2));
                                                }
                                            }
                                            i3 += 2;
                                            i6 = 0;
                                        }
                                        i5++;
                                        i6++;
                                        if (length2 - 2 >= i3) {
                                            es2.h(strG0, i3, length2, "exactly", 2);
                                            throw null;
                                        }
                                        bArr[i4] = es2.e(i3, strG0);
                                        i3 += 2;
                                        i4++;
                                    }
                                    if (i4 == i2) {
                                        bArrDecode = bArr;
                                    } else {
                                        bArrDecode = Arrays.copyOf(bArr, i4);
                                    }
                                }
                            } else {
                                z2 = fs2Var.c;
                                if (length2 > 0) {
                                    p70.s("Failed requirement.");
                                    return null;
                                }
                                long j5 = length2;
                                long jK4 = es2.k(j5, 4294967294L, 1);
                                long j6 = j5 - (4294967295L * jK4);
                                long jK5 = es2.k(j6, 4294967294L, 2);
                                j = j6 - (4294967296L * jK5);
                                jK = es2.k(j, 2L, 0);
                                if (j - (2 * jK) > 0) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                i2 = (int) ((jK5 * 2147483647L) + (jK4 * 2147483647L) + jK + ((long) i));
                                bArr = new byte[i2];
                                i3 = 0;
                                i4 = 0;
                                i5 = 0;
                                i6 = 0;
                                while (i3 < length2) {
                                    if (i5 == Integer.MAX_VALUE) {
                                        if (strG0.charAt(i3) == '\r') {
                                            i9 = i3 + 1;
                                            if (i9 < length2 || strG0.charAt(i9) != '\n') {
                                                i3 = i9;
                                            } else {
                                                i3 += 2;
                                            }
                                        } else {
                                            if (strG0.charAt(i3) == '\n') {
                                                StringBuilder sbL2 = d37.l("Expected a new line at index ", i3, ", but was ");
                                                sbL2.append(strG0.charAt(i3));
                                                throw new NumberFormatException(sbL2.toString());
                                            }
                                            i3++;
                                        }
                                        i5 = 0;
                                        i6 = 0;
                                    } else if (i6 == Integer.MAX_VALUE) {
                                        while (i7 < 2) {
                                            if (f66.m("  ".charAt(i7), strG0.charAt(i3 + i7), z2)) {
                                                i8 = 2 + i3;
                                                if (i8 <= length2) {
                                                    length2 = i8;
                                                }
                                                throw new NumberFormatException("Expected group separator \"  \" at index " + i3 + ", but was " + strG0.substring(i3, length2));
                                            }
                                        }
                                        i3 += 2;
                                        i6 = 0;
                                    }
                                    i5++;
                                    i6++;
                                    if (length2 - 2 >= i3) {
                                        es2.h(strG0, i3, length2, "exactly", 2);
                                        throw null;
                                    }
                                    bArr[i4] = es2.e(i3, strG0);
                                    i3 += 2;
                                    i4++;
                                }
                                if (i4 == i2) {
                                    bArrDecode = bArr;
                                } else {
                                    bArrDecode = Arrays.copyOf(bArr, i4);
                                }
                            }
                        }
                    }
                }
                bArrDecode.getClass();
                return new EncryptionKey(bArrDecode);
            default:
                ((Object[]) obj).getClass();
                return Boolean.valueOf(ai.b);
        }
    }

    public /* synthetic */ st6(int i, Object obj) {
        this.x = i;
    }
}
