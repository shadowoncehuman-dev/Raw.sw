package defpackage;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class vr6 implements Iterator {
    public Iterator A;
    public final /* synthetic */ AbstractMap B;
    public final /* synthetic */ int x;
    public int y;
    public boolean z;

    public /* synthetic */ vr6(un8 un8Var) {
        this.x = 2;
        Objects.requireNonNull(un8Var);
        this.B = un8Var;
        this.y = -1;
    }

    public Iterator a() {
        int i = this.x;
        AbstractMap abstractMap = this.B;
        switch (i) {
            case 0:
                if (this.A == null) {
                    this.A = ((qr6) abstractMap).z.entrySet().iterator();
                }
                break;
            default:
                if (this.A == null) {
                    this.A = ((rr6) abstractMap).y.entrySet().iterator();
                }
                break;
        }
        return this.A;
    }

    public Iterator b() {
        if (this.A == null) {
            this.A = ((un8) this.B).z.entrySet().iterator();
        }
        return this.A;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.x;
        AbstractMap abstractMap = this.B;
        switch (i) {
            case 0:
                return this.y + 1 < ((qr6) abstractMap).y.size() || a().hasNext();
            case 1:
                rr6 rr6Var = (rr6) abstractMap;
                if (this.y + 1 >= rr6Var.x.size()) {
                    return !rr6Var.y.isEmpty() && a().hasNext();
                }
                return true;
            default:
                un8 un8Var = (un8) abstractMap;
                if (this.y + 1 >= un8Var.y) {
                    return !un8Var.z.isEmpty() && b().hasNext();
                }
                return true;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.x;
        AbstractMap abstractMap = this.B;
        switch (i) {
            case 0:
                this.z = true;
                int i2 = this.y + 1;
                this.y = i2;
                qr6 qr6Var = (qr6) abstractMap;
                return i2 < qr6Var.y.size() ? (Map.Entry) qr6Var.y.get(this.y) : (Map.Entry) a().next();
            case 1:
                this.z = true;
                int i3 = this.y + 1;
                this.y = i3;
                rr6 rr6Var = (rr6) abstractMap;
                return i3 < rr6Var.x.size() ? (Map.Entry) rr6Var.x.get(this.y) : (Map.Entry) a().next();
            default:
                this.z = true;
                int i4 = this.y + 1;
                this.y = i4;
                un8 un8Var = (un8) abstractMap;
                return i4 < un8Var.y ? (vn8) un8Var.x[i4] : (Map.Entry) b().next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.x;
        AbstractMap abstractMap = this.B;
        switch (i) {
            case 0:
                qr6 qr6Var = (qr6) abstractMap;
                if (!this.z) {
                    a66.m("remove() was called before next()");
                } else {
                    this.z = false;
                    int i2 = qr6.C;
                    qr6Var.b();
                    if (this.y >= qr6Var.y.size()) {
                        a().remove();
                    } else {
                        int i3 = this.y;
                        this.y = i3 - 1;
                        qr6Var.f(i3);
                    }
                }
                break;
            case 1:
                rr6 rr6Var = (rr6) abstractMap;
                if (!this.z) {
                    a66.m("remove() was called before next()");
                } else {
                    this.z = false;
                    int i4 = rr6.C;
                    rr6Var.b();
                    if (this.y >= rr6Var.x.size()) {
                        a().remove();
                    } else {
                        int i5 = this.y;
                        this.y = i5 - 1;
                        rr6Var.h(i5);
                    }
                }
                break;
            default:
                if (!this.z) {
                    a66.m("remove() was called before next()");
                } else {
                    this.z = false;
                    un8 un8Var = (un8) abstractMap;
                    un8Var.f();
                    int i6 = this.y;
                    if (i6 >= un8Var.y) {
                        b().remove();
                    } else {
                        this.y = i6 - 1;
                        un8Var.d(i6);
                    }
                }
                break;
        }
    }

    public /* synthetic */ vr6(AbstractMap abstractMap, int i) {
        this.x = i;
        this.B = abstractMap;
        this.y = -1;
    }
}
