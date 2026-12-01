package com.baidu.navisdk.cmdrequest;

import com.baidu.navisdk.util.common.LogUtil;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4534e {

    /* JADX INFO: renamed from: b */
    private static C4534e f21738b;

    /* JADX INFO: renamed from: a */
    private final HashMap<String, Class<? extends AbstractC4525a>> f21739a = new HashMap<>();

    private C4534e() {
        m20088b();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC4525a m20084a(C4538i c4538i) {
        AbstractC4525a abstractC4525aM20086a = m20087a().m20086a(c4538i.f21744a);
        return abstractC4525aM20086a == null ? m20087a().m20085a(c4538i.f21745b) : abstractC4525aM20086a;
    }

    /* JADX INFO: renamed from: b */
    private void m20089b(Class<?> cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        if (declaredFields == null) {
            return;
        }
        for (Field field : declaredFields) {
            try {
                Object obj = field.get(null);
                if (obj instanceof String) {
                    String str = (String) obj;
                    InterfaceC4533d interfaceC4533d = (InterfaceC4533d) field.getAnnotation(InterfaceC4533d.class);
                    LogUtil.m37974e("xxxxxx", interfaceC4533d.toString() + interfaceC4533d.annotationType().toString());
                    Class<? extends AbstractC4525a> clsValue = interfaceC4533d.value();
                    if (clsValue == null) {
                        LogUtil.m37974e("", "Command mapping definition in CommandConstant is error:" + str);
                    } else {
                        this.f21739a.put(str, clsValue);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static C4534e m20087a() {
        if (f21738b == null) {
            f21738b = new C4534e();
        }
        return f21738b;
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4525a m20086a(String str) {
        return m20085a(this.f21739a.get(str));
    }

    /* JADX INFO: renamed from: a */
    private AbstractC4525a m20085a(Class<? extends AbstractC4525a> cls) {
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m20088b() {
        m20089b(InterfaceC4527c.class);
    }
}
