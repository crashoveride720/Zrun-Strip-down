package com.jieli.watchtool;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_audio_decode.callback.OnStateCallback;
import com.jieli.jl_audio_decode.opus.OpusManager;
import com.jieli.jl_rcsp.constant.Command;
import com.jieli.jl_rcsp.impl.RecordOpImpl;
import com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback;
import com.jieli.jl_rcsp.model.RecordState;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.config.AudioFormat;
import com.jieli.watchtool.config.RecordConfig;
import com.jieli.watchtool.tool.watch.WatchManager;
import com.umeng.analytics.pro.C11869f;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
public final class WatchRecordManager {
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC20227i<WatchRecordManager> instance$delegate = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: com.jieli.watchtool.b
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return WatchRecordManager.m63142b();
        }
    });
    private final String TAG = "WatchRecordManager";
    private final InterfaceC2057v<RecordingEvent> _recordingEvent;
    private final InterfaceC2058w<RecordingState> _recordingState;
    private WatchManager boundWatchManager;
    private Context context;
    private RecordOpImpl mRecordOp;
    private final OnRecordStateCallback mRecordStateCallback;
    private OpusManager opusManager;
    private RecordConfig recordConfig;
    private final InterfaceC2021a0<RecordingEvent> recordingEvent;
    private final InterfaceC2041k0<RecordingState> recordingState;

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$1 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager", m71961f = "WatchRecordManager.kt", m71962l = {160, 178, 189, 208, 219, 228}, m71963m = "saveVoiceData")
    public static final class C113541 extends AbstractC13433d {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C113541(InterfaceC2014e<? super C113541> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WatchRecordManager.this.saveVoiceData(null, this);
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$2 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$2", m71961f = "WatchRecordManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C113552 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        int label;

        public C113552(InterfaceC2014e<? super C113552> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return WatchRecordManager.this.new C113552(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113552) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            WatchRecordManager.this._recordingState.setValue(RecordingState.copy$default((RecordingState) WatchRecordManager.this._recordingState.getValue(), false, null, "正在保存录音文件...", null, 11, null));
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$3 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$3", m71961f = "WatchRecordManager.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C113563 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ File $opusFile;
        final /* synthetic */ byte[] $voiceData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113563(File file, byte[] bArr, InterfaceC2014e<? super C113563> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$opusFile = file;
            this.$voiceData = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C113563(this.$opusFile, this.$voiceData, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113563) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            FileOutputStream fileOutputStream = new FileOutputStream(this.$opusFile);
            try {
                fileOutputStream.write(this.$voiceData);
                fileOutputStream.flush();
                C20221e0 c20221e0 = C20221e0.f100007a;
                C15099c.m78093a(fileOutputStream, null);
                return C20221e0.f100007a;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileOutputStream, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$4 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$4", m71961f = "WatchRecordManager.kt", m71962l = {Command.CMD_ADV_GET_INFO}, m71963m = "invokeSuspend")
    public static final class C113574 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $opusFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113574(String str, InterfaceC2014e<? super C113574> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$opusFilePath = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return WatchRecordManager.this.new C113574(this.$opusFilePath, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113574) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                WatchRecordManager.this._recordingState.setValue(RecordingState.copy$default((RecordingState) WatchRecordManager.this._recordingState.getValue(), false, null, "录音文件保存成功", null, 11, null));
                InterfaceC2057v interfaceC2057v = WatchRecordManager.this._recordingEvent;
                String str = this.$opusFilePath;
                str.getClass();
                RecordingEvent.FileSaved fileSaved = new RecordingEvent.FileSaved(str);
                this.label = 1;
                if (interfaceC2057v.emit(fileSaved, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$6 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$6", m71961f = "WatchRecordManager.kt", m71962l = {212}, m71963m = "invokeSuspend")
    public static final class C113586 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $opusFilePath;
        final /* synthetic */ String $pcmFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113586(String str, String str2, InterfaceC2014e<? super C113586> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$opusFilePath = str;
            this.$pcmFilePath = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return WatchRecordManager.this.new C113586(this.$opusFilePath, this.$pcmFilePath, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113586) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                WatchRecordManager.this._recordingState.setValue(RecordingState.copy$default((RecordingState) WatchRecordManager.this._recordingState.getValue(), false, null, "开始音频解码...", null, 11, null));
                InterfaceC2057v interfaceC2057v = WatchRecordManager.this._recordingEvent;
                String str = this.$opusFilePath;
                str.getClass();
                String str2 = this.$pcmFilePath;
                str2.getClass();
                RecordingEvent.DecodeStarted decodeStarted = new RecordingEvent.DecodeStarted(str, str2);
                this.label = 1;
                if (interfaceC2057v.emit(decodeStarted, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            WatchRecordManager watchRecordManager = WatchRecordManager.this;
            String str3 = this.$opusFilePath;
            str3.getClass();
            String str4 = this.$pcmFilePath;
            str4.getClass();
            watchRecordManager.decodeOpusFile(str3, str4);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$7 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$7", m71961f = "WatchRecordManager.kt", m71962l = {223}, m71963m = "invokeSuspend")
    public static final class C113597 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: $e */
        final /* synthetic */ IOException f65794$e;
        final /* synthetic */ String $errorMsg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113597(String str, IOException iOException, InterfaceC2014e<? super C113597> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$errorMsg = str;
            this.f65794$e = iOException;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return WatchRecordManager.this.new C113597(this.$errorMsg, this.f65794$e, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113597) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                WatchRecordManager.this._recordingState.setValue(RecordingState.copy$default((RecordingState) WatchRecordManager.this._recordingState.getValue(), false, null, "保存失败", null, 11, null));
                InterfaceC2057v interfaceC2057v = WatchRecordManager.this._recordingEvent;
                RecordingEvent.Error error = new RecordingEvent.Error(this.$errorMsg, this.f65794$e);
                this.label = 1;
                if (interfaceC2057v.emit(error, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$saveVoiceData$8 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$saveVoiceData$8", m71961f = "WatchRecordManager.kt", m71962l = {232}, m71963m = "invokeSuspend")
    public static final class C113608 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: $e */
        final /* synthetic */ Exception f65795$e;
        final /* synthetic */ String $errorMsg;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113608(String str, Exception exc, InterfaceC2014e<? super C113608> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$errorMsg = str;
            this.f65795$e = exc;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return WatchRecordManager.this.new C113608(this.$errorMsg, this.f65795$e, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113608) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                WatchRecordManager.this._recordingState.setValue(RecordingState.copy$default((RecordingState) WatchRecordManager.this._recordingState.getValue(), false, null, "处理失败", null, 11, null));
                InterfaceC2057v interfaceC2057v = WatchRecordManager.this._recordingEvent;
                RecordingEvent.Error error = new RecordingEvent.Error(this.$errorMsg, this.f65795$e);
                this.label = 1;
                if (interfaceC2057v.emit(error, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    public WatchRecordManager() {
        InterfaceC2058w<RecordingState> interfaceC2058wM8759a = C2045m0.m8759a(new RecordingState(false, null, null, null, 15, null));
        this._recordingState = interfaceC2058wM8759a;
        this.recordingState = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<RecordingEvent> interfaceC2057vM8676b = C2025c0.m8676b(0, 0, null, 7, null);
        this._recordingEvent = interfaceC2057vM8676b;
        this.recordingEvent = C2030f.m8695a(interfaceC2057vM8676b);
        this.mRecordStateCallback = new OnRecordStateCallback() { // from class: com.jieli.watchtool.a
            @Override // com.jieli.jl_rcsp.interfaces.record.OnRecordStateCallback
            public final void onStateChange(BluetoothDevice bluetoothDevice, RecordState recordState) {
                WatchRecordManager.m63141a(this.f65796a, bluetoothDevice, recordState);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m63141a(WatchRecordManager watchRecordManager, BluetoothDevice bluetoothDevice, RecordState recordState) {
        JL_Log.m62983d(watchRecordManager.TAG, "手表录音状态回调 >> " + recordState.getState());
        C20852i.m97865d(C20881o0.m98017a(C20834e1.m97805c()), null, null, new WatchRecordManager$mRecordStateCallback$1$1(recordState, watchRecordManager, null), 3, null);
    }

    /* JADX INFO: renamed from: b */
    public static WatchRecordManager m63142b() {
        return new WatchRecordManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void decodeOpusFile(String str, String str2) {
        if (this.opusManager == null) {
            this.opusManager = new OpusManager();
        }
        OpusManager opusManager = this.opusManager;
        if (opusManager == null) {
            C15526s.m79949m("opusManager");
            opusManager = null;
        }
        opusManager.decodeFile(str, str2, new OnStateCallback() { // from class: com.jieli.watchtool.WatchRecordManager.decodeOpusFile.1
            @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
            public void onComplete(String str3) {
                str3.getClass();
                JL_Log.m62983d(WatchRecordManager.this.TAG, "音频解码完成 >> " + str3);
                C20852i.m97865d(C20881o0.m98017a(C20834e1.m97805c()), null, null, new WatchRecordManager$decodeOpusFile$1$onComplete$1(WatchRecordManager.this, str3, null), 3, null);
            }

            @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
            public void onError(int i10, String str3) {
                str3.getClass();
                String str4 = "音频解码失败 >> " + i10 + " " + str3;
                JL_Log.m62986e(WatchRecordManager.this.TAG, str4);
                C20852i.m97865d(C20881o0.m98017a(C20834e1.m97805c()), null, null, new WatchRecordManager$decodeOpusFile$1$onError$1(WatchRecordManager.this, str4, null), 3, null);
            }

            @Override // com.jieli.jl_audio_decode.callback.OnStateCallback
            public void onStart() {
                JL_Log.m62983d(WatchRecordManager.this.TAG, "音频解码开始");
                C20852i.m97865d(C20881o0.m98017a(C20834e1.m97805c()), null, null, new WatchRecordManager$decodeOpusFile$1$onStart$1(WatchRecordManager.this, null), 3, null);
            }
        });
    }

    public static /* synthetic */ void init$default(WatchRecordManager watchRecordManager, Context context, RecordConfig recordConfig, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            recordConfig = new RecordConfig(AudioFormat.PCM, false, 2, null);
        }
        watchRecordManager.init(context, recordConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2 A[Catch: Exception -> 0x006c, IOException -> 0x006f, TryCatch #4 {IOException -> 0x006f, Exception -> 0x006c, blocks: (B:16:0x0067, B:49:0x0125, B:33:0x00af, B:39:0x00cc, B:41:0x00d2, B:42:0x00d8, B:44:0x00e7, B:45:0x00ea, B:36:0x00b6), top: B:69:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7 A[Catch: Exception -> 0x006c, IOException -> 0x006f, TryCatch #4 {IOException -> 0x006f, Exception -> 0x006c, blocks: (B:16:0x0067, B:49:0x0125, B:33:0x00af, B:39:0x00cc, B:41:0x00d2, B:42:0x00d8, B:44:0x00e7, B:45:0x00ea, B:36:0x00b6), top: B:69:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0121  */
    /* JADX WARN: Code duplicated, block: B:48:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x0160  */
    /* JADX WARN: Code duplicated, block: B:55:0x0183 A[Catch: Exception -> 0x008b, IOException -> 0x008f, TryCatch #3 {IOException -> 0x008f, Exception -> 0x008b, blocks: (B:23:0x0086, B:53:0x0163, B:55:0x0183, B:57:0x0189, B:58:0x018c, B:30:0x00a3), top: B:69:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c6, code lost:
    
        if (p766yo.C20842g.m97842g(r8, r9, r3) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020b, code lost:
    
        if (p766yo.C20842g.m97842g(r1, r2, r3) == r4) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024f, code lost:
    
        if (p766yo.C20842g.m97842g(r1, r2, r3) == r4) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v56 */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r13v58 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object saveVoiceData(byte[] bArr, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C113541 c113541;
        ?? r13;
        File file;
        Context context;
        String str;
        File file2;
        AbstractC20858j0 abstractC20858j0M97804b;
        C113563 c113563;
        String str2;
        File file3;
        ?? r14;
        String absolutePath;
        AbstractC20875m2 abstractC20875m2M97805c;
        C113574 c113574;
        File file4;
        String str3;
        File parentFile;
        if (interfaceC2014e instanceof C113541) {
            c113541 = (C113541) interfaceC2014e;
            int i10 = c113541.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c113541.label = i10 - Integer.MIN_VALUE;
            } else {
                c113541 = new C113541(interfaceC2014e);
            }
        } else {
            c113541 = new C113541(interfaceC2014e);
        }
        Object obj = c113541.result;
        Object objM10689f = C2524c.m10689f();
        ?? r10 = c113541.label;
        try {
            try {
                switch (r10) {
                    case 0:
                        C20234p.m95621b(obj);
                        AbstractC20875m2 abstractC20875m2M97805c2 = C20834e1.m97805c();
                        C113552 c113552 = new C113552(null);
                        c113541.L$0 = bArr;
                        c113541.label = 1;
                        r13 = bArr;
                        if (C20842g.m97842g(abstractC20875m2M97805c2, c113552, c113541) != objM10689f) {
                            context = this.context;
                            if (context == null) {
                                C15526s.m79949m(C11869f.f67397X);
                                context = null;
                            }
                            file = new File(context.getFilesDir(), "Record");
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            str = "record_" + System.currentTimeMillis();
                            file2 = new File(file, str.concat(".opus"));
                            abstractC20858j0M97804b = C20834e1.m97804b();
                            c113563 = new C113563(file2, r13, null);
                            c113541.L$0 = C13441l.m71974a(r13);
                            c113541.L$1 = file;
                            c113541.L$2 = str;
                            c113541.L$3 = file2;
                            c113541.label = 2;
                            if (C20842g.m97842g(abstractC20858j0M97804b, c113563, c113541) == objM10689f) {
                                str2 = str;
                                file3 = file;
                                r14 = r13;
                                absolutePath = file2.getAbsolutePath();
                                JL_Log.m62983d(this.TAG, "录音文件保存成功: " + absolutePath);
                                abstractC20875m2M97805c = C20834e1.m97805c();
                                c113574 = new C113574(absolutePath, null);
                                c113541.L$0 = C13441l.m71974a(r14);
                                c113541.L$1 = file3;
                                c113541.L$2 = str2;
                                c113541.L$3 = C13441l.m71974a(file2);
                                c113541.L$4 = absolutePath;
                                c113541.label = 3;
                                if (C20842g.m97842g(abstractC20875m2M97805c, c113574, c113541) != objM10689f) {
                                    file4 = file2;
                                    r10 = r14;
                                    str3 = absolutePath;
                                    File file5 = new File(file3, str2 + ".pcm");
                                    String absolutePath2 = file5.getAbsolutePath();
                                    parentFile = file5.getParentFile();
                                    if (parentFile != null && !parentFile.exists()) {
                                        parentFile.mkdirs();
                                    }
                                    AbstractC20875m2 abstractC20875m2M97805c3 = C20834e1.m97805c();
                                    C113586 c113586 = new C113586(str3, absolutePath2, null);
                                    c113541.L$0 = C13441l.m71974a(r10);
                                    c113541.L$1 = C13441l.m71974a(file3);
                                    c113541.L$2 = C13441l.m71974a(str2);
                                    c113541.L$3 = C13441l.m71974a(file4);
                                    c113541.L$4 = C13441l.m71974a(str3);
                                    c113541.L$5 = C13441l.m71974a(file5);
                                    c113541.L$6 = C13441l.m71974a(absolutePath2);
                                    c113541.label = 4;
                                }
                                break;
                            }
                        }
                        return objM10689f;
                    case 1:
                        byte[] bArr2 = (byte[]) c113541.L$0;
                        C20234p.m95621b(obj);
                        r13 = bArr2;
                        context = this.context;
                        if (context == null) {
                            C15526s.m79949m(C11869f.f67397X);
                            context = null;
                        }
                        file = new File(context.getFilesDir(), "Record");
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        str = "record_" + System.currentTimeMillis();
                        file2 = new File(file, str.concat(".opus"));
                        abstractC20858j0M97804b = C20834e1.m97804b();
                        c113563 = new C113563(file2, r13, null);
                        c113541.L$0 = C13441l.m71974a(r13);
                        c113541.L$1 = file;
                        c113541.L$2 = str;
                        c113541.L$3 = file2;
                        c113541.label = 2;
                        if (C20842g.m97842g(abstractC20858j0M97804b, c113563, c113541) == objM10689f) {
                            str2 = str;
                            file3 = file;
                            r14 = r13;
                            absolutePath = file2.getAbsolutePath();
                            JL_Log.m62983d(this.TAG, "录音文件保存成功: " + absolutePath);
                            abstractC20875m2M97805c = C20834e1.m97805c();
                            c113574 = new C113574(absolutePath, null);
                            c113541.L$0 = C13441l.m71974a(r14);
                            c113541.L$1 = file3;
                            c113541.L$2 = str2;
                            c113541.L$3 = C13441l.m71974a(file2);
                            c113541.L$4 = absolutePath;
                            c113541.label = 3;
                            if (C20842g.m97842g(abstractC20875m2M97805c, c113574, c113541) != objM10689f) {
                                file4 = file2;
                                r10 = r14;
                                str3 = absolutePath;
                                File file6 = new File(file3, str2 + ".pcm");
                                String absolutePath3 = file6.getAbsolutePath();
                                parentFile = file6.getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                }
                                AbstractC20875m2 abstractC20875m2M97805c4 = C20834e1.m97805c();
                                C113586 c113587 = new C113586(str3, absolutePath3, null);
                                c113541.L$0 = C13441l.m71974a(r10);
                                c113541.L$1 = C13441l.m71974a(file3);
                                c113541.L$2 = C13441l.m71974a(str2);
                                c113541.L$3 = C13441l.m71974a(file4);
                                c113541.L$4 = C13441l.m71974a(str3);
                                c113541.L$5 = C13441l.m71974a(file6);
                                c113541.L$6 = C13441l.m71974a(absolutePath3);
                                c113541.label = 4;
                            }
                            break;
                        }
                        return objM10689f;
                    case 2:
                        File file7 = (File) c113541.L$3;
                        str2 = (String) c113541.L$2;
                        file3 = (File) c113541.L$1;
                        byte[] bArr3 = (byte[]) c113541.L$0;
                        C20234p.m95621b(obj);
                        file2 = file7;
                        r14 = bArr3;
                        absolutePath = file2.getAbsolutePath();
                        JL_Log.m62983d(this.TAG, "录音文件保存成功: " + absolutePath);
                        abstractC20875m2M97805c = C20834e1.m97805c();
                        c113574 = new C113574(absolutePath, null);
                        c113541.L$0 = C13441l.m71974a(r14);
                        c113541.L$1 = file3;
                        c113541.L$2 = str2;
                        c113541.L$3 = C13441l.m71974a(file2);
                        c113541.L$4 = absolutePath;
                        c113541.label = 3;
                        if (C20842g.m97842g(abstractC20875m2M97805c, c113574, c113541) != objM10689f) {
                            file4 = file2;
                            r10 = r14;
                            str3 = absolutePath;
                            File file8 = new File(file3, str2 + ".pcm");
                            String absolutePath4 = file8.getAbsolutePath();
                            parentFile = file8.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            AbstractC20875m2 abstractC20875m2M97805c5 = C20834e1.m97805c();
                            C113586 c113588 = new C113586(str3, absolutePath4, null);
                            c113541.L$0 = C13441l.m71974a(r10);
                            c113541.L$1 = C13441l.m71974a(file3);
                            c113541.L$2 = C13441l.m71974a(str2);
                            c113541.L$3 = C13441l.m71974a(file4);
                            c113541.L$4 = C13441l.m71974a(str3);
                            c113541.L$5 = C13441l.m71974a(file8);
                            c113541.L$6 = C13441l.m71974a(absolutePath4);
                            c113541.label = 4;
                            break;
                        }
                        return objM10689f;
                    case 3:
                        str3 = (String) c113541.L$4;
                        file4 = (File) c113541.L$3;
                        str2 = (String) c113541.L$2;
                        file3 = (File) c113541.L$1;
                        byte[] bArr4 = (byte[]) c113541.L$0;
                        C20234p.m95621b(obj);
                        r10 = bArr4;
                        File file9 = new File(file3, str2 + ".pcm");
                        String absolutePath5 = file9.getAbsolutePath();
                        parentFile = file9.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        AbstractC20875m2 abstractC20875m2M97805c6 = C20834e1.m97805c();
                        C113586 c113589 = new C113586(str3, absolutePath5, null);
                        c113541.L$0 = C13441l.m71974a(r10);
                        c113541.L$1 = C13441l.m71974a(file3);
                        c113541.L$2 = C13441l.m71974a(str2);
                        c113541.L$3 = C13441l.m71974a(file4);
                        c113541.L$4 = C13441l.m71974a(str3);
                        c113541.L$5 = C13441l.m71974a(file9);
                        c113541.L$6 = C13441l.m71974a(absolutePath5);
                        c113541.label = 4;
                        break;
                    case 4:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    case 5:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    case 6:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    default:
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (IOException e10) {
                e = e10;
                String str4 = "保存录音文件失败: " + e.getMessage();
                JL_Log.m62986e(this.TAG, str4);
                AbstractC20875m2 abstractC20875m2M97805c7 = C20834e1.m97805c();
                C113597 c113597 = new C113597(str4, e, null);
                c113541.L$0 = C13441l.m71974a(bArr);
                c113541.L$1 = C13441l.m71974a(e);
                c113541.L$2 = C13441l.m71974a(str4);
                c113541.L$3 = null;
                c113541.L$4 = null;
                c113541.L$5 = null;
                c113541.L$6 = null;
                c113541.label = 5;
            } catch (Exception e11) {
                e = e11;
                String str5 = "处理录音数据失败: " + e.getMessage();
                JL_Log.m62986e(this.TAG, str5);
                AbstractC20875m2 abstractC20875m2M97805c8 = C20834e1.m97805c();
                C113608 c113608 = new C113608(str5, e, null);
                c113541.L$0 = C13441l.m71974a(bArr);
                c113541.L$1 = C13441l.m71974a(e);
                c113541.L$2 = C13441l.m71974a(str5);
                c113541.L$3 = null;
                c113541.L$4 = null;
                c113541.L$5 = null;
                c113541.L$6 = null;
                c113541.label = 6;
            }
        } catch (IOException e12) {
            e = e12;
            bArr = r10;
            String str6 = "保存录音文件失败: " + e.getMessage();
            JL_Log.m62986e(this.TAG, str6);
            AbstractC20875m2 abstractC20875m2M97805c9 = C20834e1.m97805c();
            C113597 c113598 = new C113597(str6, e, null);
            c113541.L$0 = C13441l.m71974a(bArr);
            c113541.L$1 = C13441l.m71974a(e);
            c113541.L$2 = C13441l.m71974a(str6);
            c113541.L$3 = null;
            c113541.L$4 = null;
            c113541.L$5 = null;
            c113541.L$6 = null;
            c113541.label = 5;
        } catch (Exception e13) {
            e = e13;
            bArr = r10;
            String str7 = "处理录音数据失败: " + e.getMessage();
            JL_Log.m62986e(this.TAG, str7);
            AbstractC20875m2 abstractC20875m2M97805c10 = C20834e1.m97805c();
            C113608 c113609 = new C113608(str7, e, null);
            c113541.L$0 = C13441l.m71974a(bArr);
            c113541.L$1 = C13441l.m71974a(e);
            c113541.L$2 = C13441l.m71974a(str7);
            c113541.L$3 = null;
            c113541.L$4 = null;
            c113541.L$5 = null;
            c113541.L$6 = null;
            c113541.label = 6;
        }
    }

    public final RecordingState getCurrentState() {
        return this._recordingState.getValue();
    }

    public final InterfaceC2021a0<RecordingEvent> getRecordingEvent() {
        return this.recordingEvent;
    }

    public final InterfaceC2041k0<RecordingState> getRecordingState() {
        return this.recordingState;
    }

    public final void init(Context context, RecordConfig recordConfig) {
        context.getClass();
        recordConfig.getClass();
        this.context = context;
        this.recordConfig = recordConfig;
        WatchManager watchManager = WatchManager.getInstance();
        RecordOpImpl recordOpImpl = this.mRecordOp;
        if (recordOpImpl != null && this.boundWatchManager == watchManager) {
            JL_Log.m62983d(this.TAG, "init skipped (RecordOpImpl still bound to current WatchManager)");
            return;
        }
        if (recordOpImpl != null) {
            if (recordOpImpl == null) {
                try {
                    C15526s.m79949m("mRecordOp");
                    recordOpImpl = null;
                } catch (Exception e10) {
                    JL_Log.m62993w(this.TAG, "release stale RecordOpImpl error: " + e10.getMessage());
                }
            }
            recordOpImpl.release();
        }
        RecordOpImpl recordOpImpl2 = new RecordOpImpl(watchManager);
        this.mRecordOp = recordOpImpl2;
        recordOpImpl2.addOnRecordStateCallback(this.mRecordStateCallback);
        this.boundWatchManager = watchManager;
        JL_Log.m62983d(this.TAG, "WatchRecordManager initialized, WatchManager@" + Integer.toHexString(System.identityHashCode(watchManager)));
    }

    public final void release() {
        OpusManager opusManager = this.opusManager;
        if (opusManager != null) {
            if (opusManager == null) {
                C15526s.m79949m("opusManager");
                opusManager = null;
            }
            opusManager.release();
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final WatchRecordManager getInstance() {
            return (WatchRecordManager) WatchRecordManager.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
