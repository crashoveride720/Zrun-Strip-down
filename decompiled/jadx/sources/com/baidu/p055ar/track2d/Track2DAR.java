package com.baidu.p055ar.track2d;

import android.graphics.Bitmap;
import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.AbstractC3058dc;
import com.baidu.p055ar.C2956as;
import com.baidu.p055ar.C3069dk;
import com.baidu.p055ar.C3128fh;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.C3242jk;
import com.baidu.p055ar.C3244jm;
import com.baidu.p055ar.C3245jn;
import com.baidu.p055ar.C3247jp;
import com.baidu.p055ar.C3251jt;
import com.baidu.p055ar.C3252ju;
import com.baidu.p055ar.C3253jv;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.InterfaceC3129fi;
import com.baidu.p055ar.InterfaceC3141ft;
import com.baidu.p055ar.InterfaceC3240ji;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.camera.CameraManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes.dex */
public class Track2DAR extends AbstractC3049d implements InterfaceC3129fi, ITrack2D {
    public static final int MST_TYPE_CLOSE_ALGO_TRACK = 10102;
    public static final int MST_TYPE_OPEN_ALGO_TRACK = 10101;
    private static final String TAG = "Track2DAR";

    /* JADX INFO: renamed from: Al */
    private C3247jp f16136Al;

    /* JADX INFO: renamed from: Am */
    private C3253jv f16137Am;

    /* JADX INFO: renamed from: An */
    private C3242jk f16138An;

    /* JADX INFO: renamed from: Ap */
    private ITrack2DStateChangedListener f16140Ap;
    private String mCasePath;

    /* JADX INFO: renamed from: sB */
    private InterfaceC3141ft f16142sB;

    /* JADX INFO: renamed from: vE */
    private InterfaceC3061df f16144vE;

    /* JADX INFO: renamed from: Ao */
    private boolean f16139Ao = true;

    /* JADX INFO: renamed from: sL */
    private boolean f16143sL = false;

    /* JADX INFO: renamed from: Aq */
    private boolean f16141Aq = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m15166c(int i10, int i11, HashMap<String, Object> map) {
        String str = TAG;
        C3264kf.m14459c(str, "handleMessage aMessageType = " + i10);
        C3242jk c3242jk = this.f16138An;
        if (c3242jk == null) {
            return;
        }
        if (i10 == 8) {
            c3242jk.m14268s(map);
            return;
        }
        if (i10 == 301) {
            m15173r(map);
            return;
        }
        if (i10 == 303) {
            m15172gn();
            return;
        }
        if (i10 == 1901) {
            if (map != null) {
                int iM13014a = C2956as.m13014a(map.get("id"), -1);
                C3264kf.m14459c(str, "handleMessage aMessageType = " + i10 + " && aMessageID = " + iM13014a);
                if (10101 == iM13014a) {
                    m15169gk();
                    return;
                } else {
                    if (10102 == iM13014a) {
                        m15170gl();
                        return;
                    }
                    return;
                }
            }
            return;
        }
        boolean z10 = false;
        if (i10 != 305) {
            if (i10 == 306 && (map.get("is_mirrored") instanceof Integer) && this.f16138An != null) {
                this.f16138An.m14260R(((Integer) map.get("is_mirrored")).intValue() == 1);
                return;
            }
            return;
        }
        if (map != null && map.containsKey("with_interaction") && ((Integer) map.get("with_interaction")).intValue() != 0) {
            z10 = true;
        }
        this.f16138An.m14261S(true);
        if (z10 || m13404t() == null) {
            return;
        }
        m13404t().sceneRelocate();
    }

    /* JADX INFO: renamed from: gi */
    private void m15167gi() {
        if (this.f16141Aq) {
            m15172gn();
        }
        this.f16139Ao = false;
        C3253jv c3253jv = this.f16137Am;
        if (c3253jv != null) {
            m13383a(c3253jv);
            this.f16137Am = null;
        }
        InterfaceC3141ft interfaceC3141ft = this.f16142sB;
        if (interfaceC3141ft != null) {
            m13394b(interfaceC3141ft);
            this.f16142sB = null;
        }
        this.f16144vE = null;
        this.f16140Ap = null;
        C3242jk c3242jk = this.f16138An;
        if (c3242jk != null) {
            c3242jk.release();
            this.f16138An = null;
        }
    }

    /* JADX INFO: renamed from: gj */
    private void m15168gj() {
        C3247jp c3247jp = this.f16136Al;
        if (c3247jp == null) {
            return;
        }
        if (c3247jp.m14306gt() == null || this.f16136Al.m14306gt().isEmpty()) {
            C18248r0.m88772a("track target info is empty");
            return;
        }
        C3251jt c3251jt = new C3251jt();
        c3251jt.m14326H(1280);
        c3251jt.m14327I(CameraManager.DEFAULTHEIGHT);
        C3245jn c3245jn = this.f16136Al.m14306gt().get(0);
        c3251jt.m14328bT(c3245jn.getPath() + File.separator + c3245jn.m14282gp());
        this.f16137Am = new C3253jv(c3251jt);
        InterfaceC3061df interfaceC3061df = new InterfaceC3061df() { // from class: com.baidu.ar.track2d.Track2DAR.2
            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (Track2DAR.this.f16138An == null || abstractC3058dc == null || !(abstractC3058dc instanceof C3252ju)) {
                    return;
                }
                Track2DAR.this.f16138An.m14264a((C3252ju) abstractC3058dc);
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
            }
        };
        this.f16144vE = interfaceC3061df;
        m13384a(this.f16137Am, interfaceC3061df);
    }

    /* JADX INFO: renamed from: gk */
    private void m15169gk() {
        if (this.f16139Ao) {
            return;
        }
        this.f16139Ao = true;
        m15168gj();
    }

    /* JADX INFO: renamed from: gl */
    private void m15170gl() {
        if (this.f16139Ao) {
            this.f16139Ao = false;
            C3253jv c3253jv = this.f16137Am;
            if (c3253jv != null) {
                m13383a(c3253jv);
                this.f16137Am = null;
            }
        }
    }

    /* JADX INFO: renamed from: gm */
    private InterfaceC3141ft m15171gm() {
        return new InterfaceC3141ft() { // from class: com.baidu.ar.track2d.Track2DAR.3
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(final int i10, final int i11, final HashMap<String, Object> map) {
                if (i10 == 303) {
                    Track2DAR.this.m15166c(i10, i11, map);
                } else {
                    C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.track2d.Track2DAR.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Track2DAR.this.m15166c(i10, i11, map);
                        }
                    });
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(8);
                arrayList.add(1901);
                arrayList.add(301);
                arrayList.add(303);
                arrayList.add(Integer.valueOf(ARPMessageType.MSG_TYPE_IMU_MIRROR_DATA));
                arrayList.add(305);
                return arrayList;
            }
        };
    }

    /* JADX INFO: renamed from: gn */
    private void m15172gn() {
        this.f16141Aq = false;
        m13386a((InterfaceC3129fi) this);
        HashMap<String, Object> map = new HashMap<>();
        map.put("succeeded", 1);
        m13393b(304, map);
    }

    /* JADX INFO: renamed from: r */
    private void m15173r(HashMap<String, Object> map) {
        if (map == null || this.f16138An == null) {
            return;
        }
        EnumC3124fd enumC3124fd = EnumC3124fd.RELATIVE;
        EnumC3124fd enumC3124fdM13695A = map.containsKey("type") ? EnumC3124fd.m13695A(((Integer) map.get("type")).intValue()) : enumC3124fd;
        boolean z10 = false;
        int iIntValue = map.get("init_pos") instanceof Integer ? ((Integer) map.get("init_pos")).intValue() : 0;
        C3132fk c3132fk = new C3132fk();
        c3132fk.m13714a(enumC3124fdM13695A);
        c3132fk.m13713C(iIntValue);
        if (enumC3124fdM13695A == enumC3124fd && map.containsKey("resume_original_position") && ((Integer) map.get("resume_original_position")).intValue() == 1) {
            z10 = true;
        }
        c3132fk.m13721y(z10);
        c3132fk.m13722z(true);
        this.f16138An.m14263a(c3132fk);
        m13391a(c3132fk, this);
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("succeeded", 1);
        m13393b(302, map2);
        this.f16141Aq = true;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public Bitmap getTargetBitmap() {
        C3247jp c3247jp = this.f16136Al;
        if (c3247jp != null) {
            return C3244jm.m14270a(c3247jp, this.mCasePath);
        }
        return null;
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void haltTrack() {
        C3253jv c3253jv = this.f16137Am;
        if (c3253jv != null) {
            c3253jv.m14339W(true);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseCreate(String str) {
        m13404t().setTouchEnable(true);
        m13404t().setFieldOfView(56.144978f);
        if (this.f16139Ao) {
            m15168gj();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseDestroy() {
    }

    @Override // com.baidu.p055ar.InterfaceC3129fi
    public void onImuUpdate(C3128fh c3128fh) {
        C3242jk c3242jk = this.f16138An;
        if (c3242jk == null || c3242jk.isTracked()) {
            return;
        }
        if (!this.f16143sL) {
            this.f16143sL = true;
            m13393b(ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE, (HashMap<String, Object>) null);
        }
        this.f16138An.m14262a(c3128fh);
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        m15167gi();
        super.release();
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        super.resume();
        C3242jk c3242jk = this.f16138An;
        if (c3242jk != null) {
            c3242jk.resume();
        }
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void resumeTrack() {
        C3253jv c3253jv = this.f16137Am;
        if (c3253jv != null) {
            c3253jv.m14339W(false);
        }
    }

    @Override // com.baidu.p055ar.track2d.ITrack2D
    public void setStateChangedListener(ITrack2DStateChangedListener iTrack2DStateChangedListener) {
        C3242jk c3242jk;
        this.f16140Ap = iTrack2DStateChangedListener;
        if (iTrack2DStateChangedListener == null || (c3242jk = this.f16138An) == null) {
            return;
        }
        c3242jk.setStateChangedListener(iTrack2DStateChangedListener);
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        String currentCasePath = m13404t().getCurrentCasePath();
        this.mCasePath = currentCasePath;
        C3247jp c3247jpM14272bP = C3244jm.m14272bP(currentCasePath);
        this.f16136Al = c3247jpM14272bP;
        if (c3247jpM14272bP != null && c3247jpM14272bP.m14308gv() != null) {
            this.f16139Ao = this.f16136Al.m14308gv().m14311gw() == 1;
        }
        C3242jk c3242jk = new C3242jk(m13404t(), this.f16136Al, new InterfaceC3240ji() { // from class: com.baidu.ar.track2d.Track2DAR.1
            @Override // com.baidu.p055ar.InterfaceC3240ji
            /* JADX INFO: renamed from: b */
            public void mo14250b(int i10, HashMap<String, Object> map2) {
                Track2DAR.this.m13393b(i10, map2);
            }
        });
        this.f16138An = c3242jk;
        ITrack2DStateChangedListener iTrack2DStateChangedListener = this.f16140Ap;
        if (iTrack2DStateChangedListener != null) {
            c3242jk.setStateChangedListener(iTrack2DStateChangedListener);
        }
        InterfaceC3141ft interfaceC3141ftM15171gm = m15171gm();
        this.f16142sB = interfaceC3141ftM15171gm;
        m13388a(interfaceC3141ftM15171gm);
    }
}
