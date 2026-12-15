package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class qk extends nk {
    public Object[] x;
    public int y;

    @Override // defpackage.nk
    public final int a() {
        return this.y;
    }

    @Override // defpackage.nk
    public final void b(int i, fd fdVar) {
        Object[] objArr = this.x;
        if (objArr.length <= i) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i);
            this.x = Arrays.copyOf(this.x, length);
        }
        Object[] objArr2 = this.x;
        if (objArr2[i] == null) {
            this.y++;
        }
        objArr2[i] = fdVar;
    }

    @Override // defpackage.nk
    public final Object get(int i) {
        Object[] objArr = this.x;
        if (i < 0 || i >= objArr.length) {
            return null;
        }
        return objArr[i];
    }

    @Override // defpackage.nk, java.lang.Iterable
    public final Iterator iterator() {
        return new pk(this);
    }
}
