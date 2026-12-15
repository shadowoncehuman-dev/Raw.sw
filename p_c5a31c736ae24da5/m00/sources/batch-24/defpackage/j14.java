package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class j14 {
    public Object A;
    public int x;
    public int y;
    public int z;

    public j14() {
        if (dk4.z == null) {
            dk4.z = new dk4(10);
        }
    }

    public int a(int i) {
        if (i < this.z) {
            return ((ByteBuffer) this.A).getShort(this.y + i);
        }
        return 0;
    }

    public void b() {
        if (((k14) this.A).E != this.z) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void f() {
        while (true) {
            int i = this.x;
            k14 k14Var = (k14) this.A;
            if (i >= k14Var.C || k14Var.z[i] >= 0) {
                return;
            } else {
                this.x = i + 1;
            }
        }
    }

    public void g(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.y) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.y) {
            tag = c(view);
        } else {
            tag = view.getTag(this.x);
            if (!((Class) this.A).isInstance(tag)) {
                tag = null;
            }
        }
        if (h(tag, obj)) {
            f5 f5VarE = nw7.e(view);
            if (f5VarE == null) {
                f5VarE = new f5();
            }
            nw7.p(view, f5VarE);
            view.setTag(this.x, obj);
            nw7.j(view, this.z);
        }
    }

    public abstract boolean h(Object obj, Object obj2);

    public boolean hasNext() {
        return this.x < ((k14) this.A).C;
    }

    public void remove() {
        k14 k14Var = (k14) this.A;
        b();
        if (this.y == -1) {
            a66.m("Call next() before removing element from the iterator.");
            return;
        }
        k14Var.c();
        k14Var.l(this.y);
        this.y = -1;
        this.z = k14Var.E;
    }
}
