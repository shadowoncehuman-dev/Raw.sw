package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lf extends nf {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ qf d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(qf qfVar, Context context) {
        super(qfVar);
        this.d = qfVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public final IntentFilter f() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    public final int g() {
        Location location;
        boolean z;
        long j;
        Location lastKnownLocation;
        int i = this.c;
        Object obj = this.e;
        switch (i) {
            case 0:
                return ff.a((PowerManager) obj) ? 2 : 1;
            default:
                aw4 aw4Var = (aw4) obj;
                u27 u27Var = (u27) aw4Var.z;
                LocationManager locationManager = (LocationManager) aw4Var.y;
                if (u27Var.b <= System.currentTimeMillis()) {
                    Context context = (Context) aw4Var.x;
                    Location lastKnownLocation2 = null;
                    if (e74.d(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("network")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("network");
                            } else {
                                lastKnownLocation = null;
                            }
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (e74.d(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (e00.e == null) {
                            e00.e = new e00();
                        }
                        e00 e00Var = e00.e;
                        e00Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        e00Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z = e00Var.c == 1;
                        long j2 = e00Var.b;
                        long j3 = e00Var.a;
                        e00Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j4 = e00Var.b;
                        if (j2 == -1 || j3 == -1) {
                            j = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j3) {
                                j2 = j4;
                            } else if (jCurrentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        u27Var.a = z;
                        u27Var.b = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z = true;
                        }
                    }
                    break;
                } else {
                    z = u27Var.a;
                }
                return z ? 2 : 1;
        }
    }

    public final void j() {
        int i = this.c;
        qf qfVar = this.d;
        switch (i) {
            case 0:
                qfVar.n(true, true);
                break;
            default:
                qfVar.n(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(qf qfVar, aw4 aw4Var) {
        super(qfVar);
        this.d = qfVar;
        this.e = aw4Var;
    }
}
