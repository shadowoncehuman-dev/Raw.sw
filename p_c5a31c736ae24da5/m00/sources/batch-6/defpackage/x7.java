package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x7 extends s7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sn0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ t78 d;

    public /* synthetic */ x7(sn0 sn0Var, String str, t78 t78Var, int i) {
        this.a = i;
        this.b = sn0Var;
        this.c = str;
        this.d = t78Var;
    }

    public final void a(Object obj) throws Exception {
        int i = this.a;
        t78 t78Var = this.d;
        String str = this.c;
        sn0 sn0Var = this.b;
        switch (i) {
            case 0:
                LinkedHashMap linkedHashMap = sn0Var.b;
                ArrayList arrayList = sn0Var.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    jf4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", t78Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    sn0Var.b(iIntValue, t78Var, obj);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = sn0Var.d;
                Object obj3 = sn0Var.b.get(str);
                if (obj3 == null) {
                    jf4.l("Attempting to launch an unregistered ActivityResultLauncher with contract ", t78Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    sn0Var.b(iIntValue2, t78Var, obj);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    public final void b() {
        int i = this.a;
        String str = this.c;
        sn0 sn0Var = this.b;
        switch (i) {
            case 0:
                sn0Var.e(str);
                break;
            default:
                sn0Var.e(str);
                break;
        }
    }
}
