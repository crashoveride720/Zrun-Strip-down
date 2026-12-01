package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.media.listener.DecibelListener;
import com.iflytek.sparkchain.media.record.InterfaceC10797b;
import com.iflytek.sparkchain.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: loaded from: classes4.dex */
public class RecorderHelper implements MediaRecorderHelper {
    protected PcmRecorder pcmRecorder = null;

    public static class BaseParams {
        protected DecibelListener listener;
        protected int source = 1;
        protected int rate = 16000;
        protected short channel = 1;
        protected int format = 2;
        protected int size = 0;
    }

    public static class Holder {
        private static RecorderHelper instance = new RecorderHelper();

        private Holder() {
        }
    }

    public static class Params extends BaseParams {

        public static class Builder extends BaseParams {
            public Params build() {
                return new Params(this);
            }

            public Builder channel(short s10) {
                this.channel = s10;
                return this;
            }

            public Builder format(int i10) {
                this.format = i10;
                return this;
            }

            public Builder listener(DecibelListener decibelListener) {
                this.listener = decibelListener;
                return this;
            }

            public Builder rate(int i10) {
                this.rate = i10;
                return this;
            }

            public Builder size(int i10) {
                this.size = i10;
                return this;
            }

            public Builder source(int i10) {
                this.source = i10;
                return this;
            }
        }

        private Params(Builder builder) {
            this.source = builder.source;
            this.rate = builder.rate;
            this.channel = builder.channel;
            this.format = builder.format;
            this.size = builder.size;
            this.listener = builder.listener;
        }

        public static Builder builder() {
            return new Builder();
        }

        public short getChannel() {
            return this.channel;
        }

        public int getFormat() {
            return this.format;
        }

        public DecibelListener getListener() {
            return this.listener;
        }

        public int getRate() {
            return this.rate;
        }

        public int getSize() {
            return this.size;
        }

        public int getSource() {
            return this.source;
        }
    }

    public static Params genFrom(PcmRecorder.Builder builder) {
        return Params.builder().source(builder.getAudioSource()).rate(builder.getRate()).channel(builder.getChannel()).format(builder.getAudioFormat()).size(builder.getBufferSize()).listener(builder.getDecibelListener()).build();
    }

    public static RecorderHelper getInst() {
        return Holder.instance;
    }

    private void release() {
        PcmRecorder pcmRecorder = this.pcmRecorder;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(true);
            this.pcmRecorder.releaseRecord();
            this.pcmRecorder = null;
        }
    }

    public void init(Params params, InterfaceC10797b interfaceC10797b) {
        if (this.pcmRecorder == null) {
            this.pcmRecorder = new PcmRecorder(params, interfaceC10797b);
        }
    }

    public void stop() {
        release();
    }

    public static InterfaceC10797b genFrom(final com.iflytek.sparkchain.core.media.record.PcmRecorder.PcmRecordListener pcmRecordListener) {
        return new InterfaceC10797b() { // from class: com.iflytek.sparkchain.media.RecorderHelper.1
            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onBuffer(byte[] bArr, int i10, int i11) {
                pcmRecordListener.onRecordBuffer(bArr, i10, i11);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onDecibel(int i10) {
                pcmRecordListener.onDecibel(i10);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onError(SpeechError speechError) {
                pcmRecordListener.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onRelease() {
                pcmRecordListener.onRecordReleased();
            }

            @Override // com.iflytek.sparkchain.media.record.InterfaceC10797b
            public void onStart(boolean z10) {
                pcmRecordListener.onRecordStarted(z10);
            }
        };
    }
}
