package io.sentry;

import java.util.Enumeration;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class l extends io.sentry.protocol.e {
    public final io.sentry.protocol.e A;
    public final io.sentry.protocol.e B;
    public final j4 C;
    public final io.sentry.protocol.e z;

    public l(io.sentry.protocol.e eVar, io.sentry.protocol.e eVar2, io.sentry.protocol.e eVar3, j4 j4Var) {
        this.z = eVar;
        this.A = eVar2;
        this.B = eVar3;
        this.C = j4Var;
    }

    public final io.sentry.protocol.e A() {
        io.sentry.protocol.e eVar = new io.sentry.protocol.e();
        eVar.m(this.z);
        eVar.m(this.A);
        eVar.m(this.B);
        return eVar;
    }

    @Override // io.sentry.protocol.e
    public final void a() {
        z().a();
    }

    @Override // io.sentry.protocol.e
    public final boolean b(Object obj) {
        throw null;
    }

    @Override // io.sentry.protocol.e
    public final Set c() {
        return A().x.entrySet();
    }

    @Override // io.sentry.protocol.e
    public final Object d(Object obj) {
        Object objD = this.B.d(obj);
        if (objD != null) {
            return objD;
        }
        Object objD2 = this.A.d(obj);
        return objD2 != null ? objD2 : this.z.d(obj);
    }

    @Override // io.sentry.protocol.e
    public final io.sentry.protocol.a e() {
        io.sentry.protocol.a aVarE = this.B.e();
        if (aVarE != null) {
            return aVarE;
        }
        io.sentry.protocol.a aVarE2 = this.A.e();
        return aVarE2 != null ? aVarE2 : this.z.e();
    }

    @Override // io.sentry.protocol.e
    public final io.sentry.protocol.h f() {
        io.sentry.protocol.h hVarF = this.B.f();
        if (hVarF != null) {
            return hVarF;
        }
        io.sentry.protocol.h hVarF2 = this.A.f();
        return hVarF2 != null ? hVarF2 : this.z.f();
    }

    @Override // io.sentry.protocol.e
    public final io.sentry.protocol.j g() {
        io.sentry.protocol.j jVarG = this.B.g();
        if (jVarG != null) {
            return jVarG;
        }
        io.sentry.protocol.j jVarG2 = this.A.g();
        return jVarG2 != null ? jVarG2 : this.z.g();
    }

    @Override // io.sentry.protocol.e
    public final io.sentry.protocol.q h() {
        io.sentry.protocol.q qVarH = this.B.h();
        if (qVarH != null) {
            return qVarH;
        }
        io.sentry.protocol.q qVarH2 = this.A.h();
        return qVarH2 != null ? qVarH2 : this.z.h();
    }

    @Override // io.sentry.protocol.e
    public final io.sentry.protocol.y i() {
        io.sentry.protocol.y yVarI = this.B.i();
        if (yVarI != null) {
            return yVarI;
        }
        io.sentry.protocol.y yVarI2 = this.A.i();
        return yVarI2 != null ? yVarI2 : this.z.i();
    }

    @Override // io.sentry.protocol.e
    public final f7 j() {
        f7 f7VarJ = this.B.j();
        if (f7VarJ != null) {
            return f7VarJ;
        }
        f7 f7VarJ2 = this.A.j();
        return f7VarJ2 != null ? f7VarJ2 : this.z.j();
    }

    @Override // io.sentry.protocol.e
    public final Enumeration k() {
        return A().x.keys();
    }

    @Override // io.sentry.protocol.e
    public final Object l(Object obj, String str) {
        return z().l(obj, str);
    }

    @Override // io.sentry.protocol.e
    public final void m(io.sentry.protocol.e eVar) {
        throw null;
    }

    @Override // io.sentry.protocol.e
    public final Object n(String str) {
        return z().n(str);
    }

    @Override // io.sentry.protocol.e
    public final void o(io.sentry.protocol.a aVar) {
        z().o(aVar);
    }

    @Override // io.sentry.protocol.e
    public final void p(io.sentry.protocol.d dVar) {
        z().p(dVar);
    }

    @Override // io.sentry.protocol.e
    public final void q(io.sentry.protocol.h hVar) {
        z().q(hVar);
    }

    @Override // io.sentry.protocol.e
    public final void r(io.sentry.protocol.j jVar) {
        throw null;
    }

    @Override // io.sentry.protocol.e
    public final void s(io.sentry.protocol.m mVar) {
        z().s(mVar);
    }

    @Override // io.sentry.protocol.e
    public final void serialize(n3 n3Var, ILogger iLogger) {
        A().serialize(n3Var, iLogger);
    }

    @Override // io.sentry.protocol.e
    public final void t(io.sentry.protocol.q qVar) {
        z().t(qVar);
    }

    @Override // io.sentry.protocol.e
    public final void u(io.sentry.protocol.s sVar) {
        z().u(sVar);
    }

    @Override // io.sentry.protocol.e
    public final void v(io.sentry.protocol.y yVar) {
        z().v(yVar);
    }

    @Override // io.sentry.protocol.e
    public final void w(io.sentry.protocol.g0 g0Var) {
        z().w(g0Var);
    }

    @Override // io.sentry.protocol.e
    public final void x(f7 f7Var) {
        z().x(f7Var);
    }

    public final io.sentry.protocol.e z() {
        int i = k.a[this.C.ordinal()];
        io.sentry.protocol.e eVar = this.B;
        if (i == 1) {
            return eVar;
        }
        if (i != 2) {
            return i != 3 ? eVar : this.z;
        }
        return this.A;
    }
}
