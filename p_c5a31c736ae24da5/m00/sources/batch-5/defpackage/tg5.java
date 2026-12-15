package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tg5 implements uu4 {
    public static final Charset f = Charset.forName("UTF-8");
    public static final j32 g = new j32("key", bv0.q(bv0.o(qg5.class, new fn(1))));
    public static final j32 h = new j32("value", bv0.q(bv0.o(qg5.class, new fn(2))));
    public static final dd3 i = new dd3(1);
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final tu4 d;
    public final ug5 e = new ug5(this);

    public tg5(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, tu4 tu4Var) {
        this.a = byteArrayOutputStream;
        this.b = map;
        this.c = map2;
        this.d = tu4Var;
    }

    public static int h(j32 j32Var) {
        qg5 qg5Var = (qg5) ((Annotation) j32Var.b.get(qg5.class));
        if (qg5Var != null) {
            return qg5Var.tag();
        }
        throw new zr1("Field has no @Protobuf config");
    }

    public final uu4 a(j32 j32Var, Object obj) throws IOException {
        f(j32Var, obj, true);
        return this;
    }

    public final void b(j32 j32Var, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return;
        }
        qg5 qg5Var = (qg5) ((Annotation) j32Var.b.get(qg5.class));
        if (qg5Var == null) {
            throw new zr1("Field has no @Protobuf config");
        }
        int iOrdinal = qg5Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            i(qg5Var.tag() << 3);
            i(i2);
        } else if (iOrdinal == 1) {
            i(qg5Var.tag() << 3);
            i((i2 << 1) ^ (i2 >> 31));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            i((qg5Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i2).array());
        }
    }

    public final void c(j32 j32Var, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return;
        }
        qg5 qg5Var = (qg5) ((Annotation) j32Var.b.get(qg5.class));
        if (qg5Var == null) {
            throw new zr1("Field has no @Protobuf config");
        }
        int iOrdinal = qg5Var.intEncoding().ordinal();
        if (iOrdinal == 0) {
            i(qg5Var.tag() << 3);
            j(j);
        } else if (iOrdinal == 1) {
            i(qg5Var.tag() << 3);
            j((j >> 63) ^ (j << 1));
        } else {
            if (iOrdinal != 2) {
                return;
            }
            i((qg5Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final uu4 d(j32 j32Var, int i2) throws IOException {
        b(j32Var, i2, true);
        return this;
    }

    public final uu4 e(j32 j32Var, long j) throws IOException {
        c(j32Var, j, true);
        return this;
    }

    public final void f(j32 j32Var, Object obj, boolean z) throws IOException {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            i((h(j32Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            i(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                f(j32Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                g(i, j32Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            double dDoubleValue = ((Double) obj).doubleValue();
            if (z && dDoubleValue == 0.0d) {
                return;
            }
            i((h(j32Var) << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(dDoubleValue).array());
            return;
        }
        if (obj instanceof Float) {
            float fFloatValue = ((Float) obj).floatValue();
            if (z && fFloatValue == 0.0f) {
                return;
            }
            i((h(j32Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
            return;
        }
        if (obj instanceof Number) {
            c(j32Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            b(j32Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            i((h(j32Var) << 3) | 2);
            i(bArr.length);
            this.a.write(bArr);
            return;
        }
        tu4 tu4Var = (tu4) this.b.get(obj.getClass());
        if (tu4Var != null) {
            g(tu4Var, j32Var, obj, z);
            return;
        }
        tr7 tr7Var = (tr7) this.c.get(obj.getClass());
        if (tr7Var != null) {
            ug5 ug5Var = this.e;
            ug5Var.a = false;
            ug5Var.c = j32Var;
            ug5Var.b = z;
            tr7Var.a(obj, ug5Var);
            return;
        }
        if (obj instanceof mg5) {
            b(j32Var, ((mg5) obj).a(), true);
        } else if (obj instanceof Enum) {
            b(j32Var, ((Enum) obj).ordinal(), true);
        } else {
            g(this.d, j32Var, obj, z);
        }
    }

    public final void g(tu4 tu4Var, j32 j32Var, Object obj, boolean z) throws IOException {
        nq3 nq3Var = new nq3();
        nq3Var.x = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = nq3Var;
            try {
                tu4Var.a(obj, this);
                this.a = outputStream;
                long j = nq3Var.x;
                nq3Var.close();
                if (z && j == 0) {
                    return;
                }
                i((h(j32Var) << 3) | 2);
                j(j);
                tu4Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                nq3Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void i(int i2) throws IOException {
        while (true) {
            long j = i2 & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i2 & 127);
                return;
            } else {
                outputStream.write((i2 & 127) | 128);
                i2 >>>= 7;
            }
        }
    }

    public final void j(long j) throws IOException {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
