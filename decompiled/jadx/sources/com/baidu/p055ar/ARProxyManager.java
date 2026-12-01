package com.baidu.p055ar;

import com.baidu.p055ar.capture.ICapture;
import com.baidu.p055ar.cloud.ICloudIR;
import com.baidu.p055ar.digital.IDigital;
import com.baidu.p055ar.face.IFace;
import com.baidu.p055ar.marker.IMarker;
import com.baidu.p055ar.recg.IOnDeviceIR;
import com.baidu.p055ar.track2d.ITrack2D;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ARProxyManager {

    /* JADX INFO: renamed from: u */
    private HashMap<String, AbstractC3090e> f13697u = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private AbstractC3090e m12742c(String str) {
        if (!m12745d(str)) {
            return null;
        }
        if (this.f13697u == null) {
            this.f13697u = new HashMap<>();
        }
        AbstractC3090e abstractC3090eM12743e = this.f13697u.get(str);
        if (abstractC3090eM12743e == null) {
            abstractC3090eM12743e = m12743e(str);
        }
        if (abstractC3090eM12743e != null) {
            this.f13697u.put(str, abstractC3090eM12743e);
        }
        return abstractC3090eM12743e;
    }

    /* JADX INFO: renamed from: e */
    private AbstractC3090e m12743e(String str) {
        if ("com.baidu.ar.face.FaceAR".equals(str)) {
            return new C3100ei();
        }
        if ("com.baidu.ar.track2d.Track2DAR".equals(str)) {
            return new C3241jj();
        }
        if ("com.baidu.ar.track3d.Track3DAR".equals(str)) {
            return new C3257jz();
        }
        if ("com.baidu.ar.cloud.CloudAR".equals(str)) {
            return new C3036cn();
        }
        if ("com.baidu.ar.recg.RecgAR".equals(str)) {
            return new C3171gw();
        }
        if ("com.baidu.ar.capture.FamilyWithChildAR".equals(str)) {
            return new C3032ck();
        }
        if ("com.baidu.ar.vps.marker.MarkerAR".equals(str)) {
            return new C3146fy();
        }
        if ("com.baidu.ar.digital.DigitalAR".equals(str)) {
            return new C3070dl();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m12744a(AbstractC3049d abstractC3049d, String str) {
        AbstractC3090e abstractC3090eM12742c = m12742c(str);
        if (abstractC3090eM12742c != null) {
            abstractC3090eM12742c.mo13331a(abstractC3049d);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m12745d(String str) {
        return "com.baidu.ar.face.FaceAR".equals(str) || "com.baidu.ar.track2d.Track2DAR".equals(str) || "com.baidu.ar.track3d.Track3DAR".equals(str) || "com.baidu.ar.cloud.CloudAR".equals(str) || "com.baidu.ar.recg.RecgAR".equals(str) || "com.baidu.ar.vps.marker.MarkerAR".equals(str) || "com.baidu.ar.capture.FamilyWithChildAR".equals(str) || "com.baidu.ar.digital.DigitalAR".equals(str);
    }

    /* JADX INFO: renamed from: f */
    public void m12746f() {
        HashMap<String, AbstractC3090e> map = this.f13697u;
        if (map != null) {
            Iterator<AbstractC3090e> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().mo13331a(null);
            }
        }
    }

    public ICapture getCaptureAR() {
        return (ICapture) m12742c("com.baidu.ar.capture.FamilyWithChildAR");
    }

    public ICloudIR getCloudIRAR() {
        return (ICloudIR) m12742c("com.baidu.ar.cloud.CloudAR");
    }

    public IDigital getDigitalAR() {
        return (IDigital) m12742c("com.baidu.ar.digital.DigitalAR");
    }

    public IFace getFaceAR() {
        return (IFace) m12742c("com.baidu.ar.face.FaceAR");
    }

    public IMarker getMarkerAR() {
        return (IMarker) m12742c("com.baidu.ar.vps.marker.MarkerAR");
    }

    public IOnDeviceIR getOnDeviceIRAR() {
        return (IOnDeviceIR) m12742c("com.baidu.ar.recg.RecgAR");
    }

    public ITrack2D getTrack2DAR() {
        return (ITrack2D) m12742c("com.baidu.ar.track2d.Track2DAR");
    }

    public InterfaceC3255jx getTrack3DAR() {
        return (InterfaceC3255jx) m12742c("com.baidu.ar.track3d.Track3DAR");
    }

    public void release() {
        m12746f();
        HashMap<String, AbstractC3090e> map = this.f13697u;
        if (map != null) {
            Iterator<Map.Entry<String, AbstractC3090e>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().release();
            }
            this.f13697u.clear();
            this.f13697u = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m12747f(String str) {
        AbstractC3090e abstractC3090e;
        HashMap<String, AbstractC3090e> map = this.f13697u;
        if (map == null || (abstractC3090e = map.get(str)) == null) {
            return;
        }
        abstractC3090e.mo13331a(null);
    }
}
