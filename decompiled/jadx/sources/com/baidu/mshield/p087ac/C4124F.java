package com.baidu.mshield.p087ac;

import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.util.Pair;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4164c;
import com.baidu.mshield.utility.C4165d;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mshield.ac.F */
/* JADX INFO: loaded from: classes2.dex */
public class C4124F implements InterfaceC4125FI {
    private static C4124F instance;

    private C4124F() {
    }

    public static synchronized C4124F getInstance() {
        try {
            if (instance == null) {
                instance = new C4124F();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return instance;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: ad */
    public byte[] mo17926ad(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM18002a = C4142a.m18002a(bArr, bArr2);
                    return (bArrM18002a == null || bArrM18002a.length <= 0) ? new byte[0] : bArrM18002a;
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: ae */
    public byte[] mo17927ae(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM18003b = C4142a.m18003b(bArr, bArr2);
                    return (bArrM18003b == null || bArrM18003b.length <= 0) ? new byte[0] : bArrM18003b;
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public boolean chh(Context context, String str) {
        return false;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: cm */
    public void mo17928cm(String str, String str2, String str3, Callback callback, Class<?>[] clsArr, Object... objArr) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public Pair<Integer, Object> cmsi(int i10, String str, Class<?>[] clsArr, Object... objArr) {
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public SharedPreferences getCustomMutiProcessSharedPreferences(Context context, String str) {
        if (context == null) {
            return null;
        }
        return C4159a.m18089a(context).m18116c(str);
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public SharedPreferences getPlatformPrivateSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C4159a.m18089a(context).m18165w();
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public SharedPreferences getPlatformSharedSharedPreferences(Context context) {
        if (context == null) {
            return null;
        }
        return C4159a.m18089a(context).m18166x();
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public Map<Integer, String> gpd() {
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: gs */
    public String mo17929gs(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public String gta(Context context) {
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    public String gzd(Context context) {
        return C4164c.m18212b(context);
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: p */
    public String mo17930p(String str) {
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: r */
    public void mo17931r(String str, IntentFilter intentFilter, String str2, String str3) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: rd */
    public byte[] mo17932rd(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM18227a = C4165d.m18227a(bArr, bArr2);
                    return (bArrM18227a == null || bArrM18227a.length <= 0) ? new byte[0] : bArrM18227a;
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: re */
    public byte[] mo17933re(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0) {
                    byte[] bArrM18228b = C4165d.m18228b(bArr, bArr2);
                    return (bArrM18228b == null || bArrM18228b.length <= 0) ? new byte[0] : bArrM18228b;
                }
            } catch (Throwable th2) {
                C4162a.m18186a(th2);
            }
        }
        return null;
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: rf */
    public void mo17934rf(Context context) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: s */
    public void mo17935s(int i10, boolean z10) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: sp */
    public void mo17936sp(String str, boolean z10) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: u */
    public void mo17937u(String str) {
    }

    @Override // com.baidu.mshield.p087ac.InterfaceC4125FI
    /* JADX INFO: renamed from: ur */
    public void mo17938ur(String str, IntentFilter intentFilter, String str2, String str3) {
    }
}
