package defpackage;

import android.graphics.Bitmap;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ta4 implements e46, tv4, qt7, ev0, xc8 {
    public static ta4 y;
    public final /* synthetic */ int x;
    public static final /* synthetic */ ta4 z = new ta4(13);
    public static final /* synthetic */ ta4 A = new ta4(14);
    public static final /* synthetic */ ta4 B = new ta4(15);
    public static final /* synthetic */ ta4 C = new ta4(16);
    public static final /* synthetic */ ta4 D = new ta4(17);
    public static final /* synthetic */ ta4 E = new ta4(18);
    public static final /* synthetic */ ta4 F = new ta4(19);
    public static final /* synthetic */ ta4 G = new ta4(20);
    public static final /* synthetic */ ta4 H = new ta4(21);
    public static final /* synthetic */ ta4 I = new ta4(22);
    public static final /* synthetic */ ta4 J = new ta4(23);
    public static final /* synthetic */ ta4 K = new ta4(24);

    public /* synthetic */ ta4(int i) {
        this.x = i;
    }

    public static final String h(Uri uri) {
        String string = uri.toString();
        string.getClass();
        return string.length() > 30 ? string.substring(0, 30).concat("...") : string;
    }

    public static ei7 i(ai7 ai7Var, ib3 ib3Var, dz6 dz6Var, vn3 vn3Var) {
        ib3Var.getClass();
        dz6Var.getClass();
        if (!ib3Var.c) {
            ib3Var = ib3.a(ib3Var, jb3.x, false, null, null, 61);
        }
        int iOrdinal = ib3Var.b.ordinal();
        fs7 fs7Var = fs7.z;
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new xy6(vn3Var, fs7Var);
            }
            c82.b();
            return null;
        }
        if (!ai7Var.C().y) {
            return new xy6(af1.e(ai7Var).o(), fs7Var);
        }
        List parameters = vn3Var.L().getParameters();
        parameters.getClass();
        return !parameters.isEmpty() ? new xy6(vn3Var, fs7.B) : oi7.l(ai7Var, ib3Var);
    }

    public static final ym8 k(Object obj, Object obj2) {
        ym8 ym8VarA = (ym8) obj;
        ym8 ym8Var = (ym8) obj2;
        if (!ym8Var.isEmpty()) {
            if (!ym8VarA.x) {
                ym8VarA = ym8VarA.a();
            }
            ym8VarA.c();
            if (!ym8Var.isEmpty()) {
                ym8VarA.putAll(ym8Var);
            }
        }
        return ym8VarA;
    }

    public Object a() {
        switch (this.x) {
            case 13:
                return new Boolean(((Boolean) xp8.a.b()).booleanValue());
            case 14:
                List list = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.o0.b()).longValue());
            case 15:
                List list2 = xf8.a;
                ap8.y.a();
                Long l = (Long) dp8.U.b();
                l.getClass();
                return l;
            case 16:
                List list3 = xf8.a;
                ap8.y.a();
                Long l2 = (Long) dp8.f.b();
                l2.getClass();
                return l2;
            case 17:
                List list4 = xf8.a;
                ap8.y.a();
                Long l3 = (Long) dp8.g0.b();
                l3.getClass();
                return l3;
            case 18:
                List list5 = xf8.a;
                kq8.y.a();
                Boolean bool = (Boolean) lq8.a.b();
                bool.getClass();
                return bool;
            case 19:
                List list6 = xf8.a;
                ap8.y.a();
                return Integer.valueOf((int) ((Long) dp8.d.b()).longValue());
            case 20:
                List list7 = xf8.a;
                ap8.y.a();
                return (String) dp8.D.b();
            case 21:
                List list8 = xf8.a;
                ap8.y.a();
                Boolean bool2 = (Boolean) dp8.c.b();
                bool2.getClass();
                return bool2;
            case 22:
                List list9 = xf8.a;
                return Integer.valueOf((int) ((Long) gp8.a.b()).longValue());
            case 23:
                List list10 = xf8.a;
                mq8.y.b();
                Boolean bool3 = (Boolean) nq8.g.b();
                bool3.getClass();
                return bool3;
            default:
                return new Boolean(((Boolean) fq8.a.b()).booleanValue());
        }
    }

    public long b(b12 b12Var) {
        return -1L;
    }

    public void c(Object obj) {
        ((Bitmap) obj).recycle();
    }

    public void d(MediaExtractor mediaExtractor, Object obj) throws IOException {
        mediaExtractor.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    public zh6 e() {
        return new tu(-9223372036854775807L);
    }

    public void f(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        mediaMetadataRetriever.setDataSource(((ParcelFileDescriptor) obj).getFileDescriptor());
    }

    public hi7 j(eh7 eh7Var, List list) {
        eh7Var.getClass();
        list.getClass();
        List parameters = eh7Var.getParameters();
        parameters.getClass();
        ai7 ai7Var = (ai7) gl0.K0(parameters);
        if (ai7Var == null || !ai7Var.W()) {
            return new n43((ai7[]) parameters.toArray(new ai7[0]), (ei7[]) list.toArray(new ei7[0]), false);
        }
        List parameters2 = eh7Var.getParameters();
        parameters2.getClass();
        ArrayList arrayList = new ArrayList(il0.j0(parameters2, 10));
        Iterator it = parameters2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ai7) it.next()).o());
        }
        return new yy6(1, x14.a0(gl0.h1(arrayList, list)));
    }

    public void g(long j) {
    }
}
