package com.zijun.voicelib.iflytek.summarization;

import bo.InterfaceC2014e;
import co.C2524c;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.iflytek.factory.SparkChainEngineFactory;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import np.AbstractC16581b;
import np.C16589f;
import np.C16613x;
import p020ap.EnumC1304a;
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
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import p687vo.C19633v;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20881o0;
import p766yo.C20923y2;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordSummarizationManager {
    private static final String TAG = "RecordSummarizationManager";
    private final InterfaceC2057v<SummarizationEvent> _eventFlow;
    private final InterfaceC2058w<SummarizationState> _stateFlow;
    private final InterfaceC2021a0<SummarizationEvent> eventFlow;
    private boolean isInitialized;
    private ILlmEngine llmEngine;
    private final InterfaceC20877n0 scope = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));
    private final InterfaceC2041k0<SummarizationState> stateFlow;
    public static final Companion Companion = new Companion(null);
    private static final InterfaceC20227i<RecordSummarizationManager> instance$delegate = C20228j.m95604b(EnumC20229k.SYNCHRONIZED, new InterfaceC16556a() { // from class: com.zijun.voicelib.iflytek.summarization.d
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return RecordSummarizationManager.m66858a();
        }
    });

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.summarization.RecordSummarizationManager$startSummarization$1 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.summarization.RecordSummarizationManager$startSummarization$1", m71961f = "RecordSummarizationManager.kt", m71962l = {106, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, 136, 143}, m71963m = "invokeSuspend")
    public static final class C123041 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
        final /* synthetic */ String $language;
        final /* synthetic */ String $transcriptionText;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123041(String str, String str2, InterfaceC2014e<? super C123041> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$transcriptionText = str;
            this.$language = str2;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummarizationManager.this.new C123041(this.$transcriptionText, this.$language, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C123041) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x010f A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:12:0x0042, B:32:0x0170, B:17:0x0052, B:27:0x0107, B:29:0x010f, B:33:0x017e, B:34:0x0185, B:18:0x005a, B:24:0x007e, B:21:0x0061), top: B:47:0x0018 }] */
        /* JADX WARN: Code duplicated, block: B:31:0x016f  */
        /* JADX WARN: Code duplicated, block: B:33:0x017e A[Catch: Exception -> 0x0047, TryCatch #0 {Exception -> 0x0047, blocks: (B:12:0x0042, B:32:0x0170, B:17:0x0052, B:27:0x0107, B:29:0x010f, B:33:0x017e, B:34:0x0185, B:18:0x005a, B:24:0x007e, B:21:0x0061), top: B:47:0x0018 }] */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x01d0, code lost:
        
            if (r2.emit(r3, r25) == r5) goto L44;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x010f, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            String strBuildPrompt;
            LlmConfig llmConfig;
            Object objM97842g;
            String str;
            InterfaceC2057v interfaceC2057v;
            SummarizationEvent.Completed completed;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    RecordSummarizationManager.this._stateFlow.setValue(SummarizationState.Summarizing.INSTANCE);
                    InterfaceC2057v interfaceC2057v2 = RecordSummarizationManager.this._eventFlow;
                    SummarizationEvent.Started started = SummarizationEvent.Started.INSTANCE;
                    this.label = 1;
                    if (interfaceC2057v2.emit(started, this) == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else if (i10 == 2) {
                    llmConfig = (LlmConfig) this.L$1;
                    String str2 = (String) this.L$0;
                    C20234p.m95621b(obj);
                    strBuildPrompt = str2;
                    objM97842g = obj;
                    str = (String) objM97842g;
                    if (str.length() != 0) {
                        throw new Exception("LLM返回空结果");
                    }
                    C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80953a("LLM返回结果: " + str, new Object[0]);
                    RecordSummarizationManager.this._stateFlow.setValue(SummarizationState.Parsing.INSTANCE);
                    SummarizationResult response = RecordSummarizationManager.this.parseResponse(str, this.$language);
                    RecordSummarizationManager.this._stateFlow.setValue(SummarizationState.Success.INSTANCE);
                    interfaceC2057v = RecordSummarizationManager.this._eventFlow;
                    completed = new SummarizationEvent.Completed(response);
                    this.L$0 = C13441l.m71974a(strBuildPrompt);
                    this.L$1 = C13441l.m71974a(llmConfig);
                    this.L$2 = C13441l.m71974a(str);
                    this.L$3 = C13441l.m71974a(response);
                    this.label = 3;
                    if (interfaceC2057v.emit(completed, this) == objM10689f) {
                        return objM10689f;
                    }
                    C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80953a("总结生成成功", new Object[0]);
                } else if (i10 == 3) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80953a("总结生成成功", new Object[0]);
                } else {
                    if (i10 != 4) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                return C20221e0.f100007a;
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(RecordSummarizationManager.TAG).mo80953a("开始生成总结，转写文本长度: " + this.$transcriptionText.length() + ", 语言: " + this.$language, new Object[0]);
                strBuildPrompt = RecordSummarizationManager.this.buildPrompt(this.$transcriptionText, this.$language);
                aVar.m80962q(RecordSummarizationManager.TAG).mo80953a("提示词已构建，长度: " + strBuildPrompt.length() + ", 语言: " + this.$language, new Object[0]);
                llmConfig = new LlmConfig(LlmConfig.DOMAIN_GENERAL_V35, 0.7f, 2048, 4, 0, null, 32, null);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                RecordSummarizationManager$startSummarization$1$response$1 recordSummarizationManager$startSummarization$1$response$1 = new RecordSummarizationManager$startSummarization$1$response$1(RecordSummarizationManager.this, strBuildPrompt, llmConfig, null);
                this.L$0 = C13441l.m71974a(strBuildPrompt);
                this.L$1 = C13441l.m71974a(llmConfig);
                this.label = 2;
                objM97842g = C20842g.m97842g(abstractC20858j0M97804b, recordSummarizationManager$startSummarization$1$response$1, this);
                if (objM97842g != objM10689f) {
                    str = (String) objM97842g;
                    if (str.length() != 0) {
                        throw new Exception("LLM返回空结果");
                    }
                    C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80953a("LLM返回结果: " + str, new Object[0]);
                    RecordSummarizationManager.this._stateFlow.setValue(SummarizationState.Parsing.INSTANCE);
                    SummarizationResult response2 = RecordSummarizationManager.this.parseResponse(str, this.$language);
                    RecordSummarizationManager.this._stateFlow.setValue(SummarizationState.Success.INSTANCE);
                    interfaceC2057v = RecordSummarizationManager.this._eventFlow;
                    completed = new SummarizationEvent.Completed(response2);
                    this.L$0 = C13441l.m71974a(strBuildPrompt);
                    this.L$1 = C13441l.m71974a(llmConfig);
                    this.L$2 = C13441l.m71974a(str);
                    this.L$3 = C13441l.m71974a(response2);
                    this.label = 3;
                    if (interfaceC2057v.emit(completed, this) == objM10689f) {
                    }
                    C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80953a("总结生成成功", new Object[0]);
                    return C20221e0.f100007a;
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(RecordSummarizationManager.TAG).mo80955c(e10, "总结生成失败", new Object[0]);
                InterfaceC2058w interfaceC2058w = RecordSummarizationManager.this._stateFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "未知错误";
                }
                interfaceC2058w.setValue(new SummarizationState.Failed(message));
                InterfaceC2057v interfaceC2057v3 = RecordSummarizationManager.this._eventFlow;
                String message2 = e10.getMessage();
                SummarizationEvent.Failed failed = new SummarizationEvent.Failed(message2 != null ? message2 : "未知错误");
                this.L$0 = C13441l.m71974a(e10);
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 4;
            }
            return objM10689f;
        }
    }

    private RecordSummarizationManager() {
        InterfaceC2058w<SummarizationState> interfaceC2058wM8759a = C2045m0.m8759a(SummarizationState.Idle.INSTANCE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<SummarizationEvent> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.DROP_OLDEST);
        this._eventFlow = interfaceC2057vM8675a;
        this.eventFlow = C2030f.m8695a(interfaceC2057vM8675a);
    }

    /* JADX INFO: renamed from: a */
    public static RecordSummarizationManager m66858a() {
        return new RecordSummarizationManager();
    }

    /* JADX INFO: renamed from: b */
    public static C20221e0 m66859b(C16589f c16589f) {
        c16589f.getClass();
        c16589f.m83186e(true);
        c16589f.m83187f(true);
        return C20221e0.f100007a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String buildPrompt(String str, String str2) {
        String str3 = "请生成中文总结。";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str3 = "يرجى إنشاء الملخص باللغة العربية.";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str3 = "Bitte erstellen Sie die Zusammenfassung auf Deutsch.";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str3 = "Please generate the summary in English.";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str3 = "Por favor, genere el resumen en español.";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str3 = "Veuillez générer le résumé en français.";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str3 = "Si prega di generare il riassunto in italiano.";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str3 = "日本語で要約を生成してください。";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str3 = "한국어로 요약을 생성해 주세요.";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str3 = "Пожалуйста, создайте резюме на русском языке.";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str3 = "Vui lòng tạo tóm tắt bằng tiếng Việt.";
                }
                break;
        }
        String str4 = "你是一个专业的会议记录总结助手。";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str4 = "أنت مساعد احترافي في تلخيص الاجتماعات.";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str4 = "Sie sind ein professioneller Assistent für Zusammenfassungen.";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str4 = "You are a professional meeting record summarization assistant.";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str4 = "Eres un asistente profesional para resumir reuniones.";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str4 = "Vous êtes un assistant professionnel pour résumer les réunions.";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str4 = "Sei un assistente professionista per riassumere le riunioni.";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str4 = "あなたは専門的な会議記録要約アシスタントです。";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str4 = "당신은 전문적인 회의 기록 요약 어시스턴트입니다.";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str4 = "Вы профессиональный ассистент по резюмированию собраний.";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str4 = "Bạn là trợ lý tóm tắt cuộc họp chuyên nghiệp.";
                }
                break;
        }
        String str5 = "请对以下录音转写内容进行总结分析，提炼核心信息。";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str5 = "يرجى تلخيص وتحليل محتوى الصوت الصوتي التالي لاستخراج المعلومات الرئيسية.";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str5 = "Bitte fassen Sie die folgende Audio-Transkription zusammen und analysieren Sie sie, um die Kerninformationen zu extrahieren.";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str5 = "Please summarize and analyze the following audio transcription content to extract core information.";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str5 = "Por favor, resuma y analice el contenido de la transcripción de audio a continuación para extraer la información clave.";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str5 = "Veuillez résumer et analyser la transcription audio suivante pour extraire les informations clés.";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str5 = "Si prega di riassumere e analizzare il seguente contenuto di trascrizione audio per estrarre le informazioni chiave.";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str5 = "以下の音声転写内容を要約・分析し、核心情報を抽出してください。";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str5 = "다음 오디오 녹취록 내용을 요약하고 핵심 정보를 추출하세요.";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str5 = "Пожалуйста, составьте резюме и проанализируйте следующую расшифровку аудио, выделив основную информацию.";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str5 = "Vui lòng tóm tắt và phân tích nội dung phiên âm sau để trích xuất thông tin chính.";
                }
                break;
        }
        String str6 = "要求：\n1. 提供1-2句话的核心摘要\n2. 列出3-5个关键要点\n3. 提取主要话题标签（2-4个）";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str6 = "المتطلبات:\n1. توفير ملخص أساسي من 1-2 جملة\n2. سرد 3-5 نقاط رئيسية\n3. استخراج علامات المواضيع الرئيسية (2-4)";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str6 = "Anforderungen:\n1. Stellen Sie eine 1-2 Sätze umfassende Kernzusammenfassung bereit\n2. Listen Sie 3-5 wichtige Punkte auf\n3. Extrahieren Sie Haupt-Themen-Tags (2-4)";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str6 = "Requirements:\n1. Provide a 1-2 sentence core summary\n2. List 3-5 key points\n3. Extract main topic tags (2-4)";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str6 = "Requisitos:\n1. Proporcionar un resumen central de 1-2 oraciones\n2. Enumerar 3-5 puntos clave\n3. Extraer etiquetas de tema principales (2-4)";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str6 = "Exigences :\n1. Fournir un résumé principal de 1-2 phrases\n2. Énumérer 3-5 points clés\n3. Extraire les principaux tags de sujet (2-4)";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str6 = "Requisiti:\n1. Fornire un riassunto centrale di 1-2 frasi\n2. Elencare 3-5 punti chiave\n3. Estrarre i tag dell'argomento principale (2-4)";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str6 = "要件：\n1. 1-2文の核心的な要約を提供する\n2. 3-5つの重要なポイントをリストする\n3. 主なトピックタグを抽出する（2-4個）";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str6 = "요구사항:\n1. 1-2문장의 핵심 요약 제공\n2. 3-5개의 핵심 포인트 나열\n3. 주제 태그 추출(2-4개)";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str6 = "Требования:\n1. Предоставьте краткое резюме из 1-2 предложений\n2. Перечислите 3-5 ключевых моментов\n3. Извлеките основные теги темы (2-4)";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str6 = "Yêu cầu:\n1. Cung cấp tóm tắt cốt lõi 1-2 câu\n2. Liệt kê 3-5 điểm chính\n3. Trích xuất thẻ chủ đề chính (2-4)";
                }
                break;
        }
        String str7 = str6;
        String str8 = "输出格式：严格按照以下JSON格式输出，不要包含其他内容\n{\n  \"summary\": \"核心摘要内容\",\n  \"keyPoints\": [\"要点1\", \"要点2\", \"要点3\"],\n  \"topics\": [\"话题1\", \"话题2\"]\n}";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str8 = "تنسيق الإخراج: اتبع بدقة تنسيق JSON أدناه، ولا تتضمن محتوى آخر\n{\n  \"summary\": \"محتوى الملخص الأساسي\",\n  \"keyPoints\": [\"النقطة 1\", \"النقطة 2\", \"النقطة 3\"],\n  \"topics\": [\"الموضوع 1\", \"الموضوع 2\"]\n}";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str8 = "Ausgabeformat: Befolgen Sie strikt das JSON-Format unten, fügen Sie keine anderen Inhalte hinzu\n{\n  \"summary\": \"Inhalt der Kernzusammenfassung\",\n  \"keyPoints\": [\"Punkt 1\", \"Punkt 2\", \"Punkt 3\"],\n  \"topics\": [\"Thema 1\", \"Thema 2\"]\n}";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str8 = "Output Format: Strictly follow the JSON format below, do not include other content\n{\n  \"summary\": \"Core summary content\",\n  \"keyPoints\": [\"Point 1\", \"Point 2\", \"Point 3\"],\n  \"topics\": [\"Topic 1\", \"Topic 2\"]\n}";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str8 = "Formato de salida: Siga estrictamente el formato JSON a continuación, no incluya otro contenido\n{\n  \"summary\": \"Contenido del resumen central\",\n  \"keyPoints\": [\"Punto 1\", \"Punto 2\", \"Punto 3\"],\n  \"topics\": [\"Tema 1\", \"Tema 2\"]\n}";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str8 = "Format de sortie : Suivez strictement le format JSON ci-dessous, n'incluez pas d'autre contenu\n{\n  \"summary\": \"Contenu du résumé central\",\n  \"keyPoints\": [\"Point 1\", \"Point 2\", \"Point 3\"],\n  \"topics\": [\"Sujet 1\", \"Sujet 2\"]\n}";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str8 = "Formato di output: Seguire rigorosamente il formato JSON sottostante, non includere altri contenuti\n{\n  \"summary\": \"Contenuto del riassunto centrale\",\n  \"keyPoints\": [\"Punto 1\", \"Punto 2\", \"Punto 3\"],\n  \"topics\": [\"Argomento 1\", \"Argomento 2\"]\n}";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str8 = "出力形式：以下のJSON形式に厳密に従って出力し、他の内容を含めないでください\n{\n  \"summary\": \"核心的な要約内容\",\n  \"keyPoints\": [\"要点1\", \"要点2\", \"要点3\"],\n  \"topics\": [\"トピック1\", \"トピック2\"]\n}";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str8 = "출력 형식: 아래 JSON 형식을 엄격하게 따르고 다른 내용을 포함하지 마세요\n{\n  \"summary\": \"핵심 요약 내용\",\n  \"keyPoints\": [\"요점 1\", \"요점 2\", \"요점 3\"],\n  \"topics\": [\"주제 1\", \"주제 2\"]\n}";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str8 = "Формат вывода: Строго следуйте формату JSON ниже, не включайте другое содержимое\n{\n  \"summary\": \"Содержание сводки\",\n  \"keyPoints\": [\"Пункт 1\", \"Пункт 2\", \"Пункт 3\"],\n  \"topics\": [\"Тема 1\", \"Тема 2\"]\n}";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str8 = "Định dạng đầu ra: Tuân theo nghiêm ngặt định dạng JSON bên dưới, không bao gồm nội dung khác\n{\n  \"summary\": \"Nội dung tóm tắt cốt lõi\",\n  \"keyPoints\": [\"Điểm 1\", \"Điểm 2\", \"Điểm 3\"],\n  \"topics\": [\"Chủ đề 1\", \"Chủ đề 2\"]\n}";
                }
                break;
        }
        String str9 = str8;
        String str10 = "录音转写内容：";
        switch (str2.hashCode()) {
            case 3121:
                if (str2.equals("ar")) {
                    str10 = "محتوى الصوت الصوتي：";
                }
                break;
            case 3179:
                str2.equals("cn");
                break;
            case 3201:
                if (str2.equals("de")) {
                    str10 = "Audio-Transkriptions-Inhalt：";
                }
                break;
            case 3241:
                if (str2.equals("en")) {
                    str10 = "Audio Transcription Content:";
                }
                break;
            case 3246:
                if (str2.equals("es")) {
                    str10 = "Contenido de la transcripción de audio：";
                }
                break;
            case 3276:
                if (str2.equals("fr")) {
                    str10 = "Contenu de la transcription audio：";
                }
                break;
            case 3371:
                if (str2.equals("it")) {
                    str10 = "Contenuto della trascrizione audio：";
                }
                break;
            case 3383:
                if (str2.equals("ja")) {
                    str10 = "音声転写内容：";
                }
                break;
            case 3428:
                if (str2.equals("ko")) {
                    str10 = "오디오 녹취록 내용：";
                }
                break;
            case 3651:
                if (str2.equals("ru")) {
                    str10 = "Содержание расшифровки аудио：";
                }
                break;
            case 3763:
                if (str2.equals("vi")) {
                    str10 = "Nội dung phiên âm：";
                }
                break;
        }
        return C19633v.m94005n("\n            " + str4 + " " + str3 + "\n\n            " + str5 + "\n\n            " + str7 + "\n\n            " + str9 + "\n\n            " + str10 + "\n            " + str + "\n                    ");
    }

    public static /* synthetic */ String buildPrompt$default(RecordSummarizationManager recordSummarizationManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "cn";
        }
        return recordSummarizationManager.buildPrompt(str, str2);
    }

    private final String extractJsonFromResponse(String str) {
        int iM93917l0 = C19614g0.m93917l0(str, '{', 0, false, 6, null);
        int iM93927r0 = C19614g0.m93927r0(str, '}', 0, false, 6, null);
        return (iM93917l0 == -1 || iM93927r0 == -1 || iM93927r0 <= iM93917l0) ? str : str.substring(iM93917l0, iM93927r0 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SummarizationResult parseResponse(String str, String str2) {
        String str3;
        try {
            String strExtractJsonFromResponse = extractJsonFromResponse(str);
            AbstractC16581b abstractC16581bM83265b = C16613x.m83265b(null, new InterfaceC16567l() { // from class: com.zijun.voicelib.iflytek.summarization.c
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return RecordSummarizationManager.m66859b((C16589f) obj);
                }
            }, 1, null);
            abstractC16581bM83265b.m83166d();
            LlmResponse llmResponse = (LlmResponse) abstractC16581bM83265b.m83163a(LlmResponse.Companion.serializer(), strExtractJsonFromResponse);
            str3 = str2;
            try {
                return new SummarizationResult(llmResponse.getSummary(), llmResponse.getKeyPoints(), llmResponse.getTopics(), System.currentTimeMillis(), str3);
            } catch (Exception e10) {
                e = e10;
                C15836a.f84054a.m80962q(TAG).mo80955c(e, "解析LLM响应失败", new Object[0]);
                return new SummarizationResult(C19618i0.m93942u1(str, 200), C20803r.m97725l(), C20803r.m97725l(), System.currentTimeMillis(), str3);
            }
        } catch (Exception e11) {
            e = e11;
            str3 = str2;
        }
    }

    public static /* synthetic */ SummarizationResult parseResponse$default(RecordSummarizationManager recordSummarizationManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "cn";
        }
        return recordSummarizationManager.parseResponse(str, str2);
    }

    public static /* synthetic */ void startSummarization$default(RecordSummarizationManager recordSummarizationManager, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "cn";
        }
        recordSummarizationManager.startSummarization(str, str2);
    }

    public final void cancel() {
        try {
            ILlmEngine iLlmEngine = this.llmEngine;
            if (iLlmEngine != null) {
                iLlmEngine.stop();
            }
            this._stateFlow.setValue(SummarizationState.Idle.INSTANCE);
            C15836a.f84054a.m80962q(TAG).mo80953a("总结任务已取消", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "取消总结任务失败", new Object[0]);
        }
    }

    public final InterfaceC2021a0<SummarizationEvent> getEventFlow() {
        return this.eventFlow;
    }

    public final InterfaceC2041k0<SummarizationState> getStateFlow() {
        return this.stateFlow;
    }

    public final void init() {
        if (this.isInitialized) {
            C15836a.f84054a.m80962q(TAG).mo80953a("总结管理器已初始化", new Object[0]);
            return;
        }
        try {
            this.llmEngine = new SparkChainEngineFactory(null, 1, null).createLlmEngine();
            this.isInitialized = true;
            C15836a.f84054a.m80962q(TAG).mo80953a("总结管理器初始化成功", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "总结管理器初始化失败", new Object[0]);
            this._stateFlow.setValue(new SummarizationState.Failed("初始化失败: " + e10.getMessage()));
        }
    }

    public final void release() {
        try {
            ILlmEngine iLlmEngine = this.llmEngine;
            if (iLlmEngine != null) {
                iLlmEngine.release();
            }
            this.llmEngine = null;
            this.isInitialized = false;
            this._stateFlow.setValue(SummarizationState.Idle.INSTANCE);
            C15836a.f84054a.m80962q(TAG).mo80953a("总结管理器资源已释放", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "释放总结管理器资源失败", new Object[0]);
        }
    }

    public final void startSummarization(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (!this.isInitialized || this.llmEngine == null) {
            C15836a.f84054a.m80962q(TAG).mo80954b("总结管理器未初始化", new Object[0]);
            this._stateFlow.setValue(new SummarizationState.Failed("服务未初始化"));
            this._eventFlow.mo8667b(new SummarizationEvent.Failed("服务未初始化"));
        } else {
            if (!C19614g0.m93923o0(str)) {
                C20852i.m97865d(this.scope, null, null, new C123041(str, str2, null), 3, null);
                return;
            }
            C15836a.f84054a.m80962q(TAG).mo80954b("转写文本为空", new Object[0]);
            this._stateFlow.setValue(new SummarizationState.Failed("转写内容为空"));
            this._eventFlow.mo8667b(new SummarizationEvent.Failed("转写内容为空"));
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        public final RecordSummarizationManager getInstance() {
            return (RecordSummarizationManager) RecordSummarizationManager.instance$delegate.getValue();
        }

        private Companion() {
        }
    }
}
