package com.baidu.platform.comapi.wnplatform.p223p;

import android.content.SharedPreferences;
import com.baidu.platform.comapi.walknavi.AbstractC7698a;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7866a;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.p.n */
/* JADX INFO: loaded from: classes3.dex */
public class C7863n extends AbstractC7698a {

    /* JADX INFO: renamed from: b */
    private SharedPreferences.Editor f38283b = null;

    /* JADX INFO: renamed from: a */
    private SharedPreferences f38282a = C7866a.m42391a().getSharedPreferences("walknavi_preference", 0);

    /* JADX INFO: renamed from: a */
    public String m42360a(String str, String str2) {
        return this.f38282a.getString(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m42363b(String str, boolean z10) {
        SharedPreferences.Editor editorEdit = this.f38282a.edit();
        this.f38283b = editorEdit;
        editorEdit.putBoolean(str, z10);
        return this.f38283b.commit();
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public boolean ready() {
        return true;
    }

    @Override // com.baidu.platform.comapi.walknavi.AbstractC7698a
    public void release() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m42361a(String str, boolean z10) {
        return this.f38282a.getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m42362b(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.f38282a.edit();
        this.f38283b = editorEdit;
        editorEdit.putString(str, str2);
        return this.f38283b.commit();
    }
}
