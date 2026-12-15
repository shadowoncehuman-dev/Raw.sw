package defpackage;

import android.media.AudioRecord;
import expo.modules.audio.AudioStream;
import expo.modules.audio.AudioStreamEncoding;
import expo.modules.audio.AudioStreamOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wp extends i47 implements dk2 {
    public final /* synthetic */ int x = 1;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(rt0 rt0Var, bq bqVar) {
        super(3, rt0Var);
        this.z = bqVar;
    }

    public final Object g(Object obj, Object obj2, Object obj3) {
        switch (this.x) {
            case 0:
                wp wpVar = new wp((rt0) obj3, (bq) this.z);
                wpVar.y = (Object[]) obj2;
                return wpVar.invokeSuspend(Unit.INSTANCE);
            default:
                wp wpVar2 = new wp(3, (rt0) obj3);
                wpVar2.y = (yn6) obj;
                wpVar2.z = (ii4) obj2;
                return wpVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object invokeSuspend(Object obj) throws wr, ur {
        Integer numValueOf;
        int iIntValue;
        nt0 nt0Var;
        int i = 0;
        switch (this.x) {
            case 0:
                Object[] objArr = (Object[]) this.y;
                tn2.C(obj);
                AudioStream audioStream = (AudioStream) objArr[0];
                bq.a((bq) this.z);
                if (!audioStream.G) {
                    AudioStreamOptions audioStreamOptions = audioStream.z;
                    int i2 = audioStreamOptions.getChannels() == 2 ? 12 : 16;
                    boolean z = audioStreamOptions.getEncoding() == AudioStreamEncoding.INT16;
                    int i3 = z ? 2 : 4;
                    int minBufferSize = AudioRecord.getMinBufferSize(audioStreamOptions.getSampleRate(), i2, i3);
                    if (minBufferSize == -2 || minBufferSize == -1) {
                        int[] iArr = ej2.b;
                        while (true) {
                            if (i < 5) {
                                int i4 = iArr[i];
                                if (AudioRecord.getMinBufferSize(i4, i2, i3) > 0) {
                                    numValueOf = Integer.valueOf(i4);
                                } else {
                                    i++;
                                }
                            } else {
                                numValueOf = null;
                            }
                        }
                        if (numValueOf == null) {
                            int sampleRate = audioStreamOptions.getSampleRate();
                            int channels = audioStreamOptions.getChannels();
                            AudioStreamEncoding encoding = audioStreamOptions.getEncoding();
                            StringBuilder sbN = dr0.n(sampleRate, "No supported audio configuration found for this device. The requested sample rate (", channels, " Hz), channel count (", "), and encoding (");
                            sbN.append(encoding);
                            sbN.append(") are not supported by the hardware. Try reducing channels to 1 or changing the encoding to 'int16'.");
                            throw new wr(sbN.toString(), null);
                        }
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = audioStreamOptions.getSampleRate();
                    }
                    int i5 = iIntValue;
                    int minBufferSize2 = AudioRecord.getMinBufferSize(i5, i2, i3);
                    int i6 = z ? 2 : 4;
                    int i7 = audioStreamOptions.getChannels() == 2 ? 2 : 1;
                    int i8 = (((i5 * i7) * i6) * 100) / 1000;
                    int iMax = Math.max(minBufferSize2, i8);
                    n36 n36Var = new n36(i5, i7, i2, i3, i6, iMax, i8);
                    int i9 = i7;
                    AudioRecord audioRecord = new AudioRecord(1, i5, i2, i3, iMax);
                    if (audioRecord.getState() != 1) {
                        audioRecord.release();
                        throw new ur("Failed to initialize AudioRecord. Ensure microphone permission is granted by calling requestRecordingPermissionsAsync() before starting the stream. If the permission is already granted, another app or AudioRecorder may be holding the microphone.", null);
                    }
                    try {
                        audioRecord.startRecording();
                        audioStream.E = i5;
                        audioStream.F = i9;
                        audioStream.B = audioRecord;
                        audioStream.H = System.nanoTime();
                        audioStream.G = true;
                        mh mhVarU0 = audioStream.u0();
                        if (mhVarU0 != null && (nt0Var = mhVarU0.h) != null) {
                            qj8.q(nt0Var, null, null, new aq(1, null, audioStream), 3);
                        }
                        audioStream.C = qj8.q(audioStream.D, null, null, new ar(n36Var, audioStream, audioRecord, null), 3);
                    } catch (IllegalStateException unused) {
                        audioRecord.release();
                        throw new ur("Failed to start the audio stream. The microphone is likely held by another app or by the system", null);
                    }
                }
                return Unit.INSTANCE;
            default:
                tn2.C(obj);
                yn6 yn6Var = (yn6) this.y;
                ii4 ii4Var = (ii4) this.z;
                Set setKeySet = ii4Var.a().keySet();
                ArrayList arrayList = new ArrayList(il0.j0(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((da5) it.next()).a);
                }
                Map<String, ?> all = yn6Var.a.getAll();
                all.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Set set = yn6Var.b;
                    if (set != null ? set.contains(key) : true) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(y14.Q(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key2 = entry2.getKey();
                    Object value = entry2.getValue();
                    if (value instanceof Set) {
                        value = gl0.f1((Iterable) value);
                    }
                    linkedHashMap2.put(key2, value);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    if (!arrayList.contains((String) entry3.getKey())) {
                        linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                    }
                }
                ii4 ii4Var2 = new ii4(new LinkedHashMap(ii4Var.a()), false);
                for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                    String str = (String) entry4.getKey();
                    Object value2 = entry4.getValue();
                    if (value2 instanceof Boolean) {
                        str.getClass();
                        ii4Var2.d(new da5(str), value2);
                    } else if (value2 instanceof Float) {
                        str.getClass();
                        ii4Var2.d(new da5(str), value2);
                    } else if (value2 instanceof Integer) {
                        str.getClass();
                        ii4Var2.d(new da5(str), value2);
                    } else if (value2 instanceof Long) {
                        str.getClass();
                        ii4Var2.d(new da5(str), value2);
                    } else if (value2 instanceof String) {
                        str.getClass();
                        ii4Var2.d(new da5(str), value2);
                    } else if (value2 instanceof Set) {
                        str.getClass();
                        ii4Var2.d(new da5(str), (Set) value2);
                    }
                }
                return new ii4(new LinkedHashMap(ii4Var2.a()), true);
        }
    }

    public /* synthetic */ wp(int i, rt0 rt0Var) {
        super(i, rt0Var);
    }
}
