package com.baidu.p055ar.vpas;

import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.AbstractC3058dc;
import com.baidu.p055ar.C3069dk;
import com.baidu.p055ar.C3128fh;
import com.baidu.p055ar.C3132fk;
import com.baidu.p055ar.C3307ls;
import com.baidu.p055ar.C3308lt;
import com.baidu.p055ar.C3313ly;
import com.baidu.p055ar.C3314lz;
import com.baidu.p055ar.C3316ma;
import com.baidu.p055ar.EnumC3124fd;
import com.baidu.p055ar.InterfaceC3061df;
import com.baidu.p055ar.InterfaceC3129fi;
import com.baidu.p055ar.InterfaceC3491v;
import com.baidu.p055ar.lua.LuaMsgListener;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class VpasAR extends AbstractC3049d implements LuaMsgListener {

    /* JADX INFO: renamed from: Er */
    private C3314lz f16187Er;

    /* JADX INFO: renamed from: Es */
    private C3313ly f16188Es;

    /* JADX INFO: renamed from: Et */
    private float[] f16189Et;

    /* JADX INFO: renamed from: Eu */
    private C3500a f16190Eu;

    /* JADX INFO: renamed from: Ev */
    private C3308lt f16191Ev;

    /* JADX INFO: renamed from: Ew */
    private C3307ls f16192Ew;

    /* JADX INFO: renamed from: sW */
    private InterfaceC3129fi f16193sW;

    /* JADX INFO: renamed from: vE */
    private InterfaceC3061df f16194vE;

    /* JADX INFO: renamed from: com.baidu.ar.vpas.VpasAR$a */
    public class C3500a implements InterfaceC3491v {

        /* JADX INFO: renamed from: Ey */
        private WeakReference<VpasAR> f16199Ey;

        public C3500a(VpasAR vpasAR) {
            this.f16199Ey = new WeakReference<>(vpasAR);
        }

        @Override // com.baidu.p055ar.InterfaceC3491v
        /* JADX INFO: renamed from: av */
        public float[] mo15180av() {
            WeakReference<VpasAR> weakReference = this.f16199Ey;
            if (weakReference == null || weakReference.get() == null) {
                return null;
            }
            return this.f16199Ey.get().f16189Et;
        }
    }

    /* JADX INFO: renamed from: hE */
    private void m15201hE() {
        C3132fk c3132fk = new C3132fk();
        c3132fk.m13714a(EnumC3124fd.WORLD);
        c3132fk.m13713C(0);
        c3132fk.m13721y(false);
        c3132fk.m13722z(true);
        c3132fk.m13712A(true);
        InterfaceC3129fi interfaceC3129fi = new InterfaceC3129fi() { // from class: com.baidu.ar.vpas.VpasAR.2
            @Override // com.baidu.p055ar.InterfaceC3129fi
            public void onImuUpdate(C3128fh c3128fh) {
                if (VpasAR.this.f16188Es != null) {
                    VpasAR.this.f16188Es.m14664a(c3128fh);
                }
                if (c3128fh != null) {
                    VpasAR.this.f16189Et = c3128fh.m13705dV();
                }
            }
        };
        this.f16193sW = interfaceC3129fi;
        m13391a(c3132fk, interfaceC3129fi);
    }

    /* JADX INFO: renamed from: hU */
    private void m15202hU() {
        m15201hE();
        C3307ls c3307ls = this.f16192Ew;
        if (c3307ls != null) {
            c3307ls.onResume();
        }
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public List<String> getMsgKeyListened() {
        return Arrays.asList("event_name");
    }

    @Override // com.baidu.p055ar.lua.LuaMsgListener
    public void onLuaMessage(HashMap<String, Object> map) {
        C3307ls c3307ls = this.f16192Ew;
        if (c3307ls != null) {
            c3307ls.onLuaMessage(map);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
        C3307ls c3307ls = this.f16192Ew;
        if (c3307ls != null) {
            c3307ls.onPause();
        }
        m13386a(this.f16193sW);
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        C3314lz c3314lz = this.f16187Er;
        if (c3314lz != null) {
            c3314lz.release();
            m13383a(this.f16187Er);
        }
        super.release();
        C3307ls c3307ls = this.f16192Ew;
        if (c3307ls != null) {
            c3307ls.release();
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        super.resume();
        m15202hU();
    }

    public void senMsg2Lua(HashMap<String, Object> map) {
        super.m13399d(map);
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        super.setup(map);
        C3500a c3500a = new C3500a(this);
        this.f16190Eu = c3500a;
        this.f16188Es = new C3313ly(this.mInputWidth, this.mInputHeight, c3500a);
        this.f16187Er = new C3314lz(this.f16188Es);
        this.f16191Ev = new C3308lt();
        C3307ls c3307ls = new C3307ls(getContext(), this, this.f16188Es, this.f16191Ev);
        this.f16192Ew = c3307ls;
        this.f16191Ev.m14656a(c3307ls, this.f16188Es);
        InterfaceC3061df interfaceC3061df = new InterfaceC3061df() { // from class: com.baidu.ar.vpas.VpasAR.1

            /* JADX INFO: renamed from: vG */
            private int f16196vG = 0;

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (abstractC3058dc == null || !(abstractC3058dc instanceof C3316ma)) {
                    return;
                }
                C3316ma c3316ma = (C3316ma) abstractC3058dc;
                if (VpasAR.this.f16192Ew != null) {
                    VpasAR.this.f16192Ew.m14641a(c3316ma);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                this.f16196vG = 0;
            }
        };
        this.f16194vE = interfaceC3061df;
        m13384a(this.f16187Er, interfaceC3061df);
        m13389a((LuaMsgListener) this);
        m15202hU();
    }
}
