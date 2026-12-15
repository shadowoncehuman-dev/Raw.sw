package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o3 extends g3 implements ListIterator {
    public final /* synthetic */ p3 B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var, int i) {
        super(p3Var, ((List) p3Var.y).listIterator(i));
        this.B = p3Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        p3 p3Var = this.B;
        boolean zIsEmpty = p3Var.isEmpty();
        b().add(obj);
        p3Var.C.C++;
        if (zIsEmpty) {
            p3Var.a();
        }
    }

    public final ListIterator b() {
        a();
        return (ListIterator) ((g3) this).y;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return b().hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return b().nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        return b().previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return b().previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        b().set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var) {
        super(p3Var);
        this.B = p3Var;
    }
}
