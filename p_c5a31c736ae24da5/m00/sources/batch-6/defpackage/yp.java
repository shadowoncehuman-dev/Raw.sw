package defpackage;

import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamFileFormat;
import expo.modules.audio.AudioStreamFileRecordingOptions;
import expo.modules.audio.AudioStreamFileRecordingStartResult;
import expo.modules.audio.RecordingDirectory;
import java.io.File;
import java.net.URL;
import java.util.Locale;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class yp extends i47 implements dk2 {
    public /* synthetic */ Object[] x;
    public final /* synthetic */ ih0 y;
    public final /* synthetic */ bq z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(rt0 rt0Var, ih0 ih0Var, bq bqVar) {
        super(3, rt0Var);
        this.y = ih0Var;
        this.z = bqVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        yp ypVar = new yp((rt0) obj3, this.y, this.z);
        ypVar.x = (Object[]) obj2;
        return ypVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) throws pr {
        File fileC;
        File file;
        URL url;
        Object[] objArr = this.x;
        tn2.C(obj);
        Object obj2 = objArr[0];
        AudioStreamFileRecordingOptions audioStreamFileRecordingOptions = (AudioStreamFileRecordingOptions) objArr[1];
        AudioStream audioStream = (AudioStream) obj2;
        if (audioStreamFileRecordingOptions == null) {
            audioStreamFileRecordingOptions = new AudioStreamFileRecordingOptions();
        }
        AudioStreamFileFormat format = audioStreamFileRecordingOptions.getFormat();
        URL uri = audioStreamFileRecordingOptions.getUri();
        if (uri != null) {
            String lowerCase = k82.L(new File(uri.toURI())).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!lowerCase.equals(format.getFileExtension())) {
                throw new pr(bv0.j(dr0.o("The URI '", new File(uri.toURI()).getName(), "' has extension '.", lowerCase, "' but the chosen format is '"), format.getValue(), "'. Change the URI extension or the format to match."), null);
            }
            file = new File(uri.toURI());
        } else {
            RecordingDirectory directory = audioStreamFileRecordingOptions.getDirectory();
            if (directory == null) {
                directory = RecordingDirectory.CACHE;
            }
            int i = yo.b[directory.ordinal()];
            if (i == 1) {
                fileC = this.z.getAppContext().c();
            } else {
                if (i != 2) {
                    c82.b();
                    return null;
                }
                fileC = this.z.getAppContext().h();
            }
            File file2 = new File(fileC, "AudioStream");
            file2.mkdirs();
            file = new File(file2, "stream-" + UUID.randomUUID() + "." + format.getFileExtension());
        }
        AudioStreamFileRecordingStartResult audioStreamFileRecordingStartResult = new AudioStreamFileRecordingStartResult();
        audioStream.getClass();
        format.getClass();
        synchronized (audioStream.J) {
            if (audioStream.I != null) {
                throw new pr("A file recording is already in progress. Each stream supports one file recording at a time. Call stopFileRecordingAsync() before starting another.", null);
            }
            if (!audioStream.G) {
                throw new pr("The stream must be running to start file recording. Call start() before startFileRecordingAsync().", null);
            }
            File file3 = file;
            audioStream.I = new tr(file3, format, audioStream.E, audioStream.F, audioStream.z.getEncoding());
            url = file3.toURI().toURL();
        }
        url.getClass();
        audioStreamFileRecordingStartResult.setUri(url);
        return audioStreamFileRecordingStartResult;
    }
}
