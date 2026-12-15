package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o11 implements v82 {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final hi4 i;
    public final s54 j;
    public final Uri k;
    public final ec5 l;
    public final List m;

    public o11(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ec5 ec5Var, hi4 hi4Var, s54 s54Var, Uri uri, ArrayList arrayList) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.l = ec5Var;
        this.i = hi4Var;
        this.k = uri;
        this.j = s54Var;
        this.m = arrayList;
    }

    public final Object a(List list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new r07(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            if (i >= this.m.size()) {
                break;
            }
            if (((r07) linkedList.peek()).x != i) {
                long jC = c(i);
                if (jC != -9223372036854775807L) {
                    j2 += jC;
                }
            } else {
                m25 m25VarB = b(i);
                List list2 = m25VarB.c;
                r07 r07Var = (r07) linkedList.poll();
                int i2 = r07Var.x;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i3 = r07Var.y;
                    i8 i8Var = (i8) list2.get(i3);
                    List list3 = i8Var.c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add((g26) list3.get(r07Var.z));
                        r07Var = (r07) linkedList.poll();
                        if (r07Var.x != i2) {
                            break;
                        }
                    } while (r07Var.y == i3);
                    j = j2;
                    arrayList2.add(new i8(i8Var.a, i8Var.b, arrayList3, i8Var.d, i8Var.e, i8Var.f));
                    if (r07Var.x != i2) {
                        break;
                    }
                    j2 = j;
                }
                linkedList.addFirst(r07Var);
                arrayList.add(new m25(m25VarB.a, m25VarB.b - j, arrayList2, m25VarB.d));
                j2 = j;
            }
            i++;
        }
        long j3 = j2;
        long j4 = this.b;
        return new o11(this.a, j4 != -9223372036854775807L ? j4 - j3 : -9223372036854775807L, this.c, this.d, this.e, this.f, this.g, this.h, this.l, this.i, this.j, this.k, arrayList);
    }

    public final m25 b(int i) {
        return (m25) this.m.get(i);
    }

    public final long c(int i) {
        long j;
        long j2;
        List list = this.m;
        if (i == list.size() - 1) {
            j = this.b;
            if (j == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j2 = ((m25) list.get(i)).b;
        } else {
            j = ((m25) list.get(i + 1)).b;
            j2 = ((m25) list.get(i)).b;
        }
        return j - j2;
    }

    public final long d(int i) {
        return sq7.O(c(i));
    }
}
