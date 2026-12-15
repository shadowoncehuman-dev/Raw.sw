package expo.modules.kotlin.jni;

import expo.modules.notifications.service.NotificationsService;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lexpo/modules/kotlin/jni/ExpectedType;", "", "", "getCombinedTypes", "()I", "", "Lexpo/modules/kotlin/jni/SingleType;", "getPossibleTypes", "()[Lexpo/modules/kotlin/jni/SingleType;", "getFirstType", "()Lexpo/modules/kotlin/jni/SingleType;", "q40", "expo-modules-core_release"}, k = NotificationsService.ERROR_CODE, mv = {2, 2, NotificationsService.SUCCESS_CODE}, xi = 48)
public final class ExpectedType {
    public final SingleType[] a;
    public final int b;

    public ExpectedType(aw0... aw0VarArr) {
        ArrayList arrayList = new ArrayList(aw0VarArr.length);
        for (aw0 aw0Var : aw0VarArr) {
            arrayList.add(new SingleType(aw0Var, null));
        }
        SingleType[] singleTypeArr = (SingleType[]) arrayList.toArray(new SingleType[0]);
        this((SingleType[]) Arrays.copyOf(singleTypeArr, singleTypeArr.length));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ExpectedType)) {
            return false;
        }
        SingleType[] singleTypeArr = this.a;
        int length = singleTypeArr.length;
        SingleType[] singleTypeArr2 = ((ExpectedType) obj).a;
        if (length != singleTypeArr2.length) {
            return false;
        }
        int length2 = singleTypeArr.length;
        for (int i = 0; i < length2; i++) {
            SingleType singleType = singleTypeArr[i];
            aw0 aw0Var = singleType.a;
            SingleType singleType2 = singleTypeArr2[i];
            if (aw0Var != singleType2.a || !t73.d(singleType, singleType2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: getCombinedTypes, reason: from getter */
    public final int getB() {
        return this.b;
    }

    public final SingleType getFirstType() {
        return (SingleType) zk.d0(this.a);
    }

    /* JADX INFO: renamed from: getPossibleTypes, reason: from getter */
    public final SingleType[] getA() {
        return this.a;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a) + (this.b * 31);
    }

    public ExpectedType(SingleType... singleTypeArr) {
        this.a = singleTypeArr;
        int cppType = 0;
        for (SingleType singleType : singleTypeArr) {
            cppType |= singleType.getCppType();
        }
        this.b = cppType;
    }
}
