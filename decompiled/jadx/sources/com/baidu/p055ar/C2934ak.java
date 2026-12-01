package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.MotionEvent;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: renamed from: com.baidu.ar.ak */
/* JADX INFO: loaded from: classes.dex */
public class C2934ak {

    /* JADX INFO: renamed from: gH */
    private b f14014gH;

    /* JADX INFO: renamed from: gR */
    private e f14024gR;

    /* JADX INFO: renamed from: gS */
    private e f14025gS;

    /* JADX INFO: renamed from: gT */
    private e f14026gT;

    /* JADX INFO: renamed from: gU */
    private e f14027gU;

    /* JADX INFO: renamed from: gI */
    private boolean f14015gI = true;

    /* JADX INFO: renamed from: gJ */
    private boolean f14016gJ = false;

    /* JADX INFO: renamed from: gK */
    private boolean f14017gK = false;
    private boolean isScreenOrientationLandscape = false;

    /* JADX INFO: renamed from: gL */
    private int f14018gL = 0;

    /* JADX INFO: renamed from: gM */
    private int f14019gM = 0;

    /* JADX INFO: renamed from: gN */
    private c f14020gN = c.EStatSingFingerCandidate;

    /* JADX INFO: renamed from: gO */
    private e f14021gO = null;

    /* JADX INFO: renamed from: gP */
    private Map<Integer, Vector<Float>> f14022gP = new HashMap();

    /* JADX INFO: renamed from: gQ */
    private boolean f14023gQ = true;

    /* JADX INFO: renamed from: gV */
    private double f14028gV = -1.0d;

    /* JADX INFO: renamed from: gW */
    private boolean f14029gW = true;

    /* JADX INFO: renamed from: gX */
    private boolean f14030gX = false;

    /* JADX INFO: renamed from: gY */
    private d f14031gY = d.ESWIPE_RIGHT;

    /* JADX INFO: renamed from: gG */
    private C2935al f14013gG = new C2935al();

    /* JADX INFO: renamed from: com.baidu.ar.ak$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: gZ */
        static final /* synthetic */ int[] f14032gZ;

        static {
            int[] iArr = new int[c.values().length];
            f14032gZ = iArr;
            try {
                iArr[c.EStatSingFingerCandidate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14032gZ[c.EStatTwoFingersCandidate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14032gZ[c.EStatScroll.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14032gZ[c.EStatSwipe.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14032gZ[c.EStatTwoFingersScroll.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14032gZ[c.EStatPinchAndUnpinch.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14032gZ[c.EStatTwoFingersRotate.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14032gZ[c.EStatLongPress.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14032gZ[c.EScrollAfterLongPress.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f14032gZ[c.EStatPinch.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f14032gZ[c.EStatUnPinch.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f14032gZ[c.EStatUnknown.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$a */
    public enum a {
        EGESTURE_CLICK,
        EGESTURE_DOUBLE_CLICK,
        EGESTURE_LONG_PRESS,
        EGESTURE_SWIPE,
        EGESTURE_SINGLE_FINGER_SCROLL,
        EGESTURE_TWO_FINGER_SCROLL,
        EGESTURE_TWO_FINGER_PINCH,
        EGESTURE_TWO_FINGER_UNPINCH,
        EGESTURE_TWO_FINGER_ROTATE,
        EGESTURE_CLEAR
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$b */
    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object obj;
            super.handleMessage(message);
            if (C2934ak.this.f14017gK) {
                return;
            }
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2 && (obj = message.obj) != null) {
                    e eVar = (e) obj;
                    C2934ak.this.m12921a(eVar.time, eVar.f14064id, eVar.f14065x, eVar.f14066y);
                    return;
                }
                return;
            }
            if (C2934ak.this.f14020gN == c.EStatSingFingerCandidate && C2934ak.this.f14023gQ) {
                C2934ak.this.f14020gN = c.EStatLongPress;
                C2934ak.this.m12935b(System.currentTimeMillis(), C2934ak.this.f14024gR.f14064id, C2934ak.this.f14024gR.f14065x, C2934ak.this.f14024gR.f14066y);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$c */
    public enum c {
        EStatSingFingerCandidate,
        EStatTwoFingersCandidate,
        EStatLongPress,
        EStatScroll,
        EStatSwipe,
        EStatTwoFingersScroll,
        EStatPinch,
        EStatUnPinch,
        EScrollAfterLongPress,
        EStatPinchAndUnpinch,
        EStatTwoFingersRotate,
        EStatUnknown
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$d */
    public enum d {
        ESWIPE_RIGHT,
        ESWIPE_LEFT,
        ESWIPE_UP,
        ESWIPE_DOWN
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$f */
    public enum f {
        ETOUCH_BEGIN,
        ETOUCH_MOVE,
        ETOUCH_END,
        ETOUCH_CANCEL
    }

    public C2934ak(Looper looper) {
        AnonymousClass1 anonymousClass1 = null;
        this.f14024gR = new e(this, anonymousClass1);
        this.f14025gS = new e(this, anonymousClass1);
        this.f14026gT = new e(this, anonymousClass1);
        this.f14027gU = new e(this, anonymousClass1);
        this.f14014gH = new b(looper);
        onResume();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:40:0x0114  */
    /* JADX INFO: renamed from: a */
    private void m12927a(MotionEvent motionEvent) {
        int i10;
        int iOrdinal;
        float f10;
        float f11;
        float f12;
        if (motionEvent.getPointerCount() <= 0) {
            return;
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        float x10 = motionEvent.getX(actionIndex);
        float y10 = motionEvent.getY(actionIndex);
        long eventTime = motionEvent.getEventTime();
        float pressure = motionEvent.getPressure(actionIndex);
        float fFloatValue = LlmConfig.TEMPERATURE_MIN;
        float fFloatValue2 = LlmConfig.TEMPERATURE_MIN;
        if (actionMasked == 0) {
            i10 = pointerId;
            Vector<Float> vector = new Vector<>(2);
            vector.add(Float.valueOf(x10));
            vector.add(Float.valueOf(y10));
            this.f14022gP.put(Integer.valueOf(i10), vector);
            iOrdinal = f.ETOUCH_BEGIN.ordinal();
            f10 = x10;
        } else if (actionMasked == 1) {
            f10 = x10;
            i10 = pointerId;
            if (this.f14022gP.containsKey(Integer.valueOf(i10))) {
                Vector<Float> vector2 = this.f14022gP.get(Integer.valueOf(i10));
                float fFloatValue3 = f10 - vector2.elementAt(0).floatValue();
                float fFloatValue4 = y10 - vector2.elementAt(1).floatValue();
                this.f14022gP.remove(Integer.valueOf(i10));
                fFloatValue2 = fFloatValue4;
                fFloatValue = fFloatValue3;
            }
            iOrdinal = f.ETOUCH_END.ordinal();
        } else {
            if (actionMasked == 2) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i11 = 0; i11 < pointerCount; i11++) {
                    int pointerId2 = motionEvent.getPointerId(i11);
                    float x11 = motionEvent.getX(i11);
                    float y11 = motionEvent.getY(i11);
                    if (this.f14022gP.containsKey(Integer.valueOf(pointerId2))) {
                        Vector<Float> vector3 = this.f14022gP.get(Integer.valueOf(pointerId2));
                        float fFloatValue5 = x11 - vector3.firstElement().floatValue();
                        float fFloatValue6 = y11 - vector3.lastElement().floatValue();
                        vector3.setElementAt(Float.valueOf(x11), 0);
                        vector3.setElementAt(Float.valueOf(y11), 1);
                        f12 = fFloatValue5;
                        f11 = fFloatValue6;
                    } else {
                        f11 = LlmConfig.TEMPERATURE_MIN;
                        f12 = 0.0f;
                    }
                    if (Math.abs(f12) > 0.1f || Math.abs(f11) > 0.1f) {
                        m12919a(pointerId2, x11, y11, f12, f11, eventTime, f.ETOUCH_MOVE.ordinal(), motionEvent.getPressure(i11));
                    }
                }
                return;
            }
            if (actionMasked == 3) {
                if (this.f14022gP.containsKey(Integer.valueOf(pointerId))) {
                    Vector<Float> vector4 = this.f14022gP.get(Integer.valueOf(pointerId));
                    fFloatValue = x10 - vector4.elementAt(0).floatValue();
                    fFloatValue2 = y10 - vector4.elementAt(1).floatValue();
                    this.f14022gP.remove(Integer.valueOf(pointerId));
                }
                f10 = x10;
                iOrdinal = f.ETOUCH_CANCEL.ordinal();
                i10 = pointerId;
            } else if (actionMasked != 5) {
                if (actionMasked != 6) {
                    return;
                }
                f10 = x10;
                i10 = pointerId;
                if (this.f14022gP.containsKey(Integer.valueOf(i10))) {
                    Vector<Float> vector5 = this.f14022gP.get(Integer.valueOf(i10));
                    float fFloatValue7 = f10 - vector5.elementAt(0).floatValue();
                    float fFloatValue8 = y10 - vector5.elementAt(1).floatValue();
                    this.f14022gP.remove(Integer.valueOf(i10));
                    fFloatValue2 = fFloatValue8;
                    fFloatValue = fFloatValue7;
                }
                iOrdinal = f.ETOUCH_END.ordinal();
            } else {
                i10 = pointerId;
                Vector<Float> vector6 = new Vector<>(2);
                vector6.add(Float.valueOf(x10));
                vector6.add(Float.valueOf(y10));
                this.f14022gP.put(Integer.valueOf(i10), vector6);
                iOrdinal = f.ETOUCH_BEGIN.ordinal();
                f10 = x10;
            }
        }
        m12919a(i10, f10, y10, fFloatValue, fFloatValue2, eventTime, iOrdinal, pressure);
    }

    /* JADX INFO: renamed from: aR */
    private void m12931aR() {
        m12920a(a.EGESTURE_CLEAR.ordinal(), -1L, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: aS */
    private void m12932aS() {
        ARPEngine.getInstance().onGestureUpdateWithScaleFinish(a.EGESTURE_CLEAR.ordinal(), -1L, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, LlmConfig.TEMPERATURE_MIN, true);
    }

    /* JADX INFO: renamed from: aT */
    private void m12933aT() {
        if (this.f14014gH.hasMessages(2)) {
            this.f14014gH.removeMessages(2);
            e eVar = this.f14021gO;
            if (eVar != null) {
                m12921a(eVar.time, eVar.f14064id, eVar.f14065x, eVar.f14066y);
                this.f14021gO = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12936b(MotionEvent motionEvent) {
        switch (AnonymousClass1.f14032gZ[this.f14020gN.ordinal()]) {
            case 1:
                m12938c(motionEvent);
                break;
            case 2:
                m12945h(motionEvent);
                break;
            case 3:
                m12946i(motionEvent);
                break;
            case 4:
                m12947j(motionEvent);
                break;
            case 5:
                m12948k(motionEvent);
                break;
            case 6:
                m12949l(motionEvent);
                break;
            case 7:
                m12950m(motionEvent);
                break;
            case 8:
                m12951n(motionEvent);
                break;
            case 9:
                m12952o(motionEvent);
                break;
            case 10:
            case 11:
            case 12:
                m12953p(motionEvent);
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m12938c(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m12941d(motionEvent);
            return;
        }
        if (actionMasked == 1) {
            m12943f(motionEvent);
        } else if (actionMasked == 2) {
            m12942e(motionEvent);
        } else {
            if (actionMasked != 5) {
                return;
            }
            m12944g(motionEvent);
        }
    }

    private void clearStatus() {
        this.f14020gN = c.EStatSingFingerCandidate;
        this.f14023gQ = true;
        this.f14028gV = -1.0d;
        this.f14014gH.removeMessages(1);
        if (this.f14014gH.hasMessages(2)) {
            return;
        }
        m12931aR();
    }

    /* JADX INFO: renamed from: d */
    private void m12941d(MotionEvent motionEvent) {
        e eVar;
        this.f14024gR.m12965a(motionEvent, motionEvent.getActionIndex());
        m12928a(this.f14024gR, this.f14025gS);
        Log.d("ARPTouchInput", "touchDownInSingleFingerCandidate() mFirstFingerTouch = " + this.f14024gR.toString());
        if (this.f14014gH.hasMessages(2) && (eVar = this.f14021gO) != null) {
            float f10 = eVar.f14065x;
            float f11 = eVar.f14066y;
            e eVar2 = this.f14024gR;
            if (m12916a(f10, f11, eVar2.f14065x, eVar2.f14066y) > 100.0d) {
                m12933aT();
            }
        }
        this.f14014gH.sendEmptyMessageDelayed(1, 600L);
    }

    /* JADX INFO: renamed from: e */
    private void m12942e(MotionEvent motionEvent) {
        e eVar = this.f14024gR;
        double dM12916a = m12916a(eVar.f14065x, eVar.f14066y, motionEvent.getX(), motionEvent.getY());
        Log.d("ARPTouchInput", "touchMoveInSingleFingerCandidate() distance = " + dM12916a);
        if (dM12916a < 20.0d) {
            if (motionEvent.getEventTime() - motionEvent.getDownTime() > 600) {
                this.f14020gN = c.EStatLongPress;
                m12935b(motionEvent.getDownTime(), this.f14024gR.f14064id, motionEvent.getX(), motionEvent.getY());
                this.f14014gH.removeMessages(1);
            }
        } else if (dM12916a < 50.0d) {
            this.f14023gQ = false;
        } else {
            m12933aT();
            this.f14020gN = c.EStatScroll;
            m12922a(motionEvent.getEventTime(), this.f14024gR.f14064id, motionEvent.getX(), motionEvent.getY(), m12954q(motionEvent), m12955r(motionEvent));
            this.f14014gH.removeMessages(1);
        }
        this.f14025gS.m12965a(motionEvent, 0);
    }

    /* JADX INFO: renamed from: f */
    private void m12943f(MotionEvent motionEvent) {
        long downTime;
        int pointerId;
        e eVar = this.f14024gR;
        if (m12916a(eVar.f14065x, eVar.f14066y, motionEvent.getX(), motionEvent.getY()) < 20.0d && motionEvent.getEventTime() - motionEvent.getDownTime() < 300) {
            C2935al c2935al = this.f14013gG;
            if (c2935al == null || !c2935al.m12977aW()) {
                downTime = motionEvent.getDownTime();
                pointerId = motionEvent.getPointerId(0);
            } else if (this.f14014gH.hasMessages(2)) {
                this.f14014gH.removeMessages(2);
                long downTime2 = motionEvent.getDownTime();
                pointerId = motionEvent.getPointerId(0);
                downTime = downTime2;
            } else {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                e eVar2 = new e(this, null);
                eVar2.m12965a(motionEvent, 0);
                messageObtain.obj = eVar2;
                this.f14021gO = eVar2;
                this.f14014gH.sendMessageDelayed(messageObtain, 400L);
            }
            m12921a(downTime, pointerId, motionEvent.getX(), motionEvent.getY());
        }
        clearStatus();
    }

    /* JADX INFO: renamed from: g */
    private void m12944g(MotionEvent motionEvent) {
        c cVar;
        Log.d("ARPTouchInput", "touchPointerDownInSingleFingerCandidate() mFirstFingnerInClickArea = " + this.f14023gQ);
        if (this.f14023gQ) {
            this.f14026gT.m12965a(motionEvent, motionEvent.getActionIndex());
            m12928a(this.f14026gT, this.f14027gU);
            cVar = c.EStatTwoFingersCandidate;
        } else {
            cVar = c.EStatUnknown;
        }
        this.f14020gN = cVar;
        m12933aT();
    }

    /* JADX INFO: renamed from: h */
    private void m12945h(MotionEvent motionEvent) {
        float f10;
        float f11;
        if (2 != motionEvent.getActionMasked()) {
            this.f14020gN = c.EStatUnknown;
            return;
        }
        float fM12958u = m12958u(motionEvent);
        float fM12959v = m12959v(motionEvent);
        float fM12960w = m12960w(motionEvent);
        float fM12961x = m12961x(motionEvent);
        e eVar = this.f14024gR;
        double dM12916a = m12916a(eVar.f14065x, eVar.f14066y, fM12958u, fM12959v);
        e eVar2 = this.f14026gT;
        double dM12916a2 = m12916a(eVar2.f14065x, eVar2.f14066y, fM12960w, fM12961x);
        if ((dM12916a > 50.0d || dM12916a2 > 50.0d) && dM12916a > 20.0d && dM12916a2 > 20.0d) {
            e eVar3 = this.f14024gR;
            float f12 = eVar3.f14065x;
            float f13 = eVar3.f14066y;
            e eVar4 = this.f14026gT;
            double dM12917a = m12917a(f12, f13, fM12958u, fM12959v, eVar4.f14065x, eVar4.f14066y, fM12960w, fM12961x);
            if (dM12917a < 0.7853981633974483d) {
                this.f14020gN = c.EStatTwoFingersScroll;
                m12923a(motionEvent.getDownTime(), this.f14024gR.f14064id, fM12958u, fM12959v, m12954q(motionEvent), m12955r(motionEvent), this.f14026gT.f14064id, fM12960w, fM12961x, m12956s(motionEvent), m12957t(motionEvent));
                fM12959v = fM12959v;
                Log.d("ARPTouchInput", "EStatTwoFingersScroll");
                f10 = fM12958u;
                fM12960w = fM12960w;
                fM12961x = fM12961x;
            } else {
                if (dM12917a > 3.141592653589793d || dM12917a <= 1.5707963267948966d) {
                    f10 = fM12958u;
                    fM12960w = fM12960w;
                    fM12961x = fM12961x;
                    f11 = fM12959v;
                } else {
                    e eVar5 = this.f14024gR;
                    float f14 = eVar5.f14065x;
                    e eVar6 = this.f14026gT;
                    float f15 = (eVar6.f14065x + f14) / 2.0f;
                    float f16 = eVar5.f14066y;
                    float f17 = (eVar6.f14066y + f16) / 2.0f;
                    double dM12917a2 = m12917a(f15, f17, f14, f16, f14, f16, fM12958u, fM12959v);
                    f10 = fM12958u;
                    e eVar7 = this.f14026gT;
                    float f18 = eVar7.f14065x;
                    float f19 = eVar7.f14066y;
                    fM12960w = fM12960w;
                    f11 = fM12959v;
                    fM12961x = fM12961x;
                    double dM12917a3 = m12917a(f15, f17, f18, f19, f18, f19, fM12960w, fM12961x);
                    if (Math.abs(dM12917a2 - 1.5707963267948966d) < 0.6283185307179586d || Math.abs(dM12917a3 - 1.5707963267948966d) < 0.6283185307179586d) {
                        this.f14020gN = c.EStatTwoFingersRotate;
                    }
                }
                this.f14020gN = c.EStatPinchAndUnpinch;
                this.f14028gV = m12916a(f10, f11, fM12960w, fM12961x);
            }
            e eVar8 = this.f14025gS;
            eVar8.f14065x = f10;
            eVar8.f14066y = f11;
            eVar8.time = motionEvent.getEventTime();
            e eVar9 = this.f14027gU;
            eVar9.f14065x = fM12960w;
            eVar9.f14066y = fM12961x;
            eVar9.time = motionEvent.getEventTime();
        }
        f10 = fM12958u;
        f11 = fM12959v;
        e eVar10 = this.f14025gS;
        eVar10.f14065x = f10;
        eVar10.f14066y = f11;
        eVar10.time = motionEvent.getEventTime();
        e eVar11 = this.f14027gU;
        eVar11.f14065x = fM12960w;
        eVar11.f14066y = fM12961x;
        eVar11.time = motionEvent.getEventTime();
    }

    /* JADX INFO: renamed from: i */
    private void m12946i(MotionEvent motionEvent) {
        d dVar;
        try {
            if (5 == motionEvent.getActionMasked()) {
                e eVar = this.f14024gR;
                eVar.m12965a(motionEvent, eVar.f14064id);
                m12928a(this.f14024gR, this.f14025gS);
                this.f14026gT.m12965a(motionEvent, motionEvent.getActionIndex());
                m12928a(this.f14026gT, this.f14027gU);
                this.f14020gN = c.EStatTwoFingersCandidate;
                C2935al c2935al = this.f14013gG;
                if (c2935al == null || !c2935al.m12979aY()) {
                    return;
                }
                m12931aR();
                return;
            }
            if (6 != motionEvent.getActionMasked()) {
                if (1 == motionEvent.getActionMasked()) {
                    clearStatus();
                    return;
                }
                if (2 == motionEvent.getActionMasked()) {
                    if (motionEvent.getEventTime() - this.f14025gS.time >= 1) {
                        float fM12958u = m12958u(motionEvent);
                        float fM12959v = m12959v(motionEvent);
                        m12922a(motionEvent.getEventTime(), this.f14024gR.f14064id, fM12958u, fM12959v, m12954q(motionEvent), m12955r(motionEvent));
                        e eVar2 = this.f14025gS;
                        float f10 = fM12958u - eVar2.f14065x;
                        float f11 = fM12959v - eVar2.f14066y;
                        float eventTime = f10 / (motionEvent.getEventTime() - this.f14025gS.time);
                        float eventTime2 = f11 / (motionEvent.getEventTime() - this.f14025gS.time);
                        C2935al c2935al2 = this.f14013gG;
                        if (c2935al2 != null && c2935al2.m12981ba()) {
                            if (Math.abs(f10) > Math.abs(f11) && Math.abs(f10) > 100.0d && Math.abs(eventTime) > 20.0d) {
                                dVar = f10 > LlmConfig.TEMPERATURE_MIN ? d.ESWIPE_RIGHT : d.ESWIPE_LEFT;
                            } else if (Math.abs(f11) > Math.abs(f10) && Math.abs(f11) > 100.0d && Math.abs(eventTime2) > 20.0d) {
                                dVar = f11 > LlmConfig.TEMPERATURE_MIN ? d.ESWIPE_DOWN : d.ESWIPE_UP;
                            }
                            this.f14031gY = dVar;
                            this.f14020gN = c.EStatSwipe;
                        }
                        e eVar3 = this.f14025gS;
                        eVar3.f14065x = fM12958u;
                        eVar3.f14066y = fM12959v;
                        eVar3.time = motionEvent.getEventTime();
                        return;
                    }
                    return;
                }
            }
            this.f14020gN = c.EStatUnknown;
        } catch (Exception unused) {
            Log.e("ARPTouchInput", "Monkey event.getX Exception");
        }
    }

    /* JADX INFO: renamed from: j */
    private void m12947j(MotionEvent motionEvent) {
        if (1 == motionEvent.getActionMasked()) {
            m12926a(motionEvent.getEventTime(), this.f14024gR.f14064id, this.f14031gY.ordinal());
        }
    }

    /* JADX INFO: renamed from: k */
    private void m12948k(MotionEvent motionEvent) {
        if (5 != motionEvent.getActionMasked()) {
            if (6 == motionEvent.getActionMasked()) {
                this.f14020gN = c.EStatScroll;
                int action = (motionEvent.getAction() & 65280) >>> 8;
                e eVar = this.f14024gR;
                if (action == eVar.f14064id) {
                    m12928a(this.f14026gT, eVar);
                    m12928a(this.f14027gU, this.f14025gS);
                }
                m12931aR();
                return;
            }
            if (2 == motionEvent.getActionMasked()) {
                if (motionEvent.getEventTime() - this.f14025gS.time < 1 || motionEvent.getEventTime() - this.f14027gU.time < 1) {
                    return;
                }
                float fM12958u = m12958u(motionEvent);
                float fM12959v = m12959v(motionEvent);
                float fM12960w = m12960w(motionEvent);
                float fM12961x = m12961x(motionEvent);
                m12923a(motionEvent.getEventTime(), this.f14024gR.f14064id, fM12958u, fM12959v, m12954q(motionEvent), m12955r(motionEvent), this.f14026gT.f14064id, fM12960w, fM12961x, m12956s(motionEvent), m12957t(motionEvent));
                e eVar2 = this.f14024gR;
                eVar2.f14065x = fM12958u;
                eVar2.f14066y = fM12959v;
                this.f14025gS.time = motionEvent.getEventTime();
                e eVar3 = this.f14027gU;
                eVar3.f14065x = fM12960w;
                eVar3.f14066y = fM12961x;
                eVar3.time = motionEvent.getEventTime();
                return;
            }
        }
        this.f14020gN = c.EStatUnknown;
    }

    /* JADX INFO: renamed from: l */
    private void m12949l(MotionEvent motionEvent) {
        if (5 == motionEvent.getActionMasked()) {
            this.f14020gN = c.EStatUnknown;
            this.f14029gW = true;
            return;
        }
        if (6 == motionEvent.getActionMasked()) {
            this.f14020gN = c.EStatScroll;
            int action = (motionEvent.getAction() & 65280) >>> 8;
            e eVar = this.f14024gR;
            if (action == eVar.f14064id) {
                eVar.f14064id = this.f14026gT.f14064id;
            }
            this.f14029gW = true;
            m12932aS();
            return;
        }
        if (2 != motionEvent.getActionMasked()) {
            this.f14020gN = c.EStatUnknown;
            return;
        }
        if (motionEvent.getEventTime() - this.f14025gS.time < 1 || motionEvent.getEventTime() - this.f14027gU.time < 1) {
            return;
        }
        float fM12958u = m12958u(motionEvent);
        float fM12959v = m12959v(motionEvent);
        float fM12960w = m12960w(motionEvent);
        float fM12961x = m12961x(motionEvent);
        double dM12916a = m12916a(fM12958u, fM12959v, fM12960w, fM12961x);
        m12924a(motionEvent.getEventTime(), this.f14024gR.f14064id, fM12958u, fM12959v, m12954q(motionEvent), m12955r(motionEvent), this.f14026gT.f14064id, fM12960w, fM12961x, m12956s(motionEvent), m12957t(motionEvent), dM12916a < this.f14028gV);
        this.f14028gV = dM12916a;
        e eVar2 = this.f14024gR;
        eVar2.f14065x = fM12958u;
        eVar2.f14066y = fM12959v;
        this.f14025gS.time = motionEvent.getEventTime();
        e eVar3 = this.f14027gU;
        eVar3.f14065x = fM12960w;
        eVar3.f14066y = fM12961x;
        eVar3.time = motionEvent.getEventTime();
    }

    /* JADX INFO: renamed from: m */
    private void m12950m(MotionEvent motionEvent) {
        if (2 != motionEvent.getActionMasked()) {
            if (1 == motionEvent.getActionMasked()) {
                clearStatus();
                return;
            } else {
                this.f14020gN = c.EStatUnknown;
                return;
            }
        }
        float fM12958u = m12958u(motionEvent);
        float fM12959v = m12959v(motionEvent);
        float fM12960w = m12960w(motionEvent);
        float fM12961x = m12961x(motionEvent);
        e eVar = this.f14027gU;
        float f10 = eVar.f14065x;
        e eVar2 = this.f14024gR;
        m12925a(motionEvent.getEventTime(), this.f14024gR.f14064id, fM12958u, fM12959v, this.f14026gT.f14064id, fM12960w, fM12961x, (float) m12915a(f10 - eVar2.f14065x, eVar.f14066y - eVar2.f14066y, fM12960w - fM12958u, fM12961x - fM12959v));
        e eVar3 = this.f14024gR;
        eVar3.f14065x = fM12958u;
        eVar3.f14066y = fM12959v;
        this.f14025gS.time = motionEvent.getEventTime();
        e eVar4 = this.f14027gU;
        eVar4.f14065x = fM12960w;
        eVar4.f14066y = fM12961x;
        eVar4.time = motionEvent.getEventTime();
    }

    /* JADX INFO: renamed from: n */
    private void m12951n(MotionEvent motionEvent) {
        if (2 != motionEvent.getActionMasked()) {
            if (1 == motionEvent.getActionMasked()) {
                clearStatus();
                return;
            } else {
                this.f14020gN = c.EStatUnknown;
                return;
            }
        }
        e eVar = this.f14024gR;
        if (m12916a(eVar.f14065x, eVar.f14066y, motionEvent.getX(), motionEvent.getY()) > 50.0d) {
            this.f14020gN = c.EScrollAfterLongPress;
            m12922a(motionEvent.getEventTime(), this.f14024gR.f14064id, motionEvent.getX(), motionEvent.getY(), m12954q(motionEvent), m12955r(motionEvent));
            this.f14024gR.f14065x = m12958u(motionEvent);
            this.f14024gR.f14066y = m12959v(motionEvent);
            this.f14025gS.time = motionEvent.getEventTime();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m12952o(MotionEvent motionEvent) {
        if (2 != motionEvent.getActionMasked()) {
            if (1 == motionEvent.getActionMasked()) {
                clearStatus();
                return;
            } else {
                this.f14020gN = c.EStatUnknown;
                return;
            }
        }
        m12922a(motionEvent.getEventTime(), this.f14024gR.f14064id, motionEvent.getX(), motionEvent.getY(), m12954q(motionEvent), m12955r(motionEvent));
        this.f14024gR.f14065x = m12958u(motionEvent);
        this.f14024gR.f14066y = m12959v(motionEvent);
        this.f14025gS.time = motionEvent.getEventTime();
    }

    /* JADX INFO: renamed from: p */
    private void m12953p(MotionEvent motionEvent) {
        if (1 == motionEvent.getActionMasked()) {
            clearStatus();
        }
    }

    /* JADX INFO: renamed from: q */
    private float m12954q(MotionEvent motionEvent) {
        return (motionEvent.getX(motionEvent.findPointerIndex(this.f14024gR.f14064id)) - this.f14024gR.f14065x) / (motionEvent.getEventTime() - this.f14025gS.time);
    }

    /* JADX INFO: renamed from: r */
    private float m12955r(MotionEvent motionEvent) {
        return (motionEvent.getY(motionEvent.findPointerIndex(this.f14024gR.f14064id)) - this.f14024gR.f14066y) / (motionEvent.getEventTime() - this.f14025gS.time);
    }

    /* JADX INFO: renamed from: s */
    private float m12956s(MotionEvent motionEvent) {
        return (motionEvent.getX(motionEvent.findPointerIndex(this.f14026gT.f14064id)) - this.f14027gU.f14065x) / (motionEvent.getEventTime() - this.f14027gU.time);
    }

    /* JADX INFO: renamed from: t */
    private float m12957t(MotionEvent motionEvent) {
        return (motionEvent.getY(motionEvent.findPointerIndex(this.f14026gT.f14064id)) - this.f14027gU.f14066y) / (motionEvent.getEventTime() - this.f14027gU.time);
    }

    /* JADX INFO: renamed from: u */
    private float m12958u(MotionEvent motionEvent) {
        return motionEvent.getX(motionEvent.findPointerIndex(this.f14024gR.f14064id));
    }

    /* JADX INFO: renamed from: v */
    private float m12959v(MotionEvent motionEvent) {
        return motionEvent.getY(motionEvent.findPointerIndex(this.f14024gR.f14064id));
    }

    /* JADX INFO: renamed from: w */
    private float m12960w(MotionEvent motionEvent) {
        return motionEvent.getX(motionEvent.findPointerIndex(this.f14026gT.f14064id));
    }

    /* JADX INFO: renamed from: x */
    private float m12961x(MotionEvent motionEvent) {
        return motionEvent.getY(motionEvent.findPointerIndex(this.f14026gT.f14064id));
    }

    public void onPause() {
        C2935al c2935al = this.f14013gG;
        if (c2935al != null) {
            c2935al.onPause();
        }
    }

    public final void onResume() {
        C2935al c2935al = this.f14013gG;
        if (c2935al != null) {
            c2935al.onResume();
        }
    }

    public void onTouchEvent(MotionEvent motionEvent) {
        if (this.f14016gJ && this.f14015gI && !this.f14017gK) {
            m12927a(motionEvent);
            m12936b(motionEvent);
            return;
        }
        Log.e("ARPTouchInput", "onTouchEvent mEnginSoLoaded = " + this.f14016gJ + " && mUserTouchEnable = " + this.f14015gI + " && mReleased = " + this.f14017gK);
    }

    public void release() {
        this.f14017gK = true;
        b bVar = this.f14014gH;
        if (bVar != null) {
            bVar.removeCallbacksAndMessages(null);
            this.f14013gG = null;
        }
        C2935al c2935al = this.f14013gG;
        if (c2935al != null) {
            c2935al.release();
            this.f14013gG = null;
        }
    }

    public void setScreenOrientationLandscape(boolean z10) {
        Log.d("ARPTouchInput", "setScreenOrientationLandscape landscape = " + z10);
        this.isScreenOrientationLandscape = z10;
    }

    /* JADX INFO: renamed from: com.baidu.ar.ak$e */
    public class e {

        /* JADX INFO: renamed from: id */
        int f14064id;
        long time;

        /* JADX INFO: renamed from: x */
        float f14065x;

        /* JADX INFO: renamed from: y */
        float f14066y;

        private e() {
            this.f14064id = -1;
            this.f14065x = -1.0f;
            this.f14066y = -1.0f;
            this.time = -1L;
        }

        /* JADX INFO: renamed from: a */
        public void m12965a(MotionEvent motionEvent, int i10) {
            this.f14064id = motionEvent.getPointerId(i10);
            this.f14065x = motionEvent.getX(i10);
            this.f14066y = motionEvent.getY(i10);
            this.time = motionEvent.getEventTime();
        }

        public String toString() {
            return "fingerId: " + this.f14064id + " && x,y: " + this.f14065x + SystemInfoUtil.COMMA + this.f14066y + " && time: " + this.time;
        }

        public /* synthetic */ e(C2934ak c2934ak, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m12935b(long j10, int i10, float f10, float f11) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12978aX()) {
            return;
        }
        m12920a(a.EGESTURE_LONG_PRESS.ordinal(), j10, i10, f10, f11, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: m */
    public void m12964m(boolean z10) {
        this.f14015gI = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m12962f(int i10, int i11) {
        Log.d("ARPTouchInput", "setScreenWidthHight width * height = " + i10 + " * " + i11);
        if (this.isScreenOrientationLandscape) {
            this.f14018gL = i11;
            this.f14019gM = i10;
        } else {
            this.f14018gL = i10;
            this.f14019gM = i11;
        }
    }

    /* JADX INFO: renamed from: l */
    public void m12963l(boolean z10) {
        this.f14016gJ = z10;
    }

    /* JADX INFO: renamed from: a */
    private double m12916a(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        return Math.sqrt((f14 * f14) + (f15 * f15));
    }

    /* JADX INFO: renamed from: a */
    private double m12917a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = f12 - f10;
        float f19 = f13 - f11;
        float f20 = f16 - f14;
        float f21 = f17 - f15;
        Log.d("ARPTouchInput", String.format("vx1 %1.3f vy1 %1.3f vx2 %1.3f vy2 %1.3f", Float.valueOf(f18), Float.valueOf(f19), Float.valueOf(f20), Float.valueOf(f21)));
        double dSqrt = ((double) ((f18 * f20) + (f19 * f21))) / (Math.sqrt((f18 * f18) + (f19 * f19)) * Math.sqrt((f20 * f20) + (f21 * f21)));
        try {
            dSqrt = Double.parseDouble(new DecimalFormat("#.00").format(dSqrt));
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
        double dAcos = Math.acos(dSqrt);
        Log.d("ARPTouchInput", String.format("angle is %1.3f", Double.valueOf(Math.toDegrees(dAcos))));
        return dAcos;
    }

    /* JADX INFO: renamed from: a */
    private void m12919a(int i10, float f10, float f11, float f12, float f13, long j10, int i11, float f14) {
        float f15;
        float f16;
        float f17;
        float f18;
        int i12;
        int i13;
        if (this.isScreenOrientationLandscape) {
            f17 = f12;
            f16 = -f13;
            f18 = this.f14018gL - f11;
            f15 = f10;
        } else {
            f15 = f11;
            f16 = f12;
            f17 = f13;
            f18 = f10;
        }
        float[] windowSize = ARPEngine.getInstance().getWindowSize();
        if (windowSize.length == 2) {
            float f19 = windowSize[0];
            if (f19 > LlmConfig.TEMPERATURE_MIN) {
                float f20 = windowSize[1];
                if (f20 > LlmConfig.TEMPERATURE_MIN && (i12 = this.f14018gL) > 0 && (i13 = this.f14019gM) > 0) {
                    float f21 = f19 / i12;
                    float f22 = f20 / i13;
                    f18 *= f21;
                    f16 *= f21;
                    f15 *= f22;
                    f17 *= f22;
                }
            }
        }
        ARPEngine.getInstance().onTouchUpdate(i10, f18, f15, f16, f17, j10, i11, f14);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX INFO: renamed from: a */
    private void m12920a(int i10, long j10, int i11, float f10, float f11, float f12, float f13, int i12, float f14, float f15, float f16, float f17, int i13, float f18) {
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        float f25;
        float f26;
        int i14;
        int i15;
        if (this.isScreenOrientationLandscape) {
            float f27 = this.f14018gL;
            f19 = f27 - f11;
            f22 = f14;
            f21 = f27 - f15;
            f20 = f10;
        } else {
            f19 = f10;
            f20 = f11;
            f21 = f14;
            f22 = f15;
        }
        float[] windowSize = ARPEngine.getInstance().getWindowSize();
        if (windowSize.length == 2) {
            float f28 = windowSize[0];
            if (f28 > LlmConfig.TEMPERATURE_MIN) {
                float f29 = windowSize[1];
                if (f29 <= LlmConfig.TEMPERATURE_MIN || (i14 = this.f14018gL) <= 0 || (i15 = this.f14019gM) <= 0) {
                    f23 = f12;
                    f24 = f13;
                    f25 = f16;
                    f26 = f17;
                } else {
                    float f30 = f28 / i14;
                    float f31 = f29 / i15;
                    f19 *= f30;
                    f21 *= f30;
                    f20 *= f31;
                    f22 *= f31;
                    f26 = f31 * f17;
                    f25 = f30 * f16;
                    f23 = f12 * f30;
                    f24 = f13 * f31;
                }
            } else {
                f23 = f12;
                f24 = f13;
                f25 = f16;
                f26 = f17;
            }
        } else {
            f23 = f12;
            f24 = f13;
            f25 = f16;
            f26 = f17;
        }
        ARPEngine.getInstance().onGestureUpdate(i10, j10, i11, f19, f20, f23, f24, i12, f21, f22, f25, f26, i13, f18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m12921a(long j10, int i10, float f10, float f11) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12976aV()) {
            return;
        }
        m12920a(a.EGESTURE_CLICK.ordinal(), j10, i10, f10, f11, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, LlmConfig.TEMPERATURE_MIN);
        m12931aR();
    }

    /* JADX INFO: renamed from: a */
    private void m12922a(long j10, int i10, float f10, float f11, float f12, float f13) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12979aY()) {
            return;
        }
        m12920a(a.EGESTURE_SINGLE_FINGER_SCROLL.ordinal(), j10, i10, f10, f11, f12, f13, -1, -1.0f, -1.0f, -1.0f, -1.0f, -1, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: a */
    private void m12923a(long j10, int i10, float f10, float f11, float f12, float f13, int i11, float f14, float f15, float f16, float f17) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12980aZ()) {
            return;
        }
        m12920a(a.EGESTURE_TWO_FINGER_SCROLL.ordinal(), j10, i10, f10, f11, f12, f13, i11, f14, f15, f16, f17, -1, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: a */
    private void m12924a(long j10, int i10, float f10, float f11, float f12, float f13, int i11, float f14, float f15, float f16, float f17, boolean z10) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12982bb()) {
            return;
        }
        if (!this.f14029gW) {
            if ((z10 && !this.f14030gX) || (!z10 && this.f14030gX)) {
                m12931aR();
            }
            this.f14030gX = z10;
        }
        int iOrdinal = a.EGESTURE_TWO_FINGER_UNPINCH.ordinal();
        if (z10) {
            iOrdinal = a.EGESTURE_TWO_FINGER_PINCH.ordinal();
        }
        m12920a(iOrdinal, j10, i10, f10, f11, f12, f13, i11, f14, f15, f16, f17, -1, LlmConfig.TEMPERATURE_MIN);
        if (this.f14029gW) {
            this.f14030gX = z10;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12925a(long j10, int i10, float f10, float f11, int i11, float f12, float f13, float f14) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12983bc()) {
            return;
        }
        m12920a(a.EGESTURE_TWO_FINGER_ROTATE.ordinal(), j10, i10, f10, f11, -1.0f, -1.0f, i11, f12, f13, -1.0f, -1.0f, -1, f14);
    }

    /* JADX INFO: renamed from: a */
    private void m12926a(long j10, int i10, int i11) {
        C2935al c2935al = this.f14013gG;
        if (c2935al == null || !c2935al.m12981ba()) {
            return;
        }
        m12920a(a.EGESTURE_SWIPE.ordinal(), j10, i10, -1.0f, -1.0f, -1.0f, -1.0f, -1, -1.0f, -1.0f, -1.0f, -1.0f, i11, LlmConfig.TEMPERATURE_MIN);
        clearStatus();
    }

    /* JADX INFO: renamed from: a */
    private double m12915a(double d10, double d11, double d12, double d13) {
        double dAtan2 = Math.atan2(d13, d12) - Math.atan2(d11, d10);
        if (dAtan2 > 3.141592653589793d) {
            return dAtan2 - 6.283185307179586d;
        }
        return dAtan2 < -3.141592653589793d ? dAtan2 + 6.283185307179586d : dAtan2;
    }

    /* JADX INFO: renamed from: a */
    private void m12928a(e eVar, e eVar2) {
        eVar2.f14064id = eVar.f14064id;
        eVar2.f14065x = eVar.f14065x;
        eVar2.f14066y = eVar.f14066y;
        eVar2.time = eVar.time;
    }
}
