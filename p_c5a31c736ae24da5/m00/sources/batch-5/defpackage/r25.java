package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.modules.permissions.PermissionsModule;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class r25 implements Callback {
    public final /* synthetic */ Promise A;
    public final /* synthetic */ ArrayList x;
    public final /* synthetic */ WritableNativeMap y;
    public final /* synthetic */ PermissionsModule z;

    public r25(ArrayList arrayList, WritableNativeMap writableNativeMap, PermissionsModule permissionsModule, Promise promise) {
        this.x = arrayList;
        this.y = writableNativeMap;
        this.z = permissionsModule;
        this.A = promise;
    }

    public final void invoke(Object... objArr) {
        objArr.getClass();
        int i = 0;
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        Object obj2 = objArr[1];
        obj2.getClass();
        n25 n25Var = (n25) obj2;
        ArrayList arrayList = this.x;
        int size = arrayList.size();
        while (true) {
            WritableNativeMap writableNativeMap = this.y;
            if (i >= size) {
                this.A.resolve(writableNativeMap);
                return;
            }
            Object obj3 = arrayList.get(i);
            obj3.getClass();
            String str = (String) obj3;
            int length = iArr.length;
            PermissionsModule permissionsModule = this.z;
            if (length > i && iArr[i] == 0) {
                writableNativeMap.putString(str, PermissionsModule.access$getGRANTED$p(permissionsModule));
            } else if (n25Var.shouldShowRequestPermissionRationale(str)) {
                writableNativeMap.putString(str, PermissionsModule.access$getDENIED$p(permissionsModule));
            } else {
                writableNativeMap.putString(str, PermissionsModule.access$getNEVER_ASK_AGAIN$p(permissionsModule));
            }
            i++;
        }
    }
}
