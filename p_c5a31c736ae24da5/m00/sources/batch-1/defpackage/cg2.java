package defpackage;

import android.os.Bundle;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class cg2 implements ed6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cg2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.ed6
    public final Bundle a() {
        Pair[] pairArr;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return ((kg2) obj).Z();
            default:
                k71 k71Var = (k71) obj;
                for (Map.Entry entry : x14.b0((LinkedHashMap) k71Var.B).entrySet()) {
                    k71Var.e(((pz6) entry.getValue()).h(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : x14.b0((LinkedHashMap) k71Var.z).entrySet()) {
                    k71Var.e(((ed6) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) k71Var.y;
                if (linkedHashMap.isEmpty()) {
                    pairArr = new Pair[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new Pair((String) entry3.getKey(), entry3.getValue()));
                    }
                    pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                }
                return vv.d((Pair[]) Arrays.copyOf(pairArr, pairArr.length));
        }
    }
}
