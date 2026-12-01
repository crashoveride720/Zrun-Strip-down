package com.zijun.voicelib.player;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.util.Log;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p020ap.C1314j;
import p020ap.C1315k;
import p020ap.InterfaceC1311g;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20877n0;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class AudioPlayer implements IAudioPlayer {
    private final String TAG;
    private final InterfaceC2057v<C20221e0> _completionFlow;
    private final InterfaceC2057v<PlayerError> _errorFlow;
    private final InterfaceC2058w<PlayerState> _stateFlow;
    private final InterfaceC1311g<byte[]> audioQueue;
    private final AtomicReference<AudioTrack> audioTrackRef;
    private final InterfaceC2021a0<C20221e0> completionFlow;
    private final InterfaceC2021a0<PlayerError> errorFlow;
    private final AtomicBoolean isStreamMode;
    private InterfaceC20820b2 playbackJob;
    private final InterfaceC2041k0<PlayerState> playbackState;
    private final int sampleRate;
    private final InterfaceC20877n0 scope;
    private final AtomicBoolean streamComplete;

    /* JADX INFO: renamed from: com.zijun.voicelib.player.AudioPlayer$play$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.player.AudioPlayer$play$1", m71961f = "AudioPlayer.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123361 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ byte[] $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123361(byte[] bArr, InterfaceC2014e<? super C123361> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$data = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AudioPlayer.this.new C123361(this.$data, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123361) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AudioTrack audioTrackCreateAudioTrack;
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                audioTrackCreateAudioTrack = AudioPlayer.this.createAudioTrack();
                if (audioTrackCreateAudioTrack != null) {
                    try {
                        if (audioTrackCreateAudioTrack.getState() == 1) {
                            AudioPlayer.this.audioTrackRef.set(audioTrackCreateAudioTrack);
                            audioTrackCreateAudioTrack.play();
                            byte[] bArr = this.$data;
                            audioTrackCreateAudioTrack.write(bArr, 0, bArr.length);
                            audioTrackCreateAudioTrack.stop();
                            AudioPlayer.this.safeReleaseTrack(audioTrackCreateAudioTrack);
                            AudioPlayer.this.audioTrackRef.set(null);
                            AudioPlayer.this._stateFlow.setValue(PlayerState.COMPLETED);
                            AudioPlayer.this._completionFlow.mo8667b(C20221e0.f100007a);
                            return C20221e0.f100007a;
                        }
                    } catch (CancellationException unused) {
                        Log.d(AudioPlayer.this.TAG, "Playback cancelled");
                        AudioPlayer.this.safeReleaseTrack(audioTrackCreateAudioTrack);
                        AudioPlayer.this.audioTrackRef.set(null);
                        AudioPlayer.this._stateFlow.setValue(PlayerState.STOPPED);
                    } catch (Exception e10) {
                        e = e10;
                        Log.e(AudioPlayer.this.TAG, "Playback error: " + e.getMessage(), e);
                        AudioPlayer.this.safeReleaseTrack(audioTrackCreateAudioTrack);
                        AudioPlayer.this.audioTrackRef.set(null);
                        AudioPlayer audioPlayer = AudioPlayer.this;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "播放失败";
                        }
                        audioPlayer.emitError(5002, message);
                        AudioPlayer.this._completionFlow.mo8667b(C20221e0.f100007a);
                    }
                }
                Log.e(AudioPlayer.this.TAG, "AudioTrack initialization failed");
                AudioPlayer.this.emitError(5001, "音频播放器初始化失败");
                InterfaceC2057v interfaceC2057v = AudioPlayer.this._completionFlow;
                C20221e0 c20221e0 = C20221e0.f100007a;
                interfaceC2057v.mo8667b(c20221e0);
                return c20221e0;
            } catch (CancellationException unused2) {
                audioTrackCreateAudioTrack = null;
            } catch (Exception e11) {
                e = e11;
                audioTrackCreateAudioTrack = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.player.AudioPlayer$startStream$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.player.AudioPlayer$startStream$1", m71961f = "AudioPlayer.kt", m71962l = {133}, m71963m = "invokeSuspend")
    public static final class C123371 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        public C123371(InterfaceC2014e<? super C123371> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AudioPlayer.this.new C123371(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123371) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            AudioTrack audioTrack;
            int i10;
            int iWrite;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.label;
            try {
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    AudioTrack audioTrackCreateAudioTrack = AudioPlayer.this.createAudioTrack();
                    if (audioTrackCreateAudioTrack != null && audioTrackCreateAudioTrack.getState() == 1) {
                        AudioPlayer.this.audioTrackRef.set(audioTrackCreateAudioTrack);
                        audioTrackCreateAudioTrack.play();
                        Log.d(AudioPlayer.this.TAG, "AudioTrack play called");
                        audioTrack = audioTrackCreateAudioTrack;
                        i10 = 0;
                    }
                    Log.e(AudioPlayer.this.TAG, "AudioTrack initialization failed for stream");
                    AudioPlayer.this.isStreamMode.set(false);
                    AudioPlayer.this.emitError(5001, "流式播放器初始化失败");
                    InterfaceC2057v interfaceC2057v = AudioPlayer.this._completionFlow;
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    interfaceC2057v.mo8667b(c20221e0);
                    return c20221e0;
                }
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i10 = this.I$0;
                audioTrack = (AudioTrack) this.L$0;
                C20234p.m95621b(obj);
                while (true) {
                    if (!AudioPlayer.this.isStreamMode.get() && AudioPlayer.this.streamComplete.get()) {
                        break;
                    }
                    byte[] bArr = (byte[]) C1315k.m7110f(AudioPlayer.this.audioQueue.mo7044r());
                    if (bArr != null) {
                        if (!(bArr.length == 0)) {
                            AudioTrack audioTrack2 = (AudioTrack) AudioPlayer.this.audioTrackRef.get();
                            if (audioTrack2 != null && audioTrack2.getState() == 1 && (iWrite = audioTrack2.write(bArr, 0, bArr.length)) > 0) {
                                i10 += iWrite;
                            }
                        }
                    }
                    if (AudioPlayer.this.streamComplete.get()) {
                        break;
                    }
                    this.L$0 = C13441l.m71974a(audioTrack);
                    this.L$1 = C13441l.m71974a(bArr);
                    this.I$0 = i10;
                    this.label = 1;
                    if (C20917x0.m98062a(10L, this) == objM10689f) {
                        return objM10689f;
                    }
                }
                AudioPlayer audioPlayer = AudioPlayer.this;
                audioPlayer.drainQueue((AudioTrack) audioPlayer.audioTrackRef.get());
                Log.d(AudioPlayer.this.TAG, "Stream complete, total bytes=" + i10);
                AudioTrack audioTrack3 = (AudioTrack) AudioPlayer.this.audioTrackRef.get();
                if (audioTrack3 != null && audioTrack3.getState() == 1) {
                    try {
                        audioTrack3.stop();
                    } catch (Exception unused) {
                    }
                }
                AudioPlayer.this.safeReleaseTrack(audioTrack3);
                AudioPlayer.this.audioTrackRef.set(null);
                AudioPlayer.this.isStreamMode.set(false);
                AudioPlayer.this._stateFlow.setValue(PlayerState.COMPLETED);
                AudioPlayer.this._completionFlow.mo8667b(C20221e0.f100007a);
            } catch (CancellationException unused2) {
                Log.d(AudioPlayer.this.TAG, "Playback cancelled");
                AudioPlayer.this.isStreamMode.set(false);
                AudioPlayer audioPlayer2 = AudioPlayer.this;
                audioPlayer2.safeReleaseTrack((AudioTrack) audioPlayer2.audioTrackRef.get());
                AudioPlayer.this.audioTrackRef.set(null);
                AudioPlayer.this._stateFlow.setValue(PlayerState.STOPPED);
            } catch (Exception e10) {
                Log.e(AudioPlayer.this.TAG, "Playback error: " + e10.getMessage(), e10);
                AudioPlayer.this.isStreamMode.set(false);
                AudioPlayer audioPlayer3 = AudioPlayer.this;
                audioPlayer3.safeReleaseTrack((AudioTrack) audioPlayer3.audioTrackRef.get());
                AudioPlayer.this.audioTrackRef.set(null);
                AudioPlayer audioPlayer4 = AudioPlayer.this;
                String message = e10.getMessage();
                if (message == null) {
                    message = "流式播放失败";
                }
                audioPlayer4.emitError(5002, message);
                AudioPlayer.this._completionFlow.mo8667b(C20221e0.f100007a);
            }
            return C20221e0.f100007a;
        }
    }

    public AudioPlayer(int i10) {
        this.sampleRate = i10;
        this.TAG = "AudioPlayer";
        InterfaceC2058w<PlayerState> interfaceC2058wM8759a = C2045m0.m8759a(PlayerState.IDLE);
        this._stateFlow = interfaceC2058wM8759a;
        this.playbackState = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<PlayerError> interfaceC2057vM8676b = C2025c0.m8676b(0, 10, null, 5, null);
        this._errorFlow = interfaceC2057vM8676b;
        this.errorFlow = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2057v<C20221e0> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 10, null, 5, null);
        this._completionFlow = interfaceC2057vM8676b2;
        this.completionFlow = C2030f.m8695a(interfaceC2057vM8676b2);
        this.audioTrackRef = new AtomicReference<>(null);
        this.scope = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
        this.audioQueue = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);
        this.isStreamMode = new AtomicBoolean(false);
        this.streamComplete = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioTrack createAudioTrack() {
        try {
            int minBufferSize = AudioTrack.getMinBufferSize(this.sampleRate, 4, 2);
            if (minBufferSize <= 0) {
                Log.w(this.TAG, "getMinBufferSize returned invalid value: " + minBufferSize + ", using fallback");
                minBufferSize = C18912h.m91892d((int) (((double) (this.sampleRate * 2)) * 0.1d), 4096);
            }
            return new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.sampleRate).setChannelMask(4).build()).setBufferSizeInBytes(minBufferSize).setTransferMode(1).build();
        } catch (Exception e10) {
            Log.e(this.TAG, "Failed to create AudioTrack: " + e10.getMessage(), e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drainQueue(AudioTrack audioTrack) {
        if (audioTrack == null || audioTrack.getState() != 1) {
            return;
        }
        byte[] bArr = (byte[]) C1315k.m7110f(this.audioQueue.mo7044r());
        while (bArr != null) {
            if (!(bArr.length == 0)) {
                try {
                    audioTrack.write(bArr, 0, bArr.length);
                } catch (Exception unused) {
                }
            }
            bArr = (byte[]) C1315k.m7110f(this.audioQueue.mo7044r());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitError(int i10, String str) {
        this._stateFlow.setValue(PlayerState.ERROR);
        this._errorFlow.mo8667b(new PlayerError(i10, str, null, 4, null));
    }

    public static /* synthetic */ void getStateFlow$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeReleaseTrack(AudioTrack audioTrack) {
        if (audioTrack != null) {
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
        }
    }

    private final void stopInternal() {
        PlayerState value = this._stateFlow.getValue();
        if (value == PlayerState.IDLE || value == PlayerState.STOPPED) {
            return;
        }
        this.isStreamMode.set(false);
        this.streamComplete.set(true);
        InterfaceC20820b2 interfaceC20820b2 = this.playbackJob;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        this.playbackJob = null;
        while (C1315k.m7114j(this.audioQueue.mo7044r())) {
        }
        AudioTrack andSet = this.audioTrackRef.getAndSet(null);
        if (andSet != null) {
            try {
                if (andSet.getState() == 1) {
                    andSet.stop();
                }
                andSet.release();
            } catch (Exception unused) {
            }
        }
        this._stateFlow.setValue(PlayerState.STOPPED);
    }

    public final void endStream() {
        Log.d(this.TAG, "endStream called");
        this.isStreamMode.set(false);
        this.streamComplete.set(true);
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public InterfaceC2021a0<C20221e0> getCompletionFlow() {
        return this.completionFlow;
    }

    public final PlayerState getCurrentState() {
        return this._stateFlow.getValue();
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public InterfaceC2021a0<PlayerError> getErrorFlow() {
        return this.errorFlow;
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public InterfaceC2041k0<PlayerState> getPlaybackState() {
        return this.playbackState;
    }

    public final InterfaceC2041k0<PlayerState> getStateFlow() {
        return getPlaybackState();
    }

    public final void notifyCompletion() {
        if (this._stateFlow.getValue() == PlayerState.PLAYING) {
            this._stateFlow.setValue(PlayerState.COMPLETED);
            this._completionFlow.mo8667b(C20221e0.f100007a);
        }
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public void notifyStreamComplete() {
        endStream();
    }

    public final boolean pause() {
        AudioTrack audioTrack;
        if (this._stateFlow.getValue() != PlayerState.PLAYING || (audioTrack = this.audioTrackRef.get()) == null) {
            return false;
        }
        try {
            if (audioTrack.getState() == 1) {
                audioTrack.pause();
                this._stateFlow.setValue(PlayerState.PAUSED);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean play(byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0) {
            emitError(5003, "音频数据为空");
            this._completionFlow.mo8667b(C20221e0.f100007a);
            return false;
        }
        stopInternal();
        this._stateFlow.setValue(PlayerState.PLAYING);
        this.playbackJob = C20852i.m97865d(this.scope, null, null, new C123361(bArr, null), 3, null);
        return true;
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public void playChunk(byte[] bArr) {
        bArr.getClass();
        if (bArr.length == 0) {
            return;
        }
        if (!this.isStreamMode.get()) {
            startStream();
        }
        writeStreamData(bArr);
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public void release() {
        stopInternal();
        C20881o0.m98020d(this.scope, null, 1, null);
        this._stateFlow.setValue(PlayerState.IDLE);
    }

    public final boolean resume() {
        AudioTrack audioTrack;
        if (this._stateFlow.getValue() != PlayerState.PAUSED || (audioTrack = this.audioTrackRef.get()) == null) {
            return false;
        }
        try {
            if (audioTrack.getState() == 1) {
                audioTrack.play();
                this._stateFlow.setValue(PlayerState.PLAYING);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final void startStream() {
        Log.d(this.TAG, "startStream called, sampleRate=" + this.sampleRate);
        stopInternal();
        this.isStreamMode.set(true);
        this.streamComplete.set(false);
        this._stateFlow.setValue(PlayerState.PLAYING);
        this.playbackJob = C20852i.m97865d(this.scope, null, null, new C123371(null), 3, null);
    }

    @Override // com.zijun.voicelib.player.IAudioPlayer
    public Object stop(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        stopInternal();
        return C20221e0.f100007a;
    }

    public final void writeStreamData(byte[] bArr) {
        bArr.getClass();
        if (this.isStreamMode.get()) {
            if (bArr.length == 0) {
                return;
            }
            this.audioQueue.mo7021a(bArr);
        }
    }

    public AudioPlayer() {
        this(0, 1, null);
    }

    public /* synthetic */ AudioPlayer(int i10, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 16000 : i10);
    }
}
