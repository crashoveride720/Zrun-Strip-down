package com.baidu.p055ar.digital;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.p055ar.AbstractC3049d;
import com.baidu.p055ar.C3071dm;
import com.baidu.p055ar.C3073do;
import com.baidu.p055ar.C3075dq;
import com.baidu.p055ar.C3076dr;
import com.baidu.p055ar.C3087dx;
import com.baidu.p055ar.C3088dy;
import com.baidu.p055ar.C3089dz;
import com.baidu.p055ar.C3092ea;
import com.baidu.p055ar.C3093eb;
import com.baidu.p055ar.C3264kf;
import com.baidu.p055ar.C3280kv;
import com.baidu.p055ar.InterfaceC3072dn;
import com.baidu.p055ar.InterfaceC3085dv;
import com.baidu.p055ar.audio.AudioParams;
import com.baidu.p055ar.audio.EasyAudio;
import com.baidu.p055ar.audio.EasyAudioCallback;
import com.baidu.p055ar.constants.HttpConstants;
import com.baidu.p055ar.dumixhuman.dumix.DumixConstance;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DigitalAR extends AbstractC3049d implements IDigital, C3089dz.a {
    private static final String TAG = "DigitalAR";

    /* JADX INFO: renamed from: ld */
    private String f14648ld;

    /* JADX INFO: renamed from: pc */
    private IDigitalListener f14649pc;

    /* JADX INFO: renamed from: pd */
    private EasyAudio f14650pd;

    /* JADX INFO: renamed from: pe */
    private InterfaceC3072dn f14651pe;

    /* JADX INFO: renamed from: pf */
    private C3087dx f14652pf;

    /* JADX INFO: renamed from: pg */
    private ScheduledExecutorService f14653pg;

    /* JADX INFO: renamed from: pi */
    private boolean f14655pi;

    /* JADX INFO: renamed from: pj */
    private C3089dz f14656pj;

    /* JADX INFO: renamed from: pl */
    private String f14658pl;

    /* JADX INFO: renamed from: pm */
    private String f14659pm;

    /* JADX INFO: renamed from: ph */
    private Deque<C3073do> f14654ph = new LinkedList();

    /* JADX INFO: renamed from: pk */
    private boolean f14657pk = true;

    /* JADX INFO: renamed from: pn */
    private InterfaceC3085dv f14660pn = new InterfaceC3085dv() { // from class: com.baidu.ar.digital.DigitalAR.1
        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: a */
        public void mo13500a(final C3076dr.a aVar) {
            if (aVar == null) {
                if (DigitalAR.this.f14649pc != null) {
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SOCKET_RESPONSE_FAIL, null);
                    return;
                }
                return;
            }
            String type = aVar.getType();
            type.getClass();
            if (!type.equals(DumixConstance.SUBTITLE_TYPE_QUERY)) {
                if (type.equals(DumixConstance.SUBTITLE_TYPE_REPLY) && DigitalAR.this.f14649pc != null) {
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SUBTITLE_TYPE_REPLY, aVar.getContent());
                    return;
                }
                return;
            }
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SUBTITLE_TYPE_QUERY, aVar.getContent());
                if (aVar.isCompleted()) {
                    DigitalAR.this.stopRecord();
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.RECORD_STOP, aVar.getContent());
                    C3280kv.postDelayed(new Runnable() { // from class: com.baidu.ar.digital.DigitalAR.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DigitalAR.this.sendChatMessage(aVar.getContent());
                        }
                    }, 50L);
                }
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: ab */
        public void mo13502ab(String str) {
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SOCKET_SEND_MESSAGE, str);
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: b */
        public void mo13503b(int i10, String str) {
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SOCKET_ERROR, str);
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: u */
        public void mo13504u(boolean z10) {
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(z10 ? DigitalState.SOCKET_OPEN : DigitalState.SOCKET_CLOSE, null);
            }
        }

        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: a */
        public void mo13499a(C3075dq c3075dq) {
            DigitalAR digitalAR = DigitalAR.this;
            if (c3075dq == null) {
                if (digitalAR.f14649pc != null) {
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SOCKET_RESPONSE_FAIL, null);
                    return;
                }
                return;
            }
            C3073do c3073do = (C3073do) digitalAR.f14654ph.peekLast();
            if (c3073do == null) {
                c3073do = new C3073do();
                c3073do.m13508ac(c3075dq.getBody());
                DigitalAR.this.f14654ph.add(c3073do);
            } else {
                c3073do.m13508ac(c3075dq.getBody());
            }
            DigitalAR.this.f14651pe.mo13507f(c3073do.m13509cV());
            DigitalAR.this.f14651pe.start();
        }

        @Override // com.baidu.p055ar.InterfaceC3085dv
        /* JADX INFO: renamed from: a */
        public void mo13501a(C3076dr.b bVar) throws Throwable {
            if (bVar == null) {
                if (DigitalAR.this.f14649pc != null) {
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.SOCKET_RESPONSE_FAIL, null);
                }
            } else {
                if (bVar.m13532dd() == null || bVar.m13532dd().m13545dh() == null || bVar.m13532dd().m13545dh().m13542dg() == null) {
                    return;
                }
                C3076dr.b.a aVarM13542dg = bVar.m13532dd().m13545dh().m13542dg();
                if (aVarM13542dg.m13537de() != null) {
                    byte[] bArrDecode = C3092ea.decode(aVarM13542dg.m13537de());
                    byte[] bArrM13606j = C3088dy.m13606j(bArrDecode);
                    DigitalAR.this.m13491a(bVar, bArrDecode, bArrM13606j);
                    DigitalAR.this.f14654ph.add(new C3073do(bArrM13606j, aVarM13542dg.m13538df(), bVar.isLast()));
                }
            }
        }
    };

    /* JADX INFO: renamed from: po */
    private EasyAudioCallback f14661po = new EasyAudioCallback() { // from class: com.baidu.ar.digital.DigitalAR.2
        @Override // com.baidu.p055ar.audio.EasyAudioCallback
        public void onAudioFrameAvailable(ByteBuffer byteBuffer, int i10, long j10) {
            if (DigitalAR.this.f14652pf == null || byteBuffer == null) {
                return;
            }
            DigitalAR.this.f14652pf.m13603h(byteBuffer.array());
        }

        @Override // com.baidu.p055ar.audio.EasyAudioCallback
        public void onAudioStart(boolean z10, AudioParams audioParams) {
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(z10 ? DigitalState.RECORD_START : DigitalState.RECORD_ERROR, null);
            }
        }

        @Override // com.baidu.p055ar.audio.EasyAudioCallback
        public void onAudioStop(boolean z10) {
            if (DigitalAR.this.f14649pc != null) {
                DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.RECORD_STOP, null);
            }
        }
    };

    /* JADX INFO: renamed from: pp */
    private Runnable f14662pp = new Runnable() { // from class: com.baidu.ar.digital.DigitalAR.3
        @Override // java.lang.Runnable
        public void run() {
            C3073do c3073do;
            if (DigitalAR.this.f14655pi || DigitalAR.this.f14651pe == null || (c3073do = (C3073do) DigitalAR.this.f14654ph.poll()) == null) {
                return;
            }
            if (c3073do.m13509cV() != null) {
                DigitalAR.this.playAudio(c3073do.m13509cV());
            }
            if (c3073do.m13511cX() != null) {
                DigitalAR.this.setBlendShape(c3073do.m13511cX());
            }
            if (!TextUtils.isEmpty(c3073do.m13510cW())) {
                DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.WIDGET_DATA, c3073do.m13510cW());
            }
            if (c3073do.isLast()) {
                DigitalAR.this.f14654ph.clear();
                if (DigitalAR.this.f14653pg != null) {
                    DigitalAR.this.f14653pg.shutdown();
                }
                if (DigitalAR.this.f14649pc != null) {
                    DigitalAR.this.f14649pc.onDigitalCallback(DigitalState.AUDIO_PLAYER_FINISH, null);
                }
                DigitalAR.this.interruptReading();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13491a(C3076dr.b bVar, byte[] bArr, byte[] bArr2) throws Throwable {
        if (bVar.m13531dc()) {
            C3093eb c3093ebM13605i = C3088dy.m13605i(bArr);
            IDigitalListener iDigitalListener = this.f14649pc;
            if (iDigitalListener != null) {
                iDigitalListener.onDigitalCallback(DigitalState.SOCKET_FIRST_AUDIO_FRAME, null);
            }
            if (c3093ebM13605i != null) {
                int iM13621u = c3093ebM13605i.m13621u(bArr2.length);
                this.f14651pe.start();
                m13498t(iM13621u);
                if (this.f14649pc != null) {
                    this.f14649pc.onDigitalCallback(DigitalState.AUDIO_PLAYER_START, Integer.valueOf(bVar.getFrameSize() * iM13621u));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void interruptReading() {
        InterfaceC3072dn interfaceC3072dn = this.f14651pe;
        if (interfaceC3072dn != null) {
            interfaceC3072dn.stop();
            this.f14654ph.clear();
        }
    }

    /* JADX INFO: renamed from: t */
    private void m13498t(int i10) {
        ScheduledExecutorService scheduledExecutorService = this.f14653pg;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f14653pg = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleAtFixedRate(this.f14662pp, 0L, i10, TimeUnit.MILLISECONDS);
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void initDigital(HashMap<String, Object> map) {
        if (map != null) {
            try {
                this.f14657pk = map.get("socket_enable") == null || Float.parseFloat(map.get("socket_enable").toString()) > LlmConfig.TEMPERATURE_MIN;
            } catch (Exception e10) {
                Log.e(TAG, "setup params mSocketEnable :  " + e10.toString());
            }
            this.f14658pl = map.get("socket_url") == null ? "wss://dusee.baidu.com/digitalhuman-ws" : (String) map.get("socket_url");
            this.f14648ld = map.get(HttpConstants.HTTP_APP_ID) == null ? "i-kgqiz7g0gv22a" : (String) map.get(HttpConstants.HTTP_APP_ID);
            this.f14659pm = map.get("app_key") == null ? "2p78v82ihj8cg04edt17" : (String) map.get("app_key");
        }
        if (m13404t() != null) {
            m13404t().setRenderBlendInput(false);
        }
        if (this.f14651pe == null) {
            this.f14651pe = new C3071dm();
        }
        if (this.f14652pf == null && this.f14657pk) {
            C3087dx c3087dx = new C3087dx(this.f14660pn);
            this.f14652pf = c3087dx;
            c3087dx.m13601c(this.f14658pl, this.f14648ld, this.f14659pm);
        }
        if (this.f14650pd == null) {
            this.f14650pd = EasyAudio.getInstance();
        }
        if (this.f14656pj == null) {
            C3089dz c3089dzM13611do = C3089dz.m13611do();
            this.f14656pj = c3089dzM13611do;
            c3089dzM13611do.m13613a(this);
        }
        this.f14656pj.m13614dq();
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void onCaseCreate(String str) {
        super.onCaseCreate(str);
        C3264kf.m14460ci(TAG + " onCaseCreate casePath: " + str);
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        super.pause();
        C3264kf.m14460ci(TAG + "pause ");
        this.f14655pi = true;
        InterfaceC3072dn interfaceC3072dn = this.f14651pe;
        if (interfaceC3072dn != null) {
            interfaceC3072dn.pause();
        }
        C3087dx c3087dx = this.f14652pf;
        if (c3087dx != null) {
            c3087dx.pause();
        }
        EasyAudio easyAudio = this.f14650pd;
        if (easyAudio != null) {
            easyAudio.stopAudio(this.f14661po);
        }
        C3089dz c3089dz = this.f14656pj;
        if (c3089dz != null) {
            c3089dz.m13615dr();
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void playAudio(byte[] bArr) {
        InterfaceC3072dn interfaceC3072dn = this.f14651pe;
        if (interfaceC3072dn != null) {
            if (!interfaceC3072dn.isPlaying()) {
                this.f14651pe.start();
            }
            this.f14651pe.mo13507f(bArr);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void release() {
        super.release();
        C3264kf.m14460ci(TAG + "release ");
        InterfaceC3072dn interfaceC3072dn = this.f14651pe;
        if (interfaceC3072dn != null) {
            interfaceC3072dn.release();
            this.f14651pe = null;
        }
        C3087dx c3087dx = this.f14652pf;
        if (c3087dx != null) {
            c3087dx.release();
            this.f14652pf = null;
        }
        EasyAudio easyAudio = this.f14650pd;
        if (easyAudio != null) {
            easyAudio.release();
            this.f14650pd = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f14653pg;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
            this.f14653pg = null;
        }
        C3089dz c3089dz = this.f14656pj;
        if (c3089dz != null) {
            c3089dz.release();
            this.f14656pj = null;
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d, com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        super.resume();
        C3264kf.m14460ci(TAG + "resume ");
        this.f14655pi = false;
        InterfaceC3072dn interfaceC3072dn = this.f14651pe;
        if (interfaceC3072dn != null) {
            interfaceC3072dn.resume();
        }
        C3087dx c3087dx = this.f14652pf;
        if (c3087dx != null) {
            c3087dx.resume();
        }
        C3089dz c3089dz = this.f14656pj;
        if (c3089dz != null) {
            c3089dz.m13614dq();
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void sendChatMessage(String str) {
        C3087dx c3087dx = this.f14652pf;
        if (c3087dx != null) {
            c3087dx.m13604i(str, "TEXT_QUERY");
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void sendReadingMessage(String str) {
        C3087dx c3087dx = this.f14652pf;
        if (c3087dx != null) {
            c3087dx.m13604i(str, "TEXT_RENDER");
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setBlendShape(HashMap<String, Double> map) {
        if (m13404t() != null) {
            m13404t().setBlendShape(map);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setDigitalListener(IDigitalListener iDigitalListener) {
        this.f14649pc = iDigitalListener;
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setSkeletonData(HashMap<String, List<Double>> map) {
        if (m13404t() != null) {
            m13404t().setSkeletonData(map);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3049d
    public void setup(HashMap<String, Object> map) {
        C3264kf.m14460ci(TAG + "setup params:  " + map);
        super.setup(map);
        initDigital(map);
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void startRecord() {
        EasyAudio easyAudio = this.f14650pd;
        if (easyAudio != null) {
            easyAudio.startAudio(new AudioParams(), this.f14661po);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void stop() {
        interruptReading();
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void stopRecord() {
        EasyAudio easyAudio = this.f14650pd;
        if (easyAudio != null) {
            easyAudio.stopAudio(this.f14661po);
        }
    }

    @Override // com.baidu.p055ar.C3089dz.a
    public void updateRender() {
        if (m13404t() != null) {
            m13404t().render(-1L);
        }
    }
}
