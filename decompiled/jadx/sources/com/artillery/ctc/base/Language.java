package com.artillery.ctc.base;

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

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ar */
    @Keep
    public static final class C2629Ar extends Language {
        public static final C2629Ar INSTANCE = new C2629Ar();

        private C2629Ar() {
            super("ar", "ar-SA", "ar-SA-ZariyahNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Bg */
    @Keep
    public static final class C2630Bg extends Language {
        public static final C2630Bg INSTANCE = new C2630Bg();

        private C2630Bg() {
            super("bg", "bg-BG", "bg-BG-KalinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Bn */
    @Keep
    public static final class C2631Bn extends Language {
        public static final C2631Bn INSTANCE = new C2631Bn();

        private C2631Bn() {
            super("bn", "bn-IN", "bn-IN-TanishaaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Bs */
    @Keep
    public static final class C2632Bs extends Language {
        public static final C2632Bs INSTANCE = new C2632Bs();

        private C2632Bs() {
            super("bs", "bs-BA", "bs-BA-VesnaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Da */
    @Keep
    public static final class C2633Da extends Language {
        public static final C2633Da INSTANCE = new C2633Da();

        private C2633Da() {
            super("da", "da-DK", "da-DK-ChristelNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$De */
    @Keep
    public static final class C2634De extends Language {
        public static final C2634De INSTANCE = new C2634De();

        private C2634De() {
            super("de", "de-DE", "de-DE-KatjaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$El */
    @Keep
    public static final class C2635El extends Language {
        public static final C2635El INSTANCE = new C2635El();

        private C2635El() {
            super("el", "el-GR", "el-GR-AthinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$En */
    @Keep
    public static final class C2636En extends Language {
        public static final C2636En INSTANCE = new C2636En();

        private C2636En() {
            super("en", "en-US", "en-US-AvaMultilingualNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Es */
    @Keep
    public static final class C2637Es extends Language {
        public static final C2637Es INSTANCE = new C2637Es();

        private C2637Es() {
            super("es", "es-ES", "es-ES-ElviraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Et */
    @Keep
    public static final class C2638Et extends Language {
        public static final C2638Et INSTANCE = new C2638Et();

        private C2638Et() {
            super("et", "et-EE", "et-EE-AnuNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Fa */
    @Keep
    public static final class C2639Fa extends Language {
        public static final C2639Fa INSTANCE = new C2639Fa();

        private C2639Fa() {
            super("fa", "fa-IR", "fa-IR-DilaraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Fi */
    @Keep
    public static final class C2640Fi extends Language {
        public static final C2640Fi INSTANCE = new C2640Fi();

        private C2640Fi() {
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

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Fr */
    @Keep
    public static final class C2641Fr extends Language {
        public static final C2641Fr INSTANCE = new C2641Fr();

        private C2641Fr() {
            super("fr", "fr-FR", "fr-FR-DeniseNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ga */
    @Keep
    public static final class C2642Ga extends Language {
        public static final C2642Ga INSTANCE = new C2642Ga();

        private C2642Ga() {
            super("ga", "ga-IE", "ga-IE-OrlaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Gl */
    @Keep
    public static final class C2643Gl extends Language {
        public static final C2643Gl INSTANCE = new C2643Gl();

        private C2643Gl() {
            super("gl", "gl-ES", "gl-ES-SabelaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Hi */
    @Keep
    public static final class C2644Hi extends Language {
        public static final C2644Hi INSTANCE = new C2644Hi();

        private C2644Hi() {
            super("hi", "hi-IN", "hi-IN-AnanyaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Hr */
    @Keep
    public static final class C2645Hr extends Language {
        public static final C2645Hr INSTANCE = new C2645Hr();

        private C2645Hr() {
            super("hr", "hr-HR", "hr-HR-GabrijelaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Hu */
    @Keep
    public static final class C2646Hu extends Language {
        public static final C2646Hu INSTANCE = new C2646Hu();

        private C2646Hu() {
            super("hu", "hu-HU", "hu-HU-NoemiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Id */
    @Keep
    public static final class C2647Id extends Language {
        public static final C2647Id INSTANCE = new C2647Id();

        private C2647Id() {
            super("id", "id-ID", "id-ID-GadisNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$It */
    @Keep
    public static final class C2648It extends Language {
        public static final C2648It INSTANCE = new C2648It();

        private C2648It() {
            super("it", "it-IT", "it-IT-ElsaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ja */
    @Keep
    public static final class C2649Ja extends Language {
        public static final C2649Ja INSTANCE = new C2649Ja();

        private C2649Ja() {
            super("ja", "ja-JP", "ja-JP-NanamiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Jv */
    @Keep
    public static final class C2650Jv extends Language {
        public static final C2650Jv INSTANCE = new C2650Jv();

        private C2650Jv() {
            super("jv", "jv-ID", "jv-ID-SitiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ka */
    @Keep
    public static final class C2651Ka extends Language {
        public static final C2651Ka INSTANCE = new C2651Ka();

        private C2651Ka() {
            super("ka", "ka-GE", "ka-GE-EkaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ko */
    @Keep
    public static final class C2652Ko extends Language {
        public static final C2652Ko INSTANCE = new C2652Ko();

        private C2652Ko() {
            super("ko", "ko-KR", "ko-KR-SunHiNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Lo */
    @Keep
    public static final class C2653Lo extends Language {
        public static final C2653Lo INSTANCE = new C2653Lo();

        private C2653Lo() {
            super("lo", "lo-LA", "lo-LA-KeomanyNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Lt */
    @Keep
    public static final class C2654Lt extends Language {
        public static final C2654Lt INSTANCE = new C2654Lt();

        private C2654Lt() {
            super("lt", "lt-LT", "lt-LT-OnaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Lv */
    @Keep
    public static final class C2655Lv extends Language {
        public static final C2655Lv INSTANCE = new C2655Lv();

        private C2655Lv() {
            super("lv", "lv-LV", "lv-LV-EveritaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ms */
    @Keep
    public static final class C2656Ms extends Language {
        public static final C2656Ms INSTANCE = new C2656Ms();

        private C2656Ms() {
            super("ms", "ms-MY", "ms-MY-YasminNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$My */
    @Keep
    public static final class C2657My extends Language {
        public static final C2657My INSTANCE = new C2657My();

        private C2657My() {
            super("my", "my-MM", "my-MM-NilarNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Nl */
    @Keep
    public static final class C2658Nl extends Language {
        public static final C2658Nl INSTANCE = new C2658Nl();

        private C2658Nl() {
            super("nl", "nl-BE", "nl-BE-DenaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Pl */
    @Keep
    public static final class C2659Pl extends Language {
        public static final C2659Pl INSTANCE = new C2659Pl();

        private C2659Pl() {
            super(C11807bt.f67022aF, "pl-PL", "pl-PL-AgnieszkaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Pt */
    @Keep
    public static final class C2660Pt extends Language {
        public static final C2660Pt INSTANCE = new C2660Pt();

        private C2660Pt() {
            super("pt", "pt-BR", "pt-BR-FranciscaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ro */
    @Keep
    public static final class C2661Ro extends Language {
        public static final C2661Ro INSTANCE = new C2661Ro();

        private C2661Ro() {
            super("ro", "ro-RO", "ro-RO-AlinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Ru */
    @Keep
    public static final class C2662Ru extends Language {
        public static final C2662Ru INSTANCE = new C2662Ru();

        private C2662Ru() {
            super("ru", "ru-RU", "ru-RU-SvetlanaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Sk */
    @Keep
    public static final class C2663Sk extends Language {
        public static final C2663Sk INSTANCE = new C2663Sk();

        private C2663Sk() {
            super("sk", "sk-SK", "sk-SK-ViktoriaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Sl */
    @Keep
    public static final class C2664Sl extends Language {
        public static final C2664Sl INSTANCE = new C2664Sl();

        private C2664Sl() {
            super("sl", "sl-SI", "sl-SI-PetraNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Sv */
    @Keep
    public static final class C2665Sv extends Language {
        public static final C2665Sv INSTANCE = new C2665Sv();

        private C2665Sv() {
            super("sv", "sv-SE", "sv-SE-SofieNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Th */
    @Keep
    public static final class C2666Th extends Language {
        public static final C2666Th INSTANCE = new C2666Th();

        private C2666Th() {
            super("th", "th-TH", "th-TH-PremwadeeNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Tr */
    @Keep
    public static final class C2667Tr extends Language {
        public static final C2667Tr INSTANCE = new C2667Tr();

        private C2667Tr() {
            super("tr", "tr-TR", "tr-TR-EmelNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Uk */
    @Keep
    public static final class C2668Uk extends Language {
        public static final C2668Uk INSTANCE = new C2668Uk();

        private C2668Uk() {
            super("uk", "uk-UA", "uk-UA-PolinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Uz */
    @Keep
    public static final class C2669Uz extends Language {
        public static final C2669Uz INSTANCE = new C2669Uz();

        private C2669Uz() {
            super("uz", "uz-UZ", "uz-UZ-MadinaNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Vi */
    @Keep
    public static final class C2670Vi extends Language {
        public static final C2670Vi INSTANCE = new C2670Vi();

        private C2670Vi() {
            super("vi", "vi-VN", "vi-VN-HoaiMyNeural", null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.ctc.base.Language$Zh */
    @Keep
    public static final class C2671Zh extends Language {
        public static final C2671Zh INSTANCE = new C2671Zh();

        private C2671Zh() {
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
        private Companion() {
        }

        @Keep
        /* JADX INFO: renamed from: of */
        public final Language m11034of(String str) {
            str.getClass();
            C2629Ar c2629Ar = C2629Ar.INSTANCE;
            if (C15526s.m79938b(str, c2629Ar.getCode()) ? true : C15526s.m79938b(str, c2629Ar.getFullCode())) {
                return c2629Ar;
            }
            C2630Bg c2630Bg = C2630Bg.INSTANCE;
            if (C15526s.m79938b(str, c2630Bg.getCode()) ? true : C15526s.m79938b(str, c2630Bg.getFullCode())) {
                return c2630Bg;
            }
            C2631Bn c2631Bn = C2631Bn.INSTANCE;
            if (C15526s.m79938b(str, c2631Bn.getCode()) ? true : C15526s.m79938b(str, c2631Bn.getFullCode())) {
                return c2631Bn;
            }
            C2632Bs c2632Bs = C2632Bs.INSTANCE;
            if (C15526s.m79938b(str, c2632Bs.getCode()) ? true : C15526s.m79938b(str, c2632Bs.getFullCode())) {
                return c2632Bs;
            }
            C2633Da c2633Da = C2633Da.INSTANCE;
            if (C15526s.m79938b(str, c2633Da.getCode()) ? true : C15526s.m79938b(str, c2633Da.getFullCode())) {
                return c2633Da;
            }
            C2634De c2634De = C2634De.INSTANCE;
            if (C15526s.m79938b(str, c2634De.getCode()) ? true : C15526s.m79938b(str, c2634De.getFullCode())) {
                return c2634De;
            }
            C2635El c2635El = C2635El.INSTANCE;
            if (C15526s.m79938b(str, c2635El.getCode()) ? true : C15526s.m79938b(str, c2635El.getFullCode())) {
                return c2635El;
            }
            C2636En c2636En = C2636En.INSTANCE;
            if (C15526s.m79938b(str, c2636En.getCode()) ? true : C15526s.m79938b(str, c2636En.getFullCode())) {
                return c2636En;
            }
            C2637Es c2637Es = C2637Es.INSTANCE;
            if (C15526s.m79938b(str, c2637Es.getCode()) ? true : C15526s.m79938b(str, c2637Es.getFullCode())) {
                return c2637Es;
            }
            C2638Et c2638Et = C2638Et.INSTANCE;
            if (C15526s.m79938b(str, c2638Et.getCode()) ? true : C15526s.m79938b(str, c2638Et.getFullCode())) {
                return c2638Et;
            }
            C2639Fa c2639Fa = C2639Fa.INSTANCE;
            if (C15526s.m79938b(str, c2639Fa.getCode()) ? true : C15526s.m79938b(str, c2639Fa.getFullCode())) {
                return c2639Fa;
            }
            C2640Fi c2640Fi = C2640Fi.INSTANCE;
            if (C15526s.m79938b(str, c2640Fi.getCode()) ? true : C15526s.m79938b(str, c2640Fi.getFullCode())) {
                return c2640Fi;
            }
            Fil fil = Fil.INSTANCE;
            if (C15526s.m79938b(str, fil.getCode()) ? true : C15526s.m79938b(str, fil.getFullCode())) {
                return fil;
            }
            C2641Fr c2641Fr = C2641Fr.INSTANCE;
            if (C15526s.m79938b(str, c2641Fr.getCode()) ? true : C15526s.m79938b(str, c2641Fr.getFullCode())) {
                return c2641Fr;
            }
            C2652Ko c2652Ko = C2652Ko.INSTANCE;
            if (C15526s.m79938b(str, c2652Ko.getCode()) ? true : C15526s.m79938b(str, c2652Ko.getFullCode())) {
                return c2652Ko;
            }
            C2642Ga c2642Ga = C2642Ga.INSTANCE;
            if (C15526s.m79938b(str, c2642Ga.getCode()) ? true : C15526s.m79938b(str, c2642Ga.getFullCode())) {
                return c2642Ga;
            }
            C2643Gl c2643Gl = C2643Gl.INSTANCE;
            if (C15526s.m79938b(str, c2643Gl.getCode()) ? true : C15526s.m79938b(str, c2643Gl.getFullCode())) {
                return c2643Gl;
            }
            C2644Hi c2644Hi = C2644Hi.INSTANCE;
            if (C15526s.m79938b(str, c2644Hi.getCode()) ? true : C15526s.m79938b(str, c2644Hi.getFullCode())) {
                return c2644Hi;
            }
            C2645Hr c2645Hr = C2645Hr.INSTANCE;
            if (C15526s.m79938b(str, c2645Hr.getCode()) ? true : C15526s.m79938b(str, c2645Hr.getFullCode())) {
                return c2645Hr;
            }
            C2646Hu c2646Hu = C2646Hu.INSTANCE;
            if (C15526s.m79938b(str, c2646Hu.getCode()) ? true : C15526s.m79938b(str, c2646Hu.getFullCode())) {
                return c2646Hu;
            }
            C2647Id c2647Id = C2647Id.INSTANCE;
            if (C15526s.m79938b(str, c2647Id.getCode()) ? true : C15526s.m79938b(str, c2647Id.getFullCode())) {
                return c2647Id;
            }
            C2648It c2648It = C2648It.INSTANCE;
            if (C15526s.m79938b(str, c2648It.getCode()) ? true : C15526s.m79938b(str, c2648It.getFullCode())) {
                return c2648It;
            }
            C2649Ja c2649Ja = C2649Ja.INSTANCE;
            if (C15526s.m79938b(str, c2649Ja.getCode()) ? true : C15526s.m79938b(str, c2649Ja.getFullCode())) {
                return c2649Ja;
            }
            C2650Jv c2650Jv = C2650Jv.INSTANCE;
            if (C15526s.m79938b(str, c2650Jv.getCode()) ? true : C15526s.m79938b(str, c2650Jv.getFullCode())) {
                return c2650Jv;
            }
            C2651Ka c2651Ka = C2651Ka.INSTANCE;
            if (C15526s.m79938b(str, c2651Ka.getCode()) ? true : C15526s.m79938b(str, c2651Ka.getFullCode())) {
                return c2651Ka;
            }
            C2653Lo c2653Lo = C2653Lo.INSTANCE;
            if (C15526s.m79938b(str, c2653Lo.getCode()) ? true : C15526s.m79938b(str, c2653Lo.getFullCode())) {
                return c2653Lo;
            }
            C2654Lt c2654Lt = C2654Lt.INSTANCE;
            if (C15526s.m79938b(str, c2654Lt.getCode()) ? true : C15526s.m79938b(str, c2654Lt.getFullCode())) {
                return c2654Lt;
            }
            C2655Lv c2655Lv = C2655Lv.INSTANCE;
            if (C15526s.m79938b(str, c2655Lv.getCode()) ? true : C15526s.m79938b(str, c2655Lv.getFullCode())) {
                return c2655Lv;
            }
            C2656Ms c2656Ms = C2656Ms.INSTANCE;
            if (C15526s.m79938b(str, c2656Ms.getCode()) ? true : C15526s.m79938b(str, c2656Ms.getFullCode())) {
                return c2656Ms;
            }
            C2657My c2657My = C2657My.INSTANCE;
            if (C15526s.m79938b(str, c2657My.getCode()) ? true : C15526s.m79938b(str, c2657My.getFullCode())) {
                return c2657My;
            }
            C2658Nl c2658Nl = C2658Nl.INSTANCE;
            if (C15526s.m79938b(str, c2658Nl.getCode()) ? true : C15526s.m79938b(str, c2658Nl.getFullCode())) {
                return c2658Nl;
            }
            C2659Pl c2659Pl = C2659Pl.INSTANCE;
            if (C15526s.m79938b(str, c2659Pl.getCode()) ? true : C15526s.m79938b(str, c2659Pl.getFullCode())) {
                return c2659Pl;
            }
            C2660Pt c2660Pt = C2660Pt.INSTANCE;
            if (C15526s.m79938b(str, c2660Pt.getCode()) ? true : C15526s.m79938b(str, c2660Pt.getFullCode())) {
                return c2660Pt;
            }
            C2661Ro c2661Ro = C2661Ro.INSTANCE;
            if (C15526s.m79938b(str, c2661Ro.getCode()) ? true : C15526s.m79938b(str, c2661Ro.getFullCode())) {
                return c2661Ro;
            }
            C2662Ru c2662Ru = C2662Ru.INSTANCE;
            if (C15526s.m79938b(str, c2662Ru.getCode()) ? true : C15526s.m79938b(str, c2662Ru.getFullCode())) {
                return c2662Ru;
            }
            C2663Sk c2663Sk = C2663Sk.INSTANCE;
            if (C15526s.m79938b(str, c2663Sk.getCode()) ? true : C15526s.m79938b(str, c2663Sk.getFullCode())) {
                return c2663Sk;
            }
            C2664Sl c2664Sl = C2664Sl.INSTANCE;
            if (C15526s.m79938b(str, c2664Sl.getCode()) ? true : C15526s.m79938b(str, c2664Sl.getFullCode())) {
                return c2664Sl;
            }
            C2665Sv c2665Sv = C2665Sv.INSTANCE;
            if (C15526s.m79938b(str, c2665Sv.getCode()) ? true : C15526s.m79938b(str, c2665Sv.getFullCode())) {
                return c2665Sv;
            }
            C2666Th c2666Th = C2666Th.INSTANCE;
            if (C15526s.m79938b(str, c2666Th.getCode()) ? true : C15526s.m79938b(str, c2666Th.getFullCode())) {
                return c2666Th;
            }
            C2667Tr c2667Tr = C2667Tr.INSTANCE;
            if (C15526s.m79938b(str, c2667Tr.getCode()) ? true : C15526s.m79938b(str, c2667Tr.getFullCode())) {
                return c2667Tr;
            }
            C2668Uk c2668Uk = C2668Uk.INSTANCE;
            if (C15526s.m79938b(str, c2668Uk.getCode()) ? true : C15526s.m79938b(str, c2668Uk.getFullCode())) {
                return c2668Uk;
            }
            C2669Uz c2669Uz = C2669Uz.INSTANCE;
            if (C15526s.m79938b(str, c2669Uz.getCode()) ? true : C15526s.m79938b(str, c2669Uz.getFullCode())) {
                return c2669Uz;
            }
            C2670Vi c2670Vi = C2670Vi.INSTANCE;
            if (C15526s.m79938b(str, c2670Vi.getCode()) ? true : C15526s.m79938b(str, c2670Vi.getFullCode())) {
                return c2670Vi;
            }
            C2671Zh c2671Zh = C2671Zh.INSTANCE;
            if (C15526s.m79938b(str, c2671Zh.getCode()) ? true : C15526s.m79938b(str, c2671Zh.getFullCode())) {
                return c2671Zh;
            }
            return null;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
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
