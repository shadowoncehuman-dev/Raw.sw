package io.sentry;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f5 {
    public static final Charset d = Charset.forName("UTF-8");
    public final g5 a;
    public final Callable b;
    public byte[] c;

    public f5(g5 g5Var, byte[] bArr) {
        this.a = g5Var;
        this.c = bArr;
        this.b = null;
    }

    public static void a(long j, String str, long j2) throws io.sentry.exception.c {
        if (j > j2) {
            throw new io.sentry.exception.c(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    public static f5 b(m1 m1Var, io.sentry.clientreport.b bVar) {
        io.sentry.util.c.s(m1Var, "ISerializer is required.");
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new k60(m1Var, 13, bVar));
        return new f5(new g5(q5.resolve(bVar), new b5(cVar, 11), "application/json", null, null), new b5(cVar, 12));
    }

    public static f5 c(s3 s3Var, m1 m1Var) throws io.sentry.exception.c {
        File file = s3Var.I;
        if (file == null || !file.exists()) {
            throw new io.sentry.exception.c(dr0.j("Dropping perfetto profile chunk, because the trace file '", file != null ? file.getName() : "null", "' doesn't exist"));
        }
        AtomicReference atomicReference = new AtomicReference(null);
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new e5(m1Var, s3Var, atomicReference, file));
        return new f5(new g5(q5.ProfileChunk, -1, new b5(cVar, 0), s3Var.H, file.getName(), null, s3Var.C, null, new n0(1, atomicReference)), new b5(cVar, 1));
    }

    public static f5 d(s3 s3Var, m1 m1Var, d1 d1Var) {
        File file = s3Var.I;
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new e5(file, s3Var, d1Var, m1Var));
        return new f5(new g5(q5.ProfileChunk, new b5(cVar, 18), "application-json", file != null ? file.getName() : null, null, s3Var.C, null), new b5(cVar, 19));
    }

    public static f5 e(m1 m1Var, d7 d7Var) {
        io.sentry.util.c.s(m1Var, "ISerializer is required.");
        io.sentry.util.c.s(d7Var, "Session is required.");
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(new k60(m1Var, 10, d7Var));
        return new f5(new g5(q5.Session, new b5(cVar, 6), "application/json", null, null), new b5(cVar, 14));
    }

    public static byte[] i(LinkedHashMap linkedHashMap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (linkedHashMap.size() | 128));
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final io.sentry.clientreport.b f(m1 m1Var) throws IOException {
        g5 g5Var = this.a;
        if (g5Var == null || g5Var.B != q5.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), d));
        try {
            io.sentry.clientreport.b bVar = (io.sentry.clientreport.b) m1Var.b(bufferedReader, io.sentry.clientreport.b.class);
            bufferedReader.close();
            return bVar;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final byte[] g() {
        Callable callable;
        if (this.c == null && (callable = this.b) != null) {
            this.c = (byte[]) callable.call();
        }
        return this.c;
    }

    public final io.sentry.protocol.f0 h(m1 m1Var) throws IOException {
        g5 g5Var = this.a;
        if (g5Var == null || g5Var.B != q5.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(g()), d));
        try {
            io.sentry.protocol.f0 f0Var = (io.sentry.protocol.f0) m1Var.b(bufferedReader, io.sentry.protocol.f0.class);
            bufferedReader.close();
            return f0Var;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public f5(g5 g5Var, Callable callable) {
        this.a = g5Var;
        this.b = callable;
        this.c = null;
    }
}
