package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ri8 implements Runnable {
    public final /* synthetic */ int x;
    public final /* synthetic */ uq8 y;
    public final /* synthetic */ jj8 z;

    public /* synthetic */ ri8(jj8 jj8Var, uq8 uq8Var, int i) {
        this.x = i;
        this.y = uq8Var;
        this.z = jj8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.x;
        uq8 uq8Var = this.y;
        jj8 jj8Var = this.z;
        switch (i) {
            case 0:
                jj8Var.g.x();
                jj8Var.g.V(uq8Var);
                break;
            case WebMessagePayloadBoundaryInterface.WebMessagePayloadType.TYPE_ARRAY_BUFFER /* 1 */:
                jj8Var.g.x();
                fp8 fp8Var = jj8Var.g;
                fp8Var.z().f1();
                fp8Var.k0();
                lq7.l(uq8Var);
                String str = uq8Var.x;
                lq7.i(str);
                int i2 = 0;
                if (fp8Var.b0().q1(null, xf8.z0)) {
                    fp8Var.h0().getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iO1 = fp8Var.b0().o1(null, xf8.i0);
                    fp8Var.b0();
                    long jLongValue = jCurrentTimeMillis - ((Long) xf8.e.a(null)).longValue();
                    while (i2 < iO1 && fp8Var.F(jLongValue, null)) {
                        i2++;
                    }
                } else {
                    fp8Var.b0();
                    long jIntValue = ((Integer) xf8.l.a(null)).intValue();
                    while (i2 < jIntValue && fp8Var.F(0L, str)) {
                        i2++;
                    }
                }
                if (fp8Var.b0().q1(null, xf8.A0)) {
                    fp8Var.z().f1();
                    fp8Var.E();
                }
                so8 so8Var = fp8Var.G;
                int iB = d37.b(uq8Var.b0);
                so8Var.f1();
                if (iB == 2 && !so8.j1(str)) {
                    ai8 ai8Var = ((eo8) so8Var).z.x;
                    fp8.R(ai8Var);
                    pg8 pg8VarS1 = ai8Var.s1(str);
                    if (pg8VarS1 != null && pg8VarS1.C() && !pg8VarS1.D().p().isEmpty()) {
                        fp8Var.q().L.c(str, "[sgtm] Going background, trigger client side upload. appId");
                        fp8Var.h0().getClass();
                        fp8Var.m(System.currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 2:
                jj8Var.g.x();
                fp8 fp8Var2 = jj8Var.g;
                fp8Var2.z().f1();
                fp8Var2.k0();
                lq7.i(uq8Var.x);
                fp8Var2.Z(uq8Var);
                break;
            case 3:
                jj8Var.g.x();
                fp8 fp8Var3 = jj8Var.g;
                if (fp8Var3.V != null) {
                    ArrayList arrayList = new ArrayList();
                    fp8Var3.W = arrayList;
                    arrayList.addAll(fp8Var3.V);
                }
                ec8 ec8Var = fp8Var3.z;
                fp8.R(ec8Var);
                ni8 ni8Var = (ni8) ((ko8) ec8Var).y;
                String str2 = uq8Var.x;
                lq7.l(str2);
                lq7.i(str2);
                ec8Var.f1();
                ec8Var.h1();
                try {
                    SQLiteDatabase sQLiteDatabaseV1 = ec8Var.V1();
                    String[] strArr = {str2};
                    int iDelete = sQLiteDatabaseV1.delete("apps", "app_id=?", strArr) + sQLiteDatabaseV1.delete("events", "app_id=?", strArr) + sQLiteDatabaseV1.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseV1.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseV1.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseV1.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseV1.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseV1.delete("queue", "app_id=?", strArr) + sQLiteDatabaseV1.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseV1.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseV1.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseV1.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseV1.delete("upload_queue", "app_id=?", strArr);
                    if (ni8Var.A.q1(null, xf8.h1)) {
                        iDelete += sQLiteDatabaseV1.delete("no_data_mode_events", "app_id=?", strArr);
                    }
                    if (iDelete > 0) {
                        yg8 yg8Var = ni8Var.C;
                        ni8.g(yg8Var);
                        yg8Var.L.d(str2, Integer.valueOf(iDelete), "Reset analytics data. app, records");
                    }
                } catch (SQLiteException e) {
                    yg8 yg8Var2 = ni8Var.C;
                    ni8.g(yg8Var2);
                    yg8Var2.D.d(yg8.o1(str2), e, "Error resetting analytics data. appId, error");
                }
                if (uq8Var.E) {
                    fp8Var3.V(uq8Var);
                }
                break;
            case 4:
                jj8Var.g.x();
                fp8 fp8Var4 = jj8Var.g;
                fp8Var4.z().f1();
                fp8Var4.k0();
                lq7.i(uq8Var.x);
                fp8Var4.l0(uq8Var);
                fp8Var4.m0(uq8Var);
                break;
            case 5:
                fp8 fp8Var5 = jj8Var.g;
                fp8Var5.x();
                fp8Var5.m0(uq8Var);
                break;
            default:
                fp8 fp8Var6 = jj8Var.g;
                fp8Var6.x();
                fp8Var6.l0(uq8Var);
                break;
        }
    }
}
