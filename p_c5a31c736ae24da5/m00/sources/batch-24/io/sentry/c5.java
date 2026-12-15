package io.sentry;

import io.github.expo.kolibri.binary.BinaryTag;
import io.github.expo.modules.v2.types.CppType;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class c5 implements Callable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ m1 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ c5(a aVar, long j, m1 m1Var, ILogger iLogger) {
        this.d = aVar;
        this.b = j;
        this.c = m1Var;
        this.e = iLogger;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws io.sentry.exception.c {
        int i = this.a;
        m1 m1Var = this.c;
        Object obj = this.e;
        long j = this.b;
        Object obj2 = this.d;
        switch (i) {
            case BinaryTag.BOOLEAN /* 0 */:
                a aVar = (a) obj2;
                ILogger iLogger = (ILogger) obj;
                byte[] bArrB = aVar.a;
                String str = aVar.d;
                if (bArrB == null) {
                    io.sentry.protocol.j0 j0Var = aVar.b;
                    if (j0Var != null) {
                        bArrB = io.sentry.util.e.b(m1Var, iLogger, j0Var);
                        if (bArrB != null) {
                            f5.a(bArrB.length, str, j);
                        }
                        throw new io.sentry.exception.c(dr0.j("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                    }
                    Callable callable = aVar.c;
                    if (callable != null && (bArrB = (byte[]) callable.call()) != null) {
                        f5.a(bArrB.length, str, j);
                    }
                    throw new io.sentry.exception.c(dr0.j("Couldn't attach the attachment ", str, ".\nPlease check that either bytes, serializable, path or provider is set."));
                }
                f5.a(bArrB.length, str, j);
                return bArrB;
            default:
                File file = (File) obj2;
                v3 v3Var = (v3) obj;
                if (!file.exists()) {
                    throw new io.sentry.exception.c(dr0.j("Dropping profiling trace data, because the file '", file.getName(), "' doesn't exists"));
                }
                String strH = io.sentry.config.a.h(io.sentry.util.c.q(j, file.getPath()));
                if (strH.isEmpty()) {
                    throw new io.sentry.exception.c("Profiling trace file is empty");
                }
                v3Var.Y = strH;
                try {
                    v3Var.I = (List) v3Var.y.call();
                    break;
                } catch (Throwable unused) {
                }
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f5.d), CppType.USES_BUFFER);
                            try {
                                m1Var.a(v3Var, bufferedWriter);
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                bufferedWriter.close();
                                byteArrayOutputStream.close();
                                file.delete();
                                return byteArray;
                            } catch (Throwable th) {
                                try {
                                    bufferedWriter.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (IOException e) {
                        throw new io.sentry.exception.c("Failed to serialize profiling trace data\n" + e.getMessage());
                    }
                } catch (Throwable th5) {
                    file.delete();
                    throw th5;
                }
        }
    }

    public /* synthetic */ c5(File file, long j, v3 v3Var, m1 m1Var) {
        this.d = file;
        this.b = j;
        this.e = v3Var;
        this.c = m1Var;
    }
}
