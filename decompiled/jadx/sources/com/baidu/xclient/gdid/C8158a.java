package com.baidu.xclient.gdid;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.xclient.gdid.jni.C8178c;
import com.baidu.xclient.gdid.jni.Native;
import com.baidu.xclient.gdid.p238j.C8173d;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8158a {
    /* JADX INFO: renamed from: a */
    public static byte[] m43099a(byte[] bArr, byte[] bArr2) {
        return new Native().m43277ac(bArr, bArr2);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m43103b(byte[] bArr, byte[] bArr2) {
        return new Native().m43278dc(bArr, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public static String m43104c(Context context) {
        return (String) C8173d.m43268c(context).first;
    }

    /* JADX INFO: renamed from: d */
    public static String m43106d(Context context) {
        return "";
    }

    /* JADX INFO: renamed from: e */
    public static String m43107e(Context context) {
        return C8178c.m43295a(context).m43310h();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m43108f(Context context) {
        return TextUtils.isEmpty(C8178c.m43295a(context).m43297a());
    }

    /* JADX INFO: renamed from: g */
    public static String m43109g(Context context) {
        return C8178c.m43295a(context).m43308f();
    }

    /* JADX INFO: renamed from: h */
    public static String m43110h(Context context) {
        return C8178c.m43295a(context).m43309g();
    }

    /* JADX INFO: renamed from: c */
    public static void m43105c() {
        C8161d.m43120a().m43134b();
    }

    /* JADX INFO: renamed from: a */
    public static String m43093a(Context context) {
        return C8178c.m43295a(context).m43312j();
    }

    /* JADX INFO: renamed from: b */
    public static String m43101b(Context context) {
        return C8178c.m43295a(context).m43311i();
    }

    /* JADX INFO: renamed from: a */
    public static String m43094a(String str) {
        return C8161d.m43120a().m43124a(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m43102b(String str) {
        return C8161d.m43120a().m43133b(str);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m43095a() {
        return C8161d.m43120a().m43139c();
    }

    /* JADX INFO: renamed from: b */
    public static String m43100b() {
        return C8161d.m43120a().m43141e();
    }

    /* JADX INFO: renamed from: a */
    public static void m43096a(Context context, String str, String str2) {
        C8161d.m43120a().m43125a(context, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m43097a(Context context, String str, String str2, HashMap<String, String> map) {
        C8161d.m43120a().m43126a(context, str, str2, map);
    }

    /* JADX INFO: renamed from: a */
    public static void m43098a(HashMap<String, String> map) {
        C8161d.m43120a().m43127a(map);
    }

    /* JADX INFO: renamed from: a */
    public static Object m43092a(int i10, Object obj, Object obj2, Object obj3) {
        return C8161d.m43120a().m43122a(i10, obj, obj2, obj3);
    }
}
