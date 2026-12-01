package com.zijun.zrun.p266ui.device.record;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1650ab;
import bm.AbstractC1677ca;
import bm.AbstractC1941w5;
import bo.InterfaceC2014e;
import cm.C2257g;
import cm.C2270k0;
import cm.C2272l;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.p057b.C3582i;
import com.kongzue.dialogx.dialogs.BottomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.device.record.C12628d;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p409j8.C14800v;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p686vm.C19596w0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C12628d extends AbstractC1636e<AbstractC1941w5> {

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f71414i = C1004v0.m5166b(this, C15512k0.m79893b(C12629e.class), new n(this), new o(null, this), new p(this));

    /* JADX INFO: renamed from: j */
    public b f71415j = b.CONVERT;

    /* JADX INFO: renamed from: k */
    public String f71416k = "";

    /* JADX INFO: renamed from: l */
    public final List<a> f71417l = C20803r.m97728o(new a("cn", R.string.local_zh_title), new a("en", R.string.local_en_title), new a("ja", R.string.local_ja_title), new a("ko", R.string.local_ko_title), new a("ru", R.string.local_ru_title), new a("fr", R.string.local_fr_title), new a("es", R.string.local_es_title), new a("vi", R.string.local_vi_title), new a("ar", R.string.local_ar_title), new a("de", R.string.local_de_title), new a("it", R.string.local_it_title));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f71418a;

        /* JADX INFO: renamed from: b */
        public final int f71419b;

        public a(String str, int i10) {
            str.getClass();
            this.f71418a = str;
            this.f71419b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final String m68514a() {
            return this.f71418a;
        }

        /* JADX INFO: renamed from: b */
        public final String m68515b() {
            String strM76699b = C14800v.m76699b(this.f71419b);
            strM76699b.getClass();
            return strM76699b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f71418a, aVar.f71418a) && this.f71419b == aVar.f71419b;
        }

        public int hashCode() {
            return (this.f71418a.hashCode() * 31) + Integer.hashCode(this.f71419b);
        }

        public String toString() {
            return "LanguageItem(code=" + this.f71418a + ", displayNameResId=" + this.f71419b + ")";
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$b */
    public enum b {
        CONVERT,
        SUMMARY;


        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ InterfaceC13781a f71423d = C13782b.m73170a(m68516a());
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f71424a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.CONVERT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.SUMMARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f71424a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$init$2", m71961f = "RecordSummaryFragment.kt", m71962l = {181}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71425h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71427a;

            public a(C12628d c12628d) {
                this.f71427a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71427a.m68511Q();
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71425h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68550B0 = C12628d.this.m68497J().m68550B0();
                a aVar = new a(C12628d.this);
                this.f71425h = 1;
                if (interfaceC2041k0M68550B0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$init$3", m71961f = "RecordSummaryFragment.kt", m71962l = {188}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71428h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71430a;

            public a(C12628d c12628d) {
                this.f71430a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C19596w0> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71430a.m68511Q();
                return C20221e0.f100007a;
            }
        }

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71428h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C19596w0>> interfaceC2041k0M68549A0 = C12628d.this.m68497J().m68549A0();
                a aVar = new a(C12628d.this);
                this.f71428h = 1;
                if (interfaceC2041k0M68549A0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$init$4", m71961f = "RecordSummaryFragment.kt", m71962l = {195}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71431h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71433a;

            public a(C12628d c12628d) {
                this.f71433a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C2272l> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71433a.m68511Q();
                return C20221e0.f100007a;
            }
        }

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71431h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C2272l>> interfaceC2041k0M68581z0 = C12628d.this.m68497J().m68581z0();
                a aVar = new a(C12628d.this);
                this.f71431h = 1;
                if (interfaceC2041k0M68581z0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$1", m71961f = "RecordSummaryFragment.kt", m71962l = {PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71434h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71436a;

            public a(C12628d c12628d) {
                this.f71436a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C2257g c2257g, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C12628d c12628d = this.f71436a;
                if (c2257g != null) {
                    ((AbstractC1941w5) c12628d.m8331l()).f8974E.setText(c2257g.m9435h());
                    C15836a.f84054a.m80962q(this.f71436a.m8332m()).mo80953a("总结数据已更新", new Object[0]);
                } else {
                    ((AbstractC1941w5) c12628d.m8331l()).f8974E.setText("");
                }
                this.f71436a.m68513S();
                return C20221e0.f100007a;
            }
        }

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71434h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C2257g> interfaceC2041k0M68577v0 = C12628d.this.m68497J().m68577v0();
                a aVar = new a(C12628d.this);
                this.f71434h = 1;
                if (interfaceC2041k0M68577v0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$2", m71961f = "RecordSummaryFragment.kt", m71962l = {90}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71437h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71439a;

            public a(C12628d c12628d) {
                this.f71439a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                ((AbstractC1941w5) this.f71439a.m8331l()).f8973D.setText(str);
                return C20221e0.f100007a;
            }
        }

        public h(InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71437h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68578w0 = C12628d.this.m68497J().m68578w0();
                a aVar = new a(C12628d.this);
                this.f71437h = 1;
                if (interfaceC2041k0M68578w0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$3", m71961f = "RecordSummaryFragment.kt", m71962l = {96}, m71963m = "invokeSuspend")
    public static final class i extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71440h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$i$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71442a;

            public a(C12628d c12628d) {
                this.f71442a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (str == null || C19614g0.m93923o0(str)) {
                    ((AbstractC1941w5) this.f71442a.m8331l()).f8978I.setVisibility(8);
                } else {
                    ((AbstractC1941w5) this.f71442a.m8331l()).f8978I.setVisibility(0);
                    ((AbstractC1941w5) this.f71442a.m8331l()).f8978I.setText(str);
                }
                return C20221e0.f100007a;
            }
        }

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new i(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((i) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71440h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68579x0 = C12628d.this.m68497J().m68579x0();
                a aVar = new a(C12628d.this);
                this.f71440h = 1;
                if (interfaceC2041k0M68579x0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$4", m71961f = "RecordSummaryFragment.kt", m71962l = {108}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71443h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$j$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71445a;

            public a(C12628d c12628d) {
                this.f71445a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                T next;
                String strM68515b;
                C12628d c12628d = this.f71445a;
                if (str != null) {
                    ((AbstractC1941w5) c12628d.m8331l()).f8979J.setVisibility(0);
                    Iterator<T> it = this.f71445a.f71417l.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = (T) null;
                            break;
                        }
                        next = it.next();
                    } while (!C15526s.m79938b(((a) next).m68514a(), str));
                    a aVar = next;
                    if (aVar != null && (strM68515b = aVar.m68515b()) != null) {
                        str = strM68515b;
                    }
                    ((AbstractC1941w5) this.f71445a.m8331l()).f8980K.setText(str);
                } else {
                    ((AbstractC1941w5) c12628d.m8331l()).f8979J.setVisibility(8);
                }
                return C20221e0.f100007a;
            }
        }

        public j(InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new j(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71443h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68550B0 = C12628d.this.m68497J().m68550B0();
                a aVar = new a(C12628d.this);
                this.f71443h = 1;
                if (interfaceC2041k0M68550B0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$k */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$5", m71961f = "RecordSummaryFragment.kt", m71962l = {124}, m71963m = "invokeSuspend")
    public static final class k extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71446h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$k$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71448a;

            public a(C12628d c12628d) {
                this.f71448a = c12628d;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12629e.d dVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (dVar instanceof C12629e.d.b) {
                    C15836a.f84054a.m80962q(this.f71448a.m8332m()).mo80953a("翻译状态: 空闲", new Object[0]);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                } else if (dVar instanceof C12629e.d.c) {
                    C15836a.f84054a.m80962q(this.f71448a.m8332m()).mo80953a("翻译状态: 加载中", new Object[0]);
                    PopTip.show(this.f71448a.getString(R.string.record_summary_translation_loading));
                } else if (dVar instanceof C12629e.d.C21640d) {
                    C15836a.f84054a.m80962q(this.f71448a.m8332m()).mo80953a("翻译状态: 成功", new Object[0]);
                    PopTip.show(this.f71448a.getString(R.string.record_summary_translation_success)).iconSuccess();
                } else {
                    if (!(dVar instanceof C12629e.d.a)) {
                        C16666h.m83504a();
                        return null;
                    }
                    C12629e.d.a aVar = (C12629e.d.a) dVar;
                    C15836a.f84054a.m80962q(this.f71448a.m8332m()).mo80954b("翻译状态: 错误 - " + aVar.m68589a(), new Object[0]);
                    PopTip.show(this.f71448a.getString(R.string.record_summary_translation_error, aVar.m68589a())).iconError();
                }
                return C20221e0.f100007a;
            }
        }

        public k(InterfaceC2014e<? super k> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new k(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((k) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71446h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12629e.d> interfaceC2041k0M68551C0 = C12628d.this.m68497J().m68551C0();
                a aVar = new a(C12628d.this);
                this.f71446h = 1;
                if (interfaceC2041k0M68551C0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$l */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryFragment$observe$6", m71961f = "RecordSummaryFragment.kt", m71962l = {148}, m71963m = "invokeSuspend")
    public static final class l extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71449h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$l$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12628d f71451a;

            public a(C12628d c12628d) {
                this.f71451a = c12628d;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68525a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                ((AbstractC1941w5) this.f71451a.m8331l()).f8977H.setVisibility(z10 ? 8 : 0);
                C15836a.f84054a.m80962q(this.f71451a.m8332m()).mo80953a("translate_btn 可见性更新: hide=" + z10, new Object[0]);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68525a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public l(InterfaceC2014e<? super l> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C12628d.this.new l(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((l) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71449h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M68574s0 = C12628d.this.m68497J().m68574s0();
                a aVar = new a(C12628d.this);
                this.f71449h = 1;
                if (interfaceC2041k0M68574s0.mo1397a(aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$m */
    public static final class m extends OnBindView<BottomDialog> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List<String> f71453b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List<String> list, int i10) {
            super(i10);
            this.f71453b = list;
        }

        /* JADX INFO: renamed from: a */
        public static void m68526a(BottomDialog bottomDialog, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m68527b(BottomDialog bottomDialog, C12628d c12628d, View view) {
            if (bottomDialog != null) {
                bottomDialog.dismiss();
            }
            c12628d.m68497J().m68560L0(c12628d.f71416k);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onBind(final BottomDialog bottomDialog, View view) {
            view.getClass();
            if (bottomDialog != null) {
                bottomDialog.setCancelable(true);
            }
            TextView textView = (TextView) view.findViewById(R.id.cancel_btn);
            TextView textView2 = (TextView) view.findViewById(R.id.confirm_btn);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.language_rv);
            List list = C12628d.this.f71417l;
            List<String> list2 = this.f71453b;
            ArrayList<a> arrayList = new ArrayList();
            for (Object obj : list) {
                if (list2.contains(((a) obj).m68514a())) {
                    arrayList.add(obj);
                }
            }
            C12628d c12628d = C12628d.this;
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
            for (a aVar : arrayList) {
                arrayList2.add(new C2270k0(aVar.m68515b(), C15526s.m79938b(aVar.m68514a(), c12628d.f71416k), false, null, aVar.m68514a()));
            }
            C12628d c12628d2 = C12628d.this;
            recyclerView.getClass();
            c12628d2.m68498K(recyclerView, arrayList2);
            textView.setOnClickListener(new View.OnClickListener() { // from class: vm.t0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C12628d.m.m68526a(bottomDialog, view2);
                }
            });
            final C12628d c12628d3 = C12628d.this;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: vm.u0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C12628d.m.m68527b(bottomDialog, c12628d3, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$n */
    public static final class n extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71454f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Fragment fragment) {
            super(0);
            this.f71454f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71454f.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$o */
    public static final class o extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71455f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Fragment f71456g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC16556a interfaceC16556a, Fragment fragment) {
            super(0);
            this.f71455f = interfaceC16556a;
            this.f71456g = fragment;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71455f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71456g.requireActivity().getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.d$p */
    public static final class p extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f71457f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Fragment fragment) {
            super(0);
            this.f71457f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71457f.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: A */
    public static C20221e0 m68488A(C19275e.a aVar) throws IllegalAccessException, InvocationTargetException {
        AbstractC1677ca abstractC1677ca;
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (aVar.m93084m() == null) {
            Object objInvoke = AbstractC1677ca.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
            if (objInvoke == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) objInvoke;
            aVar.m93086o(abstractC1677ca);
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (interfaceC18964aM93084m == null) {
                C3582i.m15514a("null cannot be cast to non-null type com.zijun.zrun.databinding.ItemInterpretationLanguageBinding");
                return null;
            }
            abstractC1677ca = (AbstractC1677ca) interfaceC18964aM93084m;
        }
        abstractC1677ca.f7635D.setText(c2270k0.m9484c());
        boolean zM9485d = c2270k0.m9485d();
        TextView textView = abstractC1677ca.f7635D;
        if (zM9485d) {
            textView.setAlpha(0.5f);
            abstractC1677ca.f7632A.setAlpha(0.5f);
            abstractC1677ca.f7633B.setVisibility(0);
            abstractC1677ca.f7633B.setText(c2270k0.m9482a());
            abstractC1677ca.m4557s().setClickable(false);
        } else {
            textView.setAlpha(1.0f);
            abstractC1677ca.f7632A.setAlpha(1.0f);
            abstractC1677ca.f7633B.setVisibility(8);
            abstractC1677ca.m4557s().setClickable(true);
        }
        abstractC1677ca.f7632A.setImageResource(c2270k0.m9486e() ? R.mipmap.check_box_checked_img : R.mipmap.check_box_img);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: B */
    public static C20221e0 m68489B(final List list, final C12628d c12628d, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: vm.r0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C12628d.m68503v((C2270k0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2270k0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2270k0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: vm.s0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12628d.m68488A((C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: vm.j0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12628d.m68502u(list, c12628d, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: C */
    public static void m68490C(C12628d c12628d, View view) {
        c12628d.m68510P(b.SUMMARY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final C12629e m68497J() {
        return (C12629e) this.f71414i.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m68498K(RecyclerView recyclerView, final List<C2270k0> list) {
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: vm.q0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12628d.m68489B(list, this, (C19275e) obj, (RecyclerView) obj2);
            }
        }).m93064a0(list);
    }

    /* JADX INFO: renamed from: O */
    private final void m68499O() {
        List<String> listM68571p0 = m68497J().m68571p0();
        String strM68575t0 = m68497J().m68575t0();
        if (strM68575t0 == null && (strM68575t0 = (String) C20771a0.m97534Z(listM68571p0)) == null) {
            strM68575t0 = "en";
        }
        this.f71416k = strM68575t0;
        BottomDialog.show(new m(listM68571p0, R.layout.layout_bottom_dialog_language_selector)).setBackgroundColor(requireContext().getColor(R.color.white));
    }

    /* JADX INFO: renamed from: s */
    public static void m68500s(C12628d c12628d, View view) {
        c12628d.m68499O();
    }

    /* JADX INFO: renamed from: t */
    public static void m68501t(C12628d c12628d, View view) {
        c12628d.m68510P(b.CONVERT);
    }

    /* JADX INFO: renamed from: u */
    public static C20221e0 m68502u(List list, C12628d c12628d, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2270k0 c2270k0 = (C2270k0) aVar.m93082k();
        if (c2270k0.m9485d()) {
            return C20221e0.f100007a;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((C2270k0) it.next()).m9487f(false);
        }
        c2270k0.m9487f(true);
        String strM9483b = c2270k0.m9483b();
        if (strM9483b == null) {
            strM9483b = c2270k0.m9484c();
        }
        c12628d.f71416k = strM9483b;
        aVar.m93081j().notifyDataSetChanged();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: v */
    public static int m68503v(C2270k0 c2270k0, int i10) {
        c2270k0.getClass();
        return R.layout.item_interpretation_language;
    }

    /* JADX INFO: renamed from: w */
    public static int m68504w(C19596w0 c19596w0, int i10) {
        c19596w0.getClass();
        return R.layout.item_record_speaker_translated;
    }

    /* JADX INFO: renamed from: x */
    public static C20221e0 m68505x(C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: vm.o0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C12628d.m68504w((C19596w0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C19596w0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C19596w0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C19596w0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: vm.p0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C12628d.m68506y((C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m68506y(C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        AbstractC1650ab abstractC1650ab = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1650ab.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1650ab)) {
                    objInvoke = null;
                }
                AbstractC1650ab abstractC1650ab2 = (AbstractC1650ab) objInvoke;
                aVar.m93086o(abstractC1650ab2);
                abstractC1650ab = abstractC1650ab2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1650ab = (AbstractC1650ab) (interfaceC18964aM93084m instanceof AbstractC1650ab ? interfaceC18964aM93084m : null);
        }
        if (abstractC1650ab != null) {
            C19596w0 c19596w0 = (C19596w0) aVar.m93082k();
            abstractC1650ab.f7477B.setText(c19596w0.m93791d());
            abstractC1650ab.f7476A.setText(c19596w0.m93790c());
            if (c19596w0.m93792e() == null || C19614g0.m93923o0(c19596w0.m93792e())) {
                abstractC1650ab.f7478C.setVisibility(8);
            } else {
                abstractC1650ab.f7478C.setVisibility(0);
                abstractC1650ab.f7478C.setText(c19596w0.m93792e());
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static void m68507z(C12628d c12628d, View view) {
        c12628d.m68497J().m68568m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public final void m68508M() {
        ((AbstractC1941w5) m8331l()).f8976G.setVisibility(0);
        ((AbstractC1941w5) m8331l()).f8971B.setOnClickListener(new View.OnClickListener() { // from class: vm.m0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12628d.m68501t(this.f98088a, view);
            }
        });
        ((AbstractC1941w5) m8331l()).f8976G.setOnClickListener(new View.OnClickListener() { // from class: vm.n0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12628d.m68490C(this.f98090a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m68509N() {
        ((AbstractC1941w5) m8331l()).f8977H.setOnClickListener(new View.OnClickListener() { // from class: vm.l0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12628d.m68500s(this.f98086a, view);
            }
        });
    }

    /* JADX INFO: renamed from: P */
    public final void m68510P(b bVar) {
        this.f71415j = bVar;
        m68513S();
        m68512R();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    public final void m68511Q() {
        int i10;
        String value = m68497J().m68550B0().getValue();
        List<C19596w0> value2 = m68497J().m68549A0().getValue();
        List<C2272l> value3 = m68497J().m68581z0().getValue();
        if (value == null || value2.isEmpty()) {
            C15836a.f84054a.m80962q(m8332m()).mo80953a("updateDisplayList: 显示原始转写列表", new Object[0]);
            List<C2272l> list = value3;
            value2 = new ArrayList<>(C20804s.m97735v(list, 10));
            for (C2272l c2272l : list) {
                value2.add(new C19596w0(c2272l.m9502b(), c2272l.m9501a(), null));
            }
        } else {
            List<C19596w0> list2 = value2;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((C19596w0) it.next()).m93792e() != null && (i10 = i10 + 1) < 0) {
                        C20803r.m97733t();
                    }
                }
            }
            C15836a.f84054a.m80962q(m8332m()).mo80953a("updateDisplayList: 显示翻译列表，有 " + i10 + " 条翻译", new Object[0]);
        }
        RecyclerView recyclerView = ((AbstractC1941w5) m8331l()).f8972C;
        recyclerView.getClass();
        C1571b.m8230o(recyclerView, value2);
        C15836a.f84054a.m80962q(m8332m()).mo80953a("RecyclerView 已更新，size=" + value2.size(), new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    public final void m68512R() {
        int i10 = c.f71424a[this.f71415j.ordinal()];
        if (i10 == 1) {
            ((AbstractC1941w5) m8331l()).f8971B.setTextColor(C14715a.m76421b(requireContext(), R.color.font_color_2));
            ((AbstractC1941w5) m8331l()).f8976G.setTextColor(C14715a.m76421b(requireContext(), R.color.gray_2));
        } else if (i10 != 2) {
            C16666h.m83504a();
        } else {
            ((AbstractC1941w5) m8331l()).f8971B.setTextColor(C14715a.m76421b(requireContext(), R.color.gray_2));
            ((AbstractC1941w5) m8331l()).f8976G.setTextColor(C14715a.m76421b(requireContext(), R.color.font_color_2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    public final void m68513S() {
        int i10 = c.f71424a[this.f71415j.ordinal()];
        if (i10 == 1) {
            ((AbstractC1941w5) m8331l()).f8972C.setVisibility(0);
            ((AbstractC1941w5) m8331l()).f8975F.setVisibility(8);
            C15836a.f84054a.m80962q(m8332m()).mo80953a("显示转写内容", new Object[0]);
        } else {
            if (i10 != 2) {
                C16666h.m83504a();
                return;
            }
            ((AbstractC1941w5) m8331l()).f8972C.setVisibility(8);
            if (m68497J().m68577v0().getValue() != null) {
                ((AbstractC1941w5) m8331l()).f8975F.setVisibility(0);
                C15836a.f84054a.m80962q(m8332m()).mo80953a("显示总结内容", new Object[0]);
            } else {
                ((AbstractC1941w5) m8331l()).f8975F.setVisibility(8);
                C15836a.f84054a.m80962q(m8332m()).mo80953a("总结数据为空", new Object[0]);
            }
        }
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_record_summary_new;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        RecyclerView recyclerView = ((AbstractC1941w5) m8331l()).f8972C;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: vm.i0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C12628d.m68505x((C19275e) obj, (RecyclerView) obj2);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new d(null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner2), null, null, new e(null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner3), null, null, new f(null), 3, null);
        m68508M();
        m68509N();
        ((AbstractC1941w5) m8331l()).f8970A.setOnClickListener(new View.OnClickListener() { // from class: vm.k0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12628d.m68507z(this.f98085a, view);
            }
        });
        m68510P(b.CONVERT);
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new g(null), 3, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner2), null, null, new h(null), 3, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner3), null, null, new i(null), 3, null);
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner4), null, null, new j(null), 3, null);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner5), null, null, new k(null), 3, null);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner6), null, null, new l(null), 3, null);
    }
}
