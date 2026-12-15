package defpackage;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s86 extends p96 implements u86, m96 {
    public HashSet i = null;
    public String j = null;
    public HashSet k = null;
    public HashSet l = null;
    public HashSet m = null;
    public Matrix n;

    @Override // defpackage.m96
    public final Set b() {
        return this.k;
    }

    @Override // defpackage.m96
    public final String c() {
        return this.j;
    }

    @Override // defpackage.m96
    public final void e(HashSet hashSet) {
        this.i = hashSet;
    }

    @Override // defpackage.m96
    public final Set g() {
        return this.i;
    }

    @Override // defpackage.m96
    public final void h(HashSet hashSet) {
        this.m = hashSet;
    }

    @Override // defpackage.m96
    public final void i(String str) {
        this.j = str;
    }

    @Override // defpackage.m96
    public final void j(HashSet hashSet) {
        this.l = hashSet;
    }

    @Override // defpackage.m96
    public final void k(HashSet hashSet) {
        this.k = hashSet;
    }

    @Override // defpackage.u86
    public final void l(Matrix matrix) {
        this.n = matrix;
    }

    @Override // defpackage.m96
    public final Set m() {
        return this.l;
    }

    @Override // defpackage.m96
    public final Set n() {
        return this.m;
    }
}
