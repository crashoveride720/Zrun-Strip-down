package com.zijun.voicelib.interpretation;

import com.zijun.voicelib.tts.TtsConfig;
import java.util.List;
import java.util.Map;
import p739xn.C20238t;
import p765yn.C20795m0;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class LanguageMapper {
    public static final LanguageMapper INSTANCE = new LanguageMapper();
    private static final Map<String, String> BCP47_TO_RTASR_MAP = C20795m0.m97645k(C20238t.m95628a("zh-CN", "cn"), C20238t.m95628a("en-US", "en"), C20238t.m95628a("ja-JP", "ja"), C20238t.m95628a("ko-KR", "ko"), C20238t.m95628a("ru-RU", "ru"), C20238t.m95628a("fr-FR", "fr"), C20238t.m95628a("es-ES", "es"), C20238t.m95628a("vi-VN", "vi"), C20238t.m95628a("zh-HK", "cn_cantonese"));
    private static final Map<String, String> RTASR_TO_BCP47_MAP = C20795m0.m97645k(C20238t.m95628a("cn", "zh-CN"), C20238t.m95628a("en", "en-US"), C20238t.m95628a("ja", "ja-JP"), C20238t.m95628a("ko", "ko-KR"), C20238t.m95628a("ru", "ru-RU"), C20238t.m95628a("fr", "fr-FR"), C20238t.m95628a("es", "es-ES"), C20238t.m95628a("vi", "vi-VN"), C20238t.m95628a("cn_cantonese", "zh-HK"));
    private static final List<LanguageInfo> SUPPORTED_LANGUAGES = C20803r.m97728o(new LanguageInfo("zh-CN", "cn", "中文(简体)", "Chinese (Simplified)", C20803r.m97728o(TtsConfig.VOICE_XIAOYAN, "xiaofeng"), true, true), new LanguageInfo("zh-HK", "cn_cantonese", "粤语", "Cantonese", C20802q.m97718e("catherine"), true, true), new LanguageInfo("en-US", "en", "英语", "English", C20803r.m97728o("henry", "emily"), true, true), new LanguageInfo("ja-JP", "ja", "日语", "Japanese", C20802q.m97718e("tomoko"), true, true), new LanguageInfo("ko-KR", "ko", "韩语", "Korean", C20802q.m97718e("sunyoung"), true, true), new LanguageInfo("ru-RU", "ru", "俄语", "Russian", C20802q.m97718e("catherine_ru"), true, true), new LanguageInfo("fr-FR", "fr", "法语", "French", C20802q.m97718e("mariane"), true, true), new LanguageInfo("es-ES", "es", "西班牙语", "Spanish", C20802q.m97718e("gabriela"), true, true), new LanguageInfo("vi-VN", "vi", "越南语", "Vietnamese", C20802q.m97718e("quynhanh"), true, true));

    private LanguageMapper() {
    }

    public final String bcp47ToRtasr(String str) {
        str.getClass();
        String str2 = BCP47_TO_RTASR_MAP.get(str);
        return str2 == null ? "cn" : str2;
    }

    public final List<LanguageInfo> getSupportedLanguages() {
        return SUPPORTED_LANGUAGES;
    }

    public final boolean isLanguageSupported(String str) {
        str.getClass();
        return BCP47_TO_RTASR_MAP.containsKey(str);
    }

    public final String rtasrToBcp47(String str) {
        str.getClass();
        String str2 = RTASR_TO_BCP47_MAP.get(str);
        return str2 == null ? "zh-CN" : str2;
    }
}
