package io.sentry;

import io.sentry.protocol.DebugImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m2 implements m1 {
    public static final Charset c = Charset.forName("UTF-8");
    public final r6 a;
    public final HashMap b;

    public m2(r6 r6Var) {
        this.a = r6Var;
        HashMap map = new HashMap();
        this.b = map;
        map.put(io.sentry.protocol.a.class, new io.sentry.clientreport.a(4));
        map.put(g.class, new f(0));
        map.put(io.sentry.protocol.d.class, new io.sentry.clientreport.a(5));
        map.put(io.sentry.protocol.e.class, new io.sentry.clientreport.a(6));
        map.put(DebugImage.class, new io.sentry.clientreport.a(7));
        map.put(io.sentry.protocol.f.class, new io.sentry.clientreport.a(8));
        map.put(io.sentry.protocol.h.class, new io.sentry.clientreport.a(9));
        map.put(io.sentry.protocol.g.class, new io.sentry.clientreport.a(10));
        map.put(io.sentry.protocol.k.class, new io.sentry.clientreport.a(12));
        map.put(io.sentry.protocol.m.class, new io.sentry.clientreport.a(14));
        map.put(io.sentry.protocol.b0.class, new io.sentry.clientreport.a(29));
        map.put(io.sentry.protocol.n.class, new io.sentry.clientreport.a(15));
        map.put(io.sentry.protocol.o.class, new io.sentry.clientreport.a(16));
        map.put(io.sentry.protocol.p.class, new io.sentry.clientreport.a(17));
        map.put(io.sentry.protocol.q.class, new io.sentry.clientreport.a(18));
        map.put(s3.class, new f(1));
        map.put(t3.class, new f(2));
        map.put(v3.class, new f(3));
        map.put(w3.class, new f(4));
        map.put(io.sentry.profilemeasurements.a.class, new io.sentry.clientreport.a(2));
        map.put(io.sentry.profilemeasurements.b.class, new io.sentry.clientreport.a(3));
        map.put(io.sentry.protocol.r.class, new io.sentry.clientreport.a(19));
        map.put(b4.class, new f(5));
        map.put(io.sentry.rrweb.a.class, new io.sentry.protocol.d0(9));
        map.put(io.sentry.rrweb.c.class, new io.sentry.protocol.d0(10));
        map.put(io.sentry.rrweb.g.class, new io.sentry.protocol.d0(12));
        map.put(io.sentry.rrweb.i.class, new io.sentry.protocol.d0(14));
        map.put(io.sentry.rrweb.j.class, new io.sentry.protocol.d0(16));
        map.put(io.sentry.rrweb.l.class, new io.sentry.protocol.d0(17));
        map.put(io.sentry.rrweb.m.class, new io.sentry.protocol.d0(18));
        map.put(io.sentry.protocol.t.class, new io.sentry.clientreport.a(20));
        map.put(io.sentry.protocol.u.class, new io.sentry.clientreport.a(21));
        map.put(a5.class, new f(7));
        map.put(g5.class, new f(8));
        map.put(h5.class, new f(9));
        map.put(io.sentry.protocol.v.class, new io.sentry.clientreport.a(22));
        map.put(q5.class, new f(10));
        map.put(r5.class, new f(11));
        map.put(s5.class, new f(12));
        map.put(u5.class, new f(15));
        map.put(y5.class, new f(18));
        map.put(io.sentry.protocol.x.class, new io.sentry.clientreport.a(24));
        map.put(io.sentry.protocol.y.class, new io.sentry.clientreport.a(25));
        map.put(t6.class, new f(19));
        map.put(io.sentry.protocol.z.class, new io.sentry.clientreport.a(26));
        map.put(io.sentry.protocol.a0.class, new io.sentry.clientreport.a(27));
        map.put(io.sentry.protocol.c0.class, new io.sentry.clientreport.a(28));
        map.put(s4.class, new f(6));
        map.put(io.sentry.protocol.e0.class, new io.sentry.protocol.d0(0));
        map.put(io.sentry.protocol.f0.class, new io.sentry.protocol.d0(1));
        map.put(d7.class, new f(21));
        map.put(f7.class, new f(22));
        map.put(h7.class, new f(23));
        map.put(j7.class, new f(24));
        map.put(io.sentry.protocol.i0.class, new io.sentry.protocol.d0(2));
        map.put(io.sentry.protocol.l.class, new io.sentry.clientreport.a(13));
        map.put(q7.class, new f(26));
        map.put(io.sentry.clientreport.b.class, new io.sentry.clientreport.a(0));
        map.put(io.sentry.protocol.k0.class, new io.sentry.protocol.d0(4));
        map.put(io.sentry.protocol.j0.class, new io.sentry.protocol.d0(3));
    }

    @Override // io.sentry.m1
    public final void a(Object obj, Writer writer) throws IOException {
        io.sentry.util.c.s(obj, "The entity is required.");
        r6 r6Var = this.a;
        ILogger logger = r6Var.getLogger();
        r5 r5Var = r5.DEBUG;
        if (logger.x(r5Var)) {
            r6Var.getLogger().t(r5Var, "Serializing object: %s", new Object[]{f(obj, r6Var.isEnablePrettySerializationOutput())});
        }
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(writer, r6Var.getMaxDepth());
        ((sw) cVar.z).J(cVar, r6Var.getLogger(), obj);
        writer.flush();
    }

    @Override // io.sentry.m1
    public final Object b(Reader reader, Class cls) {
        Object objK0;
        r6 r6Var = this.a;
        try {
            k2 k2Var = new k2(reader);
            try {
                y1 y1Var = (y1) this.b.get(cls);
                if (y1Var != null) {
                    objK0 = cls.cast(y1Var.a(k2Var, r6Var.getLogger()));
                } else {
                    if (!cls.isArray() && !Collection.class.isAssignableFrom(cls) && !String.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
                        k2Var.close();
                        return null;
                    }
                    objK0 = k2Var.k0();
                }
                k2Var.close();
                return objK0;
            } catch (Throwable th) {
                try {
                    k2Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            r6Var.getLogger().m(r5.ERROR, "Error when deserializing", e);
            return null;
        }
    }

    @Override // io.sentry.m1
    public final io.sentry.internal.debugmeta.c c(BufferedInputStream bufferedInputStream) {
        r6 r6Var = this.a;
        try {
            return r6Var.getEnvelopeReader().a(bufferedInputStream);
        } catch (IOException e) {
            r6Var.getLogger().m(r5.ERROR, "Error deserializing envelope.", e);
            return null;
        }
    }

    @Override // io.sentry.m1
    public final String d(Map map) {
        return f(map, false);
    }

    @Override // io.sentry.m1
    public final void e(io.sentry.internal.debugmeta.c cVar, OutputStream outputStream) throws IOException {
        r6 r6Var = this.a;
        io.sentry.util.c.s(cVar, "The SentryEnvelope object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), c), 512);
        try {
            ((a5) cVar.y).serialize(new io.sentry.internal.debugmeta.c(bufferedWriter, r6Var.getMaxDepth()), r6Var.getLogger());
            bufferedWriter.write("\n");
            for (f5 f5Var : (Iterable) cVar.z) {
                try {
                    byte[] bArrG = f5Var.g();
                    f5Var.a.serialize(new io.sentry.internal.debugmeta.c(bufferedWriter, r6Var.getMaxDepth()), r6Var.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(bArrG);
                    bufferedWriter.write("\n");
                } catch (Exception e) {
                    r6Var.getLogger().m(r5.ERROR, "Failed to create envelope item. Dropping it.", e);
                }
            }
            bufferedWriter.flush();
        } catch (Throwable th) {
            bufferedWriter.flush();
            throw th;
        }
    }

    public final String f(Object obj, boolean z) {
        StringWriter stringWriter = new StringWriter();
        r6 r6Var = this.a;
        io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(stringWriter, r6Var.getMaxDepth());
        if (z) {
            cVar.n("\t");
        }
        ((sw) cVar.z).J(cVar, r6Var.getLogger(), obj);
        return stringWriter.toString();
    }
}
