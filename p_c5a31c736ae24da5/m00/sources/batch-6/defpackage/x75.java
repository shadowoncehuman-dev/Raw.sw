package defpackage;

import android.view.MotionEvent;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.List;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-1d9d534dbe6d4aa5fcc39cd75f1c4f7e5b48e72142a4ff2bffee0d275048948d */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x75 extends ku1 {
    public static final d95 h = new d95(6);
    public MotionEvent a;
    public String b;
    public List d;
    public w75 e;
    public List f;
    public short c = (short) -1;
    public final Lazy g = ej2.A(fq3.z, new gf4(4, this));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (r3.equals("topPointerOut") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (r3.equals("topPointerCancel") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (r3.equals("topClick") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r3.equals("topPointerUp") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0043, code lost:
    
        if (r3.equals("topPointerOver") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r3.equals("topPointerMove") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        r0 = new java.util.ArrayList();
        r3 = r5.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        r1 = r3.getPointerCount();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r2 >= r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r0.add(b(r2));
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0069, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006a, code lost:
    
        a66.m("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0074, code lost:
    
        if (r3.equals("topPointerDown") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (r3.equals("topPointerLeave") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r3.equals("topPointerEnter") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0091, code lost:
    
        return hl0.S(b(r0));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List a() {
        /*
            r5 = this;
            android.view.MotionEvent r0 = r5.a
            r1 = 0
            java.lang.String r2 = "Required value was null."
            if (r0 == 0) goto L98
            int r0 = r0.getActionIndex()
            java.lang.String r3 = r5.b
            if (r3 == 0) goto L92
            int r4 = r3.hashCode()
            switch(r4) {
                case -1786514288: goto L80;
                case -1780335505: goto L77;
                case -1304584214: goto L6e;
                case -1304316135: goto L46;
                case -1304250340: goto L3d;
                case -1065042973: goto L34;
                case -992108237: goto L2b;
                case 383186882: goto L22;
                case 1343400710: goto L18;
                default: goto L16;
            }
        L16:
            goto L88
        L18:
            java.lang.String r2 = "topPointerOut"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L22:
            java.lang.String r0 = "topPointerCancel"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L2b:
            java.lang.String r2 = "topClick"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L34:
            java.lang.String r2 = "topPointerUp"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L3d:
            java.lang.String r2 = "topPointerOver"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L46:
            java.lang.String r0 = "topPointerMove"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L88
        L4f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.view.MotionEvent r3 = r5.a
            if (r3 == 0) goto L6a
            int r1 = r3.getPointerCount()
            r2 = 0
        L5d:
            if (r2 >= r1) goto L69
            com.facebook.react.bridge.WritableMap r3 = r5.b(r2)
            r0.add(r3)
            int r2 = r2 + 1
            goto L5d
        L69:
            return r0
        L6a:
            a66.m(r2)
            return r1
        L6e:
            java.lang.String r2 = "topPointerDown"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L77:
            java.lang.String r2 = "topPointerLeave"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
            goto L88
        L80:
            java.lang.String r2 = "topPointerEnter"
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L89
        L88:
            return r1
        L89:
            com.facebook.react.bridge.WritableMap r5 = r5.b(r0)
            java.util.List r5 = hl0.S(r5)
            return r5
        L92:
            java.lang.String r5 = "_eventName"
            t73.J(r5)
            throw r1
        L98:
            a66.m(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x75.a():java.util.List");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020c */
    /* JADX WARN: Code duplicated, block: B:102:0x020e */
    /* JADX WARN: Code duplicated, block: B:105:0x0215 */
    /* JADX WARN: Code duplicated, block: B:107:0x0219 */
    /* JADX WARN: Code duplicated, block: B:109:0x021d */
    /* JADX WARN: Code duplicated, block: B:44:0x016d */
    /* JADX WARN: Code duplicated, block: B:46:0x0171 */
    /* JADX WARN: Code duplicated, block: B:49:0x0176 */
    /* JADX WARN: Code duplicated, block: B:51:0x017a */
    /* JADX WARN: Code duplicated, block: B:53:0x017d */
    /* JADX WARN: Code duplicated, block: B:55:0x0180 */
    /* JADX WARN: Code duplicated, block: B:57:0x0184 */
    /* JADX WARN: Code duplicated, block: B:60:0x0189 */
    /* JADX WARN: Code duplicated, block: B:61:0x018b */
    /* JADX WARN: Code duplicated, block: B:62:0x018d */
    /* JADX WARN: Code duplicated, block: B:63:0x018f */
    /* JADX WARN: Code duplicated, block: B:66:0x0199 */
    /* JADX WARN: Code duplicated, block: B:68:0x019f */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1 */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7 */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1 */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7 */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9 */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4 */
    /* JADX WARN: Code duplicated, block: B:86:0x01d6 */
    /* JADX WARN: Code duplicated, block: B:89:0x01e7 */
    /* JADX WARN: Code duplicated, block: B:90:0x01e9 */
    /* JADX WARN: Code duplicated, block: B:93:0x01f3 */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5 */
    /* JADX WARN: Code duplicated, block: B:97:0x01ff */
    /* JADX WARN: Code duplicated, block: B:98:0x0201 */
    public final WritableMap b(int i) {
        String str;
        Object obj;
        MotionEvent motionEvent;
        int buttonState;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str2;
        String str3;
        String str4;
        double d;
        List list;
        int metaState;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        WritableMap writableMapCreateMap = Arguments.createMap();
        MotionEvent motionEvent2 = this.a;
        if (motionEvent2 == null) {
            a66.m("Required value was null.");
            return null;
        }
        int pointerId = motionEvent2.getPointerId(i);
        w75 w75Var = this.e;
        if (w75Var == null) {
            a66.m("Required value was null.");
            return null;
        }
        writableMapCreateMap.putDouble("pointerId", pointerId);
        int toolType = motionEvent2.getToolType(i);
        if (toolType == 1) {
            str = "touch";
        } else if (toolType != 2) {
            str = toolType != 3 ? "" : "mouse";
        } else {
            str = "pen";
        }
        writableMapCreateMap.putString("pointerType", str);
        String str5 = this.b;
        if (str5 == null) {
            t73.J("_eventName");
            throw null;
        }
        writableMapCreateMap.putBoolean("isPrimary", !t73.d(str5, "topClick") && (w75Var.i.contains(Integer.valueOf(pointerId)) || pointerId == w75Var.a));
        Object obj2 = w75Var.g.get(Integer.valueOf(pointerId));
        if (obj2 == null) {
            a66.m("Required value was null.");
            return null;
        }
        float[] fArr = (float[]) obj2;
        double dA = ak4.A(fArr[0]);
        double dA2 = ak4.A(fArr[1]);
        writableMapCreateMap.putDouble("clientX", dA);
        writableMapCreateMap.putDouble("clientY", dA2);
        Object obj3 = w75Var.h.get(Integer.valueOf(pointerId));
        if (obj3 == null) {
            a66.m("Required value was null.");
            return null;
        }
        float[] fArr2 = (float[]) obj3;
        double dA3 = ak4.A(fArr2[0]);
        double dA4 = ak4.A(fArr2[1]);
        writableMapCreateMap.putDouble("screenX", dA3);
        writableMapCreateMap.putDouble("screenY", dA4);
        writableMapCreateMap.putDouble("x", dA);
        writableMapCreateMap.putDouble("y", dA2);
        writableMapCreateMap.putDouble("pageX", dA);
        writableMapCreateMap.putDouble("pageY", dA2);
        Object obj4 = w75Var.e.get(Integer.valueOf(pointerId));
        if (obj4 == null) {
            a66.m("Required value was null.");
            return null;
        }
        float[] fArr3 = (float[]) obj4;
        writableMapCreateMap.putDouble("offsetX", ak4.A(fArr3[0]));
        writableMapCreateMap.putDouble("offsetY", ak4.A(fArr3[1]));
        writableMapCreateMap.putInt("target", getViewTag());
        writableMapCreateMap.putDouble("timestamp", getTimestampMs());
        writableMapCreateMap.putInt("detail", 0);
        writableMapCreateMap.putDouble("tiltX", 0.0d);
        writableMapCreateMap.putDouble("tiltY", 0.0d);
        writableMapCreateMap.putInt("twist", 0);
        if (!str.equals("mouse")) {
            String str6 = this.b;
            if (str6 == null) {
                t73.J("_eventName");
                throw null;
            }
            obj = "topClick";
            if (!t73.d(str6, obj)) {
                motionEvent = motionEvent2;
                double dA5 = ak4.A(motionEvent.getTouchMajor(i));
                writableMapCreateMap.putDouble("width", dA5);
                writableMapCreateMap.putDouble("height", dA5);
            }
            buttonState = motionEvent.getButtonState();
            i2 = w75Var.c;
            if ("touch".equals(str)) {
                i3 = i2 ^ buttonState;
                i4 = -1;
                if (i3 == 0) {
                    i5 = 1;
                    if (i3 != 1) {
                        i6 = 2;
                        if (i3 != 2) {
                            i6 = 4;
                            if (i3 != 4) {
                                i4 = 1;
                            } else if (i3 != 8) {
                                i4 = 3;
                            } else if (i3 == 16) {
                                i4 = i6;
                            }
                        } else {
                            i4 = i6;
                        }
                    } else {
                        i4 = 0;
                    }
                }
                writableMapCreateMap.putInt("button", i4);
                str2 = this.b;
                if (str2 != null) {
                    t73.J("_eventName");
                    throw null;
                }
                if (yh7.y(str2)) {
                    buttonState = 0;
                } else if ("touch".equals(str)) {
                    buttonState = i5;
                }
                writableMapCreateMap.putInt("buttons", buttonState);
                str3 = this.b;
                if (str3 != null) {
                    t73.J("_eventName");
                    throw null;
                }
                if (t73.d(str3, obj)) {
                    d = 0.0d;
                } else {
                    str4 = this.b;
                    if (str4 != null) {
                        t73.J("_eventName");
                        throw null;
                    }
                    if (yh7.y(str4) && buttonState != 0) {
                        d = 0.5d;
                    } else {
                        d = 0.0d;
                    }
                }
                writableMapCreateMap.putDouble("pressure", d);
                writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
                list = this.f;
                if (list != null) {
                    writableMapCreateMap.putArray("hitPathForEventListener", Arguments.makeNativeArray(list));
                }
                metaState = motionEvent.getMetaState();
                if ((metaState & 4096) != 0) {
                    z = i5;
                } else {
                    z = false;
                }
                writableMapCreateMap.putBoolean("ctrlKey", z);
                if ((metaState & 1) != 0) {
                    z2 = i5;
                } else {
                    z2 = false;
                }
                writableMapCreateMap.putBoolean("shiftKey", z2);
                if ((metaState & 2) != 0) {
                    z3 = i5;
                } else {
                    z3 = false;
                }
                writableMapCreateMap.putBoolean("altKey", z3);
                if ((metaState & 65536) != 0) {
                    z4 = i5;
                } else {
                    z4 = false;
                }
                writableMapCreateMap.putBoolean("metaKey", z4);
                return writableMapCreateMap;
            }
            i4 = 0;
            i5 = 1;
            writableMapCreateMap.putInt("button", i4);
            str2 = this.b;
            if (str2 != null) {
                t73.J("_eventName");
                throw null;
            }
            if (yh7.y(str2)) {
                buttonState = 0;
            } else if ("touch".equals(str)) {
                buttonState = i5;
            }
            writableMapCreateMap.putInt("buttons", buttonState);
            str3 = this.b;
            if (str3 != null) {
                t73.J("_eventName");
                throw null;
            }
            if (t73.d(str3, obj)) {
                str4 = this.b;
                if (str4 != null) {
                    t73.J("_eventName");
                    throw null;
                }
                if (yh7.y(str4)) {
                    d = 0.0d;
                } else {
                    d = 0.5d;
                }
            } else {
                d = 0.0d;
            }
            writableMapCreateMap.putDouble("pressure", d);
            writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
            list = this.f;
            if (list != null) {
                writableMapCreateMap.putArray("hitPathForEventListener", Arguments.makeNativeArray(list));
            }
            metaState = motionEvent.getMetaState();
            if ((metaState & 4096) != 0) {
                z = i5;
            } else {
                z = false;
            }
            writableMapCreateMap.putBoolean("ctrlKey", z);
            if ((metaState & 1) != 0) {
                z2 = i5;
            } else {
                z2 = false;
            }
            writableMapCreateMap.putBoolean("shiftKey", z2);
            if ((metaState & 2) != 0) {
                z3 = i5;
            } else {
                z3 = false;
            }
            writableMapCreateMap.putBoolean("altKey", z3);
            if ((metaState & 65536) != 0) {
                z4 = i5;
            } else {
                z4 = false;
            }
            writableMapCreateMap.putBoolean("metaKey", z4);
            return writableMapCreateMap;
        }
        obj = "topClick";
        motionEvent = motionEvent2;
        writableMapCreateMap.putDouble("width", 1.0d);
        writableMapCreateMap.putDouble("height", 1.0d);
        buttonState = motionEvent.getButtonState();
        i2 = w75Var.c;
        if ("touch".equals(str)) {
            i3 = i2 ^ buttonState;
            i4 = -1;
            if (i3 == 0) {
                i5 = 1;
                if (i3 != 1) {
                    i6 = 2;
                    if (i3 != 2) {
                        i6 = 4;
                        if (i3 != 4) {
                            i4 = 1;
                        } else if (i3 != 8) {
                            i4 = 3;
                        } else if (i3 == 16) {
                            i4 = i6;
                        }
                    } else {
                        i4 = i6;
                    }
                } else {
                    i4 = 0;
                }
            }
            writableMapCreateMap.putInt("button", i4);
            str2 = this.b;
            if (str2 != null) {
                t73.J("_eventName");
                throw null;
            }
            if (yh7.y(str2)) {
                buttonState = 0;
            } else if ("touch".equals(str)) {
                buttonState = i5;
            }
            writableMapCreateMap.putInt("buttons", buttonState);
            str3 = this.b;
            if (str3 != null) {
                t73.J("_eventName");
                throw null;
            }
            if (t73.d(str3, obj)) {
                str4 = this.b;
                if (str4 != null) {
                    t73.J("_eventName");
                    throw null;
                }
                if (yh7.y(str4)) {
                    d = 0.0d;
                } else {
                    d = 0.5d;
                }
            } else {
                d = 0.0d;
            }
            writableMapCreateMap.putDouble("pressure", d);
            writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
            list = this.f;
            if (list != null) {
                writableMapCreateMap.putArray("hitPathForEventListener", Arguments.makeNativeArray(list));
            }
            metaState = motionEvent.getMetaState();
            if ((metaState & 4096) != 0) {
                z = i5;
            } else {
                z = false;
            }
            writableMapCreateMap.putBoolean("ctrlKey", z);
            if ((metaState & 1) != 0) {
                z2 = i5;
            } else {
                z2 = false;
            }
            writableMapCreateMap.putBoolean("shiftKey", z2);
            if ((metaState & 2) != 0) {
                z3 = i5;
            } else {
                z3 = false;
            }
            writableMapCreateMap.putBoolean("altKey", z3);
            if ((metaState & 65536) != 0) {
                z4 = i5;
            } else {
                z4 = false;
            }
            writableMapCreateMap.putBoolean("metaKey", z4);
            return writableMapCreateMap;
        }
        i4 = 0;
        i5 = 1;
        writableMapCreateMap.putInt("button", i4);
        str2 = this.b;
        if (str2 != null) {
            t73.J("_eventName");
            throw null;
        }
        if (yh7.y(str2)) {
            buttonState = 0;
        } else if ("touch".equals(str)) {
            buttonState = i5;
        }
        writableMapCreateMap.putInt("buttons", buttonState);
        str3 = this.b;
        if (str3 != null) {
            t73.J("_eventName");
            throw null;
        }
        if (t73.d(str3, obj)) {
            str4 = this.b;
            if (str4 != null) {
                t73.J("_eventName");
                throw null;
            }
            if (yh7.y(str4)) {
                d = 0.0d;
            } else {
                d = 0.5d;
            }
        } else {
            d = 0.0d;
        }
        writableMapCreateMap.putDouble("pressure", d);
        writableMapCreateMap.putDouble("tangentialPressure", 0.0d);
        list = this.f;
        if (list != null) {
            writableMapCreateMap.putArray("hitPathForEventListener", Arguments.makeNativeArray(list));
        }
        metaState = motionEvent.getMetaState();
        if ((metaState & 4096) != 0) {
            z = i5;
        } else {
            z = false;
        }
        writableMapCreateMap.putBoolean("ctrlKey", z);
        if ((metaState & 1) != 0) {
            z2 = i5;
        } else {
            z2 = false;
        }
        writableMapCreateMap.putBoolean("shiftKey", z2);
        if ((metaState & 2) != 0) {
            z3 = i5;
        } else {
            z3 = false;
        }
        writableMapCreateMap.putBoolean("altKey", z3);
        if ((metaState & 65536) != 0) {
            z4 = i5;
        } else {
            z4 = false;
        }
        writableMapCreateMap.putBoolean("metaKey", z4);
        return writableMapCreateMap;
    }

    public final void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.getClass();
        if (this.a == null) {
            ReactSoftExceptionLogger.logSoftException("x75", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.d == null) {
            this.d = a();
        }
        List<WritableMap> list = this.d;
        if (list == null) {
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z) {
                writableMapCopy = writableMapCopy.copy();
            }
            int viewTag = getViewTag();
            String str = this.b;
            if (str == null) {
                t73.J("_eventName");
                throw null;
            }
            rCTEventEmitter.receiveEvent(viewTag, str, writableMapCopy);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5 */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7 */
    public final void dispatchModern(RCTModernEventEmitter rCTModernEventEmitter) {
        int i;
        rCTModernEventEmitter.getClass();
        if (this.a == null) {
            ReactSoftExceptionLogger.logSoftException("x75", new IllegalStateException("Cannot dispatch a Pointer that has no MotionEvent; the PointerEvent has been recycled"));
            return;
        }
        if (this.d == null) {
            this.d = a();
        }
        List<WritableMap> list = this.d;
        if (list == null) {
            return;
        }
        if (list == null) {
            a66.m("Required value was null.");
            return;
        }
        boolean z = list.size() > 1;
        for (WritableMap writableMapCopy : list) {
            if (z) {
                writableMapCopy = writableMapCopy.copy();
            }
            WritableMap writableMap = writableMapCopy;
            int surfaceId = getSurfaceId();
            int viewTag = getViewTag();
            String str = this.b;
            if (str == null) {
                t73.J("_eventName");
                throw null;
            }
            short s = this.c;
            boolean z2 = s != -1;
            if (str == null) {
                t73.J("_eventName");
                throw null;
            }
            switch (str) {
                case "topPointerEnter":
                case "topPointerLeave":
                    i = 4;
                    break;
                case "topPointerDown":
                    i = 3;
                    break;
                case "topPointerMove":
                case "topPointerOver":
                    i = 4;
                    break;
                case "topPointerUp":
                case "topPointerCancel":
                    i = 3;
                    break;
                case "topPointerOut":
                    i = 4;
                    break;
                default:
                    i = 2;
                    break;
            }
            rCTModernEventEmitter.receiveEvent(surfaceId, viewTag, str, z2, s, writableMap, i, getTimestampMs());
        }
    }

    public final short getCoalescingKey() {
        return this.c;
    }

    public final gu1 getEventAnimationDriverMatchSpec() {
        return (gu1) this.g.getValue();
    }

    public final String getEventName() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        t73.J("_eventName");
        throw null;
    }

    public final void onDispose() {
        this.e = null;
        this.d = null;
        MotionEvent motionEvent = this.a;
        if (motionEvent != null) {
            motionEvent.recycle();
        }
        this.a = null;
        try {
            h.c(this);
        } catch (IllegalStateException e) {
            ReactSoftExceptionLogger.logSoftException("x75", e);
        }
    }
}
