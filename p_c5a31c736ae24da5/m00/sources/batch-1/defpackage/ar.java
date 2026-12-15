package defpackage;

import android.media.AudioRecord;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.TiffUtil;
import expo.modules.audio.AudioRecorder;
import expo.modules.audio.AudioStream;
import expo.modules.crypto.CryptoModule;
import expo.modules.crypto.a;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import expo.modules.kotlin.types.Either;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class ar extends i47 implements Function2 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(nr1 nr1Var, String str, String str2, xc0 xc0Var, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 3;
        this.y = nr1Var;
        this.B = str;
        this.z = str2;
        this.A = xc0Var;
    }

    public final rt0 create(Object obj, rt0 rt0Var) {
        int i = this.x;
        Object obj2 = this.B;
        Object obj3 = this.A;
        Object obj4 = this.z;
        switch (i) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                return new ar((AudioRecorder) this.y, (vx5) obj4, (yx5) obj3, (String) obj2, rt0Var, 0);
            case 1:
                ar arVar = new ar((n36) obj4, (AudioStream) obj3, (AudioRecord) obj2, rt0Var);
                arVar.y = obj;
                return arVar;
            case 2:
                return new ar((CryptoModule) this.y, (qh1) obj4, (String) obj2, (a) obj3, rt0Var);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                return new ar((nr1) this.y, (String) obj2, (String) obj4, (xc0) obj3, rt0Var);
            case 4:
                return new ar((d72) this.y, (FileSystemFile) obj4, (Either) obj3, (WriteOptions) obj2, rt0Var, 4);
            default:
                return new ar((Function2) this.y, (ol7) obj4, (ol7) obj3, (xi6) obj2, rt0Var, 5);
        }
    }

    public final Object invoke(Object obj, Object obj2) {
        nv0 nv0Var = (nv0) obj;
        rt0 rt0Var = (rt0) obj2;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                break;
            case 1:
                break;
            case 2:
                break;
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                break;
            case 4:
                break;
        }
        return ((ar) create(nv0Var, rt0Var)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        nt0 nt0Var;
        CodedException unexpectedException;
        CodedException codedException;
        switch (this.x) {
            case JfifUtil.MARKER_ESCAPE_BYTE /* 0 */:
                tn2.C(obj);
                AudioRecorder audioRecorder = (AudioRecorder) this.y;
                Pair pair = new Pair("id", audioRecorder.G);
                Pair pair2 = new Pair("isFinished", Boolean.TRUE);
                vx5 vx5Var = (vx5) this.z;
                audioRecorder.m0("recordingStatusUpdate", x14.U(new Pair[]{pair, pair2, new Pair("hasError", Boolean.valueOf(vx5Var.x)), new Pair("error", ((yx5) this.A).x), new Pair("url", vx5Var.x ? null : (String) this.B)}));
                return Unit.INSTANCE;
            case 1:
                nv0 nv0Var = (nv0) this.y;
                tn2.C(obj);
                int i = ((n36) this.z).g;
                while (zj4.u(nv0Var)) {
                    AudioStream audioStream = (AudioStream) this.A;
                    if (!audioStream.G) {
                        return Unit.INSTANCE;
                    }
                    AudioRecord audioRecord = (AudioRecord) this.B;
                    n36 n36Var = (n36) this.z;
                    int i2 = n36Var.b;
                    int i3 = n36Var.a;
                    ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
                    int i4 = audioRecord.read(byteBufferOrder, i, 0);
                    if (i4 > 0) {
                        byteBufferOrder.getClass();
                        byteBufferOrder.limit(i4);
                        ByteBuffer byteBufferSlice = byteBufferOrder.slice();
                        byteBufferSlice.getClass();
                        byte[] bArr = new byte[i4];
                        ByteBuffer byteBufferDuplicate = byteBufferSlice.duplicate();
                        byteBufferDuplicate.position(0);
                        byteBufferDuplicate.get(bArr);
                        synchronized (audioStream.J) {
                            tr trVar = audioStream.I;
                            if (trVar != null) {
                                trVar.a(bArr);
                            }
                            break;
                        }
                        NativeArrayBuffer nativeArrayBuffer = new NativeArrayBuffer(byteBufferSlice);
                        double dNanoTime = (System.nanoTime() - audioStream.H) / 1.0E9d;
                        mh mhVarU0 = audioStream.u0();
                        if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                            qj8.q(nt0Var, null, null, new or(audioStream, nativeArrayBuffer, i3, i2, dNanoTime, null), 3);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 2:
                tn2.C(obj);
                return ((CryptoModule) this.y).digestString((qh1) this.z, (String) this.B, (a) this.A);
            case TiffUtil.TIFF_TYPE_SHORT /* 3 */:
                xc0 xc0Var = (xc0) this.A;
                tn2.C(obj);
                try {
                    int i5 = hj7.g;
                    nr1 nr1Var = (nr1) this.y;
                    hj7.M(nr1Var.i, nr1Var.b, (String) this.B, (String) this.z);
                    xc0Var.resumeWith(Unit.INSTANCE);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    if (e2 instanceof CodedException) {
                        codedException = (CodedException) e2;
                    } else {
                        if (e2 instanceof ok0) {
                            ok0 ok0Var = (ok0) e2;
                            unexpectedException = new CodedException("ERR_UNSPECIFIED_ANDROID_EXCEPTION", ok0Var.getMessage(), ok0Var.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(e2);
                        }
                        codedException = unexpectedException;
                    }
                    xc0Var.resumeWith(new z46(codedException));
                }
                return Unit.INSTANCE;
            case 4:
                tn2.C(obj);
                d72.a((d72) this.y, (FileSystemFile) this.z, (Either) this.A, (WriteOptions) this.B);
                return Unit.INSTANCE;
            default:
                xi6 xi6Var = (xi6) this.B;
                tn2.C(obj);
                try {
                    ((Function2) this.y).invoke((ol7) this.z, (ol7) this.A);
                    return Unit.INSTANCE;
                } finally {
                    xi6Var.c();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(n36 n36Var, AudioStream audioStream, AudioRecord audioRecord, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 1;
        this.z = n36Var;
        this.A = audioStream;
        this.B = audioRecord;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar(CryptoModule cryptoModule, qh1 qh1Var, String str, a aVar, rt0 rt0Var) {
        super(2, rt0Var);
        this.x = 2;
        this.y = cryptoModule;
        this.z = qh1Var;
        this.B = str;
        this.A = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar(Object obj, Object obj2, Object obj3, Object obj4, rt0 rt0Var, int i) {
        super(2, rt0Var);
        this.x = i;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }
}
