package com.artillery.ctc.stream;

import android.media.AudioRecord;
import androidx.annotation.Keep;
import java.io.InputStream;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class MicroRecordStream extends InputStream {
    public static final C2718a Companion = new C2718a(null);
    private static final int NUMBER_16000 = 16000;
    private boolean isClosed;
    private boolean isStarted;
    private AudioRecord mAudioRecord;
    private InterfaceC16556a<C20221e0> mClose;
    private InterfaceC16556a<C20221e0> mStart;

    private final void start() {
        if (this.mAudioRecord == null) {
            this.mAudioRecord = new AudioRecord(1, 16000, 16, 2, AudioRecord.getMinBufferSize(16000, 16, 2) * 16);
        }
        AudioRecord audioRecord = this.mAudioRecord;
        audioRecord.getClass();
        audioRecord.startRecording();
        this.isStarted = true;
        InterfaceC16556a<C20221e0> interfaceC16556a = this.mStart;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AudioRecord audioRecord = this.mAudioRecord;
        if (audioRecord != null) {
            audioRecord.stop();
            AudioRecord audioRecord2 = this.mAudioRecord;
            audioRecord2.getClass();
            audioRecord2.release();
            this.isStarted = false;
            this.isClosed = true;
            this.mAudioRecord = null;
        }
        InterfaceC16556a<C20221e0> interfaceC16556a = this.mClose;
        if (interfaceC16556a != null) {
            interfaceC16556a.invoke();
        }
    }

    public final MicroRecordStream onEventChange(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC16556a<C20221e0> interfaceC16556a2) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        this.mStart = interfaceC16556a;
        this.mClose = interfaceC16556a2;
        return this;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (!this.isStarted && !this.isClosed) {
            start();
            this.isStarted = true;
        }
        AudioRecord audioRecord = this.mAudioRecord;
        audioRecord.getClass();
        bArr.getClass();
        return audioRecord.read(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: com.artillery.ctc.stream.MicroRecordStream$a */
    public static final class C2718a {
        public C2718a() {
        }

        public /* synthetic */ C2718a(C15509j c15509j) {
            this();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        throw new UnsupportedOperationException();
    }
}
