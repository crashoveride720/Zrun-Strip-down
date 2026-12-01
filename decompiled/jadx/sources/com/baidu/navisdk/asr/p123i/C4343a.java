package com.baidu.navisdk.asr.p123i;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.i.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4343a {

    /* JADX INFO: renamed from: a */
    public String f21315a;

    /* JADX INFO: renamed from: b */
    public boolean f21316b;

    /* JADX INFO: renamed from: c */
    public AbstractC4349g f21317c;

    /* JADX INFO: renamed from: d */
    public final EnumC4344b f21318d;

    public C4343a(String str, AbstractC4349g abstractC4349g) {
        this.f21315a = str;
        this.f21317c = abstractC4349g;
        if (abstractC4349g instanceof AbstractC4346d) {
            this.f21318d = EnumC4344b.CONFIRM;
        } else if (abstractC4349g instanceof AbstractC4350h) {
            this.f21318d = EnumC4344b.SELECT;
        } else {
            this.f21318d = EnumC4344b.NORAML;
        }
        this.f21316b = true;
    }

    public String toString() {
        return "BNAsrQueryModel{speak='" + this.f21315a + "', isRespond=" + this.f21316b + ", callBack=" + this.f21317c + '}';
    }

    public C4343a(String str, AbstractC4349g abstractC4349g, boolean z10) {
        this(str, abstractC4349g);
        this.f21316b = z10;
    }
}
