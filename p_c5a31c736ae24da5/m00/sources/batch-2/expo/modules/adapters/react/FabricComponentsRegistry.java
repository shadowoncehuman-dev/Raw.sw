package expo.modules.adapters.react;

import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import expo.modules.kotlin.jni.ExpectedType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004JF\u0010\f\u001a\u00020\u000b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\u0005H\u0082 ¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lexpo/modules/adapters/react/FabricComponentsRegistry;", "", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "", "", "componentNames", "statePropNames", "Lexpo/modules/kotlin/jni/ExpectedType;", "statePropTypes", "", "registerComponentsRegistry", "([Ljava/lang/String;[[Ljava/lang/String;[[Lexpo/modules/kotlin/jni/ExpectedType;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FabricComponentsRegistry {
    private final HybridData mHybridData = initHybrid();

    static {
        SoLoader.m("expo-modules-core");
    }

    public FabricComponentsRegistry(ArrayList arrayList) {
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = "ViewManagerAdapter_".concat(((kx7) arrayList.get(i)).b());
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Map map = ((kx7) it.next()).b.c;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = map.entrySet().iterator();
            while (it2.hasNext()) {
                ((zo0) ((Map.Entry) it2.next()).getValue()).getClass();
            }
            arrayList2.add(linkedHashMap.values());
        }
        String[][] strArr2 = new String[size][];
        for (int i2 = 0; i2 < size; i2++) {
            int size2 = ((Collection) arrayList2.get(i2)).size();
            String[] strArr3 = new String[size2];
            for (int i3 = 0; i3 < size2; i3++) {
                strArr3[i3] = ((zo0) gl0.z0((Iterable) arrayList2.get(i2), i3)).a;
            }
            strArr2[i2] = strArr3;
        }
        ExpectedType[][] expectedTypeArr = new ExpectedType[size][];
        for (int i4 = 0; i4 < size; i4++) {
            int size3 = ((Collection) arrayList2.get(i4)).size();
            ExpectedType[] expectedTypeArr2 = new ExpectedType[size3];
            for (int i5 = 0; i5 < size3; i5++) {
                expectedTypeArr2[i5] = ((hh7) ((zo0) gl0.z0((Iterable) arrayList2.get(i4), i5)).b.c.getValue()).c();
            }
            expectedTypeArr[i4] = expectedTypeArr2;
        }
        registerComponentsRegistry(strArr, strArr2, expectedTypeArr);
    }

    private final native HybridData initHybrid();

    private final native void registerComponentsRegistry(String[] componentNames, String[][] statePropNames, ExpectedType[][] statePropTypes);

    public final void finalize() {
        this.mHybridData.resetNative();
    }
}
