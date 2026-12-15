package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jb1 implements tg0 {
    public final su3 a;
    public final int b;
    public final q70[] c;
    public final w21 d;
    public jy1 e;
    public uv6 f;
    public int g;
    public pz h;

    public jb1(su3 su3Var, uv6 uv6Var, int i, jy1 jy1Var, w21 w21Var, v60 v60Var, boolean z) {
        kd7[] kd7VarArr;
        this.a = su3Var;
        this.f = uv6Var;
        this.b = i;
        this.e = jy1Var;
        this.d = w21Var;
        tv6 tv6Var = uv6Var.f[i];
        this.c = new q70[jy1Var.length()];
        for (int i2 = 0; i2 < this.c.length; i2++) {
            int i3 = jy1Var.i(i2);
            ue2 ue2Var = tv6Var.j[i3];
            if (ue2Var.r != null) {
                sv6 sv6Var = uv6Var.e;
                sv6Var.getClass();
                kd7VarArr = sv6Var.c;
            } else {
                kd7VarArr = null;
            }
            kd7[] kd7VarArr2 = kd7VarArr;
            int i4 = tv6Var.a;
            int i5 = i4 == 2 ? 4 : 0;
            long j = tv6Var.c;
            long j2 = uv6Var.g;
            this.c[i2] = new q70(new nh2(v60Var, !z ? 35 : 3, null, new jd7(i3, i4, j, -9223372036854775807L, j2, j2, ue2Var, 0, kd7VarArr2, i5, null, null), g06.B, null), tv6Var.a, ue2Var);
        }
    }

    @Override // defpackage.tg0
    public final void a() {
        for (q70 q70Var : this.c) {
            q70Var.x.a();
        }
    }

    @Override // defpackage.tg0
    public final void b() throws pz {
        pz pzVar = this.h;
        if (pzVar != null) {
            throw pzVar;
        }
        this.a.b();
    }

    @Override // defpackage.tg0
    public final long c(long j, ai6 ai6Var) {
        tv6 tv6Var = this.f.f[this.b];
        int iF = sq7.f(tv6Var.o, j, true);
        long[] jArr = tv6Var.o;
        long j2 = jArr[iF];
        return ai6Var.a(j, j2, (j2 >= j || iF >= tv6Var.k - 1) ? j2 : jArr[iF + 1]);
    }

    @Override // defpackage.tg0
    public final void d(hv3 hv3Var, long j, List list, b40 b40Var) {
        List list2;
        int iA;
        long jB;
        jy1 jy1Var;
        if (this.h != null) {
            return;
        }
        uv6 uv6Var = this.f;
        tv6[] tv6VarArr = uv6Var.f;
        int i = this.b;
        tv6 tv6Var = tv6VarArr[i];
        int i2 = tv6Var.k;
        long[] jArr = tv6Var.o;
        if (i2 == 0) {
            b40Var.y = !uv6Var.d;
            return;
        }
        if (list.isEmpty()) {
            iA = sq7.f(jArr, j, true);
            list2 = list;
        } else {
            list2 = list;
            iA = (int) (((d44) list2.get(list.size() - 1)).a() - ((long) this.g));
            if (iA < 0) {
                this.h = new pz();
                return;
            }
        }
        if (iA >= tv6Var.k) {
            b40Var.y = !this.f.d;
            return;
        }
        long j2 = hv3Var.a;
        long j3 = j - j2;
        uv6 uv6Var2 = this.f;
        if (uv6Var2.d) {
            tv6 tv6Var2 = uv6Var2.f[i];
            int i3 = tv6Var2.k - 1;
            jB = (tv6Var2.b(i3) + tv6Var2.o[i3]) - j2;
        } else {
            jB = -9223372036854775807L;
        }
        int length = this.e.length();
        e44[] e44VarArr = new e44[length];
        int i4 = 0;
        while (true) {
            jy1Var = this.e;
            if (i4 >= length) {
                break;
            }
            jy1Var.i(i4);
            e44VarArr[i4] = new y71(tv6Var, iA);
            i4++;
        }
        jy1Var.b(j2, j3, jB, list2, e44VarArr);
        long j4 = jArr[iA];
        long jB2 = tv6Var.b(iA) + j4;
        long j5 = list.isEmpty() ? j : -9223372036854775807L;
        int i5 = this.g + iA;
        int iD = this.e.d();
        q70 q70Var = this.c[iD];
        int i6 = this.e.i(iD);
        List list3 = tv6Var.n;
        ue2[] ue2VarArr = tv6Var.j;
        t78.s(ue2VarArr != null);
        t78.s(list3 != null);
        t78.s(iA < list3.size());
        String string = Integer.toString(ue2VarArr[i6].j);
        String string2 = ((Long) list3.get(iA)).toString();
        Uri uriO = eo7.O(tv6Var.l, tv6Var.m.replace("{bitrate}", string).replace("{Bitrate}", string).replace("{start time}", string2).replace("{start_time}", string2));
        SystemClock.elapsedRealtime();
        ue2 ue2VarL = this.e.l();
        int iM = this.e.m();
        Object objP = this.e.p();
        Map map = Collections.EMPTY_MAP;
        t78.o(uriO, "The uri must be set.");
        b40Var.z = new gs0(this.d, new f31(uriO, 0L, 1, null, map, 0L, -1L, null, 0), ue2VarL, iM, objP, j4, jB2, j5, -9223372036854775807L, i5, 1, j4, q70Var);
    }

    @Override // defpackage.tg0
    public final boolean e(og0 og0Var, boolean z, sw swVar, wo4 wo4Var) {
        x53 x53VarP = wo4Var.p(q58.A(this.e), swVar);
        if (!z || x53VarP == null || x53VarP.x != 2) {
            return false;
        }
        jy1 jy1Var = this.e;
        return jy1Var.n(jy1Var.e(og0Var.A), x53VarP.y);
    }

    @Override // defpackage.tg0
    public final boolean g(long j, og0 og0Var, List list) {
        if (this.h != null) {
            return false;
        }
        return this.e.f(j, og0Var, list);
    }

    @Override // defpackage.tg0
    public final int h(long j, List list) {
        return (this.h != null || this.e.length() < 2) ? list.size() : this.e.j(j, list);
    }

    @Override // defpackage.tg0
    public final void f(og0 og0Var) {
    }
}
