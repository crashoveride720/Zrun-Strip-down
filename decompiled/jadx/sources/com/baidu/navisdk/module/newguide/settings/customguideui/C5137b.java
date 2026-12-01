package com.baidu.navisdk.module.newguide.settings.customguideui;

import android.widget.CompoundButton;

/* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5137b {

    /* JADX INFO: renamed from: a */
    private int f24749a;

    /* JADX INFO: renamed from: b */
    private String f24750b;

    /* JADX INFO: renamed from: c */
    private boolean f24751c;

    /* JADX INFO: renamed from: d */
    private CompoundButton.OnCheckedChangeListener f24752d;

    /* JADX INFO: renamed from: e */
    private a f24753e;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.newguide.settings.customguideui.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo23907a(int i10, boolean z10);
    }

    public C5137b(int i10, String str, a aVar, boolean z10) {
        this.f24749a = i10;
        this.f24750b = str;
        this.f24751c = z10;
        this.f24753e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m23902a(boolean z10) {
        this.f24751c = z10;
    }

    /* JADX INFO: renamed from: b */
    public int m23904b() {
        return this.f24749a;
    }

    /* JADX INFO: renamed from: c */
    public String m23905c() {
        return this.f24750b;
    }

    /* JADX INFO: renamed from: d */
    public a m23906d() {
        return this.f24753e;
    }

    public String toString() {
        return "ImageRecyclerViewItem{imageId=" + this.f24749a + ", imageText='" + this.f24750b + "', isChecked=" + this.f24751c + ", checkedLogic=" + this.f24752d + '}';
    }

    /* JADX INFO: renamed from: a */
    public boolean m23903a() {
        return this.f24751c;
    }
}
