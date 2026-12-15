package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ok2 extends h1 {
    public final /* synthetic */ pk2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ok2(pk2 pk2Var) {
        super(pk2Var.B);
        this.c = pk2Var;
    }

    public final li0 a() {
        return this.c;
    }

    public final boolean c() {
        return true;
    }

    public final Collection e() {
        List<uh0> listT;
        Iterable iterableS;
        pk2 pk2Var = this.c;
        int i = pk2Var.E;
        dl2 dl2Var = pk2Var.D;
        zk2 zk2Var = zk2.c;
        if (t73.d(dl2Var, zk2Var)) {
            listT = hl0.S(pk2.I);
        } else if (t73.d(dl2Var, al2.c)) {
            listT = hl0.T(new uh0[]{pk2.J, new uh0(vy6.l, zk2Var.a(i))});
        } else {
            cl2 cl2Var = cl2.c;
            if (t73.d(dl2Var, cl2Var)) {
                listT = hl0.S(pk2.I);
            } else {
                if (!t73.d(dl2Var, bl2.c)) {
                    int i2 = q8.a;
                    a66.m("should not be called");
                    return null;
                }
                listT = hl0.T(new uh0[]{pk2.J, new uh0(vy6.f, cl2Var.a(i))});
            }
        }
        nf4 nf4VarJ1 = ((pz4) pk2Var.C).j1();
        ArrayList arrayList = new ArrayList(il0.j0(listT, 10));
        for (uh0 uh0Var : listT) {
            if4 if4VarS = qx4.s(nf4VarJ1, uh0Var);
            if (if4VarS == null) {
                throw new IllegalStateException(("Built-in class " + uh0Var + " not found").toString());
            }
            List list = pk2Var.H;
            int size = if4VarS.o().getParameters().size();
            list.getClass();
            if (size < 0) {
                p70.q(bv0.g("Requested element count ", size, " is less than zero."));
                return null;
            }
            if (size == 0) {
                iterableS = dr1.x;
            } else {
                int size2 = list.size();
                if (size >= size2) {
                    iterableS = gl0.b1(list);
                } else if (size == 1) {
                    iterableS = hl0.S(gl0.J0(list));
                } else {
                    ArrayList arrayList2 = new ArrayList(size);
                    if (list instanceof RandomAccess) {
                        for (int i3 = size2 - size; i3 < size2; i3++) {
                            arrayList2.add(list.get(i3));
                        }
                    } else {
                        ListIterator listIterator = list.listIterator(size2 - size);
                        while (listIterator.hasNext()) {
                            arrayList2.add(listIterator.next());
                        }
                    }
                    iterableS = arrayList2;
                }
            }
            ArrayList arrayList3 = new ArrayList(il0.j0(iterableS, 10));
            Iterator it = iterableS.iterator();
            while (it.hasNext()) {
                arrayList3.add(new xy6(((ai7) it.next()).Z()));
            }
            zg7.y.getClass();
            arrayList.add(l70.F(zg7.z, if4VarS, arrayList3));
        }
        return gl0.b1(arrayList);
    }

    public final List getParameters() {
        return this.c.H;
    }

    public final vo4 h() {
        return vo4.J;
    }

    public final if4 m() {
        return this.c;
    }

    public final String toString() {
        return this.c.toString();
    }
}
