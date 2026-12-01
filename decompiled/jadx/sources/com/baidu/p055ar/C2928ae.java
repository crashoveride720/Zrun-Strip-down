package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.util.Log;
import android.view.Surface;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.constants.HttpConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.ae */
/* JADX INFO: loaded from: classes.dex */
public class C2928ae {
    public static final String TAG = "ae";

    /* JADX INFO: renamed from: fS */
    private static C2928ae f13954fS;

    /* JADX INFO: renamed from: fj */
    private Timer f13960fj;

    /* JADX INFO: renamed from: fk */
    private TimerTask f13961fk;

    /* JADX INFO: renamed from: fb */
    private int f13958fb = 0;

    /* JADX INFO: renamed from: fc */
    private boolean f13959fc = false;

    /* JADX INFO: renamed from: fT */
    private ConcurrentHashMap<String, b> f13955fT = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: fV */
    private InterfaceC2940aq f13957fV = new InterfaceC2940aq() { // from class: com.baidu.ar.ae.1
        @Override // com.baidu.p055ar.InterfaceC2940aq
        /* JADX INFO: renamed from: a */
        public void mo12895a(C2958au.a aVar) {
            C2928ae.this.m12890b((a) null, true);
        }

        @Override // com.baidu.p055ar.InterfaceC2940aq
        /* JADX INFO: renamed from: aL */
        public void mo12896aL() {
            C2928ae.this.m12885a((a) null, true);
        }
    };

    /* JADX INFO: renamed from: fU */
    private Map<String, Integer> f13956fU = new Hashtable();

    /* JADX INFO: renamed from: com.baidu.ar.ae$a */
    public interface a {
    }

    /* JADX INFO: renamed from: com.baidu.ar.ae$b */
    public static class b {

        /* JADX INFO: renamed from: fZ */
        String f13984fZ;

        /* JADX INFO: renamed from: fu */
        MediaPlayer f13985fu;

        /* JADX INFO: renamed from: ga */
        SurfaceTexture f13987ga;

        /* JADX INFO: renamed from: gb */
        int f13988gb;

        /* JADX INFO: renamed from: gc */
        boolean f13989gc = false;

        /* JADX INFO: renamed from: fv */
        C2930ag f13986fv = new C2930ag();
    }

    private C2928ae() {
        C2957at.m13017a(this.f13957fV);
    }

    /* JADX INFO: renamed from: A */
    private MediaPlayer m12866A(String str) {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap == null || concurrentHashMap.get(str) == null) {
            return null;
        }
        return this.f13955fT.get(str).f13985fu;
    }

    /* JADX INFO: renamed from: a */
    private void m12867a(a aVar, String str, String str2, int i10, MediaPlayer.OnCompletionListener onCompletionListener, boolean z10, String str3, final long j10) {
        MediaPlayer mediaPlayer;
        try {
            if (this.f13955fT.containsKey(str)) {
                b bVar = this.f13955fT.get(str);
                if (bVar == null || (mediaPlayer = bVar.f13985fu) == null) {
                    return;
                }
                mediaPlayer.reset();
                bVar.f13985fu.setDataSource(str2);
                bVar.f13985fu.setLooping(z10);
                bVar.f13985fu.setOnCompletionListener(onCompletionListener);
                bVar.f13985fu.prepareAsync();
                bVar.f13984fZ = str2;
                return;
            }
            final b bVar2 = new b();
            bVar2.f13984fZ = str2;
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            bVar2.f13985fu = mediaPlayer2;
            mediaPlayer2.setDataSource(str2);
            bVar2.f13988gb = i10;
            bVar2.f13987ga = new SurfaceTexture(i10);
            bVar2.f13986fv.f13995gh = Long.valueOf(str).longValue();
            bVar2.f13986fv.f13996gi = str3;
            bVar2.f13985fu.setSurface(new Surface(bVar2.f13987ga));
            bVar2.f13985fu.setOnCompletionListener(onCompletionListener);
            bVar2.f13985fu.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.baidu.ar.ae.4
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer3, int i11, int i12) {
                    b bVar3 = bVar2;
                    C2930ag c2930ag = bVar3.f13986fv;
                    c2930ag.f13999gl = "ERROR";
                    c2930ag.f14000gm = i11;
                    C2928ae.m12868a(bVar3);
                    return true;
                }
            });
            bVar2.f13985fu.setLooping(z10);
            bVar2.f13985fu.prepareAsync();
            C2941ar.m12995b(TAG, "wrapper.mMediaPlayer.prepareAsync()");
            bVar2.f13985fu.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.baidu.ar.ae.5
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer3) {
                    String str4 = C2928ae.TAG;
                    C2941ar.m12995b(str4, "mMediaPlayer onPrepared");
                    b bVar3 = bVar2;
                    C2930ag c2930ag = bVar3.f13986fv;
                    c2930ag.f13999gl = "STATUS";
                    c2930ag.f14001gn = "prepared";
                    C2928ae.m12868a(bVar3);
                    if (ARPEngine.getInstance().isEngineCanAccess() && !ARPEngine.getInstance().isPaused()) {
                        C2928ae.this.m12870aC();
                        try {
                            if (bVar2.f13985fu.getDuration() >= 0) {
                                long duration = bVar2.f13985fu.getDuration();
                                long j11 = j10;
                                if (duration <= j11 || j11 < 0) {
                                    bVar2.f13985fu.seekTo(0);
                                } else {
                                    bVar2.f13985fu.seekTo((int) j11);
                                }
                            }
                            C2941ar.m12995b(str4, "mMediaPlayer start");
                            bVar2.f13985fu.start();
                            bVar2.f13986fv.f14001gn = "playing";
                        } catch (Exception e10) {
                            e10.fillInStackTrace();
                        }
                    }
                }
            });
            bVar2.f13985fu.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.baidu.ar.ae.6
                @Override // android.media.MediaPlayer.OnBufferingUpdateListener
                public void onBufferingUpdate(MediaPlayer mediaPlayer3, int i11) {
                    b bVar3 = bVar2;
                    C2930ag c2930ag = bVar3.f13986fv;
                    c2930ag.f13999gl = "INFO";
                    c2930ag.f14003gp = i11;
                    C2928ae.m12868a(bVar3);
                }
            });
            bVar2.f13985fu.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.baidu.ar.ae.7
                @Override // android.media.MediaPlayer.OnInfoListener
                public boolean onInfo(MediaPlayer mediaPlayer3, int i11, int i12) {
                    String str4;
                    b bVar3 = bVar2;
                    C2930ag c2930ag = bVar3.f13986fv;
                    c2930ag.f13999gl = "INFO";
                    if (i11 == 701) {
                        str4 = "buffer_start";
                    } else {
                        if (i11 != 702) {
                            return false;
                        }
                        str4 = "buffer_end";
                    }
                    c2930ag.f14002go = str4;
                    C2928ae.m12868a(bVar3);
                    return false;
                }
            });
            ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
            if (concurrentHashMap == null || str == null) {
                return;
            }
            concurrentHashMap.put(str, bVar2);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aC */
    public synchronized void m12870aC() {
        if (this.f13960fj == null) {
            this.f13960fj = new Timer();
            TimerTask timerTask = new TimerTask() { // from class: com.baidu.ar.ae.8
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    b bVar;
                    C2930ag c2930ag;
                    if (C2928ae.this.f13955fT != null) {
                        for (Map.Entry entry : C2928ae.this.f13955fT.entrySet()) {
                            if (entry != null && (bVar = (b) entry.getValue()) != null && (c2930ag = bVar.f13986fv) != null && c2930ag.f14001gn == "playing") {
                                C2928ae.m12868a((b) entry.getValue());
                            }
                        }
                    }
                }
            };
            this.f13961fk = timerTask;
            this.f13960fj.scheduleAtFixedRate(timerTask, 0L, 200L);
        }
    }

    /* JADX INFO: renamed from: aK */
    public static synchronized C2928ae m12871aK() {
        try {
            if (f13954fS == null) {
                f13954fS = new C2928ae();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13954fS;
    }

    /* JADX INFO: renamed from: b */
    private static void m12874b(C2930ag c2930ag) {
        if (c2930ag == null) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", String.valueOf(c2930ag.f13995gh));
        map.put("target", c2930ag.f13996gi);
        HashMap map2 = new HashMap();
        map2.put("play_status", c2930ag.f14001gn);
        map2.put("buffer_status", c2930ag.f14002go);
        map2.put("duration", String.valueOf(c2930ag.f13997gj));
        map2.put("buffer_progress", String.valueOf(c2930ag.f14003gp));
        map2.put("play_progress", String.valueOf((int) (c2930ag.f14004gq * 100.0f)));
        map.put("msg_data", map2);
        ARPMessage.getInstance().sendMessage(ARPMessageType.MSG_TYPE_VIDEO_PLAY_INFO_UPDATE, map);
    }

    private static void releaseInstance() {
        f13954fS = null;
    }

    /* JADX INFO: renamed from: z */
    private void m12877z(String str) {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap == null || concurrentHashMap.get(str) == null) {
            return;
        }
        this.f13955fT.remove(str);
    }

    /* JADX INFO: renamed from: B */
    public b m12878B(String str) {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap != null) {
            return concurrentHashMap.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public int m12879C(String str) {
        b bVarM12878B = m12878B(str);
        if (bVarM12878B != null) {
            return bVarM12878B.f13988gb;
        }
        return 0;
    }

    /* JADX INFO: renamed from: D */
    public SurfaceTexture m12880D(String str) {
        b bVar;
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap == null || (bVar = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return bVar.f13987ga;
    }

    /* JADX INFO: renamed from: aB */
    public void m12888aB() {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, b> entry : concurrentHashMap.entrySet()) {
                if (entry != null) {
                    m12882a((a) null, entry.getKey());
                    entry.getValue().f13987ga = null;
                    entry.getValue().f13986fv.f13999gl = "STATUS";
                    entry.getValue().f13986fv.f14001gn = "unstarted";
                    entry.getValue().f13989gc = false;
                    m12868a(entry.getValue());
                    MediaPlayer mediaPlayer = entry.getValue().f13985fu;
                    if (mediaPlayer != null) {
                        try {
                            C2941ar.m12995b(TAG, "releaseMediaPlayer");
                            mediaPlayer.release();
                        } catch (Exception unused) {
                            System.out.println("player release Exception");
                        }
                    }
                }
            }
            this.f13955fT.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12893c(C2933aj c2933aj, final HashMap<String, Object> map) {
        m12892c(1026, map);
        C2941ar.m12995b(TAG, "mMediaPlayer resumeVideo");
        m12889b(new a() { // from class: com.baidu.ar.ae.2
        }, c2933aj.getId());
    }

    /* JADX INFO: renamed from: d */
    public void m12894d(C2933aj c2933aj, final HashMap<String, Object> map) {
        m12892c(1028, map);
        m12882a(new a() { // from class: com.baidu.ar.ae.3
        }, c2933aj.getId());
    }

    public synchronized void release() {
        try {
            Timer timer = this.f13960fj;
            if (timer != null) {
                timer.cancel();
                this.f13960fj.purge();
                this.f13960fj = null;
                TimerTask timerTask = this.f13961fk;
                if (timerTask != null) {
                    timerTask.cancel();
                    this.f13961fk = null;
                }
            }
            C2957at.m13018b(this.f13957fV);
            m12888aB();
            releaseInstance();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12892c(int i10, HashMap<String, Object> map) {
        ARPMessage.getInstance().sendMessage(i10, map);
    }

    /* JADX INFO: renamed from: b */
    public void m12889b(a aVar, String str) {
        if (ARPEngine.getInstance().isPaused()) {
            return;
        }
        MediaPlayer mediaPlayerM12866A = m12866A(str);
        b bVarM12878B = m12878B(str);
        if (bVarM12878B == null) {
            return;
        }
        String str2 = bVarM12878B.f13986fv.f14001gn;
        if ((str2 == "paused" || str2 == "prepared") && mediaPlayerM12866A != null) {
            C2941ar.m12995b(TAG, "mMediaPlayer start");
            m12870aC();
            mediaPlayerM12866A.start();
            C2930ag c2930ag = bVarM12878B.f13986fv;
            c2930ag.f13999gl = "STATUS";
            c2930ag.f14001gn = "playing";
            m12868a(bVarM12878B);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m12890b(a aVar, boolean z10) {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, b> entry : concurrentHashMap.entrySet()) {
                if (!z10 || (entry != null && entry.getValue() != null && entry.getValue().f13989gc)) {
                    m12889b(aVar, entry.getKey());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m12873b(b bVar) {
        MediaPlayer mediaPlayer;
        if (bVar == null || (mediaPlayer = bVar.f13985fu) == null) {
            return;
        }
        C2930ag c2930ag = bVar.f13986fv;
        String str = c2930ag.f14001gn;
        if (str == "playing" || str == "paused") {
            try {
                int duration = mediaPlayer.getDuration();
                c2930ag.f13997gj = duration;
                if (duration <= 0) {
                    c2930ag.f14004gq = LlmConfig.TEMPERATURE_MIN;
                } else {
                    c2930ag.f14004gq = (bVar.f13985fu.getCurrentPosition() * 1.0f) / c2930ag.f13997gj;
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else if (str == "finished") {
            c2930ag.f14004gq = 1.0f;
        }
        if (c2930ag.f14004gq > 1.0f) {
            c2930ag.f14004gq = 1.0f;
        }
        if (c2930ag.f14004gq < LlmConfig.TEMPERATURE_MIN) {
            c2930ag.f14004gq = LlmConfig.TEMPERATURE_MIN;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m12891b(C2933aj c2933aj, final HashMap<String, Object> map) {
        m12892c(1024, map);
        m12884a(new a() { // from class: com.baidu.ar.ae.11
        }, c2933aj.getId(), false);
    }

    /* JADX INFO: renamed from: a */
    public void m12882a(a aVar, String str) {
        b bVarM12878B = m12878B(str);
        if (bVarM12878B != null) {
            C2930ag c2930ag = bVarM12878B.f13986fv;
            c2930ag.f13999gl = "STATUS";
            c2930ag.f14001gn = "unstarted";
            m12868a(bVarM12878B);
        }
        MediaPlayer mediaPlayerM12866A = m12866A(str);
        if (mediaPlayerM12866A != null) {
            C2941ar.m12995b(TAG, "mMediaPlayer stopPlay");
            C2924aa.m12823a(mediaPlayerM12866A);
            m12877z(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m12881a(Map<String, Integer> map, String str) {
        Integer num = map.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public void m12883a(a aVar, String str, String str2, MediaPlayer.OnCompletionListener onCompletionListener, int i10, int i11, String str3, long j10) {
        m12867a(aVar, str, str2, i10, onCompletionListener, false, str3, j10);
    }

    /* JADX INFO: renamed from: a */
    public void m12884a(a aVar, String str, boolean z10) {
        MediaPlayer mediaPlayerM12866A = m12866A(str);
        if (mediaPlayerM12866A != null) {
            try {
                if (mediaPlayerM12866A.isPlaying()) {
                    b bVarM12878B = m12878B(str);
                    if (bVarM12878B != null) {
                        C2930ag c2930ag = bVarM12878B.f13986fv;
                        c2930ag.f13999gl = "STATUS";
                        c2930ag.f14001gn = "paused";
                        bVarM12878B.f13989gc = z10;
                        m12868a(bVarM12878B);
                    }
                    C2941ar.m12995b(TAG, "mMediaPlayer pause");
                    mediaPlayerM12866A.pause();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12885a(a aVar, boolean z10) {
        ConcurrentHashMap<String, b> concurrentHashMap = this.f13955fT;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, b>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                m12884a(aVar, it.next().getKey(), z10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m12868a(b bVar) {
        if (bVar == null) {
            return;
        }
        m12873b(bVar);
        m12874b(bVar.f13986fv);
        C2930ag c2930ag = bVar.f13986fv;
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", Integer.valueOf(ARPMessageType.MSG_TYPE_VIDEO));
        HashMap map2 = new HashMap();
        map2.put("action_id", String.valueOf(c2930ag.f13995gh));
        map2.put("platform", HttpConstants.OS_TYPE_VALUE);
        map2.put("type", c2930ag.f13999gl);
        HashMap map3 = new HashMap();
        map3.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(c2930ag.f14000gm));
        map3.put("buffer_status", c2930ag.f14002go);
        map3.put("buffer_progress", Integer.valueOf(c2930ag.f14003gp));
        map3.put("play_status", c2930ag.f14001gn);
        map3.put("play_progress", Integer.valueOf((int) (c2930ag.f14004gq * 100.0f)));
        map2.put("data", map3);
        map.put("msg_data", map2);
        ARPMessage.getInstance().sendMessage(1902, map);
    }

    /* JADX INFO: renamed from: a */
    public void m12886a(final C2933aj c2933aj, final HashMap<String, Object> map) {
        if (c2933aj.m12907aM() > 1) {
            this.f13956fU.put(c2933aj.getId(), Integer.valueOf(c2933aj.m12907aM()));
        }
        m12892c(1022, map);
        m12883a(new a() { // from class: com.baidu.ar.ae.9
        }, c2933aj.getId(), c2933aj.getUrl(), new MediaPlayer.OnCompletionListener() { // from class: com.baidu.ar.ae.10
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                C2933aj c2933aj2;
                C2928ae c2928ae;
                int iM12881a;
                if (C2928ae.this.f13956fU == null || (c2933aj2 = c2933aj) == null) {
                    return;
                }
                b bVarM12878B = C2928ae.this.m12878B(c2933aj2.getId());
                if (bVarM12878B != null) {
                    C2930ag c2930ag = bVarM12878B.f13986fv;
                    c2930ag.f13999gl = "STATUS";
                    c2930ag.f14001gn = "finished";
                    C2928ae.m12868a(bVarM12878B);
                    if (c2933aj.m12909aO()) {
                        C2928ae.this.m12886a(c2933aj, map);
                        return;
                    }
                }
                if (C2928ae.this.f13956fU.size() <= 0 || (iM12881a = (c2928ae = C2928ae.this).m12881a(c2928ae.f13956fU, c2933aj.getId())) <= 1) {
                    C2928ae.this.m12892c(1030, map);
                    return;
                }
                int i10 = iM12881a - 1;
                C2928ae.this.f13956fU.put(c2933aj.getId(), Integer.valueOf(i10));
                c2933aj.m12912f(i10);
                C2928ae.this.m12886a(c2933aj, map);
            }
        }, c2933aj.m12910aP(), c2933aj.m12907aM(), c2933aj.getTargetName(), c2933aj.m12908aN());
    }

    /* JADX INFO: renamed from: a */
    public void m12887a(String str, int i10) {
        b bVar = this.f13955fT.get(str);
        if (bVar != null) {
            bVar.f13987ga = new SurfaceTexture(i10);
            try {
                bVar.f13985fu.setSurface(new Surface(bVar.f13987ga));
            } catch (Exception unused) {
                Log.i("VideoPlayerManager", "MediaPlayer setSurface failed.");
            }
            bVar.f13988gb = i10;
        }
    }
}
