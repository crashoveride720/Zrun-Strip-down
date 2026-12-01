package p711wm;

import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.Command;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.InterfaceC16060f;
import nl.C16499b;
import nl.C16514m;
import p034bl.C1637f;
import p314eo.AbstractC13433d;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p789zl.C21275b0;

/* JADX INFO: renamed from: wm.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C19765n extends C1637f {

    /* JADX INFO: renamed from: s */
    public final C19764m f98494s;

    /* JADX INFO: renamed from: wm.n$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.DrinkRemindViewModel", m71961f = "DrinkRemindViewModel.kt", m71962l = {47, 48}, m71963m = "save")
    public static final class a extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f98495h;

        /* JADX INFO: renamed from: i */
        public Object f98496i;

        /* JADX INFO: renamed from: j */
        public int f98497j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f98498k;

        /* JADX INFO: renamed from: m */
        public int f98500m;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f98498k = obj;
            this.f98500m |= Integer.MIN_VALUE;
            return C19765n.this.m94290V(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: wm.n$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.smartRemind.DrinkRemindViewModel", m71961f = "DrinkRemindViewModel.kt", m71962l = {54}, m71963m = "sendReminder")
    public static final class b extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f98501h;

        /* JADX INFO: renamed from: i */
        public boolean f98502i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f98503j;

        /* JADX INFO: renamed from: l */
        public int f98505l;

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f98503j = obj;
            this.f98505l |= Integer.MIN_VALUE;
            return C19765n.this.m94291W(null, this);
        }
    }

    public C19765n(C19764m c19764m) {
        c19764m.getClass();
        this.f98494s = c19764m;
    }

    /* JADX INFO: renamed from: S */
    public final Object m94287S(InterfaceC2014e<? super List<C16514m>> interfaceC2014e) {
        return this.f98494s.m94283a(interfaceC2014e);
    }

    /* JADX INFO: renamed from: T */
    public final List<C16514m> m94288T() {
        return this.f98494s.m94284b();
    }

    /* JADX INFO: renamed from: U */
    public final List<Object> m94289U() {
        return C20803r.m97730q(new C19759j.a(C21275b0.f103086a.m99167a("drink_switch", false)), new C19759j.b(0, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f2, code lost:
    
        if (m94291W(r11, r0) == r1) goto L42;
     */
    /* JADX INFO: renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m94290V(List<? extends Object> list, int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        a aVar;
        List<? extends Object> list2;
        List<C16514m> list3;
        if (interfaceC2014e instanceof a) {
            aVar = (a) interfaceC2014e;
            int i11 = aVar.f98500m;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f98500m = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2014e);
            }
        } else {
            aVar = new a(interfaceC2014e);
        }
        Object obj = aVar.f98498k;
        Object objM10689f = C2524c.m10689f();
        int i12 = aVar.f98500m;
        if (i12 != 0) {
            if (i12 == 1) {
                i10 = aVar.f98497j;
                list3 = (List) aVar.f98496i;
                list2 = (List) aVar.f98495h;
                C20234p.m95621b(obj);
            } else {
                if (i12 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
        C20234p.m95621b(obj);
        List<? extends Object> list4 = list;
        ArrayList<C19759j.a> arrayList = new ArrayList();
        for (Object obj2 : list4) {
            if (obj2 instanceof C19759j.a) {
                arrayList.add(obj2);
            }
        }
        for (C19759j.a aVar2 : arrayList) {
            C21275b0.f103086a.m99175p("drink_switch", C13431b.m71954a(aVar2.m94271a()));
            C17762r.f90892k1.m86958a().m86826S3(aVar2.m94271a());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : list4) {
            if (obj3 instanceof C16514m) {
                arrayList2.add(obj3);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((C16514m) it.next()).m83029k(i10);
        }
        aVar.f98495h = C13441l.m71974a(list);
        aVar.f98496i = arrayList2;
        aVar.f98497j = i10;
        aVar.f98500m = 1;
        if (m94292X(arrayList2, aVar) != objM10689f) {
            list2 = list;
            list3 = arrayList2;
        }
        return objM10689f;
        aVar.f98495h = C13441l.m71974a(list2);
        aVar.f98496i = C13441l.m71974a(list3);
        aVar.f98497j = i10;
        aVar.f98500m = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: W */
    public final Object m94291W(List<C16514m> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        b bVar;
        C19765n c19765n;
        boolean zM99167a;
        Object objMo81790h;
        List<C16514m> list2 = list;
        if (interfaceC2014e instanceof b) {
            bVar = (b) interfaceC2014e;
            int i10 = bVar.f98505l;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f98505l = i10 - Integer.MIN_VALUE;
                c19765n = this;
            } else {
                c19765n = this;
                bVar = c19765n.new b(interfaceC2014e);
            }
        } else {
            c19765n = this;
            bVar = c19765n.new b(interfaceC2014e);
        }
        Object obj = bVar.f98503j;
        Object objM10689f = C2524c.m10689f();
        int i11 = bVar.f98505l;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            C15836a.f84054a.m80962q(c19765n.m8338O()).mo80953a("喝水提醒闹钟：" + list2, new Object[0]);
            zM99167a = C21275b0.f103086a.m99167a("drink_switch", false);
            InterfaceC16060f interfaceC16060fMo66932f = C17726d0.f90531a.m86442b().mo66932f();
            bVar.f98501h = list2;
            bVar.f98502i = zM99167a;
            bVar.f98505l = 1;
            objMo81790h = interfaceC16060fMo66932f.mo81790h(bVar);
            if (objMo81790h == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z10 = bVar.f98502i;
            List<C16514m> list3 = (List) bVar.f98501h;
            C20234p.m95621b(obj);
            zM99167a = z10;
            list2 = list3;
            objMo81790h = obj;
        }
        List list4 = (List) objMo81790h;
        if (zM99167a) {
            List<C16514m> list5 = list2;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list5, 10));
            for (C16514m c16514m : list5) {
                arrayList.add(new C16499b(0, 3, c16514m.m83019a(), c16514m.m83021c(), c16514m.m83024f(), c16514m.m83025g(), false, 0, Command.CMD_ADV_GET_INFO, null));
            }
            List<C16499b> listM97517F0 = C20771a0.m97517F0(arrayList);
            List list6 = list4;
            if (!list6.isEmpty()) {
                listM97517F0.addAll(list6);
            }
            C17762r.f90892k1.m86958a().m86804L3(listM97517F0);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    public final Object m94292X(List<C16514m> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM94285c = this.f98494s.m94285c(list, interfaceC2014e);
        return objM94285c == C2524c.m10689f() ? objM94285c : C20221e0.f100007a;
    }
}
