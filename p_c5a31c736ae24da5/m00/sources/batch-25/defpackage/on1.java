package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class on1 implements Iterator, ni3 {
    public Object A;
    public final /* synthetic */ dj6 B;
    public final /* synthetic */ int x;
    public final Iterator y;
    public int z;

    public on1(pn1 pn1Var, byte b) {
        this.x = 3;
        this.B = pn1Var;
        this.y = ((dj6) pn1Var.b).iterator();
        this.z = -1;
    }

    public void a() {
        Object next;
        a92 a92Var = (a92) this.B;
        do {
            Iterator it = this.y;
            if (!it.hasNext()) {
                this.z = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) a92Var.c.invoke(next)).booleanValue() != a92Var.b);
        this.A = next;
        this.z = 1;
    }

    public void b() {
        Iterator it = this.y;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((pn1) this.B).c.invoke(next)).booleanValue()) {
                this.z = 1;
                this.A = next;
                return;
            }
        }
        this.z = 0;
    }

    public void c() {
        Object next;
        do {
            Iterator it = this.y;
            if (!it.hasNext()) {
                this.z = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((pn1) this.B).c.invoke(next)).booleanValue());
        this.A = next;
        this.z = 1;
    }

    public boolean d() {
        Iterator it;
        Iterator it2 = (Iterator) this.A;
        if (it2 != null && it2.hasNext()) {
            this.z = 1;
            return true;
        }
        do {
            Iterator it3 = this.y;
            if (!it3.hasNext()) {
                this.z = 2;
                this.A = null;
                return false;
            }
            Object next = it3.next();
            b82 b82Var = (b82) this.B;
            it = (Iterator) ((Function1) b82Var.d).invoke(((Function1) b82Var.c).invoke(next));
        } while (!it.hasNext());
        this.A = it;
        this.z = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.x) {
            case 0:
                if (this.z == -1) {
                    c();
                }
                return this.z == 1 || this.y.hasNext();
            case 1:
                if (this.z == -1) {
                    a();
                }
                return this.z == 1;
            case 2:
                int i = this.z;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return d();
            default:
                if (this.z == -1) {
                    b();
                }
                return this.z == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.x) {
            case 0:
                if (this.z == -1) {
                    c();
                }
                if (this.z != 1) {
                    return this.y.next();
                }
                Object obj = this.A;
                this.A = null;
                this.z = 0;
                return obj;
            case 1:
                if (this.z == -1) {
                    a();
                }
                if (this.z == 0) {
                    of7.c();
                    return null;
                }
                Object obj2 = this.A;
                this.A = null;
                this.z = -1;
                return obj2;
            case 2:
                int i = this.z;
                if (i == 2) {
                    of7.c();
                    return null;
                }
                if (i == 0 && !d()) {
                    of7.c();
                    return null;
                }
                this.z = 0;
                Iterator it = (Iterator) this.A;
                it.getClass();
                return it.next();
            default:
                if (this.z == -1) {
                    b();
                }
                if (this.z == 0) {
                    of7.c();
                    return null;
                }
                Object obj3 = this.A;
                this.A = null;
                this.z = -1;
                return obj3;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.x) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public on1(b82 b82Var) {
        this.x = 2;
        this.B = b82Var;
        this.y = ((dj6) b82Var.b).iterator();
    }

    public on1(a92 a92Var) {
        this.x = 1;
        this.B = a92Var;
        this.y = a92Var.a.iterator();
        this.z = -1;
    }

    public on1(pn1 pn1Var) {
        this.x = 0;
        this.B = pn1Var;
        this.y = ((dj6) pn1Var.b).iterator();
        this.z = -1;
    }
}
