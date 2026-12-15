package io.sentry;

import java.io.IOException;
import java.io.Reader;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k2 implements m3 {
    public final io.sentry.vendor.gson.stream.a x;
    public final ArrayDeque y = new ArrayDeque();
    public int z = 0;

    public k2(Reader reader) {
        this.x = new io.sentry.vendor.gson.stream.a(reader);
    }

    @Override // io.sentry.m3
    public final void A(ILogger iLogger, AbstractMap abstractMap, String str) throws Throwable {
        Exception e;
        Throwable th;
        j2 j2Var = null;
        try {
            try {
                j2 j2Var2 = new j2(this.z, this.x.peek());
                this.y.addLast(j2Var2);
                try {
                    abstractMap.put(str, k0());
                    e(j2Var2);
                } catch (Exception e2) {
                    e = e2;
                    j2Var = j2Var2;
                    iLogger.k(r5.ERROR, e, "Error deserializing unknown key: %s", new Object[]{str});
                    if (j2Var != null) {
                        try {
                            w(j2Var);
                        } catch (Exception e3) {
                            iLogger.m(r5.ERROR, "Stream unrecoverable after unknown key deserialization failure.", e3);
                        }
                    }
                    e(j2Var);
                } catch (Throwable th2) {
                    th = th2;
                    j2Var = j2Var2;
                    e(j2Var);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e4) {
            e = e4;
        }
    }

    @Override // io.sentry.m3
    public final TimeZone I(ILogger iLogger) throws IOException {
        if (this.x.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            q();
            return null;
        }
        try {
            return TimeZone.getTimeZone(nextString());
        } catch (Exception e) {
            iLogger.m(r5.ERROR, "Error when deserializing TimeZone", e);
            return null;
        }
    }

    @Override // io.sentry.m3
    public final HashMap M(ILogger iLogger, y1 y1Var) throws IOException {
        boolean z;
        io.sentry.vendor.gson.stream.a aVar = this.x;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            q();
            return null;
        }
        l();
        HashMap map = new HashMap();
        if (aVar.hasNext()) {
            while (true) {
                String strS = aVar.S();
                j2 j2Var = new j2(this.z, aVar.peek());
                this.y.addLast(j2Var);
                try {
                    try {
                        map.put(strS, y1Var.a(this, iLogger));
                    } catch (Exception e) {
                        iLogger.m(r5.WARNING, "Failed to deserialize object in map.", e);
                        try {
                            w(j2Var);
                            z = true;
                        } catch (Exception e2) {
                            iLogger.m(r5.ERROR, "Stream unrecoverable, aborting map deserialization.", e2);
                            z = false;
                        }
                        if (!z) {
                            e(j2Var);
                            break;
                        }
                        j();
                        return map;
                    }
                    e(j2Var);
                    if (aVar.peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && aVar.peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                } catch (Throwable th) {
                    e(j2Var);
                    throw th;
                }
            }
        }
        j();
        return map;
    }

    @Override // io.sentry.m3
    public final String S() {
        return this.x.S();
    }

    @Override // io.sentry.m3
    public final Date Y(ILogger iLogger) throws IOException {
        if (this.x.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            q();
            return null;
        }
        String strNextString = nextString();
        if (strNextString == null) {
            return null;
        }
        try {
            return io.sentry.config.a.p(strNextString);
        } catch (Exception unused) {
            try {
                return io.sentry.config.a.q(strNextString);
            } catch (Exception e) {
                iLogger.m(r5.ERROR, "Error when deserializing millis timestamp format.", e);
                return null;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.x.close();
    }

    public final void e(j2 j2Var) {
        if (j2Var == null) {
            return;
        }
        ArrayDeque arrayDeque = this.y;
        if (arrayDeque.isEmpty() || arrayDeque.peekLast() != j2Var) {
            arrayDeque.remove(j2Var);
        } else {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.m3
    public final void g(boolean z) {
        this.x.y = z;
    }

    @Override // io.sentry.m3
    public final Object h0(ILogger iLogger, y1 y1Var) throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return y1Var.a(this, iLogger);
        }
        q();
        return null;
    }

    @Override // io.sentry.m3
    public final boolean hasNext() {
        return this.x.hasNext();
    }

    public final void i() {
        j2 j2Var = (j2) this.y.peekLast();
        if (j2Var != null) {
            j2Var.c = true;
        }
    }

    @Override // io.sentry.m3
    public final void j() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(aVar.peek());
            a2.j(sb, aVar.w());
            return;
        }
        int i2 = aVar.J;
        int i3 = i2 - 1;
        aVar.J = i3;
        aVar.K[i3] = null;
        int[] iArr = aVar.L;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        aVar.E = 0;
        this.z--;
    }

    @Override // io.sentry.m3
    public final Object k0() throws IOException {
        i2 i2Var = new i2();
        boolean zB = false;
        while (!zB) {
            int[] iArr = b2.a;
            io.sentry.vendor.gson.stream.a aVar = this.x;
            int i = iArr[aVar.peek().ordinal()];
            ArrayList arrayList = i2Var.a;
            switch (i) {
                case 1:
                    t0();
                    arrayList.add(new e2());
                    break;
                case 2:
                    n0();
                    zB = i2Var.b();
                    break;
                case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                    l();
                    arrayList.add(new f2());
                    break;
                case 4:
                    j();
                    zB = i2Var.b();
                    break;
                case 5:
                    arrayList.add(new g2(aVar.S()));
                    break;
                case 6:
                    zB = i2Var.c(new z1(this, 0));
                    break;
                case 7:
                    zB = i2Var.c(new z1(i2Var, this));
                    break;
                case 8:
                    zB = i2Var.c(new z1(this, 2));
                    break;
                case 9:
                    q();
                    zB = i2Var.c(new a2(0));
                    break;
                case 10:
                    zB = true;
                    break;
            }
        }
        d2 d2VarA = i2Var.a();
        if (d2VarA != null) {
            return d2VarA.getValue();
        }
        return null;
    }

    @Override // io.sentry.m3
    public final void l() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i != 1) {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(aVar.peek());
            a2.j(sb, aVar.w());
        } else {
            aVar.K(3);
            aVar.E = 0;
            i();
            this.z++;
        }
    }

    @Override // io.sentry.m3
    public final void n0() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(aVar.peek());
            a2.j(sb, aVar.w());
            return;
        }
        int i2 = aVar.J;
        aVar.J = i2 - 1;
        int[] iArr = aVar.L;
        int i3 = i2 - 2;
        iArr[i3] = iArr[i3] + 1;
        aVar.E = 0;
        this.z--;
    }

    @Override // io.sentry.m3
    public final Boolean nextBooleanOrNull() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Boolean.valueOf(p());
        }
        q();
        return null;
    }

    @Override // io.sentry.m3
    public final double nextDouble() {
        double dNextDouble = this.x.nextDouble();
        i();
        return dNextDouble;
    }

    @Override // io.sentry.m3
    public final Double nextDoubleOrNull() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Double.valueOf(nextDouble());
        }
        q();
        return null;
    }

    @Override // io.sentry.m3
    public final float nextFloat() throws IOException {
        double dNextDouble = this.x.nextDouble();
        i();
        return (float) dNextDouble;
    }

    @Override // io.sentry.m3
    public final Float nextFloatOrNull() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Float.valueOf(nextFloat());
        }
        q();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b9 */
    /* JADX WARN: Code duplicated, block: B:36:0x00ce */
    @Override // io.sentry.m3
    public final int nextInt() throws IOException {
        int i;
        double d;
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i2 = aVar.E;
        if (i2 == 0) {
            i2 = aVar.i();
        }
        if (i2 == 15) {
            long j = aVar.F;
            i = (int) j;
            if (j != i) {
                throw new NumberFormatException("Expected an int but was " + aVar.F + aVar.w());
            }
            aVar.E = 0;
            int[] iArr = aVar.L;
            int i3 = aVar.J - 1;
            iArr[i3] = iArr[i3] + 1;
        } else {
            if (i2 == 16) {
                aVar.H = new String(aVar.z, aVar.A, aVar.G);
                aVar.A += aVar.G;
            } else {
                if (i2 != 8 && i2 != 9 && i2 != 10) {
                    StringBuilder sb = new StringBuilder("Expected an int but was ");
                    sb.append(aVar.peek());
                    a2.j(sb, aVar.w());
                    return 0;
                }
                if (i2 == 10) {
                    aVar.H = aVar.J();
                } else {
                    aVar.H = aVar.G(i2 == 8 ? '\'' : '\"');
                }
                try {
                    i = Integer.parseInt(aVar.H);
                    aVar.E = 0;
                    int[] iArr2 = aVar.L;
                    int i4 = aVar.J - 1;
                    iArr2[i4] = iArr2[i4] + 1;
                } catch (NumberFormatException unused) {
                    aVar.E = 11;
                    d = Double.parseDouble(aVar.H);
                    i = (int) d;
                    if (i == d) {
                        a2.h(aVar.H, aVar.w(), "Expected an int but was ");
                        return 0;
                    }
                    aVar.H = null;
                    aVar.E = 0;
                    int[] iArr3 = aVar.L;
                    int i5 = aVar.J - 1;
                    iArr3[i5] = iArr3[i5] + 1;
                }
            }
            aVar.E = 11;
            d = Double.parseDouble(aVar.H);
            i = (int) d;
            if (i == d) {
                a2.h(aVar.H, aVar.w(), "Expected an int but was ");
                return 0;
            }
            aVar.H = null;
            aVar.E = 0;
            int[] iArr4 = aVar.L;
            int i6 = aVar.J - 1;
            iArr4[i6] = iArr4[i6] + 1;
        }
        i();
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009b */
    /* JADX WARN: Code duplicated, block: B:32:0x00b1 */
    @Override // io.sentry.m3
    public final long nextLong() throws IOException {
        long j;
        double d;
        long j2;
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i == 15) {
            aVar.E = 0;
            int[] iArr = aVar.L;
            int i2 = aVar.J - 1;
            iArr[i2] = iArr[i2] + 1;
            j = aVar.F;
        } else {
            if (i == 16) {
                aVar.H = new String(aVar.z, aVar.A, aVar.G);
                aVar.A += aVar.G;
            } else {
                if (i != 8 && i != 9 && i != 10) {
                    StringBuilder sb = new StringBuilder("Expected a long but was ");
                    sb.append(aVar.peek());
                    a2.j(sb, aVar.w());
                    return 0L;
                }
                if (i == 10) {
                    aVar.H = aVar.J();
                } else {
                    aVar.H = aVar.G(i == 8 ? '\'' : '\"');
                }
                try {
                    long j3 = Long.parseLong(aVar.H);
                    aVar.E = 0;
                    int[] iArr2 = aVar.L;
                    int i3 = aVar.J - 1;
                    iArr2[i3] = iArr2[i3] + 1;
                    j = j3;
                } catch (NumberFormatException unused) {
                    aVar.E = 11;
                    d = Double.parseDouble(aVar.H);
                    j2 = (long) d;
                    if (j2 == d) {
                        a2.h(aVar.H, aVar.w(), "Expected a long but was ");
                        return 0L;
                    }
                    aVar.H = null;
                    aVar.E = 0;
                    int[] iArr3 = aVar.L;
                    int i4 = aVar.J - 1;
                    iArr3[i4] = iArr3[i4] + 1;
                    j = j2;
                }
            }
            aVar.E = 11;
            d = Double.parseDouble(aVar.H);
            j2 = (long) d;
            if (j2 == d) {
                a2.h(aVar.H, aVar.w(), "Expected a long but was ");
                return 0L;
            }
            aVar.H = null;
            aVar.E = 0;
            int[] iArr4 = aVar.L;
            int i5 = aVar.J - 1;
            iArr4[i5] = iArr4[i5] + 1;
            j = j2;
        }
        i();
        return j;
    }

    @Override // io.sentry.m3
    public final Long nextLongOrNull() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Long.valueOf(nextLong());
        }
        q();
        return null;
    }

    @Override // io.sentry.m3
    public final String nextString() throws IOException {
        String str;
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i == 10) {
            str = aVar.J();
        } else if (i == 8) {
            str = aVar.G('\'');
        } else if (i == 9) {
            str = aVar.G('\"');
        } else if (i == 11) {
            str = aVar.H;
            aVar.H = null;
        } else if (i == 15) {
            str = Long.toString(aVar.F);
        } else {
            if (i != 16) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(aVar.peek());
                a2.j(sb, aVar.w());
                return null;
            }
            str = new String(aVar.z, aVar.A, aVar.G);
            aVar.A += aVar.G;
        }
        aVar.E = 0;
        int[] iArr = aVar.L;
        int i2 = aVar.J - 1;
        iArr[i2] = iArr[i2] + 1;
        i();
        return str;
    }

    @Override // io.sentry.m3
    public final String nextStringOrNull() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return nextString();
        }
        q();
        return null;
    }

    public final boolean p() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        boolean z = false;
        if (i == 5) {
            aVar.E = 0;
            int[] iArr = aVar.L;
            int i2 = aVar.J - 1;
            iArr[i2] = iArr[i2] + 1;
            z = true;
        } else {
            if (i != 6) {
                StringBuilder sb = new StringBuilder("Expected a boolean but was ");
                sb.append(aVar.peek());
                a2.j(sb, aVar.w());
                return false;
            }
            aVar.E = 0;
            int[] iArr2 = aVar.L;
            int i3 = aVar.J - 1;
            iArr2[i3] = iArr2[i3] + 1;
        }
        i();
        return z;
    }

    @Override // io.sentry.m3
    public final ArrayList p0(ILogger iLogger, y1 y1Var) throws IOException {
        boolean z;
        io.sentry.vendor.gson.stream.a aVar = this.x;
        if (aVar.peek() == io.sentry.vendor.gson.stream.b.NULL) {
            q();
            return null;
        }
        t0();
        ArrayList arrayList = new ArrayList();
        while (aVar.hasNext()) {
            j2 j2Var = new j2(this.z, aVar.peek());
            this.y.addLast(j2Var);
            try {
                try {
                    arrayList.add(y1Var.a(this, iLogger));
                } catch (Exception e) {
                    iLogger.m(r5.WARNING, "Failed to deserialize object in list.", e);
                    try {
                        w(j2Var);
                        z = true;
                    } catch (Exception e2) {
                        iLogger.m(r5.ERROR, "Stream unrecoverable, aborting list deserialization.", e2);
                        z = false;
                    }
                    if (!z) {
                        e(j2Var);
                        n0();
                        return arrayList;
                    }
                }
                e(j2Var);
            } catch (Throwable th) {
                e(j2Var);
                throw th;
            }
        }
        n0();
        return arrayList;
    }

    @Override // io.sentry.m3
    public final io.sentry.vendor.gson.stream.b peek() {
        return this.x.peek();
    }

    public final void q() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i != 7) {
            StringBuilder sb = new StringBuilder("Expected null but was ");
            sb.append(aVar.peek());
            a2.j(sb, aVar.w());
        } else {
            aVar.E = 0;
            int[] iArr = aVar.L;
            int i2 = aVar.J - 1;
            iArr[i2] = iArr[i2] + 1;
            i();
        }
    }

    @Override // io.sentry.m3
    public final void t0() throws IOException {
        io.sentry.vendor.gson.stream.a aVar = this.x;
        int i = aVar.E;
        if (i == 0) {
            i = aVar.i();
        }
        if (i != 3) {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(aVar.peek());
            a2.j(sb, aVar.w());
        } else {
            aVar.K(1);
            aVar.L[aVar.J - 1] = 0;
            aVar.E = 0;
            i();
            this.z++;
        }
    }

    public final void w(j2 j2Var) throws IOException {
        io.sentry.vendor.gson.stream.a aVar;
        while (true) {
            int i = this.z;
            int i2 = j2Var.a;
            aVar = this.x;
            if (i <= i2) {
                break;
            }
            io.sentry.vendor.gson.stream.b bVarPeek = aVar.peek();
            if (bVarPeek == io.sentry.vendor.gson.stream.b.END_OBJECT) {
                j();
            } else if (bVarPeek == io.sentry.vendor.gson.stream.b.END_ARRAY) {
                n0();
            } else {
                x();
            }
        }
        if (j2Var.c || aVar.peek() != j2Var.b) {
            return;
        }
        x();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x009d. Please report as an issue. */
    @Override // io.sentry.m3
    public final void x() throws IOException {
        io.sentry.vendor.gson.stream.a aVar;
        int i = 0;
        do {
            aVar = this.x;
            int i2 = aVar.E;
            if (i2 == 0) {
                i2 = aVar.i();
            }
            if (i2 == 3) {
                aVar.K(1);
            } else {
                if (i2 == 1) {
                    aVar.K(3);
                } else if (i2 == 4 || i2 == 2) {
                    aVar.J--;
                    i--;
                } else if (i2 == 14 || i2 == 10) {
                    while (true) {
                        int i3 = 0;
                        while (true) {
                            int i4 = aVar.A + i3;
                            if (i4 < aVar.B) {
                                char c = aVar.z[i4];
                                if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                                    if (c != '#') {
                                        if (c != ',') {
                                            if (c != '/' && c != '=') {
                                                if (c != '{' && c != '}' && c != ':') {
                                                    if (c != ';') {
                                                        switch (c) {
                                                            case '[':
                                                            case ']':
                                                                break;
                                                            case '\\':
                                                                break;
                                                            default:
                                                                i3++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    aVar.e();
                                }
                                aVar.A += i3;
                            } else {
                                aVar.A = i4;
                                if (!aVar.p(1)) {
                                }
                            }
                        }
                    }
                } else if (i2 == 8 || i2 == 12) {
                    aVar.m0('\'');
                } else if (i2 == 9 || i2 == 13) {
                    aVar.m0('\"');
                } else if (i2 == 16) {
                    aVar.A += aVar.G;
                }
                aVar.E = 0;
            }
            i++;
            aVar.E = 0;
        } while (i != 0);
        int[] iArr = aVar.L;
        int i5 = aVar.J - 1;
        iArr[i5] = iArr[i5] + 1;
        aVar.K[i5] = "null";
        i();
    }

    @Override // io.sentry.m3
    public final Integer y() throws IOException {
        if (this.x.peek() != io.sentry.vendor.gson.stream.b.NULL) {
            return Integer.valueOf(nextInt());
        }
        q();
        return null;
    }
}
