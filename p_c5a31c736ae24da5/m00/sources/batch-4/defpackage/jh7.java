package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jh7 extends no1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExpectedType b;

    public /* synthetic */ jh7(ExpectedType expectedType, int i) {
        this.a = i;
        this.b = expectedType;
    }

    public final ExpectedType c() {
        int i = this.a;
        return this.b;
    }

    public final Object e(Object obj, mh mhVar, boolean z) {
        switch (this.a) {
            case 0:
                return (Integer) obj;
            case 1:
                return (Long) obj;
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return (Double) obj;
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return (Float) obj;
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return (Boolean) obj;
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                return (String) obj;
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                return (ReadableArray) obj;
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                return (ReadableMap) obj;
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return (Dynamic) obj;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return obj;
            case 14:
                return (int[]) obj;
            case 15:
                return (long[]) obj;
            case 16:
                return (double[]) obj;
            case 17:
                return (float[]) obj;
            default:
                return (boolean[]) obj;
        }
    }

    public final Object f(Dynamic dynamic, mh mhVar, boolean z) throws DynamicCastException, fn7 {
        int i = 0;
        switch (this.a) {
            case 0:
                return Integer.valueOf((int) dynamic.asDouble());
            case 1:
                return Long.valueOf((long) dynamic.asDouble());
            case ma5.FLOAT_FIELD_NUMBER /* 2 */:
                return Double.valueOf(dynamic.asDouble());
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return Float.valueOf((float) dynamic.asDouble());
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return Boolean.valueOf(dynamic.asBoolean());
            case ma5.STRING_FIELD_NUMBER /* 5 */:
                String strAsString = dynamic.asString();
                if (strAsString != null) {
                    return strAsString;
                }
                throw new DynamicCastException(iz5.a.b(String.class));
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                ReadableArray readableArrayAsArray = dynamic.asArray();
                if (readableArrayAsArray != null) {
                    return readableArrayAsArray;
                }
                throw new DynamicCastException(iz5.a.b(ReadableArray.class));
            case ma5.DOUBLE_FIELD_NUMBER /* 7 */:
                ReadableMap readableMapAsMap = dynamic.asMap();
                if (readableMapAsMap != null) {
                    return readableMapAsMap;
                }
                throw new DynamicCastException(iz5.a.b(ReadableMap.class));
            case ma5.BYTES_FIELD_NUMBER /* 8 */:
                return dynamic;
            case 9:
                throw new fn7(iz5.a.b(Object.class));
            case 10:
                throw new fn7(iz5.a.b(Object.class));
            case 11:
                throw new fn7(iz5.a.b(Object.class));
            case 12:
                throw new fn7(iz5.a.b(Object.class));
            case 13:
                throw new fn7(iz5.a.b(Object.class));
            case 14:
                ReadableArray readableArrayAsArray2 = dynamic.asArray();
                if (readableArrayAsArray2 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size = readableArrayAsArray2.size();
                int[] iArr = new int[size];
                while (i < size) {
                    iArr[i] = readableArrayAsArray2.getInt(i);
                    i++;
                }
                return iArr;
            case 15:
                ReadableArray readableArrayAsArray3 = dynamic.asArray();
                if (readableArrayAsArray3 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size2 = readableArrayAsArray3.size();
                long[] jArr = new long[size2];
                while (i < size2) {
                    jArr[i] = (long) readableArrayAsArray3.getDouble(i);
                    i++;
                }
                return jArr;
            case 16:
                ReadableArray readableArrayAsArray4 = dynamic.asArray();
                if (readableArrayAsArray4 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size3 = readableArrayAsArray4.size();
                double[] dArr = new double[size3];
                while (i < size3) {
                    dArr[i] = readableArrayAsArray4.getDouble(i);
                    i++;
                }
                return dArr;
            case 17:
                ReadableArray readableArrayAsArray5 = dynamic.asArray();
                if (readableArrayAsArray5 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size4 = readableArrayAsArray5.size();
                float[] fArr = new float[size4];
                while (i < size4) {
                    fArr[i] = (float) readableArrayAsArray5.getDouble(i);
                    i++;
                }
                return fArr;
            default:
                ReadableArray readableArrayAsArray6 = dynamic.asArray();
                if (readableArrayAsArray6 == null) {
                    throw new DynamicCastException(iz5.a.b(ReadableArray.class));
                }
                int size5 = readableArrayAsArray6.size();
                boolean[] zArr = new boolean[size5];
                while (i < size5) {
                    zArr[i] = readableArrayAsArray6.getBoolean(i);
                    i++;
                }
                return zArr;
        }
    }
}
