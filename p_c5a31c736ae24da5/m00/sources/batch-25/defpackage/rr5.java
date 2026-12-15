package defpackage;

import android.content.ClipData;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.ContentInfo;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import expo.modules.imagemanipulator.CropRect;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class rr5 implements nx, f46, lb4, sc0, ou4, ss0, n23, su3, k91, jv4, f6, oa4, i7, i03, n12, v14, z11 {
    public static final rr5 z = new rr5(0);
    public final /* synthetic */ int x;
    public Object y;

    public rr5(int i) {
        this.x = i;
        switch (i) {
            case 1:
                if (Build.VERSION.SDK_INT < 26) {
                    this.y = new w5(this);
                } else {
                    this.y = new x5(this);
                }
                break;
            case 5:
                this.y = new ArrayDeque(0);
                break;
            case 18:
                this.y = new ArrayList(20);
                break;
            case 28:
                this.y = new LinkedHashSet();
                break;
        }
    }

    public boolean A() {
        return true;
    }

    public int B() {
        return ym.c((ContentInfo) this.y);
    }

    public ContentInfo C() {
        return (ContentInfo) this.y;
    }

    public long D() {
        return 0L;
    }

    public long E(long j) {
        return 1L;
    }

    public long F(long j, long j2) {
        return 1L;
    }

    public void G(String str, String str2) {
        str.getClass();
        str2.getClass();
        un2.h(str);
        un2.i(str2, str);
        I(str, str2);
    }

    public void H(String str) {
        int iP0 = m17.p0(str, ':', 1, 4);
        if (iP0 != -1) {
            I(str.substring(0, iP0), str.substring(iP0 + 1));
        } else if (str.charAt(0) == ':') {
            I("", str.substring(1));
        } else {
            I("", str);
        }
    }

    public void I(String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = (ArrayList) this.y;
        arrayList.add(str);
        arrayList.add(m17.O0(str2).toString());
    }

    public void J(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() <= 0) {
            p70.s("name is empty");
            return;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if ('!' > cCharAt || cCharAt >= 127) {
                p70.q(rq7.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                return;
            }
        }
        I(str, str2);
    }

    public fr2 K() {
        return new fr2((String[]) ((ArrayList) this.y).toArray(new String[0]));
    }

    public v5 L(int i) {
        return null;
    }

    public v5 M(int i) {
        return null;
    }

    public String N(String str) {
        str.getClass();
        ArrayList arrayList = (ArrayList) this.y;
        int size = arrayList.size() - 2;
        int iT = vl8.t(size, 0, -2);
        if (iT > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == iT) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    public SharedPreferences O() {
        if (((SharedPreferences) this.y) == null) {
            this.y = qs5.e.getSharedPreferences("io.invertase.firebase", 0);
        }
        return (SharedPreferences) this.y;
    }

    public boolean Q(int i, int i2, Bundle bundle) {
        return false;
    }

    public synchronized void R(jn2 jn2Var) {
        jn2Var.b = null;
        jn2Var.c = null;
        ((ArrayDeque) this.y).offer(jn2Var);
    }

    public void S(String str) {
        ArrayList arrayList = (ArrayList) this.y;
        str.getClass();
        int i = 0;
        while (i < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i))) {
                arrayList.remove(i);
                arrayList.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void T(Object obj) {
        switch (this.x) {
            case 13:
                gr3 gr3Var = (gr3) obj;
                jh1 jh1Var = (jh1) this.y;
                if (gr3Var != null && jh1Var.A0) {
                    View viewW = jh1Var.W();
                    if (viewW.getParent() != null) {
                        a66.m("DialogFragment can not be attached to a container view");
                    } else if (jh1Var.E0 != null) {
                        if (kg2.L(3)) {
                            Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + jh1Var.E0);
                        }
                        jh1Var.E0.setContentView(viewW);
                    }
                    break;
                }
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                f92 f92Var = (f92) this.y;
                Handler handler = f92Var.J0;
                c7 c7Var = f92Var.K0;
                handler.removeCallbacks(c7Var);
                TextView textView = f92Var.P0;
                if (textView != null) {
                    textView.setText(charSequence);
                }
                handler.postDelayed(c7Var, 2000L);
                break;
        }
    }

    public void U(int i) {
        RecyclerView recyclerView = (RecyclerView) this.y;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            RecyclerView.J(childAt);
            uw5 uw5Var = recyclerView.J;
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    public void a(Exception exc) {
        aq6 aq6Var = (aq6) this.y;
        ExecutionException executionException = new ExecutionException(exc);
        CountDownLatch countDownLatch = aq6Var.x;
        if (countDownLatch.getCount() == 0) {
            of7.n("Result has already been set!");
        } else {
            aq6Var.z = executionException;
            countDownLatch.countDown();
        }
    }

    public void b() throws IOException {
        y11 y11Var = (y11) this.y;
        y11Var.X.b();
        IOException iOException = y11Var.Z;
        if (iOException != null) {
            throw iOException;
        }
    }

    public long c(long j) {
        return 0L;
    }

    public ClipData d() {
        return ym.e((ContentInfo) this.y);
    }

    public int e() {
        return ym.B((ContentInfo) this.y);
    }

    public boolean f(View view) {
        mm1 mm1Var = (mm1) this.y;
        if (!mm1.j(view) || mm1Var.f(view) == 2) {
            return false;
        }
        mm1Var.b(view);
        return true;
    }

    public Object get() {
        return this.y;
    }

    public void h(Object obj) {
        h7 h7Var = (h7) obj;
        kg2 kg2Var = (kg2) this.y;
        gg2 gg2Var = (gg2) kg2Var.F.pollFirst();
        if (gg2Var == null) {
            Log.w("FragmentManager", "No IntentSenders were started for " + this);
            return;
        }
        String str = gg2Var.x;
        int i = gg2Var.y;
        uf2 uf2VarY = kg2Var.c.y(str);
        if (uf2VarY != null) {
            uf2VarY.A(i, h7Var.x, h7Var.y);
            return;
        }
        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
    }

    public void i(jb4 jb4Var, MenuItem menuItem) {
        ((td0) this.y).D.removeCallbacksAndMessages(jb4Var);
    }

    public long j(long j, long j2) {
        return 0L;
    }

    public Bitmap k(Bitmap bitmap) throws yz2 {
        bitmap.getClass();
        CropRect cropRect = (CropRect) this.y;
        if (cropRect.getOriginX() > bitmap.getWidth() || cropRect.getOriginY() > bitmap.getHeight() || cropRect.getWidth() > bitmap.getWidth() || cropRect.getHeight() > bitmap.getHeight()) {
            throw new yz2("Invalid crop options has been passed. Please make sure the requested crop rectangle is inside source image", null);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (int) cropRect.getOriginX(), (int) cropRect.getOriginY(), (int) cropRect.getWidth(), (int) cropRect.getHeight());
        bitmapCreateBitmap.getClass();
        return bitmapCreateBitmap;
    }

    public long l(long j, long j2) {
        return -9223372036854775807L;
    }

    public rl5 m(long j) {
        return (rl5) this.y;
    }

    public int n() {
        return v() | (v() << 8);
    }

    public Object o(Object obj, Object obj2) {
        return ((kk2) this.y).apply(obj2);
    }

    public void p(Object obj) {
        ((uo4) this.y).getClass();
    }

    public void q(Object obj) {
        ((uo4) this.y).getClass();
    }

    public void r(Typeface typeface) {
        yk0 yk0Var = (yk0) this.y;
        if (yk0Var.t(typeface)) {
            yk0Var.l(false);
        }
    }

    public long s(long j, long j2) {
        return 0L;
    }

    public long skip(long j) throws IOException {
        InputStream inputStream = (InputStream) this.y;
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    break;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j - j2;
    }

    public void t(Bitmap bitmap) {
        aq6 aq6Var = (aq6) this.y;
        CountDownLatch countDownLatch = aq6Var.x;
        if (countDownLatch.getCount() == 0) {
            of7.n("Result has already been set!");
        } else {
            aq6Var.y = bitmap;
            countDownLatch.countDown();
        }
    }

    public Object t0() {
        Class cls = (Class) this.y;
        try {
            return tm7.a.a(cls);
        } catch (Exception e) {
            a66.h(pa3.k("Unable to create instance of ", ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", cls), e);
            return null;
        }
    }

    public String toString() {
        switch (this.x) {
            case 9:
                return "ContentInfoCompat{" + ((ContentInfo) this.y) + "}";
            default:
                return super.toString();
        }
    }

    public int u(byte[] bArr, int i) throws j91 {
        int i2 = 0;
        int i3 = 0;
        while (i2 < i && (i3 = ((InputStream) this.y).read(bArr, i2, i - i2)) != -1) {
            i2 += i3;
        }
        if (i2 == 0 && i3 == -1) {
            throw new j91();
        }
        return i2;
    }

    public short v() throws IOException {
        int i = ((InputStream) this.y).read();
        if (i != -1) {
            return (short) i;
        }
        throw new j91();
    }

    public void w(Object obj) {
        ((uo4) this.y).getClass();
    }

    public void x(xp0 xp0Var) {
        boolean z2 = xp0Var.y == 0;
        ox oxVar = (ox) this.y;
        if (z2) {
            oxVar.k(null, oxVar.r());
            return;
        }
        mx mxVar = oxVar.M;
        if (mxVar != null) {
            mxVar.a(xp0Var);
        }
    }

    public void y(jb4 jb4Var, mb4 mb4Var) {
        td0 td0Var = (td0) this.y;
        Handler handler = td0Var.D;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = td0Var.F;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (jb4Var == ((sd0) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        handler.postAtTime(new rd0(this, i2 < arrayList.size() ? (sd0) arrayList.get(i2) : null, mb4Var, jb4Var, 0), jb4Var, SystemClock.uptimeMillis() + 200);
    }

    public p36 z(p36 p36Var, hy4 hy4Var) {
        Resources resources = (Resources) this.y;
        if (p36Var == null) {
            return null;
        }
        return new y10(resources, p36Var);
    }

    public void P(Bitmap bitmap) {
    }

    public rr5(ox oxVar) {
        this.x = 3;
        Objects.requireNonNull(oxVar);
        this.y = oxVar;
    }

    public rr5(CropRect cropRect) {
        this.x = 10;
        cropRect.getClass();
        this.y = cropRect;
    }

    public /* synthetic */ rr5(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }

    public rr5(JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader) {
        this.x = 25;
        sn2.c(javaScriptExecutorFactory);
        this.y = javaScriptExecutorFactory;
        sn2.c(jSBundleLoader);
    }

    public rr5(ContentInfo contentInfo) {
        this.x = 9;
        contentInfo.getClass();
        this.y = ym.m(contentInfo);
    }

    public long g(long j, long j2) {
        return j2;
    }
}
