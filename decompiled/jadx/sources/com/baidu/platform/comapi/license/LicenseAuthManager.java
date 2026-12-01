package com.baidu.platform.comapi.license;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mapapi.CommonInfo;
import com.baidu.mapauto.auth.AuthCore;
import com.baidu.mapauto.auth.ILicenseAuthListener;
import com.baidu.mapauto.auth.LicenseAuth;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import com.baidu.mapauto.auth.constant.ErrorCode;
import com.baidu.mapsdkplatform.comapi.Initializer;
import com.baidu.mapsdkplatform.comapi.util.C4119f;
import com.baidu.mapsdkplatform.comapi.util.PermissionCheck;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class LicenseAuthManager implements ILicenseAuthManager {

    /* JADX INFO: renamed from: a */
    private static final Map<C7605b, Map<String, Integer>> f36699a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Set<C7607d<ILicenseAuthManagerListener>> f36700b = new HashSet();

    /* JADX INFO: renamed from: c */
    private static final Map<Integer, Integer> f36701c;

    /* JADX INFO: renamed from: d */
    private final String f36702d;

    /* JADX INFO: renamed from: e */
    private final String f36703e;

    /* JADX INFO: renamed from: f */
    private final String f36704f;

    /* JADX INFO: renamed from: g */
    private final String f36705g;

    /* JADX INFO: renamed from: h */
    private final String f36706h;

    /* JADX INFO: renamed from: i */
    private final String f36707i;

    /* JADX INFO: renamed from: j */
    private final String f36708j;

    /* JADX INFO: renamed from: k */
    private final String f36709k;

    /* JADX INFO: renamed from: l */
    private final String f36710l;

    /* JADX INFO: renamed from: m */
    private final int f36711m;

    /* JADX INFO: renamed from: n */
    private final List<IExtraLicenseAuth> f36712n;

    /* JADX INFO: renamed from: o */
    private ILicenseAuthListener f36713o;

    public static class Builder {
        private String mAk;
        private String mAppVersion;
        private String mChannel;
        private String mCuid;
        private String mDeviceId;
        private List<IExtraLicenseAuth> mExtraLicenseAuths;
        private String mFunctionName;
        private String mModel;
        private String mOsVersion;
        private String mServiceName;
        private int mType;

        /* JADX INFO: renamed from: ak */
        public Builder m40666ak(String str) {
            this.mAk = str;
            return this;
        }

        public Builder appVersion(String str) {
            this.mAppVersion = str;
            return this;
        }

        public ILicenseAuthManager build() {
            return new LicenseAuthManager(this.mAk, this.mChannel, this.mDeviceId, this.mCuid, this.mAppVersion, this.mOsVersion, this.mModel, this.mServiceName, this.mFunctionName, this.mType, this.mExtraLicenseAuths);
        }

        public Builder channel(String str) {
            this.mChannel = str;
            return this;
        }

        public Builder cuid(String str) {
            this.mCuid = str;
            return this;
        }

        public Builder deviceId(String str) {
            this.mDeviceId = str;
            return this;
        }

        public Builder extraAuth(List<IExtraLicenseAuth> list) {
            this.mExtraLicenseAuths = list;
            return this;
        }

        public Builder functionName(String str) {
            this.mFunctionName = str;
            return this;
        }

        public Builder model(String str) {
            this.mModel = str;
            return this;
        }

        public Builder osVersion(String str) {
            this.mOsVersion = str;
            return this;
        }

        public Builder serviceName(String str) {
            this.mServiceName = str;
            return this;
        }

        public Builder type(int i10) {
            this.mType = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.license.LicenseAuthManager$b */
    public static class C7605b {

        /* JADX INFO: renamed from: a */
        private final int f36714a;

        /* JADX INFO: renamed from: b */
        private final String f36715b;

        /* JADX INFO: renamed from: c */
        private final String f36716c;

        public C7605b(String str, String str2, int i10) {
            this.f36715b = str;
            this.f36716c = str2;
            this.f36714a = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C7605b)) {
                return false;
            }
            String str = "" + this.f36715b + "" + this.f36716c + "" + this.f36714a;
            StringBuilder sb2 = new StringBuilder("");
            C7605b c7605b = (C7605b) obj;
            sb2.append(c7605b.f36715b);
            sb2.append("");
            sb2.append(c7605b.f36716c);
            sb2.append("");
            sb2.append(c7605b.f36714a);
            return str.equals(sb2.toString());
        }

        public int hashCode() {
            if (TextUtils.isEmpty(this.f36715b) && TextUtils.isEmpty(this.f36716c)) {
                return super.hashCode();
            }
            int iHashCode = this.f36714a;
            if (!TextUtils.isEmpty(this.f36715b)) {
                iHashCode = (iHashCode * 31) + this.f36715b.hashCode();
            }
            return !TextUtils.isEmpty(this.f36716c) ? (iHashCode * 31) + this.f36716c.hashCode() : iHashCode;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.license.LicenseAuthManager$c */
    public class C7606c implements ILicenseAuthListener {

        /* JADX INFO: renamed from: a */
        private final ILicenseAuthManagerListener f36717a;

        public C7606c(ILicenseAuthManagerListener iLicenseAuthManagerListener) {
            this.f36717a = iLicenseAuthManagerListener;
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public void onError(int i10, String str) {
            String str2;
            int iM40655a = LicenseAuthManager.this.m40655a(i10);
            LicenseAuthManager.f36699a.remove(new C7605b(LicenseAuthManager.this.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m));
            ILicenseAuthManagerListener iLicenseAuthManagerListener = this.f36717a;
            if (iLicenseAuthManagerListener != null) {
                str2 = str;
                iLicenseAuthManagerListener.onError(LicenseAuthManager.this.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m, iM40655a, str2);
            } else {
                str2 = str;
            }
            LicenseAuthManager licenseAuthManager = LicenseAuthManager.this;
            licenseAuthManager.m40661a(licenseAuthManager.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m, iM40655a, str2);
        }

        @Override // com.baidu.mapauto.auth.ILicenseAuthListener
        public void onSuccess(Map<String, Integer> map) {
            LicenseAuthManager.f36699a.put(new C7605b(LicenseAuthManager.this.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m), map);
            ILicenseAuthManagerListener iLicenseAuthManagerListener = this.f36717a;
            if (iLicenseAuthManagerListener != null) {
                iLicenseAuthManagerListener.onSuccess(LicenseAuthManager.this.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m, map);
            }
            LicenseAuthManager licenseAuthManager = LicenseAuthManager.this;
            licenseAuthManager.m40662a(licenseAuthManager.f36709k, LicenseAuthManager.this.f36710l, LicenseAuthManager.this.f36711m, map);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.license.LicenseAuthManager$d */
    public static class C7607d<T> extends WeakReference<T> {
        public C7607d(T t10) {
            super(t10);
        }

        public boolean equals(Object obj) {
            T t10 = get();
            return t10 != null ? t10.equals(obj) : super.equals(obj);
        }

        public int hashCode() {
            T t10 = get();
            return t10 != null ? t10.hashCode() : super.hashCode();
        }
    }

    static {
        HashMap map = new HashMap();
        f36701c = map;
        map.put(0, 0);
        map.put(-1001, 1);
        map.put(-1002, 2);
        map.put(-1003, 100);
        map.put(-1004, 101);
        map.put(Integer.valueOf(ErrorCode.CODE_SERVER_ERROR), 102);
        map.put(Integer.valueOf(ErrorCode.CODE_CHECK_SIGN_ERROR), 202);
        map.put(-1000, 1000);
    }

    private LicenseAuthManager(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, List<IExtraLicenseAuth> list) {
        this.f36702d = TextUtils.isEmpty(str) ? PermissionCheck.getApiKey() : str;
        CommonInfo commonInfo = Initializer.getCommonInfo();
        if (TextUtils.isEmpty(str2)) {
            this.f36703e = commonInfo == null ? "" : commonInfo.getChannel();
        } else {
            this.f36703e = str2;
        }
        if (TextUtils.isEmpty(str3)) {
            this.f36704f = commonInfo != null ? commonInfo.getShareDeviceId() : "";
        } else {
            this.f36704f = str3;
        }
        this.f36705g = TextUtils.isEmpty(str4) ? C4119f.m17887c() : str4;
        this.f36706h = TextUtils.isEmpty(str5) ? C4119f.m17901n() : str5;
        this.f36707i = TextUtils.isEmpty(str6) ? C4119f.m17897j() : str6;
        this.f36708j = TextUtils.isEmpty(str7) ? C4119f.m17898k() : str7;
        this.f36709k = str8;
        this.f36710l = str9;
        this.f36711m = i10;
        this.f36712n = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40661a(String str, String str2, int i10, int i11, String str3) {
        Iterator<C7607d<ILicenseAuthManagerListener>> it = f36700b.iterator();
        while (it.hasNext()) {
            ILicenseAuthManagerListener iLicenseAuthManagerListener = it.next().get();
            if (iLicenseAuthManagerListener == null) {
                it.remove();
            } else {
                iLicenseAuthManagerListener.onError(str, str2, i10, i11, str3);
            }
        }
    }

    public static void addLicenseAuthLicense(ILicenseAuthManagerListener iLicenseAuthManagerListener) {
        f36700b.add(new C7607d<>(iLicenseAuthManagerListener));
    }

    /* JADX INFO: renamed from: b */
    private void m40664b() throws BaseLicenseAuthDataStandardProcess.ProcessException {
        List<IExtraLicenseAuth> list = this.f36712n;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<IExtraLicenseAuth> it = list.iterator();
        while (it.hasNext()) {
            it.next().check();
        }
    }

    public static void removeLicenseAuthLicense(ILicenseAuthManagerListener iLicenseAuthManagerListener) {
        Iterator<C7607d<ILicenseAuthManagerListener>> it = f36700b.iterator();
        while (it.hasNext()) {
            ILicenseAuthManagerListener iLicenseAuthManagerListener2 = it.next().get();
            if (iLicenseAuthManagerListener2 == null) {
                it.remove();
            } else if (iLicenseAuthManagerListener2 == iLicenseAuthManagerListener) {
                it.remove();
            }
        }
    }

    @Override // com.baidu.platform.comapi.license.ILicenseAuthManager
    public boolean isEffective(String str, String str2) {
        if (!("" + this.f36709k).equals("" + str)) {
            return false;
        }
        String str3 = "" + this.f36710l;
        StringBuilder sb2 = new StringBuilder("");
        sb2.append(str2);
        return str3.equals(sb2.toString());
    }

    @Override // com.baidu.platform.comapi.license.ILicenseAuthManager
    public boolean isHaveAuthority() {
        Integer num;
        Map<String, Integer> map = f36699a.get(new C7605b(this.f36709k, this.f36710l, this.f36711m));
        return (map == null || (num = map.get(this.f36710l)) == null || num.intValue() != 0) ? false : true;
    }

    @Override // com.baidu.platform.comapi.license.ILicenseAuthManager
    public void loadAuth(Context context, ILicenseAuthManagerListener iLicenseAuthManagerListener) {
        try {
            m40664b();
            HashMap map = new HashMap();
            map.put(AuthCore.AuthParam.KEY_EXTRA_CUID, this.f36705g);
            map.put(AuthCore.AuthParam.KEY_EXTRA_APP_VERSION, this.f36706h);
            map.put(AuthCore.AuthParam.KEY_EXTRA_OS_VERSION, this.f36707i);
            map.put(AuthCore.AuthParam.KEY_EXTRA_MODEL, this.f36708j);
            this.f36713o = new C7606c(iLicenseAuthManagerListener);
            LicenseAuth.getInstance().loadAuth(context, this.f36702d, this.f36703e, this.f36704f, this.f36709k, this.f36710l, this.f36711m, map, this.f36713o);
        } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
            int code = e10.getCode();
            String message = e10.getMessage();
            f36699a.remove(new C7605b(this.f36709k, this.f36710l, this.f36711m));
            if (iLicenseAuthManagerListener != null) {
                iLicenseAuthManagerListener.onError(this.f36709k, this.f36710l, this.f36711m, code, message);
            }
            m40661a(this.f36709k, this.f36710l, this.f36711m, code, message);
        }
    }

    @Override // com.baidu.platform.comapi.license.ILicenseAuthManager
    public Map<String, Integer> loadLocalAuth(Context context) throws BaseLicenseAuthDataStandardProcess.ProcessException {
        m40664b();
        try {
            return LicenseAuth.getInstance().loadLocalAuth(context, this.f36702d, this.f36703e, this.f36704f, this.f36709k, this.f36710l, this.f36711m);
        } catch (BaseLicenseAuthDataStandardProcess.ProcessException e10) {
            throw new BaseLicenseAuthDataStandardProcess.ProcessException(m40655a(e10.getCode()), e10.getMessage());
        }
    }

    @Override // com.baidu.platform.comapi.license.ILicenseAuthManager
    public boolean isHaveAuthority(Map<String, Integer> map) {
        Integer num;
        return (map == null || (num = map.get(this.f36710l)) == null || num.intValue() != 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m40662a(String str, String str2, int i10, Map<String, Integer> map) {
        Iterator<C7607d<ILicenseAuthManagerListener>> it = f36700b.iterator();
        while (it.hasNext()) {
            ILicenseAuthManagerListener iLicenseAuthManagerListener = it.next().get();
            if (iLicenseAuthManagerListener == null) {
                it.remove();
            } else {
                iLicenseAuthManagerListener.onSuccess(str, str2, i10, map);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m40655a(int i10) {
        Integer num = f36701c.get(Integer.valueOf(i10));
        return num == null ? i10 : num.intValue();
    }
}
