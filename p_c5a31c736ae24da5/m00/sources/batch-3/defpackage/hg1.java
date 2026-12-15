package defpackage;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class hg1 extends l70 {
    public final ma3 e;

    public hg1(jg1 jg1Var, ma3 ma3Var) {
        this.e = ma3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (xq7.k(r7, r6, r8, r0, 8) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (xq7.k(r7, r6, null, r0, 12) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object v(ol7 r7, tt0 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.gg1
            if (r0 == 0) goto L13
            r0 = r8
            gg1 r0 = (defpackage.gg1) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            gg1 r0 = new gg1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.x
            int r1 = r0.z
            r2 = 0
            r3 = 2
            r4 = 1
            ma3 r6 = r6.e
            if (r1 == 0) goto L32
            if (r1 == r4) goto L2e
            if (r1 != r3) goto L28
            goto L2e
        L28:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            a66.m(r6)
            return r2
        L2e:
            tn2.C(r8)
            goto L9c
        L32:
            tn2.C(r8)
            boolean r8 = r7 instanceof ma3
            if (r8 == 0) goto L8c
            r8 = r7
            ma3 r8 = (ma3) r8
            boolean r1 = r8.isDirectory()
            r5 = 26
            if (r1 == 0) goto L69
            r6.mkdir()
            int r8 = android.os.Build.VERSION.SDK_INT
            ov0 r1 = ov0.x
            if (r8 < r5) goto L5e
            im0 r8 = new im0
            r2 = 5
            r8.<init>(r2)
            r0.z = r4
            r2 = 8
            java.lang.Object r7 = xq7.k(r7, r6, r8, r0, r2)
            if (r7 != r1) goto L9c
            goto L68
        L5e:
            r0.z = r3
            r8 = 12
            java.lang.Object r7 = xq7.k(r7, r6, r2, r0, r8)
            if (r7 != r1) goto L9c
        L68:
            return r1
        L69:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L88
            java.nio.file.Path r7 = ja1.n(r8)
            r7.getClass()
            java.nio.file.Path r8 = yx.p(r6)
            r8.getClass()
            java.nio.file.CopyOption[] r0 = new java.nio.file.CopyOption[r4]
            r1 = 0
            java.nio.file.StandardCopyOption r2 = b02.m()
            r0[r1] = r2
            lo4.D(r7, r8, r0)
            goto L9c
        L88:
            xq7.m(r7, r6)
            goto L9c
        L8c:
            boolean r8 = r7.isDirectory()
            if (r8 == 0) goto L99
            r6.mkdir()
            xq7.l(r7, r6)
            goto L9c
        L99:
            xq7.n(r7, r6)
        L9c:
            android.net.Uri r6 = r6.x
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg1.v(ol7, tt0):java.lang.Object");
    }
}
