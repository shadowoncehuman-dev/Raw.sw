package androidx.core.util;

import defpackage.a66;
import defpackage.c95;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class Pools$SimplePool implements c95 {
    public final Object[] x;
    public int y;

    public Pools$SimplePool(int i) {
        if (i > 0) {
            this.x = new Object[i];
        } else {
            p70.s("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.c95
    public boolean c(Object obj) {
        obj.getClass();
        int i = this.y;
        int i2 = 0;
        while (true) {
            Object[] objArr = this.x;
            if (i2 >= i) {
                int i3 = this.y;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.y = i3 + 1;
                return true;
            }
            if (objArr[i2] == obj) {
                a66.m("Already in the pool!");
                return false;
            }
            i2++;
        }
    }

    @Override // defpackage.c95
    public Object f() {
        int i = this.y;
        if (i <= 0) {
            return null;
        }
        int i2 = i - 1;
        Object[] objArr = this.x;
        Object obj = objArr[i2];
        obj.getClass();
        objArr[i2] = null;
        this.y--;
        return obj;
    }
}
