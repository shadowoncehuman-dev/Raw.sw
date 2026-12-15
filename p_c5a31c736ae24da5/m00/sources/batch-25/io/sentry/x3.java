package io.sentry;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class x3 {
    public Serializable a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x3(Boolean bool, Double d, Double d2, Boolean bool2, Double d3) {
        this.a = bool;
        this.b = d;
        this.c = d2;
        this.d = Boolean.valueOf(bool.booleanValue() && bool2.booleanValue());
        this.e = d3;
    }

    public static x3 a(x6 x6Var, c cVar, r6 r6Var) {
        if (r6Var != null) {
            String effectiveOrgId = r6Var.getEffectiveOrgId();
            String strB = cVar.b("sentry-org_id");
            String strTrim = (strB == null || strB.trim().isEmpty()) ? null : strB.trim();
            if ((effectiveOrgId != null && strTrim != null && !effectiveOrgId.equals(strTrim)) || (r6Var.isStrictTraceContinuation() && ((effectiveOrgId != null || strTrim != null) && (effectiveOrgId == null || !effectiveOrgId.equals(strTrim))))) {
                r6Var.getLogger().t(r5.DEBUG, "Not continuing trace due to strict org ID validation failure.", new Object[0]);
                return new x3();
            }
        }
        return new x3(x6Var.a, new h7(), x6Var.b, cVar, x6Var.c);
    }

    public x3(Boolean bool, Double d, Double d2) {
        this(bool, d, d2, Boolean.FALSE, (Double) null);
    }

    public x3(Boolean bool, Double d) {
        this(bool, d, (Double) null, Boolean.FALSE, (Double) null);
    }

    public x3() {
        this(new io.sentry.protocol.w(), new h7(), (h7) null, (c) null, (Boolean) null);
    }

    public x3(io.sentry.protocol.w wVar, h7 h7Var, h7 h7Var2, c cVar, Boolean bool) {
        this.b = wVar;
        this.c = h7Var;
        this.d = h7Var2;
        this.e = io.sentry.util.c.h(cVar, bool, null, null);
        this.a = bool;
    }

    public x3(x3 x3Var) {
        this((io.sentry.protocol.w) x3Var.b, (h7) x3Var.c, (h7) x3Var.d, (c) x3Var.e, (Boolean) x3Var.a);
    }

    public x3(io.sentry.android.core.c0 c0Var) {
        this.b = c0Var;
        this.c = null;
        this.d = null;
        this.a = null;
        this.e = null;
    }

    public x3(io.sentry.android.core.c0 c0Var, byte[] bArr) {
        this.b = c0Var;
        this.c = bArr;
        this.d = null;
        this.a = null;
        this.e = null;
    }

    public x3(io.sentry.android.core.c0 c0Var, byte[] bArr, ArrayList arrayList, ArrayList arrayList2, io.sentry.protocol.c cVar) {
        this.b = c0Var;
        this.c = bArr;
        this.d = arrayList;
        this.a = arrayList2;
        this.e = cVar;
    }
}
