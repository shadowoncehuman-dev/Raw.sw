package defpackage;

import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import io.sentry.a2;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class er4 extends rg7 {
    public static final dr4 b = new dr4(new er4(0), 0);
    public final /* synthetic */ int a;

    public /* synthetic */ er4(int i) {
        this.a = i;
    }

    public static nd3 c(re3 re3Var, int i) {
        int iY = bv0.y(i);
        if (iY == 5) {
            return new ne3(re3Var.nextString());
        }
        if (iY == 6) {
            return new ne3(new qo3(re3Var.nextString()));
        }
        if (iY == 7) {
            return new ne3(Boolean.valueOf(re3Var.G()));
        }
        if (iY == 8) {
            re3Var.K();
            return de3.x;
        }
        a66.m("Unexpected token: ".concat(pa3.q(i)));
        return null;
    }

    public static void d(df3 df3Var, nd3 nd3Var) {
        if (nd3Var == null || (nd3Var instanceof de3)) {
            df3Var.w();
            return;
        }
        if (nd3Var instanceof ne3) {
            ne3 ne3Var = (ne3) nd3Var;
            Serializable serializable = ne3Var.x;
            if (serializable instanceof Number) {
                df3Var.Z(ne3Var.a());
                return;
            } else if (serializable instanceof Boolean) {
                df3Var.o0(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(ne3Var.b()));
                return;
            } else {
                df3Var.m0(ne3Var.b());
                return;
            }
        }
        boolean z = nd3Var instanceof wc3;
        if (z) {
            df3Var.t0();
            if (!z) {
                p70.r(nd3Var, "Not a JSON Array: ");
                return;
            }
            Iterator it = ((wc3) nd3Var).x.iterator();
            while (it.hasNext()) {
                d(df3Var, (nd3) it.next());
            }
            df3Var.n0();
            return;
        }
        boolean z2 = nd3Var instanceof he3;
        if (!z2) {
            a2.i(nd3Var.getClass(), "Couldn't write ");
            return;
        }
        df3Var.l();
        if (!z2) {
            p70.r(nd3Var, "Not a JSON Object: ");
            return;
        }
        Iterator it2 = ((gs3) ((he3) nd3Var).x.entrySet()).iterator();
        while (((fs3) it2).hasNext()) {
            hs3 hs3VarB = ((fs3) it2).b();
            df3Var.p((String) hs3VarB.getKey());
            d(df3Var, (nd3) hs3VarB.getValue());
        }
        df3Var.j();
    }

    @Override // defpackage.rg7
    public final Object a(re3 re3Var) {
        nd3 wc3Var;
        nd3 wc3Var2;
        boolean zG;
        switch (this.a) {
            case 0:
                int iO0 = re3Var.o0();
                int iY = bv0.y(iO0);
                if (iY == 5 || iY == 6) {
                    return new qo3(re3Var.nextString());
                }
                if (iY == 8) {
                    re3Var.K();
                    return null;
                }
                throw new te3("Expecting number, got: " + pa3.q(iO0) + "; at path " + re3Var.q(false));
            case 1:
                if (re3Var.o0() != 9) {
                    return Double.valueOf(re3Var.nextDouble());
                }
                re3Var.K();
                return null;
            case 2:
                if (re3Var.o0() != 9) {
                    return Float.valueOf((float) re3Var.nextDouble());
                }
                re3Var.K();
                return null;
            case 3:
                ArrayList arrayList = new ArrayList();
                re3Var.t0();
                while (re3Var.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(re3Var.nextInt()));
                    } catch (NumberFormatException e) {
                        throw new te3(e);
                    }
                }
                re3Var.n0();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            case 4:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                try {
                    return Long.valueOf(re3Var.nextLong());
                } catch (NumberFormatException e2) {
                    throw new te3(e2);
                }
            case 5:
                if (re3Var.o0() != 9) {
                    return Float.valueOf((float) re3Var.nextDouble());
                }
                re3Var.K();
                return null;
            case 6:
                if (re3Var.o0() != 9) {
                    return Double.valueOf(re3Var.nextDouble());
                }
                re3Var.K();
                return null;
            case 7:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString = re3Var.nextString();
                if (strNextString.length() == 1) {
                    return Character.valueOf(strNextString.charAt(0));
                }
                StringBuilder sbN = bv0.n("Expecting character, got: ", strNextString, "; at ");
                sbN.append(re3Var.q(true));
                throw new te3(sbN.toString());
            case 8:
                int iO1 = re3Var.o0();
                if (iO1 != 9) {
                    return iO1 == 8 ? Boolean.toString(re3Var.G()) : re3Var.nextString();
                }
                re3Var.K();
                return null;
            case 9:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString2 = re3Var.nextString();
                try {
                    return new BigDecimal(strNextString2);
                } catch (NumberFormatException e3) {
                    q80.g(bv0.n("Failed parsing '", strNextString2, "' as BigDecimal; at path "), re3Var.q(true), e3);
                    return null;
                }
            case 10:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString3 = re3Var.nextString();
                try {
                    return new BigInteger(strNextString3);
                } catch (NumberFormatException e4) {
                    q80.g(bv0.n("Failed parsing '", strNextString3, "' as BigInteger; at path "), re3Var.q(true), e4);
                    return null;
                }
            case 11:
                if (re3Var.o0() != 9) {
                    return new qo3(re3Var.nextString());
                }
                re3Var.K();
                return null;
            case 12:
                if (re3Var.o0() != 9) {
                    return new StringBuilder(re3Var.nextString());
                }
                re3Var.K();
                return null;
            case 13:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 14:
                if (re3Var.o0() != 9) {
                    return new StringBuffer(re3Var.nextString());
                }
                re3Var.K();
                return null;
            case 15:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString4 = re3Var.nextString();
                if ("null".equals(strNextString4)) {
                    return null;
                }
                return new URL(strNextString4);
            case 16:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                try {
                    String strNextString5 = re3Var.nextString();
                    if ("null".equals(strNextString5)) {
                        return null;
                    }
                    return new URI(strNextString5);
                } catch (URISyntaxException e5) {
                    throw new wd3(e5);
                }
            case 17:
                if (re3Var.o0() != 9) {
                    return InetAddress.getByName(re3Var.nextString());
                }
                re3Var.K();
                return null;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                String strNextString6 = re3Var.nextString();
                try {
                    return UUID.fromString(strNextString6);
                } catch (IllegalArgumentException e6) {
                    q80.g(bv0.n("Failed parsing '", strNextString6, "' as UUID; at path "), re3Var.q(true), e6);
                    return null;
                }
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                String strNextString7 = re3Var.nextString();
                try {
                    return Currency.getInstance(strNextString7);
                } catch (IllegalArgumentException e7) {
                    q80.g(bv0.n("Failed parsing '", strNextString7, "' as Currency; at path "), re3Var.q(true), e7);
                    return null;
                }
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                re3Var.l();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (re3Var.o0() != 4) {
                    String strS = re3Var.S();
                    int iNextInt = re3Var.nextInt();
                    if ("year".equals(strS)) {
                        i2 = iNextInt;
                    } else if ("month".equals(strS)) {
                        i3 = iNextInt;
                    } else if ("dayOfMonth".equals(strS)) {
                        i4 = iNextInt;
                    } else if ("hourOfDay".equals(strS)) {
                        i5 = iNextInt;
                    } else if ("minute".equals(strS)) {
                        i6 = iNextInt;
                    } else if ("second".equals(strS)) {
                        i7 = iNextInt;
                    }
                }
                re3Var.j();
                return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(re3Var.nextString(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                int iO2 = re3Var.o0();
                int iY2 = bv0.y(iO2);
                if (iY2 == 0) {
                    re3Var.t0();
                    wc3Var = new wc3();
                } else if (iY2 != 2) {
                    wc3Var = null;
                } else {
                    re3Var.l();
                    wc3Var = new he3();
                }
                if (wc3Var == null) {
                    return c(re3Var, iO2);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (re3Var.hasNext()) {
                        String strS2 = wc3Var instanceof he3 ? re3Var.S() : null;
                        int iO3 = re3Var.o0();
                        int iY3 = bv0.y(iO3);
                        if (iY3 == 0) {
                            re3Var.t0();
                            wc3Var2 = new wc3();
                        } else if (iY3 != 2) {
                            wc3Var2 = null;
                        } else {
                            re3Var.l();
                            wc3Var2 = new he3();
                        }
                        boolean z = wc3Var2 != null;
                        if (wc3Var2 == null) {
                            wc3Var2 = c(re3Var, iO3);
                        }
                        if (wc3Var instanceof wc3) {
                            ((wc3) wc3Var).x.add(wc3Var2);
                        } else {
                            ((he3) wc3Var).x.put(strS2, wc3Var2);
                        }
                        if (z) {
                            arrayDeque.addLast(wc3Var);
                            wc3Var = wc3Var2;
                        }
                    } else {
                        if (wc3Var instanceof wc3) {
                            re3Var.n0();
                        } else {
                            re3Var.j();
                        }
                        if (arrayDeque.isEmpty()) {
                            return wc3Var;
                        }
                        wc3Var = (nd3) arrayDeque.removeLast();
                    }
                }
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                BitSet bitSet = new BitSet();
                re3Var.t0();
                int iO4 = re3Var.o0();
                int i8 = 0;
                while (iO4 != 2) {
                    int iY4 = bv0.y(iO4);
                    if (iY4 == 5 || iY4 == 6) {
                        int iNextInt2 = re3Var.nextInt();
                        if (iNextInt2 == 0) {
                            zG = false;
                        } else {
                            if (iNextInt2 != 1) {
                                StringBuilder sbL = d37.l("Invalid bitset value ", iNextInt2, ", expected 0 or 1; at path ");
                                sbL.append(re3Var.q(true));
                                throw new te3(sbL.toString());
                            }
                            zG = true;
                        }
                    } else {
                        if (iY4 != 7) {
                            throw new te3("Invalid bitset value type: " + pa3.q(iO4) + "; at path " + re3Var.q(false));
                        }
                        zG = re3Var.G();
                    }
                    if (zG) {
                        bitSet.set(i8);
                    }
                    i8++;
                    iO4 = re3Var.o0();
                }
                re3Var.n0();
                return bitSet;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                int iO5 = re3Var.o0();
                if (iO5 != 9) {
                    return iO5 == 6 ? Boolean.valueOf(Boolean.parseBoolean(re3Var.nextString())) : Boolean.valueOf(re3Var.G());
                }
                re3Var.K();
                return null;
            case 25:
                if (re3Var.o0() != 9) {
                    return Boolean.valueOf(re3Var.nextString());
                }
                re3Var.K();
                return null;
            case 26:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                try {
                    int iNextInt3 = re3Var.nextInt();
                    if (iNextInt3 <= 255 && iNextInt3 >= -128) {
                        return Byte.valueOf((byte) iNextInt3);
                    }
                    StringBuilder sbL2 = d37.l("Lossy conversion from ", iNextInt3, " to byte; at path ");
                    sbL2.append(re3Var.q(true));
                    throw new te3(sbL2.toString());
                } catch (NumberFormatException e8) {
                    throw new te3(e8);
                }
            case 27:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                try {
                    int iNextInt4 = re3Var.nextInt();
                    if (iNextInt4 <= 65535 && iNextInt4 >= -32768) {
                        return Short.valueOf((short) iNextInt4);
                    }
                    StringBuilder sbL3 = d37.l("Lossy conversion from ", iNextInt4, " to short; at path ");
                    sbL3.append(re3Var.q(true));
                    throw new te3(sbL3.toString());
                } catch (NumberFormatException e9) {
                    throw new te3(e9);
                }
            default:
                if (re3Var.o0() == 9) {
                    re3Var.K();
                    return null;
                }
                try {
                    return Integer.valueOf(re3Var.nextInt());
                } catch (NumberFormatException e10) {
                    throw new te3(e10);
                }
        }
    }

    @Override // defpackage.rg7
    public final void b(df3 df3Var, Object obj) throws IOException {
        int i = 0;
        switch (this.a) {
            case 0:
                df3Var.Z((Number) obj);
                return;
            case 1:
                Number number = (Number) obj;
                if (number == null) {
                    df3Var.w();
                    return;
                }
                double dDoubleValue = number.doubleValue();
                vp2.a(dDoubleValue);
                df3Var.J(dDoubleValue);
                return;
            case 2:
                Number numberValueOf = (Number) obj;
                if (numberValueOf == null) {
                    df3Var.w();
                    return;
                }
                float fFloatValue = numberValueOf.floatValue();
                vp2.a(fFloatValue);
                if (!(numberValueOf instanceof Float)) {
                    numberValueOf = Float.valueOf(fFloatValue);
                }
                df3Var.Z(numberValueOf);
                return;
            case 3:
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                df3Var.t0();
                int length = atomicIntegerArray.length();
                while (i < length) {
                    df3Var.K(atomicIntegerArray.get(i));
                    i++;
                }
                df3Var.n0();
                return;
            case 4:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    df3Var.w();
                    return;
                } else {
                    df3Var.K(number2.longValue());
                    return;
                }
            case 5:
                Number numberValueOf2 = (Number) obj;
                if (numberValueOf2 == null) {
                    df3Var.w();
                    return;
                }
                if (!(numberValueOf2 instanceof Float)) {
                    numberValueOf2 = Float.valueOf(numberValueOf2.floatValue());
                }
                df3Var.Z(numberValueOf2);
                return;
            case 6:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    df3Var.w();
                    return;
                } else {
                    df3Var.J(number3.doubleValue());
                    return;
                }
            case 7:
                Character ch = (Character) obj;
                df3Var.m0(ch != null ? String.valueOf(ch) : null);
                return;
            case 8:
                df3Var.m0((String) obj);
                return;
            case 9:
                df3Var.Z((BigDecimal) obj);
                return;
            case 10:
                df3Var.Z((BigInteger) obj);
                return;
            case 11:
                df3Var.Z((qo3) obj);
                return;
            case 12:
                StringBuilder sb = (StringBuilder) obj;
                df3Var.m0(sb != null ? sb.toString() : null);
                return;
            case 13:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 14:
                StringBuffer stringBuffer = (StringBuffer) obj;
                df3Var.m0(stringBuffer != null ? stringBuffer.toString() : null);
                return;
            case 15:
                URL url = (URL) obj;
                df3Var.m0(url != null ? url.toExternalForm() : null);
                return;
            case 16:
                URI uri = (URI) obj;
                df3Var.m0(uri != null ? uri.toASCIIString() : null);
                return;
            case 17:
                InetAddress inetAddress = (InetAddress) obj;
                df3Var.m0(inetAddress != null ? inetAddress.getHostAddress() : null);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_MANAGE_YOUR_DETAILS_WITH /* 18 */:
                UUID uuid = (UUID) obj;
                df3Var.m0(uuid != null ? uuid.toString() : null);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                df3Var.m0(((Currency) obj).getCurrencyCode());
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    df3Var.w();
                    return;
                }
                df3Var.l();
                df3Var.p("year");
                df3Var.K(calendar.get(1));
                df3Var.p("month");
                df3Var.K(calendar.get(2));
                df3Var.p("dayOfMonth");
                df3Var.K(calendar.get(5));
                df3Var.p("hourOfDay");
                df3Var.K(calendar.get(11));
                df3Var.p("minute");
                df3Var.K(calendar.get(12));
                df3Var.p("second");
                df3Var.K(calendar.get(13));
                df3Var.j();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_UPDATES_FROM /* 21 */:
                Locale locale = (Locale) obj;
                df3Var.m0(locale != null ? locale.toString() : null);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                d(df3Var, (nd3) obj);
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                BitSet bitSet = (BitSet) obj;
                df3Var.t0();
                int length2 = bitSet.length();
                while (i < length2) {
                    df3Var.K(bitSet.get(i) ? 1L : 0L);
                    i++;
                }
                df3Var.n0();
                return;
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_SIGNUP_WITH /* 24 */:
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    df3Var.w();
                    return;
                }
                df3Var.q0();
                df3Var.e();
                df3Var.x.write(bool.booleanValue() ? "true" : "false");
                return;
            case 25:
                Boolean bool2 = (Boolean) obj;
                df3Var.m0(bool2 == null ? "null" : bool2.toString());
                return;
            case 26:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    df3Var.w();
                    return;
                } else {
                    df3Var.K(number4.byteValue());
                    return;
                }
            case 27:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    df3Var.w();
                    return;
                } else {
                    df3Var.K(number5.shortValue());
                    return;
                }
            default:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    df3Var.w();
                    return;
                } else {
                    df3Var.K(number6.intValue());
                    return;
                }
        }
    }
}
