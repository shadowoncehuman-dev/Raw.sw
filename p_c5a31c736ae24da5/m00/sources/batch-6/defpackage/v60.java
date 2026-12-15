package defpackage;

import android.app.Activity;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class v60 implements zt0, s8, ud1, yn0, x93, q48, tr1, jw5, ou4, ev0, t27, n12, n42 {
    public final /* synthetic */ int x;
    public static final v60 y = new v60(0);
    public static final v60 z = new v60(1);
    public static final v60 A = new v60(2);
    public static final v60 B = new v60(3);
    public static final v60 C = new v60(4);
    public static final v60 D = new v60(5);
    public static final v60 E = new v60(6);
    public static final v60 F = new v60(7);
    public static final v60 G = new v60(8);
    public static final v60 H = new v60(9);
    public static final v60 I = new v60(10);
    public static final v60 J = new v60(11);
    public static final v60 K = new v60(12);
    public static final v60 L = new v60(13);

    public /* synthetic */ v60(int i) {
        this.x = i;
    }

    public static gz2 q(u21 u21Var) {
        Object next;
        u21Var.getClass();
        ts1 ts1Var = gz2.D;
        ts1Var.getClass();
        a3 a3Var = new a3(0, ts1Var);
        do {
            if (!a3Var.hasNext()) {
                next = null;
                break;
            }
            next = a3Var.next();
        } while (!zk.R(u21Var, ((gz2) next).x));
        gz2 gz2Var = (gz2) next;
        return gz2Var == null ? gz2.z : gz2Var;
    }

    public static s76 r(la3 la3Var) {
        la3Var.getClass();
        return new s76((qy5) la3Var);
    }

    public void E(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    public Object S(Object obj) {
        switch (this.x) {
            case 5:
                Uri uri = (Uri) obj;
                if (uri == null) {
                    return null;
                }
                String string = uri.toString();
                string.getClass();
                return string;
            case 6:
                Enum r2 = (Enum) obj;
                if (r2 != null) {
                    return un2.W(r2);
                }
                return null;
            default:
                return obj;
        }
    }

    @Override // defpackage.ud1
    public float a(Activity activity) {
        return activity.getResources().getDisplayMetrics().density;
    }

    public Class b() {
        return InputStream.class;
    }

    public m48 c(Activity activity, ud1 ud1Var) {
        ud1Var.getClass();
        t40.b.getClass();
        return new m48(new r40(s40.a().d(activity)), ud1Var.a(activity));
    }

    public Object d(sa6 sa6Var) {
        Object objN = sa6Var.n(new nh5(rv.class, Executor.class));
        objN.getClass();
        return to.h((Executor) objN);
    }

    public boolean e(ue2 ue2Var) {
        String str = ue2Var.n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    public Collection f(if4 if4Var) {
        return dr1.x;
    }

    public Collection g(if4 if4Var) {
        if4Var.getClass();
        return dr1.x;
    }

    public Object get() {
        return new h30(1, Executors.newSingleThreadExecutor());
    }

    public i56 getReturnType() {
        switch (this.x) {
            case 5:
                return i56.B;
            case 6:
                return i56.y;
            default:
                return i56.y;
        }
    }

    public Collection h(if4 if4Var) {
        return dr1.x;
    }

    public Object i(Object obj) {
        switch (this.x) {
            case 0:
                return obj.toString();
            default:
                return (k26) obj;
        }
    }

    public boolean j(UnsatisfiedLinkError unsatisfiedLinkError, ks6[] ks6VarArr) {
        if (!(unsatisfiedLinkError instanceof js6)) {
            return false;
        }
        Log.e("SoLoader", "Checking /data/data missing libraries.");
        boolean z2 = false;
        for (ks6 ks6Var : ks6VarArr) {
            if ((ks6Var instanceof km7) && !(ks6Var instanceof hw)) {
                km7 km7Var = (km7) ks6Var;
                try {
                    for (jm7 jm7Var : km7Var.f()) {
                        File file = new File(((fi1) km7Var).a, jm7Var.x);
                        if (!file.exists()) {
                            file = null;
                        }
                        if (file == null) {
                            Log.e("SoLoader", "Missing " + jm7Var.x + " from " + km7Var.b() + ", will force prepare.");
                            km7Var.d(2);
                            z2 = true;
                            break;
                        }
                    }
                } catch (Exception e) {
                    Log.e("SoLoader", "Encountered an exception while recovering from /data/data failure ", e);
                    return false;
                }
            }
        }
        if (z2) {
            Log.e("SoLoader", "Successfully recovered from /data/data disk failure.");
            return true;
        }
        Log.e("SoLoader", "No libraries missing from unpacking so paths while recovering /data/data failure");
        return false;
    }

    public v27 k(ue2 ue2Var) {
        String str = ue2Var.n;
        List list = ue2Var.q;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new bo0(list);
                case "application/pgs":
                    return new fk6(16);
                case "application/x-mp4-vtt":
                    return new bh4();
                case "text/vtt":
                    return new hv7(1);
                case "application/x-quicktime-tx3g":
                    return new pg7(list);
                case "text/x-ssa":
                    return new dw6(list);
                case "application/vobsub":
                    return new r57(list);
                case "application/x-subrip":
                    return new h27();
                case "application/ttml+xml":
                    return new mg7();
            }
        }
        p70.s(dr0.i("Unsupported MIME type: ", str));
        return null;
    }

    public Object l(File file) {
        return new FileInputStream(file);
    }

    public boolean m(Object obj, File file, hy4 hy4Var) {
        try {
            k80.d((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e);
            return false;
        }
    }

    public Collection n(vi4 vi4Var, if4 if4Var) {
        vi4Var.getClass();
        if4Var.getClass();
        return dr1.x;
    }

    public int o(ue2 ue2Var) {
        String str = ue2Var.n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        p70.s(dr0.i("Unsupported MIME type: ", str));
        return 0;
    }

    public Object t0() {
        return new LinkedHashSet();
    }
}
