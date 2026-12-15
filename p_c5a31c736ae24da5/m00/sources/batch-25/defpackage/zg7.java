package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zg7 implements Iterable, ni3 {
    public static final b57 y = new b57();
    public static final zg7 z = new zg7(dr1.x);
    public final nk x;

    public zg7(List list) {
        this.x = yq1.x;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fd fdVar = (fd) it.next();
            fdVar.getClass();
            String strE = iz5.a.b(fd.class).e();
            strE.getClass();
            int iX = y.x(strE);
            int iA = this.x.a();
            if (iA == 0) {
                nk nkVar = this.x;
                if (!(nkVar instanceof yq1)) {
                    a66.m(a(nkVar, 0, "EmptyArrayMap"));
                    throw null;
                }
                this.x = new lx4(iX, fdVar);
            } else if (iA != 1) {
                this.x.b(iX, fdVar);
            } else {
                nk nkVar2 = this.x;
                try {
                    nkVar2.getClass();
                    lx4 lx4Var = (lx4) nkVar2;
                    int i = lx4Var.y;
                    if (i == iX) {
                        this.x = new lx4(iX, fdVar);
                    } else {
                        qk qkVar = new qk();
                        qkVar.x = new Object[20];
                        qkVar.y = 0;
                        qkVar.b(i, lx4Var.x);
                        this.x = qkVar;
                        this.x.b(iX, fdVar);
                    }
                } catch (ClassCastException e) {
                    c82.m(a(nkVar2, 1, "OneElementArrayMap"), e);
                    throw null;
                }
            }
        }
    }

    public static String a(nk nkVar, int i, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(nkVar.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) y.x;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(il0.j0(nkVar, 10));
        int i2 = 0;
        for (Object obj : nkVar) {
            int i3 = i2 + 1;
            Object obj2 = null;
            if (i2 < 0) {
                hl0.c0();
                throw null;
            }
            for (Object obj3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() == i2) {
                    obj2 = obj3;
                    break;
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + '[' + i2 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.x.a() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.x.iterator();
    }
}
