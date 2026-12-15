package defpackage;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import expo.modules.imagemanipulator.ResizeOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ax5 implements zv7, n23, kh6, tr1, hb4, g28, c16 {
    public final Object x;

    public ax5(File file) {
        this.x = new lx3(hl0.T(new k93[]{new k93("dev.expo.updates"), new k93(file)}));
    }

    public static void a(ax5 ax5Var, String str) {
        lx3 lx3Var = (lx3) ax5Var.x;
        ho7 ho7Var = ho7.y;
        ix3 ix3Var = ix3.A;
        String strE = e(str, ho7Var, ix3Var, null, null, null);
        lx3Var.getClass();
        lx3Var.b(ix3Var, strE, null);
    }

    public static void d(ax5 ax5Var, String str) {
        ax5Var.c(str, ho7.y, null, null);
    }

    public static String e(String str, ho7 ho7Var, ix3 ix3Var, Long l, String str2, String str3) {
        return new jo7(new Date().getTime(), str, ho7Var.x, ix3Var.x, l, str2, str3, null).a();
    }

    @Override // defpackage.c16
    public void accept(Object obj, Object obj2) {
        t77 t77Var = (t77) obj2;
        z88 z88Var = (z88) ((f98) obj).s();
        j87 j87Var = (j87) this.x;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(z88Var.i);
        int i = i88.a;
        if (j87Var == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            j87Var.writeToParcel(parcelObtain, 0);
        }
        try {
            z88Var.h.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            t77Var.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    public void b(String str, Exception exc, ho7 ho7Var, String str2) {
        List listX0;
        exc.getClass();
        lx3 lx3Var = (lx3) this.x;
        long time = new Date().getTime();
        String str3 = ho7Var.x;
        StackTraceElement[] stackTrace = exc.getStackTrace();
        stackTrace.getClass();
        if (20 >= stackTrace.length) {
            listX0 = zk.x0(stackTrace);
        } else {
            ArrayList arrayList = new ArrayList(20);
            int i = 0;
            for (StackTraceElement stackTraceElement : stackTrace) {
                arrayList.add(stackTraceElement);
                i++;
                if (i == 20) {
                    break;
                }
            }
            listX0 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList(il0.j0(listX0, 10));
        Iterator it = listX0.iterator();
        while (it.hasNext()) {
            String string = ((StackTraceElement) it.next()).toString();
            string.getClass();
            arrayList2.add(string);
        }
        lx3Var.a(new jo7(time, str, str3, "error", null, str2, null, arrayList2).a());
    }

    public void c(String str, ho7 ho7Var, String str2, String str3) {
        lx3 lx3Var = (lx3) this.x;
        ix3 ix3Var = ix3.B;
        lx3Var.b(ix3Var, e(str, ho7Var, ix3Var, null, str2, str3), null);
    }

    @Override // defpackage.zv7
    public int f(View view) {
        return (view.getLeft() - ((dx5) view.getLayoutParams()).b.left) - ((ViewGroup.MarginLayoutParams) ((dx5) view.getLayoutParams())).leftMargin;
    }

    @Override // defpackage.hb4
    public boolean g(jb4 jb4Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.g28
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) q40.g(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.x).getStatics());
    }

    @Override // defpackage.g28
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) q40.g(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.x).getWebkitToCompatConverter());
    }

    @Override // defpackage.g28
    public String[] h() {
        return ((WebViewProviderFactoryBoundaryInterface) this.x).getSupportedFeatures();
    }

    @Override // defpackage.zv7
    public int i() {
        return ((cx5) this.x).E();
    }

    @Override // defpackage.g28
    public WebViewProviderBoundaryInterface j(oi5 oi5Var) {
        return (WebViewProviderBoundaryInterface) q40.g(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.x).createWebView(oi5Var));
    }

    @Override // defpackage.n23
    public Bitmap k(Bitmap bitmap) {
        int iIntValue;
        int iIntValue2;
        bitmap.getClass();
        double width = ((double) bitmap.getWidth()) / ((double) bitmap.getHeight());
        ResizeOptions resizeOptions = (ResizeOptions) this.x;
        if (resizeOptions.getWidth() != null) {
            iIntValue = resizeOptions.getWidth().intValue();
            iIntValue2 = (int) (((double) resizeOptions.getWidth().intValue()) / width);
        } else {
            iIntValue = 0;
            iIntValue2 = 0;
        }
        if (resizeOptions.getHeight() != null) {
            iIntValue2 = resizeOptions.getHeight().intValue();
            if (iIntValue == 0) {
                iIntValue = (int) (((double) resizeOptions.getHeight().intValue()) * width);
            }
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iIntValue, iIntValue2, true);
        bitmapCreateScaledBitmap.getClass();
        return bitmapCreateScaledBitmap;
    }

    @Override // defpackage.zv7
    public int l() {
        cx5 cx5Var = (cx5) this.x;
        return cx5Var.n - cx5Var.F();
    }

    @Override // defpackage.tr1
    public boolean m(Object obj, File file, hy4 hy4Var) throws Throwable {
        Throwable th;
        IOException e;
        InputStream inputStream = (InputStream) obj;
        c71 c71Var = (c71) this.x;
        byte[] bArr = (byte[]) c71Var.h(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        c71Var.m(bArr);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        c71Var.m(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                c71Var.m(bArr);
                return true;
            } catch (IOException e3) {
                e = e3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // defpackage.zv7
    public View n(int i) {
        return ((cx5) this.x).u(i);
    }

    @Override // defpackage.hb4
    public void o(jb4 jb4Var) {
        ic7 ic7Var = (ic7) this.x;
        boolean zO = ic7Var.e.a.o();
        Window.Callback callback = ic7Var.f;
        if (zO) {
            callback.onPanelClosed(108, jb4Var);
        } else if (callback.onPreparePanel(0, null, jb4Var)) {
            callback.onMenuOpened(108, jb4Var);
        }
    }

    @Override // defpackage.zv7
    public int q(View view) {
        return view.getRight() + ((dx5) view.getLayoutParams()).b.right + ((ViewGroup.MarginLayoutParams) ((dx5) view.getLayoutParams())).rightMargin;
    }

    public void r() {
        if (((o77) this.x).i()) {
            return;
        }
        a66.m("Cannot cancel a completed task.");
    }

    public void s(Exception exc) {
        o77 o77Var = (o77) this.x;
        synchronized (o77Var.a) {
            if (o77Var.b) {
                a66.m("Cannot set the error on a completed task.");
                return;
            }
            o77Var.b = true;
            o77Var.e = exc;
            o77Var.a.notifyAll();
            o77Var.h();
        }
    }

    public void t(Object obj) {
        if (((o77) this.x).j(obj)) {
            return;
        }
        a66.m("Cannot set the result of a completed task.");
    }

    public void u(String str, ho7 ho7Var, String str2, String str3) {
        lx3 lx3Var = (lx3) this.x;
        ix3 ix3Var = ix3.C;
        lx3Var.b(ix3Var, e(str, ho7Var, ix3Var, null, str2, str3), null);
    }

    public void v(int i, String str, List list, boolean z, boolean z2) {
        a20 a20Var;
        ai8 ai8Var = (ai8) this.x;
        int i2 = i - 1;
        if (i2 == 0) {
            yg8 yg8Var = ((ni8) ai8Var.y).C;
            ni8.g(yg8Var);
            a20Var = yg8Var.K;
        } else if (i2 != 1) {
            if (i2 == 3) {
                yg8 yg8Var2 = ((ni8) ai8Var.y).C;
                ni8.g(yg8Var2);
                a20Var = yg8Var2.L;
            } else if (i2 != 4) {
                yg8 yg8Var3 = ((ni8) ai8Var.y).C;
                ni8.g(yg8Var3);
                a20Var = yg8Var3.J;
            } else if (z) {
                yg8 yg8Var4 = ((ni8) ai8Var.y).C;
                ni8.g(yg8Var4);
                a20Var = yg8Var4.H;
            } else if (z2) {
                yg8 yg8Var5 = ((ni8) ai8Var.y).C;
                ni8.g(yg8Var5);
                a20Var = yg8Var5.G;
            } else {
                yg8 yg8Var6 = ((ni8) ai8Var.y).C;
                ni8.g(yg8Var6);
                a20Var = yg8Var6.I;
            }
        } else if (z) {
            yg8 yg8Var7 = ((ni8) ai8Var.y).C;
            ni8.g(yg8Var7);
            a20Var = yg8Var7.E;
        } else if (z2) {
            yg8 yg8Var8 = ((ni8) ai8Var.y).C;
            ni8.g(yg8Var8);
            a20Var = yg8Var8.D;
        } else {
            yg8 yg8Var9 = ((ni8) ai8Var.y).C;
            ni8.g(yg8Var9);
            a20Var = yg8Var9.F;
        }
        int size = list.size();
        if (size == 1) {
            a20Var.c(list.get(0), str);
            return;
        }
        if (size == 2) {
            a20Var.d(list.get(0), list.get(1), str);
        } else if (size != 3) {
            a20Var.b(str);
        } else {
            a20Var.e(list.get(0), list.get(1), list.get(2), str);
        }
    }

    public ax5(ResizeOptions resizeOptions) {
        resizeOptions.getClass();
        this.x = resizeOptions;
    }

    public ax5() {
        this.x = new o77();
    }

    public /* synthetic */ ax5(Object obj) {
        this.x = obj;
    }
}
