package com.baidu.navisdk.adapter.impl.base;

import android.content.Context;
import com.baidu.mapauto.auth.ILicenseAuthListener;
import com.baidu.mapauto.auth.LicenseAuth;
import com.baidu.navcore.C4235a;
import com.baidu.navisdk.adapter.IBNLicenseListener;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.util.common.LogUtil;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LicenseAuthManager {
    private static final String FUNCTION_NAME = "multi_screen_navi";
    private static final String SERVICE_NAME = "lbs_universal_sdk";
    private static final String TAG = "LicenseAuthManager";
    private static LicenseAuthManager sInstance;
    private IBNLicenseListener mBNLicenseListener;
    private Context mContext;
    private LicenseAuth mLicenseAuth = new LicenseAuth();
    private ILicenseAuthListener mLicenseAuthListener = new ILicenseAuthListener() { // from class: com.baidu.navisdk.adapter.impl.base.LicenseAuthManager.1
        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public void onError(int i10, String str) {
            LogUtil.m37974e(LicenseAuthManager.TAG, "onError = " + i10 + InternalFrame.f41882ID + str);
            if (LicenseAuthManager.this.mBNLicenseListener != null) {
                BNSettingManager.setMiniMapLicense(false);
                LicenseAuthManager.this.mBNLicenseListener.onError(i10, str);
            }
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public void onSuccess(Map<String, Integer> map) {
            if (map == null) {
                if (LicenseAuthManager.this.mBNLicenseListener != null) {
                    LicenseAuthManager.this.mBNLicenseListener.onSuccess(false);
                    BNSettingManager.setMiniMapLicense(false);
                    return;
                }
                return;
            }
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String key = entry.getKey();
                Integer value = entry.getValue();
                LogUtil.m37974e(LicenseAuthManager.TAG, "onSuccess = " + key + " = " + value);
            }
            if (LicenseAuthManager.this.mBNLicenseListener != null) {
                Integer num = map.get(LicenseAuthManager.FUNCTION_NAME);
                if (num == null) {
                    LicenseAuthManager.this.mBNLicenseListener.onSuccess(false);
                    BNSettingManager.setMiniMapLicense(false);
                } else {
                    boolean z10 = num.intValue() == 0;
                    LicenseAuthManager.this.mBNLicenseListener.onSuccess(z10);
                    BNSettingManager.setMiniMapLicense(z10);
                }
            }
        }
    };

    private LicenseAuthManager(Context context) {
        this.mContext = context;
    }

    public static LicenseAuthManager getInstance() {
        if (sInstance == null) {
            synchronized (LicenseAuthManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new LicenseAuthManager(C4235a.m18680d().m18682b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    public void authenticate(String str, String str2, IBNLicenseListener iBNLicenseListener) {
        this.mBNLicenseListener = iBNLicenseListener;
        this.mLicenseAuth.loadAuth(this.mContext, str, "", str2, SERVICE_NAME, FUNCTION_NAME, 1, new HashMap(), this.mLicenseAuthListener);
    }
}
