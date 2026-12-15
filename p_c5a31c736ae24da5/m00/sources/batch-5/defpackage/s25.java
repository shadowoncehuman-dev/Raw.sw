package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.modules.permissions.PermissionsModule;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s25 implements Callback {
    public final /* synthetic */ Promise x;
    public final /* synthetic */ PermissionsModule y;
    public final /* synthetic */ String z;

    public s25(Promise promise, PermissionsModule permissionsModule, String str) {
        this.x = promise;
        this.y = permissionsModule;
        this.z = str;
    }

    public final void invoke(Object... objArr) {
        objArr.getClass();
        Object obj = objArr[0];
        obj.getClass();
        int[] iArr = (int[]) obj;
        int length = iArr.length;
        Promise promise = this.x;
        PermissionsModule permissionsModule = this.y;
        if (length != 0 && iArr[0] == 0) {
            promise.resolve(PermissionsModule.access$getGRANTED$p(permissionsModule));
            return;
        }
        Object obj2 = objArr[1];
        obj2.getClass();
        if (((n25) obj2).shouldShowRequestPermissionRationale(this.z)) {
            promise.resolve(PermissionsModule.access$getDENIED$p(permissionsModule));
        } else {
            promise.resolve(PermissionsModule.access$getNEVER_ASK_AGAIN$p(permissionsModule));
        }
    }
}
