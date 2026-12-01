package com.baidu.tts;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.tts.aop.tts.ITts;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.aop.tts.TtsFactory;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.SpeechError;
import com.baidu.tts.client.SpeechSynthesizeBag;
import com.baidu.tts.client.SpeechSynthesizer;
import com.baidu.tts.client.SpeechSynthesizerListener;
import com.baidu.tts.client.model.ModelManager;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7979a {

    /* JADX INFO: renamed from: a */
    public ITts f38488a;

    /* JADX INFO: renamed from: b */
    public SpeechSynthesizerListener f38489b;

    /* JADX INFO: renamed from: c */
    public ThreadPoolExecutor f38490c;

    /* JADX INFO: renamed from: d */
    public ModelManager f38491d;

    /* JADX INFO: renamed from: e */
    public TtsListener f38492e = new a();

    /* JADX INFO: renamed from: com.baidu.tts.a$a */
    public class a implements TtsListener {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final boolean m42826a(C8133x4 c8133x4) {
            try {
                int iOrdinal = c8133x4.f39444j.getTtsErrorFlyweight().f38548a.ordinal();
                return iOrdinal == 3 || iOrdinal == 41 || iOrdinal == 62;
            } catch (Exception e10) {
                LoggerProxy.m42870d("SpeechSynthesizerAdapter", "isStopped exception=" + e10.toString());
                return false;
            }
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onError(C8133x4 c8133x4) {
            SpeechError speechError;
            if (C7979a.this.f38489b != null) {
                if (!m42826a(c8133x4)) {
                    String strM42819a = C7979a.m42819a(C7979a.this, c8133x4);
                    C7979a.this.getClass();
                    if (c8133x4 == null) {
                        speechError = new SpeechError();
                        EnumC8131x2 enumC8131x2 = EnumC8131x2.f39371d;
                        speechError.code = -9999;
                        speechError.description = "unknow";
                    } else {
                        TtsError ttsError = c8133x4.f39444j;
                        if (ttsError != null) {
                            int detailCode = ttsError.getDetailCode();
                            String detailMessage = ttsError.getDetailMessage();
                            speechError = new SpeechError();
                            speechError.code = detailCode;
                            speechError.description = detailMessage;
                        } else {
                            LoggerProxy.m42870d("SpeechSynthesizerAdapter", "ttsError is null");
                            speechError = new SpeechError();
                            EnumC8131x2 enumC8131x3 = EnumC8131x2.f39371d;
                            speechError.code = -9999;
                            speechError.description = "unknow";
                        }
                    }
                    C7979a.this.f38489b.onError(strM42819a, speechError);
                }
                LoggerProxy.m42870d("SpeechSynthesizerAdapter", "onError sn = " + c8133x4.f39438d);
            }
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onPlayFinished(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                String strM42819a = C7979a.m42819a(c7979a, c8133x4);
                C7979a.this.getClass();
                TtsError ttsError = c8133x4 != null ? c8133x4.f39444j : null;
                LoggerProxy.m42870d("SpeechSynthesizerAdapter", "get ttsError " + ttsError);
                C8038i2 c8038i2M42948a = C8038i2.m42948a();
                int i10 = C7979a.this.f38488a.getMode().f39308a;
                c8038i2M42948a.m42951a(ttsError, c8133x4.f39438d);
                C7979a.this.f38489b.onSpeechFinish(strM42819a);
            }
            LoggerProxy.m42870d("SpeechSynthesizerAdapter", "onPlayFinished sn = " + c8133x4.f39438d);
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onPlayLipData(C8133x4 c8133x4) {
            if (C7979a.this.f38489b != null) {
                c8133x4.getClass();
                C7979a.m42819a(C7979a.this, c8133x4);
            }
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onPlayProgressUpdate(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                C7979a.this.f38489b.onSpeechProgressChanged(C7979a.m42819a(c7979a, c8133x4), c8133x4.f39440f);
            }
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onPlayStart(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                C7979a.this.f38489b.onSpeechStart(C7979a.m42819a(c7979a, c8133x4));
            }
            LoggerProxy.m42870d("SpeechSynthesizerAdapter", "onPlayStart sn = " + c8133x4.f39438d);
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onSynthesizeDataArrived(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                C7979a.this.f38489b.onSynthesizeDataArrived(C7979a.m42819a(c7979a, c8133x4), c8133x4.f39441g, c8133x4.f39440f, c8133x4.f39436b);
            }
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onSynthesizeFinished(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                C7979a.this.f38489b.onSynthesizeFinish(C7979a.m42819a(c7979a, c8133x4));
            }
            LoggerProxy.m42870d("SpeechSynthesizerAdapter", "onSynthesizeFinished sn = " + c8133x4.f39438d);
        }

        @Override // com.baidu.tts.aop.ttslistener.TtsListener
        public void onSynthesizeStart(C8133x4 c8133x4) {
            C7979a c7979a = C7979a.this;
            if (c7979a.f38489b != null) {
                C7979a.this.f38489b.onSynthesizeStart(C7979a.m42819a(c7979a, c8133x4));
            }
            LoggerProxy.m42870d("SpeechSynthesizerAdapter", "onSynthesizeStart sn = " + c8133x4.f39438d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.a$b */
    public class b implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public List<SpeechSynthesizeBag> f38494a;

        public b(List<SpeechSynthesizeBag> list) {
            this.f38494a = list;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            int size;
            List<SpeechSynthesizeBag> list = this.f38494a;
            if (list == null || (size = list.size()) <= 0) {
                return null;
            }
            for (int i10 = 0; i10 < size; i10++) {
                SpeechSynthesizeBag speechSynthesizeBag = this.f38494a.get(i10);
                if (speechSynthesizeBag != null) {
                    String text = speechSynthesizeBag.getText();
                    String utteranceId = speechSynthesizeBag.getUtteranceId();
                    if (TextUtils.isEmpty(utteranceId)) {
                        utteranceId = String.valueOf(i10);
                        speechSynthesizeBag.setUtteranceId(utteranceId);
                    }
                    if (Thread.currentThread().isInterrupted()) {
                        return null;
                    }
                    C8139y4 c8139y4 = new C8139y4(text, utteranceId);
                    c8139y4.f39485d = EnumC8099s2.SPEAK;
                    C7979a.this.f38488a.speak(c8139y4);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.a$c */
    public class c implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public String f38496a;

        /* JADX INFO: renamed from: b */
        public String f38497b;

        public c(String str, String str2) {
            this.f38496a = str;
            this.f38497b = str2;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            C8139y4 c8139y4 = new C8139y4(this.f38496a, this.f38497b);
            c8139y4.f39485d = EnumC8099s2.SPEAK;
            C7979a.this.f38488a.speak(c8139y4);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.a$d */
    public class d implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public String f38499a;

        /* JADX INFO: renamed from: b */
        public String f38500b;

        public d(String str, String str2) {
            this.f38499a = str;
            this.f38500b = str2;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            C8139y4 c8139y4 = new C8139y4(this.f38499a, this.f38500b);
            c8139y4.f39485d = EnumC8099s2.SYNTHESIZE;
            C7979a.this.f38488a.synthesize(c8139y4);
            return null;
        }
    }

    public C7979a() {
        ITts iTtsM42824c = m42824c();
        this.f38488a = iTtsM42824c;
        iTtsM42824c.setTtsListener(this.f38492e);
    }

    /* JADX INFO: renamed from: a */
    public int m42820a(HashMap<String, String> map) {
        String str = map.get(SpeechSynthesizer.PARAM_TTS_TEXT_MODEL_FILE);
        String str2 = SpeechSynthesizer.PARAM_TTS_SPEECH_MODEL_FILE;
        String str3 = map.get(str2);
        String str4 = SpeechSynthesizer.PARAM_TTS_EXT_SPEECH_MODEL_FILE;
        String str5 = map.get(str4);
        LoggerProxy.m42870d("SpeechSynthesizerAdapter", "textModelPath = " + str + " , speechModelPath = " + str3 + ", speechExtFilePath = " + str5 + ", tacSubganSpeakerAttr = " + map.get(SpeechSynthesizer.PARAM_TTS_TAC_SUBGAN_SPEAKER_ATTR));
        if (TextUtils.isEmpty(str5)) {
            map.put(str2, str3);
        } else {
            map.put(str2, str5);
            map.put(str4, str3);
        }
        return this.f38488a.loadSuitedModel(map);
    }

    /* JADX INFO: renamed from: b */
    public ModelManager m42823b() {
        if (this.f38491d == null) {
            this.f38491d = new ModelManager(C8011e3.m42903e().m42905c());
        }
        return this.f38491d;
    }

    /* JADX INFO: renamed from: c */
    public final ITts m42824c() {
        return (ITts) new TtsFactory().makeProxy();
    }

    /* JADX INFO: renamed from: d */
    public final void m42825d() {
        ThreadPoolExecutor threadPoolExecutor = this.f38490c;
        if (threadPoolExecutor != null) {
            if (!threadPoolExecutor.isShutdown()) {
                this.f38490c.shutdownNow();
            }
            try {
                LoggerProxy.m42870d("SpeechSynthesizerAdapter", "isTerminated=" + this.f38490c.awaitTermination(6000L, TimeUnit.MILLISECONDS));
            } catch (InterruptedException unused) {
                LoggerProxy.m42870d("SpeechSynthesizerAdapter", "InterruptedException");
            }
            this.f38490c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m42819a(C7979a c7979a, C8133x4 c8133x4) {
        C8139y4 c8139y4;
        c7979a.getClass();
        if (c8133x4 != null && (c8139y4 = c8133x4.f39443i) != null) {
            return c8139y4.f39484c;
        }
        LoggerProxy.m42870d("SpeechSynthesizerAdapter", "getUtteranceId null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized ExecutorService m42822a() {
        try {
            if (this.f38490c == null) {
                this.f38490c = new C8002d1(15000, new ThreadFactoryC7983a3("bdtts-SpeechSynthesizerPoolThread"), new ThreadPoolExecutor.AbortPolicy());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f38490c;
    }

    /* JADX INFO: renamed from: a */
    public final int m42821a(Callable<Void> callable) {
        try {
            m42822a().submit(callable);
            return 0;
        } catch (RejectedExecutionException unused) {
            Log.e("bdtts-Queue", " count=" + ((ThreadPoolExecutor) m42822a()).getQueue().size());
            return SpeechSynthesizer.ERROR_QUEUE_IS_FULL;
        } catch (Exception e10) {
            LoggerProxy.m42870d("SpeechSynthesizerAdapter", e10.toString());
            return SpeechSynthesizer.ERROR_QUEUE_IS_FULL;
        }
    }
}
