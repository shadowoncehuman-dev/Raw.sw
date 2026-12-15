package defpackage;

import androidx.media3.exoplayer.ExoPlayer;
import expo.modules.audio.AudioPlaylist;
import expo.modules.audio.AudioSource;
import expo.modules.audio.BaseAudioPlayer;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class lp implements pj2 {
    public final Object A;
    public final /* synthetic */ int x;
    public final Object y;
    public final int z;

    public lp(AudioPlaylist audioPlaylist, AudioSource audioSource, int i) {
        this.x = 0;
        this.y = audioPlaylist;
        this.A = audioSource;
        this.z = i;
    }

    public final Object invoke() {
        bp bpVar;
        y54 y54Var;
        int i = this.x;
        Object obj = this.A;
        int i2 = this.z;
        Object obj2 = this.y;
        switch (i) {
            case 0:
                AudioPlaylist audioPlaylist = (AudioPlaylist) obj2;
                AudioSource audioSource = (AudioSource) obj;
                audioPlaylist.getClass();
                audioSource.getClass();
                if (i2 >= 0 && i2 <= audioPlaylist.R0() && (bpVar = audioPlaylist.W) != null && (y54Var = (y54) bpVar.invoke(audioSource)) != null) {
                    audioPlaylist.Q.add(i2, audioSource);
                    wx1 wx1Var = (wx1) ((ExoPlayer) ((SharedRef) audioPlaylist).z);
                    wx1Var.getClass();
                    wx1Var.W(i2, e33.o(y54Var));
                    audioPlaylist.N0(y14.R(new Pair("trackCount", Integer.valueOf(audioPlaylist.R0()))));
                }
                return Unit.INSTANCE;
            case 1:
                AudioPlaylist audioPlaylist2 = (AudioPlaylist) obj2;
                if (i2 < 0) {
                    audioPlaylist2.getClass();
                } else if (i2 < audioPlaylist2.R0()) {
                    audioPlaylist2.Q.remove(i2);
                    ((wx1) ((ExoPlayer) ((SharedRef) audioPlaylist2).z)).L(i2);
                    audioPlaylist2.N0(y14.R(new Pair("trackCount", Integer.valueOf(audioPlaylist2.R0()))));
                }
                if (audioPlaylist2.R0() == 0) {
                    ((BaseAudioPlayer) audioPlaylist2).E = false;
                    ((bq) obj).m();
                }
                return Unit.INSTANCE;
            default:
                hk3 hk3Var = (hk3) obj2;
                Lazy lazy = (Lazy) obj;
                gz5 gz5Var = hk3Var.y;
                Type type = gz5Var != null ? (Type) gz5Var.invoke() : null;
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    componentType.getClass();
                    return componentType;
                }
                if (type instanceof GenericArrayType) {
                    if (i2 != 0) {
                        c82.t(hk3Var, "Array type has been queried for a non-0th argument: ");
                        return null;
                    }
                    Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                    genericComponentType.getClass();
                    return genericComponentType;
                }
                if (!(type instanceof ParameterizedType)) {
                    c82.t(hk3Var, "Non-generic type has been queried for arguments: ");
                    return null;
                }
                Type type2 = (Type) ((List) lazy.getValue()).get(i2);
                if (!(type2 instanceof WildcardType)) {
                    return type2;
                }
                WildcardType wildcardType = (WildcardType) type2;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                lowerBounds.getClass();
                Type type3 = (Type) zk.e0(lowerBounds);
                if (type3 == null) {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    upperBounds.getClass();
                    type3 = (Type) zk.d0(upperBounds);
                }
                Type type4 = type3;
                type4.getClass();
                return type4;
        }
    }

    public /* synthetic */ lp(Object obj, int i, Object obj2, int i2) {
        this.x = i2;
        this.y = obj;
        this.z = i;
        this.A = obj2;
    }
}
