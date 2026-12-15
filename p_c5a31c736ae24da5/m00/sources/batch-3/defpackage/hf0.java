package defpackage;

import expo.modules.notifications.service.NotificationsService;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class hf0 extends mf0 {
    public final /* synthetic */ int x = 0;
    public final Object y;

    public hf0(String str) {
        char[] charArray = str.toString().toCharArray();
        this.y = charArray;
        Arrays.sort(charArray);
    }

    public final boolean apply(Object obj) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                break;
        }
        return c(((Character) obj).charValue());
    }

    @Override // defpackage.mf0
    public final boolean c(char c) {
        switch (this.x) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                return Arrays.binarySearch((char[]) this.y, c) >= 0;
            default:
                return !((mf0) this.y).c(c);
        }
    }

    @Override // defpackage.mf0
    public mf0 d() {
        switch (this.x) {
            case NotificationsService.ERROR_CODE /* 1 */:
                return (mf0) this.y;
            default:
                return super.d();
        }
    }

    public final String toString() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case NotificationsService.SUCCESS_CODE /* 0 */:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(mf0.a(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((mf0) obj) + ".negate()";
        }
    }

    public hf0(mf0 mf0Var) {
        mf0Var.getClass();
        this.y = mf0Var;
    }
}
