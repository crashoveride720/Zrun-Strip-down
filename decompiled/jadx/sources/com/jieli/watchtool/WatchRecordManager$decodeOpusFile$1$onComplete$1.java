package com.jieli.watchtool;

import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import no.InterfaceC16571p;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC13435f(m71960c = "com.jieli.watchtool.WatchRecordManager$decodeOpusFile$1$onComplete$1", m71961f = "WatchRecordManager.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN_BUFFER}, m71963m = "invokeSuspend")
public final class WatchRecordManager$decodeOpusFile$1$onComplete$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ String $outputFilePath;
    int label;
    final /* synthetic */ WatchRecordManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchRecordManager$decodeOpusFile$1$onComplete$1(WatchRecordManager watchRecordManager, String str, InterfaceC2014e<? super WatchRecordManager$decodeOpusFile$1$onComplete$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = watchRecordManager;
        this.$outputFilePath = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new WatchRecordManager$decodeOpusFile$1$onComplete$1(this.this$0, this.$outputFilePath, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((WatchRecordManager$decodeOpusFile$1$onComplete$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            this.this$0._recordingState.setValue(RecordingState.copy$default((RecordingState) this.this$0._recordingState.getValue(), false, null, "音频解码完成", null, 11, null));
            InterfaceC2057v interfaceC2057v = this.this$0._recordingEvent;
            RecordingEvent.DecodeCompleted decodeCompleted = new RecordingEvent.DecodeCompleted(this.$outputFilePath);
            this.label = 1;
            if (interfaceC2057v.emit(decodeCompleted, this) == objM10689f) {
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
