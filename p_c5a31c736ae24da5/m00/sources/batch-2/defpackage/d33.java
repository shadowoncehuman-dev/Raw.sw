package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d33 extends e33 {
    public final transient int A;
    public final /* synthetic */ e33 B;
    public final transient int z;

    public d33(e33 e33Var, int i, int i2) {
        this.B = e33Var;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.y23
    public final Object[] c() {
        return this.B.c();
    }

    @Override // defpackage.y23
    public final int d() {
        return this.B.f() + this.z + this.A;
    }

    @Override // defpackage.y23
    public final int f() {
        return this.B.f() + this.z;
    }

    @Override // defpackage.y23
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        t78.l(i, this.A);
        return this.B.get(i + this.z);
    }

    @Override // defpackage.e33, defpackage.y23, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.e33, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.A;
    }

    @Override // defpackage.e33, java.util.List
    /* JADX INFO: renamed from: u, reason: from bridge method before code generation */
    public final e33 subList(int i, int i2) {
        t78.q(i, i2, this.A);
        int i3 = this.z;
        return this.B.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.e33, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
