package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.common.api.GoogleApiActivity;
import io.sentry.a2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vo2 extends wo2 {
    public static final Object d = new Object();
    public static final vo2 e = new vo2();
    public static final int c = wo2.a;

    public static AlertDialog f(Activity activity, int i, v88 v88Var, DialogInterface.OnCancelListener onCancelListener) {
        String string;
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(h88.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        if (i == 1) {
            string = resources.getString(com.testranker.android.R.string.common_google_play_services_install_button);
        } else if (i != 2) {
            string = i != 3 ? resources.getString(R.string.ok) : resources.getString(com.testranker.android.R.string.common_google_play_services_enable_button);
        } else {
            string = resources.getString(com.testranker.android.R.string.common_google_play_services_update_button);
        }
        if (string != null) {
            builder.setPositiveButton(string, v88Var);
        }
        String strC = h88.c(activity, i);
        if (strC != null) {
            builder.setTitle(strC);
        }
        Log.w("GoogleApiAvailability", pa3.g(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void g(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof xf2) {
                lg2 lg2VarO = ((xf2) activity).o();
                o37 o37Var = new o37();
                lq7.m(alertDialog, "Cannot display null dialog");
                alertDialog.setOnCancelListener(null);
                alertDialog.setOnDismissListener(null);
                o37Var.J0 = alertDialog;
                o37Var.K0 = onCancelListener;
                o37Var.c0(lg2VarO, str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        dt1 dt1Var = new dt1();
        lq7.m(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        dt1Var.x = alertDialog;
        dt1Var.y = onCancelListener;
        dt1Var.show(fragmentManager, str);
    }

    public final AlertDialog c(Activity activity, int i, int i2, GoogleApiActivity googleApiActivity) {
        return f(activity, i, new o88(activity, i2, super.a(i, activity, "d")), googleApiActivity);
    }

    public final boolean d(int i) {
        int i2 = bp2.e;
        return i == 1 || i == 2 || i == 3 || i == 9;
    }

    public final void e(Activity activity) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            a66.m("makeGooglePlayServicesAvailable must be called from the main thread");
            return;
        }
        int iB = super.b(activity, c);
        if (iB == 0) {
            q23.r(null);
            return;
        }
        cr3 cr3VarB = h98.b(activity);
        j88 j88Var = (j88) cr3VarB.f("GmsAvailabilityHelper", j88.class);
        if (j88Var == null) {
            j88Var = new j88(cr3VarB);
            j88Var.C = new t77();
            cr3VarB.c("GmsAvailabilityHelper", j88Var);
        } else if (j88Var.C.a.f()) {
            j88Var.C = new t77();
        }
        j88Var.j(new xp0(iB, null, null), 0);
        or8 or8Var = j88Var.C.a;
    }

    public final void h(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", bv0.g("GMS core API Availability. ConnectionResult=", i, ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new q88(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strE = i == 6 ? h88.e(context, "common_google_play_services_resolution_required_title") : h88.c(context, i);
        if (strE == null) {
            strE = context.getResources().getString(com.testranker.android.R.string.common_google_play_services_notification_ticker);
        }
        String strD = (i == 6 || i == 19) ? h88.d(context, "common_google_play_services_resolution_required_text", h88.a(context)) : h88.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        lq7.l(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        cq4 cq4Var = new cq4(context, null);
        cq4Var.p = true;
        cq4Var.d(16, true);
        cq4Var.e = cq4.b(strE);
        bq4 bq4Var = new bq4(0);
        bq4Var.A = cq4.b(strD);
        cq4Var.g(bq4Var);
        PackageManager packageManager = context.getPackageManager();
        if (a51.n == null) {
            a51.n = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        if (a51.n.booleanValue()) {
            cq4Var.w.icon = context.getApplicationInfo().icon;
            cq4Var.j = 2;
            if (a51.o(context)) {
                cq4Var.b.add(new yp4(IconCompat.b(null, "", 2131231027), resources.getString(com.testranker.android.R.string.common_open_on_phone), pendingIntent, new Bundle(), null, true, true));
            } else {
                cq4Var.g = pendingIntent;
            }
        } else {
            cq4Var.w.icon = R.drawable.stat_sys_warning;
            cq4Var.w.tickerText = cq4.b(resources.getString(com.testranker.android.R.string.common_google_play_services_notification_ticker));
            cq4Var.w.when = System.currentTimeMillis();
            cq4Var.g = pendingIntent;
            cq4Var.f = cq4.b(strD);
        }
        if (v05.S()) {
            if (!v05.S()) {
                a2.f();
                return;
            }
            synchronized (d) {
            }
            NotificationChannel notificationChannelB = b02.b(notificationManager);
            String string = context.getResources().getString(com.testranker.android.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannelB == null) {
                b02.u(notificationManager, b02.c(string));
            } else if (!string.contentEquals(b02.g(notificationChannelB))) {
                b02.t(notificationChannelB, string);
                b02.u(notificationManager, notificationChannelB);
            }
            cq4Var.t = "com.google.android.gms.availability";
        }
        Notification notificationA = cq4Var.a();
        if (i == 1 || i == 2 || i == 3) {
            bp2.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationA);
    }

    public final void i(Activity activity, cr3 cr3Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog alertDialogF = f(activity, i, new t88(super.a(i, activity, "d"), cr3Var), onCancelListener);
        if (alertDialogF == null) {
            return;
        }
        g(activity, alertDialogF, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
