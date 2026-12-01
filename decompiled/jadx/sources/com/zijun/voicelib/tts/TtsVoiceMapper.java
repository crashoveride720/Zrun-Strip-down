package com.zijun.voicelib.tts;

import com.umeng.analytics.pro.C11807bt;
import java.util.Map;
import p687vo.C19614g0;
import p739xn.C20238t;
import p765yn.C20795m0;

/* JADX INFO: loaded from: classes5.dex */
public final class TtsVoiceMapper {
    public static final TtsVoiceMapper INSTANCE = new TtsVoiceMapper();
    private static final Map<String, String> VOICE_MAP = C20795m0.m97645k(C20238t.m95628a("zh", "x4_yezi"), C20238t.m95628a("zh-CN", "x4_yezi"), C20238t.m95628a("en", "x4_enus_catherine_profnews"), C20238t.m95628a("en-US", "x4_enus_catherine_profnews"), C20238t.m95628a("ja", "x4_jajp_zhongcun_assist"), C20238t.m95628a("ko", "x2_KoKr_Miya"), C20238t.m95628a("ru", "x2_RuRu_Keshu"), C20238t.m95628a("fr", "x2_FrRgM_Lisa"), C20238t.m95628a("ar", "x2_aren_rania"), C20238t.m95628a("bg", "x2_bgbg_zlati"), C20238t.m95628a("fa", "x2_fair_saheli"), C20238t.m95628a(C11807bt.f67022aF, "x2_natali"), C20238t.m95628a("pt-BR", "sonia"), C20238t.m95628a("tl", "x2_tlph_grace"), C20238t.m95628a("nl", "x2_nlnl_robin"), C20238t.m95628a("ha", "x2_hang_zainab"), C20238t.m95628a("cs", "x2_cscz_vlasta"), C20238t.m95628a("ro", "x2_roro_cristina"), C20238t.m95628a("bn", "x2_bnbd_elmy"), C20238t.m95628a("ms", "x2_msmy_hashim"), C20238t.m95628a("pt", "maria"), C20238t.m95628a("sv", "x2_svse_michaela"), C20238t.m95628a("sw", "x2_swtz_hamdan"), C20238t.m95628a("it", "x2_itit_elsa"), C20238t.m95628a("tr", "x2_trtr_ersoy"), C20238t.m95628a("ta", "x2_tain_valluvar"), C20238t.m95628a("th", "x2_thth_premwadee"), C20238t.m95628a("uk", "x2_ukua_olena"), C20238t.m95628a("ur", "x2_urpk_fatima"), C20238t.m95628a("uz", "x2_uzuz_nodira"), C20238t.m95628a("es", "gabriela"), C20238t.m95628a("el", "x2_elgr_dimitra"), C20238t.m95628a("hi", "x2_hiin_swati"), C20238t.m95628a("vi", "x2_ViVn_ThuHien"), C20238t.m95628a("id", "x2_IdId_Fira"), C20238t.m95628a("de", "x2_dede_christiane"));

    private TtsVoiceMapper() {
    }

    public final String getVoiceName(String str) {
        if (str == null || C19614g0.m93923o0(str)) {
            return TtsConfig.VOICE_DEFAULT;
        }
        Map<String, String> map = VOICE_MAP;
        String str2 = map.get(str);
        if (str2 != null) {
            return str2;
        }
        String str3 = map.get(C19614g0.m93908g1(str, "-", null, 2, null));
        return str3 == null ? TtsConfig.VOICE_DEFAULT : str3;
    }

    public final boolean isLanguageSupported(String str) {
        if (str == null || C19614g0.m93923o0(str)) {
            return false;
        }
        Map<String, String> map = VOICE_MAP;
        return map.containsKey(str) || map.containsKey(C19614g0.m93908g1(str, "-", null, 2, null));
    }
}
