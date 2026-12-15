package defpackage;

import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.image.ReactImageManager;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.safeareaview.ReactSafeAreaViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollContainerViewManager;
import com.facebook.react.views.scroll.ReactHorizontalScrollViewManager;
import com.facebook.react.views.scroll.ReactNestedScrollViewManager;
import com.facebook.react.views.scroll.ReactScrollViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.facebook.react.views.text.PreparedLayoutTextViewManager;
import com.facebook.react.views.text.ReactTextViewManager;
import com.facebook.react.views.text.SelectableTextViewManager;
import com.facebook.react.views.textinput.ReactTextInputManager;
import com.facebook.react.views.unimplementedview.ReactUnimplementedViewManager;
import com.facebook.react.views.view.ReactViewManager;
import com.facebook.react.views.virtual.view.ReactVirtualViewManager;
import com.truecaller.android.sdk.oAuth.TcSdkOptions;
import java.util.concurrent.ExecutorService;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class du3 implements bs0, Provider, r44, kk2, k74, v84 {
    public final /* synthetic */ int x;

    public /* synthetic */ du3(String str) {
        this.x = 26;
    }

    public static /* synthetic */ void b(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void c(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // defpackage.r44
    public int a(Object obj) {
        String str = ((l44) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    public void accept(Object obj) {
        switch (this.x) {
            case 0:
                ((ExecutorService) obj).shutdown();
                break;
            case 28:
                ((p75) obj).C0();
                break;
            default:
                ((p75) obj).pause();
                break;
        }
    }

    public Object apply(Object obj) {
        switch (this.x) {
            case TcSdkOptions.SDK_CONSENT_HEADING_LOGIN_TO_WITH_ONE_TAP /* 19 */:
                r07 r07Var = (r07) obj;
                r07Var.getClass();
                Bundle bundle = new Bundle();
                int i = r07Var.x;
                if (i != 0) {
                    bundle.putInt(r07.A, i);
                }
                int i2 = r07Var.y;
                if (i2 != 0) {
                    bundle.putInt(r07.B, i2);
                }
                int i3 = r07Var.z;
                if (i3 != 0) {
                    bundle.putInt(r07.C, i3);
                }
                return bundle;
            case TcSdkOptions.SDK_CONSENT_HEADING_SUBSCRIBE_TO /* 20 */:
                x54 x54Var = (x54) obj;
                x54Var.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable(x54.h, x54Var.a);
                String str = x54Var.b;
                if (str != null) {
                    bundle2.putString(x54.i, str);
                }
                String str2 = x54Var.c;
                if (str2 != null) {
                    bundle2.putString(x54.j, str2);
                }
                int i4 = x54Var.d;
                if (i4 != 0) {
                    bundle2.putInt(x54.k, i4);
                }
                int i5 = x54Var.e;
                if (i5 != 0) {
                    bundle2.putInt(x54.l, i5);
                }
                String str3 = x54Var.f;
                if (str3 != null) {
                    bundle2.putString(x54.m, str3);
                }
                String str4 = x54Var.g;
                if (str4 != null) {
                    bundle2.putString(x54.n, str4);
                }
                return bundle2;
            default:
                Bundle bundle3 = (Bundle) obj;
                Uri uri = (Uri) bundle3.getParcelable(x54.h);
                uri.getClass();
                String string = bundle3.getString(x54.i);
                String string2 = bundle3.getString(x54.j);
                int i6 = bundle3.getInt(x54.k, 0);
                int i7 = bundle3.getInt(x54.l, 0);
                String string3 = bundle3.getString(x54.m);
                String string4 = bundle3.getString(x54.n);
                jn0 jn0Var = new jn0();
                jn0Var.d = uri;
                jn0Var.a = je4.p(string);
                jn0Var.e = string2;
                jn0Var.b = i6;
                jn0Var.c = i7;
                jn0Var.f = string3;
                jn0Var.g = string4;
                return new x54(jn0Var);
        }
    }

    @Override // defpackage.k74
    public void e(q64 q64Var, int i) {
        switch (this.x) {
            case TcSdkOptions.SDK_CONSENT_HEADING_CONTINUE_READING_ON /* 22 */:
                q64Var.getClass();
                break;
            case TcSdkOptions.SDK_CONSENT_HEADING_GET_NEW_UPDATES_FROM /* 23 */:
                q64Var.getClass();
                break;
            default:
                q64Var.b(i);
                break;
        }
    }

    public Object get() {
        switch (this.x) {
            case 2:
                return new ReactProgressBarViewManager();
            case 3:
                return new ReactSafeAreaViewManager();
            case 4:
                return ak4.c.useNestedScrollViewAndroid() ? new ReactNestedScrollViewManager(null, 1, null) : new ReactScrollViewManager(null, 1, null);
            case 5:
                return new ReactSwitchManager();
            case 6:
                return new SwipeRefreshLayoutManager();
            case 7:
                return new ReactImageManager(null, null, null, 7, null);
            case 8:
                return new ReactModalHostManager();
            case 9:
                return new ReactDrawerLayoutManager();
            case 10:
                return new ReactTextInputManager();
            case 11:
                return ak4.c.enablePreparedTextLayout() ? new PreparedLayoutTextViewManager(null, 1, null) : new ReactTextViewManager(null, 1, null);
            case 12:
                return new SelectableTextViewManager(null, 1, null);
            case 13:
                return new ReactViewManager();
            case 14:
                return new ReactVirtualViewManager();
            case 15:
                return new ReactUnimplementedViewManager();
            case 16:
                return new ReactHorizontalScrollViewManager(null, 1, null);
            default:
                return new ReactHorizontalScrollContainerViewManager();
        }
    }

    public Object m(l74 l74Var, r64 r64Var, int i) {
        switch (this.x) {
            case 26:
                l74Var.getClass();
                throw new ClassCastException();
            default:
                l74Var.getClass();
                throw new ClassCastException();
        }
    }

    public /* synthetic */ du3(int i) {
        this.x = i;
    }

    public /* synthetic */ du3(String str, int i, int i2, a64 a64Var) {
        this.x = 27;
    }
}
