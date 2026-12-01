package com.google.android.gms.internal.ads;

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
/* JADX INFO: loaded from: classes4.dex */
public final class ea5 {

    /* JADX INFO: renamed from: b */
    public static final ea5 f46849b;

    /* JADX INFO: renamed from: c */
    public static final ea5 f46850c;

    /* JADX INFO: renamed from: d */
    public static final ea5 f46851d;

    /* JADX INFO: renamed from: e */
    public static final ea5 f46852e;

    /* JADX INFO: renamed from: f */
    public static final ea5 f46853f;

    /* JADX INFO: renamed from: g */
    public static final ea5 f46854g;

    /* JADX INFO: renamed from: h */
    public static final ea5 f46855h;

    /* JADX INFO: renamed from: i */
    public static final ea5 f46856i;

    /* JADX INFO: renamed from: j */
    public static final ea5 f46857j;

    /* JADX INFO: renamed from: k */
    public static final ea5 f46858k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ ea5[] f46859l;

    /* JADX INFO: renamed from: a */
    public final Class f46860a;

    static {
        ea5 ea5Var = new ea5("VOID", 0, Void.class, Void.class, null);
        f46849b = ea5Var;
        Class cls = Integer.TYPE;
        ea5 ea5Var2 = new ea5("INT", 1, cls, Integer.class, 0);
        f46850c = ea5Var2;
        ea5 ea5Var3 = new ea5("LONG", 2, Long.TYPE, Long.class, 0L);
        f46851d = ea5Var3;
        ea5 ea5Var4 = new ea5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(LlmConfig.TEMPERATURE_MIN));
        f46852e = ea5Var4;
        ea5 ea5Var5 = new ea5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f46853f = ea5Var5;
        ea5 ea5Var6 = new ea5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f46854g = ea5Var6;
        ea5 ea5Var7 = new ea5("STRING", 6, String.class, String.class, "");
        f46855h = ea5Var7;
        ea5 ea5Var8 = new ea5("BYTE_STRING", 7, c85.class, c85.class, c85.f45180b);
        f46856i = ea5Var8;
        ea5 ea5Var9 = new ea5("ENUM", 8, cls, Integer.class, null);
        f46857j = ea5Var9;
        ea5 ea5Var10 = new ea5("MESSAGE", 9, Object.class, Object.class, null);
        f46858k = ea5Var10;
        f46859l = new ea5[]{ea5Var, ea5Var2, ea5Var3, ea5Var4, ea5Var5, ea5Var6, ea5Var7, ea5Var8, ea5Var9, ea5Var10};
    }

    public ea5(String str, int i10, Class cls, Class cls2, Object obj) {
        super(str, i10);
        this.f46860a = cls2;
    }

    public static ea5[] values() {
        return (ea5[]) f46859l.clone();
    }

    /* JADX INFO: renamed from: a */
    public final Class m48643a() {
        return this.f46860a;
    }
}
