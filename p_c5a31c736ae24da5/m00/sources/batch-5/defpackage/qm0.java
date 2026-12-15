package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class qm0 implements Iterator {
    public final /* synthetic */ tm0 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ tm0 C;
    public int x;
    public int y;
    public int z;

    public qm0(tm0 tm0Var, int i) {
        this.B = i;
        this.C = tm0Var;
        this.A = tm0Var;
        this.x = tm0Var.B;
        this.y = tm0Var.isEmpty() ? -1 : 0;
        this.z = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object sm0Var;
        tm0 tm0Var = this.A;
        if (tm0Var.B != this.x) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            of7.c();
            return null;
        }
        int i = this.y;
        this.z = i;
        int i2 = this.B;
        tm0 tm0Var2 = this.C;
        switch (i2) {
            case 0:
                sm0Var = tm0Var2.j()[i];
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                sm0Var = new sm0(tm0Var2, i);
                break;
            default:
                sm0Var = tm0Var2.k()[i];
                break;
        }
        int i3 = this.y + 1;
        if (i3 >= tm0Var.C) {
            i3 = -1;
        }
        this.y = i3;
        return sm0Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        tm0 tm0Var = this.A;
        if (tm0Var.B != this.x) {
            throw new ConcurrentModificationException();
        }
        t78.r("no calls to next() since the last call to remove()", this.z >= 0);
        this.x += 32;
        tm0Var.remove(tm0Var.j()[this.z]);
        this.y--;
        this.z = -1;
    }
}
