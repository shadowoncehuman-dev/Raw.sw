package io.sentry;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import androidx.core.app.FrameMetricsAggregator;
import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.kolibri.binary.StringScratchKt;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a2 implements c2, io.sentry.util.f, d4, io.sentry.transport.f, h4 {
    public final /* synthetic */ int x;

    public /* synthetic */ a2(int i) {
        this.x = i;
    }

    public static /* synthetic */ void f() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void g(Object obj, Object obj2, Object obj3, String str) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new NumberFormatException(str + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void j(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void m(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    @Override // io.sentry.c2
    public Object a() {
        return null;
    }

    @Override // io.sentry.util.f
    public Object c() {
        switch (this.x) {
            case BinaryTag.FLOAT /* 4 */:
                return r6.empty();
            case BinaryTag.DOUBLE /* 5 */:
                return r6.empty();
            case BinaryTag.LIST /* 6 */:
            case BinaryTag.MAP /* 7 */:
            case BinaryTag.BYTE_ARRAY /* 9 */:
            default:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (io.sentry.clientreport.d dVar : io.sentry.clientreport.d.values()) {
                    for (p pVar : p.values()) {
                        concurrentHashMap.put(new io.sentry.clientreport.c(dVar.getReason(), pVar.getCategory()), new AtomicLong(0L));
                    }
                }
                return Collections.unmodifiableMap(concurrentHashMap);
            case 8:
                return new u4();
            case BinaryTag.EXTERNAL_SCHEMA /* 10 */:
                return new FrameMetricsAggregator();
        }
    }

    @Override // io.sentry.transport.f
    public long d() {
        return SystemClock.uptimeMillis();
    }

    public Object e(Context context) {
        String string = null;
        switch (this.x) {
            case 12:
                try {
                    return o5.z(context.getPackageManager(), context.getPackageName(), o5.f());
                } catch (Throwable unused) {
                    return null;
                }
            case 13:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                } catch (Throwable unused2) {
                    return null;
                }
            case 14:
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i = applicationInfo.labelRes;
                    if (i == 0) {
                        CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                        string = charSequence != null ? charSequence.toString() : context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                    } else {
                        string = context.getString(i);
                    }
                    break;
                } catch (Throwable unused3) {
                }
                return string;
            case 15:
                try {
                    return o5.c(context.getPackageManager(), context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L));
                } catch (Throwable unused4) {
                    return null;
                }
            default:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), StringScratchKt.STRING_SCRATCH_MIN_CAPACITY);
                } catch (Throwable unused5) {
                    return null;
                }
        }
    }

    @Override // io.sentry.h4
    public void l(e1 e1Var) {
        switch (this.x) {
            case 21:
                e1Var.getClass();
                e1Var.k(io.sentry.protocol.w.y);
                break;
            case 22:
            default:
                e1Var.N(new z6(18, e1Var));
                break;
            case 23:
                e1Var.H();
                break;
        }
    }

    @Override // io.sentry.d4
    public void b(d7 d7Var) {
    }
}
