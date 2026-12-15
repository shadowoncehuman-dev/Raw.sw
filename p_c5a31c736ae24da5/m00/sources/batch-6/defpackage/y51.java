package defpackage;

import android.graphics.Bitmap;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class y51 extends ad1 {
    public final ky c;
    public final String d;
    public final xb5 e;
    public final hz2 f;
    public boolean g;
    public final dc3 h;
    public int i;
    public final /* synthetic */ z51 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y51(z51 z51Var, ax axVar, ky kyVar, int i) {
        super(axVar);
        axVar.getClass();
        this.j = z51Var;
        this.c = kyVar;
        this.d = "ProgressiveDecoder";
        this.e = kyVar.c;
        hz2 hz2Var = kyVar.a.g;
        hz2Var.getClass();
        this.f = hz2Var;
        this.h = new dc3(z51Var.b, new w51(this, i, z51Var));
        kyVar.a(new x51(0, this));
    }

    public final void b() {
        m(true);
        ((ad1) this).b.a();
    }

    public final void d(Throwable th) {
        m(true);
        ((ad1) this).b.c(th);
    }

    public final void f(int i, Object obj) {
        or1 or1Var = (or1) obj;
        ej2.z();
        boolean z = (i & 1) == 1;
        ky kyVar = this.c;
        if (z) {
            ax axVar = ((ad1) this).b;
            if (or1Var == null) {
                Object obj2 = kyVar.f.get("cached_value_found");
                v13 v13Var = kyVar.l;
                boolean zD = t73.d(obj2, Boolean.TRUE);
                if (kyVar.e != c23.y && !zD) {
                    v13Var.t.getClass();
                }
                pv1 pv1Var = new pv1("Encoded image is null.");
                v13Var.t.getClass();
                m(true);
                axVar.c(pv1Var);
                return;
            }
            if (!or1Var.J()) {
                pv1 pv1Var2 = new pv1("Encoded image is not valid.");
                m(true);
                axVar.c(pv1Var2);
                return;
            }
        }
        if (o(or1Var, i)) {
            boolean z2 = (i & 4) == 4;
            if (z || z2 || kyVar.f()) {
                this.h.c();
            }
        }
    }

    public final void h(float f) {
        super.h(f * 0.99f);
    }

    public final j33 j(bk0 bk0Var, long j, q33 q33Var, boolean z, String str, String str2, String str3, String str4) {
        HashMap map;
        Object obj;
        if (!this.e.f(this.c, "DecodeProducer")) {
            return null;
        }
        String strValueOf = String.valueOf(j);
        String strValueOf2 = String.valueOf(q33Var.b);
        String strValueOf3 = String.valueOf(z);
        String string = (bk0Var == null || (map = ((zw) bk0Var).x) == null || (obj = map.get("non_fatal_decode_error")) == null) ? null : obj.toString();
        if (!(bk0Var instanceof t71)) {
            String str5 = string;
            HashMap map2 = new HashMap(7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            if (str5 != null) {
                map2.put("non_fatal_decode_error", str5);
            }
            return new j33(map2);
        }
        Bitmap bitmap = ((t71) bk0Var).B;
        if (bitmap == null) {
            a66.m("Required value was null.");
            return null;
        }
        String str6 = string;
        String str7 = bitmap.getWidth() + "x" + bitmap.getHeight();
        HashMap map3 = new HashMap(8);
        map3.put("bitmapSize", str7);
        map3.put("queueTime", strValueOf);
        map3.put("hasGoodQuality", strValueOf2);
        map3.put("isFinal", strValueOf3);
        map3.put("encodedImageSize", str2);
        map3.put("imageFormat", str);
        map3.put("requestedImageSize", str3);
        map3.put("sampleSize", str4);
        int byteCount = bitmap.getByteCount();
        StringBuilder sb = new StringBuilder();
        sb.append(byteCount);
        map3.put("byteCount", sb.toString());
        if (str6 != null) {
            map3.put("non_fatal_decode_error", str6);
        }
        return new j33(map3);
    }

    public abstract int k(or1 or1Var);

    public abstract q33 l();

    public final void m(boolean z) {
        or1 or1Var;
        synchronized (this) {
            if (z) {
                if (!this.g) {
                    ((ad1) this).b.g(1.0f);
                    this.g = true;
                    dc3 dc3Var = this.h;
                    synchronized (dc3Var) {
                        or1Var = dc3Var.e;
                        dc3Var.e = null;
                        dc3Var.f = 0;
                    }
                    or1.i(or1Var);
                }
            }
        }
    }

    public final void n(or1 or1Var, bk0 bk0Var, int i) {
        ky kyVar = this.c;
        or1Var.m0();
        kyVar.h(Integer.valueOf(or1Var.B), "encoded_width");
        ky kyVar2 = this.c;
        or1Var.m0();
        kyVar2.h(Integer.valueOf(or1Var.C), "encoded_height");
        this.c.h(Integer.valueOf(or1Var.B()), "encoded_size");
        ky kyVar3 = this.c;
        or1Var.m0();
        kyVar3.h(or1Var.G, "image_color_space");
        if (bk0Var instanceof t71) {
            Bitmap bitmap = ((t71) bk0Var).B;
            this.c.h(String.valueOf(bitmap != null ? bitmap.getConfig() : null), "bitmap_config");
        }
        this.c.h(Integer.valueOf(i), "last_scan_num");
        if (bk0Var != null) {
            ((zw) bk0Var).e(this.c.f);
        }
    }

    public abstract boolean o(or1 or1Var, int i);
}
