package com.baidu.p055ar;

import com.baidu.p055ar.arplay.core.message.ARPMessage;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.ar.al */
/* JADX INFO: loaded from: classes.dex */
public class C2935al {

    /* JADX INFO: renamed from: hJ */
    private ARPMessage.MessageHandler f14072hJ;

    /* JADX INFO: renamed from: hK */
    private boolean f14073hK = false;

    /* JADX INFO: renamed from: hL */
    private boolean f14074hL = false;

    /* JADX INFO: renamed from: hM */
    private boolean f14075hM = false;

    /* JADX INFO: renamed from: hN */
    private boolean f14076hN = false;

    /* JADX INFO: renamed from: hO */
    private boolean f14077hO = false;

    /* JADX INFO: renamed from: hP */
    private boolean f14078hP = false;

    /* JADX INFO: renamed from: hQ */
    private boolean f14079hQ = false;

    /* JADX INFO: renamed from: hR */
    private boolean f14080hR = false;

    /* JADX INFO: renamed from: hS */
    private boolean f14081hS = false;

    public C2935al() {
        m12967aU();
    }

    /* JADX INFO: renamed from: aU */
    private void m12967aU() {
        this.f14072hJ = new ARPMessage.MessageHandler() { // from class: com.baidu.ar.al.1
            @Override // com.baidu.ar.arplay.core.message.ARPMessage.MessageHandler
            public void handleMessage(int i10, int i11, HashMap<String, Object> map) {
                if (map != null) {
                    if (map.get("disable_all") != null) {
                        int iIntValue = ((Integer) map.get("disable_all")).intValue();
                        C2935al c2935al = C2935al.this;
                        if (1 == iIntValue) {
                            c2935al.f14073hK = true;
                        } else {
                            c2935al.f14073hK = false;
                        }
                    }
                    if (map.get("disable_click") != null) {
                        int iIntValue2 = ((Integer) map.get("disable_click")).intValue();
                        C2935al c2935al2 = C2935al.this;
                        if (1 == iIntValue2) {
                            c2935al2.f14074hL = true;
                        } else {
                            c2935al2.f14074hL = false;
                        }
                    }
                    if (map.get("disable_double_click") != null) {
                        int iIntValue3 = ((Integer) map.get("disable_double_click")).intValue();
                        C2935al c2935al3 = C2935al.this;
                        if (1 == iIntValue3) {
                            c2935al3.f14075hM = true;
                        } else {
                            c2935al3.f14075hM = false;
                        }
                    }
                    if (map.get("disable_long_press") != null) {
                        int iIntValue4 = ((Integer) map.get("disable_long_press")).intValue();
                        C2935al c2935al4 = C2935al.this;
                        if (1 == iIntValue4) {
                            c2935al4.f14076hN = true;
                        } else {
                            c2935al4.f14076hN = false;
                        }
                    }
                    if (map.get("disable_swipe") != null) {
                        int iIntValue5 = ((Integer) map.get("disable_swipe")).intValue();
                        C2935al c2935al5 = C2935al.this;
                        if (1 == iIntValue5) {
                            c2935al5.f14077hO = true;
                        } else {
                            c2935al5.f14077hO = false;
                        }
                    }
                    if (map.get("disable_scroll") != null) {
                        int iIntValue6 = ((Integer) map.get("disable_scroll")).intValue();
                        C2935al c2935al6 = C2935al.this;
                        if (1 == iIntValue6) {
                            c2935al6.f14078hP = true;
                        } else {
                            c2935al6.f14078hP = false;
                        }
                    }
                    if (map.get("disable_two_finger_scroll") != null) {
                        int iIntValue7 = ((Integer) map.get("disable_two_finger_scroll")).intValue();
                        C2935al c2935al7 = C2935al.this;
                        if (1 == iIntValue7) {
                            c2935al7.f14079hQ = true;
                        } else {
                            c2935al7.f14079hQ = false;
                        }
                    }
                    if (map.get("disable_pinch") != null) {
                        int iIntValue8 = ((Integer) map.get("disable_pinch")).intValue();
                        C2935al c2935al8 = C2935al.this;
                        if (1 == iIntValue8) {
                            c2935al8.f14080hR = true;
                        } else {
                            c2935al8.f14080hR = false;
                        }
                    }
                    if (map.get("disable_two_finger_rotate") != null) {
                        int iIntValue9 = ((Integer) map.get("disable_two_finger_rotate")).intValue();
                        C2935al c2935al9 = C2935al.this;
                        if (1 == iIntValue9) {
                            c2935al9.f14081hS = true;
                        } else {
                            c2935al9.f14081hS = false;
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: aV */
    public boolean m12976aV() {
        return (this.f14073hK || this.f14074hL) ? false : true;
    }

    /* JADX INFO: renamed from: aW */
    public boolean m12977aW() {
        return (this.f14073hK || this.f14075hM) ? false : true;
    }

    /* JADX INFO: renamed from: aX */
    public boolean m12978aX() {
        return (this.f14073hK || this.f14076hN) ? false : true;
    }

    /* JADX INFO: renamed from: aY */
    public boolean m12979aY() {
        return (this.f14073hK || this.f14078hP) ? false : true;
    }

    /* JADX INFO: renamed from: aZ */
    public boolean m12980aZ() {
        return (this.f14073hK || this.f14079hQ) ? false : true;
    }

    /* JADX INFO: renamed from: ba */
    public boolean m12981ba() {
        return (this.f14073hK || this.f14077hO) ? false : true;
    }

    /* JADX INFO: renamed from: bb */
    public boolean m12982bb() {
        return (this.f14073hK || this.f14080hR) ? false : true;
    }

    /* JADX INFO: renamed from: bc */
    public boolean m12983bc() {
        return (this.f14073hK || this.f14081hS) ? false : true;
    }

    public void onPause() {
        ARPMessage.getInstance().removeMessageHandeler(this.f14072hJ);
    }

    public void onResume() {
        ARPMessage.getInstance().registerMessageHandler(11, this.f14072hJ);
    }

    public void release() {
        this.f14072hJ = null;
    }
}
