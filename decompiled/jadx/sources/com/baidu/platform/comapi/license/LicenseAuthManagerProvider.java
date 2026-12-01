package com.baidu.platform.comapi.license;

import com.baidu.mapapi.PermissionUtils;
import com.baidu.mapauto.auth.base.BaseLicenseAuthDataStandardProcess;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class LicenseAuthManagerProvider {
    private static final String FUNCTION_NAME_MULTI_SCREEN_RIDING_NAVI = "multi_screen_navi";
    private static final String FUNCTION_NAME_MULTI_SCREEN_WALKING_NAVI = "multi_screen_navi";
    private static final String SERVICE_NAME_WALK_BIKE_NAVI = "lbs_androidsdk";
    private static volatile LicenseAuthManagerProvider provider;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.license.LicenseAuthManagerProvider$a */
    public class C7608a implements IExtraLicenseAuth {
        public C7608a() {
        }

        @Override // com.baidu.platform.comapi.license.IExtraLicenseAuth
        public void check() throws BaseLicenseAuthDataStandardProcess.ProcessException {
            if (!PermissionUtils.getInstance().isBWNaviMultiMapAuthorized()) {
                throw new BaseLicenseAuthDataStandardProcess.ProcessException(200, "没有步骑行多实例权限");
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.license.LicenseAuthManagerProvider$b */
    public class C7609b implements IExtraLicenseAuth {
        public C7609b() {
        }

        @Override // com.baidu.platform.comapi.license.IExtraLicenseAuth
        public void check() throws BaseLicenseAuthDataStandardProcess.ProcessException {
            if (!PermissionUtils.getInstance().isBWNaviMultiMapAuthorized()) {
                throw new BaseLicenseAuthDataStandardProcess.ProcessException(200, "没有步骑行多实例权限");
            }
        }
    }

    private LicenseAuthManagerProvider() {
    }

    public static LicenseAuthManagerProvider getInstance() {
        if (provider == null) {
            synchronized (LicenseAuthManagerProvider.class) {
                provider = new LicenseAuthManagerProvider();
            }
        }
        return provider;
    }

    public ILicenseAuthManager getMultiScreenRidingNaviAuthManager() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C7609b());
        return new LicenseAuthManager.Builder().serviceName(SERVICE_NAME_WALK_BIKE_NAVI).functionName("multi_screen_navi").type(1).extraAuth(arrayList).build();
    }

    public ILicenseAuthManager getMultiScreenWalkingNaviAuthManager() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C7608a());
        return new LicenseAuthManager.Builder().serviceName(SERVICE_NAME_WALK_BIKE_NAVI).functionName("multi_screen_navi").type(1).extraAuth(arrayList).build();
    }
}
