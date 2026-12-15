package com.swmansion.worklets.networking;

import defpackage.eu0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 92\u00020\u0001:\u00029:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#Je\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b%\u0010&J!\u0010)\u001a\u0004\u0018\u00010\u00042\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0004H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\fH\u0007¢\u0006\u0004\b+\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0012038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"},
    d2 = {"Lcom/swmansion/worklets/networking/Networking;", "", "<init>", "()V", "", "method", "url", "", "headerNames", "headerValues", "", "body", "", "timeoutMs", "", "withCredentials", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "listener", "Lya0;", "buildCall", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[BDZLcom/swmansion/worklets/networking/NetworkRequestListener;)Lya0;", "Lm46;", "response", "", "handleResponse", "(Lm46;Lcom/swmansion/worklets/networking/NetworkRequestListener;)V", "", "requestId", "cleanup", "(J)V", "call", "Ljava/io/IOException;", "e", "", "errorCode", "(JLya0;Ljava/io/IOException;)I", "requestIdAsDouble", "sendRequest", "(DLjava/lang/String;Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[BDZLcom/swmansion/worklets/networking/NetworkRequestListener;)V", "bytes", "label", "decodeText", "([BLjava/lang/String;)Ljava/lang/String;", "abortRequest", "(D)V", "Lyv4;", "mClient$delegate", "Lkotlin/Lazy;", "getMClient", "()Lyv4;", "mClient", "Ljava/util/concurrent/ConcurrentHashMap;", "mCalls", "Ljava/util/concurrent/ConcurrentHashMap;", "", "mAbortedIds", "Ljava/util/Set;", "Companion", "ProgressRequestBody", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Networking {
    public static final int ERROR_ABORTED = 2;
    public static final int ERROR_NETWORK = 0;
    public static final int ERROR_TIMEOUT = 1;
    private static final long PROGRESS_INTERVAL_MS = 50;
    private static final long READ_BUFFER_SIZE = 65536;
    private final Set<Long> mAbortedIds;
    private static final Set<String> METHODS_REQUIRING_BODY = zk.z0(new String[]{"POST", "PUT", "PATCH"});

    /* JADX INFO: renamed from: mClient$delegate, reason: from kotlin metadata */
    private final Lazy mClient = new z47(new uk3(8));
    private final ConcurrentHashMap<Long, ya0> mCalls = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swmansion/worklets/networking/Networking$ProgressRequestBody;", "Lk26;", "", "body", "Lt94;", "contentType", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "listener", "<init>", "([BLt94;Lcom/swmansion/worklets/networking/NetworkRequestListener;)V", "()Lt94;", "", "contentLength", "()J", "Lp60;", "sink", "", "writeTo", "(Lp60;)V", "[B", "Lt94;", "Lcom/swmansion/worklets/networking/NetworkRequestListener;", "react-native-worklets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ProgressRequestBody extends k26 {
        private final byte[] body;
        private final t94 contentType;
        private final NetworkRequestListener listener;

        public ProgressRequestBody(byte[] bArr, t94 t94Var, NetworkRequestListener networkRequestListener) {
            bArr.getClass();
            networkRequestListener.getClass();
            this.body = bArr;
            this.contentType = t94Var;
            this.listener = networkRequestListener;
        }

        public long contentLength() {
            return this.body.length;
        }

        /* JADX INFO: renamed from: contentType, reason: from getter */
        public t94 getContentType() {
            return this.contentType;
        }

        public void writeTo(final p60 sink) {
            sink.getClass();
            final xx5 xx5Var = new xx5();
            final xx5 xx5Var2 = new xx5();
            final long length = this.body.length;
            lv5 lv5Var = new lv5(new if2(sink) { // from class: com.swmansion.worklets.networking.Networking$ProgressRequestBody$writeTo$countingSink$1
                public void write(v50 source, long byteCount) {
                    source.getClass();
                    super.write(source, byteCount);
                    xx5Var.x += byteCount;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (xx5Var.x == length || jCurrentTimeMillis - xx5Var2.x >= 50) {
                        xx5Var2.x = jCurrentTimeMillis;
                        this.listener.onUploadProgress(xx5Var.x, length);
                    }
                }
            });
            lv5Var.write(this.body);
            lv5Var.flush();
            if (xx5Var.x == 0) {
                this.listener.onUploadProgress(0L, 0L);
            }
        }
    }

    public Networking() {
        Set<Long> setNewSetFromMap = Collections.newSetFromMap(new ConcurrentHashMap());
        setNewSetFromMap.getClass();
        this.mAbortedIds = setNewSetFromMap;
    }

    private final ya0 buildCall(String method, String url, String[] headerNames, String[] headerValues, byte[] body, double timeoutMs, boolean withCredentials, NetworkRequestListener listener) {
        nc1 nc1Var = new nc1(5);
        nc1Var.r(url);
        int length = headerNames.length;
        ProgressRequestBody progressRequestBody = null;
        t94 t94VarM = null;
        for (int i = 0; i < length; i++) {
            nc1Var.a(headerNames[i], headerValues[i]);
            if (u17.b0(headerNames[i], "content-type", true)) {
                Pattern pattern = t94.d;
                String str = headerValues[i];
                str.getClass();
                try {
                    t94VarM = ej2.m(str);
                } catch (IllegalArgumentException unused) {
                    t94VarM = null;
                }
            }
        }
        if (body != null) {
            progressRequestBody = new ProgressRequestBody(body, t94VarM, listener);
        } else {
            Set<String> set = METHODS_REQUIRING_BODY;
            String upperCase = method.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (set.contains(upperCase)) {
                progressRequestBody = new ProgressRequestBody(new byte[0], t94VarM, listener);
            }
        }
        nc1Var.m(method, progressRequestBody);
        xv4 xv4VarA = getMClient().a();
        long j = timeoutMs > 0.0d ? (long) timeoutMs : 0L;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        xv4VarA.x = rq7.b(j, timeUnit);
        if (!withCredentials) {
            xv4VarA.j = du0.e;
        }
        return new qv5(new yv4(xv4VarA), nc1Var.c(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cleanup(long requestId) {
        this.mCalls.remove(Long.valueOf(requestId));
        this.mAbortedIds.remove(Long.valueOf(requestId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int errorCode(long requestId, ya0 call, IOException e) {
        if (this.mAbortedIds.contains(Long.valueOf(requestId))) {
            return 2;
        }
        if (e instanceof InterruptedIOException) {
            return 1;
        }
        return ((qv5) call).M ? 2 : 0;
    }

    private final yv4 getMClient() {
        return (yv4) this.mClient.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResponse(m46 response, NetworkRequestListener listener) {
        fr2 fr2Var = response.C;
        int size = fr2Var.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = fr2Var.b(i);
        }
        int size2 = fr2Var.size();
        String[] strArr2 = new String[size2];
        for (int i2 = 0; i2 < size2; i2++) {
            strArr2[i2] = fr2Var.f(i2);
        }
        listener.onResponse(response.A, response.z, strArr, strArr2, ((jv2) response.x.y).i);
        o46 o46Var = response.D;
        if (o46Var == null) {
            listener.onComplete(new byte[0]);
            return;
        }
        long jQ = o46Var.q();
        q60 q60VarB = o46Var.B();
        v50 v50Var = new v50();
        long j = 0;
        while (q60VarB.read(v50Var, READ_BUFFER_SIZE) != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j >= PROGRESS_INTERVAL_MS) {
                listener.onDownloadProgress(v50Var.y, jQ);
                j = jCurrentTimeMillis;
            }
        }
        listener.onComplete(v50Var.Z(v50Var.y));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yv4 mClient_delegate$lambda$0() {
        yv4 yv4VarA = zv4.a();
        du0 du0Var = yv4VarA.G;
        eu0 eu0Var = du0Var instanceof eu0 ? (eu0) du0Var : null;
        if (eu0Var != null) {
            ((qn5) eu0Var).x = new jm4(new ze2());
        }
        return yv4VarA;
    }

    public final void abortRequest(double requestIdAsDouble) {
        long j = (long) requestIdAsDouble;
        this.mAbortedIds.add(Long.valueOf(j));
        ya0 ya0Var = this.mCalls.get(Long.valueOf(j));
        if (ya0Var != null) {
            ((qv5) ya0Var).cancel();
        }
    }

    public final String decodeText(byte[] bytes, String label) {
        bytes.getClass();
        label.getClass();
        try {
            Charset charsetForName = Charset.forName(label);
            charsetForName.getClass();
            return new String(bytes, charsetForName);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final void sendRequest(double requestIdAsDouble, String method, String url, String[] headerNames, String[] headerValues, byte[] body, double timeoutMs, boolean withCredentials, final NetworkRequestListener listener) {
        method.getClass();
        url.getClass();
        headerNames.getClass();
        headerValues.getClass();
        listener.getClass();
        final long j = (long) requestIdAsDouble;
        try {
            ya0 ya0VarBuildCall = buildCall(method, url, headerNames, headerValues, body, timeoutMs, withCredentials, listener);
            this.mCalls.put(Long.valueOf(j), ya0VarBuildCall);
            if (this.mAbortedIds.contains(Long.valueOf(j))) {
                ((qv5) ya0VarBuildCall).cancel();
            }
            ((qv5) ya0VarBuildCall).d(new jb0() { // from class: com.swmansion.worklets.networking.Networking.sendRequest.1
                public void onFailure(ya0 call, IOException e) {
                    call.getClass();
                    e.getClass();
                    int iErrorCode = Networking.this.errorCode(j, call, e);
                    Networking.this.cleanup(j);
                    NetworkRequestListener networkRequestListener = listener;
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    networkRequestListener.onError(iErrorCode, message);
                }

                public void onResponse(ya0 call, m46 response) {
                    call.getClass();
                    response.getClass();
                    try {
                        try {
                            Networking.this.handleResponse(response, listener);
                            response.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                qj8.f(response, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            NetworkRequestListener networkRequestListener = listener;
                            int iErrorCode = th3 instanceof IOException ? Networking.this.errorCode(j, call, th3) : 0;
                            String message = th3.getMessage();
                            if (message == null) {
                                message = th3.getClass().getSimpleName();
                            }
                            networkRequestListener.onError(iErrorCode, message);
                        } finally {
                            Networking.this.cleanup(j);
                        }
                    }
                }
            });
        } catch (Exception e) {
            cleanup(j);
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            listener.onError(0, message);
        }
    }
}
