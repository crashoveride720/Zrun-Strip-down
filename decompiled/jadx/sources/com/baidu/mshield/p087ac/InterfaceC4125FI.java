package com.baidu.mshield.p087ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mshield.ac.FI */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4125FI {
    /* JADX INFO: renamed from: ad */
    byte[] mo17926ad(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: ae */
    byte[] mo17927ae(byte[] bArr, byte[] bArr2);

    boolean chh(Context context, String str);

    /* JADX INFO: renamed from: cm */
    void mo17928cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr);

    Pair<Integer, Object> cmsi(int i10, String str, Class<?>[] clsArr, Object... objArr);

    SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str);

    SharedPreferences getPlatformPrivateSharedPreferences(Context context);

    SharedPreferences getPlatformSharedSharedPreferences(Context context);

    Map<Integer, String> gpd();

    /* JADX INFO: renamed from: gs */
    String mo17929gs(String str);

    String gta(Context context);

    String gzd(Context context);

    /* JADX INFO: renamed from: p */
    String mo17930p(String str);

    /* JADX INFO: renamed from: r */
    void mo17931r(String str, IntentFilter intentFilter, String str2, String str3);

    /* JADX INFO: renamed from: rd */
    byte[] mo17932rd(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: re */
    byte[] mo17933re(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: rf */
    void mo17934rf(Context context);

    /* JADX INFO: renamed from: s */
    void mo17935s(int i10, boolean z10);

    /* JADX INFO: renamed from: sp */
    void mo17936sp(String str, boolean z10);

    /* JADX INFO: renamed from: u */
    void mo17937u(String str);

    /* JADX INFO: renamed from: ur */
    void mo17938ur(String str, IntentFilter intentFilter, String str2, String str3);
}
