package com.baidu.navisdk.adapter.impl.base;

import android.content.Context;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.lbsapi.auth.LBSAuthManagerListener;
import com.baidu.navcore.C4235a;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.AbstractC7079a;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.Hashtable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BNaviAuthManager {
    private static final int AUTH_STATUS_SUCC = 0;
    private static final String LBS_SERVICE_NAVI_SDK = "lbs_navsdk_mini";
    private static final String SDK_KEY_AK_PERMISSION = "SDK_KEY_PERMISSION";
    private static final String SDK_KEY_VERIFY_SUCCESS = "SDK_KEY_VERIFY_SUCCESS";
    private static final String TAG = "BNaviAuthManager";
    private static BNaviAuthManager sInstance;
    private AbstractC7079a authCdt;
    private LBSAuthManagerListener mAppAuthListener;
    private LBSAuthManager mAuthManager;
    private Context mContext;
    private LBSAuthManagerListener mTokenAuthListener;
    private boolean mIsAuthSuccess = false;
    private String mToken = "";
    private int mAkPermission = -1;
    private boolean mIsFirstAuth = true;
    private String mAk = "";
    private final LBSAuthManagerListener mAuthManagerListener = new LBSAuthManagerListener() { // from class: com.baidu.navisdk.adapter.impl.base.BNaviAuthManager.1
        @Override // com.baidu.lbsapi.auth.LBSAuthManagerListener
        public void onAuthResult(int i10, String str) {
            String authStatusDesc = BNaviAuthManager.this.getAuthStatusDesc(i10);
            LogUtil.out(BNaviAuthManager.TAG, "onAuthResult: status: " + i10 + ", desc" + authStatusDesc + ", msg: " + str);
            BNaviAuthManager.this.mIsAuthSuccess = i10 == 0;
            if (BNaviAuthManager.this.mIsAuthSuccess) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("token")) {
                        BNaviAuthManager.this.mToken = jSONObject.optString("token");
                    }
                    if (jSONObject.has("ak_permission")) {
                        BNaviAuthManager.this.mAkPermission = jSONObject.optInt("ak_permission");
                    }
                    if (BNaviAuthManager.this.mAkPermission != -1) {
                        BNSettingManager.putInt("ak_permission", BNaviAuthManager.this.mAkPermission);
                    } else {
                        BNaviAuthManager.this.mAkPermission = BNSettingManager.getInt("ak_permission", -1);
                    }
                    if (jSONObject.has("ak")) {
                        BNaviAuthManager.this.mAk = jSONObject.optString("ak");
                    }
                    C7411b.m39083r().m39086a("4.0.20.4", "1", String.valueOf(BNaviAuthManager.this.mAkPermission));
                } catch (Exception e10) {
                    BNaviAuthManager.this.mToken = "";
                    BNaviAuthManager.this.mAkPermission = -1;
                    if (LogUtil.LOGGABLE) {
                        e10.printStackTrace();
                    }
                }
            } else {
                C7411b.m39083r().m39086a("4.0.20.4", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, String.valueOf(i10));
            }
            BNaviAuthManager.this.saveAuthResult();
            int iFixStatusCode = BNaviAuthManager.this.fixStatusCode(i10);
            if (BNaviAuthManager.this.mAppAuthListener != null) {
                BNaviAuthManager.this.mAppAuthListener.onAuthResult(iFixStatusCode, str);
            }
            if (BNaviAuthManager.this.mTokenAuthListener != null) {
                boolean zM38228d = C7283p0.m38228d(BNaviAuthManager.this.mToken);
                BNaviAuthManager bNaviAuthManager = BNaviAuthManager.this;
                if (zM38228d) {
                    bNaviAuthManager.initCountDown();
                    return;
                }
                if (bNaviAuthManager.authCdt != null) {
                    BNaviAuthManager.this.authCdt.cancel();
                    BNaviAuthManager.this.authCdt = null;
                }
                BNaviAuthManager.this.mTokenAuthListener.onAuthResult(iFixStatusCode, str);
            }
        }
    };

    private BNaviAuthManager(Context context) {
        this.mContext = context;
        this.mAuthManager = LBSAuthManager.getInstance(context);
        initAuthResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authenticate() {
        if (this.mContext == null) {
            Context contextM20959a = C4665a.m20958c().m20959a();
            this.mContext = contextM20959a;
            this.mAuthManager = LBSAuthManager.getInstance(contextM20959a);
        }
        C7411b.m39083r().m39086a("4.0.20.4", "0", "");
        Hashtable hashtable = new Hashtable();
        hashtable.put("zero_auth", "1");
        int iAuthenticate = this.mAuthManager.authenticate(false, LBS_SERVICE_NAVI_SDK, hashtable, this.mAuthManagerListener);
        LogUtil.out(TAG, "authenticate: code " + iAuthenticate);
        if (iAuthenticate == 0 || iAuthenticate == 601) {
            this.mIsAuthSuccess = true;
        } else if (iAuthenticate != 602) {
            this.mIsAuthSuccess = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int fixStatusCode(int i10) {
        if (i10 != -11 && i10 != -10 && i10 != -1 && i10 != 1 && i10 != 601 && i10 != 602) {
            return i10;
        }
        this.mIsAuthSuccess = true;
        saveAuthResult();
        int iM38131a = C7269i0.m38129a(this.mContext).m38131a(SDK_KEY_AK_PERMISSION, -1);
        if (iM38131a != -1) {
            this.mAkPermission = iM38131a;
        } else {
            this.mAkPermission = 12;
        }
        synchronized (this) {
            try {
                if (this.mIsFirstAuth) {
                    this.mIsFirstAuth = false;
                    authenticate();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getAuthStatusDesc(int i10) {
        if (i10 == 0) {
            return "通过校验";
        }
        if (i10 == 2) {
            return "参数错误";
        }
        if (i10 == 5) {
            return "ak不存在";
        }
        if (i10 != 210) {
            if (i10 == 101) {
                return "该服务已经被开发者禁用";
            }
            if (i10 == 102) {
                return "mcode签名值不正确";
            }
            switch (i10) {
                case 231:
                    return "用户uid，ak不存在";
                case 232:
                    return "用户、ak被封禁";
                case 233:
                    break;
                default:
                    if (i10 < 202 || i10 > 205) {
                        return (i10 < 301 || i10 > 355) ? "未知状态码" : "配额不存在";
                    }
                    return "无请求权限";
            }
        }
        return "无请求权限";
    }

    public static BNaviAuthManager getInstance() {
        if (sInstance == null) {
            synchronized (BNaviAuthManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new BNaviAuthManager(C4235a.m18680d().m18682b());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return sInstance;
    }

    private void initAuthResult() {
        Context context = this.mContext;
        if (context != null) {
            this.mIsAuthSuccess = C7269i0.m38129a(context).m38137a(SDK_KEY_VERIFY_SUCCESS, false);
            LogUtil.out(TAG, "initAuthResult: isAuthSuccess " + this.mIsAuthSuccess);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCountDown() {
        AbstractC7079a abstractC7079a = this.authCdt;
        if (abstractC7079a != null) {
            abstractC7079a.cancel();
            this.authCdt = null;
        }
        AbstractC7079a abstractC7079a2 = new AbstractC7079a(60000L) { // from class: com.baidu.navisdk.adapter.impl.base.BNaviAuthManager.2
            @Override // com.baidu.navisdk.p159ui.util.AbstractC7079a
            public void onFinish() {
                BNaviAuthManager.this.authenticate();
            }
        };
        this.authCdt = abstractC7079a2;
        abstractC7079a2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveAuthResult() {
        Context context = this.mContext;
        if (context != null) {
            C7269i0.m38129a(context).m38144b(SDK_KEY_VERIFY_SUCCESS, this.mIsAuthSuccess);
            C7269i0.m38129a(this.mContext).m38141b(SDK_KEY_AK_PERMISSION, this.mAkPermission);
        }
    }

    public String getAk() {
        return this.mAk;
    }

    public String getToken() {
        return this.mToken;
    }

    public boolean hasDataInterventionPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 536870912) == 536870912;
    }

    public boolean hasDynamicDataPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 32768) == 32768;
    }

    public boolean hasEtcPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 4096) == 4096;
    }

    public boolean hasHdNaviPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & RouteGuideParams.EnlargeMapHideType.HIDE_FRONT) == 262144;
    }

    public boolean hasMapTrafficLightPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 1048576) == 1048576;
    }

    public boolean hasMotorPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 8) == 8;
    }

    public boolean hasNewEnergyPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 16384) == 16384;
    }

    public boolean hasRiskTruckPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 8192) == 8192;
    }

    public boolean hasTruckPermission() {
        int i10 = this.mAkPermission;
        return i10 > 0 && (i10 & 4) == 4;
    }

    public boolean isAuthSuccess() {
        if (LogUtil.LOGGABLE) {
            LogUtil.out(TAG, "isAuthSuccess = " + this.mIsAuthSuccess);
        }
        return this.mIsAuthSuccess;
    }

    public void refreshToken(LBSAuthManagerListener lBSAuthManagerListener) {
        this.mTokenAuthListener = lBSAuthManagerListener;
        authenticate();
    }

    public void setAuthManagerListener(LBSAuthManagerListener lBSAuthManagerListener) {
        this.mAppAuthListener = lBSAuthManagerListener;
    }

    public void authenticate(LBSAuthManagerListener lBSAuthManagerListener) {
        this.mAppAuthListener = lBSAuthManagerListener;
        authenticate();
    }
}
