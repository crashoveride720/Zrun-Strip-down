package com.google.android.gms.internal.consent_sdk;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.gg */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC9875gg {

    /* JADX INFO: renamed from: b */
    public static final EnumC9875gg f61801b;

    /* JADX INFO: renamed from: c */
    public static final EnumC9875gg f61802c;

    /* JADX INFO: renamed from: d */
    public static final EnumC9875gg f61803d;

    /* JADX INFO: renamed from: e */
    public static final EnumC9875gg f61804e;

    /* JADX INFO: renamed from: f */
    public static final EnumC9875gg f61805f;

    /* JADX INFO: renamed from: g */
    public static final EnumC9875gg f61806g;

    /* JADX INFO: renamed from: h */
    public static final EnumC9875gg f61807h;

    /* JADX INFO: renamed from: i */
    public static final EnumC9875gg f61808i;

    /* JADX INFO: renamed from: j */
    public static final EnumC9875gg f61809j;

    /* JADX INFO: renamed from: k */
    public static final EnumC9875gg f61810k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ EnumC9875gg[] f61811l;

    /* JADX INFO: renamed from: a */
    public final Class f61812a;

    static {
        EnumC9875gg enumC9875gg = new EnumC9875gg("VOID", 0, Void.class, Void.class, null);
        f61801b = enumC9875gg;
        Class cls = Integer.TYPE;
        EnumC9875gg enumC9875gg2 = new EnumC9875gg("INT", 1, cls, Integer.class, 0);
        f61802c = enumC9875gg2;
        EnumC9875gg enumC9875gg3 = new EnumC9875gg("LONG", 2, Long.TYPE, Long.class, 0L);
        f61803d = enumC9875gg3;
        EnumC9875gg enumC9875gg4 = new EnumC9875gg("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        f61804e = enumC9875gg4;
        EnumC9875gg enumC9875gg5 = new EnumC9875gg("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f61805f = enumC9875gg5;
        EnumC9875gg enumC9875gg6 = new EnumC9875gg("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f61806g = enumC9875gg6;
        EnumC9875gg enumC9875gg7 = new EnumC9875gg("STRING", 6, String.class, String.class, "");
        f61807h = enumC9875gg7;
        EnumC9875gg enumC9875gg8 = new EnumC9875gg("BYTE_STRING", 7, AbstractC10192we.class, AbstractC10192we.class, AbstractC10192we.f62167b);
        f61808i = enumC9875gg8;
        EnumC9875gg enumC9875gg9 = new EnumC9875gg("ENUM", 8, cls, Integer.class, null);
        f61809j = enumC9875gg9;
        EnumC9875gg enumC9875gg10 = new EnumC9875gg("MESSAGE", 9, Object.class, Object.class, null);
        f61810k = enumC9875gg10;
        f61811l = new EnumC9875gg[]{enumC9875gg, enumC9875gg2, enumC9875gg3, enumC9875gg4, enumC9875gg5, enumC9875gg6, enumC9875gg7, enumC9875gg8, enumC9875gg9, enumC9875gg10};
    }

    public EnumC9875gg(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f61812a = cls2;
    }

    public static EnumC9875gg[] values() {
        return (EnumC9875gg[]) f61811l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m59098a() {
        return this.f61812a;
    }
}
