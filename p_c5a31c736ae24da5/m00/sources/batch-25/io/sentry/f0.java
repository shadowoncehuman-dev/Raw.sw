package io.sentry;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 extends a0 {
    public final g1 e;
    public final m1 f;
    public final ILogger g;

    public f0(g1 g1Var, m1 m1Var, ILogger iLogger, long j, int i) {
        super(g1Var, iLogger, j, i);
        io.sentry.util.c.s(g1Var, "Scopes are required.");
        this.e = g1Var;
        io.sentry.util.c.s(m1Var, "Serializer is required.");
        this.f = m1Var;
        io.sentry.util.c.s(iLogger, "Logger is required.");
        this.g = iLogger;
    }

    public static void c(f0 f0Var, File file, io.sentry.hints.h hVar) {
        boolean zA = hVar.a();
        ILogger iLogger = f0Var.g;
        if (zA) {
            iLogger.t(r5.INFO, "File not deleted since retry was marked. %s.", new Object[]{file.getAbsolutePath()});
            return;
        }
        try {
            if (!file.delete()) {
                iLogger.t(r5.ERROR, "Failed to delete '%s' %s", new Object[]{file.getAbsolutePath(), "after trying to capture it"});
            }
        } catch (Throwable th) {
            iLogger.k(r5.ERROR, th, "Failed to delete '%s' %s", new Object[]{file.getAbsolutePath(), "after trying to capture it"});
        }
        iLogger.t(r5.DEBUG, "Deleted file %s.", new Object[]{file.getAbsolutePath()});
    }

    public final boolean a(String str) {
        return str.endsWith(".envelope");
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0115, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0117, code lost:
    
        c(r8, r9, (io.sentry.hints.h) r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0140, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0160, code lost:
    
        if (r2 != null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0163, code lost:
    
        return;
     */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Attempt to invoke virtual method 'int java.lang.Object.hashCode()' on a null object reference
    	at Oo00oo0OoO0o00.O00Oo000O0O000o.hashCode(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:9)
    	at java.util.HashMap.hash(HashMap.java:337)
    	at java.util.HashMap.getNode(HashMap.java:576)
    	at java.util.HashMap.containsKey(HashMap.java:602)
    	at oOo0o000o0o00O0.Oo00o0O0OoooOO.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:8)
    	at oOo00oOOoOO.OOOO000oooO0O.O0OO00O0oooo0o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:179)
    	at o0o0000O0o0O.O0OO00O0oooo0o.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:40)
    	at o0o0000O0o0O.O0OO00O0oooo0o.o0o0oOO0O00O00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:205)
    	at o0o0000O0o0O.O0OO00O0oooo0o.o00O0Oo0o0O(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:12)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.OOOOOo0o000oO00(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:140)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.oooooooo0Oo(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:30)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.O0Oo00Oo00o(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:13)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.O0ooOOOO00OOOOO(r8-map-id-4595fbb5d27103c3854e5b8bf1f5e2ce65f1c1ddbda60fa504230c74122936bd:111)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.io.File r9, io.sentry.l0 r10) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.f0.b(java.io.File, io.sentry.l0):void");
    }
}
