package io.sentry;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import defpackage.t73;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d implements y0, c6, io.sentry.android.replay.util.m, io.sentry.cache.tape.f, n3 {
    public Object x;

    public d(int i) {
        switch (i) {
            case 8:
                Looper mainLooper = Looper.getMainLooper();
                mainLooper.getClass();
                this.x = new Handler(mainLooper);
                break;
            case 9:
            default:
                this.x = new io.sentry.android.core.o0(w2.x);
                break;
            case 10:
                this.x = new io.sentry.util.g(new a2(22));
                break;
            case 11:
                this.x = new io.sentry.transport.q();
                break;
        }
    }

    public static Boolean B(String str, List list, List list2) {
        if (str == null || str.isEmpty()) {
            return Boolean.TRUE;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (str.startsWith((String) it.next())) {
                return Boolean.TRUE;
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (str.startsWith((String) it2.next())) {
                return Boolean.FALSE;
            }
        }
        return null;
    }

    public static Long C(String str) {
        String strTrim = str.trim();
        try {
            if (strTrim.endsWith("GB")) {
                return Long.valueOf(Long.parseLong(strTrim.substring(0, strTrim.length() - 2)) * 1073741824);
            }
            if (strTrim.endsWith("MB")) {
                return Long.valueOf(Long.parseLong(strTrim.substring(0, strTrim.length() - 2)) * 1048576);
            }
            if (strTrim.endsWith("KB")) {
                return Long.valueOf(Long.parseLong(strTrim.substring(0, strTrim.length() - 2)) * 1024);
            }
            if (strTrim.endsWith("B")) {
                return Long.valueOf(Long.parseLong(strTrim.substring(0, strTrim.length() - 1)));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Double D(String str) {
        String strTrim = str.trim();
        try {
            if (strTrim.equals("0")) {
                return Double.valueOf(0.0d);
            }
            if (strTrim.endsWith("ms")) {
                return Double.valueOf(Double.parseDouble(strTrim.substring(0, strTrim.length() - 2)));
            }
            if (strTrim.endsWith("ns")) {
                return Double.valueOf(Double.parseDouble(strTrim.substring(0, strTrim.length() - 2)) / 1000000.0d);
            }
            if (strTrim.endsWith("us")) {
                return Double.valueOf(Double.parseDouble(strTrim.substring(0, strTrim.length() - 2)) / 1000.0d);
            }
            if (strTrim.endsWith("s")) {
                return Double.valueOf(Double.parseDouble(strTrim.substring(0, strTrim.length() - 1)) * 1000.0d);
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public ArrayList A(StackTraceElement[] stackTraceElementArr, boolean z) {
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                String className = stackTraceElement.getClassName();
                if (z || !className.startsWith("io.sentry.") || className.startsWith("io.sentry.samples.") || className.startsWith("io.sentry.mobile.")) {
                    io.sentry.protocol.a0 a0Var = new io.sentry.protocol.a0();
                    r6 r6Var = (r6) this.x;
                    a0Var.H = B(className, r6Var.getInAppIncludes(), r6Var.getInAppExcludes());
                    a0Var.C = className;
                    a0Var.B = stackTraceElement.getMethodName();
                    a0Var.A = stackTraceElement.getFileName();
                    if (stackTraceElement.getLineNumber() >= 0) {
                        a0Var.D = Integer.valueOf(stackTraceElement.getLineNumber());
                    }
                    a0Var.J = Boolean.valueOf(stackTraceElement.isNativeMethod());
                    arrayList.add(a0Var);
                    if (arrayList.size() >= 100) {
                        break;
                    }
                }
            }
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public void E(Object obj) {
        ArrayDeque arrayDeque = (ArrayDeque) this.x;
        Object objPeekLast = arrayDeque.peekLast();
        if (objPeekLast instanceof List) {
            ((List) objPeekLast).add(obj);
            return;
        }
        if (!(objPeekLast instanceof String)) {
            a66.m("Invalid stack state, expected array or string on top");
            return;
        }
        String str = (String) arrayDeque.removeLast();
        Object objPeekLast2 = arrayDeque.peekLast();
        if (objPeekLast2 == null) {
            a66.m("Stack is empty.");
        } else if (objPeekLast2 instanceof Map) {
            ((Map) objPeekLast2).put(str, obj);
        } else {
            a66.m("Stack element is not a Map.");
        }
    }

    public void F(ILogger iLogger, Collection collection) {
        ArrayDeque arrayDeque = (ArrayDeque) this.x;
        arrayDeque.add(new ArrayList());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            H(iLogger, it.next());
        }
        E(arrayDeque.removeLast());
    }

    public void G(ILogger iLogger, Map map) {
        ArrayDeque arrayDeque = (ArrayDeque) this.x;
        arrayDeque.addLast(new HashMap());
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                arrayDeque.add((String) obj);
                H(iLogger, map.get(obj));
            }
        }
        E(arrayDeque.removeLast());
    }

    public void H(ILogger iLogger, Object obj) {
        if (obj == null) {
            E(null);
            return;
        }
        if (obj instanceof Character) {
            E(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            E((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            E((Boolean) obj);
            return;
        }
        if (obj instanceof Number) {
            E((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                E(io.sentry.config.a.v(((Date) obj).getTime()));
                return;
            } catch (Exception e) {
                iLogger.m(r5.ERROR, "Error when serializing Date", e);
                E(null);
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                E(((TimeZone) obj).getID());
                return;
            } catch (Exception e2) {
                iLogger.m(r5.ERROR, "Error when serializing TimeZone", e2);
                E(null);
                return;
            }
        }
        if (obj instanceof l2) {
            ((l2) obj).serialize(this, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            F(iLogger, (Collection) obj);
            return;
        }
        if (obj.getClass().isArray()) {
            F(iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            G(iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            E(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            F(iLogger, io.sentry.util.e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            E(Boolean.valueOf(((AtomicBoolean) obj).get()));
            return;
        }
        if (obj instanceof URI) {
            E(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            E(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            E(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            E(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            G(iLogger, io.sentry.util.e.c((Calendar) obj));
        } else if (obj.getClass().isEnum()) {
            E(obj.toString());
        } else {
            iLogger.t(r5.WARNING, "Failed serializing unknown object.", new Object[]{obj});
        }
    }

    public int a(int i) {
        return ((Layout) this.x).getLineTop(i);
    }

    @Override // io.sentry.n3
    public n3 b(long j) {
        E(Long.valueOf(j));
        return this;
    }

    @Override // io.sentry.n3
    public n3 c(double d) {
        E(Double.valueOf(d));
        return this;
    }

    @Override // io.sentry.n3
    public n3 d(String str) {
        E(str);
        return this;
    }

    public g e(g gVar, l0 l0Var) {
        gVar.getClass();
        c6 c6Var = (c6) this.x;
        if (c6Var != null) {
            gVar = c6Var.e(gVar, l0Var);
        }
        if (gVar == null || !(t73.d(gVar.B, "http") || t73.d(gVar.D, "http"))) {
            return gVar;
        }
        l0Var.b("sentry:replayNetworkDetails");
        return gVar;
    }

    @Override // io.sentry.n3
    public String f() {
        return null;
    }

    public Object h(byte[] bArr) {
        SentryAndroidOptions sentryAndroidOptions = ((io.sentry.cache.g) this.x).a;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), io.sentry.cache.g.f));
            try {
                g gVar = (g) sentryAndroidOptions.getSerializer().b(bufferedReader, g.class);
                bufferedReader.close();
                return gVar;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().k(r5.ERROR, th3, "Error reading entity from scope cache", new Object[0]);
            return null;
        }
    }

    @Override // io.sentry.n3
    public n3 i(boolean z) {
        E(Boolean.valueOf(z));
        return this;
    }

    @Override // io.sentry.n3
    public n3 j() {
        E(((ArrayDeque) this.x).removeLast());
        return this;
    }

    public int k(int i) {
        return ((Layout) this.x).getLineBottom(i);
    }

    @Override // io.sentry.n3
    public n3 l() {
        ((ArrayDeque) this.x).addLast(new HashMap());
        return this;
    }

    public int m() {
        return ((Layout) this.x).getLineCount();
    }

    public float o(int i) {
        Layout layout = (Layout) this.x;
        return (layout.getEllipsizedWidth() <= 0 || layout.getEllipsizedWidth() >= layout.getWidth()) ? layout.getLineRight(i) : layout.getEllipsizedWidth();
    }

    public void p(Comparable comparable, OutputStream outputStream) throws IOException {
        g gVar = (g) comparable;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, io.sentry.cache.g.f));
        try {
            ((io.sentry.cache.g) this.x).a.getSerializer().a(gVar, bufferedWriter);
            bufferedWriter.close();
        } catch (Throwable th) {
            try {
                bufferedWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.n3
    public n3 q(Number number) {
        E(number);
        return this;
    }

    public Integer r() {
        int i;
        Layout layout = (Layout) this.x;
        if (layout.getText() instanceof Spanned) {
            CharSequence text = layout.getText();
            text.getClass();
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, layout.getText().length(), ForegroundColorSpan.class);
            foregroundColorSpanArr.getClass();
            int i2 = Integer.MIN_VALUE;
            Integer numValueOf = null;
            for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
                CharSequence text2 = layout.getText();
                text2.getClass();
                int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
                CharSequence text3 = layout.getText();
                text3.getClass();
                int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
                if (spanStart != -1 && spanEnd != -1 && (i = spanEnd - spanStart) > i2) {
                    numValueOf = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                    i2 = i;
                }
            }
            if (numValueOf != null) {
                return Integer.valueOf(numValueOf.intValue() | (-16777216));
            }
        }
        return null;
    }

    public float t(int i) {
        Layout layout = (Layout) this.x;
        if (layout.getEllipsizedWidth() <= 0 || layout.getEllipsizedWidth() >= layout.getWidth()) {
            return layout.getLineLeft(i);
        }
        return 0.0f;
    }

    @Override // io.sentry.y0
    public io.sentry.protocol.w u(io.sentry.protocol.k kVar, l0 l0Var) {
        k4 k4Var = (k4) this.x;
        e1 e1Var = k4Var.f;
        io.sentry.protocol.w wVar = io.sentry.protocol.w.y;
        if (!k4Var.isEnabled()) {
            k4Var.l().getLogger().t(r5.WARNING, "Instance is disabled and this 'captureFeedback' call is a no-op.", new Object[0]);
            return wVar;
        }
        if (kVar.x.isEmpty()) {
            k4Var.l().getLogger().t(r5.WARNING, "captureFeedback called with empty message.", new Object[0]);
            return wVar;
        }
        try {
            return e1Var.F().f(kVar, l0Var, e1Var);
        } catch (Throwable th) {
            k4Var.l().getLogger().m(r5.ERROR, "Error while capturing feedback: " + kVar.x, th);
            return wVar;
        }
    }

    @Override // io.sentry.n3
    public /* bridge */ /* synthetic */ n3 v(ILogger iLogger, Object obj) {
        H(iLogger, obj);
        return this;
    }

    @Override // io.sentry.n3
    public n3 w(Boolean bool) {
        E(bool);
        return this;
    }

    public void x(io.sentry.android.core.z0 z0Var) {
        ((io.sentry.android.core.o0) this.x).getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 26 || i > 28) {
            return;
        }
        String callingPackage = z0Var.getCallingPackage();
        String packageName = z0Var.getContext().getPackageName();
        if (callingPackage == null || !callingPackage.equals(packageName)) {
            throw new SecurityException("Provider does not allow for granting of Uri permissions");
        }
    }

    @Override // io.sentry.n3
    public n3 y(String str) {
        ((ArrayDeque) this.x).add(str);
        return this;
    }

    public io.sentry.protocol.c z() {
        if (((io.sentry.protocol.c) this.x) == null) {
            this.x = new io.sentry.protocol.c();
        }
        return (io.sentry.protocol.c) this.x;
    }

    @Override // io.sentry.n3
    public n3 s() {
        return this;
    }

    @Override // io.sentry.n3
    public void g(boolean z) {
    }

    @Override // io.sentry.n3
    public void n(String str) {
    }

    public /* synthetic */ d(Object obj) {
        this.x = obj;
    }
}
