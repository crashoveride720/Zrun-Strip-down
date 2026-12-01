package com.baidu.navisdk.p159ui.routeguide.tts;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.tts.b */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7038b {
    DEFAULT_VOLUME(9, null),
    VOLUME_12(12, "音量150%，按+键继续提高音量"),
    VOLUME_15(15, "音量200%，已提高到最大音量");


    /* JADX INFO: renamed from: a */
    private int f34306a;

    /* JADX INFO: renamed from: b */
    private String f34307b;

    /* JADX INFO: renamed from: c */
    private EnumC7038b f34308c;

    /* JADX INFO: renamed from: d */
    private EnumC7038b f34309d;

    static {
        EnumC7038b enumC7038b = DEFAULT_VOLUME;
        EnumC7038b enumC7038b2 = VOLUME_12;
        EnumC7038b enumC7038b3 = VOLUME_15;
        enumC7038b.m37537a(enumC7038b2, null);
        enumC7038b2.m37537a(enumC7038b3, enumC7038b);
        enumC7038b3.m37537a(null, enumC7038b);
    }

    EnumC7038b(int i10, String str) {
        this.f34306a = i10;
        this.f34307b = str;
    }

    /* JADX INFO: renamed from: a */
    public void m37537a(EnumC7038b enumC7038b, EnumC7038b enumC7038b2) {
        this.f34308c = enumC7038b;
        this.f34309d = enumC7038b2;
    }

    /* JADX INFO: renamed from: b */
    public String m37538b() {
        return this.f34307b;
    }

    /* JADX INFO: renamed from: c */
    public EnumC7038b m37539c() {
        return this.f34309d;
    }

    /* JADX INFO: renamed from: d */
    public EnumC7038b m37540d() {
        return this.f34308c;
    }

    /* JADX INFO: renamed from: a */
    public int m37536a() {
        return this.f34306a;
    }
}
