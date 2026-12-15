package defpackage;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class oi extends i47 implements Function2 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ wi C;
    public wi x;
    public Iterator y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(wi wiVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.C = wiVar;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        oi oiVar = new oi(this.C, rt0Var);
        oiVar.B = obj;
        return oiVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((oi) create((nv0) obj, (rt0) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        wi wiVar;
        Iterable iterable;
        Object z46Var;
        nv0 nv0Var = (nv0) this.B;
        int i = this.A;
        Iterator it = null;
        if (i == 0) {
            tn2.C(obj);
            wiVar = this.C;
            File file = new File(wiVar.b().getNoBackupFilesDir(), "ExpoAppMetrics/pending-errors");
            file.mkdirs();
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                iterable = dr1.x;
            } else {
                ArrayList arrayList = new ArrayList();
                for (File file2 : fileArrListFiles) {
                    file2.getClass();
                    if (k82.L(file2).equals("tmp")) {
                        arrayList.add(file2);
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((File) it2.next()).delete();
                }
                ArrayList arrayList2 = new ArrayList();
                for (File file3 : fileArrListFiles) {
                    file3.getClass();
                    if (k82.L(file3).equals("json")) {
                        arrayList2.add(file3);
                    }
                }
                List listW0 = gl0.W0(arrayList2, new y94(13));
                int size = listW0.size() - 5;
                if (size < 0) {
                    size = 0;
                }
                if (size > 0) {
                    Log.w("AppMetrics", "Dropping " + size + " pending error file(s) past the 5 cap.");
                }
                ArrayList arrayList3 = new ArrayList();
                int i2 = 0;
                for (Object obj2 : listW0) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        hl0.c0();
                        throw null;
                    }
                    File file4 = (File) obj2;
                    if (i2 >= size) {
                        try {
                            rc3 rc3Var = sc3.d;
                            file4.getClass();
                            String strN = k82.N(file4, qf0.a);
                            rc3Var.getClass();
                            z46Var = (b25) rc3Var.b(b25.Companion.serializer(), strN);
                        } catch (Throwable th) {
                            z46Var = new z46(th);
                        }
                        if (z46Var instanceof z46) {
                            z46Var = null;
                        }
                        b25 b25Var = (b25) z46Var;
                        if (b25Var != null) {
                            arrayList3.add(b25Var);
                        }
                    }
                    file4.delete();
                    i2 = i3;
                }
                iterable = arrayList3;
            }
            it = iterable.iterator();
            i = 0;
        } else {
            if (i != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.z;
            it = this.y;
            wiVar = this.x;
            tn2.C(obj);
        }
        while (it.hasNext()) {
            b25 b25Var2 = (b25) it.next();
            sk6 sk6VarD = wiVar.d();
            b25Var2.getClass();
            List listS = hl0.S(oc8.v(b25Var2.e, b25Var2.a, b25Var2.b, b25Var2.c, b25Var2.d, null, true, b25Var2.f));
            String str = b25Var2.e;
            this.B = nv0Var;
            this.x = wiVar;
            this.y = it;
            this.z = i;
            this.A = 1;
            uw3 uw3VarX = sk6VarD.b.x();
            Object objY = g07.y(this, uw3VarX.a, new sw0(uw3VarX, 3, sk6.h(str, listS)), false, true);
            Object obj3 = ov0.x;
            if (objY != obj3) {
                objY = Unit.INSTANCE;
            }
            if (objY != obj3) {
                objY = Unit.INSTANCE;
            }
            if (objY == obj3) {
                return obj3;
            }
        }
        return Unit.INSTANCE;
    }
}
