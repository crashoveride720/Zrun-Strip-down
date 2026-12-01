package com.jieli.component;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
class DefaultLogcat implements Logcat.AbsLogcat {
    @Override // com.jieli.component.Logcat.AbsLogcat
    /* JADX INFO: renamed from: d */
    public void mo61895d(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    /* JADX INFO: renamed from: e */
    public void mo61896e(String str, String str2) {
        Log.e(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    /* JADX INFO: renamed from: i */
    public void mo61897i(String str, String str2) {
        Log.i(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    /* JADX INFO: renamed from: v */
    public void mo61898v(String str, String str2) {
        Log.v(str, str2);
    }

    @Override // com.jieli.component.Logcat.AbsLogcat
    /* JADX INFO: renamed from: w */
    public void mo61899w(String str, String str2) {
        Log.w(str, str2);
    }
}
