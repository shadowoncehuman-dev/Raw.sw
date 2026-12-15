package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tb8 extends jb8 {
    public final ArrayList A;
    public final fk6 B;
    public final ArrayList z;

    public tb8(String str, ArrayList arrayList, List list, fk6 fk6Var) {
        super(str);
        this.z = new ArrayList();
        this.B = fk6Var;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.z.add(((vb8) it.next()).j());
            }
        }
        this.A = new ArrayList(list);
    }

    public final vb8 e(fk6 fk6Var, List list) {
        bc8 bc8Var;
        fk6 fk6VarX = this.B.X();
        ca7 ca7Var = (ca7) fk6VarX.y;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.z;
            int size = arrayList.size();
            bc8Var = vb8.p;
            if (i >= size) {
                break;
            }
            if (i < list.size()) {
                fk6VarX.a0((String) arrayList.get(i), ((ca7) fk6Var.y).e(fk6Var, (vb8) list.get(i)));
            } else {
                fk6VarX.a0((String) arrayList.get(i), bc8Var);
            }
            i++;
        }
        for (vb8 vb8Var : this.A) {
            vb8 vb8VarE = ca7Var.e(fk6VarX, vb8Var);
            if (vb8VarE instanceof wb8) {
                vb8VarE = ca7Var.e(fk6VarX, vb8Var);
            }
            if (vb8VarE instanceof eb8) {
                return ((eb8) vb8VarE).x;
            }
        }
        return bc8Var;
    }

    public final vb8 k() {
        return new tb8(this);
    }

    public tb8(tb8 tb8Var) {
        super(((jb8) tb8Var).x);
        ArrayList arrayList = new ArrayList(tb8Var.z.size());
        this.z = arrayList;
        arrayList.addAll(tb8Var.z);
        ArrayList arrayList2 = new ArrayList(tb8Var.A.size());
        this.A = arrayList2;
        arrayList2.addAll(tb8Var.A);
        this.B = tb8Var.B;
    }
}
