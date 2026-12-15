package io.sentry.android.ndk;

import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.anr.f;
import io.sentry.f4;
import io.sentry.f7;
import io.sentry.g;
import io.sentry.i4;
import io.sentry.ndk.NativeScope;
import io.sentry.p4;
import io.sentry.protocol.i0;
import io.sentry.r5;
import io.sentry.r6;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c extends i4 {
    public final r6 a;
    public final NativeScope b;

    public c(SentryAndroidOptions sentryAndroidOptions) {
        NativeScope nativeScope = new NativeScope();
        io.sentry.util.c.s(sentryAndroidOptions, "The SentryOptions object is required.");
        this.a = sentryAndroidOptions;
        this.b = nativeScope;
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void b() {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new p4(14, this));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync clearAttachments has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.f1
    public final void d(f7 f7Var, f4 f4Var) {
        r6 r6Var = this.a;
        if (f7Var == null) {
            return;
        }
        try {
            r6Var.getExecutorService().submit(new f(this, 3, f7Var));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync setTrace failed.", new Object[0]);
        }
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void h(String str) {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new f(this, 5, str));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync removeTag(%s) has an error.", str);
        }
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void j(String str, String str2) {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new b(this, str, str2, 0));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync setExtra(%s) has an error.", str);
        }
    }

    @Override // io.sentry.f1
    public final void m(i0 i0Var) {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new f(this, 2, i0Var));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync setUser has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.f1
    public final void o(g gVar) {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new f(this, 4, gVar));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync addBreadcrumb has an error.", new Object[0]);
        }
    }

    @Override // io.sentry.i4, io.sentry.f1
    public final void p(String str, String str2) {
        r6 r6Var = this.a;
        try {
            r6Var.getExecutorService().submit(new b(this, str, str2, 1));
        } catch (Throwable th) {
            r6Var.getLogger().k(r5.ERROR, th, "Scope sync setTag(%s) has an error.", str);
        }
    }
}
