package com.baidu.tts;

import com.baidu.speechsynthesizer.utility.SpeechDecoder;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.FileUtil;
import com.baidu.tts.tools.PropUtil;
import com.baidu.tts.tools.ResourceTools;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.p259uc.crashsdk.export.LogType;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.l1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8057l1 {

    /* JADX INFO: renamed from: n */
    public static volatile C8057l1 f38969n;

    /* JADX INFO: renamed from: a */
    public SpeechDecoder f38970a;

    /* JADX INFO: renamed from: i */
    public InterfaceC8079p f38978i;

    /* JADX INFO: renamed from: l */
    public Thread f38981l;

    /* JADX INFO: renamed from: b */
    public String f38971b = null;

    /* JADX INFO: renamed from: c */
    public C8133x4 f38972c = null;

    /* JADX INFO: renamed from: d */
    public LinkedBlockingQueue<C8133x4> f38973d = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: e */
    public volatile int f38974e = 0;

    /* JADX INFO: renamed from: f */
    public volatile boolean f38975f = true;

    /* JADX INFO: renamed from: g */
    public Object f38976g = new Object();

    /* JADX INFO: renamed from: h */
    public b f38977h = null;

    /* JADX INFO: renamed from: j */
    public volatile boolean f38979j = false;

    /* JADX INFO: renamed from: k */
    public Semaphore f38980k = new Semaphore(0);

    /* JADX INFO: renamed from: m */
    public volatile boolean f38982m = false;

    /* JADX INFO: renamed from: com.baidu.tts.l1$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoggerProxy.m42872i("StreamDecoder", "stream decoder thread begin runs.");
            while (!C8057l1.this.f38979j) {
                try {
                    C8057l1 c8057l1 = C8057l1.this;
                    c8057l1.f38972c = c8057l1.f38973d.poll(1L, TimeUnit.SECONDS);
                    C8133x4 c8133x4 = C8057l1.this.f38972c;
                    if (c8133x4 != null) {
                        String str = c8133x4.f39438d;
                        if (str == null || str.isEmpty()) {
                            LoggerProxy.m42870d("StreamDecoder", "bag will drop for empty.");
                        } else {
                            String str2 = C8057l1.this.f38971b;
                            if (str2 == null || !str2.equalsIgnoreCase(str)) {
                                synchronized (C8057l1.this.f38976g) {
                                    try {
                                        if (C8057l1.this.f38974e > 0) {
                                            C8057l1.this.f38974e--;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                C8057l1 c8057l2 = C8057l1.this;
                                c8057l2.f38977h = c8057l2.new b(c8057l2.f38972c);
                                SpeechDecoder.setOnDecodedDataListener(C8057l1.this.f38977h);
                                C8057l1 c8057l3 = C8057l1.this;
                                c8057l3.f38971b = c8057l3.f38972c.f39438d;
                            } else {
                                C8057l1 c8057l4 = C8057l1.this;
                                c8057l4.f38977h.m42984a(c8057l4.f38972c);
                            }
                            try {
                                LoggerProxy.m42870d("StreamDecoder", "+++ decode sn=" + str + ", " + C8057l1.this.f38977h.m42983a());
                                C8057l1 c8057l5 = C8057l1.this;
                                b bVar = c8057l5.f38977h;
                                C8133x4 c8133x5 = c8057l5.f38972c;
                                int iM42982a = bVar.m42982a(c8133x5.f39441g, c8133x5.f39439e);
                                if (iM42982a != 0 && iM42982a != 31415926) {
                                    C7997c3 c7997c3M42859a = C7997c3.m42859a();
                                    EnumC8131x2 enumC8131x2 = EnumC8131x2.f39389m;
                                    Throwable th3 = new Throwable("Audio decode failed.");
                                    TtsError ttsErrorM42860a = c7997c3M42859a.m42860a(enumC8131x2);
                                    ttsErrorM42860a.setThrowable(th3);
                                    ttsErrorM42860a.setSN(C8057l1.this.f38972c.f39438d);
                                    C8038i2.m42948a().m42951a(ttsErrorM42860a, C8057l1.this.f38972c.f39438d);
                                }
                                C8057l1 c8057l6 = C8057l1.this;
                                C8133x4 c8133x6 = c8057l6.f38972c;
                                if (c8133x6.f39439e < 0 && iM42982a != 31415926 && c8133x6.f39437c == 0) {
                                    C8057l1.m42979a(c8057l6);
                                }
                                LoggerProxy.m42870d("StreamDecoder", "--- decode sn=" + str + ", ret=" + iM42982a + ", " + C8057l1.this.f38977h.m42985b());
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            LoggerProxy.m42872i("StreamDecoder", "notify thread exit+++");
            C8057l1.this.f38980k.release();
            LoggerProxy.m42872i("StreamDecoder", "notify thread exit---");
            LoggerProxy.m42872i("StreamDecoder", "stream decoder thread end runs.");
        }
    }

    public C8057l1() {
        this.f38970a = null;
        this.f38981l = null;
        this.f38970a = new SpeechDecoder();
        this.f38981l = new Thread(new a());
    }

    /* JADX INFO: renamed from: a */
    public int m42980a(C8133x4 c8133x4) {
        if (this.f38979j) {
            return -1;
        }
        try {
            boolean zOffer = this.f38973d.offer(c8133x4, 1L, TimeUnit.SECONDS);
            if (zOffer) {
                int i10 = c8133x4.f39439e;
                synchronized (this.f38976g) {
                    try {
                        if (this.f38975f) {
                            this.f38974e++;
                            this.f38975f = false;
                        }
                        if (i10 < 0) {
                            this.f38975f = true;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                LoggerProxy.m42870d("StreamDecoder", "new bag accepted sn=" + c8133x4.f39438d + ", index=" + c8133x4.f39439e);
            }
            return zOffer ? 0 : -3;
        } catch (InterruptedException unused) {
            return -2;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m42981b() {
        boolean z10;
        synchronized (this.f38976g) {
            z10 = this.f38974e >= 5;
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static void m42979a(C8057l1 c8057l1) {
        InterfaceC8079p interfaceC8079p;
        synchronized (c8057l1) {
            interfaceC8079p = c8057l1.f38978i;
        }
        if (interfaceC8079p != null) {
            C8133x4 c8133x4 = (C8133x4) c8057l1.f38972c.m42844a();
            c8133x4.f39441g = null;
            c8133x4.f39440f = c8057l1.f38972c.f39440f;
            LoggerProxy.m42870d("StreamDecoder", "send decode finish message.");
            c8057l1.f38978i.onSynthesizeFinished(c8133x4);
            if (Thread.currentThread().isInterrupted()) {
                Thread.interrupted();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8057l1 m42978a() {
        if (f38969n == null) {
            synchronized (C7997c3.class) {
                try {
                    if (f38969n == null) {
                        f38969n = new C8057l1();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38969n;
    }

    /* JADX INFO: renamed from: a */
    public static int m42977a(C8057l1 c8057l1, C8133x4 c8133x4) {
        InterfaceC8079p interfaceC8079p;
        synchronized (c8057l1) {
            interfaceC8079p = c8057l1.f38978i;
        }
        if (interfaceC8079p == null) {
            return 0;
        }
        interfaceC8079p.onSynthesizeDataArrived(c8133x4);
        if (!Thread.currentThread().isInterrupted()) {
            return 0;
        }
        Thread.interrupted();
        return 31415926;
    }

    /* JADX INFO: renamed from: com.baidu.tts.l1$b */
    public class b implements SpeechDecoder.OnDecodedDataListener {

        /* JADX INFO: renamed from: b */
        public byte[] f38985b;

        /* JADX INFO: renamed from: i */
        public File f38992i;

        /* JADX INFO: renamed from: a */
        public double f38984a = 0.0d;

        /* JADX INFO: renamed from: c */
        public int f38986c = 1;

        /* JADX INFO: renamed from: d */
        public int f38987d = 0;

        /* JADX INFO: renamed from: e */
        public int f38988e = 0;

        /* JADX INFO: renamed from: f */
        public boolean f38989f = false;

        /* JADX INFO: renamed from: g */
        public ArrayList f38990g = new ArrayList();

        /* JADX INFO: renamed from: h */
        public FileOutputStream f38991h = null;

        public b(C8133x4 c8133x4) {
            this.f38985b = null;
            this.f38992i = null;
            this.f38985b = new byte[0];
            m42984a(c8133x4);
            LoggerProxy.m42870d("StreamDecoder", "create new DCB");
            if (LoggerProxy.needPrint(2) && PropUtil.needSaveAudio()) {
                String str = ResourceTools.getAppExtDir() + "audio_dump/" + c8133x4.m43049b();
                FileUtil.createDir(str);
                this.f38992i = new File(str);
                LoggerProxy.m42870d("StreamDecoder", "AudioDumpDir: ".concat(str));
            }
        }

        /* JADX INFO: renamed from: a */
        public int m42982a(byte[] bArr, int i10) {
            C8133x4 c8133x4 = C8057l1.this.f38972c;
            int iDecodeWithCallback = 0;
            if (c8133x4.f39442h == EnumC8052k2.PCM) {
                if (c8133x4.f39441g != null) {
                    this.f38990g.add(Long.valueOf(System.currentTimeMillis()));
                    if ((c8133x4.f39439e >= 0 || c8133x4.f39436b != 1) && (iDecodeWithCallback = C8057l1.m42977a(C8057l1.this, c8133x4)) == 31415926) {
                        this.f38989f = true;
                    }
                }
            } else if (bArr.length == 0) {
                onDecodedData(bArr);
            } else {
                try {
                    if (this.f38992i != null) {
                        String str = this.f38992i.getPath() + WatchConstant.FAT_FS_ROOT + c8133x4.f39439e + ".pcm";
                        LoggerProxy.m42870d("StreamDecoder", "create file ".concat(str));
                        this.f38991h = new FileOutputStream(str, true);
                    }
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                }
                iDecodeWithCallback = C8057l1.this.f38970a.decodeWithCallback(bArr, i10);
                try {
                    FileOutputStream fileOutputStream = this.f38991h;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                        this.f38991h = null;
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            this.f38988e = C8057l1.this.f38972c.f39440f;
            if (this.f38989f) {
                return 31415926;
            }
            return iDecodeWithCallback;
        }

        /* JADX INFO: renamed from: b */
        public String m42985b() {
            return "ChunkIndex=" + C8057l1.this.f38972c.f39439e + ", last_pcm_index=" + this.f38986c + ", last_word_pos=" + this.f38988e + ", output timestamp=" + Arrays.toString(this.f38990g.toArray());
        }

        /* JADX WARN: Code duplicated, block: B:27:0x00a4  */
        @Override // com.baidu.speechsynthesizer.utility.SpeechDecoder.OnDecodedDataListener
        public void onDecodedData(byte[] bArr) {
            C8133x4 c8133x4;
            if (bArr == null || this.f38989f) {
                return;
            }
            b bVar = C8057l1.this.f38977h;
            bVar.getClass();
            try {
                FileOutputStream fileOutputStream = bVar.f38991h;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.write(bArr);
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                byte[] bArr2 = bVar.f38985b;
                int length = bArr2.length + bArr.length;
                byte[] bArr3 = new byte[length];
                System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                System.arraycopy(bArr, 0, bArr3, bArr2.length, bArr.length);
                bVar.f38985b = bArr3;
                if (length >= 3200) {
                    C8133x4 c8133x5 = C8057l1.this.f38972c;
                    int length2 = c8133x5.f39441g.length;
                    int i10 = c8133x5.f39440f;
                    double d10 = (((double) length) / 32000.0d) / (((double) (length2 * 8)) / c8133x5.f39446l);
                    int i11 = bVar.f38987d;
                    int i12 = (int) (((double) i11) + (d10 * ((double) (i10 - i11)) * ((double) bVar.f38986c)));
                    c8133x4 = (C8133x4) c8133x5.m42844a();
                    c8133x4.f39441g = bVar.f38985b;
                    c8133x4.f39436b = 0;
                    c8133x4.f39442h = EnumC8052k2.PCM;
                    int i13 = bVar.f38986c;
                    c8133x4.f39440f = i12;
                    bVar.f38986c = i13 + 1;
                    bVar.f38985b = new byte[0];
                } else if (bArr.length == 0) {
                    C8133x4 c8133x6 = C8057l1.this.f38972c;
                    int i14 = c8133x6.f39440f;
                    bVar.f38987d = i14;
                    bVar.f38986c = 1;
                    if (c8133x6.f39439e < 0) {
                        bVar.f38987d = 0;
                    }
                    if (length < 3200) {
                        c8133x4 = (C8133x4) c8133x6.m42844a();
                        c8133x4.f39441g = bVar.f38985b;
                        c8133x4.f39436b = 0;
                        c8133x4.f39442h = EnumC8052k2.PCM;
                        c8133x4.f39440f = i14;
                        bVar.f38985b = new byte[0];
                    } else {
                        c8133x4 = null;
                    }
                } else {
                    c8133x4 = null;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (c8133x4 != null) {
                this.f38990g.add(Long.valueOf(System.currentTimeMillis()));
                if (C8057l1.m42977a(C8057l1.this, c8133x4) == 31415926) {
                    this.f38989f = true;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public String m42983a() {
            byte[] bArr = C8057l1.this.f38972c.f39441g;
            return "ChunkIndex=" + C8057l1.this.f38972c.f39439e + ", audio_len=" + (bArr == null ? 0 : bArr.length) + ", playtime=" + this.f38984a + "ms, last_pcm_index=" + this.f38986c + ", last_word_pos=" + this.f38988e;
        }

        /* JADX INFO: renamed from: a */
        public void m42984a(C8133x4 c8133x4) {
            byte[] bArr;
            this.f38989f = false;
            this.f38990g.clear();
            if (c8133x4.f39442h == EnumC8052k2.PCM) {
                return;
            }
            int i10 = c8133x4.f39445k.f39288a;
            this.f38984a = (i10 == 0 || (bArr = c8133x4.f39441g) == null) ? 0.0d : (((double) bArr.length) / c8133x4.f39446l) * ((double) ((i10 * 2) / LogType.UNEXP_KNOWN_REASON)) * 1000.0d;
        }
    }
}
