package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ej6 implements Iterator, rt0, ni3 {
    public rt0 A;
    public int x;
    public Object y;
    public Iterator z;

    public final RuntimeException a() {
        int i = this.x;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.x);
    }

    public final void b(Object obj, y46 y46Var) {
        this.y = obj;
        this.x = 3;
        this.A = y46Var;
    }

    public final Object c(Collection collection, zo zoVar) {
        if (collection.isEmpty()) {
            return Unit.INSTANCE;
        }
        Object objD = d(collection.iterator(), zoVar);
        return objD == ov0.x ? objD : Unit.INSTANCE;
    }

    public final Object d(Iterator it, y46 y46Var) {
        if (!it.hasNext()) {
            return Unit.INSTANCE;
        }
        this.z = it;
        this.x = 2;
        this.A = y46Var;
        return ov0.x;
    }

    @Override // defpackage.rt0
    public final fv0 getContext() {
        return ar1.x;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.x;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw a();
                }
                Iterator it = this.z;
                it.getClass();
                if (it.hasNext()) {
                    this.x = 2;
                    return true;
                }
                this.z = null;
            }
            this.x = 5;
            rt0 rt0Var = this.A;
            rt0Var.getClass();
            this.A = null;
            rt0Var.resumeWith(Unit.INSTANCE);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            of7.c();
            return null;
        }
        if (i == 2) {
            this.x = 1;
            Iterator it = this.z;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw a();
        }
        this.x = 0;
        Object obj = this.y;
        this.y = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.rt0
    public final void resumeWith(Object obj) {
        tn2.C(obj);
        this.x = 4;
    }
}
