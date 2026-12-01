package com.baidu.tts;

import com.baidu.tts.client.SpeechSynthesizer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.baidu.tts.l2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC8058l2 {

    /* JADX INFO: renamed from: b */
    public static final EnumC8058l2 f38994b;

    /* JADX INFO: renamed from: c */
    public static final EnumC8058l2 f38995c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ EnumC8058l2[] f38996d;

    /* JADX INFO: renamed from: a */
    public final String f38997a;

    /* JADX INFO: renamed from: com.baidu.tts.l2$a */
    public static enum a extends EnumC8058l2 {
        public a(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }

        @Override // com.baidu.tts.EnumC8058l2
        /* JADX INFO: renamed from: a */
        public EnumC8064m2[] mo42987a() {
            return new EnumC8064m2[]{EnumC8064m2.OPUS_16K, EnumC8064m2.OPUS_32K, EnumC8064m2.OPUS_64K, EnumC8064m2.OPUS_128K};
        }
    }

    static {
        a aVar = new a("OPUS", 0, SpeechSynthesizer.REQUEST_HTTP_DNS_ON);
        f38994b = aVar;
        EnumC8058l2 enumC8058l2 = new EnumC8058l2("PCM", 1, "4") { // from class: com.baidu.tts.l2.b
            {
                a aVar2 = null;
            }

            @Override // com.baidu.tts.EnumC8058l2
            /* JADX INFO: renamed from: a */
            public EnumC8064m2[] mo42987a() {
                return new EnumC8064m2[]{EnumC8064m2.PCM};
            }
        };
        f38995c = enumC8058l2;
        f38996d = new EnumC8058l2[]{aVar, enumC8058l2};
    }

    public EnumC8058l2(String str, int i10, String str2) {
        super(str, i10);
        this.f38997a = str2;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC8058l2 m42986a(String str) {
        EnumC8058l2[] enumC8058l2ArrValues = values();
        for (int i10 = 0; i10 < 2; i10++) {
            EnumC8058l2 enumC8058l2 = enumC8058l2ArrValues[i10];
            if (enumC8058l2.f38997a.equals(str)) {
                return enumC8058l2;
            }
        }
        return null;
    }

    public static EnumC8058l2 valueOf(String str) {
        return (EnumC8058l2) Enum.valueOf(EnumC8058l2.class, str);
    }

    public static EnumC8058l2[] values() {
        return (EnumC8058l2[]) f38996d.clone();
    }

    /* JADX INFO: renamed from: a */
    public abstract EnumC8064m2[] mo42987a();

    public /* synthetic */ EnumC8058l2(String str, int i10, String str2, a aVar) {
        this(str, i10, str2);
    }
}
