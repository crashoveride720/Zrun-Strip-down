package com.baidu.tts;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.baidu.tts.z2 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnumC8143z2 {

    /* JADX INFO: renamed from: b */
    public static final EnumC8143z2 f39495b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ EnumC8143z2[] f39496c;

    /* JADX INFO: renamed from: a */
    public final String f39497a;

    /* JADX INFO: renamed from: com.baidu.tts.z2$a */
    public static enum a extends EnumC8143z2 {
        public a(String str, int i10, String str2) {
            super(str, i10, str2, null);
        }
    }

    static {
        a aVar = new a("TTS_SERVER_WSS", 0, "wss://tts.baidu.com/ws/sdktts");
        f39495b = aVar;
        f39496c = new EnumC8143z2[]{aVar};
    }

    public EnumC8143z2(String str, int i10, String str2) {
        super(str, i10);
        this.f39497a = str2;
    }

    public static EnumC8143z2 valueOf(String str) {
        return (EnumC8143z2) Enum.valueOf(EnumC8143z2.class, str);
    }

    public static EnumC8143z2[] values() {
        return (EnumC8143z2[]) f39496c.clone();
    }

    /* JADX INFO: renamed from: a */
    public String m43066a() {
        return this.f39497a;
    }

    public /* synthetic */ EnumC8143z2(String str, int i10, String str2, a aVar) {
        this(str, i10, str2);
    }
}
