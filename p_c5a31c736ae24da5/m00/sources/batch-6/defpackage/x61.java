package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.react.modules.debug.DevSettingsModule;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class x61 implements mt3, kk2, yn0, og1, zm1, nt3, qt0, bz0 {
    public final /* synthetic */ int x;

    public /* synthetic */ x61(wx1 wx1Var) {
        this.x = 24;
    }

    public static void c(int i) {
        throw new zl7(pa3.g(i, "An unknown field for index "));
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void g(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public Object apply(Object obj) {
        switch (this.x) {
            case 10:
                nd7 nd7Var = (nd7) obj;
                nd7Var.getClass();
                Bundle bundle = new Bundle();
                String str = nd7.e;
                g06 g06Var = nd7Var.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(g06Var.A);
                c33 c33VarM = g06Var.m(0);
                while (c33VarM.hasNext()) {
                    arrayList.add(((md7) c33VarM.next()).c());
                }
                bundle.putParcelableArrayList(str, arrayList);
                return bundle;
            default:
                return new y61((j57) obj);
        }
    }

    public Constructor b() {
        switch (this.x) {
            case 7:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(a12.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(a12.class).getConstructor(null);
        }
    }

    public Object d(sa6 sa6Var) {
        switch (this.x) {
            case 11:
                Set setB = sa6Var.b(nh5.a(cu.class));
                no2 no2Var = no2.y;
                if (no2Var == null) {
                    synchronized (no2.class) {
                        try {
                            no2Var = no2.y;
                            if (no2Var == null) {
                                no2Var = new no2(0);
                                no2.y = no2Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return new hc1(setB, no2Var);
            case 18:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 19:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 20:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                ro3 ro3Var = ExecutorsRegistrar.a;
                return ok7.x;
        }
    }

    public Object f(p77 p77Var) {
        int i;
        switch (this.x) {
            case 27:
                i = 403;
                break;
            default:
                i = -1;
                break;
        }
        return Integer.valueOf(i);
    }

    public void i(Object obj, ua2 ua2Var) {
        ((o55) obj).f(new n55(ua2Var));
    }

    public void invoke(Object obj) {
        switch (this.x) {
            case 0:
                ((z9) obj).getClass();
                break;
            case 1:
                ((z9) obj).getClass();
                break;
            case 2:
                ((z9) obj).getClass();
                break;
            case 3:
                ((z9) obj).getClass();
                break;
            case 4:
                ((z9) obj).getClass();
                break;
            case 5:
                ((z9) obj).getClass();
                break;
            case 6:
                ((z9) obj).getClass();
                break;
            case 23:
                ((o55) obj).c(new fx1(2, new hy1("Player release timed out."), 1003));
                break;
            default:
                ((o55) obj).G();
                break;
        }
    }

    public /* synthetic */ x61(int i) {
        this.x = i;
    }

    public /* synthetic */ x61(DevSettingsModule devSettingsModule, String str) {
        this.x = 12;
    }

    public void a() {
    }
}
