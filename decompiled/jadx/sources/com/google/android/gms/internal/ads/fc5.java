package com.google.android.gms.internal.ads;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class fc5 {

    /* JADX INFO: renamed from: c */
    public static final fc5 f47461c;

    /* JADX INFO: renamed from: d */
    public static final fc5 f47462d;

    /* JADX INFO: renamed from: e */
    public static final fc5 f47463e;

    /* JADX INFO: renamed from: f */
    public static final fc5 f47464f;

    /* JADX INFO: renamed from: g */
    public static final fc5 f47465g;

    /* JADX INFO: renamed from: h */
    public static final fc5 f47466h;

    /* JADX INFO: renamed from: i */
    public static final fc5 f47467i;

    /* JADX INFO: renamed from: j */
    public static final fc5 f47468j;

    /* JADX INFO: renamed from: k */
    public static final fc5 f47469k;

    /* JADX INFO: renamed from: l */
    public static final fc5 f47470l;

    /* JADX INFO: renamed from: m */
    public static final fc5 f47471m;

    /* JADX INFO: renamed from: n */
    public static final fc5 f47472n;

    /* JADX INFO: renamed from: o */
    public static final fc5 f47473o;

    /* JADX INFO: renamed from: p */
    public static final fc5 f47474p;

    /* JADX INFO: renamed from: q */
    public static final fc5 f47475q;

    /* JADX INFO: renamed from: r */
    public static final fc5 f47476r;

    /* JADX INFO: renamed from: s */
    public static final fc5 f47477s;

    /* JADX INFO: renamed from: t */
    public static final fc5 f47478t;

    /* JADX INFO: renamed from: u */
    public static final /* synthetic */ fc5[] f47479u;

    /* JADX INFO: renamed from: a */
    public final gc5 f47480a;

    /* JADX INFO: renamed from: b */
    public final int f47481b;

    static {
        fc5 fc5Var = new fc5("DOUBLE", 0, gc5.DOUBLE, 1);
        f47461c = fc5Var;
        fc5 fc5Var2 = new fc5("FLOAT", 1, gc5.FLOAT, 5);
        f47462d = fc5Var2;
        gc5 gc5Var = gc5.LONG;
        fc5 fc5Var3 = new fc5("INT64", 2, gc5Var, 0);
        f47463e = fc5Var3;
        fc5 fc5Var4 = new fc5("UINT64", 3, gc5Var, 0);
        f47464f = fc5Var4;
        gc5 gc5Var2 = gc5.INT;
        fc5 fc5Var5 = new fc5("INT32", 4, gc5Var2, 0);
        f47465g = fc5Var5;
        fc5 fc5Var6 = new fc5("FIXED64", 5, gc5Var, 1);
        f47466h = fc5Var6;
        fc5 fc5Var7 = new fc5("FIXED32", 6, gc5Var2, 5);
        f47467i = fc5Var7;
        fc5 fc5Var8 = new fc5("BOOL", 7, gc5.BOOLEAN, 0);
        f47468j = fc5Var8;
        fc5 fc5Var9 = new fc5("STRING", 8, gc5.STRING, 2);
        f47469k = fc5Var9;
        gc5 gc5Var3 = gc5.MESSAGE;
        fc5 fc5Var10 = new fc5("GROUP", 9, gc5Var3, 3);
        f47470l = fc5Var10;
        fc5 fc5Var11 = new fc5("MESSAGE", 10, gc5Var3, 2);
        f47471m = fc5Var11;
        fc5 fc5Var12 = new fc5("BYTES", 11, gc5.BYTE_STRING, 2);
        f47472n = fc5Var12;
        fc5 fc5Var13 = new fc5("UINT32", 12, gc5Var2, 0);
        f47473o = fc5Var13;
        fc5 fc5Var14 = new fc5("ENUM", 13, gc5.ENUM, 0);
        f47474p = fc5Var14;
        fc5 fc5Var15 = new fc5("SFIXED32", 14, gc5Var2, 5);
        f47475q = fc5Var15;
        fc5 fc5Var16 = new fc5("SFIXED64", 15, gc5Var, 1);
        f47476r = fc5Var16;
        fc5 fc5Var17 = new fc5("SINT32", 16, gc5Var2, 0);
        f47477s = fc5Var17;
        fc5 fc5Var18 = new fc5("SINT64", 17, gc5Var, 0);
        f47478t = fc5Var18;
        f47479u = new fc5[]{fc5Var, fc5Var2, fc5Var3, fc5Var4, fc5Var5, fc5Var6, fc5Var7, fc5Var8, fc5Var9, fc5Var10, fc5Var11, fc5Var12, fc5Var13, fc5Var14, fc5Var15, fc5Var16, fc5Var17, fc5Var18};
    }

    public fc5(String str, int i10, gc5 gc5Var, int i11) {
        super(str, i10);
        this.f47480a = gc5Var;
        this.f47481b = i11;
    }

    public static fc5[] values() {
        return (fc5[]) f47479u.clone();
    }

    /* JADX INFO: renamed from: a */
    public final gc5 m49184a() {
        return this.f47480a;
    }

    /* JADX INFO: renamed from: b */
    public final int m49185b() {
        return this.f47481b;
    }
}
