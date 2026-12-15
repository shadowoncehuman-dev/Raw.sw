package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import expo.modules.video.VideoView;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class y94 implements Comparator {
    public final /* synthetic */ int x;
    public static final y94 y = new y94(0);
    public static final /* synthetic */ y94 z = new y94(1);
    public static final /* synthetic */ y94 A = new y94(27);

    public /* synthetic */ y94(int i) {
        this.x = i;
    }

    public static int a(f51 f51Var) {
        if (f51Var == null) {
            ye1.a(36);
            throw null;
        }
        if (ye1.m(f51Var, wh0.A)) {
            return 8;
        }
        if (f51Var instanceof as0) {
            return 7;
        }
        if (f51Var instanceof rd5) {
            return ((rd5) f51Var).U() == null ? 6 : 5;
        }
        if (f51Var instanceof tk2) {
            return ((tk2) f51Var).U() == null ? 4 : 3;
        }
        if (f51Var instanceof if4) {
            return 2;
        }
        return f51Var instanceof bg1 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numValueOf;
        switch (this.x) {
            case 0:
                f51 f51Var = (f51) obj;
                f51 f51Var2 = (f51) obj2;
                int iA = a(f51Var2) - a(f51Var);
                if (iA != 0) {
                    numValueOf = Integer.valueOf(iA);
                } else {
                    wh0 wh0Var = wh0.A;
                    if (ye1.m(f51Var, wh0Var) && ye1.m(f51Var2, wh0Var)) {
                        numValueOf = 0;
                    } else {
                        int iCompareTo = f51Var.getName().x.compareTo(f51Var2.getName().x);
                        numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
                    }
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            case 1:
                return ((Scope) obj).y.compareTo(((Scope) obj2).y);
            case 2:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin = Math.min(str.length(), str2.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str.charAt(i);
                    char cCharAt2 = str2.charAt(i);
                    if (cCharAt != cCharAt2) {
                        if (t73.g(cCharAt, cCharAt2) >= 0) {
                            return 1;
                        }
                        return -1;
                    }
                }
                int length = str.length();
                int length2 = str2.length();
                if (length == length2) {
                    return 0;
                }
                if (length >= length2) {
                    return 1;
                }
                return -1;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                return a51.c(af1.g((if4) obj).a.a, af1.g((if4) obj2).a.a);
            case 4:
                WeakHashMap weakHashMap = nw7.a;
                float z2 = ((View) obj).getZ();
                float z3 = ((View) obj2).getZ();
                if (z2 > z3) {
                    return -1;
                }
                return z2 < z3 ? 1 : 0;
            case 5:
                long jA = ((c81) obj).a();
                long jA2 = ((c81) obj2).a();
                if (jA < jA2) {
                    return -1;
                }
                return jA2 == jA ? 0 : 1;
            case 6:
                Map map = rf4.a;
                Class<?> cls = ((nz4) obj2).getClass();
                jz5 jz5Var = iz5.a;
                return a51.c(Integer.valueOf(rf4.a(jz5Var.b(cls).e())), Integer.valueOf(rf4.a(jz5Var.b(((nz4) obj).getClass()).e())));
            case 7:
                ll2 ll2Var = (ll2) obj;
                ll2 ll2Var2 = (ll2) obj2;
                RecyclerView recyclerView = ll2Var.d;
                if ((recyclerView == null) == (ll2Var2.d == null)) {
                    boolean z4 = ll2Var.a;
                    if (z4 == ll2Var2.a) {
                        int i2 = ll2Var2.b - ll2Var.b;
                        if (i2 != 0) {
                            return i2;
                        }
                        int i3 = ll2Var.c - ll2Var2.c;
                        if (i3 != 0) {
                            return i3;
                        }
                        return 0;
                    }
                    if (!z4) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 8:
                return a51.c(((Method) obj).getName(), ((Method) obj2).getName());
            case 9:
                return a51.c(((hj3) obj).getName(), ((hj3) obj2).getName());
            case 10:
                wz5 wz5Var = hi3.x;
                Integer numB = cf1.b((bf1) obj, (bf1) obj2);
                if (numB != null) {
                    return numB.intValue();
                }
                return 0;
            case 11:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 12:
                return a51.c((Long) ((Pair) obj).x, (Long) ((Pair) obj2).x);
            case 13:
                return a51.c(((File) obj).getName(), ((File) obj2).getName());
            case 14:
                return a51.c(Float.valueOf(tn2.I((VideoView) obj)), Float.valueOf(tn2.I((VideoView) obj2)));
            case 15:
                return ((ts6) obj).y - ((ts6) obj2).y;
            case 16:
                return a51.c(((rn7) obj2).b, ((rn7) obj).b);
            case 17:
                return a51.c(((rn7) obj2).b, ((rn7) obj).b);
            case 18:
                return a51.c((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 19:
                return a51.c((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 20:
                return a51.c((Integer) ((Pair) obj).x, (Integer) ((Pair) obj2).x);
            case 21:
                return a51.c((Integer) ((Pair) obj).x, (Integer) ((Pair) obj2).x);
            case 22:
                return a51.c(((b67) obj).a, ((b67) obj2).a);
            case 23:
                return a51.c(((d67) obj).a, ((d67) obj2).a);
            case 24:
                Map map2 = rf4.a;
                Class<?> cls2 = ((nz4) obj2).getClass();
                jz5 jz5Var2 = iz5.a;
                return a51.c(Integer.valueOf(rf4.a(jz5Var2.b(cls2).e())), Integer.valueOf(rf4.a(jz5Var2.b(((nz4) obj).getClass()).e())));
            case 25:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 26:
                return ((Scope) obj).y.compareTo(((Scope) obj2).y);
            default:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    }
}
