package com.facebook.react.devsupport;

import android.os.Handler;
import defpackage.c7;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e implements CxxInspectorPackagerConnection.IWebSocket {
    public static final /* synthetic */ int C = 0;
    public final Object A;
    public final c7 B;
    public final bw5 x;
    public final Handler y;
    public final ArrayDeque z;

    public e(bw5 bw5Var, Handler handler) {
        handler.getClass();
        this.x = bw5Var;
        this.y = handler;
        this.z = new ArrayDeque();
        this.A = new Object();
        this.B = new c7(9, this);
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.A) {
            this.y.removeCallbacks(this.B);
            this.z.clear();
            this.x.b(1000, "End of session");
        }
    }

    public final void e() {
        Pair pair;
        String str;
        long j;
        synchronized (this.A) {
            do {
                try {
                    if (!this.z.isEmpty() && (pair = (Pair) this.z.peek()) != null) {
                        str = (String) pair.x;
                        int iIntValue = ((Number) pair.y).intValue();
                        bw5 bw5Var = this.x;
                        synchronized (bw5Var) {
                            j = bw5Var.p;
                        }
                        if (j + ((long) iIntValue) <= CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
                            this.z.poll();
                        } else {
                            g12.a("e", "Scheduled a task to drain messages queue.");
                            Handler handler = this.y;
                            c7 c7Var = this.B;
                            handler.removeCallbacks(c7Var);
                            handler.postDelayed(c7Var, 100L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } while (this.x.h(str));
            this.y.removeCallbacks(this.B);
            this.z.clear();
        }
    }

    @Override // com.facebook.react.devsupport.CxxInspectorPackagerConnection.IWebSocket
    public final void send(ByteBuffer byteBuffer) {
        long j;
        byteBuffer.getClass();
        synchronized (this.A) {
            try {
                int iCapacity = byteBuffer.capacity();
                String string = StandardCharsets.UTF_8.decode(byteBuffer).toString();
                string.getClass();
                bw5 bw5Var = this.x;
                synchronized (bw5Var) {
                    j = bw5Var.p;
                }
                if (j + ((long) iCapacity) > CxxInspectorPackagerConnection.MAX_QUEUE_SIZE) {
                    g12.a("e", "Reached queue size limit. Queueing the message.");
                    this.z.offer(new Pair(string, Integer.valueOf(iCapacity)));
                    g12.a("e", "Scheduled a task to drain messages queue.");
                    Handler handler = this.y;
                    c7 c7Var = this.B;
                    handler.removeCallbacks(c7Var);
                    handler.postDelayed(c7Var, 100L);
                } else if (this.z.isEmpty()) {
                    this.x.h(string);
                } else {
                    this.z.offer(new Pair(string, Integer.valueOf(iCapacity)));
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
