package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uy implements Comparator {
    public final /* synthetic */ int x;

    public /* synthetic */ uy(int i) {
        this.x = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z;
        switch (this.x) {
            case 0:
                return ((ue2) obj2).j - ((ue2) obj).j;
            case 1:
                bz bzVar = (bz) obj;
                bz bzVar2 = (bz) obj2;
                int iCompare = Integer.compare(bzVar.c, bzVar2.c);
                return iCompare != 0 ? iCompare : bzVar.b.compareTo(bzVar2.b);
            case 2:
                return Integer.compare(((zd0) obj2).b, ((zd0) obj).b);
            case 3:
                Integer num = (Integer) obj;
                Integer num2 = (Integer) obj2;
                if (num.intValue() == -1) {
                    return num2.intValue() == -1 ? 0 : -1;
                }
                if (num2.intValue() == -1) {
                    return 1;
                }
                return num.intValue() - num2.intValue();
            case 4:
                return Integer.compare(((tb1) ((List) obj).get(0)).C, ((tb1) ((List) obj2).get(0)).C);
            case 5:
                List list = (List) obj;
                List list2 = (List) obj2;
                int i = 8;
                int i2 = 9;
                return wm0.f(bc1.c((bc1) Collections.max(list, new uy(i)), (bc1) Collections.max(list2, new uy(i)))).a(list.size(), list2.size()).b((bc1) Collections.max(list, new uy(i2)), (bc1) Collections.max(list2, new uy(i2)), new uy(i2)).e();
            case 6:
                return ((sb1) Collections.max((List) obj)).c((sb1) Collections.max((List) obj2));
            case 7:
                return ((yb1) ((List) obj).get(0)).compareTo((yb1) ((List) obj2).get(0));
            case 8:
                return bc1.c((bc1) obj, (bc1) obj2);
            case 9:
                bc1 bc1Var = (bc1) obj;
                bc1 bc1Var2 = (bc1) obj2;
                boolean z2 = bc1Var.B;
                int i3 = bc1Var.G;
                jy4 jy4VarA = (z2 && bc1Var.E) ? cc1.k : cc1.k.a();
                boolean z3 = bc1Var.C.F;
                ym0 ym0VarB = ym0.a;
                if (z3) {
                    ym0VarB = ym0VarB.b(Integer.valueOf(i3), Integer.valueOf(bc1Var2.G), cc1.k.a());
                }
                return ym0VarB.b(Integer.valueOf(bc1Var.H), Integer.valueOf(bc1Var2.H), jy4VarA).b(Integer.valueOf(i3), Integer.valueOf(bc1Var2.G), jy4VarA).e();
            case 10:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    byte b = bArr[i4];
                    byte b2 = bArr2[i4];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 11:
                mm2 mm2Var = (mm2) obj;
                mm2 mm2Var2 = (mm2) obj2;
                boolean z4 = mm2Var.L;
                if ((z4 && mm2Var2.L) || ((z = mm2Var.M) && mm2Var2.M)) {
                    return Integer.signum(mm2Var2.K - mm2Var.K);
                }
                if (z4) {
                    return -1;
                }
                if (!mm2Var2.L) {
                    if (z) {
                        return -1;
                    }
                    if (!mm2Var2.M) {
                        return 0;
                    }
                }
                return 1;
            case 12:
                return ((ss2) obj).a.compareTo(((ss2) obj2).a);
            case 13:
                rp6 rp6Var = (rp6) obj;
                rp6 rp6Var2 = (rp6) obj2;
                long j = rp6Var.C;
                long j2 = rp6Var2.C;
                if (j - j2 == 0) {
                    return rp6Var.a(rp6Var2);
                }
                return j < j2 ? -1 : 1;
            case 14:
                return ((lr6) obj).a - ((lr6) obj2).a;
            case 15:
                return Float.compare(((lr6) obj).c, ((lr6) obj2).c);
            case 16:
                ot6 ot6Var = (ot6) obj;
                ot6 ot6Var2 = (ot6) obj2;
                int iCompare2 = Integer.compare(ot6Var2.b, ot6Var.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompareTo = ot6Var.c.compareTo(ot6Var2.c);
                return iCompareTo != 0 ? iCompareTo : ot6Var.d.compareTo(ot6Var2.d);
            case 17:
                ot6 ot6Var3 = (ot6) obj;
                ot6 ot6Var4 = (ot6) obj2;
                int iCompare3 = Integer.compare(ot6Var4.a, ot6Var3.a);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                int iCompareTo2 = ot6Var4.c.compareTo(ot6Var3.c);
                return iCompareTo2 != 0 ? iCompareTo2 : ot6Var4.d.compareTo(ot6Var3.d);
            case 18:
                return Integer.compare(((o28) obj).a.b, ((o28) obj2).a.b);
            default:
                return Long.compare(((n28) obj).b, ((n28) obj2).b);
        }
    }
}
