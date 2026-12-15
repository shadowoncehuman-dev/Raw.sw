package defpackage;

import android.os.Parcel;
import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ph4 implements ev0, iu3, c16, xc8 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ ph4 y = new ph4(13);
    public static final /* synthetic */ ph4 z = new ph4(14);
    public static final /* synthetic */ ph4 A = new ph4(15);
    public static final /* synthetic */ ph4 B = new ph4(16);
    public static final /* synthetic */ ph4 C = new ph4(17);
    public static final /* synthetic */ ph4 D = new ph4(18);
    public static final /* synthetic */ ph4 E = new ph4(19);
    public static final /* synthetic */ ph4 F = new ph4(20);
    public static final /* synthetic */ ph4 G = new ph4(21);
    public static final /* synthetic */ ph4 H = new ph4(22);
    public static final /* synthetic */ ph4 I = new ph4(23);
    public static final /* synthetic */ ph4 J = new ph4(24);

    public /* synthetic */ ph4(int i) {
        this.x = i;
    }

    public Object a() {
        switch (this.x) {
            case 13:
                List list = xf8.a;
                mq8.y.b();
                Boolean bool = (Boolean) nq8.c.b();
                bool.getClass();
                return bool;
            case 14:
                List list2 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.r.b()).longValue());
            case 15:
                List list3 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.K.b()).longValue());
            case 16:
                List list4 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.h0.b();
                l.getClass();
                return l;
            case 17:
                List list5 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.s0.b()).longValue());
            case 18:
                List list6 = xf8.a;
                kq8.y.a();
                Long l2 = (Long) lq8.e.b();
                l2.getClass();
                return l2;
            case 19:
                List list7 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.j0.b()).longValue());
            case 20:
                List list8 = xf8.a;
                ap8.y.a();
                return (String) dp8.b0.b();
            case 21:
                List list9 = xf8.a;
                Boolean bool2 = (Boolean) vp8.b.b();
                bool2.getClass();
                return bool2;
            case 22:
                List list10 = xf8.a;
                Boolean bool3 = (Boolean) tp8.b.b();
                bool3.getClass();
                return bool3;
            case 23:
                List list11 = xf8.a;
                Boolean bool4 = (Boolean) np8.b.b();
                bool4.getClass();
                return bool4;
            default:
                return new Boolean(((Boolean) ar8.a.b()).booleanValue());
        }
    }

    public void accept(Object obj, Object obj2) {
        gk8 gk8Var = (gk8) ((ya8) obj).s();
        kb8 kb8Var = new kb8((t77) obj2, 0);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = kd8.a;
        parcelObtain.writeStrongBinder(kb8Var);
        gk8Var.a(parcelObtain, 1);
    }

    public void b() {
        synchronized (hj7.c) {
            Object obj = hj7.d;
            synchronized (obj) {
                if (hj7.e) {
                    return;
                }
                long jA = hj7.a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    hj7.f = jA;
                    hj7.e = true;
                }
            }
        }
    }

    public /* synthetic */ ph4(int i, Object obj) {
        this.x = i;
    }

    public void c() {
    }
}
