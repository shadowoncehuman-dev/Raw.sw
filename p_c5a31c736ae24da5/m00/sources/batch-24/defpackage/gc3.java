package defpackage;

import io.sentry.util.b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class gc3 implements c43 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater A;
    public static final /* synthetic */ long B;
    public static final /* synthetic */ long C;
    public static final /* synthetic */ AtomicIntegerFieldUpdater y = AtomicIntegerFieldUpdater.newUpdater(gc3.class, "_isCompleting$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater z = AtomicReferenceFieldUpdater.newUpdater(gc3.class, Object.class, "_rootCause$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    public final ep4 x;

    static {
        Unsafe unsafe = b.a;
        C = unsafe.objectFieldOffset(gc3.class.getDeclaredField("_rootCause$volatile"));
        A = AtomicReferenceFieldUpdater.newUpdater(gc3.class, Object.class, "_exceptionsHolder$volatile");
        B = unsafe.objectFieldOffset(gc3.class.getDeclaredField("_exceptionsHolder$volatile"));
    }

    public gc3(ep4 ep4Var, Throwable th) {
        this.x = ep4Var;
        this._rootCause$volatile = th;
    }

    public final void a(Throwable th) {
        Throwable thD = d();
        if (thD == null) {
            i(th);
            return;
        }
        if (th == thD) {
            return;
        }
        Object objC = c();
        if (objC == null) {
            h(th);
            return;
        }
        if (!(objC instanceof Throwable)) {
            if (objC instanceof ArrayList) {
                ((ArrayList) objC).add(th);
                return;
            } else {
                c82.q(objC, "State is ");
                return;
            }
        }
        if (th == objC) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(objC);
        arrayList.add(th);
        h(arrayList);
    }

    @Override // defpackage.c43
    public final ep4 b() {
        return this.x;
    }

    public final Object c() {
        A.getClass();
        return b.a.getObjectVolatile(this, B);
    }

    public final Throwable d() {
        z.getClass();
        return (Throwable) b.a.getObjectVolatile(this, C);
    }

    @Override // defpackage.c43
    public final boolean e() {
        return d() == null;
    }

    public final boolean f() {
        return d() != null;
    }

    public final ArrayList g(Throwable th) {
        ArrayList arrayList;
        Object objC = c();
        if (objC == null) {
            arrayList = new ArrayList(4);
        } else if (objC instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(objC);
            arrayList = arrayList2;
        } else {
            if (!(objC instanceof ArrayList)) {
                c82.q(objC, "State is ");
                return null;
            }
            arrayList = (ArrayList) objC;
        }
        Throwable thD = d();
        if (thD != null) {
            arrayList.add(0, thD);
        }
        if (th != null && !th.equals(thD)) {
            arrayList.add(th);
        }
        h(to.g);
        return arrayList;
    }

    public final void h(Object obj) {
        A.getClass();
        b.a.putObjectVolatile(this, B, obj);
    }

    public final void i(Throwable th) {
        z.getClass();
        b.a.putObjectVolatile(this, C, th);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(f());
        sb.append(", completing=");
        sb.append(y.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(d());
        sb.append(", exceptions=");
        sb.append(c());
        sb.append(", list=");
        sb.append(this.x);
        sb.append(']');
        return sb.toString();
    }
}
