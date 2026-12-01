package p662uj;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import dalvik.system.DexFile;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p583qj.C17710i;
import p683vj.InterfaceC19530d;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: uj.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C19088b {

    /* JADX INFO: renamed from: a */
    public static final ArrayList<InterfaceC19089c> f96762a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public static final ArrayList<InterfaceC19530d> f96763b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public static final HashMap<Class<?>, Method> f96764c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public static volatile int f96765d = -1;

    /* JADX INFO: renamed from: uj.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f96766f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Exception exc) {
            super(0);
            this.f96766f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m92517b() {
            this.f96766f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m92517b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: uj.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f96767f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Exception exc) {
            super(0);
            this.f96767f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m92518b() {
            this.f96767f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m92518b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: uj.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f96768f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Exception exc) {
            super(0);
            this.f96768f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m92519b() {
            this.f96768f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m92519b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: uj.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Exception f96769f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Exception exc) {
            super(0);
            this.f96769f = exc;
        }

        /* JADX INFO: renamed from: b */
        public final void m92520b() {
            this.f96769f.printStackTrace();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m92520b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m92513a(Context context) {
        if (context == null || f96765d >= 0) {
            return;
        }
        f96765d = 0;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
            applicationInfo.getClass();
            Enumeration<String> enumerationEntries = new DexFile(applicationInfo.sourceDir).entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                strNextElement.getClass();
                if (C19606c0.m93828U(strNextElement, "a.ServiceProvider__TheRouter__", false, 2, null) && !C19614g0.m93895a0(strNextElement, "$", false, 2, null)) {
                    try {
                        Class<?> cls = Class.forName(strNextElement);
                        if (InterfaceC19089c.class.isAssignableFrom(cls) && !C15526s.m79938b(InterfaceC19089c.class, cls)) {
                            ArrayList<InterfaceC19089c> arrayList = f96762a;
                            Object objNewInstance = cls.newInstance();
                            objNewInstance.getClass();
                            arrayList.add((InterfaceC19089c) objNewInstance);
                        }
                    } catch (Exception e10) {
                        C17710i.m86350c("RouterInject", "create class error for " + strNextElement, new a(e10));
                    }
                } else if (C19606c0.m93828U(strNextElement, "a.RouterMap__TheRouter__", false, 2, null) && !C19614g0.m93895a0(strNextElement, "$", false, 2, null)) {
                    try {
                        Class<?> cls2 = Class.forName(strNextElement);
                        if (InterfaceC19530d.class.isAssignableFrom(cls2) && !C15526s.m79938b(InterfaceC19530d.class, cls2)) {
                            ArrayList<InterfaceC19530d> arrayList2 = f96763b;
                            Object objNewInstance2 = cls2.newInstance();
                            objNewInstance2.getClass();
                            arrayList2.add((InterfaceC19530d) objNewInstance2);
                        }
                    } catch (Exception e11) {
                        C17710i.m86350c("RouterInject", "create class error for " + strNextElement, new b(e11));
                    }
                } else if (C19606c0.m93814G(strNextElement, "__TheRouter__Autowired", false, 2, null) && !C19614g0.m93895a0(strNextElement, "$", false, 2, null)) {
                    try {
                        Class<?> cls3 = Class.forName(strNextElement);
                        Class<?> cls4 = Class.forName(C19606c0.m93824Q(strNextElement, "__TheRouter__Autowired", "", false, 4, null));
                        HashMap<Class<?>, Method> map = f96764c;
                        Method declaredMethod = cls3.getDeclaredMethod("autowiredInject", Object.class);
                        declaredMethod.getClass();
                        map.put(cls4, declaredMethod);
                    } catch (Exception e12) {
                        C17710i.m86350c("RouterInject", "create class error for " + strNextElement, new c(e12));
                    }
                }
            }
            f96765d = 1;
        } catch (Exception e13) {
            C17710i.m86350c("RouterInject", "getAllDI error", new d(e13));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final HashMap<Class<?>, Method> m92514b() {
        return f96764c;
    }

    /* JADX INFO: renamed from: c */
    public static final ArrayList<InterfaceC19530d> m92515c() {
        return f96763b;
    }

    /* JADX INFO: renamed from: d */
    public static final ArrayList<InterfaceC19089c> m92516d() {
        return f96762a;
    }
}
