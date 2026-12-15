package com.razorpay.nfc;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import android.util.Log;
import defpackage.d37;
import defpackage.dr1;
import defpackage.f66;
import java.io.IOException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u00020\u0004*\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u001f\u0010%\u001a\u0004\u0018\u00010\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0014J+\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0)0\"2\b\u0010(\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u0004\u0018\u00010\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010/J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010+J-\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0018\u00010)2\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u001dH\u0002¢\u0006\u0004\b4\u00105J3\u00107\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0016\u0018\u0001062\u0006\u00102\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u001dH\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0005H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b<\u0010\u0014¨\u0006>"},
    d2 = {"Lcom/razorpay/nfc/NfcHelper;", "", "<init>", "()V", "", "", "toHexString", "([B)Ljava/lang/String;", "hexToByteArray", "(Ljava/lang/String;)[B", "Landroid/nfc/Tag;", "tag", "Lcom/razorpay/nfc/CardData;", "startCardScanner", "(Landroid/nfc/Tag;)Lcom/razorpay/nfc/CardData;", "data", "parseTlv", "([B)Lcom/razorpay/nfc/CardData;", "response", "extractAidFromPpse", "([B)[B", "pdolTemplate", "", "amexAlt", "buildPdolData", "([BZ)[B", "tlv", "containsTag", "([BLjava/lang/String;)Z", "", "expectedLen", "currentDateYYMMDD", "(I)[B", "currentTimeHHMMSS", "", "Lcom/razorpay/nfc/NfcHelper$Tlv;", "tlvs", "extractAfl", "(Ljava/util/List;)[B", "extractPdolFromSelectResponse", "afl", "Lkotlin/Pair;", "extractRecordsFromAfl", "([B)Ljava/util/List;", "findFirstTagValue", "(Ljava/util/List;Ljava/lang/String;)[B", "is6985", "([B)Z", "isSuccess", "parseTlvList", "bytes", "offset", "readLength", "([BI)Lkotlin/Pair;", "Lag7;", "readTag", "([BI)Lag7;", "track2", "splitTrack2", "(Ljava/lang/String;)Lcom/razorpay/nfc/CardData;", "stripStatusWord", "Tlv", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NfcHelper {

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/razorpay/nfc/NfcHelper$Tlv;", "", "tag", "", "length", "", "value", "", "constructed", "", "(Ljava/lang/String;I[BZ)V", "getConstructed", "()Z", "getLength", "()I", "getTag", "()Ljava/lang/String;", "getValue", "()[B", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final /* data */ class Tlv {
        private final int __l1_;
        private final boolean _l_1l__;
        private final byte[] _llI;
        private final String l$1_I$l$;

        public Tlv(String str, int i, byte[] bArr, boolean z) {
            str.getClass();
            bArr.getClass();
            this.l$1_I$l$ = str;
            this.__l1_ = i;
            this._llI = bArr;
            this._l_1l__ = z;
        }

        public static /* synthetic */ Tlv copy$default(Tlv tlv, String str, int i, byte[] bArr, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = tlv.l$1_I$l$;
            }
            if ((i2 & 2) != 0) {
                i = tlv.__l1_;
            }
            if ((i2 & 4) != 0) {
                bArr = tlv._llI;
            }
            if ((i2 & 8) != 0) {
                z = tlv._l_1l__;
            }
            return tlv.copy(str, i, bArr, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getL$1_I$l$() {
            return this.l$1_I$l$;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int get__l1_() {
            return this.__l1_;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] get_llI() {
            return this._llI;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean get_l_1l__() {
            return this._l_1l__;
        }

        public final Tlv copy(String tag, int length, byte[] value, boolean constructed) {
            tag.getClass();
            value.getClass();
            return new Tlv(tag, length, value, constructed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tlv)) {
                return false;
            }
            Tlv tlv = (Tlv) other;
            return t73.d(this.l$1_I$l$, tlv.l$1_I$l$) && this.__l1_ == tlv.__l1_ && t73.d(this._llI, tlv._llI) && this._l_1l__ == tlv._l_1l__;
        }

        public final boolean getConstructed() {
            return this._l_1l__;
        }

        public final int getLength() {
            return this.__l1_;
        }

        public final String getTag() {
            return this.l$1_I$l$;
        }

        public final byte[] getValue() {
            return this._llI;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v5, types: [int] */
        /* JADX WARN: Type inference failed for: r3v2, types: [int] */
        /* JADX WARN: Type inference failed for: r3v3 */
        /* JADX WARN: Type inference failed for: r3v4 */
        public int hashCode() {
            int iHashCode = (Arrays.hashCode(this._llI) + d37.d(this.__l1_, this.l$1_I$l$.hashCode() * 31, 31)) * 31;
            boolean z = this._l_1l__;
            ?? r3 = z;
            if (z) {
                r3 = 1;
            }
            return iHashCode + r3;
        }

        public String toString() {
            return "Tlv(tag=" + this.l$1_I$l$ + ", length=" + this.__l1_ + ", value=" + Arrays.toString(this._llI) + ", constructed=" + this._l_1l__ + ')';
        }
    }

    private final boolean I__1l(byte[] bArr) {
        return bArr.length >= 2 && bArr[bArr.length - 2] == 105 && bArr[bArr.length - 1] == -123;
    }

    private final List<Pair<Integer, Integer>> _1__(byte[] bArr) {
        if (bArr == null || bArr.length % 4 != 0) {
            return dr1.x;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < bArr.length; i += 4) {
            int i2 = (bArr[i] & 255) >> 3;
            int i3 = bArr[i + 1] & 255;
            int i4 = bArr[i + 2] & 255;
            if (i2 > 0 && i4 >= i3 && i4 <= 16 && i3 <= i4) {
                while (true) {
                    arrayList.add(new Pair(Integer.valueOf(i2), Integer.valueOf(i3)));
                    if (i3 != i4) {
                        i3++;
                    }
                }
            }
        }
        return arrayList;
    }

    private final byte[] __l1_(int i) {
        try {
            String str = new SimpleDateFormat("yyMMdd", Locale.US).format(new Date());
            str.getClass();
            ArrayList<String> arrayListI0 = m17.i0(str);
            ArrayList arrayList = new ArrayList(il0.j0(arrayListI0, 10));
            for (String str2 : arrayListI0) {
                f66.i(16);
                arrayList.add(Byte.valueOf((byte) Integer.parseInt(str2, 16)));
            }
            byte[] bArrY0 = gl0.Y0(arrayList);
            if (bArrY0.length >= i) {
                return gl0.Y0(zk.q0(bArrY0, i));
            }
            int length = i - bArrY0.length;
            byte[] bArr = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr[i2] = 0;
            }
            return zk.n0(bArrY0, bArr);
        } catch (Exception unused) {
            byte[] bArr2 = new byte[i];
            for (int i3 = 0; i3 < i; i3++) {
                bArr2[i3] = 0;
            }
            return bArr2;
        }
    }

    private final boolean _l_1l__(byte[] bArr) {
        return bArr.length >= 2 && bArr[bArr.length - 2] == -112 && bArr[bArr.length - 1] == 0;
    }

    private final byte[] _llI(byte[] bArr) {
        return (bArr.length >= 2 && bArr[bArr.length - 2] == -112 && bArr[bArr.length + (-1)] == 0) ? zk.X(bArr, 0, bArr.length - 2) : bArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4 */
    /* JADX WARN: Code duplicated, block: B:111:0x01f9 */
    private final byte[] l$1_I$l$(byte[] bArr, boolean z) {
        ag7 ag7VarL$1_I$l$;
        byte[] bArr__l1_;
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        ArrayList arrayList = new ArrayList();
        SecureRandom secureRandom = new SecureRandom();
        int i = 0;
        while (i < bArr.length && (ag7VarL$1_I$l$ = l$1_I$l$(bArr, i)) != null) {
            String str = (String) ag7VarL$1_I$l$.x;
            int iIntValue = ((Number) ag7VarL$1_I$l$.y).intValue() + i;
            if (iIntValue >= bArr.length) {
                return gl0.Y0(arrayList);
            }
            int i2 = bArr[iIntValue] & 255;
            int i3 = iIntValue + 1;
            Locale locale = Locale.ROOT;
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            switch (upperCase) {
                case "95":
                    bArr__l1_ = new byte[i2];
                    for (int i4 = 0; i4 < i2; i4++) {
                        bArr__l1_[i4] = 0;
                    }
                    break;
                case "9A":
                    bArr__l1_ = __l1_(i2);
                    break;
                case "9C":
                    bArr__l1_ = new byte[]{0};
                    break;
                case "5F2A":
                    bArr__l1_ = new byte[]{3, 86};
                    break;
                case "9F02":
                    bArr__l1_ = new byte[i2];
                    for (int i5 = 0; i5 < i2; i5++) {
                        bArr__l1_[i5] = 0;
                    }
                    break;
                case "9F03":
                    bArr__l1_ = new byte[i2];
                    for (int i6 = 0; i6 < i2; i6++) {
                        bArr__l1_[i6] = 0;
                    }
                    break;
                case "9F09":
                    bArr__l1_ = new byte[]{0, 2};
                    break;
                case "9F15":
                    bArr__l1_ = new byte[]{0, 0};
                    break;
                case "9F1A":
                    bArr__l1_ = new byte[]{3, 86};
                    break;
                case "9F1C":
                    byte[] bytes = "00000001".getBytes(qf0.a);
                    bytes.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(bytes, i2);
                    ArrayList arrayList2 = new ArrayList(bArrCopyOf.length);
                    for (byte b : bArrCopyOf) {
                        arrayList2.add(Byte.valueOf(b));
                    }
                    bArr__l1_ = gl0.Y0(arrayList2);
                    break;
                case "9F21":
                    bArr__l1_ = l$1_I$l$(i2);
                    break;
                case "9F33":
                    bArr__l1_ = new byte[]{-32, -16, -56};
                    break;
                case "9F35":
                    bArr__l1_ = new byte[1];
                    if (z) {
                        bArr__l1_[0] = 20;
                    } else {
                        bArr__l1_[0] = 34;
                    }
                    break;
                case "9F37":
                    bArr__l1_ = new byte[i2];
                    secureRandom.nextBytes(bArr__l1_);
                    break;
                case "9F40":
                    bArr__l1_ = new byte[]{96, 0, -64, -128, 0};
                    break;
                case "9F66":
                    bArr__l1_ = new byte[]{55, 0, 64, 0};
                    break;
                case "9F6E":
                    bArr__l1_ = new byte[4];
                    if (z) {
                        bArr__l1_[0] = 54;
                        bArr__l1_[1] = 0;
                        bArr__l1_[2] = 64;
                        bArr__l1_[3] = 0;
                    } else {
                        bArr__l1_[0] = 32;
                        bArr__l1_[1] = 0;
                        bArr__l1_[2] = -64;
                        bArr__l1_[3] = 0;
                    }
                    break;
                case "DF16":
                    bArr__l1_ = new byte[i2];
                    for (int i7 = 0; i7 < i2; i7++) {
                        bArr__l1_[i7] = 0;
                    }
                    break;
                case "DF3A":
                    bArr__l1_ = new byte[i2];
                    for (int i8 = 0; i8 < i2; i8++) {
                        bArr__l1_[i8] = 0;
                    }
                    break;
                default:
                    bArr__l1_ = new byte[i2];
                    for (int i9 = 0; i9 < i2; i9++) {
                        bArr__l1_[i9] = 0;
                    }
                    break;
            }
            if (bArr__l1_.length >= i2) {
                arrayList.addAll(zk.q0(bArr__l1_, i2));
            } else {
                ml0.n0(arrayList, bArr__l1_.length == 0 ? dr1.x : new bl(1, bArr__l1_));
                int length = i2 - bArr__l1_.length;
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add((byte) 0);
                }
            }
            i = i3;
        }
        return gl0.Y0(arrayList);
    }

    public final byte[] extractAidFromPpse(byte[] response) {
        response.getClass();
        byte[] bArrL$1_I$l$ = l$1_I$l$(l$1_I$l$(response), "4F");
        if (bArrL$1_I$l$ == null) {
            return null;
        }
        return bArrL$1_I$l$;
    }

    public final byte[] hexToByteArray(String str) {
        str.getClass();
        ArrayList<String> arrayListI0 = m17.i0(str);
        ArrayList arrayList = new ArrayList(il0.j0(arrayListI0, 10));
        for (String str2 : arrayListI0) {
            f66.i(16);
            arrayList.add(Byte.valueOf((byte) Integer.parseInt(str2, 16)));
        }
        return gl0.Y0(arrayList);
    }

    public final CardData parseTlv(byte[] data) {
        String hexString;
        data.getClass();
        List<Tlv> listL$1_I$l$ = l$1_I$l$(data);
        byte[] bArrL$1_I$l$ = l$1_I$l$(listL$1_I$l$, "57");
        if (bArrL$1_I$l$ != null) {
            return l$1_I$l$(toHexString(bArrL$1_I$l$));
        }
        byte[] bArrL$1_I$l$2 = l$1_I$l$(listL$1_I$l$, "5A");
        String strSubstring = null;
        if (bArrL$1_I$l$2 == null) {
            return null;
        }
        byte[] bArrL$1_I$l$3 = l$1_I$l$(listL$1_I$l$, "5F24");
        if (bArrL$1_I$l$3 != null && (hexString = toHexString(bArrL$1_I$l$3)) != null) {
            if (hexString.length() < 4) {
                hexString = null;
            }
            if (hexString != null) {
                strSubstring = hexString.substring(0, 4);
            }
        }
        return new CardData(m17.P0(toHexString(bArrL$1_I$l$2), new char[]{'F'}), strSubstring);
    }

    public final CardData startCardScanner(Tag tag) throws IOException {
        byte[] next;
        byte[] bArrTransceive;
        CardData tlv;
        IsoDep isoDep = IsoDep.get(tag);
        try {
            if (isoDep == null) {
                return null;
            }
            isoDep.connect();
            isoDep.setTimeout(5000);
            EmvCommands emvCommands = EmvCommands.INSTANCE;
            byte[] bArrTransceive2 = isoDep.transceive(emvCommands.getSELECT_PPSE());
            bArrTransceive2.getClass();
            byte[] bArrExtractAidFromPpse = extractAidFromPpse(bArrTransceive2);
            Iterator<byte[]> it = (bArrExtractAidFromPpse != null ? hl0.S(bArrExtractAidFromPpse) : emvCommands.getKNOWN_AIDS()).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    bArrTransceive = null;
                    break;
                }
                next = it.next();
                bArrTransceive = isoDep.transceive(EmvCommands.INSTANCE.selectAid(next));
                bArrTransceive.getClass();
            } while (!_l_1l__(bArrTransceive));
            if (next == null) {
                return null;
            }
            byte[] bArr__l1_ = bArrTransceive != null ? __l1_(bArrTransceive) : null;
            byte[] bArrL$1_I$l$ = l$1_I$l$(bArr__l1_, false);
            EmvCommands emvCommands2 = EmvCommands.INSTANCE;
            byte[] bArrTransceive3 = isoDep.transceive(emvCommands2.getProcessingOptions(bArrL$1_I$l$));
            if (bArr__l1_ != null ? l$1_I$l$(bArr__l1_, "9F6E") : false) {
                bArrTransceive3.getClass();
                if (I__1l(bArrTransceive3)) {
                    bArrTransceive3 = isoDep.transceive(emvCommands2.getProcessingOptions(l$1_I$l$(bArr__l1_, true)));
                }
            }
            bArrTransceive3.getClass();
            List<Pair<Integer, Integer>> list_1__ = _1__(l$1_I$l$(l$1_I$l$(bArrTransceive3)));
            if (list_1__.isEmpty()) {
                l63 l63Var = new l63(1, 3, 1);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = l63Var.iterator();
                while (((k63) it2).z) {
                    int iNextInt = ((k63) it2).nextInt();
                    l63 l63Var2 = new l63(1, 3, 1);
                    ArrayList arrayList2 = new ArrayList(il0.j0(l63Var2, 10));
                    Iterator it3 = l63Var2.iterator();
                    while (((k63) it3).z) {
                        arrayList2.add(new Pair(Integer.valueOf(iNextInt), Integer.valueOf(((k63) it3).nextInt())));
                    }
                    ml0.n0(arrayList, arrayList2);
                }
                list_1__ = arrayList;
            }
            for (Pair<Integer, Integer> pair : list_1__) {
                byte[] bArrTransceive4 = isoDep.transceive(EmvCommands.INSTANCE.readRecord(((Number) pair.y).intValue(), ((Number) pair.x).intValue()));
                if (bArrTransceive4.length > 2 && bArrTransceive4[bArrTransceive4.length - 2] == -112 && (tlv = parseTlv(bArrTransceive4)) != null) {
                    return tlv;
                }
            }
            return null;
            isoDep.close();
        } catch (Exception e) {
            Log.e("NfcSdk", "Error reading card", e);
            return null;
        } finally {
        }
    }

    public final String toHexString(byte[] bArr) {
        bArr.getClass();
        return zk.j0(bArr, "", AnonymousClass1.INSTANCE, 30);
    }

    /* JADX INFO: renamed from: com.razorpay.nfc.NfcHelper$toHexString$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0005\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 extends go3 implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        public final CharSequence invoke(byte b) {
            return String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        }

        public /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).byteValue());
        }
    }

    private final Pair<Integer, Integer> __l1_(byte[] bArr, int i) {
        if (i >= bArr.length) {
            return null;
        }
        int i2 = bArr[i];
        int i3 = i2 & 255;
        if ((i2 & 128) == 0) {
            return new Pair<>(Integer.valueOf(i3), 1);
        }
        int i4 = i2 & 127;
        if (i + i4 >= bArr.length) {
            return null;
        }
        int i5 = 0;
        if (1 <= i4) {
            int i6 = 1;
            while (true) {
                i5 = (i5 << 8) | (bArr[i + i6] & 255);
                if (i6 == i4) {
                    break;
                }
                i6++;
            }
        }
        return new Pair<>(Integer.valueOf(i5), Integer.valueOf(i4 + 1));
    }

    private final byte[] __l1_(byte[] bArr) {
        return l$1_I$l$(l$1_I$l$(bArr), "9F38");
    }

    private final CardData l$1_I$l$(String str) {
        List listD0 = m17.D0(str, new String[]{"D"}, 6);
        return new CardData(m17.P0((String) listD0.get(0), new char[]{'F'}), (listD0.size() <= 1 || ((String) listD0.get(1)).length() < 4) ? null : ((String) listD0.get(1)).substring(0, 4));
    }

    private final List<Tlv> l$1_I$l$(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        l$1_I$l$(this, arrayList, _llI(bArr));
        return arrayList;
    }

    private static final void l$1_I$l$(NfcHelper nfcHelper, List<Tlv> list, byte[] bArr) {
        ag7 ag7VarL$1_I$l$;
        int i = 0;
        while (i < bArr.length && (ag7VarL$1_I$l$ = nfcHelper.l$1_I$l$(bArr, i)) != null) {
            String str = (String) ag7VarL$1_I$l$.x;
            int iIntValue = ((Number) ag7VarL$1_I$l$.y).intValue();
            boolean zBooleanValue = ((Boolean) ag7VarL$1_I$l$.z).booleanValue();
            int i2 = i + iIntValue;
            Pair<Integer, Integer> pair__l1_ = nfcHelper.__l1_(bArr, i2);
            if (pair__l1_ == null) {
                return;
            }
            int iIntValue2 = ((Number) pair__l1_.x).intValue();
            int iIntValue3 = ((Number) pair__l1_.y).intValue() + i2;
            i = iIntValue3 + iIntValue2;
            if (iIntValue2 < 0 || i > bArr.length) {
                return;
            }
            byte[] bArrX = zk.X(bArr, iIntValue3, i);
            list.add(new Tlv(str, iIntValue2, bArrX, zBooleanValue));
            if (zBooleanValue) {
                l$1_I$l$(nfcHelper, list, bArrX);
            }
        }
    }

    private final ag7 l$1_I$l$(byte[] bArr, int i) {
        if (i >= bArr.length) {
            return null;
        }
        byte b = bArr[i];
        int i2 = 1;
        boolean z = (b & 32) == 32;
        byte[] bArrM0 = {b};
        if ((b & 31) == 31) {
            int i3 = i + 1;
            while (i3 < bArr.length) {
                bArrM0 = zk.m0(bArrM0, bArr[i3]);
                i2++;
                byte b2 = bArr[i3];
                i3++;
                if ((b2 & 128) == 0) {
                    break;
                }
            }
        }
        return new ag7(toHexString(bArrM0), Integer.valueOf(i2), Boolean.valueOf(z));
    }

    private final boolean l$1_I$l$(byte[] bArr, String str) {
        ag7 ag7VarL$1_I$l$;
        int iIntValue = 0;
        while (iIntValue < bArr.length && (ag7VarL$1_I$l$ = l$1_I$l$(bArr, iIntValue)) != null) {
            String str2 = (String) ag7VarL$1_I$l$.x;
            int iIntValue2 = ((Number) ag7VarL$1_I$l$.y).intValue();
            if (u17.b0(str2, str, true)) {
                return true;
            }
            Pair<Integer, Integer> pair__l1_ = __l1_(bArr, iIntValue + iIntValue2);
            if (pair__l1_ == null) {
                return false;
            }
            iIntValue += ((Number) pair__l1_.y).intValue() + iIntValue2;
        }
        return false;
    }

    private final byte[] l$1_I$l$(int i) {
        try {
            String str = new SimpleDateFormat("HHmmss", Locale.US).format(new Date());
            str.getClass();
            ArrayList<String> arrayListI0 = m17.i0(str);
            ArrayList arrayList = new ArrayList(il0.j0(arrayListI0, 10));
            for (String str2 : arrayListI0) {
                f66.i(16);
                arrayList.add(Byte.valueOf((byte) Integer.parseInt(str2, 16)));
            }
            byte[] bArrY0 = gl0.Y0(arrayList);
            if (bArrY0.length >= i) {
                return gl0.Y0(zk.q0(bArrY0, i));
            }
            int length = i - bArrY0.length;
            byte[] bArr = new byte[length];
            for (int i2 = 0; i2 < length; i2++) {
                bArr[i2] = 0;
            }
            return zk.n0(bArrY0, bArr);
        } catch (Exception unused) {
            byte[] bArr2 = new byte[i];
            for (int i3 = 0; i3 < i; i3++) {
                bArr2[i3] = 0;
            }
            return bArr2;
        }
    }

    private final byte[] l$1_I$l$(List<Tlv> list) {
        byte[] bArrL$1_I$l$ = l$1_I$l$(list, "94");
        if (bArrL$1_I$l$ != null) {
            return bArrL$1_I$l$;
        }
        byte[] bArrL$1_I$l$2 = l$1_I$l$(list, "80");
        if (bArrL$1_I$l$2 == null || bArrL$1_I$l$2.length <= 2) {
            return null;
        }
        return zk.X(bArrL$1_I$l$2, 2, bArrL$1_I$l$2.length);
    }

    private final byte[] l$1_I$l$(List<Tlv> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!u17.b0(((Tlv) next).getTag(), str, true));
        Tlv tlv = (Tlv) next;
        if (tlv != null) {
            return tlv.getValue();
        }
        return null;
    }
}
