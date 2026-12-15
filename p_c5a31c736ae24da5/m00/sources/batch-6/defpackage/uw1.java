package defpackage;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class uw1 {
    public final int a;
    public final int b;
    public final long c;
    public final byte[] d;

    public uw1(long j, byte[] bArr, int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = bArr;
    }

    public static uw1 a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new uw1(new byte[]{(byte) (str.charAt(0) - '0')}, 1, 1);
        }
        byte[] bytes = str.getBytes(yw1.d0);
        return new uw1(bytes, 1, bytes.length);
    }

    public static uw1 b(String str) {
        byte[] bytes = str.concat("\u0000").getBytes(yw1.d0);
        return new uw1(bytes, 2, bytes.length);
    }

    public static uw1 c(long j, ByteOrder byteOrder) {
        return d(new long[]{j}, byteOrder);
    }

    public static uw1 d(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[yw1.U[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j : jArr) {
            byteBufferWrap.putInt((int) j);
        }
        return new uw1(byteBufferWrap.array(), 4, jArr.length);
    }

    public static uw1 e(ww1[] ww1VarArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[yw1.U[5] * ww1VarArr.length]);
        byteBufferWrap.order(byteOrder);
        for (ww1 ww1Var : ww1VarArr) {
            byteBufferWrap.putInt((int) ww1Var.a);
            byteBufferWrap.putInt((int) ww1Var.b);
        }
        return new uw1(byteBufferWrap.array(), 5, ww1VarArr.length);
    }

    public static uw1 f(int i, ByteOrder byteOrder) {
        return g(new int[]{i}, byteOrder);
    }

    public static uw1 g(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[yw1.U[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i : iArr) {
            byteBufferWrap.putShort((short) i);
        }
        return new uw1(byteBufferWrap.array(), 3, iArr.length);
    }

    public final double h(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objK instanceof String) {
            return Double.parseDouble((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof ww1[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        ww1[] ww1VarArr = (ww1[]) objK;
        if (ww1VarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        ww1 ww1Var = ww1VarArr[0];
        return ww1Var.a / ww1Var.b;
    }

    public final int i(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objK instanceof String) {
            return Integer.parseInt((String) objK);
        }
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objK instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objK;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String j(ByteOrder byteOrder) throws Throwable {
        Object objK = k(byteOrder);
        if (objK == null) {
            return null;
        }
        if (objK instanceof String) {
            return (String) objK;
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        if (objK instanceof long[]) {
            long[] jArr = (long[]) objK;
            while (i < jArr.length) {
                sb.append(jArr[i]);
                i++;
                if (i != jArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof int[]) {
            int[] iArr = (int[]) objK;
            while (i < iArr.length) {
                sb.append(iArr[i]);
                i++;
                if (i != iArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (objK instanceof double[]) {
            double[] dArr = (double[]) objK;
            while (i < dArr.length) {
                sb.append(dArr[i]);
                i++;
                if (i != dArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }
        if (!(objK instanceof ww1[])) {
            return null;
        }
        ww1[] ww1VarArr = (ww1[]) objK;
        while (i < ww1VarArr.length) {
            sb.append(ww1VarArr[i].a);
            sb.append('/');
            sb.append(ww1VarArr[i].b);
            i++;
            if (i != ww1VarArr.length) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0134 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0032: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:51), block:B:17:0x0032 */
    /* JADX WARN: Type inference failed for: r13v14, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v15, types: [long[]] */
    /* JADX WARN: Type inference failed for: r13v16, types: [ww1[]] */
    /* JADX WARN: Type inference failed for: r13v17, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v18, types: [int[]] */
    /* JADX WARN: Type inference failed for: r13v19, types: [ww1[]] */
    /* JADX WARN: Type inference failed for: r13v20, types: [double[]] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r13v22, types: [double[]] */
    public final Serializable k(ByteOrder byteOrder) throws Throwable {
        Throwable th;
        IOException e;
        sw1 sw1Var;
        InputStream inputStream;
        String str;
        byte b;
        ?? r13;
        byte[] bArr = this.d;
        InputStream inputStream2 = null;
        try {
            try {
                sw1Var = new sw1(bArr);
                try {
                    sw1Var.z = byteOrder;
                    int i = this.a;
                    int length = 0;
                    int i2 = this.b;
                    switch (i) {
                        case 1:
                        case 6:
                            if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                str = new String(bArr, yw1.d0);
                                try {
                                    sw1Var.close();
                                    return str;
                                } catch (IOException e2) {
                                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e2);
                                    return str;
                                }
                            }
                            String str2 = new String(new char[]{(char) (b + 48)});
                            try {
                                sw1Var.close();
                                return str2;
                            } catch (IOException e3) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e3);
                                return str2;
                            }
                        case 2:
                        case 7:
                            if (i2 >= yw1.V.length) {
                                int i3 = 0;
                                while (true) {
                                    byte[] bArr2 = yw1.V;
                                    if (i3 >= bArr2.length) {
                                        length = bArr2.length;
                                    } else if (bArr[i3] == bArr2[i3]) {
                                        i3++;
                                    }
                                }
                            }
                            StringBuilder sb = new StringBuilder();
                            try {
                                while (length < i2) {
                                    byte b2 = bArr[length];
                                    if (b2 == 0) {
                                        str = sb.toString();
                                        try {
                                            sw1Var.close();
                                            return str;
                                        } catch (IOException e4) {
                                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e4);
                                            return str;
                                        }
                                    }
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                sw1Var.close();
                                return str;
                            } catch (IOException e5) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e5);
                                return str;
                            }
                            str = sb.toString();
                        case 3:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = sw1Var.readUnsignedShort();
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e6) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e6);
                                return r13;
                            }
                        case 4:
                            r13 = new long[i2];
                            while (length < i2) {
                                r13[length] = ((long) sw1Var.readInt()) & 4294967295L;
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e7) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e7);
                                return r13;
                            }
                        case 5:
                            r13 = new ww1[i2];
                            while (length < i2) {
                                r13[length] = new ww1(((long) sw1Var.readInt()) & 4294967295L, ((long) sw1Var.readInt()) & 4294967295L);
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e8) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e8);
                                return r13;
                            }
                        case 8:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = sw1Var.readShort();
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e9) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e9);
                                return r13;
                            }
                        case 9:
                            r13 = new int[i2];
                            while (length < i2) {
                                r13[length] = sw1Var.readInt();
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e10) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e10);
                                return r13;
                            }
                        case 10:
                            r13 = new ww1[i2];
                            while (length < i2) {
                                r13[length] = new ww1(sw1Var.readInt(), sw1Var.readInt());
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e11) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e11);
                                return r13;
                            }
                        case 11:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = sw1Var.readFloat();
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e12) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e12);
                                return r13;
                            }
                        case 12:
                            r13 = new double[i2];
                            while (length < i2) {
                                r13[length] = sw1Var.readDouble();
                                length++;
                            }
                            try {
                                sw1Var.close();
                                return r13;
                            } catch (IOException e13) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e13);
                                return r13;
                            }
                        default:
                            try {
                                sw1Var.close();
                                return null;
                            } catch (IOException e14) {
                                Log.e("ExifInterface", "IOException occurred while closing InputStream", e14);
                                return null;
                            }
                    }
                } catch (IOException e15) {
                    e = e15;
                    Log.w("ExifInterface", "IOException occurred during reading a value", e);
                    if (sw1Var != null) {
                        try {
                            sw1Var.close();
                        } catch (IOException e16) {
                            Log.e("ExifInterface", "IOException occurred while closing InputStream", e16);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    try {
                        inputStream2.close();
                    } catch (IOException e17) {
                        Log.e("ExifInterface", "IOException occurred while closing InputStream", e17);
                    }
                }
                throw th;
            }
        } catch (IOException e18) {
            e = e18;
            sw1Var = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (IOException e19) {
                    Log.e("ExifInterface", "IOException occurred while closing InputStream", e19);
                }
            }
            throw th;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(yw1.T[this.a]);
        sb.append(", data length:");
        return dr0.l(sb, this.d.length, ")");
    }

    public uw1(byte[] bArr, int i, int i2) {
        this(-1L, bArr, i, i2);
    }
}
