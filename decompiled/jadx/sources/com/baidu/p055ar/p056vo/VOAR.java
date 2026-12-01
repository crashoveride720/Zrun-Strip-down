package com.baidu.p055ar.p056vo;

import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.AbstractC3058dc;
import com.baidu.p055ar.C2956as;
import com.baidu.p055ar.C3069dk;
import com.baidu.p055ar.C3128fh;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.C3284kz;
import com.baidu.p055ar.C3286la;
import com.baidu.p055ar.C3287lb;
import com.baidu.p055ar.C3290le;
import com.baidu.p055ar.C3291lf;
import com.baidu.p055ar.C3292lg;
import com.baidu.p055ar.C3293lh;
import com.baidu.p055ar.C3299lk;
import com.baidu.p055ar.C3304lp;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.InterfaceC3129fi;
import com.baidu.p055ar.InterfaceC3141ft;
import com.baidu.p055ar.InterfaceC3283ky;
import com.baidu.p055ar.arplay.core.engine.ARPDataInteraction;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.camera.CameraManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VOAR extends AbstractC3049d {
    private static final String TAG = "VOAR";

    /* JADX INFO: renamed from: DA */
    private C3290le f16168DA;

    /* JADX INFO: renamed from: DB */
    private C3284kz f16169DB;

    /* JADX INFO: renamed from: DC */
    private C3128fh f16170DC;

    /* JADX INFO: renamed from: Dy */
    private C3287lb f16171Dy;

    /* JADX INFO: renamed from: Dz */
    private C3292lg f16172Dz;

    /* JADX INFO: renamed from: sB */
    private InterfaceC3141ft f16173sB;

    /* JADX INFO: renamed from: sW */
    private InterfaceC3129fi f16174sW;

    /* JADX INFO: renamed from: vE */
    private InterfaceC3061df f16175vE;

    /* JADX INFO: renamed from: a */
    private C3304lp m15183a(C3291lf c3291lf) {
        C3304lp c3304lp = new C3304lp(m13404t(), this.f16171Dy, this.f16168DA, new InterfaceC3283ky() { // from class: com.baidu.ar.vo.VOAR.3
            @Override // com.baidu.p055ar.InterfaceC3283ky
            /* JADX INFO: renamed from: b */
            public void mo14557b(int i10, HashMap<String, Object> map) {
                VOAR.this.m13393b(i10, map);
            }

            @Override // com.baidu.p055ar.InterfaceC3283ky
            /* JADX INFO: renamed from: d */
            public void mo14558d(HashMap<String, Object> map) {
                VOAR.this.m13399d(map);
            }
        });
        c3304lp.setPreviewSize(c3291lf.f15600DY, c3291lf.f15601DZ);
        return c3304lp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m15189c(int i10, int i11, HashMap<String, Object> map) {
        if (this.f16169DB == null) {
            return;
        }
        if (i10 == 401) {
            if (map == null || !(map.get("app_type") instanceof String)) {
                return;
            }
            this.f16169DB.m14563af("None".equals((String) map.get("app_type")));
            return;
        }
        if (i10 != 1901) {
            if (i10 != 4100) {
                return;
            }
            C3299lk c3299lkM15196t = m15196t(map);
            c3299lkM15196t.f15617Ei = false;
            this.f16169DB.m14562a(c3299lkM15196t);
            return;
        }
        if (map != null) {
            int iM13014a = C2956as.m13014a(map.get("id"), -1);
            if (4100 == iM13014a) {
                C3299lk c3299lkM15196t2 = m15196t(map);
                c3299lkM15196t2.f15617Ei = true;
                this.f16169DB.m14562a(c3299lkM15196t2);
            } else if (4200 == iM13014a) {
                this.f16169DB.start();
            }
        }
    }

    /* JADX INFO: renamed from: gi */
    private void m15190gi() {
        m13383a(this.f16172Dz);
        InterfaceC3141ft interfaceC3141ft = this.f16173sB;
        if (interfaceC3141ft != null) {
            m13394b(interfaceC3141ft);
            this.f16173sB = null;
        }
        InterfaceC3129fi interfaceC3129fi = this.f16174sW;
        if (interfaceC3129fi != null) {
            m13386a(interfaceC3129fi);
            this.f16174sW = null;
        }
        this.f16172Dz = null;
        this.f16175vE = null;
        C3284kz c3284kz = this.f16169DB;
        if (c3284kz != null) {
            c3284kz.release();
            this.f16169DB = null;
        }
        C3290le c3290le = this.f16168DA;
        if (c3290le != null) {
            c3290le.release();
            this.f16168DA = null;
        }
    }

    /* JADX INFO: renamed from: gm */
    private InterfaceC3141ft m15191gm() {
        return new InterfaceC3141ft() { // from class: com.baidu.ar.vo.VOAR.5
            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: a */
            public void mo13283a(final int i10, final int i11, final HashMap<String, Object> map) {
                C3280kv.runOnUiThread(new Runnable() { // from class: com.baidu.ar.vo.VOAR.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        VOAR.this.m15189c(i10, i11, map);
                    }
                });
            }

            @Override // com.baidu.p055ar.InterfaceC3141ft
            /* JADX INFO: renamed from: q */
            public List<Integer> mo13284q() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(ARPMessageType.MSG_SWITCH_APP_TYPE));
                arrayList.add(4100);
                arrayList.add(1901);
                return arrayList;
            }
        };
    }

    /* JADX INFO: renamed from: hD */
    private C3291lf m15192hD() {
        C3291lf c3291lf = new C3291lf();
        c3291lf.f15600DY = 1280;
        c3291lf.f15601DZ = CameraManager.DEFAULTHEIGHT;
        c3291lf.f15602Ea = new C3291lf.a() { // from class: com.baidu.ar.vo.VOAR.2
            @Override // com.baidu.p055ar.C3291lf.a
            public float getAngle() {
                return VOAR.this.m15195hG();
            }

            @Override // com.baidu.p055ar.C3291lf.a
            /* JADX INFO: renamed from: hF */
            public float[] mo14588hF() {
                return VOAR.this.m15194hF();
            }
        };
        return c3291lf;
    }

    /* JADX INFO: renamed from: hE */
    private void m15193hE() {
        C3132fk c3132fk = new C3132fk();
        c3132fk.m13714a(EnumC3124fd.WORLD);
        c3132fk.m13713C(0);
        c3132fk.m13721y(false);
        c3132fk.m13722z(true);
        InterfaceC3129fi interfaceC3129fi = new InterfaceC3129fi() { // from class: com.baidu.ar.vo.VOAR.6
            @Override // com.baidu.p055ar.InterfaceC3129fi
            public void onImuUpdate(C3128fh c3128fh) {
                VOAR.this.f16170DC = c3128fh;
            }
        };
        this.f16174sW = interfaceC3129fi;
        m13391a(c3132fk, interfaceC3129fi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hF */
    public float[] m15194hF() {
        C3128fh c3128fh = this.f16170DC;
        if (c3128fh == null) {
            return null;
        }
        return c3128fh.getMatrix();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: hG */
    public float m15195hG() {
        C3128fh c3128fh = this.f16170DC;
        return (c3128fh == null ? null : Float.valueOf(c3128fh.getAngle())).floatValue();
    }

    /* JADX INFO: renamed from: t */
    private C3299lk m15196t(HashMap<String, Object> map) {
        C3299lk c3299lk = new C3299lk();
        c3299lk.f15618x = ((Float) map.get("x")).floatValue();
        c3299lk.f15619y = ((Float) map.get("y")).floatValue();
        c3299lk.type = ((Integer) map.get("type")).intValue();
        c3299lk.f15616Eh = ((Float) map.get("distance")).floatValue();
        c3299lk.f15617Ei = true;
        return c3299lk;
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseCreate(String str) {
        m15193hE();
        m13404t().set3DModelVisible(true);
        m13404t().setTouchEnable(true);
        m13404t().setFieldOfView(56.144978f);
        m13404t().initWorldAxis();
        m13404t().setInteractionCallback(new ARPDataInteraction.InterfaceC2947b() { // from class: com.baidu.ar.vo.VOAR.4
            @Override // com.baidu.p055ar.arplay.core.engine.ARPDataInteraction.InterfaceC2947b
            /* JADX INFO: renamed from: a */
            public void mo12998a(float f10, float f11, float f12) {
                if (VOAR.this.f16169DB != null) {
                    VOAR.this.f16169DB.m14564c(f10, f11, f12);
                }
            }
        });
        m13384a(this.f16172Dz, this.f16175vE);
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseDestroy() {
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        m15190gi();
        super.release();
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        this.f16171Dy = C3286la.m14570cs(m13404t().getCurrentCasePath());
        C3291lf c3291lfM15192hD = m15192hD();
        this.f16168DA = new C3290le(c3291lfM15192hD);
        this.f16172Dz = new C3292lg(this.f16171Dy, this.f16168DA);
        this.f16175vE = new InterfaceC3061df() { // from class: com.baidu.ar.vo.VOAR.1

            /* JADX INFO: renamed from: vG */
            private int f16177vG = 0;

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (VOAR.this.f16169DB == null || abstractC3058dc == null || !(abstractC3058dc instanceof C3293lh)) {
                    return;
                }
                int i10 = this.f16177vG;
                if (i10 < 3) {
                    this.f16177vG = i10 + 1;
                } else {
                    VOAR.this.f16169DB.m14561a((C3293lh) abstractC3058dc, VOAR.this.m15194hF());
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                this.f16177vG = 0;
            }
        };
        this.f16169DB = new C3284kz(m15183a(c3291lfM15192hD), this.f16171Dy, this.f16168DA, c3291lfM15192hD);
        InterfaceC3141ft interfaceC3141ftM15191gm = m15191gm();
        this.f16173sB = interfaceC3141ftM15191gm;
        m13388a(interfaceC3141ftM15191gm);
    }
}
