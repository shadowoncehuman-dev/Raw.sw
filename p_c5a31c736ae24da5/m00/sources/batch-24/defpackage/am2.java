package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class am2 implements Iterator, ni3 {
    public Object x;
    public int y = -2;
    public final /* synthetic */ pn1 z;

    public am2(pn1 pn1Var) {
        this.z = pn1Var;
    }

    public final void a() {
        Object objInvoke;
        int i = this.y;
        pn1 pn1Var = this.z;
        if (i == -2) {
            objInvoke = ((pj2) pn1Var.b).invoke();
        } else {
            Function1 function1 = pn1Var.c;
            Object obj = this.x;
            obj.getClass();
            objInvoke = function1.invoke(obj);
        }
        this.x = objInvoke;
        this.y = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.y < 0) {
            a();
        }
        return this.y == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.y < 0) {
            a();
        }
        if (this.y == 0) {
            of7.c();
            return null;
        }
        Object obj = this.x;
        obj.getClass();
        this.y = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
