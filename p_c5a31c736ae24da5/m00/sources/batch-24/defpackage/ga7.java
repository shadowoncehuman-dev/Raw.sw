package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ga7 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ga7.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public bv1[] a;

    public final void a(bv1 bv1Var) {
        bv1Var.d((cv1) this);
        bv1[] bv1VarArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (bv1VarArr == null) {
            bv1VarArr = new bv1[4];
            this.a = bv1VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= bv1VarArr.length) {
            bv1VarArr = (bv1[]) Arrays.copyOf(bv1VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.a = bv1VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        bv1VarArr[i] = bv1Var;
        bv1Var.y = i;
        c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045 */
    /* JADX WARN: Code duplicated, block: B:14:0x0052 */
    /* JADX WARN: Code duplicated, block: B:17:0x0063 */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 */
    /* JADX WARN: Code duplicated, block: B:24:0x007a */
    /* JADX WARN: Code duplicated, block: B:25:0x007a */
    /* JADX WARN: Code duplicated, block: B:26:? */
    public final bv1 b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                bv1 bv1Var = objArr2[i];
                bv1Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (bv1Var.compareTo(obj2) < 0) {
                    d(i, i5);
                    c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i, i4);
                    i = i4;
                }
            }
        }
        bv1 bv1Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        bv1Var2.getClass();
        bv1Var2.d(null);
        bv1Var2.y = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return bv1Var2;
    }

    public final void c(int i) {
        while (i > 0) {
            bv1[] bv1VarArr = this.a;
            bv1VarArr.getClass();
            int i2 = (i - 1) / 2;
            bv1 bv1Var = bv1VarArr[i2];
            bv1Var.getClass();
            bv1 bv1Var2 = bv1VarArr[i];
            bv1Var2.getClass();
            if (bv1Var.compareTo(bv1Var2) <= 0) {
                return;
            }
            d(i, i2);
            i = i2;
        }
    }

    public final void d(int i, int i2) {
        bv1[] bv1VarArr = this.a;
        bv1VarArr.getClass();
        bv1 bv1Var = bv1VarArr[i2];
        bv1Var.getClass();
        bv1 bv1Var2 = bv1VarArr[i];
        bv1Var2.getClass();
        bv1VarArr[i] = bv1Var;
        bv1VarArr[i2] = bv1Var2;
        bv1Var.y = i;
        bv1Var2.y = i2;
    }
}
