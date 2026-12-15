package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a81 implements w21 {
    public u32 A;
    public pl B;
    public js0 C;
    public w21 D;
    public nk7 E;
    public s21 F;
    public zl5 G;
    public w21 H;
    public final Context x;
    public final ArrayList y;
    public final w21 z;

    public a81(Context context, w21 w21Var) {
        this.x = context.getApplicationContext();
        w21Var.getClass();
        this.z = w21Var;
        this.y = new ArrayList();
    }

    public static void c(w21 w21Var, h71 h71Var) {
        if (w21Var != null) {
            w21Var.w(h71Var);
        }
    }

    public final void a(w21 w21Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.y;
            if (i >= arrayList.size()) {
                return;
            }
            w21Var.w((h71) arrayList.get(i));
            i++;
        }
    }

    @Override // defpackage.w21
    public final Uri b() {
        w21 w21Var = this.H;
        if (w21Var == null) {
            return null;
        }
        return w21Var.b();
    }

    @Override // defpackage.w21
    public final void close() {
        w21 w21Var = this.H;
        if (w21Var != null) {
            try {
                w21Var.close();
            } finally {
                this.H = null;
            }
        }
    }

    @Override // defpackage.w21
    public final long e(f31 f31Var) {
        t78.s(this.H == null);
        Uri uri = f31Var.a;
        String scheme = uri.getScheme();
        String str = sq7.a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.x;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.A == null) {
                    u32 u32Var = new u32(false);
                    this.A = u32Var;
                    a(u32Var);
                }
                this.H = this.A;
            } else {
                if (this.B == null) {
                    pl plVar = new pl(context);
                    this.B = plVar;
                    a(plVar);
                }
                this.H = this.B;
            }
        } else if ("asset".equals(scheme)) {
            if (this.B == null) {
                pl plVar2 = new pl(context);
                this.B = plVar2;
                a(plVar2);
            }
            this.H = this.B;
        } else if ("content".equals(scheme)) {
            if (this.C == null) {
                js0 js0Var = new js0(context);
                this.C = js0Var;
                a(js0Var);
            }
            this.H = this.C;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            w21 w21Var = this.z;
            if (zEquals) {
                if (this.D == null) {
                    try {
                        w21 w21Var2 = (w21) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.D = w21Var2;
                        a(w21Var2);
                    } catch (ClassNotFoundException unused) {
                        q40.I("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        a66.h("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    if (this.D == null) {
                        this.D = w21Var;
                    }
                }
                this.H = this.D;
            } else if ("udp".equals(scheme)) {
                if (this.E == null) {
                    nk7 nk7Var = new nk7();
                    this.E = nk7Var;
                    a(nk7Var);
                }
                this.H = this.E;
            } else if ("data".equals(scheme)) {
                if (this.F == null) {
                    s21 s21Var = new s21(false);
                    this.F = s21Var;
                    a(s21Var);
                }
                this.H = this.F;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.G == null) {
                    zl5 zl5Var = new zl5(context);
                    this.G = zl5Var;
                    a(zl5Var);
                }
                this.H = this.G;
            } else {
                this.H = w21Var;
            }
        }
        return this.H.e(f31Var);
    }

    @Override // defpackage.w21
    public final Map q() {
        w21 w21Var = this.H;
        return w21Var == null ? Collections.EMPTY_MAP : w21Var.q();
    }

    @Override // defpackage.o21
    public final int read(byte[] bArr, int i, int i2) {
        w21 w21Var = this.H;
        w21Var.getClass();
        return w21Var.read(bArr, i, i2);
    }

    @Override // defpackage.w21
    public final void w(h71 h71Var) {
        h71Var.getClass();
        this.z.w(h71Var);
        this.y.add(h71Var);
        c(this.A, h71Var);
        c(this.B, h71Var);
        c(this.C, h71Var);
        c(this.D, h71Var);
        c(this.E, h71Var);
        c(this.F, h71Var);
        c(this.G, h71Var);
    }
}
