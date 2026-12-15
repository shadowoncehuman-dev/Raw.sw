package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class pn0 implements zw4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xf2 b;

    public /* synthetic */ pn0(xf2 xf2Var, int i) {
        this.a = i;
        this.b = xf2Var;
    }

    @Override // defpackage.zw4
    public final void a(un0 un0Var) {
        int i = this.a;
        xf2 xf2Var = this.b;
        switch (i) {
            case 0:
                un0Var.getClass();
                Bundle bundleX = ((d74) ((un0) xf2Var).A.y).x("android:support:activity-result");
                if (bundleX != null) {
                    sn0 sn0Var = ((un0) xf2Var).F;
                    LinkedHashMap linkedHashMap = sn0Var.b;
                    LinkedHashMap linkedHashMap2 = sn0Var.a;
                    Bundle bundle = sn0Var.g;
                    ArrayList<Integer> integerArrayList = bundleX.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleX.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleX.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            sn0Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleX.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            String str = stringArrayList.get(i2);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    yh7.f(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i2);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i2);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            sn0Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                wf2 wf2Var = (wf2) xf2Var.Q.x;
                wf2Var.K.b(wf2Var, wf2Var, null);
                break;
        }
    }
}
