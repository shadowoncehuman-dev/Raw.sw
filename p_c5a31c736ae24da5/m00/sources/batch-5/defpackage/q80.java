package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import java.util.ArrayList;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class q80 implements ka0, kk2, Provider, mt3 {
    public final /* synthetic */ int x;

    public /* synthetic */ q80(int i) {
        this.x = i;
    }

    public static /* synthetic */ void b() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void c(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new wd3(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void e(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void f(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void g(StringBuilder sb, Object obj, Throwable th) {
        sb.append(obj);
        throw new te3(sb.toString(), th);
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new AssertionError(str + obj);
    }

    public String a(f31 f31Var) {
        String str = f31Var.h;
        return str != null ? str : f31Var.a.toString();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x013e */
    /* JADX WARN: Code duplicated, block: B:72:0x0188 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public Object apply(Object obj) {
        ?? r6;
        Bitmap bitmapDecodeByteArray;
        float f;
        int i;
        float f2;
        int i2;
        int i3;
        switch (this.x) {
            case 7:
                Bundle bundle = (Bundle) obj;
                ?? charSequence = bundle.getCharSequence(ly0.s);
                boolean z = true;
                if (charSequence != 0) {
                    ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(ly0.t);
                    if (parcelableArrayList != null) {
                        charSequence = SpannableString.valueOf(charSequence);
                        for (Bundle bundle2 : parcelableArrayList) {
                            int i4 = bundle2.getInt(hz0.a);
                            int i5 = bundle2.getInt(hz0.b);
                            int i6 = bundle2.getInt(hz0.c);
                            int i7 = bundle2.getInt(hz0.d, -1);
                            Bundle bundle3 = bundle2.getBundle(hz0.e);
                            if (i7 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(m76.c);
                                string.getClass();
                                charSequence.setSpan(new m76(string, bundle3.getInt(m76.d)), i4, i5, i6);
                            } else if (i7 == 2) {
                                bundle3.getClass();
                                charSequence.setSpan(new z87(bundle3.getInt(z87.d), bundle3.getInt(z87.e), bundle3.getInt(z87.f)), i4, i5, i6);
                            } else if (i7 == 3) {
                                charSequence.setSpan(new tt2(), i4, i5, i6);
                            } else if (i7 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(d08.b);
                                string2.getClass();
                                charSequence.setSpan(new d08(string2), i4, i5, i6);
                            }
                        }
                    }
                } else {
                    charSequence = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(ly0.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(ly0.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap = (Bitmap) bundle.getParcelable(ly0.w);
                if (bitmap != null) {
                    r6 = 0;
                    bitmapDecodeByteArray = bitmap;
                } else {
                    byte[] byteArray = bundle.getByteArray(ly0.x);
                    if (byteArray != null) {
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        r6 = 0;
                    } else {
                        r6 = charSequence;
                        bitmapDecodeByteArray = null;
                    }
                }
                String str = ly0.y;
                if (bundle.containsKey(str)) {
                    String str2 = ly0.z;
                    if (bundle.containsKey(str2)) {
                        f = bundle.getFloat(str);
                        i = bundle.getInt(str2);
                    } else {
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                    }
                } else {
                    f = -3.4028235E38f;
                    i = Integer.MIN_VALUE;
                }
                String str3 = ly0.A;
                int i8 = bundle.containsKey(str3) ? bundle.getInt(str3) : Integer.MIN_VALUE;
                String str4 = ly0.B;
                float f3 = bundle.containsKey(str4) ? bundle.getFloat(str4) : -3.4028235E38f;
                String str5 = ly0.C;
                int i9 = bundle.containsKey(str5) ? bundle.getInt(str5) : Integer.MIN_VALUE;
                String str6 = ly0.E;
                if (bundle.containsKey(str6)) {
                    String str7 = ly0.D;
                    if (bundle.containsKey(str7)) {
                        float f4 = bundle.getFloat(str6);
                        i2 = bundle.getInt(str7);
                        f2 = f4;
                    } else {
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                    }
                } else {
                    f2 = -3.4028235E38f;
                    i2 = Integer.MIN_VALUE;
                }
                String str8 = ly0.F;
                float f5 = bundle.containsKey(str8) ? bundle.getFloat(str8) : -3.4028235E38f;
                String str9 = ly0.G;
                float f6 = bundle.containsKey(str9) ? bundle.getFloat(str9) : -3.4028235E38f;
                String str10 = ly0.H;
                if (bundle.containsKey(str10)) {
                    i3 = bundle.getInt(str10);
                } else {
                    i3 = -16777216;
                    z = false;
                }
                int i10 = i3;
                boolean z2 = !bundle.getBoolean(ly0.I, false) ? false : z;
                String str11 = ly0.J;
                int i11 = bundle.containsKey(str11) ? bundle.getInt(str11) : Integer.MIN_VALUE;
                String str12 = ly0.K;
                float f7 = bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                String str13 = ly0.L;
                return new ly0(r6, alignment2, alignment4, bitmapDecodeByteArray, f, i, i8, f3, i9, i2, f2, f5, f6, z2, i10, i11, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
            case 8:
                return Integer.valueOf(((ly0) obj).r);
            case 9:
                long j = ((oy0) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            default:
                return e33.o(Integer.valueOf(((sg0) obj).x));
        }
    }

    public Object get() {
        return new DebuggingOverlayManager();
    }

    public void invoke(Object obj) {
        z9 z9Var = (z9) obj;
        switch (this.x) {
            case 13:
                z9Var.getClass();
                break;
            case 14:
                z9Var.getClass();
                break;
            case 15:
                z9Var.getClass();
                break;
            case 16:
                z9Var.getClass();
                break;
            case 17:
                z9Var.getClass();
                break;
            case 18:
                z9Var.getClass();
                break;
            case 19:
                z9Var.getClass();
                break;
            case 20:
                z9Var.getClass();
                break;
            case 21:
                z9Var.getClass();
                break;
            case 22:
                z9Var.getClass();
                break;
            case 23:
                z9Var.getClass();
                break;
            case 24:
                z9Var.getClass();
                break;
            case 25:
                z9Var.getClass();
                break;
            case 26:
                z9Var.getClass();
                break;
            case 27:
                z9Var.getClass();
                break;
            case 28:
                z9Var.getClass();
                break;
            default:
                z9Var.getClass();
                break;
        }
    }
}
