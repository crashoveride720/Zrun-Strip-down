package com.baidu.p233vi;

import android.annotation.SuppressLint;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.os.Process;

/* JADX INFO: loaded from: classes3.dex */
public class AudioRecorder {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"HandlerLeak"})
    private static Handler f39502a = new HandlerC8147a();

    /* JADX INFO: renamed from: b */
    private volatile AudioRecord f39503b;

    /* JADX INFO: renamed from: c */
    private int f39504c;

    /* JADX INFO: renamed from: d */
    private int f39505d;

    /* JADX INFO: renamed from: e */
    private int f39506e;

    /* JADX INFO: renamed from: f */
    private boolean f39507f;

    /* JADX INFO: renamed from: g */
    private int f39508g;

    /* JADX INFO: renamed from: h */
    private int f39509h;

    /* JADX INFO: renamed from: i */
    private volatile boolean f39510i = false;

    /* JADX INFO: renamed from: j */
    private Object f39511j = new Object();

    /* JADX INFO: renamed from: k */
    private Thread f39512k = new C8148b(AudioRecorder.class.getSimpleName().concat("-Record"));

    /* JADX INFO: renamed from: com.baidu.vi.AudioRecorder$a */
    public static class HandlerC8147a extends Handler {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AudioRecorder audioRecorder = ((C8149c) message.obj).f39514a;
            int i10 = message.what;
            if (i10 != 1) {
                if (i10 == 2 && audioRecorder.f39510i) {
                    audioRecorder.onReadError();
                    return;
                }
                return;
            }
            if (audioRecorder.f39510i) {
                C8149c c8149c = (C8149c) message.obj;
                audioRecorder.onReadData(c8149c.f39515b, c8149c.f39516c);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.vi.AudioRecorder$b */
    public class C8148b extends Thread {
        public C8148b(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            AudioRecorder.this.f39503b.startRecording();
            int i10 = 0;
            while (AudioRecorder.this.f39510i) {
                byte[] bArr = new byte[AudioRecorder.this.f39508g];
                if (AudioRecorder.this.f39503b != null) {
                    i10 = AudioRecorder.this.f39503b.read(bArr, 0, AudioRecorder.this.f39508g);
                }
                if (i10 == -3 || i10 == -2 || i10 == -1 || i10 == 0) {
                    AudioRecorder.this.m43067a();
                } else {
                    AudioRecorder.this.m43069a(bArr, i10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.vi.AudioRecorder$c */
    public class C8149c {

        /* JADX INFO: renamed from: a */
        AudioRecorder f39514a;

        /* JADX INFO: renamed from: b */
        byte[] f39515b;

        /* JADX INFO: renamed from: c */
        int f39516c;

        public C8149c(AudioRecorder audioRecorder, byte[] bArr, int i10) {
            this.f39514a = audioRecorder;
            this.f39515b = bArr;
            this.f39516c = i10;
        }
    }

    public AudioRecorder(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f39507f = true;
        if (i12 == 8) {
            this.f39506e = 3;
        } else {
            this.f39506e = 2;
        }
        if (i13 == 2) {
            this.f39505d = 3;
        } else {
            this.f39505d = 2;
        }
        this.f39507f = i16 == 1;
        this.f39504c = i11;
        this.f39509h = i14;
        this.f39508g = i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m43067a() {
        if (this.f39507f) {
            C8149c c8149c = new C8149c(this, null, 0);
            Handler handler = f39502a;
            handler.sendMessage(handler.obtainMessage(2, c8149c));
        } else if (this.f39510i) {
            onReadError();
        }
    }

    public native void onReadData(byte[] bArr, int i10);

    public native void onReadError();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m43069a(byte[] bArr, int i10) {
        if (this.f39507f) {
            C8149c c8149c = new C8149c(this, bArr, i10);
            Handler handler = f39502a;
            handler.sendMessage(handler.obtainMessage(1, c8149c));
        } else if (this.f39510i) {
            onReadData(bArr, i10);
        }
    }
}
