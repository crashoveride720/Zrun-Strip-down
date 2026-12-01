package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.umeng.analytics.pro.C11807bt;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public abstract class Language {
    public static final Companion Companion = new Companion(null);
    private final String code;
    private final String fullCode;
    private final String voiceName;

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ar */
    @Keep
    public static final class C2818Ar extends Language {
        public static final C2818Ar INSTANCE = new C2818Ar();

        private C2818Ar() {
            super("ar", "ar-SA", "ar-SA-ZariyahNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Bg */
    @Keep
    public static final class C2819Bg extends Language {
        public static final C2819Bg INSTANCE = new C2819Bg();

        private C2819Bg() {
            super("bg", "bg-BG", "bg-BG-KalinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Bn */
    @Keep
    public static final class C2820Bn extends Language {
        public static final C2820Bn INSTANCE = new C2820Bn();

        private C2820Bn() {
            super("bn", "bn-IN", "bn-IN-TanishaaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Bs */
    @Keep
    public static final class C2821Bs extends Language {
        public static final C2821Bs INSTANCE = new C2821Bs();

        private C2821Bs() {
            super("bs", "bs-BA", "bs-BA-VesnaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Da */
    @Keep
    public static final class C2822Da extends Language {
        public static final C2822Da INSTANCE = new C2822Da();

        private C2822Da() {
            super("da", "da-DK", "da-DK-ChristelNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$De */
    @Keep
    public static final class C2823De extends Language {
        public static final C2823De INSTANCE = new C2823De();

        private C2823De() {
            super("de", "de-DE", "de-DE-KatjaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$El */
    @Keep
    public static final class C2824El extends Language {
        public static final C2824El INSTANCE = new C2824El();

        private C2824El() {
            super("el", "el-GR", "el-GR-AthinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$En */
    @Keep
    public static final class C2825En extends Language {
        public static final C2825En INSTANCE = new C2825En();

        private C2825En() {
            super("en", "en-US", "en-US-AvaMultilingualNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Es */
    @Keep
    public static final class C2826Es extends Language {
        public static final C2826Es INSTANCE = new C2826Es();

        private C2826Es() {
            super("es", "es-ES", "es-ES-ElviraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Et */
    @Keep
    public static final class C2827Et extends Language {
        public static final C2827Et INSTANCE = new C2827Et();

        private C2827Et() {
            super("et", "et-EE", "et-EE-AnuNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Fa */
    @Keep
    public static final class C2828Fa extends Language {
        public static final C2828Fa INSTANCE = new C2828Fa();

        private C2828Fa() {
            super("fa", "fa-IR", "fa-IR-DilaraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Fi */
    @Keep
    public static final class C2829Fi extends Language {
        public static final C2829Fi INSTANCE = new C2829Fi();

        private C2829Fi() {
            super("fi", "fi-FI", "fi-FI-SelmaNeural", null);
        }
    }

    @Keep
    public static final class Fil extends Language {
        public static final Fil INSTANCE = new Fil();

        private Fil() {
            super("fil", "fil-PH", "fil-PH-BlessicaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Fr */
    @Keep
    public static final class C2830Fr extends Language {
        public static final C2830Fr INSTANCE = new C2830Fr();

        private C2830Fr() {
            super("fr", "fr-FR", "fr-FR-DeniseNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ga */
    @Keep
    public static final class C2831Ga extends Language {
        public static final C2831Ga INSTANCE = new C2831Ga();

        private C2831Ga() {
            super("ga", "ga-IE", "ga-IE-OrlaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Gl */
    @Keep
    public static final class C2832Gl extends Language {
        public static final C2832Gl INSTANCE = new C2832Gl();

        private C2832Gl() {
            super("gl", "gl-ES", "gl-ES-SabelaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Hi */
    @Keep
    public static final class C2833Hi extends Language {
        public static final C2833Hi INSTANCE = new C2833Hi();

        private C2833Hi() {
            super("hi", "hi-IN", "hi-IN-AnanyaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Hr */
    @Keep
    public static final class C2834Hr extends Language {
        public static final C2834Hr INSTANCE = new C2834Hr();

        private C2834Hr() {
            super("hr", "hr-HR", "hr-HR-GabrijelaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Hu */
    @Keep
    public static final class C2835Hu extends Language {
        public static final C2835Hu INSTANCE = new C2835Hu();

        private C2835Hu() {
            super("hu", "hu-HU", "hu-HU-NoemiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Id */
    @Keep
    public static final class C2836Id extends Language {
        public static final C2836Id INSTANCE = new C2836Id();

        private C2836Id() {
            super("id", "id-ID", "id-ID-GadisNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$It */
    @Keep
    public static final class C2837It extends Language {
        public static final C2837It INSTANCE = new C2837It();

        private C2837It() {
            super("it", "it-IT", "it-IT-ElsaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ja */
    @Keep
    public static final class C2838Ja extends Language {
        public static final C2838Ja INSTANCE = new C2838Ja();

        private C2838Ja() {
            super("ja", "ja-JP", "ja-JP-NanamiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Jv */
    @Keep
    public static final class C2839Jv extends Language {
        public static final C2839Jv INSTANCE = new C2839Jv();

        private C2839Jv() {
            super("jv", "jv-ID", "jv-ID-SitiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ka */
    @Keep
    public static final class C2840Ka extends Language {
        public static final C2840Ka INSTANCE = new C2840Ka();

        private C2840Ka() {
            super("ka", "ka-GE", "ka-GE-EkaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ko */
    @Keep
    public static final class C2841Ko extends Language {
        public static final C2841Ko INSTANCE = new C2841Ko();

        private C2841Ko() {
            super("ko", "ko-KR", "ko-KR-SunHiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Lo */
    @Keep
    public static final class C2842Lo extends Language {
        public static final C2842Lo INSTANCE = new C2842Lo();

        private C2842Lo() {
            super("lo", "lo-LA", "lo-LA-KeomanyNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Lt */
    @Keep
    public static final class C2843Lt extends Language {
        public static final C2843Lt INSTANCE = new C2843Lt();

        private C2843Lt() {
            super("lt", "lt-LT", "lt-LT-OnaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Lv */
    @Keep
    public static final class C2844Lv extends Language {
        public static final C2844Lv INSTANCE = new C2844Lv();

        private C2844Lv() {
            super("lv", "lv-LV", "lv-LV-EveritaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ms */
    @Keep
    public static final class C2845Ms extends Language {
        public static final C2845Ms INSTANCE = new C2845Ms();

        private C2845Ms() {
            super("ms", "ms-MY", "ms-MY-YasminNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$My */
    @Keep
    public static final class C2846My extends Language {
        public static final C2846My INSTANCE = new C2846My();

        private C2846My() {
            super("my", "my-MM", "my-MM-NilarNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Nl */
    @Keep
    public static final class C2847Nl extends Language {
        public static final C2847Nl INSTANCE = new C2847Nl();

        private C2847Nl() {
            super("nl", "nl-BE", "nl-BE-DenaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Pl */
    @Keep
    public static final class C2848Pl extends Language {
        public static final C2848Pl INSTANCE = new C2848Pl();

        private C2848Pl() {
            super(C11807bt.f67022aF, "pl-PL", "pl-PL-AgnieszkaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Pt */
    @Keep
    public static final class C2849Pt extends Language {
        public static final C2849Pt INSTANCE = new C2849Pt();

        private C2849Pt() {
            super("pt", "pt-BR", "pt-BR-FranciscaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ro */
    @Keep
    public static final class C2850Ro extends Language {
        public static final C2850Ro INSTANCE = new C2850Ro();

        private C2850Ro() {
            super("ro", "ro-RO", "ro-RO-AlinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Ru */
    @Keep
    public static final class C2851Ru extends Language {
        public static final C2851Ru INSTANCE = new C2851Ru();

        private C2851Ru() {
            super("ru", "ru-RU", "ru-RU-SvetlanaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Sk */
    @Keep
    public static final class C2852Sk extends Language {
        public static final C2852Sk INSTANCE = new C2852Sk();

        private C2852Sk() {
            super("sk", "sk-SK", "sk-SK-ViktoriaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Sl */
    @Keep
    public static final class C2853Sl extends Language {
        public static final C2853Sl INSTANCE = new C2853Sl();

        private C2853Sl() {
            super("sl", "sl-SI", "sl-SI-PetraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Sv */
    @Keep
    public static final class C2854Sv extends Language {
        public static final C2854Sv INSTANCE = new C2854Sv();

        private C2854Sv() {
            super("sv", "sv-SE", "sv-SE-SofieNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Th */
    @Keep
    public static final class C2855Th extends Language {
        public static final C2855Th INSTANCE = new C2855Th();

        private C2855Th() {
            super("th", "th-TH", "th-TH-PremwadeeNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Tr */
    @Keep
    public static final class C2856Tr extends Language {
        public static final C2856Tr INSTANCE = new C2856Tr();

        private C2856Tr() {
            super("tr", "tr-TR", "tr-TR-EmelNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Uk */
    @Keep
    public static final class C2857Uk extends Language {
        public static final C2857Uk INSTANCE = new C2857Uk();

        private C2857Uk() {
            super("uk", "uk-UA", "uk-UA-PolinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Uz */
    @Keep
    public static final class C2858Uz extends Language {
        public static final C2858Uz INSTANCE = new C2858Uz();

        private C2858Uz() {
            super("uz", "uz-UZ", "uz-UZ-MadinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Vi */
    @Keep
    public static final class C2859Vi extends Language {
        public static final C2859Vi INSTANCE = new C2859Vi();

        private C2859Vi() {
            super("vi", "vi-VN", "vi-VN-HoaiMyNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.model.Language$Zh */
    @Keep
    public static final class C2860Zh extends Language {
        public static final C2860Zh INSTANCE = new C2860Zh();

        private C2860Zh() {
            super("zh", "zh-CN", "zh-CN-XiaoxiaoNeural", null);
        }
    }

    public /* synthetic */ Language(String str, String str2, String str3, int i10, C15509j c15509j) {
        this(str, str2, (i10 & 4) != 0 ? "" : str3, null);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getFullCode() {
        return this.fullCode;
    }

    public final String getVoiceName() {
        return this.voiceName;
    }

    @Keep
    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        @Keep
        /* JADX INFO: renamed from: of */
        public final Language m12553of(String str) {
            str.getClass();
            Language language = C2818Ar.INSTANCE;
            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                language = C2819Bg.INSTANCE;
                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                    language = C2820Bn.INSTANCE;
                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                        language = C2821Bs.INSTANCE;
                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                            language = C2822Da.INSTANCE;
                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                language = C2823De.INSTANCE;
                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                    language = C2824El.INSTANCE;
                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                        language = C2825En.INSTANCE;
                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                            language = C2826Es.INSTANCE;
                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                language = C2827Et.INSTANCE;
                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                    language = C2828Fa.INSTANCE;
                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                        language = C2829Fi.INSTANCE;
                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                            language = Fil.INSTANCE;
                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                language = C2830Fr.INSTANCE;
                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                    language = C2841Ko.INSTANCE;
                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                        language = C2831Ga.INSTANCE;
                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                            language = C2832Gl.INSTANCE;
                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                language = C2833Hi.INSTANCE;
                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                    language = C2834Hr.INSTANCE;
                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                        language = C2835Hu.INSTANCE;
                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                            language = C2836Id.INSTANCE;
                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                language = C2837It.INSTANCE;
                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                    language = C2838Ja.INSTANCE;
                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                        language = C2839Jv.INSTANCE;
                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                            language = C2840Ka.INSTANCE;
                                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                language = C2842Lo.INSTANCE;
                                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                    language = C2843Lt.INSTANCE;
                                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                        language = C2844Lv.INSTANCE;
                                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                            language = C2845Ms.INSTANCE;
                                                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                language = C2846My.INSTANCE;
                                                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                    language = C2847Nl.INSTANCE;
                                                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                        language = C2848Pl.INSTANCE;
                                                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                            language = C2849Pt.INSTANCE;
                                                                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                language = C2850Ro.INSTANCE;
                                                                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                    language = C2851Ru.INSTANCE;
                                                                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                        language = C2852Sk.INSTANCE;
                                                                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                            language = C2853Sl.INSTANCE;
                                                                                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                language = C2854Sv.INSTANCE;
                                                                                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                    language = C2855Th.INSTANCE;
                                                                                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                        language = C2856Tr.INSTANCE;
                                                                                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                            language = C2857Uk.INSTANCE;
                                                                                                                                                                            if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                                language = C2858Uz.INSTANCE;
                                                                                                                                                                                if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                                    language = C2859Vi.INSTANCE;
                                                                                                                                                                                    if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                                        language = C2860Zh.INSTANCE;
                                                                                                                                                                                        if (!C15526s.m79938b(str, language.getCode()) && !C15526s.m79938b(str, language.getFullCode())) {
                                                                                                                                                                                            return null;
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return language;
        }

        private Companion() {
        }
    }

    private Language(String str, String str2, String str3) {
        this.code = str;
        this.fullCode = str2;
        this.voiceName = str3;
    }

    public /* synthetic */ Language(String str, String str2, String str3, C15509j c15509j) {
        this(str, str2, str3);
    }
}
