package com.baidu.p055ar;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.baidu.p055ar.arplay.core.engine.ARPEngine;
import com.baidu.p055ar.arplay.core.message.ARPMessage;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.constants.HttpConstants;
import com.zijun.voicelib.common.VoiceErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.aa */
/* JADX INFO: loaded from: classes.dex */
public final class C2924aa {

    /* JADX INFO: renamed from: fa */
    private static C2924aa f13887fa;

    /* JADX INFO: renamed from: fd */
    private static ConcurrentHashMap<String, a> f13888fd;

    /* JADX INFO: renamed from: fe */
    private static HandlerThread f13889fe;

    /* JADX INFO: renamed from: fg */
    private static b f13891fg;

    /* JADX INFO: renamed from: fi */
    private static Map<String, Integer> f13892fi;

    /* JADX INFO: renamed from: fj */
    private static Timer f13893fj;

    /* JADX INFO: renamed from: fk */
    private static TimerTask f13894fk;

    /* JADX INFO: renamed from: fh */
    private Map<String, Integer> f13898fh;
    private Handler mHandler;

    /* JADX INFO: renamed from: ff */
    private static Handler f13890ff = new Handler(Looper.getMainLooper());
    public static final String TAG = C2924aa.class.getSimpleName();

    /* JADX INFO: renamed from: fl */
    private static Runnable f13895fl = new Runnable() { // from class: com.baidu.ar.aa.1
        @Override // java.lang.Runnable
        public void run() {
            if (C2924aa.f13889fe != null) {
                C2924aa.f13889fe.quit();
                HandlerThread unused = C2924aa.f13889fe = null;
            }
        }
    };

    /* JADX INFO: renamed from: fb */
    private int f13896fb = 0;

    /* JADX INFO: renamed from: fc */
    private boolean f13897fc = false;

    /* JADX INFO: renamed from: fm */
    private Handler.Callback f13899fm = new Handler.Callback() { // from class: com.baidu.ar.aa.8
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (!ARPEngine.getInstance().isEngineCanAccess()) {
                return false;
            }
            switch (message.what) {
                case VoiceErrorCode.LLM_RATE_LIMITED /* 3004 */:
                    C2924aa.this.m12839a(message);
                    return false;
                case VoiceErrorCode.LLM_INVALID_REQUEST /* 3005 */:
                    C2924aa.this.m12845b(message);
                    return false;
                case 3006:
                    C2924aa.this.m12849c(message);
                    return false;
                case 3007:
                    C2924aa.this.m12854e(message);
                    return false;
                case 3008:
                    C2924aa.this.m12856f(message);
                    return false;
                case 3009:
                    C2924aa.this.m12852d(message);
                    return false;
                default:
                    return false;
            }
        }
    };

    /* JADX INFO: renamed from: com.baidu.ar.aa$a */
    public static class a {

        /* JADX INFO: renamed from: fu */
        MediaPlayer f13926fu;

        /* JADX INFO: renamed from: fv */
        C2930ag f13927fv = new C2930ag();
    }

    /* JADX INFO: renamed from: com.baidu.ar.aa$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo12859a(Exception exc);

        void onResult(boolean z10);
    }

    /* JADX INFO: renamed from: com.baidu.ar.aa$c */
    public class c implements b {
        public c(b bVar) {
            b unused = C2924aa.f13891fg = bVar;
        }

        @Override // com.baidu.p055ar.C2924aa.b
        /* JADX INFO: renamed from: a */
        public void mo12859a(final Exception exc) {
            if (C2924aa.f13891fg == null) {
                return;
            }
            C2924aa.f13890ff.post(new Runnable() { // from class: com.baidu.ar.aa.c.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C2924aa.f13891fg != null) {
                        C2924aa.f13891fg.mo12859a(exc);
                    }
                }
            });
        }

        @Override // com.baidu.p055ar.C2924aa.b
        public void onResult(final boolean z10) {
            if (C2924aa.f13891fg == null) {
                return;
            }
            C2924aa.f13890ff.post(new Runnable() { // from class: com.baidu.ar.aa.c.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C2924aa.f13891fg != null) {
                        C2924aa.f13891fg.onResult(z10);
                    }
                }
            });
        }
    }

    private C2924aa() {
        synchronized (C2924aa.class) {
            try {
                if (f13889fe == null) {
                    HandlerThread handlerThread = new HandlerThread("MediaPlayerThread");
                    f13889fe = handlerThread;
                    handlerThread.start();
                } else {
                    f13890ff.removeCallbacks(f13895fl);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mHandler = new Handler(f13889fe.getLooper(), this.f13899fm);
        this.f13898fh = new Hashtable();
        f13892fi = new Hashtable();
    }

    /* JADX INFO: renamed from: a */
    public static a m12820a(final a aVar, final String str, String str2, AssetFileDescriptor assetFileDescriptor, MediaPlayer.OnCompletionListener onCompletionListener, int i10, String str3, final long j10) {
        if ((TextUtils.isEmpty(str2) && assetFileDescriptor == null) || aVar == null) {
            return aVar;
        }
        aVar.f13927fv.f13995gh = C2956as.m13015a((Object) str, 0L);
        C2930ag c2930ag = aVar.f13927fv;
        c2930ag.f13998gk = str;
        c2930ag.f13996gi = str3;
        MediaPlayer mediaPlayer = aVar.f13926fu;
        if (onCompletionListener != null) {
            mediaPlayer.setOnCompletionListener(onCompletionListener);
        }
        try {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.seekTo(0);
                mediaPlayer.stop();
            }
            mediaPlayer.setAudioStreamType(3);
            mediaPlayer.reset();
            if (!TextUtils.isEmpty(str2)) {
                mediaPlayer.setDataSource(str2);
            } else if (assetFileDescriptor != null) {
                mediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
            }
            mediaPlayer.prepareAsync();
            mediaPlayer.setLooping(false);
            C2941ar.m12995b(TAG, "wrapper.mMediaPlayer.prepareAsync()");
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.baidu.ar.aa.11
                @Override // android.media.MediaPlayer.OnPreparedListener
                public void onPrepared(MediaPlayer mediaPlayer2) {
                    String str4 = C2924aa.TAG;
                    C2941ar.m12995b(str4, "mMediaPlayer onPrepared");
                    a aVar2 = aVar;
                    C2930ag c2930ag2 = aVar2.f13927fv;
                    c2930ag2.f13999gl = "STATUS";
                    c2930ag2.f14001gn = "prepared";
                    C2924aa.m12824a(aVar2);
                    if (ARPEngine.getInstance().isPaused() || C2924aa.f13892fi == null || C2924aa.f13892fi.get(str) == null) {
                        return;
                    }
                    if (((Integer) C2924aa.f13892fi.get(str)).intValue() == 3004 || ((Integer) C2924aa.f13892fi.get(str)).intValue() == 3007) {
                        C2924aa.m12828aC();
                        try {
                            if (aVar.f13926fu.getDuration() >= 0) {
                                long duration = aVar.f13926fu.getDuration();
                                long j11 = j10;
                                if (duration <= j11 || j11 < 0) {
                                    aVar.f13926fu.seekTo(0);
                                } else {
                                    aVar.f13926fu.seekTo((int) j11);
                                }
                            }
                            C2941ar.m12995b(str4, "mMediaPlayer start");
                            aVar.f13926fu.start();
                            aVar.f13927fv.f14001gn = "playing";
                        } catch (Exception e10) {
                            C2924aa.m12823a(aVar.f13926fu);
                            e10.printStackTrace();
                        }
                    }
                }
            });
            aVar.f13926fu.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.baidu.ar.aa.12
                @Override // android.media.MediaPlayer.OnBufferingUpdateListener
                public void onBufferingUpdate(MediaPlayer mediaPlayer2, int i11) {
                    a aVar2 = aVar;
                    C2930ag c2930ag2 = aVar2.f13927fv;
                    c2930ag2.f13999gl = "INFO";
                    c2930ag2.f14003gp = i11;
                    C2924aa.m12824a(aVar2);
                }
            });
            aVar.f13926fu.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.baidu.ar.aa.13
                @Override // android.media.MediaPlayer.OnInfoListener
                public boolean onInfo(MediaPlayer mediaPlayer2, int i11, int i12) {
                    String str4;
                    a aVar2 = aVar;
                    C2930ag c2930ag2 = aVar2.f13927fv;
                    c2930ag2.f13999gl = "INFO";
                    if (i11 == 701) {
                        str4 = "buffer_start";
                    } else {
                        if (i11 != 702) {
                            return false;
                        }
                        str4 = "buffer_end";
                    }
                    c2930ag2.f14002go = str4;
                    C2924aa.m12824a(aVar2);
                    return false;
                }
            });
            return aVar;
        } catch (IOException e10) {
            e = e10;
            e.printStackTrace();
            return aVar;
        } catch (IllegalArgumentException e11) {
            e = e11;
            e.printStackTrace();
            return aVar;
        } catch (IllegalStateException e12) {
            e = e12;
            e.printStackTrace();
            return aVar;
        } catch (SecurityException e13) {
            e = e13;
            e.printStackTrace();
            return aVar;
        }
    }

    /* JADX INFO: renamed from: aA */
    public static synchronized C2924aa m12827aA() {
        try {
            if (f13887fa == null) {
                f13887fa = new C2924aa();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13887fa;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aC */
    public static synchronized void m12828aC() {
        if (f13893fj == null) {
            f13893fj = new Timer();
            TimerTask timerTask = new TimerTask() { // from class: com.baidu.ar.aa.14
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    a aVar;
                    C2930ag c2930ag;
                    if (C2924aa.f13888fd != null) {
                        for (Map.Entry entry : C2924aa.f13888fd.entrySet()) {
                            if (entry != null && (aVar = (a) entry.getValue()) != null && (c2930ag = aVar.f13927fv) != null && c2930ag.f14001gn == "playing") {
                                C2924aa.m12824a((a) entry.getValue());
                            }
                        }
                    }
                }
            };
            f13894fk = timerTask;
            f13893fj.scheduleAtFixedRate(timerTask, 0L, 200L);
        }
    }

    /* JADX INFO: renamed from: aB */
    public void m12844aB() {
        this.f13899fm = null;
        Timer timer = f13893fj;
        if (timer != null) {
            timer.cancel();
            f13893fj.purge();
            f13893fj = null;
            f13894fk.cancel();
            f13894fk = null;
        }
        Map<String, Integer> map = f13892fi;
        if (map != null) {
            map.clear();
        }
        ConcurrentHashMap<String, a> concurrentHashMap = f13888fd;
        if (concurrentHashMap != null) {
            try {
                for (a aVar : concurrentHashMap.values()) {
                    C2930ag c2930ag = aVar.f13927fv;
                    c2930ag.f13999gl = "STATUS";
                    c2930ag.f14001gn = "unstarted";
                    m12823a(aVar.f13926fu);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            ConcurrentHashMap<String, a> concurrentHashMap2 = f13888fd;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.clear();
            }
        }
        Map<String, Integer> map2 = this.f13898fh;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m12845b(Message message) {
        Object[] objArr = (Object[]) message.obj;
        b bVar = (b) objArr[0];
        String str = (String) objArr[1];
        f13892fi.put(str, Integer.valueOf(VoiceErrorCode.LLM_INVALID_REQUEST));
        a aVarM12857y = m12857y(str);
        if (aVarM12857y != null) {
            try {
                C2930ag c2930ag = aVarM12857y.f13927fv;
                c2930ag.f13999gl = "STATUS";
                c2930ag.f14001gn = "unstarted";
                m12824a(aVarM12857y);
                C2941ar.m12995b(TAG, "mMediaPlayer stopPlay");
                m12823a(aVarM12857y.f13926fu);
                aVarM12857y.f13926fu = null;
                m12858z(str);
            } catch (Exception e10) {
                e10.printStackTrace();
                if (bVar != null) {
                    bVar.mo12859a(e10);
                    return;
                }
                return;
            }
        }
        if (bVar != null) {
            bVar.onResult(true);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m12849c(Message message) {
        Object[] objArr = (Object[]) message.obj;
        b bVar = (b) objArr[0];
        String str = (String) objArr[1];
        f13892fi.put(str, 3006);
        try {
            a aVarM12857y = m12857y(str);
            MediaPlayer mediaPlayer = aVarM12857y.f13926fu;
            if (mediaPlayer != null && aVarM12857y.f13927fv.f14001gn != "unstarted" && mediaPlayer.isPlaying()) {
                C2930ag c2930ag = aVarM12857y.f13927fv;
                c2930ag.f13999gl = "STATUS";
                c2930ag.f14001gn = "paused";
                m12824a(aVarM12857y);
                C2941ar.m12995b(TAG, "mMediaPlayer pause");
                aVarM12857y.f13926fu.pause();
            }
            if (bVar != null) {
                bVar.onResult(true);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            if (bVar != null) {
                bVar.mo12859a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m12852d(Message message) {
        Object[] objArr = (Object[]) message.obj;
        if (objArr.length < 2) {
            return;
        }
        b bVar = (b) objArr[0];
        String str = (String) objArr[1];
        f13892fi.put(str, 3009);
        try {
            a aVarM12857y = m12857y(str);
            if (aVarM12857y == null || aVarM12857y.f13927fv.f14001gn == "unstarted") {
                return;
            }
            aVarM12857y.f13926fu.seekTo(0);
        } catch (Exception e10) {
            e10.printStackTrace();
            if (bVar != null) {
                bVar.mo12859a(e10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m12854e(Message message) {
        String str;
        long jLongValue;
        if (ARPEngine.getInstance().isPaused()) {
            return;
        }
        Object[] objArr = (Object[]) message.obj;
        if (objArr.length < 5) {
            return;
        }
        b bVar = (b) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[2];
        MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) objArr[3];
        int iIntValue = ((Integer) objArr[4]).intValue();
        if (objArr.length > 6) {
            str = (String) objArr[5];
            jLongValue = ((Long) objArr[6]).longValue();
        } else {
            str = null;
            jLongValue = 0;
        }
        long j10 = jLongValue;
        String str4 = str;
        f13892fi.put(str2, 3007);
        try {
            a aVarM12857y = m12857y(str2);
            if (aVarM12857y != null && !aVarM12857y.f13926fu.isPlaying()) {
                C2930ag c2930ag = aVarM12857y.f13927fv;
                if (c2930ag.f14001gn != "unstarted") {
                    c2930ag.f13999gl = "STATUS";
                    c2930ag.f14001gn = "playing";
                    m12824a(aVarM12857y);
                    C2941ar.m12995b(TAG, "MediaPlayer resume");
                    MediaPlayer mediaPlayer = aVarM12857y.f13926fu;
                    mediaPlayer.seekTo(mediaPlayer.getCurrentPosition());
                    aVarM12857y.f13926fu.start();
                }
            }
            if (bVar != null) {
                bVar.onResult(true);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            m12836b(bVar, str2, str3, onCompletionListener, iIntValue, str4, j10);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m12856f(Message message) {
        b bVar = (b) ((Object[]) message.obj)[0];
        this.f13897fc = false;
        this.f13896fb = 0;
        ConcurrentHashMap<String, a> concurrentHashMap = f13888fd;
        if (concurrentHashMap != null) {
            try {
                for (a aVar : concurrentHashMap.values()) {
                    if (aVar != null) {
                        aVar.f13926fu.release();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            f13888fd.clear();
        }
        if (bVar != null) {
            bVar.onResult(true);
        }
    }

    /* JADX INFO: renamed from: y */
    public a m12857y(String str) {
        if (f13888fd == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return f13888fd.get(str);
    }

    /* JADX INFO: renamed from: z */
    public void m12858z(String str) {
        if (f13888fd == null || TextUtils.isEmpty(str) || !f13888fd.containsKey(str)) {
            return;
        }
        f13888fd.remove(str);
    }

    /* JADX INFO: renamed from: d */
    public void m12853d(C2929af c2929af, final HashMap<String, Object> map) {
        m12848c(1008, map);
        m12846b(new b() { // from class: com.baidu.ar.aa.6
            @Override // com.baidu.p055ar.C2924aa.b
            /* JADX INFO: renamed from: a */
            public void mo12859a(Exception exc) {
                C2924aa.this.m12848c(1010, map);
            }

            @Override // com.baidu.p055ar.C2924aa.b
            public void onResult(boolean z10) {
            }
        }, c2929af.getId());
    }

    /* JADX INFO: renamed from: b */
    private static void m12835b(a aVar) {
        MediaPlayer mediaPlayer;
        if (aVar == null || (mediaPlayer = aVar.f13926fu) == null) {
            return;
        }
        C2930ag c2930ag = aVar.f13927fv;
        String str = c2930ag.f14001gn;
        if (str == "playing" || str == "paused") {
            try {
                int duration = mediaPlayer.getDuration();
                c2930ag.f13997gj = duration;
                if (duration <= 0) {
                    c2930ag.f14004gq = LlmConfig.TEMPERATURE_MIN;
                } else {
                    c2930ag.f14004gq = (aVar.f13926fu.getCurrentPosition() * 1.0f) / c2930ag.f13997gj;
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
    public void m12846b(b bVar, String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage(VoiceErrorCode.LLM_INVALID_REQUEST);
        messageObtainMessage.obj = new Object[]{new c(bVar), str};
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: b */
    private void m12836b(b bVar, String str, String str2, MediaPlayer.OnCompletionListener onCompletionListener, int i10, String str3, long j10) {
        Exception exc;
        a aVarM12857y = m12857y(str);
        m12858z(str);
        if (aVarM12857y != null) {
            try {
                MediaPlayer mediaPlayer = aVarM12857y.f13926fu;
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
            } catch (Exception e10) {
                exc = e10;
                exc.printStackTrace();
                if (bVar == null) {
                    return;
                }
                bVar.mo12859a(exc);
            }
        }
        try {
            a aVarM12838a = m12838a(str, onCompletionListener, null);
            if (aVarM12838a != null) {
                m12820a(aVarM12838a, str, str2, null, onCompletionListener, i10, str3, j10);
            }
            if (bVar != null) {
                bVar.onResult(true);
            }
        } catch (Exception e11) {
            exc = e11;
            exc.printStackTrace();
            if (bVar == null) {
                return;
            }
            bVar.mo12859a(exc);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m12847b(C2929af c2929af, final HashMap<String, Object> map) {
        m12848c(1004, map);
        m12840a(new b() { // from class: com.baidu.ar.aa.3
            @Override // com.baidu.p055ar.C2924aa.b
            /* JADX INFO: renamed from: a */
            public void mo12859a(Exception exc) {
                C2924aa.this.m12848c(1010, map);
            }

            @Override // com.baidu.p055ar.C2924aa.b
            public void onResult(boolean z10) {
            }
        }, c2929af.getId());
    }

    /* JADX INFO: renamed from: c */
    public void m12848c(int i10, HashMap<String, Object> map) {
        ARPMessage.getInstance().sendMessage(i10, map);
    }

    /* JADX INFO: renamed from: c */
    public void m12850c(b bVar, String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage(3009);
        messageObtainMessage.obj = new Object[]{new c(bVar), str};
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: c */
    public void m12851c(final C2929af c2929af, final HashMap<String, Object> map) {
        m12848c(1006, map);
        m12841a(new b() { // from class: com.baidu.ar.aa.4
            @Override // com.baidu.p055ar.C2924aa.b
            /* JADX INFO: renamed from: a */
            public void mo12859a(Exception exc) {
                C2924aa.this.m12848c(1010, map);
            }

            @Override // com.baidu.p055ar.C2924aa.b
            public void onResult(boolean z10) {
            }
        }, c2929af.getId(), c2929af.getUrl(), new MediaPlayer.OnCompletionListener() { // from class: com.baidu.ar.aa.5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                int iM12817a;
                if (C2924aa.this.f13898fh == null) {
                    return;
                }
                a aVarM12857y = C2924aa.this.m12857y(c2929af.getId());
                if (aVarM12857y != null) {
                    C2930ag c2930ag = aVarM12857y.f13927fv;
                    c2930ag.f13999gl = "STATUS";
                    c2930ag.f14001gn = "finished";
                    C2924aa.m12824a(aVarM12857y);
                    if (c2929af.m12900aO()) {
                        C2924aa.this.m12843a(c2929af, map);
                        return;
                    }
                }
                if (C2924aa.this.f13898fh.size() <= 0 || (iM12817a = C2924aa.m12817a((Map<String, Integer>) C2924aa.this.f13898fh, c2929af.getId())) <= 1) {
                    C2924aa.this.m12848c(1009, map);
                    return;
                }
                C2924aa.this.m12843a(c2929af, map);
                int i10 = iM12817a - 1;
                C2924aa.this.f13898fh.put(c2929af.getId(), Integer.valueOf(i10));
                c2929af.m12902f(i10);
            }
        }, c2929af.m12898aM());
    }

    /* JADX INFO: renamed from: a */
    private a m12819a(MediaPlayer.OnCompletionListener onCompletionListener, MediaPlayer.OnErrorListener onErrorListener) {
        C2941ar.m12995b(TAG, "initMediaPlayerInMsg start()");
        try {
            final a aVar = new a();
            MediaPlayer mediaPlayer = new MediaPlayer();
            aVar.f13926fu = mediaPlayer;
            mediaPlayer.setAudioStreamType(3);
            if (onCompletionListener == null) {
                onCompletionListener = new MediaPlayer.OnCompletionListener() { // from class: com.baidu.ar.aa.9
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public void onCompletion(MediaPlayer mediaPlayer2) {
                        C2941ar.m12995b(C2924aa.TAG, "initMediaPlayerInMsg onCompletion()");
                        if (mediaPlayer2 != null) {
                            mediaPlayer2.release();
                        }
                    }
                };
            }
            mediaPlayer.setOnCompletionListener(onCompletionListener);
            if (onErrorListener == null) {
                onErrorListener = new MediaPlayer.OnErrorListener() { // from class: com.baidu.ar.aa.10
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public boolean onError(MediaPlayer mediaPlayer2, int i10, int i11) {
                        C2941ar.m12995b(C2924aa.TAG, "onError: " + i10);
                        a aVar2 = aVar;
                        C2930ag c2930ag = aVar2.f13927fv;
                        c2930ag.f13999gl = "ERROR";
                        c2930ag.f14000gm = i10;
                        C2924aa.m12824a(aVar2);
                        C2924aa.this.m12846b(new b() { // from class: com.baidu.ar.aa.10.1
                            @Override // com.baidu.p055ar.C2924aa.b
                            /* JADX INFO: renamed from: a */
                            public void mo12859a(Exception exc) {
                                C2924aa.this.m12848c(1010, (HashMap<String, Object>) null);
                            }

                            @Override // com.baidu.p055ar.C2924aa.b
                            public void onResult(boolean z10) {
                            }
                        }, aVar.f13927fv.f13998gk);
                        return false;
                    }
                };
            }
            mediaPlayer.setOnErrorListener(onErrorListener);
            return aVar;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m12817a(Map<String, Integer> map, String str) {
        Integer num = map.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: a */
    public a m12838a(String str, MediaPlayer.OnCompletionListener onCompletionListener, MediaPlayer.OnErrorListener onErrorListener) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, a> concurrentHashMap = f13888fd;
        if (concurrentHashMap != null && concurrentHashMap.containsKey(str)) {
            return f13888fd.get(str);
        }
        a aVarM12819a = m12819a(onCompletionListener, onErrorListener);
        if (aVarM12819a == null) {
            return null;
        }
        if (f13888fd == null) {
            f13888fd = new ConcurrentHashMap<>();
        }
        f13888fd.put(str, aVarM12819a);
        return aVarM12819a;
    }

    /* JADX INFO: renamed from: a */
    public static void m12823a(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            try {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12839a(Message message) {
        Object[] objArr = (Object[]) message.obj;
        b bVar = (b) objArr[0];
        String str = (String) objArr[1];
        String str2 = (String) objArr[2];
        MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) objArr[3];
        int iIntValue = ((Integer) objArr[4]).intValue();
        String str3 = (String) objArr[5];
        long jLongValue = ((Long) objArr[6]).longValue();
        f13892fi.put(str, Integer.valueOf(VoiceErrorCode.LLM_RATE_LIMITED));
        m12825a(bVar, str, str2, null, onCompletionListener, null, iIntValue, str3, jLongValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m12824a(a aVar) {
        if (aVar == null) {
            return;
        }
        m12835b(aVar);
        m12826a(aVar.f13927fv);
        C2930ag c2930ag = aVar.f13927fv;
        HashMap<String, Object> map = new HashMap<>();
        map.put("id", Integer.valueOf(ARPMessageType.MSG_TYPE_AUDIO));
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
    public void m12840a(b bVar, String str) {
        Message messageObtainMessage = this.mHandler.obtainMessage(3006);
        messageObtainMessage.obj = new Object[]{new c(bVar), str};
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    private void m12825a(b bVar, String str, String str2, AssetFileDescriptor assetFileDescriptor, MediaPlayer.OnCompletionListener onCompletionListener, MediaPlayer.OnErrorListener onErrorListener, int i10, String str3, long j10) {
        Exception exc;
        try {
            a aVarM12838a = m12838a(str, onCompletionListener, onErrorListener);
            if (aVarM12838a != null) {
                m12820a(aVarM12838a, str, str2, assetFileDescriptor, onCompletionListener, i10, str3, j10);
            }
            if (bVar != null) {
                bVar.onResult(true);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            a aVarM12857y = m12857y(str);
            m12858z(str);
            try {
                MediaPlayer mediaPlayer = aVarM12857y.f13926fu;
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                try {
                    a aVarM12838a2 = m12827aA().m12838a(str, onCompletionListener, onErrorListener);
                    if (aVarM12838a2 != null) {
                        m12820a(aVarM12838a2, str, str2, assetFileDescriptor, onCompletionListener, i10, str3, j10);
                    }
                    if (bVar != null) {
                        bVar.onResult(true);
                    }
                } catch (Exception e11) {
                    exc = e11;
                    exc.printStackTrace();
                    if (bVar == null) {
                        return;
                    }
                    bVar.mo12859a(exc);
                }
            } catch (Exception e12) {
                exc = e12;
                exc.printStackTrace();
                if (bVar == null) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12841a(b bVar, String str, String str2, MediaPlayer.OnCompletionListener onCompletionListener, int i10) {
        Message messageObtainMessage = this.mHandler.obtainMessage(3007);
        messageObtainMessage.obj = new Object[]{new c(bVar), str, str2, onCompletionListener, Integer.valueOf(i10)};
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    public void m12842a(b bVar, String str, String str2, MediaPlayer.OnCompletionListener onCompletionListener, int i10, String str3, long j10) {
        Message messageObtainMessage = this.mHandler.obtainMessage(VoiceErrorCode.LLM_RATE_LIMITED);
        messageObtainMessage.obj = new Object[]{new c(bVar), str, str2, onCompletionListener, Integer.valueOf(i10), str3, Long.valueOf(j10)};
        messageObtainMessage.sendToTarget();
    }

    /* JADX INFO: renamed from: a */
    public void m12843a(final C2929af c2929af, final HashMap<String, Object> map) {
        if (c2929af.m12898aM() > 1) {
            this.f13898fh.put(c2929af.getId(), Integer.valueOf(c2929af.m12898aM()));
        }
        m12848c(1002, map);
        m12842a(new b() { // from class: com.baidu.ar.aa.15
            @Override // com.baidu.p055ar.C2924aa.b
            /* JADX INFO: renamed from: a */
            public void mo12859a(Exception exc) {
                C2924aa.this.m12848c(1010, map);
            }

            @Override // com.baidu.p055ar.C2924aa.b
            public void onResult(boolean z10) {
            }
        }, c2929af.getId(), c2929af.getUrl(), new MediaPlayer.OnCompletionListener() { // from class: com.baidu.ar.aa.2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                int iM12817a;
                String str = C2924aa.TAG;
                C2941ar.m12995b(str, "openAudio mMediaPlayer onCompletion");
                if (C2924aa.this.f13898fh == null) {
                    return;
                }
                a aVarM12857y = C2924aa.this.m12857y(c2929af.getId());
                if (aVarM12857y == null || aVarM12857y.f13927fv.f14001gn != "paused") {
                    if (aVarM12857y != null) {
                        C2930ag c2930ag = aVarM12857y.f13927fv;
                        c2930ag.f13999gl = "STATUS";
                        c2930ag.f14001gn = "finished";
                        C2924aa.m12824a(aVarM12857y);
                        if (c2929af.m12900aO()) {
                            C2941ar.m12995b(str, "openAudio mMediaPlayer onCompletion  isLoopForever open！");
                            C2924aa.this.m12843a(c2929af, map);
                            return;
                        }
                    }
                    if (C2924aa.this.f13898fh.size() <= 0 || (iM12817a = C2924aa.m12817a((Map<String, Integer>) C2924aa.this.f13898fh, c2929af.getId())) <= 1) {
                        C2924aa.this.m12848c(1009, map);
                        mediaPlayer.release();
                        return;
                    }
                    C2941ar.m12995b(str, "openAudio mMediaPlayer onCompletion  count open ！");
                    C2924aa.this.m12843a(c2929af, map);
                    int i10 = iM12817a - 1;
                    C2924aa.this.f13898fh.put(c2929af.getId(), Integer.valueOf(i10));
                    c2929af.m12902f(i10);
                }
            }
        }, c2929af.m12898aM(), c2929af.getTargetName(), c2929af.m12899aN());
    }

    /* JADX INFO: renamed from: a */
    private static void m12826a(C2930ag c2930ag) {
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
        ARPMessage.getInstance().sendMessage(1011, map);
    }

    /* JADX INFO: renamed from: e */
    public void m12855e(C2929af c2929af, final HashMap<String, Object> map) {
        m12848c(ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, map);
        m12850c(new b() { // from class: com.baidu.ar.aa.7
            @Override // com.baidu.p055ar.C2924aa.b
            /* JADX INFO: renamed from: a */
            public void mo12859a(Exception exc) {
                C2924aa.this.m12848c(1010, map);
            }

            @Override // com.baidu.p055ar.C2924aa.b
            public void onResult(boolean z10) {
            }
        }, c2929af.getId());
    }
}
