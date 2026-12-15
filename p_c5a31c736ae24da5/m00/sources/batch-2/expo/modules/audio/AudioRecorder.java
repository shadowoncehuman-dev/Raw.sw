package expo.modules.audio;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import defpackage.cr;
import defpackage.dr0;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/audio/AudioRecorder;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/media/MediaRecorder$OnErrorListener;", "Landroid/media/MediaRecorder$OnInfoListener;", "expo-audio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AudioRecorder extends SharedObject implements MediaRecorder.OnErrorListener, MediaRecorder.OnInfoListener {
    public final RecordingOptions A;
    public String B;
    public final boolean C;
    public long D;
    public boolean E;
    public MediaRecorder F;
    public final String G;
    public long H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ny6 L;
    public Long M;
    public boolean N;
    public final fr O;
    public final Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecorder(Context context, mh mhVar, RecordingOptions recordingOptions) {
        super(mhVar.b);
        mhVar.getClass();
        recordingOptions.getClass();
        this.z = context;
        this.A = recordingOptions;
        this.C = recordingOptions.isMeteringEnabled();
        this.G = dr0.e();
        this.O = new fr(mhVar, new WeakReference(this));
    }

    public final String D0() {
        Uri uriFromFile;
        String str = this.B;
        if (str == null || (uriFromFile = Uri.fromFile(new File(str))) == null) {
            return null;
        }
        return uriFromFile.toString();
    }

    public final long E0() {
        long j = this.D;
        return this.I ? (System.currentTimeMillis() - this.H) + j : j;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017 */
    public final Bundle F0(AudioManager audioManager) throws xg1, qm2 {
        AudioDeviceInfo audioDeviceInfoF;
        audioManager.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            throw new qm2("Getting current audio input is not supported on devices running Android version lower than Android 9.0", null);
        }
        if (this.I) {
            try {
                MediaRecorder mediaRecorder = this.F;
                if (mediaRecorder != null) {
                    audioDeviceInfoF = l5.f(mediaRecorder);
                } else {
                    audioDeviceInfoF = null;
                }
            } catch (Exception unused) {
            }
        } else {
            audioDeviceInfoF = null;
        }
        if (audioDeviceInfoF == null) {
            MediaRecorder mediaRecorder2 = this.F;
            audioDeviceInfoF = mediaRecorder2 != null ? l5.x(mediaRecorder2) : null;
        }
        if (audioDeviceInfoF == null) {
            a3 a3VarP = ua1.p(audioManager.getDevices(1));
            while (a3VarP.hasNext()) {
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) a3VarP.next();
                if (audioDeviceInfo.getType() == 15) {
                    MediaRecorder mediaRecorder3 = this.F;
                    if (mediaRecorder3 != null) {
                        l5.l(mediaRecorder3, audioDeviceInfo);
                    }
                    audioDeviceInfoF = audioDeviceInfo;
                    break;
                }
            }
        }
        if (audioDeviceInfoF != null) {
            return u53.r(audioDeviceInfoF);
        }
        throw new xg1("Cannot get current input, AudioDeviceInfo not found.", null);
    }

    public final void G0() {
        this.K = false;
        ny6 ny6Var = this.L;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        this.L = null;
        MediaRecorder mediaRecorder = this.F;
        if (mediaRecorder != null) {
            mediaRecorder.pause();
        }
        this.D = E0();
        this.I = false;
        this.J = true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v13, types: [android.media.MediaRecorder] */
    /* JADX WARN: Type inference failed for: r9v15 */
    public final Object H0(RecordingOptions recordingOptions, tt0 tt0Var) throws Exception {
        yq yqVar;
        Exception e;
        File fileC;
        if (tt0Var instanceof yq) {
            yqVar = (yq) tt0Var;
            int i = yqVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                yqVar.A = i - Integer.MIN_VALUE;
            } else {
                yqVar = new yq(this, tt0Var);
            }
        } else {
            yqVar = new yq(this, tt0Var);
        }
        Object obj = yqVar.y;
        int i2 = yqVar.A;
        try {
            if (i2 == 0) {
                tn2.C(obj);
                if (this.F == null && !this.E && !this.I) {
                    RecordingOptions recordingOptions2 = recordingOptions;
                    if (!this.J) {
                        if (recordingOptions == 0) {
                            recordingOptions2 = this.A;
                        }
                        String fileName = recordingOptions2.getFileName();
                        if (fileName == null || fileName.length() <= 0) {
                            fileName = null;
                        }
                        if (fileName != null && (m17.k0(fileName, '/') || m17.k0(fileName, '\\') || m17.j0(fileName, "..", false))) {
                            throw new m83(dr0.j("Invalid recording file name '", fileName, "': must not contain '/', '\\', or '..'"), null);
                        }
                        if (fileName == null) {
                            fileName = "recording-" + UUID.randomUUID();
                        }
                        String strT = dr0.t(fileName, recordingOptions2.getExtension());
                        RecordingDirectory directory = recordingOptions2.getDirectory();
                        if (directory == null) {
                            directory = RecordingDirectory.CACHE;
                        }
                        int i3 = xq.a[directory.ordinal()];
                        if (i3 == 1) {
                            mh mhVarU0 = u0();
                            if (mhVarU0 == null) {
                                throw new qv1();
                            }
                            fileC = mhVarU0.c();
                        } else {
                            if (i3 != 2) {
                                c82.b();
                                return null;
                            }
                            mh mhVarU1 = u0();
                            if (mhVarU1 == null) {
                                throw new qv1();
                            }
                            fileC = mhVarU1.h();
                        }
                        File file = new File(fileC, "Audio");
                        try {
                            if (!file.isDirectory() && !file.mkdirs()) {
                                throw new IOException("Couldn't create directory '" + file + "'");
                            }
                        } catch (IOException unused) {
                        }
                        String absolutePath = new File(file, strT).getAbsolutePath();
                        absolutePath.getClass();
                        MediaRecorder mediaRecorder = new MediaRecorder();
                        try {
                            K0(mediaRecorder, recordingOptions2, absolutePath);
                            this.F = mediaRecorder;
                            try {
                                if (this.N) {
                                    fr frVar = this.O;
                                    yqVar.x = mediaRecorder;
                                    yqVar.A = 1;
                                    Object objH = frVar.h(yqVar);
                                    ov0 ov0Var = ov0.x;
                                    if (objH == ov0Var) {
                                        return ov0Var;
                                    }
                                }
                                recordingOptions = mediaRecorder;
                            } catch (Exception e2) {
                                e = e2;
                                recordingOptions = mediaRecorder;
                                recordingOptions.release();
                                this.F = null;
                                this.E = false;
                                CodedException codedException = e instanceof CodedException ? (CodedException) e : null;
                                if (codedException != null) {
                                    throw codedException;
                                }
                                throw new cr("Failed to prepare the AudioRecorder", e);
                            }
                        } catch (Exception e3) {
                            mediaRecorder.release();
                            throw e3;
                        }
                    }
                }
                throw new br("AudioRecorder has already been prepared. Stop or release the current session before preparing again.", null);
            }
            if (i2 != 1) {
                a66.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MediaRecorder mediaRecorder2 = yqVar.x;
            tn2.C(obj);
            recordingOptions = mediaRecorder2;
            recordingOptions.prepare();
            this.E = true;
            return Unit.INSTANCE;
        } catch (Exception e4) {
            e = e4;
        }
    }

    public final void I0() throws gr {
        nt0 nt0Var;
        Long l;
        this.K = false;
        if (this.N) {
            this.O.getClass();
            throw new gr("The service connection is not bound, but `allowsBackgroundRecording` is set to `true`", 0);
        }
        if (this.J && (l = this.M) != null) {
            if (this.D >= l.longValue()) {
                L0();
                return;
            }
        }
        boolean z = this.J;
        MediaRecorder mediaRecorder = this.F;
        if (z) {
            if (mediaRecorder != null) {
                mediaRecorder.resume();
            }
        } else if (mediaRecorder != null) {
            mediaRecorder.start();
        }
        this.H = System.currentTimeMillis();
        this.I = true;
        this.J = false;
        ny6 ny6Var = this.L;
        ny6 ny6VarQ = null;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        Long l2 = this.M;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            mh mhVarU0 = u0();
            if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                ny6VarQ = qj8.q(nt0Var, null, null, new zq(jLongValue, this, null), 3);
            }
        }
        this.L = ny6VarQ;
    }

    public final void J0(Double d, Double d2) throws gr {
        ny6 ny6Var = this.L;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        this.L = null;
        if (d2 != null) {
            this.M = Long.valueOf((long) (d2.doubleValue() * 1000.0d));
        } else if (!this.J || d != null) {
            this.M = null;
        }
        I0();
    }

    public final void K0(MediaRecorder mediaRecorder, RecordingOptions recordingOptions, String str) {
        if (lq7.n(this.z, "android.permission.RECORD_AUDIO") == 0) {
            RecordingSource audioSource = recordingOptions.getAudioSource();
            mediaRecorder.setAudioSource(audioSource != null ? audioSource.toAudioSource() : 1);
            if (recordingOptions.getOutputFormat() != null) {
                mediaRecorder.setOutputFormat(recordingOptions.getOutputFormat().toMediaOutputFormat());
            } else {
                mediaRecorder.setOutputFormat(0);
            }
            if (recordingOptions.getAudioEncoder() != null) {
                mediaRecorder.setAudioEncoder(recordingOptions.getAudioEncoder().toMediaEncoding());
            } else {
                mediaRecorder.setAudioEncoder(0);
            }
            Double sampleRate = recordingOptions.getSampleRate();
            if (sampleRate != null) {
                mediaRecorder.setAudioSamplingRate((int) sampleRate.doubleValue());
            }
            Double numberOfChannels = recordingOptions.getNumberOfChannels();
            if (numberOfChannels != null) {
                mediaRecorder.setAudioChannels((int) numberOfChannels.doubleValue());
            }
            Double bitRate = recordingOptions.getBitRate();
            if (bitRate != null) {
                mediaRecorder.setAudioEncodingBitRate((int) bitRate.doubleValue());
            }
            Integer maxFileSize = recordingOptions.getMaxFileSize();
            if (maxFileSize != null) {
                mediaRecorder.setMaxFileSize(maxFileSize.intValue());
            }
            this.B = str;
            mediaRecorder.setOnErrorListener(this);
            mediaRecorder.setOnInfoListener(this);
            mediaRecorder.setOutputFile(str);
            this.E = false;
        }
    }

    public final Bundle L0() {
        long jE0;
        nt0 nt0Var;
        String strD0 = D0();
        vx5 vx5Var = new vx5();
        yx5 yx5Var = new yx5();
        if (this.N) {
            this.O.getClass();
        }
        try {
            try {
                MediaRecorder mediaRecorder = this.F;
                if (mediaRecorder != null) {
                    mediaRecorder.stop();
                }
                jE0 = E0();
            } catch (RuntimeException e) {
                vx5Var.x = true;
                String localizedMessage = e.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Failed to stop recording";
                }
                yx5Var.x = localizedMessage;
                jE0 = E0();
            }
            reset();
            Bundle bundle = new Bundle();
            bundle.putBoolean("canRecord", false);
            bundle.putBoolean("isRecording", false);
            bundle.putLong("durationMillis", jE0);
            if (!vx5Var.x && strD0 != null) {
                bundle.putString("url", strD0);
            }
            mh mhVarU0 = u0();
            if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                qj8.q(nt0Var, null, null, new ar(this, vx5Var, yx5Var, strD0, null, 0), 3);
            }
            return bundle;
        } catch (Throwable th) {
            reset();
            throw th;
        }
    }

    @Override // android.media.MediaRecorder.OnErrorListener
    public final void onError(MediaRecorder mediaRecorder, int i, int i2) {
        String str = "An unknown recording error occurred";
        if (i != 1 && i == 100) {
            str = "The media server has crashed";
        }
        Boolean bool = Boolean.TRUE;
        m0("recordingStatusUpdate", x14.U(new Pair[]{new Pair("isFinished", bool), new Pair("hasError", bool), new Pair("error", str), new Pair("url", null)}));
    }

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        if (i == 801) {
            String strD0 = D0();
            if (this.N) {
                fr frVar = this.O;
                frVar.getClass();
                frVar.g();
            }
            try {
                MediaRecorder mediaRecorder2 = this.F;
                if (mediaRecorder2 != null) {
                    mediaRecorder2.stop();
                }
            } catch (RuntimeException unused) {
            } finally {
                reset();
            }
            Boolean bool = Boolean.TRUE;
            m0("recordingStatusUpdate", x14.U(new Pair[]{new Pair("isFinished", bool), new Pair("hasError", bool), new Pair("error", null), new Pair("url", strD0)}));
        }
    }

    public final void reset() {
        ny6 ny6Var = this.L;
        if (ny6Var != null) {
            ny6Var.i(null);
        }
        this.L = null;
        MediaRecorder mediaRecorder = this.F;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        this.F = null;
        this.I = false;
        this.J = false;
        this.D = 0L;
        this.M = null;
        this.H = 0L;
        this.E = false;
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    public final void x0() {
        fr frVar = this.O;
        frVar.B = true;
        frVar.i();
        if (this.N) {
            this.O.getClass();
            this.O.g();
            this.O.i();
        }
        reset();
    }
}
