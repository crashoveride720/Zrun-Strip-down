package com.zijun.zrun.p266ui.permission;

import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1703e8;
import bm.AbstractC1935w;
import com.baidu.android.common.util.DeviceId;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.permission.AutoStartGuideActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p739xn.C20221e0;
import p765yn.C20803r;
import p789zl.C21277c;

/* JADX INFO: loaded from: classes5.dex */
public final class AutoStartGuideActivity extends AbstractActivityC12349a<AbstractC1935w> {

    /* JADX INFO: renamed from: h */
    public static final C12784a f72135h = new C12784a(null);

    /* JADX INFO: renamed from: i */
    public static final List<Integer> f72136i = C20803r.m97728o(Integer.valueOf(R.mipmap.xiaomi_start1_en), Integer.valueOf(R.mipmap.xiaomi_start2_en));

    /* JADX INFO: renamed from: j */
    public static final List<Integer> f72137j = C20803r.m97728o(Integer.valueOf(R.mipmap.xiaomi_start1_zh), Integer.valueOf(R.mipmap.xiaomi_start2_zh));

    /* JADX INFO: renamed from: k */
    public static final List<Integer> f72138k = C20803r.m97728o(Integer.valueOf(R.mipmap.huawei1_en), Integer.valueOf(R.mipmap.huawei2_en), Integer.valueOf(R.mipmap.huawei3_en), Integer.valueOf(R.mipmap.huawei4_en), Integer.valueOf(R.mipmap.huawei5_en));

    /* JADX INFO: renamed from: l */
    public static final List<Integer> f72139l = C20803r.m97728o(Integer.valueOf(R.mipmap.huawei1_zh), Integer.valueOf(R.mipmap.huawei2_zh), Integer.valueOf(R.mipmap.huawei3_zh), Integer.valueOf(R.mipmap.huawei4_zh), Integer.valueOf(R.mipmap.huawei5_zh));

    /* JADX INFO: renamed from: m */
    public static final List<Integer> f72140m = C20803r.m97728o(Integer.valueOf(R.mipmap.oppo1_en), Integer.valueOf(R.mipmap.oppo2_en), Integer.valueOf(R.mipmap.oppo3_en));

    /* JADX INFO: renamed from: n */
    public static final List<Integer> f72141n = C20803r.m97728o(Integer.valueOf(R.mipmap.oppo1_zh), Integer.valueOf(R.mipmap.oppo2_zh), Integer.valueOf(R.mipmap.oppo3_zh));

    /* JADX INFO: renamed from: o */
    public static final List<Integer> f72142o = C20803r.m97728o(Integer.valueOf(R.mipmap.vivo1_en), Integer.valueOf(R.mipmap.vivo2_en));

    /* JADX INFO: renamed from: p */
    public static final List<Integer> f72143p = C20803r.m97728o(Integer.valueOf(R.mipmap.vivo1_zh), Integer.valueOf(R.mipmap.vivo2_zh));

    /* JADX INFO: renamed from: K */
    public static C20221e0 m69102K(AutoStartGuideActivity autoStartGuideActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1703e8 abstractC1703e8 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1703e8.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1703e8)) {
                    objInvoke = null;
                }
                AbstractC1703e8 abstractC1703e9 = (AbstractC1703e8) objInvoke;
                aVar.m93086o(abstractC1703e9);
                abstractC1703e8 = abstractC1703e9;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1703e8 = (AbstractC1703e8) (interfaceC18964aM93084m instanceof AbstractC1703e8 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1703e8 != null) {
            abstractC1703e8.f7818B.setText(autoStartGuideActivity.getString(R.string.autostart_guide_step) + (aVar.getBindingAdapterPosition() + 1));
            abstractC1703e8.f7817A.setImageResource(((Number) aVar.m93082k()).intValue());
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static int m69103M(int i10, int i11) {
        return R.layout.item_auto_start_step;
    }

    /* JADX INFO: renamed from: N */
    public static C20221e0 m69104N(final AutoStartGuideActivity autoStartGuideActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: hn.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AutoStartGuideActivity.m69103M(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        };
        boolean zIsInterface = Modifier.isInterface(Integer.class.getModifiers());
        Class cls = Integer.TYPE;
        if (zIsInterface) {
            c19275e.m93039A().put(C15512k0.m79901j(cls), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(cls), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: hn.j
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AutoStartGuideActivity.m69102K(this.f79197a, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static void m69105O(AutoStartGuideActivity autoStartGuideActivity, View view) {
        C21277c.f103088a.m99179a(autoStartGuideActivity);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        if (r1.equals("oppo") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r1.equals("huawei") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        if (r0 == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        return com.zijun.zrun.p266ui.permission.AutoStartGuideActivity.f72139l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
    
        return com.zijun.zrun.p266ui.permission.AutoStartGuideActivity.f72138k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
    
        if (r1.equals("oneplus") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (r0 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        return com.zijun.zrun.p266ui.permission.AutoStartGuideActivity.f72141n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0084, code lost:
    
        return com.zijun.zrun.p266ui.permission.AutoStartGuideActivity.f72140m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0031, code lost:
    
        if (r1.equals("samsung") == false) goto L37;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: P */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<Integer> m69106P() {
        boolean zM79938b = C15526s.m79938b(Locale.getDefault().getLanguage(), Locale.CHINESE.getLanguage());
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        switch (lowerCase.hashCode()) {
            case -1320380160:
                break;
            case -1206476313:
                break;
            case -759499589:
                if (lowerCase.equals("xiaomi")) {
                    return zM79938b ? f72137j : f72136i;
                }
                return C20803r.m97725l();
            case 3418016:
                break;
            case 3620012:
                if (lowerCase.equals("vivo")) {
                    return zM79938b ? f72143p : f72142o;
                }
                return C20803r.m97725l();
            case 1864941562:
                break;
            default:
                return C20803r.m97725l();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m69107Q() {
        RecyclerView recyclerView = getMBind().f8929B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: hn.h
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AutoStartGuideActivity.m69104N(this.f79196a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        RecyclerView recyclerView2 = getMBind().f8929B;
        recyclerView2.getClass();
        C1571b.m8230o(recyclerView2, m69106P());
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_auto_start_guide;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.permission_autostart_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8930C.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8931D.setOnClickListener(new View.OnClickListener() { // from class: hn.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AutoStartGuideActivity.m69105O(this.f79195a, view);
            }
        });
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        if (C15526s.m79938b(lowerCase, "oppo") || C15526s.m79938b(lowerCase, "oneplus")) {
            getMBind().f8932E.setVisibility(0);
        }
        m69107Q();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.permission.AutoStartGuideActivity$a */
    public static final class C12784a {
        public /* synthetic */ C12784a(C15509j c15509j) {
            this();
        }

        public C12784a() {
        }
    }
}
