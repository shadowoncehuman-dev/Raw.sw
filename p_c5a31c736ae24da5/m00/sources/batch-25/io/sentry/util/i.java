package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.a2;
import io.sentry.m3;
import io.sentry.r5;
import io.sentry.y1;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i implements m3 {
    public final ArrayDeque x;

    public i(Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.x = arrayDeque;
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, map));
    }

    @Override // io.sentry.m3
    public final void A(ILogger iLogger, AbstractMap abstractMap, String str) {
        int size = this.x.size();
        try {
            abstractMap.put(str, e());
        } catch (Exception e) {
            iLogger.k(r5.ERROR, e, "Error deserializing unknown key: %s", new Object[]{str});
            i(size);
        }
    }

    @Override // io.sentry.m3
    public final TimeZone I(ILogger iLogger) {
        String str = (String) e();
        if (str != null) {
            return TimeZone.getTimeZone(str);
        }
        return null;
    }

    @Override // io.sentry.m3
    public final HashMap M(ILogger iLogger, y1 y1Var) throws IOException {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (e() == null) {
                return null;
            }
            a2.m(peek(), "Expected null but was ");
            return null;
        }
        try {
            l();
            HashMap map = new HashMap();
            if (peek() == io.sentry.vendor.gson.stream.b.NAME) {
                while (true) {
                    String strS = S();
                    int size = this.x.size();
                    try {
                        map.put(strS, y1Var.a(this, iLogger));
                    } catch (Exception e) {
                        iLogger.m(r5.WARNING, "Failed to deserialize object in map.", e);
                        i(size);
                    }
                    if (peek() != io.sentry.vendor.gson.stream.b.BEGIN_OBJECT && peek() != io.sentry.vendor.gson.stream.b.NAME) {
                        break;
                    }
                }
            }
            j();
            return map;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // io.sentry.m3
    public final String S() {
        Map.Entry entry = (Map.Entry) this.x.peekLast();
        if (entry != null && entry.getKey() != null) {
            return (String) entry.getKey();
        }
        a2.m(peek(), "Expected a name but was ");
        return null;
    }

    @Override // io.sentry.m3
    public final Date Y(ILogger iLogger) {
        String str = (String) e();
        if (str == null) {
            return null;
        }
        try {
            return io.sentry.config.a.p(str);
        } catch (Exception unused) {
            try {
                return io.sentry.config.a.q(str);
            } catch (Exception e) {
                iLogger.m(r5.ERROR, "Error when deserializing millis timestamp format.", e);
                return null;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.x.clear();
    }

    public final Object e() throws IOException {
        try {
            ArrayDeque arrayDeque = this.x;
            Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
            if (entry == null) {
                return null;
            }
            Object value = entry.getValue();
            arrayDeque.removeLast();
            return value;
        } catch (Exception e) {
            throw new IOException(e);
        }
    }

    @Override // io.sentry.m3
    public final Object h0(ILogger iLogger, y1 y1Var) {
        ArrayDeque arrayDeque = this.x;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return null;
        }
        Object value = entry.getValue();
        if (iLogger != null) {
            return y1Var.a(this, iLogger);
        }
        arrayDeque.removeLast();
        return value;
    }

    @Override // io.sentry.m3
    public final boolean hasNext() {
        return !this.x.isEmpty();
    }

    public final void i(int i) {
        while (true) {
            ArrayDeque arrayDeque = this.x;
            if (arrayDeque.isEmpty() || arrayDeque.size() < i) {
                return;
            } else {
                arrayDeque.removeLast();
            }
        }
    }

    @Override // io.sentry.m3
    public final void j() {
        ArrayDeque arrayDeque = this.x;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.m3
    public final Object k0() {
        return e();
    }

    @Override // io.sentry.m3
    public final void l() {
        ArrayDeque arrayDeque = this.x;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            c82.l("No more entries");
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof Map)) {
            c82.l("Current token is not an object");
            return;
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_OBJECT));
        Iterator it = ((Map) value).entrySet().iterator();
        while (it.hasNext()) {
            arrayDeque.addLast((Map.Entry) it.next());
        }
    }

    @Override // io.sentry.m3
    public final void n0() {
        ArrayDeque arrayDeque = this.x;
        if (arrayDeque.size() > 1) {
            arrayDeque.removeLast();
        }
    }

    @Override // io.sentry.m3
    public final Boolean nextBooleanOrNull() {
        return (Boolean) e();
    }

    @Override // io.sentry.m3
    public final double nextDouble() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return ((Number) objE).doubleValue();
        }
        c82.l("Expected double");
        return 0.0d;
    }

    @Override // io.sentry.m3
    public final Double nextDoubleOrNull() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return Double.valueOf(((Number) objE).doubleValue());
        }
        return null;
    }

    @Override // io.sentry.m3
    public final float nextFloat() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return ((Number) objE).floatValue();
        }
        c82.l("Expected float");
        return 0.0f;
    }

    @Override // io.sentry.m3
    public final Float nextFloatOrNull() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return Float.valueOf(((Number) objE).floatValue());
        }
        return null;
    }

    @Override // io.sentry.m3
    public final int nextInt() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return ((Number) objE).intValue();
        }
        c82.l("Expected int");
        return 0;
    }

    @Override // io.sentry.m3
    public final long nextLong() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return ((Number) objE).longValue();
        }
        c82.l("Expected long");
        return 0L;
    }

    @Override // io.sentry.m3
    public final Long nextLongOrNull() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return Long.valueOf(((Number) objE).longValue());
        }
        return null;
    }

    @Override // io.sentry.m3
    public final String nextString() {
        String str = (String) e();
        if (str != null) {
            return str;
        }
        c82.l("Expected string");
        return null;
    }

    @Override // io.sentry.m3
    public final String nextStringOrNull() {
        return (String) e();
    }

    @Override // io.sentry.m3
    public final ArrayList p0(ILogger iLogger, y1 y1Var) throws IOException {
        if (peek() == io.sentry.vendor.gson.stream.b.NULL) {
            if (e() == null) {
                return null;
            }
            a2.m(peek(), "Expected null but was ");
            return null;
        }
        try {
            t0();
            ArrayList arrayList = new ArrayList();
            while (peek() != io.sentry.vendor.gson.stream.b.END_ARRAY) {
                int size = this.x.size();
                try {
                    arrayList.add(y1Var.a(this, iLogger));
                } catch (Exception e) {
                    iLogger.m(r5.WARNING, "Failed to deserialize object in list.", e);
                    i(size);
                }
            }
            n0();
            return arrayList;
        } catch (Exception e2) {
            throw new IOException(e2);
        }
    }

    @Override // io.sentry.m3
    public final io.sentry.vendor.gson.stream.b peek() {
        ArrayDeque arrayDeque = this.x;
        if (arrayDeque.isEmpty()) {
            return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
        }
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            return io.sentry.vendor.gson.stream.b.END_DOCUMENT;
        }
        if (entry.getKey() != null) {
            return io.sentry.vendor.gson.stream.b.NAME;
        }
        Object value = entry.getValue();
        if (value instanceof Map) {
            return io.sentry.vendor.gson.stream.b.BEGIN_OBJECT;
        }
        if (value instanceof List) {
            return io.sentry.vendor.gson.stream.b.BEGIN_ARRAY;
        }
        if (value instanceof String) {
            return io.sentry.vendor.gson.stream.b.STRING;
        }
        if (value instanceof Number) {
            return io.sentry.vendor.gson.stream.b.NUMBER;
        }
        if (value instanceof Boolean) {
            return io.sentry.vendor.gson.stream.b.BOOLEAN;
        }
        return value instanceof io.sentry.vendor.gson.stream.b ? (io.sentry.vendor.gson.stream.b) value : io.sentry.vendor.gson.stream.b.END_DOCUMENT;
    }

    @Override // io.sentry.m3
    public final void t0() {
        ArrayDeque arrayDeque = this.x;
        Map.Entry entry = (Map.Entry) arrayDeque.peekLast();
        if (entry == null) {
            c82.l("No more entries");
            return;
        }
        Object value = entry.getValue();
        if (!(value instanceof List)) {
            c82.l("Current token is not an object");
            return;
        }
        arrayDeque.removeLast();
        arrayDeque.addLast(new AbstractMap.SimpleEntry(null, io.sentry.vendor.gson.stream.b.END_ARRAY));
        List list = (List) value;
        for (int size = list.size() - 1; size >= 0; size--) {
            arrayDeque.addLast(new AbstractMap.SimpleEntry(null, list.get(size)));
        }
    }

    @Override // io.sentry.m3
    public final void x() {
        ArrayDeque arrayDeque = this.x;
        if (arrayDeque.isEmpty()) {
            return;
        }
        arrayDeque.removeLast();
    }

    @Override // io.sentry.m3
    public final Integer y() throws IOException {
        Object objE = e();
        if (objE instanceof Number) {
            return Integer.valueOf(((Number) objE).intValue());
        }
        return null;
    }

    @Override // io.sentry.m3
    public final void g(boolean z) {
    }
}
