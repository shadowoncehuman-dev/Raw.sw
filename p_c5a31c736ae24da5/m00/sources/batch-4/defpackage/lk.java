package defpackage;

import io.sentry.a2;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lk implements Iterator, Map.Entry {
    public final /* synthetic */ ok A;
    public int x;
    public int y = -1;
    public boolean z;

    public lk(ok okVar) {
        this.A = okVar;
        this.x = ((np6) okVar).z - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.z) {
            a66.m("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.y;
            ok okVar = this.A;
            if (t73.d(key, okVar.f(i)) && t73.d(entry.getValue(), okVar.j(this.y))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.z) {
            return this.A.f(this.y);
        }
        a66.m("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.z) {
            return this.A.j(this.y);
        }
        a66.m("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.y < this.x;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.z) {
            a66.m("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.y;
        ok okVar = this.A;
        Object objF = okVar.f(i);
        Object objJ = okVar.j(this.y);
        return (objF == null ? 0 : objF.hashCode()) ^ (objJ != null ? objJ.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            of7.c();
            return null;
        }
        this.y++;
        this.z = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.z) {
            a2.f();
            return;
        }
        this.A.h(this.y);
        this.y--;
        this.x--;
        this.z = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.z) {
            return this.A.i(this.y, obj);
        }
        a66.m("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
