package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.InputEvent;
import android.widget.ImageView;
import androidx.work.CoroutineWorker;
import expo.modules.fetch.NativeResponse;
import expo.modules.securestore.SecureStoreOptions;
import java.io.File;
import java.net.URI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class xl extends i47 implements Function2 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl(Object obj, Object obj2, Object obj3, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.z = obj;
        this.A = obj2;
        this.B = obj3;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.B;
        switch (i) {
            case 0:
                return new xl((zl) this.z, (URI) this.A, (File) obj2, rt0Var, 0);
            case 1:
                return new xl((d10) this.z, (Bitmap) this.A, (sw) obj2, rt0Var, 1);
            case 2:
                xl xlVar = new xl((ub2) this.A, (se0) obj2, rt0Var, 2);
                xlVar.z = obj;
                return xlVar;
            case 3:
                return new xl((zb3) this.A, (CoroutineWorker) obj2, rt0Var, 3);
            case 4:
                return new xl((fv0) this.z, (e66) this.A, (i1) obj2, rt0Var, 4);
            case 5:
                xl xlVar2 = new xl(5, rt0Var, (c41) obj2);
                xlVar2.A = obj;
                return xlVar2;
            case 6:
                xl xlVar3 = new xl((c41) this.A, (Function2) obj2, rt0Var, 6);
                xlVar3.z = obj;
                return xlVar3;
            case 7:
                return new xl(7, rt0Var, (hi1) obj2);
            case 8:
                return new xl(8, rt0Var, (nr1) obj2);
            case 9:
                xl xlVar4 = new xl(9, rt0Var, (n13) obj2);
                xlVar4.A = obj;
                return xlVar4;
            case 10:
                return new xl((ga3) this.z, (da5) this.A, (Long) obj2, rt0Var, 10);
            case 11:
                return new xl((z34) this.z, (Uri) this.A, (InputEvent) obj2, rt0Var, 11);
            case 12:
                return new xl((m46) this.A, (NativeResponse) obj2, rt0Var, 12);
            case 13:
                return new xl((yx5) this.A, (i85) obj2, rt0Var, 13);
            case 14:
                return new xl((Uri) this.z, (z06) this.A, (ImageView) obj2, rt0Var, 14);
            case 15:
                xl xlVar5 = new xl((zm0) this.A, (Function2) obj2, rt0Var, 15);
                xlVar5.z = obj;
                return xlVar5;
            case 16:
                return new xl((wh6) this.z, (String) this.A, (SecureStoreOptions) obj2, rt0Var, 16);
            case 17:
                xl xlVar6 = new xl(17, rt0Var, (xf7) obj2);
                xlVar6.A = obj;
                return xlVar6;
            default:
                return new xl((ki7) this.z, (y58) this.A, (yw4) obj2, rt0Var, 18);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        switch (this.x) {
            case 0:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((xl) create((ub2) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((xl) create((nh) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 16:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            case 17:
                return ((xl) create((ce7) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((xl) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x02c2 */
    /* JADX WARN: Code duplicated, block: B:350:0x06ad */
    /* JADX WARN: Code duplicated, block: B:353:0x06b4 */
    /* JADX WARN: Code duplicated, block: B:357:0x06bd */
    /* JADX WARN: Code duplicated, block: B:49:0x0114 */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02dc, code lost:
    
        if (qj8.F(r0, r12, r1) == r3) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02f0, code lost:
    
        if (qj8.F(r0, r4, r1) == r3) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0385, code lost:
    
        if (r1 == r3) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x04bb, code lost:
    
        if (r1 == r3) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x06b6, code lost:
    
        if (r0 == r2) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:139:0x0246. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [zb2] */
    /* JADX WARN: Type inference failed for: r1v0, types: [i47, java.lang.Object, rt0, tt0, xl] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [li4] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [li4] */
    /* JADX WARN: Type inference failed for: r1v30, types: [rt0, xl] */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.lang.Object, nh] */
    /* JADX WARN: Type inference failed for: r2v36, types: [g31] */
    /* JADX WARN: Type inference failed for: r2v40, types: [b44] */
    /* JADX WARN: Type inference failed for: r2v75, types: [ce7, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v76, types: [ce7] */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r2v78 */
    /* JADX WARN: Type inference failed for: r2v79 */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v84, types: [java.util.concurrent.locks.ReentrantLock] */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object, ub2] */
    /* JADX WARN: Type inference failed for: r3v18, types: [ub2] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v42, types: [java.lang.Object, ni4] */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.Object, ni4] */
    /* JADX WARN: Type inference failed for: r3v51, types: [i85] */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v26, types: [hc3, zm0] */
    /* JADX WARN: Type inference failed for: r4v64, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v73, types: [sb2] */
    /* JADX WARN: Type inference failed for: r4v74 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r5v8, types: [k1, vb5] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.concurrent.locks.ReentrantLock] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object, java.util.concurrent.locks.ReentrantLock] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.concurrent.locks.ReentrantLock] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2196
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl(Object obj, Object obj2, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.A = obj;
        this.B = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl(int i, rt0 rt0Var, Object obj) {
        super(2, rt0Var);
        this.x = i;
        this.B = obj;
    }
}
