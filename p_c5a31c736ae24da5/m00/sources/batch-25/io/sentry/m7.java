package io.sentry;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m7 {
    public final r6 a;

    public m7(r6 r6Var) {
        this.a = r6Var;
    }

    public final x3 a(io.sentry.internal.debugmeta.c cVar) {
        Double d = (Double) cVar.z;
        n7 n7Var = (n7) cVar.y;
        x3 x3Var = n7Var.A;
        if (x3Var != null) {
            return io.sentry.util.c.b(x3Var);
        }
        r6 r6Var = this.a;
        r6Var.getProfilesSampler();
        Double profilesSampleRate = r6Var.getProfilesSampleRate();
        Boolean boolValueOf = Boolean.valueOf(profilesSampleRate != null && profilesSampleRate.doubleValue() >= d.doubleValue());
        r6Var.getTracesSampler();
        x3 x3Var2 = n7Var.O;
        if (x3Var2 != null) {
            return io.sentry.util.c.b(x3Var2);
        }
        Double tracesSampleRate = r6Var.getTracesSampleRate();
        Double dValueOf = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Math.pow(2.0d, r6Var.getBackpressureMonitor().a()));
        if (dValueOf != null) {
            return new x3(Boolean.valueOf(dValueOf.doubleValue() >= d.doubleValue()), dValueOf, d, boolValueOf, profilesSampleRate);
        }
        Boolean bool = Boolean.FALSE;
        return new x3(bool, (Double) null, d, bool, (Double) null);
    }

    public final boolean b(double d) {
        Double profileSessionSampleRate = this.a.getProfileSessionSampleRate();
        return profileSessionSampleRate != null && profileSessionSampleRate.doubleValue() >= d;
    }
}
