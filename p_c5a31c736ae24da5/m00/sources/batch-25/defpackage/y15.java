package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y15 implements at6 {
    public int A;
    public boolean B;
    public long C;
    public final q60 x;
    public final v50 y;
    public hi6 z;

    public y15(q60 q60Var) {
        this.x = q60Var;
        v50 v50VarF = q60Var.f();
        this.y = v50VarF;
        hi6 hi6Var = v50VarF.x;
        this.z = hi6Var;
        this.A = hi6Var != null ? hi6Var.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.B = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(defpackage.v50 r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.B
            if (r3 != 0) goto L5f
            hi6 r3 = r8.z
            v50 r4 = r8.y
            if (r3 == 0) goto L27
            hi6 r5 = r4.x
            if (r3 != r5) goto L21
            int r3 = r8.A
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            a66.m(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.C
            r2 = 1
            long r0 = r0 + r2
            q60 r2 = r8.x
            boolean r0 = r2.f0(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            hi6 r0 = r8.z
            if (r0 != 0) goto L48
            hi6 r0 = r4.x
            if (r0 == 0) goto L48
            r8.z = r0
            int r0 = r0.b
            r8.A = r0
        L48:
            long r0 = r4.y
            long r2 = r8.C
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            v50 r2 = r8.y
            long r4 = r8.C
            r3 = r9
            r2.q(r3, r4, r6)
            long r9 = r8.C
            long r9 = r9 + r6
            r8.C = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            a66.m(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = dr0.g(r10, r8)
            p70.q(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y15.read(v50, long):long");
    }

    public final nb7 timeout() {
        return this.x.timeout();
    }
}
