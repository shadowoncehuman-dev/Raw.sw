package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n96 extends p96 implements o96, m96 {
    public List i = new ArrayList();
    public HashSet j = null;
    public String k = null;
    public HashSet l = null;
    public HashSet m = null;

    @Override // defpackage.o96
    public final List a() {
        return this.i;
    }

    @Override // defpackage.m96
    public final Set b() {
        return null;
    }

    @Override // defpackage.m96
    public final String c() {
        return this.k;
    }

    @Override // defpackage.m96
    public final void e(HashSet hashSet) {
        this.j = hashSet;
    }

    public void f(s96 s96Var) {
        this.i.add(s96Var);
    }

    @Override // defpackage.m96
    public final Set g() {
        return this.j;
    }

    @Override // defpackage.m96
    public final void h(HashSet hashSet) {
        this.m = hashSet;
    }

    @Override // defpackage.m96
    public final void i(String str) {
        this.k = str;
    }

    @Override // defpackage.m96
    public final void j(HashSet hashSet) {
        this.l = hashSet;
    }

    @Override // defpackage.m96
    public final Set m() {
        return this.l;
    }

    @Override // defpackage.m96
    public final Set n() {
        return this.m;
    }

    @Override // defpackage.m96
    public final void k(HashSet hashSet) {
    }
}
