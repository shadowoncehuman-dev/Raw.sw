package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.ajit.reactnativetruecaller.TruecallerModule;
import com.truecaller.android.sdk.oAuth.TcOAuthCallback;
import com.truecaller.android.sdk.oAuth.TcOAuthData;
import com.truecaller.android.sdk.oAuth.TcOAuthError;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class o66 implements tw6, x37, TcOAuthCallback, cy4, ah8 {
    public final /* synthetic */ int x;
    public Object y;

    public o66(int i) {
        this.x = i;
        switch (i) {
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                break;
            case 4:
            case 6:
            default:
                this.y = new Stack();
                break;
            case 5:
                this.y = ByteBuffer.allocate(8);
                break;
            case 7:
                this.y = new EnumMap(sj8.class);
                break;
        }
    }

    public void a(w80 w80Var) {
        if (!w80Var.g()) {
            if (!(w80Var instanceof r66)) {
                String strValueOf = String.valueOf(w80Var.getClass());
                p70.s(bv0.j(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
                return;
            } else {
                r66 r66Var = (r66) w80Var;
                a(r66Var.z);
                a(r66Var.A);
                return;
            }
        }
        int size = w80Var.size();
        int[] iArr = r66.E;
        int iBinarySearch = Arrays.binarySearch(iArr, size);
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int i = iArr[iBinarySearch + 1];
        Stack stack = (Stack) this.y;
        if (stack.isEmpty() || ((w80) stack.peek()).size() >= i) {
            stack.push(w80Var);
            return;
        }
        int i2 = iArr[iBinarySearch];
        w80 r66Var2 = (w80) stack.pop();
        while (!stack.isEmpty() && ((w80) stack.peek()).size() < i2) {
            r66Var2 = new r66((w80) stack.pop(), r66Var2);
        }
        r66 r66Var3 = new r66(r66Var2, w80Var);
        while (!stack.isEmpty()) {
            int[] iArr2 = r66.E;
            int iBinarySearch2 = Arrays.binarySearch(iArr2, r66Var3.y);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((w80) stack.peek()).size() >= iArr2[iBinarySearch2 + 1]) {
                break;
            } else {
                r66Var3 = new r66((w80) stack.pop(), r66Var3);
            }
        }
        stack.push(r66Var3);
    }

    public void b(byte[] bArr, Object obj, MessageDigest messageDigest) {
        Long l = (Long) obj;
        messageDigest.update(bArr);
        synchronized (((ByteBuffer) this.y)) {
            ((ByteBuffer) this.y).position(0);
            messageDigest.update(((ByteBuffer) this.y).putLong(l.longValue()).array());
        }
    }

    public void c(int i) {
        ((qx4) this.y).F(i);
    }

    public void d(boolean z) {
        ((qx4) this.y).J(z);
    }

    public String e() {
        return ((b47) ((a47) this.y)).y;
    }

    public /* synthetic */ void f(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((fp8) this.y).w(str, i, th, bArr, map);
    }

    public void g(int i) {
        ((qx4) this.y).T(i);
    }

    public Object h() {
        yj8 yj8Var = (yj8) this.y;
        ContentResolver contentResolver = yj8Var.a;
        Uri uri = yj8Var.b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, yj8.j, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        Map map = Collections.EMPTY_MAP;
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map okVar = count <= 256 ? new ok(count) : new HashMap(count, 1.0f);
                    while (cursorQuery.moveToNext()) {
                        okVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (cursorQuery.isAfterLast()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return okVar;
                    }
                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    Map map3 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return map3;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (RemoteException e) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);
                Map map4 = Collections.EMPTY_MAP;
                contentProviderClientAcquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th3) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th3;
        }
    }

    public void i(w37 w37Var) {
        a47 a47Var = (a47) this.y;
        int length = a47Var.A.length;
        for (int i = 1; i < length; i++) {
            int i2 = a47Var.A[i];
            if (i2 == 1) {
                w37Var.h(i, a47Var.B[i]);
            } else if (i2 == 2) {
                w37Var.C(i, a47Var.C[i]);
            } else if (i2 == 3) {
                String str = a47Var.D[i];
                str.getClass();
                w37Var.u(i, str);
            } else if (i2 == 4) {
                byte[] bArr = a47Var.E[i];
                bArr.getClass();
                w37Var.X(bArr, i);
            } else if (i2 == 5) {
                w37Var.k(i);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b */
    public void j(sj8 sj8Var, int i) {
        rb8 rb8Var;
        if (i == -30) {
            rb8Var = rb8.E;
        } else if (i == -20) {
            rb8Var = rb8.D;
        } else if (i == -10) {
            rb8Var = rb8.B;
        } else if (i != 0) {
            rb8Var = i != 30 ? rb8.y : rb8.C;
        } else {
            rb8Var = rb8.D;
        }
        ((EnumMap) this.y).put(sj8Var, rb8Var);
    }

    public void k(sj8 sj8Var, rb8 rb8Var) {
        ((EnumMap) this.y).put(sj8Var, rb8Var);
    }

    public void onFailure(TcOAuthError tcOAuthError) {
        TruecallerModule truecallerModule = (TruecallerModule) this.y;
        TruecallerModule.e(truecallerModule, "TruecallerAndroidFailure", TruecallerModule.c(truecallerModule, tcOAuthError.getErrorCode(), tcOAuthError.getErrorMessage()));
    }

    public void onSuccess(TcOAuthData tcOAuthData) {
        TruecallerModule truecallerModule = (TruecallerModule) this.y;
        TruecallerModule.e(truecallerModule, "TruecallerAndroidSuccess", TruecallerModule.d(truecallerModule, tcOAuthData));
    }

    public void onVerificationRequired(TcOAuthError tcOAuthError) {
        TruecallerModule truecallerModule = (TruecallerModule) this.y;
        TruecallerModule.e(truecallerModule, "TruecallerAndroidVerificationRequired", TruecallerModule.c(truecallerModule, tcOAuthError.getErrorCode(), tcOAuthError.getErrorMessage()));
    }

    public String toString() {
        switch (this.x) {
            case 7:
                StringBuilder sb = new StringBuilder("1");
                for (sj8 sj8Var : sj8.values()) {
                    rb8 rb8Var = (rb8) ((EnumMap) this.y).get(sj8Var);
                    if (rb8Var == null) {
                        rb8Var = rb8.y;
                    }
                    sb.append(rb8Var.x);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public o66(EnumMap enumMap) {
        this.x = 7;
        EnumMap enumMap2 = new EnumMap(sj8.class);
        this.y = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public o66(Window window, View view) {
        this.x = 6;
        d66 d66Var = new d66(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.y = new l48(window, d66Var);
            return;
        }
        if (i >= 30) {
            this.y = new k48(window, d66Var);
        } else if (i >= 26) {
            this.y = new j48(window, d66Var);
        } else {
            this.y = new i48(window, d66Var);
        }
    }

    public /* synthetic */ o66(int i, Object obj) {
        this.x = i;
        this.y = obj;
    }
}
