package androidx.work.impl;

import android.content.Context;
import defpackage.ae1;
import defpackage.b68;
import defpackage.ba5;
import defpackage.be1;
import defpackage.hm5;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile b68 l;
    public volatile be1 m;
    public volatile d68 n;
    public volatile r57 o;
    public volatile s58 p;
    public volatile t58 q;
    public volatile ba5 r;

    @Override // androidx.work.impl.WorkDatabase
    public final t58 A() {
        t58 t58Var;
        if (this.q != null) {
            return this.q;
        }
        synchronized (this) {
            try {
                if (this.q == null) {
                    this.q = new t58(this);
                }
                t58Var = this.q;
            } catch (Throwable th) {
                throw th;
            }
        }
        return t58Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final b68 B() {
        b68 b68Var;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    this.l = new b68(this);
                }
                b68Var = this.l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return b68Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final d68 C() {
        d68 d68Var;
        if (this.n != null) {
            return this.n;
        }
        synchronized (this) {
            try {
                if (this.n == null) {
                    this.n = new d68(this);
                }
                d68Var = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d68Var;
    }

    @Override // defpackage.e66
    public final t83 e() {
        return new t83(this, new HashMap(0), new HashMap(0), new String[]{"Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference"});
    }

    @Override // defpackage.e66
    public final v37 g(h41 h41Var) {
        h66 h66Var = new h66(h41Var, new go7(this), "7d73d21f1bd82c9e5268b6dcf9fde2cb", "3071c8717539de5d5353f4c8cd59a032");
        Context context = h41Var.a;
        context.getClass();
        return h41Var.c.e(new ip6(context, h41Var.b, h66Var, false, false));
    }

    @Override // defpackage.e66
    public final List i(LinkedHashMap linkedHashMap) {
        return Arrays.asList(new he4(13, 14, 19), new he4(20), new he4(16, 17, 21), new he4(17, 18, 22), new he4(18, 19, 23), new he4(24));
    }

    @Override // defpackage.e66
    public final Set m() {
        return new HashSet();
    }

    @Override // defpackage.e66
    public final Map o() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(b68.class, list);
        map.put(be1.class, list);
        map.put(d68.class, list);
        map.put(r57.class, list);
        map.put(s58.class, list);
        map.put(t58.class, list);
        map.put(ba5.class, list);
        map.put(hm5.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final be1 w() {
        be1 be1Var;
        if (this.m != null) {
            return this.m;
        }
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new be1(this);
                }
                be1Var = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return be1Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final ba5 x() {
        ba5 ba5Var;
        if (this.r != null) {
            return this.r;
        }
        synchronized (this) {
            try {
                if (this.r == null) {
                    ba5 ba5Var2 = new ba5();
                    ba5Var2.x = this;
                    ba5Var2.y = new ae1(this);
                    this.r = ba5Var2;
                }
                ba5Var = this.r;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ba5Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final r57 y() {
        r57 r57Var;
        if (this.o != null) {
            return this.o;
        }
        synchronized (this) {
            try {
                if (this.o == null) {
                    this.o = new r57(this);
                }
                r57Var = this.o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return r57Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final s58 z() {
        s58 s58Var;
        if (this.p != null) {
            return this.p;
        }
        synchronized (this) {
            try {
                if (this.p == null) {
                    this.p = new s58(this);
                }
                s58Var = this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return s58Var;
    }
}
