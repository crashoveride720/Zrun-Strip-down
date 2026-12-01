package com.baidu.mshield;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.mshield.core.C4148a;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4164c;
import com.umeng.ccg.C11902a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class MyProvider extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public static boolean f20655a = false;

    /* JADX INFO: renamed from: a */
    public final HashMap<String, String> m17921a(Bundle bundle) {
        HashMap<String, String> map = new HashMap<>();
        try {
            if (bundle.size() > 0) {
                for (String str : bundle.keySet()) {
                    map.put(str, bundle.getString(str));
                }
            }
            return map;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return map;
        }
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        try {
            String callingPackage = getCallingPackage();
            if ((callingPackage != null && !callingPackage.equals(getContext().getPackageName())) || TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle2 = new Bundle();
            if ("init".equals(str)) {
                bundle2.putString("result", C4122MH.init(getContext(), m17921a(bundle)));
                bundle2.putBoolean("handle_flag", true);
            } else if ("gzfi".equals(str)) {
                bundle2.putString("result", C4122MH.gzfi(getContext(), bundle.getString("accountId", ""), bundle.getInt(C11902a.f67825j, 0), bundle.getString("para", ""), m17921a(bundle.getBundle("property"))));
                bundle2.putBoolean("handle_flag", true);
            } else if ("getRemoteZid".equals(str)) {
                String strM18212b = C4164c.m18212b(getContext());
                if (!TextUtils.isEmpty(strM18212b)) {
                    bundle2.putString("_zid", strM18212b);
                    bundle2.putBoolean("handle_flag", true);
                }
            } else if ("setAgreePolicy".equals(str)) {
                C4148a.m18028a(bundle.getBoolean("_agree_policy"));
            } else if ("ud".equals(str)) {
                C4122MH.m17918ud(getContext(), m17921a(bundle));
            } else if ("setAppStatus".equals(str)) {
                C4148a.m18032b(bundle.getBoolean("_app_status"));
            } else if ("CallPreferences".equals(str)) {
                Bundle bundleM18102a = C4159a.m18089a(getContext()).m18102a(bundle);
                if (bundleM18102a == null) {
                    bundleM18102a = new Bundle();
                }
                bundle2 = bundleM18102a;
                bundle2.putBoolean("handle_flag", true);
            }
            bundle2.putString("server_version", "4.2.6");
            return bundle2;
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
            return null;
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        f20655a = true;
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17920a() {
        return f20655a;
    }
}
