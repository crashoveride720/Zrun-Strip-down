package com.jieli.watchtool;

import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.model.RecordState;
import com.jieli.jl_rcsp.util.JL_Log;
import com.jieli.watchtool.config.RecordConfig;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$mRecordStateCallback$1$1", m71961f = "WatchRecordManager.kt", m71962l = {118, 128, 141}, m71963m = "invokeSuspend")
public final class WatchRecordManager$mRecordStateCallback$1$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ RecordState $record;
    Object L$0;
    int label;
    final /* synthetic */ WatchRecordManager this$0;

    /* JADX INFO: renamed from: com.jieli.watchtool.WatchRecordManager$mRecordStateCallback$1$1$1 */
    @InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$mRecordStateCallback$1$1$1", m71961f = "WatchRecordManager.kt", m71962l = {146}, m71963m = "invokeSuspend")
    public static final class C113531 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ byte[] $voiceData;
        int label;
        final /* synthetic */ WatchRecordManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113531(WatchRecordManager watchRecordManager, byte[] bArr, InterfaceC2014e<? super C113531> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.this$0 = watchRecordManager;
            this.$voiceData = bArr;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new C113531(this.this$0, this.$voiceData, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C113531) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                WatchRecordManager watchRecordManager = this.this$0;
                byte[] bArr = this.$voiceData;
                this.label = 1;
                if (watchRecordManager.saveVoiceData(bArr, this) == objM10689f) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchRecordManager$mRecordStateCallback$1$1(RecordState recordState, WatchRecordManager watchRecordManager, InterfaceC2014e<? super WatchRecordManager$mRecordStateCallback$1$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.$record = recordState;
        this.this$0 = watchRecordManager;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new WatchRecordManager$mRecordStateCallback$1$1(this.$record, this.this$0, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((WatchRecordManager$mRecordStateCallback$1$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0140  */
    /* JADX WARN: Code duplicated, block: B:37:0x0143  */
    /* JADX WARN: Code duplicated, block: B:39:0x0146  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a1, code lost:
    
        if (r1.emit(r2, r13) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e9, code lost:
    
        if (r14.emit(r1, r13) == r0) goto L32;
     */
    @Override // p314eo.AbstractC13430a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte[] bArr;
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        RecordConfig recordConfig = null;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            int state = this.$record.getState();
            if (state == 0) {
                JL_Log.m62983d(this.this$0.TAG, "手表停止录音");
                InterfaceC2058w interfaceC2058w = this.this$0._recordingState;
                Integer numM71958e = C13431b.m71958e(this.$record.getState());
                RecordConfig recordConfig2 = this.this$0.recordConfig;
                if (recordConfig2 == null) {
                    C15526s.m79949m("recordConfig");
                    recordConfig2 = null;
                }
                interfaceC2058w.setValue(new RecordingState(false, numM71958e, "录音结束", recordConfig2.getAudioFormat()));
                byte[] voiceData = this.$record.getVoiceData();
                InterfaceC2057v interfaceC2057v = this.this$0._recordingEvent;
                RecordingEvent.Stopped stopped = new RecordingEvent.Stopped(voiceData);
                this.L$0 = voiceData;
                this.label = 3;
                if (interfaceC2057v.emit(stopped, this) != objM10689f) {
                    bArr = voiceData;
                    if (bArr != null) {
                        if (!(bArr.length == 0)) {
                            C20852i.m97865d(C20881o0.m98017a(C20834e1.m97804b()), null, null, new C113531(this.this$0, bArr, null), 3, null);
                        }
                    }
                }
            } else if (state == 1) {
                JL_Log.m62983d(this.this$0.TAG, "手表开始录音");
                InterfaceC2058w interfaceC2058w2 = this.this$0._recordingState;
                Integer numM71958e2 = C13431b.m71958e(this.$record.getState());
                RecordConfig recordConfig3 = this.this$0.recordConfig;
                if (recordConfig3 == null) {
                    C15526s.m79949m("recordConfig");
                } else {
                    recordConfig = recordConfig3;
                }
                interfaceC2058w2.setValue(new RecordingState(true, numM71958e2, "录音开始", recordConfig.getAudioFormat()));
                InterfaceC2057v interfaceC2057v2 = this.this$0._recordingEvent;
                RecordingEvent.Started started = RecordingEvent.Started.INSTANCE;
                this.label = 1;
            } else if (state == 2) {
                JL_Log.m62983d(this.this$0.TAG, "手表录音数据回传");
                this.this$0._recordingState.setValue(RecordingState.copy$default((RecordingState) this.this$0._recordingState.getValue(), false, null, "录音进行中...", null, 11, null));
                byte[] voiceDataBlock = this.$record.getVoiceDataBlock();
                JL_Log.m62983d(this.this$0.TAG, "录音数据包大小：" + voiceDataBlock.length);
                InterfaceC2057v interfaceC2057v3 = this.this$0._recordingEvent;
                RecordingEvent.Working working = new RecordingEvent.Working(voiceDataBlock);
                this.L$0 = C13441l.m71974a(voiceDataBlock);
                this.label = 2;
            }
            return objM10689f;
        }
        if (i10 != 1) {
            if (i10 == 2) {
            } else {
                if (i10 != 3) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bArr = (byte[]) this.L$0;
                C20234p.m95621b(obj);
                if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        C20852i.m97865d(C20881o0.m98017a(C20834e1.m97804b()), null, null, new C113531(this.this$0, bArr, null), 3, null);
                    }
                }
            }
        }
        C20234p.m95621b(obj);
        return C20221e0.f100007a;
    }
}
