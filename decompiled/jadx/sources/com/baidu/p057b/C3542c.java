package com.baidu.p057b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.p057b.p060c.p064d.C3561a;
import com.baidu.p057b.p060c.p064d.C3565e;
import com.baidu.p057b.p060c.p064d.InterfaceC3564d;
import com.baidu.p057b.p065d.C3570a;
import com.baidu.p057b.p065d.C3572c;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.c */
/* JADX INFO: loaded from: classes.dex */
public class C3542c {

    /* JADX INFO: renamed from: a */
    private InterfaceC3564d f16349a;

    /* JADX INFO: renamed from: b */
    private List f16350b;

    public C3542c() {
        m15359a();
    }

    /* JADX INFO: renamed from: a */
    public List m15363a(Context context, Intent intent, boolean z10) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (listQueryBroadcastReceivers != null) {
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null && activityInfo.applicationInfo != null) {
                    try {
                        ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                        Bundle bundle = packageManager.getReceiverInfo(new ComponentName(activityInfo2.packageName, activityInfo2.name), 128).metaData;
                        if (bundle != null) {
                            String string = bundle.getString("galaxy_data");
                            if (!TextUtils.isEmpty(string)) {
                                byte[] bArrM15451a = C3570a.m15451a(string.getBytes(DataUtil.UTF8));
                                JSONObject jSONObject = new JSONObject(new String(bArrM15451a));
                                C3534b c3534b = new C3534b();
                                c3534b.f16290b = jSONObject.getInt("priority");
                                c3534b.f16289a = resolveInfo.activityInfo.applicationInfo;
                                if (context.getPackageName().equals(resolveInfo.activityInfo.applicationInfo.packageName)) {
                                    c3534b.f16292d = true;
                                }
                                if (z10) {
                                    String string2 = bundle.getString("galaxy_sf");
                                    if (!TextUtils.isEmpty(string2)) {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(resolveInfo.activityInfo.applicationInfo.packageName, 64);
                                        JSONArray jSONArray = jSONObject.getJSONArray("sigs");
                                        int length = jSONArray.length();
                                        String[] strArr = new String[length];
                                        for (int i10 = 0; i10 < length; i10++) {
                                            strArr[i10] = jSONArray.getString(i10);
                                        }
                                        if (m15360a(strArr, m15362a(packageInfo.signatures))) {
                                            byte[] bArrM15361a = m15361a(C3570a.m15451a(string2.getBytes()), this.f16349a);
                                            byte[] bArrM15455a = C3572c.m15455a(bArrM15451a);
                                            if (bArrM15361a != null && Arrays.equals(bArrM15361a, bArrM15455a)) {
                                                c3534b.f16291c = true;
                                            }
                                        }
                                    }
                                }
                                arrayList.add(c3534b);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        Collections.sort(arrayList, new C3569d(this));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public List m15365b(Context context) {
        List list = this.f16350b;
        if (list != null) {
            return list;
        }
        m15364a(context);
        List listM15363a = m15363a(context, new Intent("com.baidu.intent.action.GALAXY"), true);
        this.f16350b = listM15363a;
        return listM15363a;
    }

    /* JADX INFO: renamed from: a */
    private static String m15358a(byte[] bArr) {
        if (bArr == null) {
            C16412h0.m82600a("Argument b ( byte array ) is null! ");
            return null;
        }
        String strConcat = "";
        for (byte b10 : bArr) {
            String hexString = Integer.toHexString(b10 & 255);
            strConcat = hexString.length() == 1 ? strConcat + "0" + hexString : strConcat.concat(hexString);
        }
        return strConcat.toLowerCase();
    }

    /* JADX INFO: renamed from: a */
    private void m15359a() {
        this.f16349a = new C3565e(C3574e.m15457a(), C3574e.m15458b());
    }

    /* JADX INFO: renamed from: a */
    public boolean m15364a(Context context) {
        List listM15363a = m15363a(context, new Intent("com.baidu.intent.action.GALAXY").setPackage(context.getPackageName()), true);
        if (listM15363a == null || listM15363a.size() == 0) {
            for (int i10 = 0; i10 < 3; i10++) {
                Log.w("CuidBuddyInfoManager", "galaxy lib host missing meta-data,make sure you know the right way to integrate galaxy");
            }
            return false;
        }
        boolean z10 = ((C3534b) listM15363a.get(0)).f16291c;
        if (!z10) {
            for (int i11 = 0; i11 < 3; i11++) {
                Log.w("CuidBuddyInfoManager", "galaxy config err, In the release version of the signature should be matched");
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    private boolean m15360a(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr2 == null || strArr.length != strArr2.length) {
            return false;
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(str);
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : strArr2) {
            hashSet2.add(str2);
        }
        return hashSet.equals(hashSet2);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m15361a(byte[] bArr, InterfaceC3564d interfaceC3564d) throws Exception {
        C3561a c3561aM15419a = C3561a.m15419a();
        c3561aM15419a.m15420a(2, interfaceC3564d);
        return c3561aM15419a.m15421a(bArr);
    }

    /* JADX INFO: renamed from: a */
    private String[] m15362a(Signature[] signatureArr) {
        int length = signatureArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = m15358a(C3572c.m15455a(signatureArr[i10].toByteArray()));
        }
        return strArr;
    }
}
