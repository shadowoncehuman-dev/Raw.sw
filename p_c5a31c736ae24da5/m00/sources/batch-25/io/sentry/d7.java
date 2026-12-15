package io.sentry;

import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d7 implements l2 {
    public final String A;
    public final String B;
    public Boolean C;
    public c7 D;
    public Long E;
    public Double F;
    public final String G;
    public String H;
    public final String I;
    public final String J;
    public String K;
    public boolean L;
    public final io.sentry.util.a M = new io.sentry.util.a();
    public ConcurrentHashMap N;
    public final Date x;
    public Date y;
    public final AtomicInteger z;

    public d7(c7 c7Var, Date date, Date date2, int i, String str, String str2, Boolean bool, Long l, Double d, String str3, String str4, String str5, String str6, String str7) {
        this.D = c7Var;
        this.x = date;
        this.y = date2;
        this.z = new AtomicInteger(i);
        this.A = str;
        this.B = str2;
        this.C = bool;
        this.E = l;
        this.F = d;
        this.G = str3;
        this.H = str4;
        this.I = str5;
        this.J = str6;
        this.K = str7;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final d7 clone() {
        d7 d7Var = new d7(this.D, this.x, this.y, this.z.get(), this.A, this.B, this.C, this.E, this.F, this.G, this.H, this.I, this.J, this.K);
        d7Var.L = this.L;
        return d7Var;
    }

    public final void b() {
        c(new Date());
    }

    public final void c(Date date) {
        io.sentry.util.a aVar = this.M;
        aVar.e();
        try {
            this.C = null;
            if (this.D == c7.Ok) {
                this.D = this.L ? c7.Unhandled : c7.Exited;
            }
            if (date != null) {
                this.y = date;
            } else {
                this.y = new Date();
            }
            Date date2 = this.y;
            if (date2 != null) {
                this.F = Double.valueOf(Math.abs(date2.getTime() - this.x.getTime()) / 1000.0d);
                long time = this.y.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.E = Long.valueOf(time);
            }
            aVar.close();
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean d(c7 c7Var, String str, boolean z, String str2) {
        io.sentry.util.a aVar = this.M;
        aVar.e();
        boolean z2 = true;
        boolean z3 = false;
        try {
            if (c7Var != null) {
                this.D = c7Var;
                if (c7Var != c7.Ok) {
                    this.L = false;
                }
                z3 = true;
            }
            if (str != null) {
                this.H = str;
                z3 = true;
            }
            if (z) {
                this.z.addAndGet(1);
                z3 = true;
            }
            if (str2 != null) {
                this.K = str2;
            } else {
                z2 = z3;
            }
            if (z2) {
                this.C = null;
                Date date = new Date();
                this.y = date;
                long time = date.getTime();
                if (time < 0) {
                    time = Math.abs(time);
                }
                this.E = Long.valueOf(time);
            }
            aVar.close();
            return z2;
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void serialize(n3 n3Var, ILogger iLogger) {
        n3Var.l();
        String str = this.B;
        if (str != null) {
            n3Var.y("sid").d(str);
        }
        String str2 = this.A;
        if (str2 != null) {
            n3Var.y("did").d(str2);
        }
        if (this.C != null) {
            n3Var.y("init").w(this.C);
        }
        n3Var.y("started").v(iLogger, this.x);
        n3Var.y("status").v(iLogger, this.D.name().toLowerCase(Locale.ROOT));
        if (this.E != null) {
            n3Var.y("seq").q(this.E);
        }
        n3Var.y("errors").b(this.z.intValue());
        if (this.F != null) {
            n3Var.y("duration").q(this.F);
        }
        if (this.y != null) {
            n3Var.y("timestamp").v(iLogger, this.y);
        }
        if (this.K != null) {
            n3Var.y("abnormal_mechanism").v(iLogger, this.K);
        }
        if (this.L) {
            n3Var.y("non_terminating_unhandled_error").i(this.L);
        }
        n3Var.y("attrs");
        n3Var.l();
        n3Var.y("release").v(iLogger, this.J);
        String str3 = this.I;
        if (str3 != null) {
            n3Var.y("environment").v(iLogger, str3);
        }
        String str4 = this.G;
        if (str4 != null) {
            n3Var.y("ip_address").v(iLogger, str4);
        }
        if (this.H != null) {
            n3Var.y("user_agent").v(iLogger, this.H);
        }
        n3Var.j();
        ConcurrentHashMap concurrentHashMap = this.N;
        if (concurrentHashMap != null) {
            for (String str5 : concurrentHashMap.keySet()) {
                e.a(this.N, str5, n3Var, str5, iLogger);
            }
        }
        n3Var.j();
    }
}
