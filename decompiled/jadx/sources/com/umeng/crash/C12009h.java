package com.umeng.crash;

import android.util.Log;

/* JADX INFO: renamed from: com.umeng.crash.h */
/* JADX INFO: loaded from: classes5.dex */
final class C12009h implements InterfaceC12008g {

    /* JADX INFO: renamed from: a */
    static boolean f68620a;

    @Override // com.umeng.crash.InterfaceC12008g
    /* JADX INFO: renamed from: a */
    public final void mo65951a(String str, String str2) {
        if (f68620a) {
            Log.d(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC12008g
    /* JADX INFO: renamed from: b */
    public final void mo65953b(String str, String str2) {
        if (f68620a) {
            Log.i(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC12008g
    /* JADX INFO: renamed from: c */
    public final void mo65954c(String str, String str2) {
        if (f68620a) {
            Log.w(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC12008g
    /* JADX INFO: renamed from: d */
    public final void mo65955d(String str, String str2) {
        if (f68620a) {
            Log.e(str, str2);
        }
    }

    @Override // com.umeng.crash.InterfaceC12008g
    /* JADX INFO: renamed from: a */
    public final void mo65952a(String str, String str2, Throwable th2) {
        if (f68620a) {
            Log.e(str, str2, th2);
        }
    }
}
