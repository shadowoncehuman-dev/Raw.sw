package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReactNativeJNISoLoader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J:\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0083 ¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "Lcom/facebook/react/bridge/NativeArray;", "transforms", "", "result", "", "viewWidth", "viewHeight", "transformOrigin", "", "nativeProcessTransform", "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V", "ReactAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class TransformHelper {
    public static final r41 a;

    static {
        ReactNativeJNISoLoader.staticInit();
        a = new r41(4);
    }

    public static double a(ReadableMap readableMap, String str) {
        double d;
        boolean z = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            string.getClass();
            if (u17.a0(string, "rad", false)) {
                string = m17.m0(3, string);
            } else if (u17.a0(string, "deg", false)) {
                string = m17.m0(3, string);
                z = false;
            }
            d = Double.parseDouble(string);
        } else {
            d = readableMap.getDouble(str);
        }
        return z ? d : (d * 3.141592653589793d) / 180.0d;
    }

    public static double b(String str, double d) {
        try {
            return u17.a0(str, "%", false) ? (Double.parseDouble(m17.m0(1, str)) * d) / 100.0d : Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            g12.s("ReactNative", "Invalid translate value: ".concat(str));
            return 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:126:0x036e */
    /* JADX WARN: Code duplicated, block: B:51:0x013d */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(ReadableArray readableArray, double[] dArr, float f, float f2, ReadableArray readableArray2) {
        int i;
        double d;
        double[] dArr2;
        double dB;
        double dB2;
        char c;
        double dB3;
        double dB4;
        int i2;
        dArr.getClass();
        int i3 = 1;
        if (readableArray instanceof NativeArray) {
            if (readableArray2 == 0 ? true : readableArray2 instanceof NativeArray) {
                nativeProcessTransform((NativeArray) readableArray, dArr, f, f2, (NativeArray) readableArray2);
                return;
            }
        }
        Object obj = a.get();
        obj.getClass();
        double[] dArr3 = (double[]) obj;
        vv.C(dArr);
        int i4 = 2;
        if (readableArray2 == 0 || (f2 == 0.0f && f == 0.0f)) {
            i = 2;
            d = 0.0d;
            dArr2 = null;
        } else {
            double d2 = ((double) f) / 2.0d;
            double d3 = ((double) f2) / 2.0d;
            double[] dArr4 = new double[3];
            dArr4[0] = d2;
            dArr4[1] = d3;
            dArr4[2] = 0.0d;
            d = 0.0d;
            int iMin = Math.min(readableArray2.size(), 3);
            int i5 = 0;
            while (i5 < iMin) {
                int i6 = le7.a[readableArray2.getType(i5).ordinal()];
                if (i6 == i3) {
                    i2 = i4;
                    dArr4[i5] = readableArray2.getDouble(i5);
                } else if (i6 != i4) {
                    i2 = i4;
                } else {
                    String string = readableArray2.getString(i5);
                    string.getClass();
                    i2 = i4;
                    if (u17.a0(string, "%", false)) {
                        dArr4[i5] = (((double) (i5 == 0 ? f : f2)) * Double.parseDouble(m17.m0(1, string))) / 100.0d;
                    }
                }
                i5++;
                i4 = i2;
                i3 = 1;
            }
            i = i4;
            double d4 = (-d2) + dArr4[0];
            double d5 = (-d3) + dArr4[1];
            double d6 = dArr4[i];
            dArr2 = new double[3];
            dArr2[0] = d4;
            dArr2[1] = d5;
            dArr2[i] = d6;
        }
        char c2 = 14;
        char c3 = '\r';
        char c4 = '\f';
        if (dArr2 != null) {
            vv.C(dArr3);
            double d7 = dArr2[0];
            double d8 = dArr2[1];
            double d9 = dArr2[i];
            dArr3[12] = d7;
            dArr3[13] = d8;
            dArr3[14] = d9;
            vv.z(dArr, dArr, dArr3);
        }
        if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
            vv.C(dArr3);
            int size = readableArray.size();
            for (int i7 = 0; i7 < size; i7++) {
                dArr3[i7] = readableArray.getDouble(i7);
            }
            vv.z(dArr, dArr, dArr3);
        } else {
            int size2 = readableArray.size();
            int i8 = 0;
            while (i8 < size2) {
                ReadableMap map = readableArray.getMap(i8);
                map.getClass();
                String strNextKey = map.keySetIterator().nextKey();
                vv.C(dArr3);
                switch (strNextKey.hashCode()) {
                    case -1721943862:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("translateX")) {
                            if (map.getType(strNextKey) == ReadableType.String) {
                                String string2 = map.getString(strNextKey);
                                string2.getClass();
                                dB = b(string2, f);
                            } else {
                                dB = map.getDouble(strNextKey);
                            }
                            dArr3[c4] = dB;
                            dArr3[c3] = d;
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -1721943861:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("translateY")) {
                            if (map.getType(strNextKey) == ReadableType.String) {
                                String string3 = map.getString(strNextKey);
                                string3.getClass();
                                dB2 = b(string3, f2);
                            } else {
                                dB2 = map.getDouble(strNextKey);
                            }
                            dArr3[c4] = d;
                            dArr3[c3] = dB2;
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -1081239615:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("matrix")) {
                            ReadableArray array = map.getArray(strNextKey);
                            array.getClass();
                            for (int i9 = 0; i9 < 16; i9++) {
                                dArr3[i9] = array.getDouble(i9);
                            }
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -925180581:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        c = 0;
                        if (strNextKey.equals("rotate")) {
                            double dA = a(map, strNextKey);
                            dArr3[c] = Math.cos(dA);
                            dArr3[1] = Math.sin(dA);
                            dArr3[4] = -Math.sin(dA);
                            dArr3[5] = Math.cos(dA);
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189618:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scaleX")) {
                            dArr3[0] = map.getDouble(strNextKey);
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case -908189617:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scaleY")) {
                            dArr3[5] = map.getDouble(strNextKey);
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109250890:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("scale")) {
                            double d10 = map.getDouble(strNextKey);
                            dArr3[0] = d10;
                            dArr3[5] = d10;
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493390:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("skewX")) {
                            dArr3[4] = Math.tan(a(map, strNextKey));
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 109493391:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("skewY")) {
                            dArr3[1] = Math.tan(a(map, strNextKey));
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 207960636:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        if (strNextKey.equals("perspective")) {
                            dArr3[11] = (-1.0d) / map.getDouble(strNextKey);
                        } else {
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1052832078:
                        if (strNextKey.equals("translate")) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            array2.getClass();
                            ReadableType type = array2.getType(0);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType) {
                                String string4 = array2.getString(0);
                                string4.getClass();
                                dB3 = b(string4, f);
                            } else {
                                dB3 = array2.getDouble(0);
                            }
                            if (array2.getType(1) == readableType) {
                                String string5 = array2.getString(1);
                                string5.getClass();
                                dB4 = b(string5, f2);
                            } else {
                                dB4 = array2.getDouble(1);
                            }
                            int i10 = i;
                            double d11 = array2.size() > i10 ? array2.getDouble(i10) : d;
                            dArr3[c4] = dB3;
                            dArr3[c3] = dB4;
                            dArr3[c2] = d11;
                        } else {
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                            g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        }
                        break;
                    case 1384173149:
                        if (strNextKey.equals("rotateX")) {
                            double dA2 = a(map, strNextKey);
                            dArr3[5] = Math.cos(dA2);
                            dArr3[6] = Math.sin(dA2);
                            dArr3[9] = -Math.sin(dA2);
                            dArr3[10] = Math.cos(dA2);
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173150:
                        if (strNextKey.equals("rotateY")) {
                            double dA3 = a(map, strNextKey);
                            dArr3[0] = Math.cos(dA3);
                            dArr3[i] = -Math.sin(dA3);
                            dArr3[8] = Math.sin(dA3);
                            dArr3[10] = Math.cos(dA3);
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    case 1384173151:
                        if (strNextKey.equals("rotateZ")) {
                            c2 = c2;
                            c3 = c3;
                            c4 = c4;
                            size2 = size2;
                            c = 0;
                            double dA4 = a(map, strNextKey);
                            dArr3[c] = Math.cos(dA4);
                            dArr3[1] = Math.sin(dA4);
                            dArr3[4] = -Math.sin(dA4);
                            dArr3[5] = Math.cos(dA4);
                        }
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                    default:
                        c2 = c2;
                        c3 = c3;
                        c4 = c4;
                        size2 = size2;
                        g12.s("ReactNative", "Unsupported transform type: ".concat(strNextKey));
                        break;
                }
                vv.z(dArr, dArr, dArr3);
                i8++;
                c2 = c2;
                c3 = c3;
                c4 = c4;
                size2 = size2;
                i = 2;
            }
        }
        char c5 = c2;
        char c6 = c3;
        char c7 = c4;
        if (dArr2 != null) {
            vv.C(dArr3);
            double d12 = -dArr2[0];
            double d13 = -dArr2[1];
            double d14 = -dArr2[2];
            dArr3[c7] = d12;
            dArr3[c6] = d13;
            dArr3[c5] = d14;
            vv.z(dArr, dArr, dArr3);
        }
    }

    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);
}
