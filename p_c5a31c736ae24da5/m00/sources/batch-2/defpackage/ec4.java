package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ec4 implements q15, pp2 {
    public final Path a = new Path();
    public final Path b = new Path();
    public final Path c = new Path();
    public final ArrayList d = new ArrayList();
    public final dc4 e;

    public ec4(dc4 dc4Var) {
        this.e = dc4Var;
    }

    public final void a(Path.Op op) {
        Path path = this.b;
        path.reset();
        Path path2 = this.a;
        path2.reset();
        ArrayList arrayList = this.d;
        for (int size = arrayList.size() - 1; size >= 1; size--) {
            q15 q15Var = (q15) arrayList.get(size);
            if (q15Var instanceof ps0) {
                ps0 ps0Var = (ps0) q15Var;
                ArrayList arrayList2 = (ArrayList) ps0Var.e();
                for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                    Path pathG = ((q15) arrayList2.get(size2)).g();
                    Matrix matrixE = ps0Var.d;
                    ne7 ne7Var = ps0Var.l;
                    if (ne7Var != null) {
                        matrixE = ne7Var.e();
                    } else {
                        matrixE.reset();
                    }
                    pathG.transform(matrixE);
                    path.addPath(pathG);
                }
            } else {
                path.addPath(q15Var.g());
            }
        }
        int i = 0;
        q15 q15Var2 = (q15) arrayList.get(0);
        if (q15Var2 instanceof ps0) {
            ps0 ps0Var2 = (ps0) q15Var2;
            List listE = ps0Var2.e();
            while (true) {
                ArrayList arrayList3 = (ArrayList) listE;
                if (i >= arrayList3.size()) {
                    break;
                }
                Path pathG2 = ((q15) arrayList3.get(i)).g();
                Matrix matrixE2 = ps0Var2.d;
                ne7 ne7Var2 = ps0Var2.l;
                if (ne7Var2 != null) {
                    matrixE2 = ne7Var2.e();
                } else {
                    matrixE2.reset();
                }
                pathG2.transform(matrixE2);
                path2.addPath(pathG2);
                i++;
            }
        } else {
            path2.set(q15Var2.g());
        }
        this.c.op(path2, path, op);
    }

    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return;
            }
            ((q15) arrayList.get(i)).b(list, list2);
            i++;
        }
    }

    @Override // defpackage.pp2
    public final void e(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            hs0 hs0Var = (hs0) listIterator.previous();
            if (hs0Var instanceof q15) {
                this.d.add((q15) hs0Var);
                listIterator.remove();
            }
        }
    }

    public final Path g() {
        Path path = this.c;
        path.reset();
        dc4 dc4Var = this.e;
        if (!dc4Var.b) {
            int iY = bv0.y(dc4Var.a);
            if (iY == 0) {
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.d;
                    if (i >= arrayList.size()) {
                        break;
                    }
                    path.addPath(((q15) arrayList.get(i)).g());
                    i++;
                }
            } else {
                if (iY == 1) {
                    a(Path.Op.UNION);
                    return path;
                }
                if (iY == 2) {
                    a(Path.Op.REVERSE_DIFFERENCE);
                    return path;
                }
                if (iY == 3) {
                    a(Path.Op.INTERSECT);
                    return path;
                }
                if (iY == 4) {
                    a(Path.Op.XOR);
                    return path;
                }
            }
        }
        return path;
    }
}
