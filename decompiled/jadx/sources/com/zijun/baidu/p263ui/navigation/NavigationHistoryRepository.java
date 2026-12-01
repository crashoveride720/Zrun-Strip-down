package com.zijun.baidu.p263ui.navigation;

import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.baidu.p262db.BaiduNavDatabase;
import com.zijun.baidu.util.BaiduContextProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mk.C16013g;
import mk.C16014h;
import mk.InterfaceC16008b;
import no.InterfaceC16556a;
import p314eo.AbstractC13433d;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20804s;

/* JADX INFO: loaded from: classes5.dex */
public final class NavigationHistoryRepository {
    private static final int MAX_HISTORY_SIZE = 5;
    private static final String TAG = "NavHistoryRepo";
    public static final NavigationHistoryRepository INSTANCE = new NavigationHistoryRepository();
    private static final InterfaceC20227i dao$delegate = C20228j.m95603a(new InterfaceC16556a() { // from class: com.zijun.baidu.ui.navigation.y
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return NavigationHistoryRepository.m66802a();
        }
    });

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationHistoryRepository$loadHistory$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationHistoryRepository", m71961f = "NavigationHistoryRepository.kt", m71962l = {19}, m71963m = "loadHistory")
    public static final class C121981 extends AbstractC13433d {
        int label;
        /* synthetic */ Object result;

        public C121981(InterfaceC2014e<? super C121981> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigationHistoryRepository.this.loadHistory(this);
        }
    }

    /* JADX INFO: renamed from: com.zijun.baidu.ui.navigation.NavigationHistoryRepository$saveToHistory$1 */
    @InterfaceC13435f(m71960c = "com.zijun.baidu.ui.navigation.NavigationHistoryRepository", m71961f = "NavigationHistoryRepository.kt", m71962l = {23, 25, 27, 29}, m71963m = "saveToHistory")
    public static final class C121991 extends AbstractC13433d {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C121991(InterfaceC2014e<? super C121991> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return NavigationHistoryRepository.this.saveToHistory(null, this);
        }
    }

    private NavigationHistoryRepository() {
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC16008b m66802a() {
        return BaiduNavDatabase.f69395a.m66760a(BaiduContextProvider.INSTANCE.getContext()).mo66759g();
    }

    private final InterfaceC16008b getDao() {
        return (InterfaceC16008b) dao$delegate.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadHistory(InterfaceC2014e<? super List<NavigationHistoryItem>> interfaceC2014e) throws Throwable {
        C121981 c121981;
        if (interfaceC2014e instanceof C121981) {
            c121981 = (C121981) interfaceC2014e;
            int i10 = c121981.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c121981.label = i10 - Integer.MIN_VALUE;
            } else {
                c121981 = new C121981(interfaceC2014e);
            }
        } else {
            c121981 = new C121981(interfaceC2014e);
        }
        Object objMo66769b = c121981.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c121981.label;
        if (i11 == 0) {
            C20234p.m95621b(objMo66769b);
            InterfaceC16008b dao = getDao();
            c121981.label = 1;
            objMo66769b = dao.mo66769b(c121981);
            if (objMo66769b == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo66769b);
        }
        Iterable iterable = (Iterable) objMo66769b;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(C16014h.m81684b((C16013g) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ae, code lost:
    
        if (r0.mo66771d(r3, r9) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b1, code lost:
    
        r4 = r13;
        r3 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ca, code lost:
    
        if (r0.mo66771d(r3, r9) == r1) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object saveToHistory(NavigationHistoryItem navigationHistoryItem, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        C121991 c121991;
        NavigationHistoryRepository navigationHistoryRepository;
        NavigationHistoryItem navigationHistoryItem2;
        NavigationHistoryItem navigationHistoryItem3;
        if (interfaceC2014e instanceof C121991) {
            c121991 = (C121991) interfaceC2014e;
            int i10 = c121991.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c121991.label = i10 - Integer.MIN_VALUE;
                navigationHistoryRepository = this;
            } else {
                navigationHistoryRepository = this;
                c121991 = navigationHistoryRepository.new C121991(interfaceC2014e);
            }
        } else {
            navigationHistoryRepository = this;
            c121991 = navigationHistoryRepository.new C121991(interfaceC2014e);
        }
        C121991 c121992 = c121991;
        Object objMo66770c = c121992.result;
        Object objM10689f = C2524c.m10689f();
        int i11 = c121992.label;
        if (i11 == 0) {
            C20234p.m95621b(objMo66770c);
            InterfaceC16008b dao = navigationHistoryRepository.getDao();
            String name = navigationHistoryItem.getName();
            double latitude = navigationHistoryItem.getLatitude();
            double longitude = navigationHistoryItem.getLongitude();
            navigationHistoryItem2 = navigationHistoryItem;
            c121992.L$0 = navigationHistoryItem2;
            c121992.label = 1;
            objMo66770c = dao.mo66770c(name, latitude, longitude, c121992);
            if (objMo66770c != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            NavigationHistoryItem navigationHistoryItem4 = (NavigationHistoryItem) c121992.L$0;
            C20234p.m95621b(objMo66770c);
            navigationHistoryItem2 = navigationHistoryItem4;
        } else {
            if (i11 == 2 || i11 == 3) {
                C16013g c16013g = (C16013g) c121992.L$1;
                NavigationHistoryItem navigationHistoryItem5 = (NavigationHistoryItem) c121992.L$0;
                C20234p.m95621b(objMo66770c);
                InterfaceC16008b dao2 = navigationHistoryRepository.getDao();
                c121992.L$0 = navigationHistoryItem5;
                c121992.L$1 = C13441l.m71974a(c16013g);
                c121992.label = 4;
                if (dao2.mo66768a(5, c121992) != objM10689f) {
                    navigationHistoryItem3 = navigationHistoryItem5;
                }
                return objM10689f;
            }
            if (i11 != 4) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            navigationHistoryItem3 = (NavigationHistoryItem) c121992.L$0;
            C20234p.m95621b(objMo66770c);
        }
        C15836a.f84054a.m80962q(TAG).mo80953a("保存历史记录: " + navigationHistoryItem3.getName(), new Object[0]);
        return C20221e0.f100007a;
        C16013g c16013g2 = (C16013g) objMo66770c;
        if (c16013g2 != null) {
            InterfaceC16008b dao3 = navigationHistoryRepository.getDao();
            C16013g c16013gM81675b = C16013g.m81675b(c16013g2, 0L, null, null, 0.0d, 0.0d, System.currentTimeMillis(), 31, null);
            c121992.L$0 = navigationHistoryItem2;
            c121992.L$1 = C13441l.m71974a(c16013g2);
            c121992.label = 2;
        } else {
            InterfaceC16008b dao4 = navigationHistoryRepository.getDao();
            C16013g c16013gM81683a = C16014h.m81683a(navigationHistoryItem2);
            c121992.L$0 = navigationHistoryItem2;
            c121992.L$1 = C13441l.m71974a(c16013g2);
            c121992.label = 3;
        }
        return objM10689f;
    }
}
