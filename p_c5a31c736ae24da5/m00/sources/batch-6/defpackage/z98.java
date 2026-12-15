package defpackage;

import android.app.KeyguardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.MenuItem;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.testranker.android.R;
import expo.modules.imagemanipulator.FlipType;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class z98 implements wa7, hb4, jv4, q21, ib0, ou4, yp6, ko3, o12, ki1, n23, fj6, e11, zt0 {
    public static final String[] A = {"_data"};
    public static z98 B;
    public static z98 z;
    public final /* synthetic */ int x;
    public Object y;

    public z98(Context context) {
        String strD;
        this.x = 0;
        m07 m07VarA = m07.a(context);
        this.y = m07VarA;
        m07VarA.b();
        String strD2 = m07VarA.d("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strD2) || (strD = m07VarA.d(m07.f("googleSignInOptions", strD2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(strD);
        } catch (JSONException unused) {
        }
    }

    public static c25 n(File file) {
        Object z46Var;
        try {
            yd3 yd3Var = bw0.a;
            String strN = k82.N(file, qf0.a);
            yd3Var.getClass();
            f25 f25Var = (f25) yd3Var.b(f25.Companion.serializer(), strN);
            z46Var = new c25(f25Var.a, f25Var.b, f25Var.c, f25Var.d, f25Var.e, f25Var.f, f25Var.g, file);
        } catch (Throwable th) {
            z46Var = new z46(th);
        }
        if (z46Var instanceof z46) {
            z46Var = null;
        }
        return (c25) z46Var;
    }

    public static void p(StringBuilder sb, char[] cArr, char c) {
        for (int i = 0; i < sb.length(); i++) {
            for (char c2 : cArr) {
                if (sb.charAt(i) == c2) {
                    sb.setCharAt(i, c);
                    break;
                }
            }
        }
    }

    public static int q(ww2 ww2Var) throws t93 {
        int iOrdinal = ww2Var.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                throw new t93("Invalid DateStyle: ".concat(ww2Var.toString()));
            }
        }
        return i;
    }

    public static int r(fx2 fx2Var) throws t93 {
        int iOrdinal = fx2Var.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                throw new t93("Invalid DateStyle: ".concat(fx2Var.toString()));
            }
        }
        return i;
    }

    public static synchronized z98 s(Context context) {
        z98 z98Var;
        Context applicationContext = context.getApplicationContext();
        synchronized (z98.class) {
            z98Var = z;
            if (z98Var == null) {
                z98Var = new z98(applicationContext);
                z = z98Var;
            }
        }
        return z98Var;
        return z98Var;
    }

    public void D(xa0 xa0Var, l46 l46Var) {
        boolean zI = l46Var.a.i();
        bn0 bn0Var = (bn0) this.y;
        if (zI) {
            bn0Var.complete(l46Var.b);
        } else {
            bn0Var.completeExceptionally(new bv2(l46Var));
        }
    }

    public void P(xa0 xa0Var, Throwable th) {
        ((bn0) this.y).completeExceptionally(th);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044 */
    /* JADX WARN: Code duplicated, block: B:24:0x004a */
    /* JADX WARN: Code duplicated, block: B:26:0x004d */
    /* JADX WARN: Code duplicated, block: B:29:0x005a */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 */
    /* JADX WARN: Code duplicated, block: B:37:0x006e */
    /* JADX WARN: Code duplicated, block: B:38:0x0072 */
    /* JADX WARN: Code duplicated, block: B:40:0x0082 */
    /* JADX WARN: Code duplicated, block: B:47:0x009b */
    /* JADX WARN: Code duplicated, block: B:50:0x00a4 */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2 */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9 */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7 */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00b5, please report this as an issue */
    public void T(Object obj) {
        x00 x00Var;
        Context contextQ;
        String str;
        String[] stringArray;
        int length;
        int i;
        int i2;
        i00 i00Var = (i00) obj;
        p00 p00Var = (p00) this.y;
        if (i00Var != null) {
            int i3 = i00Var.a;
            CharSequence charSequenceL = i00Var.b;
            switch (i3) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 6:
                default:
                    i3 = 8;
                    break;
            }
            Context contextQ2 = p00Var.q();
            int i4 = Build.VERSION.SDK_INT;
            int i5 = 0;
            if (i4 < 29 && ((i3 == 7 || i3 == 9) && contextQ2 != null)) {
                KeyguardManager keyguardManagerA = kl3.a(contextQ2);
                if ((keyguardManagerA == null ? false : kl3.b(keyguardManagerA)) && t73.u(p00Var.u0.c())) {
                    p00Var.f0();
                } else if (p00Var.e0()) {
                    if (charSequenceL == null) {
                        charSequenceL = qj8.l(p00Var.q(), i3);
                    }
                    x00Var = p00Var.u0;
                    if (i3 == 5) {
                        i2 = x00Var.j;
                        if (i2 != 0) {
                            p00Var.h0(i3, charSequenceL);
                        } else {
                            p00Var.h0(i3, charSequenceL);
                        }
                        p00Var.b0();
                    } else {
                        if (x00Var.u) {
                            p00Var.g0(i3, charSequenceL);
                        } else {
                            p00Var.j0(charSequenceL);
                            Handler handler = p00Var.t0;
                            j00 j00Var = new j00(p00Var, i3, charSequenceL, 1);
                            contextQ = p00Var.q();
                            if (contextQ != null) {
                                str = Build.MODEL;
                                if (i4 == 28) {
                                    i5 = 2000;
                                } else {
                                    stringArray = contextQ.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                    length = stringArray.length;
                                    i = 0;
                                    while (true) {
                                        if (i < length) {
                                            i5 = 2000;
                                        } else if (str.startsWith(stringArray[i])) {
                                            i++;
                                        }
                                    }
                                }
                            } else {
                                i5 = 2000;
                            }
                            handler.postDelayed(j00Var, i5);
                        }
                        p00Var.u0.u = true;
                    }
                } else {
                    if (charSequenceL == null) {
                        charSequenceL = p00Var.t(R.string.default_error_msg) + " " + i3;
                    }
                    p00Var.g0(i3, charSequenceL);
                }
            } else if (p00Var.e0()) {
                if (charSequenceL == null) {
                    charSequenceL = qj8.l(p00Var.q(), i3);
                }
                x00Var = p00Var.u0;
                if (i3 == 5) {
                    i2 = x00Var.j;
                    if (i2 != 0 || i2 == 3) {
                        p00Var.h0(i3, charSequenceL);
                    }
                    p00Var.b0();
                } else {
                    if (x00Var.u) {
                        p00Var.g0(i3, charSequenceL);
                    } else {
                        p00Var.j0(charSequenceL);
                        Handler handler2 = p00Var.t0;
                        j00 j00Var2 = new j00(p00Var, i3, charSequenceL, 1);
                        contextQ = p00Var.q();
                        if (contextQ != null) {
                            str = Build.MODEL;
                            if (i4 == 28 || str == null) {
                                i5 = 2000;
                            } else {
                                stringArray = contextQ.getResources().getStringArray(R.array.hide_fingerprint_instantly_prefixes);
                                length = stringArray.length;
                                i = 0;
                                while (true) {
                                    if (i < length) {
                                        i5 = 2000;
                                    } else if (str.startsWith(stringArray[i])) {
                                        i++;
                                    }
                                }
                            }
                        } else {
                            i5 = 2000;
                        }
                        handler2.postDelayed(j00Var2, i5);
                    }
                    p00Var.u0.u = true;
                }
            } else {
                if (charSequenceL == null) {
                    charSequenceL = p00Var.t(R.string.default_error_msg) + " " + i3;
                }
                p00Var.g0(i3, charSequenceL);
            }
            p00Var.u0.d(null);
        }
    }

    public void a(Exception exc) {
        CodedException unexpectedException;
        CodedException codedException;
        xc0 xc0Var = (xc0) this.y;
        if (exc instanceof CodedException) {
            codedException = (CodedException) exc;
        } else {
            if (exc instanceof ok0) {
                ok0 ok0Var = (ok0) exc;
                unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
            } else {
                unexpectedException = new UnexpectedException(exc);
            }
            codedException = unexpectedException;
        }
        xc0Var.resumeWith(new z46(codedException));
    }

    public li1 build() {
        li1 li1VarBuild = ((k66) this.y).build();
        if (li1VarBuild != null) {
            return new k66(li1VarBuild);
        }
        return null;
    }

    public void c() {
        int i = this.x;
    }

    public Object create() {
        qi2 qi2Var = (qi2) this.y;
        return new s51((ep2) qi2Var.z, (t58) qi2Var.A);
    }

    public Object d() {
        switch (this.x) {
            case 7:
                ByteBuffer byteBuffer = (ByteBuffer) this.y;
                byteBuffer.position(0);
                return byteBuffer;
            default:
                return this.y;
        }
    }

    public Iterable e(Object obj) {
        of3 of3Var = (of3) this.y;
        Collection collectionB = ((if4) obj).o().b();
        collectionB.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionB.iterator();
        while (it.hasNext()) {
            li0 li0VarA = ((vn3) it.next()).L().a();
            if4 if4VarA = null;
            li0 li0VarA2 = li0VarA != null ? li0VarA.a() : null;
            if4 if4Var = li0VarA2 instanceof if4 ? (if4) li0VarA2 : null;
            if (if4Var != null && (if4VarA = of3Var.a(if4Var)) == null) {
                if4VarA = if4Var;
            }
            if (if4VarA != null) {
                arrayList.add(if4VarA);
            }
        }
        return arrayList;
    }

    public Cursor f(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.y).query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, A, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c */
    public boolean g(jb4 jb4Var, MenuItem menuItem) {
        boolean zOnMenuItemClick;
        y6 y6Var = ((ActionMenuView) this.y).a0;
        if (y6Var != null) {
            Toolbar toolbar = (Toolbar) ((fv6) y6Var).x;
            Iterator it = ((CopyOnWriteArrayList) toolbar.g0.z).iterator();
            while (it.hasNext()) {
                if (((dg2) it.next()).a.p()) {
                    zOnMenuItemClick = true;
                    if (zOnMenuItemClick) {
                        return true;
                    }
                }
            }
            gc7 gc7Var = toolbar.i0;
            zOnMenuItemClick = gc7Var != null ? gc7Var.onMenuItemClick(menuItem) : false;
            if (zOnMenuItemClick) {
                return true;
            }
        }
        return false;
    }

    public void h(gj6 gj6Var) {
        rs2 rs2Var = (rs2) this.y;
        rs2Var.N.h(rs2Var);
    }

    public Object i(Object obj) {
        return Optional.ofNullable(((zt0) this.y).i((o46) obj));
    }

    public Bitmap k(Bitmap bitmap) {
        bitmap.getClass();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        int i = hb2.a[((FlipType) this.y).ordinal()];
        if (i == 1) {
            matrix.postScale(1.0f, -1.0f);
        } else {
            if (i != 2) {
                c82.b();
                return null;
            }
            matrix.postScale(-1.0f, 1.0f);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    public void lock() {
        ((ReentrantLock) this.y).lock();
    }

    public void m() {
        rs2 rs2Var = (rs2) this.y;
        int i = rs2Var.O - 1;
        rs2Var.O = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (qt2 qt2Var : rs2Var.Q) {
            qt2Var.h();
            i2 += qt2Var.f0.a;
        }
        md7[] md7VarArr = new md7[i2];
        int i3 = 0;
        for (qt2 qt2Var2 : rs2Var.Q) {
            qt2Var2.h();
            int i4 = qt2Var2.f0.a;
            int i5 = 0;
            while (i5 < i4) {
                qt2Var2.h();
                md7VarArr[i3] = qt2Var2.f0.a(i5);
                i5++;
                i3++;
            }
        }
        rs2Var.P = new nd7(md7VarArr);
        rs2Var.N.b(rs2Var);
    }

    public void o(jb4 jb4Var) {
        hb4 hb4Var = ((ActionMenuView) this.y).S;
        if (hb4Var != null) {
            hb4Var.o(jb4Var);
        }
    }

    public void onSuccess() {
        ((xc0) this.y).resumeWith(Unit.INSTANCE);
    }

    public synchronized void t() {
        m07 m07Var = (m07) this.y;
        ReentrantLock reentrantLock = m07Var.a;
        reentrantLock.lock();
        try {
            m07Var.b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public Object t0() {
        Type type = (Type) this.y;
        if (!(type instanceof ParameterizedType)) {
            q80.d(type, "Invalid EnumSet type: ");
            return null;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof Class) {
            return EnumSet.noneOf((Class) type2);
        }
        q80.d(type, "Invalid EnumSet type: ");
        return null;
    }

    public void unlock() {
        ((ReentrantLock) this.y).unlock();
    }

    private final void j() {
    }

    private final void l() {
    }

    public /* synthetic */ z98(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public /* synthetic */ z98(int i) {
        this.x = i;
    }

    public z98(FlipType flipType) {
        this.x = 18;
        flipType.getClass();
        this.y = flipType;
    }

    public z98(boolean z2) {
        this.x = 4;
        this.y = new AtomicBoolean(z2);
    }

    public z98(EditText editText) {
        this.x = 15;
        this.y = new s58(editText);
    }

    public z98() {
        this.x = 19;
        this.y = null;
    }
}
