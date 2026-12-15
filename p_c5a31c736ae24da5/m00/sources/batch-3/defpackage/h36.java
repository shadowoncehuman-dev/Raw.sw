package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class h36 extends ad1 {
    public final boolean c;
    public final m23 d;
    public final ky e;
    public boolean f;
    public final dc3 g;
    public final /* synthetic */ i36 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h36(i36 i36Var, ax axVar, ky kyVar, boolean z, m23 m23Var) {
        super(axVar);
        this.h = i36Var;
        this.f = false;
        this.e = kyVar;
        kyVar.a.getClass();
        this.c = z;
        this.d = m23Var;
        this.g = new dc3(i36Var.a, new g36(this));
        kyVar.a(new kv2(this, axVar, 3, false));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082 */
    public final void f(int i, Object obj) {
        char c;
        boolean zContains;
        or1 or1VarE = (or1) obj;
        if (this.f) {
            return;
        }
        boolean z = (i & 1) == 1;
        ax axVar = ((ad1) this).b;
        if (or1VarE == null) {
            if (z) {
                axVar.e(1, null);
                return;
            }
            return;
        }
        or1VarE.m0();
        sz2 sz2Var = or1VarE.y;
        ky kyVar = this.e;
        d23 d23Var = kyVar.a;
        l23 l23VarCreateImageTranscoder = this.d.createImageTranscoder(sz2Var, this.c);
        l23VarCreateImageTranscoder.getClass();
        or1VarE.m0();
        if (or1VarE.y == sz2.c) {
            c = 3;
        } else {
            or1VarE.m0();
            c = 2;
            if (l23VarCreateImageTranscoder.c(or1VarE.y)) {
                u66 u66Var = d23Var.i;
                u66Var.getClass();
                if (kc3.b(u66Var, or1VarE) != 0) {
                    c = 1;
                } else {
                    if (u66Var.a != -2) {
                        f33 f33Var = kc3.a;
                        or1VarE.m0();
                        zContains = f33Var.contains(Integer.valueOf(or1VarE.A));
                    } else {
                        or1VarE.A = 0;
                        zContains = false;
                    }
                    if (zContains || l23VarCreateImageTranscoder.d(or1VarE, d23Var.i, d23Var.h)) {
                        c = 1;
                    } else {
                        or1VarE.m0();
                        l23VarCreateImageTranscoder.e(or1VarE.y);
                    }
                }
            }
        }
        if (z || c != 3) {
            if (c == 1) {
                dc3 dc3Var = this.g;
                if (dc3Var.e(or1VarE, i)) {
                    if (z || kyVar.f()) {
                        dc3Var.c();
                        return;
                    }
                    return;
                }
                return;
            }
            if (sz2Var == i91.a || sz2Var == i91.k) {
                d23Var.i.getClass();
                or1VarE.m0();
                if (or1VarE.z != 0) {
                    or1VarE.m0();
                    if (or1VarE.z != -1 && (or1VarE = or1.e(or1VarE)) != null) {
                        or1VarE.z = 0;
                    }
                }
            } else {
                int i2 = d23Var.i.a;
                if (i2 != -1 && i2 != -2) {
                    if (i2 == -1) {
                        a66.m("Rotation is set to use EXIF");
                        return;
                    } else {
                        or1VarE = or1.e(or1VarE);
                        if (or1VarE != null) {
                            or1VarE.z = i2;
                        }
                    }
                }
            }
            axVar.e(i, or1VarE);
        }
    }

    public final j33 j(or1 or1Var, k36 k36Var, sw swVar, String str) {
        String str2;
        long j;
        ky kyVar = this.e;
        if (!kyVar.c.f(kyVar, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        or1Var.m0();
        sb.append(or1Var.B);
        sb.append("x");
        or1Var.m0();
        sb.append(or1Var.C);
        String string = sb.toString();
        if (k36Var != null) {
            str2 = k36Var.a + "x" + k36Var.b;
        } else {
            str2 = "Unspecified";
        }
        HashMap map = new HashMap();
        or1Var.m0();
        map.put("Image format", String.valueOf(or1Var.y));
        map.put("Original size", string);
        map.put("Requested size", str2);
        dc3 dc3Var = this.g;
        synchronized (dc3Var) {
            j = dc3Var.i - dc3Var.h;
        }
        map.put("queueTime", String.valueOf(j));
        map.put("Transcoder id", str);
        map.put("Transcoding result", String.valueOf(swVar));
        return new j33(map);
    }
}
