package com.zijun.zrun.p266ui.device.record;

import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2257g;
import cm.C2272l;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.iflytek.summarization.RecordSummarizationManager;
import com.zijun.voicelib.iflytek.summarization.SummarizationEvent;
import com.zijun.voicelib.iflytek.summarization.SummarizationResult;
import com.zijun.voicelib.iflytek.transcription.ParsedTranscription;
import com.zijun.voicelib.iflytek.transcription.RecordingTranscriptionManager;
import com.zijun.voicelib.iflytek.transcription.RoleSegment;
import com.zijun.voicelib.iflytek.transcription.TranscriptionConfig;
import com.zijun.voicelib.iflytek.transcription.TranscriptionResultEvent;
import com.zijun.voicelib.iflytek.transcription.TranscriptionSegment;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16029b4;
import mp.C16272f;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import okhttp3.internal.http.StatusLine;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19604b0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20834e1;
import p766yo.C20852i;
import p766yo.C20906u1;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C12626b extends C1637f {

    /* JADX INFO: renamed from: A */
    public String f71220A;

    /* JADX INFO: renamed from: B */
    public String f71221B;

    /* JADX INFO: renamed from: s */
    public final RecordingTranscriptionManager f71222s = RecordingTranscriptionManager.Companion.getInstance();

    /* JADX INFO: renamed from: t */
    public final RecordSummarizationManager f71223t = RecordSummarizationManager.Companion.getInstance();

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<a> f71224u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<a> f71225v;

    /* JADX INFO: renamed from: w */
    public long f71226w;

    /* JADX INFO: renamed from: x */
    public String f71227x;

    /* JADX INFO: renamed from: y */
    public boolean f71228y;

    /* JADX INFO: renamed from: z */
    public boolean f71229z;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$handleSummarizationEvent$1", m71961f = "RecordConvertViewModel.kt", m71962l = {183}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71236h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SummarizationEvent f71238j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SummarizationEvent summarizationEvent, InterfaceC2014e<? super b> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f71238j = summarizationEvent;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12626b.this.new b(this.f71238j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71236h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12626b c12626b = C12626b.this;
                SummarizationResult result = ((SummarizationEvent.Completed) this.f71238j).getResult();
                this.f71236h = 1;
                obj = c12626b.m68384h0(result, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12626b c12626b2 = C12626b.this;
            if (zBooleanValue) {
                c12626b2.f71224u.setValue(a.e.f71234a);
            } else {
                c12626b2.f71224u.setValue(a.e.f71234a);
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$handleTranscriptionEvent$3", m71961f = "RecordConvertViewModel.kt", m71962l = {152}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71239h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ParsedTranscription f71241j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ParsedTranscription parsedTranscription, InterfaceC2014e<? super c> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f71241j = parsedTranscription;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12626b.this.new c(this.f71241j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71239h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C12626b c12626b = C12626b.this;
                ParsedTranscription parsedTranscription = this.f71241j;
                this.f71239h = 1;
                obj = c12626b.m68385i0(parsedTranscription, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            C12626b c12626b2 = C12626b.this;
            if (zBooleanValue) {
                c12626b2.f71220A = this.f71241j.getFullText();
                C12626b.this.m68387k0(this.f71241j.getFullText());
            } else {
                c12626b2.f71224u.setValue(new a.C21637a("保存转写结果失败"));
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$observeSummarizationEvents$1", m71961f = "RecordConvertViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<SummarizationEvent, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71242h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71243i;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            d dVar = C12626b.this.new d(interfaceC2014e);
            dVar.f71243i = obj;
            return dVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            SummarizationEvent summarizationEvent = (SummarizationEvent) this.f71243i;
            C2524c.m10689f();
            if (this.f71242h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C12626b.this.m68379c0(summarizationEvent);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SummarizationEvent summarizationEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(summarizationEvent, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$observeTranscriptionEvents$1", m71961f = "RecordConvertViewModel.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<TranscriptionResultEvent, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71245h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f71246i;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            e eVar = C12626b.this.new e(interfaceC2014e);
            eVar.f71246i = obj;
            return eVar;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            TranscriptionResultEvent transcriptionResultEvent = (TranscriptionResultEvent) this.f71246i;
            C2524c.m10689f();
            if (this.f71245h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            C12626b.this.m68380d0(transcriptionResultEvent);
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16571p
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(TranscriptionResultEvent transcriptionResultEvent, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(transcriptionResultEvent, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$resetTranscription$2", m71961f = "RecordConvertViewModel.kt", m71962l = {303, StatusLine.HTTP_PERM_REDIRECT}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71248h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f71249i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C12626b f71250j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j10, C12626b c12626b, InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f71249i = j10;
            this.f71250j = c12626b;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new f(this.f71249i, this.f71250j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
        
            if (r13.mo81746h(r5, "", r12) == r1) goto L22;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Exception exc;
            f fVar;
            Exception e10;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71248h;
            if (i10 != 0) {
                try {
                    if (i10 == 1) {
                        C20234p.m95621b(obj);
                        fVar = this;
                    } else {
                        if (i10 != 2) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        fVar = this;
                    }
                    C15836a.f84054a.m80962q(fVar.f71250j.m8338O()).mo80953a("已清理 recordId=" + fVar.f71249i + " 的转写/总结数据", new Object[0]);
                } catch (Exception e11) {
                    exc = e11;
                    fVar = this;
                    C15836a.f84054a.m80962q(fVar.f71250j.m8338O()).mo80955c(exc, "清理转写/总结数据失败: recordId=" + fVar.f71249i, new Object[0]);
                }
                return C20221e0.f100007a;
            }
            C20234p.m95621b(obj);
            try {
                InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                long j10 = this.f71249i;
                this.f71248h = 1;
                fVar = this;
                try {
                    if (interfaceC16029b4Mo66949w.mo81748j(j10, "", "", fVar) == objM10689f) {
                    }
                    return objM10689f;
                } catch (Exception e12) {
                    e10 = e12;
                    exc = e10;
                    C15836a.f84054a.m80962q(fVar.f71250j.m8338O()).mo80955c(exc, "清理转写/总结数据失败: recordId=" + fVar.f71249i, new Object[0]);
                }
            } catch (Exception e13) {
                e10 = e13;
                fVar = this;
                exc = e10;
                C15836a.f84054a.m80962q(fVar.f71250j.m8338O()).mo80955c(exc, "清理转写/总结数据失败: recordId=" + fVar.f71249i, new Object[0]);
            }
            InterfaceC16029b4 interfaceC16029b4Mo66949w2 = C17726d0.f90531a.m86442b().mo66949w();
            long j11 = fVar.f71249i;
            fVar.f71248h = 2;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel", m71961f = "RecordConvertViewModel.kt", m71962l = {409}, m71963m = "saveSummarizationToDatabase")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f71251h;

        /* JADX INFO: renamed from: i */
        public Object f71252i;

        /* JADX INFO: renamed from: j */
        public Object f71253j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f71254k;

        /* JADX INFO: renamed from: m */
        public int f71256m;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f71254k = obj;
            this.f71256m |= Integer.MIN_VALUE;
            return C12626b.this.m68384h0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel", m71961f = "RecordConvertViewModel.kt", m71962l = {378}, m71963m = "saveTranscriptionToDatabase")
    public static final class h extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f71257h;

        /* JADX INFO: renamed from: i */
        public Object f71258i;

        /* JADX INFO: renamed from: j */
        public Object f71259j;

        /* JADX INFO: renamed from: k */
        public Object f71260k;

        /* JADX INFO: renamed from: l */
        public /* synthetic */ Object f71261l;

        /* JADX INFO: renamed from: n */
        public int f71263n;

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f71261l = obj;
            this.f71263n |= Integer.MIN_VALUE;
            return C12626b.this.m68385i0(null, this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordConvertViewModel$startTranscription$1", m71961f = "RecordConvertViewModel.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71264h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f71266j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TranscriptionConfig f71267k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, TranscriptionConfig transcriptionConfig, InterfaceC2014e<? super i> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f71266j = str;
            this.f71267k = transcriptionConfig;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C12626b.this.new i(this.f71266j, this.f71267k, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71264h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    RecordingTranscriptionManager recordingTranscriptionManager = C12626b.this.f71222s;
                    String str = this.f71266j;
                    TranscriptionConfig transcriptionConfig = this.f71267k;
                    this.f71264h = 1;
                    obj = recordingTranscriptionManager.submitAudioFile(str, transcriptionConfig, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                String str2 = (String) obj;
                C12626b.this.f71227x = str2;
                C15836a.f84054a.m80962q(C12626b.this.m8338O()).mo80953a("任务提交成功，订单号: " + str2, new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C12626b.this.m8338O()).mo80955c(e10, "任务提交失败: " + e10.getMessage(), new Object[0]);
                C12626b.this.f71224u.setValue(new a.C21637a("任务提交失败: " + e10.getMessage()));
            }
            return C20221e0.f100007a;
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    public C12626b() {
        InterfaceC2058w<a> interfaceC2058wM8759a = C2045m0.m8759a(a.b.f71231a);
        this.f71224u = interfaceC2058wM8759a;
        this.f71225v = interfaceC2058wM8759a;
        this.f71220A = "";
        this.f71221B = "cn";
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m68377a0() {
        String strM99174n = C21275b0.f103086a.m99174n("raasr_api_key", "b78b134cf7177dda2407c6b9fefd071f");
        if (strM99174n == null) {
            strM99174n = "";
        }
        if (strM99174n.length() == 0) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("录音转写 API Key 未配置", new Object[0]);
            this.f71224u.setValue(new a.C21637a("录音转写服务未配置"));
            return false;
        }
        try {
            this.f71222s.init(strM99174n);
            this.f71223t.init();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("总结管理器初始化成功", new Object[0]);
            return true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "初始化转写服务失败: " + e10.getMessage(), new Object[0]);
            this.f71224u.setValue(new a.C21637a("初始化转写服务失败"));
            return false;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC2041k0<a> m68378b0() {
        return this.f71225v;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m68379c0(SummarizationEvent summarizationEvent) {
        if (summarizationEvent instanceof SummarizationEvent.Started) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("总结任务已启动", new Object[0]);
            return;
        }
        if (summarizationEvent instanceof SummarizationEvent.Progress) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("总结进度: " + ((SummarizationEvent.Progress) summarizationEvent).getText(), new Object[0]);
            return;
        }
        if (summarizationEvent instanceof SummarizationEvent.Completed) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("总结完成", new Object[0]);
            m8339P(new b(summarizationEvent, null));
        } else {
            if (!(summarizationEvent instanceof SummarizationEvent.Failed)) {
                C16666h.m83504a();
                return;
            }
            C15836a.f84054a.m80962q(m8338O()).mo80954b("总结失败: " + ((SummarizationEvent.Failed) summarizationEvent).getError(), new Object[0]);
            this.f71224u.setValue(a.e.f71234a);
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68380d0(TranscriptionResultEvent transcriptionResultEvent) {
        if (transcriptionResultEvent instanceof TranscriptionResultEvent.TaskCreated) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("任务已创建: " + ((TranscriptionResultEvent.TaskCreated) transcriptionResultEvent).getOrderId(), new Object[0]);
            return;
        }
        if (transcriptionResultEvent instanceof TranscriptionResultEvent.UploadProgress) {
            TranscriptionResultEvent.UploadProgress uploadProgress = (TranscriptionResultEvent.UploadProgress) transcriptionResultEvent;
            C15836a.f84054a.m80962q(m8338O()).mo80953a("上传进度: " + uploadProgress.getOrderId() + " - " + uploadProgress.getProgress() + "%", new Object[0]);
            return;
        }
        if (transcriptionResultEvent instanceof TranscriptionResultEvent.ProcessingStarted) {
            C15836a.f84054a.m80962q(m8338O()).mo80953a("开始转写: " + ((TranscriptionResultEvent.ProcessingStarted) transcriptionResultEvent).getOrderId(), new Object[0]);
            this.f71224u.setValue(a.c.f71232a);
            return;
        }
        if (transcriptionResultEvent instanceof TranscriptionResultEvent.ProcessingProgress) {
            TranscriptionResultEvent.ProcessingProgress processingProgress = (TranscriptionResultEvent.ProcessingProgress) transcriptionResultEvent;
            C15836a.f84054a.m80962q(m8338O()).mo80953a("转写进度: " + processingProgress.getOrderId() + " - " + processingProgress.getProgress() + "%", new Object[0]);
            return;
        }
        if (!(transcriptionResultEvent instanceof TranscriptionResultEvent.TranscriptionCompleted)) {
            if (!(transcriptionResultEvent instanceof TranscriptionResultEvent.TaskFailed)) {
                if (!(transcriptionResultEvent instanceof TranscriptionResultEvent.TaskCancelled)) {
                    C16666h.m83504a();
                    return;
                }
                C15836a.f84054a.m80962q(m8338O()).mo80953a("任务已取消: " + ((TranscriptionResultEvent.TaskCancelled) transcriptionResultEvent).getOrderId(), new Object[0]);
                this.f71224u.setValue(new a.C21637a("任务已取消"));
                return;
            }
            TranscriptionResultEvent.TaskFailed taskFailed = (TranscriptionResultEvent.TaskFailed) transcriptionResultEvent;
            C15836a.f84054a.m80962q(m8338O()).mo80954b("转写失败: " + taskFailed.getOrderId() + ", 错误: " + taskFailed.getError(), new Object[0]);
            this.f71224u.setValue(new a.C21637a(taskFailed.getError()));
            return;
        }
        C15836a.a aVar = C15836a.f84054a;
        TranscriptionResultEvent.TranscriptionCompleted transcriptionCompleted = (TranscriptionResultEvent.TranscriptionCompleted) transcriptionResultEvent;
        aVar.m80962q(m8338O()).mo80953a("转写完成: " + transcriptionCompleted.getOrderId(), new Object[0]);
        ParsedTranscription result = transcriptionCompleted.getResult();
        aVar.m80962q(m8338O()).mo80953a("=== 转写结果 ===", new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("完整文本: " + result.getFullText(), new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("原始文本: " + result.getRawText(), new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("时长: " + result.getDuration() + "ms", new Object[0]);
        aVar.m80962q(m8338O()).mo80953a("片段数量: " + result.getSegments().size(), new Object[0]);
        int i10 = 0;
        for (Object obj : result.getSegments()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            TranscriptionSegment transcriptionSegment = (TranscriptionSegment) obj;
            C15836a.f84054a.m80962q(m8338O()).mo80953a("片段[" + i10 + "]: " + transcriptionSegment.getText() + " [" + transcriptionSegment.getBeginTime() + "-" + transcriptionSegment.getEndTime() + "]", new Object[0]);
            i10 = i11;
        }
        List<RoleSegment> roleInfo = result.getRoleInfo();
        if (roleInfo != null) {
            for (RoleSegment roleSegment : roleInfo) {
                C15836a.f84054a.m80962q(m8338O()).mo80953a("角色 " + roleSegment.getRoleId() + SystemInfoUtil.COLON, new Object[0]);
                for (TranscriptionSegment transcriptionSegment2 : roleSegment.getSegments()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80953a("  " + transcriptionSegment2.getText(), new Object[0]);
                }
            }
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("================\n", new Object[0]);
        m8339P(new c(result, null));
    }

    /* JADX INFO: renamed from: e0 */
    public final void m68381e0() {
        if (this.f71229z) {
            return;
        }
        try {
            C2030f.m8720z(C2030f.m8690D(this.f71223t.getEventFlow(), new d(null)), C1064x0.m5375a(this));
            this.f71229z = true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "观察总结事件失败: " + e10.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68382f0() {
        if (this.f71228y) {
            return;
        }
        try {
            C2030f.m8720z(C2030f.m8690D(this.f71222s.getResultEventFlow(), new e(null)), C1064x0.m5375a(this));
            this.f71228y = true;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "观察转写事件失败: " + e10.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68383g0() {
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(m8338O()).mo80953a("重置转写任务，当前状态=" + this.f71224u.getValue() + ", recordId=" + this.f71226w + ", orderId=" + this.f71227x, new Object[0]);
        String str = this.f71227x;
        if (str != null) {
            try {
                this.f71222s.cancelTask(str);
                aVar.m80962q(m8338O()).mo80953a("已取消转写任务: ".concat(str), new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "取消转写任务失败: ".concat(str), new Object[0]);
            }
        }
        try {
            this.f71223t.cancel();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("已取消总结任务", new Object[0]);
        } catch (Exception e11) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e11, "取消总结任务失败", new Object[0]);
        }
        long j10 = this.f71226w;
        if (j10 != 0) {
            C20852i.m97865d(C20906u1.f102128a, C20834e1.m97804b(), null, new f(j10, this, null), 2, null);
        }
        this.f71224u.setValue(a.b.f71231a);
        this.f71226w = 0L;
        this.f71227x = null;
        this.f71220A = "";
        this.f71221B = "cn";
        this.f71228y = false;
        this.f71229z = false;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("转写任务已重置", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: h0 */
    public final Object m68384h0(SummarizationResult summarizationResult, InterfaceC2014e<? super Boolean> interfaceC2014e) throws Throwable {
        g gVar;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f71256m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f71256m = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        Object obj = gVar.f71254k;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar.f71256m;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                if (this.f71226w == 0) {
                    C15836a.f84054a.m80962q(m8338O()).mo80954b("保存总结失败: recordId 未设置", new Object[0]);
                    return C13431b.m71954a(false);
                }
                C2257g c2257g = new C2257g(summarizationResult.getSummary(), summarizationResult.getKeyPoints(), summarizationResult.getTopics(), summarizationResult.getTimestamp(), summarizationResult.getLanguage());
                AbstractC16581b.a aVar = AbstractC16581b.f86297d;
                aVar.m83166d();
                String strM83164b = aVar.m83164b(C2257g.Companion.serializer(), c2257g);
                C15836a.f84054a.m80962q(m8338O()).mo80953a("总结JSON: " + strM83164b, new Object[0]);
                InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                long j10 = this.f71226w;
                gVar.f71251h = summarizationResult;
                gVar.f71252i = C13441l.m71974a(c2257g);
                gVar.f71253j = C13441l.m71974a(strM83164b);
                gVar.f71256m = 1;
                if (interfaceC16029b4Mo66949w.mo81746h(j10, strM83164b, gVar) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                summarizationResult = (SummarizationResult) gVar.f71251h;
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(m8338O()).mo80953a("总结结果已保存到数据库, recordId=" + this.f71226w + ", language=" + summarizationResult.getLanguage(), new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "保存总结结果失败", new Object[0]);
            z10 = false;
        }
        return C13431b.m71954a(z10);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: i0 */
    public final Object m68385i0(ParsedTranscription parsedTranscription, InterfaceC2014e<? super Boolean> interfaceC2014e) throws Throwable {
        h hVar;
        if (interfaceC2014e instanceof h) {
            hVar = (h) interfaceC2014e;
            int i10 = hVar.f71263n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f71263n = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC2014e);
            }
        } else {
            hVar = new h(interfaceC2014e);
        }
        h hVar2 = hVar;
        Object obj = hVar2.f71261l;
        Object objM10689f = C2524c.m10689f();
        int i11 = hVar2.f71263n;
        boolean z10 = true;
        try {
            if (i11 == 0) {
                C20234p.m95621b(obj);
                if (this.f71226w == 0) {
                    C15836a.f84054a.m80962q(m8338O()).mo80954b("保存失败: recordId 未设置", new Object[0]);
                    return C13431b.m71954a(false);
                }
                ArrayList arrayList = new ArrayList();
                List<RoleSegment> roleInfo = parsedTranscription.getRoleInfo();
                List<RoleSegment> list = roleInfo;
                if (list == null || list.isEmpty()) {
                    for (TranscriptionSegment transcriptionSegment : parsedTranscription.getSegments()) {
                        if (!C19614g0.m93923o0(transcriptionSegment.getText())) {
                            String string = MyApp.f69527f.m66896a().getString(R.string.record_person_name);
                            string.getClass();
                            String role = transcriptionSegment.getRole();
                            if (role != null) {
                                string = string + role;
                            }
                            arrayList.add(new C2272l(string, transcriptionSegment.getText()));
                        }
                    }
                } else {
                    for (RoleSegment roleSegment : roleInfo) {
                        String str = MyApp.f69527f.m66896a().getString(R.string.record_person_name) + roleSegment.getRoleId();
                        for (TranscriptionSegment transcriptionSegment2 : roleSegment.getSegments()) {
                            if (!C19614g0.m93923o0(transcriptionSegment2.getText())) {
                                arrayList.add(new C2272l(str, transcriptionSegment2.getText()));
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    C15836a.f84054a.m80962q(m8338O()).mo80959n("转写结果为空", new Object[0]);
                    return C13431b.m71954a(false);
                }
                AbstractC16581b.a aVar = AbstractC16581b.f86297d;
                aVar.m83166d();
                String strM83164b = aVar.m83164b(new C16272f(C2272l.Companion.serializer()), arrayList);
                C15836a.f84054a.m80962q(m8338O()).mo80953a("转写JSON: " + strM83164b, new Object[0]);
                InterfaceC16029b4 interfaceC16029b4Mo66949w = C17726d0.f90531a.m86442b().mo66949w();
                long j10 = this.f71226w;
                hVar2.f71257h = C13441l.m71974a(parsedTranscription);
                hVar2.f71258i = C13441l.m71974a(arrayList);
                hVar2.f71259j = C13441l.m71974a(roleInfo);
                hVar2.f71260k = C13441l.m71974a(strM83164b);
                hVar2.f71263n = 1;
                if (interfaceC16029b4Mo66949w.mo81748j(j10, strM83164b, "", hVar2) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15836a.f84054a.m80962q(m8338O()).mo80953a("转写结果已保存到数据库, recordId=" + this.f71226w, new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "保存转写结果失败", new Object[0]);
            z10 = false;
        }
        return C13431b.m71954a(z10);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m68386j0(String str) {
        str.getClass();
        Long lM93804x = C19604b0.m93804x(str);
        this.f71226w = lM93804x != null ? lM93804x.longValue() : 0L;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置 recordId: " + this.f71226w, new Object[0]);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m68387k0(String str) {
        if (C19614g0.m93923o0(str)) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("转写文本为空，跳过总结", new Object[0]);
            this.f71224u.setValue(a.e.f71234a);
            return;
        }
        try {
            this.f71224u.setValue(a.f.f71235a);
            m68381e0();
            C15836a.f84054a.m80962q(m8338O()).mo80953a("启动总结，语言: " + this.f71221B, new Object[0]);
            this.f71223t.startSummarization(str, this.f71221B);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(m8338O()).mo80955c(e10, "启动总结失败", new Object[0]);
            this.f71224u.setValue(a.e.f71234a);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m68388l0(String str, String str2) {
        str.getClass();
        str2.getClass();
        File file = new File(str);
        if (!file.exists()) {
            C15836a.f84054a.m80962q(m8338O()).mo80954b("文件不存在：" + str, new Object[0]);
            this.f71224u.setValue(new a.C21637a("文件不存在"));
            return;
        }
        if (m68377a0()) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(m8338O()).mo80953a("开始转写音频文件：" + str + ", 语言：" + str2, new Object[0]);
            aVar.m80962q(m8338O()).mo80953a("文件大小：" + file.length() + " 字节", new Object[0]);
            this.f71221B = str2;
            aVar.m80962q(m8338O()).mo80953a("已存储转录语言: " + str2, new Object[0]);
            this.f71224u.setValue(a.d.f71233a);
            m68382f0();
            m8339P(new i(str, new TranscriptionConfig(str2, null, false, 1, 0, null, null, null, false, 0, 0, null, 0, true, false, null, 57314, null), null));
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a */
    public static abstract class a {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$a, reason: collision with other inner class name */
        public static final class C21637a extends a {

            /* JADX INFO: renamed from: a */
            public final String f71230a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C21637a(String str) {
                super(null);
                str.getClass();
                this.f71230a = str;
            }

            /* JADX INFO: renamed from: a */
            public final String m68389a() {
                return this.f71230a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21637a) && C15526s.m79938b(this.f71230a, ((C21637a) obj).f71230a);
            }

            public int hashCode() {
                return this.f71230a.hashCode();
            }

            public String toString() {
                return "Failed(error=" + this.f71230a + ")";
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$b */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f71231a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$c */
        public static final class c extends a {

            /* JADX INFO: renamed from: a */
            public static final c f71232a = new c();

            public c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$d */
        public static final class d extends a {

            /* JADX INFO: renamed from: a */
            public static final d f71233a = new d();

            public d() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$e */
        public static final class e extends a {

            /* JADX INFO: renamed from: a */
            public static final e f71234a = new e();

            public e() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.b$a$f */
        public static final class f extends a {

            /* JADX INFO: renamed from: a */
            public static final f f71235a = new f();

            public f() {
                super(null);
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
