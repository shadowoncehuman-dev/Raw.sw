package defpackage;

import com.facebook.react.bridge.ModuleSpec;
import com.swmansion.worklets.networking.Networking;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class uk3 implements pj2 {
    public final /* synthetic */ int x;

    public /* synthetic */ uk3(int i) {
        this.x = i;
    }

    public final Object invoke() {
        int i = 0;
        switch (this.x) {
            case 0:
                return x14.U(new Pair[]{new Pair(29, "KeyA"), new Pair(30, "KeyB"), new Pair(31, "KeyC"), new Pair(32, "KeyD"), new Pair(33, "KeyE"), new Pair(34, "KeyF"), new Pair(35, "KeyG"), new Pair(36, "KeyH"), new Pair(37, "KeyI"), new Pair(38, "KeyJ"), new Pair(39, "KeyK"), new Pair(40, "KeyL"), new Pair(41, "KeyM"), new Pair(42, "KeyN"), new Pair(43, "KeyO"), new Pair(44, "KeyP"), new Pair(45, "KeyQ"), new Pair(46, "KeyR"), new Pair(47, "KeyS"), new Pair(48, "KeyT"), new Pair(49, "KeyU"), new Pair(50, "KeyV"), new Pair(51, "KeyW"), new Pair(52, "KeyX"), new Pair(53, "KeyY"), new Pair(54, "KeyZ"), new Pair(7, "Digit0"), new Pair(8, "Digit1"), new Pair(9, "Digit2"), new Pair(10, "Digit3"), new Pair(11, "Digit4"), new Pair(12, "Digit5"), new Pair(13, "Digit6"), new Pair(14, "Digit7"), new Pair(15, "Digit8"), new Pair(16, "Digit9"), new Pair(66, "Enter"), new Pair(62, "Space"), new Pair(61, "Tab"), new Pair(67, "Backspace"), new Pair(111, "Escape"), new Pair(59, "ShiftLeft"), new Pair(60, "ShiftRight"), new Pair(113, "ControlLeft"), new Pair(114, "ControlRight"), new Pair(57, "AltLeft"), new Pair(58, "AltRight"), new Pair(117, "MetaLeft"), new Pair(118, "MetaRight"), new Pair(19, "ArrowUp"), new Pair(20, "ArrowDown"), new Pair(21, "ArrowLeft"), new Pair(22, "ArrowRight"), new Pair(23, "Enter")});
            case 1:
                return x14.U(new Pair[]{new Pair(66, "Enter"), new Pair(23, "Enter"), new Pair(62, " "), new Pair(61, "Tab"), new Pair(67, "Backspace"), new Pair(111, "Escape"), new Pair(59, "Shift"), new Pair(60, "Shift"), new Pair(113, "Control"), new Pair(114, "Control"), new Pair(57, "Alt"), new Pair(58, "Alt"), new Pair(117, "Meta"), new Pair(118, "Meta"), new Pair(19, "ArrowUp"), new Pair(20, "ArrowDown"), new Pair(21, "ArrowLeft"), new Pair(22, "ArrowRight")});
            case 2:
                String[] iSOCountries = Locale.getISOCountries();
                iSOCountries.getClass();
                int iQ = y14.Q(iSOCountries.length);
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                int length = iSOCountries.length;
                while (i < length) {
                    Locale localeBuild = new Locale.Builder().setRegion(iSOCountries[i]).build();
                    String iSO3Country = localeBuild.getISO3Country();
                    iSO3Country.getClass();
                    String upperCase = iSO3Country.toUpperCase(localeBuild);
                    upperCase.getClass();
                    linkedHashMap.put(upperCase, localeBuild);
                    i++;
                }
                return linkedHashMap;
            case 3:
                String[] iSOLanguages = Locale.getISOLanguages();
                iSOLanguages.getClass();
                int iQ2 = y14.Q(iSOLanguages.length);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                int length2 = iSOLanguages.length;
                while (i < length2) {
                    Locale localeBuild2 = new Locale.Builder().setLanguage(iSOLanguages[i]).build();
                    linkedHashMap2.put(localeBuild2.getISO3Language(), localeBuild2);
                    i++;
                }
                return linkedHashMap2;
            case 4:
                return Unit.INSTANCE;
            case 5:
                return new es3(g17.a);
            case 6:
                try {
                    return zq2.class.getMethod("setHasChildPressedStateDelay", Boolean.class);
                } catch (ReflectiveOperationException unused) {
                    return null;
                }
            case 7:
                return new gn4(in4.f);
            case 8:
                return Networking.a();
            case 9:
                return new hk(vr4.a);
            case 10:
                return new hk(ot4.a);
            case 11:
                return new hk(yr4.a);
            case 12:
                return new hk(vr4.a);
            case 13:
                return new hk(ct4.a);
            case 14:
                return new hk(vr4.a);
            case 15:
                return new hk(bs4.a);
            case 16:
                return new hk(lt4.a);
            case 17:
                return new hk(rt4.a);
            case 18:
                return new hk(ks4.a);
            case 19:
                return new hk(ts4.a);
            case 20:
                return new hk(xt4.a);
            case 21:
                return new hk(vr4.a);
            case 22:
                return new hk(au4.a);
            case 23:
                return new hk(vr4.a);
            case 24:
                return new hk(ft4.a);
            case 25:
                return er1.x;
            case 26:
                w17 w17Var = w17.u;
                pj6[] pj6VarArr = new pj6[0];
                if (m17.s0("kotlin.Unit")) {
                    p70.s("Blank serial names are prohibited");
                    return null;
                }
                if ((w17Var == w17.r ? 1 : 0) == 0) {
                    ci0 ci0Var = new ci0("kotlin.Unit");
                    return new rj6("kotlin.Unit", w17Var, ci0Var.b.size(), zk.x0(pj6VarArr), ci0Var);
                }
                p70.s("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                return null;
            case 27:
                return new hk(g17.a);
            case 28:
                return q23.i(new ArrayList(0));
            default:
                ModuleSpec.Companion companion = ModuleSpec.Companion;
                return x14.U(new Pair[]{new Pair("RNGestureHandlerRootView", companion.viewManagerSpec(new jf4(16))), new Pair("RNGestureHandlerButton", companion.viewManagerSpec(new jf4(17))), new Pair("RNGestureHandlerDetector", companion.viewManagerSpec(new jf4(18)))});
        }
    }

    public /* synthetic */ uk3(int i, Object obj) {
        this.x = i;
    }
}
