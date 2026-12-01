package com.baidu.navisdk.module.newguide.settings.model;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.model.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5152e {

    /* JADX INFO: renamed from: a */
    public int f24884a;

    /* JADX INFO: renamed from: b */
    public String f24885b;

    /* JADX INFO: renamed from: c */
    public boolean f24886c = true;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C5152e.class == obj.getClass() && this.f24884a == ((C5152e) obj).f24884a;
    }

    public int hashCode() {
        return this.f24884a;
    }

    public String toString() {
        return "SettingGroupTitleModel{type=" + this.f24884a + ", title='" + this.f24885b + "', isSupportDrag=" + this.f24886c + '}';
    }
}
