package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import com.google.android.material.internal.CheckableImageButton;
import com.razorpay.o_$O$0$$;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class k84 implements v84, t84, v14, o25, jh6, w16, kk2, yf0, bs0, vl4, d07, sm7, y47, xw4, ix4 {
    public final /* synthetic */ int x;
    public final /* synthetic */ Object y;

    public /* synthetic */ k84(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public Object a() {
        throw new IllegalArgumentException(pa3.i("Cannot allocate ", (Class) this.y));
    }

    public void accept(Object obj) {
        int i = this.x;
        Object obj2 = this.y;
        switch (i) {
            case 13:
                q27 q27Var = (q27) obj2;
                oy0 oy0Var = (oy0) obj;
                p27 p27Var = new p27(oy0Var.b, to4.r(oy0Var.a, oy0Var.c));
                q27Var.c.add(p27Var);
                long j = q27Var.j;
                if (j == -9223372036854775807L || oy0Var.d >= j) {
                    q27Var.g(p27Var);
                }
                break;
            default:
                ((b33) obj2).c((oy0) obj);
                break;
        }
    }

    public Object apply(Object obj) {
        sw swVar = (sw) this.y;
        Bitmap bitmapCreateScaledBitmap = (Bitmap) obj;
        int width = bitmapCreateScaledBitmap.getWidth();
        int i = swVar.y;
        if (width > i || bitmapCreateScaledBitmap.getHeight() > i) {
            float f = i;
            float width2 = bitmapCreateScaledBitmap.getWidth();
            float height = bitmapCreateScaledBitmap.getHeight();
            float fMin = Math.min(f / width2, f / height);
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, (int) (width2 * fMin), (int) (height * fMin), true);
        }
        return Build.VERSION.SDK_INT >= 31 ? ym.f(bitmapCreateScaledBitmap) : bitmapCreateScaledBitmap;
    }

    public void b(p75 p75Var, r64 r64Var) {
        ((bs0) this.y).accept(p75Var);
    }

    public void c() {
        az6 az6Var = (az6) this.y;
        CheckableImageButton checkableImageButton = az6Var.A;
        eo7.V(checkableImageButton, az6Var.F, checkableImageButton.getContentDescription());
    }

    public Object d() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case ma5.INTEGER_FIELD_NUMBER /* 3 */:
                return ((sm7) obj).a();
            case ma5.LONG_FIELD_NUMBER /* 4 */:
                return ((Constructor) obj).newInstance(null);
            default:
                return ((ki3) obj).callBy(er1.x);
        }
    }

    @Override // defpackage.jh6
    public boolean g() {
        ch6.j((ch6) this.y);
        return false;
    }

    @Override // defpackage.w16
    public void i(long j, y05 y05Var) {
        int i = this.x;
        ri6 ri6Var = (ri6) this.y;
        switch (i) {
            case 10:
                e74.e(j, y05Var, ri6Var.c);
                break;
            default:
                e74.f(j, y05Var, ri6Var.c);
                break;
        }
    }

    public Object k() {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 19:
                b86 b86Var = (b86) ((yh) obj).i;
                SQLiteDatabase sQLiteDatabaseE = b86Var.e();
                sQLiteDatabaseE.beginTransaction();
                try {
                    sQLiteDatabaseE.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseE.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + b86Var.y.i()).execute();
                    sQLiteDatabaseE.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseE.endTransaction();
                }
            default:
                fk6 fk6Var = (fk6) obj;
                Iterator it = ((Iterable) ((b86) fk6Var.y).p(new a66(3))).iterator();
                while (it.hasNext()) {
                    ((n21) fk6Var.z).E((pu) it.next(), 1, false);
                }
                return null;
        }
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        t84 t84Var = (t84) this.y;
        u23 u23Var = u23.y;
        if (l74Var.j()) {
            return u23Var;
        }
        t84Var.b(l74Var.t, r64Var);
        x84.O(l74Var, r64Var, i, new vk6(0));
        return u23Var;
    }

    @Override // defpackage.v14
    public Object o(Object obj, Object obj2) {
        return e74.E((List) ((Collection) obj2), new d74(((vh4) this.y).C, obj, 21, false));
    }

    public void onComplete(p77 p77Var) {
        int i = this.x;
        Object obj = this.y;
        switch (i) {
            case 21:
                vv.i((Intent) obj);
                break;
            case 22:
                ((f58) obj).b.d(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        GeolocationPermissions.Callback callback;
        String str;
        int i2 = this.x;
        Object obj = this.y;
        switch (i2) {
            case ma5.STRING_SET_FIELD_NUMBER /* 6 */:
                y25 y25Var = (y25) obj;
                strArr.getClass();
                iArr.getClass();
                if (i != 13) {
                    return false;
                }
                synchronized (y25Var) {
                    u25 u25Var = y25Var.g;
                    if (u25Var == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    u25Var.a(y25Var.k(strArr, iArr));
                    y25Var.g = null;
                    Pair pair = (Pair) y25Var.f.poll();
                    if (pair != null) {
                        uj7 uj7Var = y25Var.b;
                        Activity currentActivity = uj7Var != null ? uj7Var.a.getCurrentActivity() : null;
                        n25 n25Var = currentActivity instanceof n25 ? (n25) currentActivity : null;
                        Object obj2 = pair.y;
                        if (n25Var != null) {
                            y25Var.g = (u25) obj2;
                            ((qm5) n25Var).t((String[]) pair.x, 13, new k84(6, y25Var));
                            return false;
                        }
                        u25 u25Var2 = (u25) obj2;
                        Object obj3 = pair.x;
                        String[] strArr2 = (String[]) obj3;
                        int length = ((Object[]) obj3).length;
                        int[] iArr2 = new int[length];
                        for (int i3 = 0; i3 < length; i3++) {
                            iArr2[i3] = -1;
                        }
                        u25Var2.a(y25Var.k(strArr2, iArr2));
                        for (Pair pair2 : y25Var.f) {
                            u25 u25Var3 = (u25) pair2.y;
                            Object obj4 = pair2.x;
                            String[] strArr3 = (String[]) obj4;
                            int length2 = ((Object[]) obj4).length;
                            int[] iArr3 = new int[length2];
                            for (int i4 = 0; i4 < length2; i4++) {
                                iArr3[i4] = -1;
                            }
                            u25Var3.a(y25Var.k(strArr3, iArr3));
                        }
                        y25Var.f.clear();
                    }
                    return true;
                }
            default:
                ki5 ki5Var = (ki5) obj;
                ArrayList arrayList5 = ki5Var.F;
                ki5Var.E = false;
                boolean z = false;
                for (int i5 = 0; i5 < strArr.length; i5++) {
                    String str2 = strArr[i5];
                    boolean z2 = iArr[i5] == 0;
                    if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = ki5Var.C) != null && (str = ki5Var.D) != null) {
                        if (z2) {
                            callback.invoke(str, true, false);
                        } else {
                            callback.invoke(str, false, false);
                        }
                        ki5Var.C = null;
                        ki5Var.D = null;
                    }
                    if (str2.equals("android.permission.RECORD_AUDIO")) {
                        if (z2 && (arrayList4 = ki5Var.B) != null) {
                            arrayList4.add("android.webkit.resource.AUDIO_CAPTURE");
                        }
                        z = true;
                    }
                    if (str2.equals("android.permission.CAMERA")) {
                        if (z2 && (arrayList3 = ki5Var.B) != null) {
                            arrayList3.add("android.webkit.resource.VIDEO_CAPTURE");
                        }
                        z = true;
                    }
                    if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                        if (z2 && (arrayList2 = ki5Var.B) != null) {
                            arrayList2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                        }
                        z = true;
                    }
                }
                if (z && (permissionRequest = ki5Var.A) != null && (arrayList = ki5Var.B) != null) {
                    permissionRequest.grant((String[]) arrayList.toArray(new String[0]));
                    ki5Var.A = null;
                    ki5Var.B = null;
                }
                if (arrayList5.isEmpty()) {
                    return true;
                }
                ki5Var.a(arrayList5);
                return false;
        }
    }

    public void onSuccess(Object obj) {
        o_$O$0$$.b((Activity) this.y, (PendingIntent) obj);
    }
}
