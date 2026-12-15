package defpackage;

import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class kl4 implements qt7, xc8 {
    public final /* synthetic */ int x;
    public static final /* synthetic */ kl4 y = new kl4(12);
    public static final /* synthetic */ kl4 z = new kl4(13);
    public static final /* synthetic */ kl4 A = new kl4(14);
    public static final /* synthetic */ kl4 B = new kl4(15);
    public static final /* synthetic */ kl4 C = new kl4(16);
    public static final /* synthetic */ kl4 D = new kl4(17);
    public static final /* synthetic */ kl4 E = new kl4(18);
    public static final /* synthetic */ kl4 F = new kl4(19);
    public static final /* synthetic */ kl4 G = new kl4(20);
    public static final /* synthetic */ kl4 H = new kl4(21);
    public static final /* synthetic */ kl4 I = new kl4(22);
    public static final /* synthetic */ kl4 J = new kl4(23);

    public kl4(iw3 iw3Var) {
        this.x = 5;
        String str = iw3.d;
        new ConcurrentHashMap(3, 1.0f, 2);
    }

    public static uy4 e(String str, uy4 uy4Var) {
        String lowerCase;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != -1217487446) {
                if (iHashCode != -907680051) {
                    if (iHashCode == 466743410 && lowerCase.equals("visible")) {
                        return uy4.y;
                    }
                } else if (lowerCase.equals("scroll")) {
                    return uy4.A;
                }
            } else if (lowerCase.equals("hidden")) {
                return uy4.z;
            }
        }
        return uy4Var;
    }

    public static /* synthetic */ uy4 g(kl4 kl4Var, String str) {
        kl4Var.getClass();
        return e(str, uy4.y);
    }

    public Object a() {
        switch (this.x) {
            case 12:
                return new Boolean(((Boolean) jp8.b.b()).booleanValue());
            case 13:
                List list = xf8.a;
                Boolean bool = (Boolean) zo8.a.b();
                bool.getClass();
                return bool;
            case 14:
                List list2 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.T.b();
                l.getClass();
                return l;
            case 15:
                List list3 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.Q.b();
                l2.getClass();
                return l2;
            case 16:
                List list4 = xf8.a;
                ap8.y.a();
                Long l3 = (Long) dp8.V.b();
                l3.getClass();
                return l3;
            case 17:
                List list5 = xf8.a;
                ap8.y.a();
                Long l4 = (Long) dp8.G.b();
                l4.getClass();
                return l4;
            case 18:
                List list6 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.u.b()).longValue());
            case 19:
                List list7 = xf8.a;
                ap8.y.a();
                return (String) dp8.a0.b();
            case 20:
                List list8 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.w.b()).longValue());
            case 21:
                List list9 = xf8.a;
                Boolean bool2 = (Boolean) gr8.a.b();
                bool2.getClass();
                return bool2;
            case 22:
                List list10 = xf8.a;
                mq8.y.get();
                Boolean bool3 = (Boolean) nq8.a.b();
                bool3.getClass();
                return bool3;
            default:
                List list11 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.n0.b()).longValue());
        }
    }

    public float b(float f) {
        return 1.0f;
    }

    public String c(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    @Override // defpackage.qt7
    public void d(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(new pt7((ByteBuffer) obj));
    }

    @Override // defpackage.qt7
    public void f(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(new pt7((ByteBuffer) obj));
    }

    public Object h(Method method, Class cls, Object obj, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean i(Method method) {
        return false;
    }

    public String toString() {
        switch (this.x) {
            case 11:
                return "NULL_VALUE";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ kl4(int i) {
        this.x = i;
    }
}
