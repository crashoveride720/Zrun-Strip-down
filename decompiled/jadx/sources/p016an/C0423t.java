package p016an;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1700e5;
import bm.AbstractC1704e9;
import bm.AbstractC1788k9;
import bo.InterfaceC2014e;
import cm.C2243b0;
import cm.C2293t;
import cm.C2295u;
import cm.C2303y;
import cm.EnumC2246c0;
import cm.EnumC2301x;
import cm.EnumC2305z;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.entity.p068pb.PoiResult;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.AIFunctionReturn;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.p266ui.device.record.RecordListActivity;
import com.zijun.zrun.p266ui.view.DialShapeImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15506h0;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import ml.InterfaceC16036c2;
import nl.C16513l;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p034bl.AbstractC1636e;
import p035bp.C2030f;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p585ql.C17779z0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: an.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C0423t extends AbstractC1636e<AbstractC1700e5> {

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f1546i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC20227i f1547j;

    /* JADX INFO: renamed from: an.t$a */
    public static final class a {
    }

    /* JADX INFO: renamed from: an.t$b */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1548a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1549b;

        static {
            int[] iArr = new int[EnumC2305z.values().length];
            try {
                iArr[EnumC2305z.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2305z.MASSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2305z.MASSIVE_INSTANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2305z.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC2305z.AI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC2305z.VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1548a = iArr;
            int[] iArr2 = new int[EnumC2246c0.values().length];
            try {
                iArr2[EnumC2246c0.ALARM_CLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC2246c0.SMART_TAKE_PHOTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC2246c0.NOTIFICATION_PUSH.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC2246c0.FIND_DEVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[EnumC2246c0.SYC_CONTACT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[EnumC2246c0.HEALTH_MONITORING.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[EnumC2246c0.SMART_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[EnumC2246c0.MORE_SETTING.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[EnumC2246c0.WECHAT_REMIND.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[EnumC2246c0.WHATSAPP_REMIND.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[EnumC2246c0.APP_PERMISSION.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[EnumC2246c0.ELECTRONIC_CARD.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[EnumC2246c0.NAVIGATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[EnumC2246c0.ALTITUDE.ordinal()] = 14;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[EnumC2246c0.AI_CHAT.ordinal()] = 15;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[EnumC2246c0.INTERPRETATION.ordinal()] = 16;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[EnumC2246c0.AI_RECORD.ordinal()] = 17;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[EnumC2246c0.ALBUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[EnumC2246c0.CHATGPT.ordinal()] = 19;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[EnumC2246c0.DEEPSEEK.ordinal()] = 20;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[EnumC2246c0.DOUBAO.ordinal()] = 21;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[EnumC2246c0.SCHEDULE.ordinal()] = 22;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[EnumC2246c0.QWEN.ordinal()] = 23;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[EnumC2246c0.AI_QA.ordinal()] = 24;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[EnumC2246c0.SPOKEN_LANGUAGE.ordinal()] = 25;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[EnumC2246c0.NEW_AI_RECORD.ordinal()] = 26;
            } catch (NoSuchFieldError unused32) {
            }
            f1549b = iArr2;
        }
    }

    /* JADX INFO: renamed from: an.t$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1", m71961f = "DeviceFragment.kt", m71962l = {101}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1550h;

        /* JADX INFO: renamed from: an.t$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1", m71961f = "DeviceFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f1552h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f1553i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0423t f1554j;

            /* JADX INFO: renamed from: an.t$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$1", m71961f = "DeviceFragment.kt", m71962l = {105}, m71963m = "invokeSuspend")
            public static final class C21398a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1555h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1556i;

                /* JADX INFO: renamed from: an.t$c$a$a$a, reason: collision with other inner class name */
                public static final class C21399a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0423t f1557a;

                    /* JADX INFO: renamed from: an.t$c$a$a$a$a, reason: collision with other inner class name */
                    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$1$1", m71961f = "DeviceFragment.kt", m71962l = {106}, m71963m = "emit")
                    public static final class C21400a extends AbstractC13433d {

                        /* JADX INFO: renamed from: h */
                        public Object f1558h;

                        /* JADX INFO: renamed from: i */
                        public /* synthetic */ Object f1559i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ C21399a<T> f1560j;

                        /* JADX INFO: renamed from: k */
                        public int f1561k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C21400a(C21399a<? super T> c21399a, InterfaceC2014e<? super C21400a> interfaceC2014e) {
                            super(interfaceC2014e);
                            this.f1560j = c21399a;
                        }

                        @Override // p314eo.AbstractC13430a
                        public final Object invokeSuspend(Object obj) {
                            this.f1559i = obj;
                            this.f1561k |= Integer.MIN_VALUE;
                            return this.f1560j.emit(null, this);
                        }
                    }

                    public C21399a(C0423t c0423t) {
                        this.f1557a = c0423t;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                        C21400a c21400a;
                        if (interfaceC2014e instanceof C21400a) {
                            c21400a = (C21400a) interfaceC2014e;
                            int i10 = c21400a.f1561k;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c21400a.f1561k = i10 - Integer.MIN_VALUE;
                            } else {
                                c21400a = new C21400a(this, interfaceC2014e);
                            }
                        } else {
                            c21400a = new C21400a(this, interfaceC2014e);
                        }
                        Object obj = c21400a.f1559i;
                        Object objM10689f = C2524c.m10689f();
                        int i11 = c21400a.f1561k;
                        if (i11 == 0) {
                            C20234p.m95621b(obj);
                            C0423t c0423t = this.f1557a;
                            c21400a.f1558h = abstractC0359d;
                            c21400a.f1561k = 1;
                            if (c0423t.m1559O(abstractC0359d, c21400a) == objM10689f) {
                                return objM10689f;
                            }
                        } else {
                            if (i11 != 1) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            abstractC0359d = (AbstractC0359d) c21400a.f1558h;
                            C20234p.m95621b(obj);
                        }
                        ((AbstractC1700e5) this.f1557a.m8331l()).f7790N.setVisibility(C0427u.m1610a("zrun", abstractC0359d, C21275b0.m99160b(C21275b0.f103086a, "device_bind_state", false, 2, null)) ? 0 : 8);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21398a(C0423t c0423t, InterfaceC2014e<? super C21398a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1556i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21398a(this.f1556i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21398a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1555h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<AbstractC0359d> interfaceC2041k0M1372D0 = this.f1556i.m1558K().m1372D0();
                        C21399a c21399a = new C21399a(this.f1556i);
                        this.f1555h = 1;
                        if (interfaceC2041k0M1372D0.mo1397a(c21399a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.t$c$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$2", m71961f = "DeviceFragment.kt", m71962l = {UMErrorCode.E_UM_BE_NOT_MAINPROCESS}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1562h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1563i;

                /* JADX INFO: renamed from: an.t$c$a$b$a, reason: collision with other inner class name */
                public static final class C21401a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0423t f1564a;

                    public C21401a(C0423t c0423t) {
                        this.f1564a = c0423t;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m1562a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                        C0423t c0423t = this.f1564a;
                        if (!z10) {
                            Object objM1559O = c0423t.m1559O(c0423t.m1558K().m1372D0().getValue(), interfaceC2014e);
                            return objM1559O == C2524c.m10689f() ? objM1559O : C20221e0.f100007a;
                        }
                        ((AbstractC1700e5) c0423t.m8331l()).f7786J.setImageResource(R.mipmap.device_connect_icon);
                        ((AbstractC1700e5) this.f1564a.m8331l()).f7777A.setText(this.f1564a.getString(R.string.device_ota_pending));
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m1562a(((Boolean) obj).booleanValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C0423t c0423t, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1563i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f1563i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1562h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2058w<Boolean> interfaceC2058wM87004l = C17779z0.f91531a.m87004l();
                        C21401a c21401a = new C21401a(this.f1563i);
                        this.f1562h = 1;
                        if (interfaceC2058wM87004l.mo1397a(c21401a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.t$c$a$c, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$3", m71961f = "DeviceFragment.kt", m71962l = {133}, m71963m = "invokeSuspend")
            public static final class C21402c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1565h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1566i;

                /* JADX INFO: renamed from: an.t$c$a$c$a, reason: collision with other inner class name */
                public static final class C21403a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0423t f1567a;

                    public C21403a(C0423t c0423t) {
                        this.f1567a = c0423t;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m1563a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        ((AbstractC1700e5) this.f1567a.m8331l()).f7780D.setText(i10 + "%");
                        this.f1567a.m1558K().m1384R0(i10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m1563a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21402c(C0423t c0423t, InterfaceC2014e<? super C21402c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1566i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21402c(this.f1566i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21402c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1565h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M1395z0 = this.f1566i.m1558K().m1395z0();
                        C21403a c21403a = new C21403a(this.f1566i);
                        this.f1565h = 1;
                        if (interfaceC2041k0M1395z0.mo1397a(c21403a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.t$c$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$4", m71961f = "DeviceFragment.kt", m71962l = {141}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1568h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1569i;

                /* JADX INFO: renamed from: an.t$c$a$d$a, reason: collision with other inner class name */
                public static final class C21404a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ C0423t f1570a;

                    public C21404a(C0423t c0423t) {
                        this.f1570a = c0423t;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m1564a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        ((AbstractC1700e5) this.f1570a.m8331l()).f7779C.setImageResource(i10);
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m1564a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(C0423t c0423t, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1569i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f1569i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1568h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M1393x0 = this.f1569i.m1558K().m1393x0();
                        C21404a c21404a = new C21404a(this.f1569i);
                        this.f1568h = 1;
                        if (interfaceC2041k0M1393x0.mo1397a(c21404a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: an.t$c$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$5", m71961f = "DeviceFragment.kt", m71962l = {148}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1571h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1572i;

                /* JADX INFO: renamed from: an.t$c$a$e$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$5$1", m71961f = "DeviceFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21405a extends AbstractC13442m implements InterfaceC16571p<List<? extends C2293t>, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f1573h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f1574i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ C0423t f1575j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21405a(C0423t c0423t, InterfaceC2014e<? super C21405a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f1575j = c0423t;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21405a c21405a = new C21405a(this.f1575j, interfaceC2014e);
                        c21405a.f1574i = obj;
                        return c21405a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        List list = (List) this.f1574i;
                        C2524c.m10689f();
                        if (this.f1573h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        RecyclerView recyclerView = ((AbstractC1700e5) this.f1575j.m8331l()).f7788L;
                        recyclerView.getClass();
                        C1571b.m8229n(recyclerView, list, false, null, 6, null);
                        ((AbstractC1700e5) this.f1575j.m8331l()).f7794R.setVisibility(!list.isEmpty() ? 0 : 8);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(List<C2293t> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21405a) create(list, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(C0423t c0423t, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1572i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f1572i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1571h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<List<C2293t>> interfaceC2041k0M1373E0 = this.f1572i.m1558K().m1373E0();
                        C21405a c21405a = new C21405a(this.f1572i, null);
                        this.f1571h = 1;
                        if (C2030f.m8702h(interfaceC2041k0M1373E0, c21405a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX INFO: renamed from: an.t$c$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$6", m71961f = "DeviceFragment.kt", m71962l = {156}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f1576h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ C0423t f1577i;

                /* JADX INFO: renamed from: an.t$c$a$f$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment$observe$1$1$6$1", m71961f = "DeviceFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
                public static final class C21406a extends AbstractC13442m implements InterfaceC16571p<List<? extends Object>, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f1578h;

                    /* JADX INFO: renamed from: i */
                    public /* synthetic */ Object f1579i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ C0423t f1580j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21406a(C0423t c0423t, InterfaceC2014e<? super C21406a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f1580j = c0423t;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        C21406a c21406a = new C21406a(this.f1580j, interfaceC2014e);
                        c21406a.f1579i = obj;
                        return c21406a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        List list = (List) this.f1579i;
                        C2524c.m10689f();
                        if (this.f1578h != 0) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                        RecyclerView recyclerView = ((AbstractC1700e5) this.f1580j.m8331l()).f7793Q;
                        recyclerView.getClass();
                        C1571b.m8230o(recyclerView, list);
                        return C20221e0.f100007a;
                    }

                    @Override // no.InterfaceC16571p
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(List<? extends Object> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21406a) create(list, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(C0423t c0423t, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f1577i = c0423t;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f1577i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f1576h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<List<Object>> interfaceC2041k0M1369A0 = this.f1577i.m1558K().m1369A0();
                        C21406a c21406a = new C21406a(this.f1577i, null);
                        this.f1576h = 1;
                        if (C2030f.m8702h(interfaceC2041k0M1369A0, c21406a, this) == objM10689f) {
                            return objM10689f;
                        }
                    } else {
                        if (i10 != 1) {
                            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        C20234p.m95621b(obj);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0423t c0423t, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f1554j = c0423t;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f1554j, interfaceC2014e);
                aVar.f1553i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f1553i;
                C2524c.m10689f();
                if (this.f1552h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21398a(this.f1554j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f1554j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21402c(this.f1554j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f1554j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f1554j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f1554j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0423t.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1550h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C0423t.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C0423t.this, null);
                this.f1550h = 1;
                if (C1030g0.m5278b(viewLifecycleOwner, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: an.t$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment", m71961f = "DeviceFragment.kt", m71962l = {PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER}, m71963m = "renderDeviceState")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f1581h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1582i;

        /* JADX INFO: renamed from: k */
        public int f1584k;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f1582i = obj;
            this.f1584k |= Integer.MIN_VALUE;
            return C0423t.this.m1559O(null, this);
        }
    }

    /* JADX INFO: renamed from: an.t$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.DeviceFragment", m71961f = "DeviceFragment.kt", m71962l = {753}, m71963m = "setBindUI")
    public static final class e extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f1585h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f1586i;

        /* JADX INFO: renamed from: k */
        public int f1588k;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f1586i = obj;
            this.f1588k |= Integer.MIN_VALUE;
            return C0423t.this.m1560P(null, this);
        }
    }

    /* JADX INFO: renamed from: an.t$f */
    public static final class f extends GridLayoutManager.AbstractC1109c {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView f1589c;

        public f(RecyclerView recyclerView) {
            this.f1589c = recyclerView;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c
        public int getSpanSize(int i10) {
            RecyclerView.AbstractC1126h adapter = this.f1589c.getAdapter();
            Integer numValueOf = adapter != null ? Integer.valueOf(adapter.getItemViewType(i10)) : null;
            return (numValueOf != null && numValueOf.intValue() == R.layout.item_unbind_device) ? 2 : 1;
        }
    }

    /* JADX INFO: renamed from: an.t$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1590f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment) {
            super(0);
            this.f1590f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f1590f;
        }
    }

    /* JADX INFO: renamed from: an.t$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1591f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f1591f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f1591f.invoke();
        }
    }

    /* JADX INFO: renamed from: an.t$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f1592f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1592f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f1592f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: an.t$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1593f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1594g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1593f = interfaceC16556a;
            this.f1594g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f1593f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1594g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: an.t$k */
    public static final class k extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1595f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1596g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1595f = fragment;
            this.f1596g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1596g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f1595f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C0423t() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new h(new g(this)));
        this.f1546i = C1004v0.m5166b(this, C15512k0.m79893b(C0376h0.class), new i(interfaceC20227iM95604b), new j(null, interfaceC20227iM95604b), new k(this, interfaceC20227iM95604b));
        this.f1547j = C20228j.m95603a(new InterfaceC16556a() { // from class: an.l
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C0423t.m1537E();
            }
        });
    }

    /* JADX INFO: renamed from: A */
    public static C20221e0 m1533A(final C0423t c0423t, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        ((GridLayoutManager) layoutManager).m5846x(new f(recyclerView));
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: an.q
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0423t.m1550s((C2243b0) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2243b0.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2243b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2243b0.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        InterfaceC16571p interfaceC16571p2 = new InterfaceC16571p() { // from class: an.r
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0423t.m1553v((C0423t.a) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(a.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(a.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p2, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: an.s
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C0423t.m1555x(this.f1544a, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.item}, new InterfaceC16571p() { // from class: an.f
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0423t.m1535C(this.f1195a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: B */
    public static int m1534B(C2293t c2293t, int i10) {
        c2293t.getClass();
        return R.layout.item_dial;
    }

    /* JADX INFO: renamed from: C */
    public static C20221e0 m1535C(C0423t c0423t, C19275e.a aVar, int i10) {
        aVar.getClass();
        boolean z10 = aVar.getItemViewType() == R.layout.item_unbind_device || (aVar.getItemViewType() == R.layout.item_device_function && ((C2243b0) aVar.m93082k()).m9369d() == EnumC2246c0.APP_PERMISSION);
        if (!C17762r.f90892k1.m86958a().m86784F2() && !z10) {
            PopTip.show(c0423t.getString(R.string.device_not_connected)).iconError();
            return C20221e0.f100007a;
        }
        int itemViewType = aVar.getItemViewType();
        if (itemViewType == R.layout.item_device_function) {
            c0423t.m1543M((C2243b0) aVar.m93082k());
        } else if (itemViewType == R.layout.item_unbind_device) {
            m1549U(c0423t, false, 1, null);
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: D */
    public static C20221e0 m1536D(C0423t c0423t, C15506h0 c15506h0, C19275e c19275e, C19275e.a aVar) throws IllegalAccessException {
        AbstractC1788k9 abstractC1788k9;
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1788k9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1788k9)) {
                    objInvoke = null;
                }
                abstractC1788k9 = (AbstractC1788k9) objInvoke;
                aVar.m93086o(abstractC1788k9);
            } catch (InvocationTargetException unused) {
                abstractC1788k9 = null;
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            if (!(interfaceC18964aM93084m instanceof AbstractC1788k9)) {
                interfaceC18964aM93084m = null;
            }
            abstractC1788k9 = (AbstractC1788k9) interfaceC18964aM93084m;
        }
        if (abstractC1788k9 != null) {
            DialShapeImageView.EnumC12871b enumC12871bM9632a = C2303y.m9632a(c2293t.m9582i());
            abstractC1788k9.f8290C.setShape(enumC12871bM9632a);
            ThemeConfig themeConfigM1378J0 = c0423t.m1558K().m1378J0();
            if (themeConfigM1378J0 == null) {
                DialShapeImageView.EnumC12871b enumC12871b = DialShapeImageView.EnumC12871b.RECTANGLE;
                DialShapeImageView dialShapeImageView = abstractC1788k9.f8290C;
                if (enumC12871bM9632a == enumC12871b) {
                    dialShapeImageView.setDialWidthDp(80);
                    abstractC1788k9.f8290C.setDialHeightDp(100);
                } else {
                    dialShapeImageView.setDialWidthDp(80);
                    abstractC1788k9.f8290C.setDialHeightDp(80);
                }
            } else if (enumC12871bM9632a == DialShapeImageView.EnumC12871b.CIRCLE) {
                Math.max(themeConfigM1378J0.getWidth(), themeConfigM1378J0.getHeight());
                abstractC1788k9.f8290C.setDialWidthDp(90);
                abstractC1788k9.f8290C.setDialHeightDp(90);
            } else {
                abstractC1788k9.f8290C.setDialWidthPx((int) (((double) themeConfigM1378J0.getWidth()) * 1.5d));
                abstractC1788k9.f8290C.setDialHeightPx((int) (((double) themeConfigM1378J0.getHeight()) * 1.5d));
            }
            abstractC1788k9.f8290C.setDialSelected(c2293t.m9587n());
            if (c2293t.m9587n()) {
                c15506h0.f83332a = aVar.m93083l();
            }
            String strM9589p = c2293t.m9589p();
            int length = strM9589p.length();
            Object objValueOf = strM9589p;
            if (length == 0) {
                objValueOf = Integer.valueOf(c2293t.m9585l());
            }
            abstractC1788k9.f8290C.m69611a(objValueOf);
            switch (b.f1548a[c2293t.m9588o().ordinal()]) {
                case 1:
                    List<Object> listM93043E = c19275e.m93043E();
                    listM93043E.getClass();
                    int iM9593b = C2295u.m9593b(listM93043E, aVar.m93083l()) + 1;
                    abstractC1788k9.f8289B.setText(c0423t.getString(R.string.device_dial) + iM9593b);
                    abstractC1788k9.f8289B.setBackground(null);
                    abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_2));
                    if (!C17762r.f90892k1.m86958a().m86800K2()) {
                        int iM93083l = aVar.m93083l();
                        List<Object> listM93043E2 = c19275e.m93043E();
                        if (iM93083l == (listM93043E2 != null ? listM93043E2.size() - 1 : 0)) {
                            C21275b0 c21275b0 = C21275b0.f103086a;
                            String strM99174n = c21275b0.m99174n("massive_dial_image_path", "");
                            boolean zM99167a = c21275b0.m99167a("has_massive_dial_type", true);
                            if (strM99174n != null && strM99174n.length() != 0 && zM99167a) {
                                abstractC1788k9.f8290C.m69611a(strM99174n);
                            }
                        }
                    }
                    break;
                case 2:
                    abstractC1788k9.f8289B.setText(c0423t.getString(R.string.device_dial_gallery));
                    abstractC1788k9.f8289B.setBackground(c0423t.requireContext().getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_1));
                    break;
                case 3:
                    boolean zM9583j = c2293t.m9583j();
                    TextView textView = abstractC1788k9.f8289B;
                    if (zM9583j) {
                        textView.setText(c0423t.getString(R.string.device_dial_edit));
                        abstractC1788k9.f8289B.setBackground(c0423t.requireContext().getDrawable(R.drawable.button_gradient_bg));
                        abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_1));
                    } else {
                        textView.setText(c0423t.getString(R.string.device_dial) + (c2293t.m9580g() + 1));
                        abstractC1788k9.f8289B.setBackground(null);
                        abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_2));
                    }
                    if (c2293t.m9579f().length() > 0) {
                        abstractC1788k9.f8290C.m69611a(c2293t.m9579f());
                    }
                    break;
                case 4:
                    abstractC1788k9.f8289B.setText(c0423t.getString(R.string.device_dial_edit));
                    abstractC1788k9.f8289B.setBackground(c0423t.requireContext().getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_1));
                    if (!c2293t.m9583j()) {
                        if (!C17762r.f90892k1.m86958a().m86800K2()) {
                            int iM93083l2 = aVar.m93083l();
                            List<Object> listM93043E3 = c19275e.m93043E();
                            if (iM93083l2 == (listM93043E3 != null ? listM93043E3.size() - 1 : 0)) {
                                C21275b0 c21275b1 = C21275b0.f103086a;
                                String strM99174n2 = c21275b1.m99174n("massive_dial_image_path", "");
                                if (c21275b1.m99167a("has_massive_dial_type", false) && strM99174n2 != null && strM99174n2.length() != 0) {
                                    abstractC1788k9.f8290C.m69611a(strM99174n2);
                                }
                            }
                        }
                    } else if (c2293t.m9579f().length() > 0) {
                        abstractC1788k9.f8290C.m69611a(c2293t.m9579f());
                    }
                    break;
                case 5:
                    abstractC1788k9.f8289B.setText("AI表盘");
                    abstractC1788k9.f8289B.setBackground(c0423t.requireContext().getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_1));
                    break;
                case 6:
                    abstractC1788k9.f8289B.setText("视频表盘");
                    abstractC1788k9.f8289B.setBackground(c0423t.requireContext().getDrawable(R.drawable.button_gradient_bg));
                    abstractC1788k9.f8289B.setTextColor(c0423t.requireContext().getColor(R.color.font_color_1));
                    break;
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: E */
    public static a m1537E() {
        return new a();
    }

    /* JADX INFO: renamed from: F */
    public static C20221e0 m1538F(C0423t c0423t, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        switch (b.f1548a[c2293t.m9588o().ordinal()]) {
            case 1:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("固定表盘", new Object[0]);
                break;
            case 2:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("海量表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/MassiveDialActivity"), null, null, 3, null);
                break;
            case 3:
                if (c2293t.m9583j()) {
                    C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("海量表盘实例(自定义背景):跳编辑页 slot=" + c2293t.m9580g(), new Object[0]);
                    C19531e.m93722s(C17709h.m86336c("/app/CustomDialActivity").m93735w("index", c2293t.m9580g()).m93733u("fromMassive", true), null, null, 3, null);
                } else if (!C17762r.f90892k1.m86958a().m86800K2()) {
                    C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("设备不支持多海量表盘(Bit75=0),仅切换当前表盘", new Object[0]);
                    c0423t.m1558K().m1381O0(aVar.m93083l());
                } else {
                    C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("设备端海量表盘实例", new Object[0]);
                    c0423t.m1544N(c2293t);
                }
                break;
            case 4:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("自定义表盘", new Object[0]);
                List<Object> listM93043E = c19275e.m93043E();
                listM93043E.getClass();
                C19531e.m93722s(C17709h.m86336c("/app/CustomDialActivity").m93735w("index", C2295u.m9593b(listM93043E, aVar.m93083l())), null, null, 3, null);
                break;
            case 5:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("AI表盘", new Object[0]);
                AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
                if (aIFunctionReturn != null && aIFunctionReturn.getProvider() == 1) {
                    C19531e.m93722s(C17709h.m86336c("/app/AiCreationActivity"), null, null, 3, null);
                } else {
                    C19531e.m93722s(C17709h.m86336c("/app/AiDialActivity"), null, null, 3, null);
                }
                break;
            case 6:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("视频表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/VideoDialActivity"), null, null, 3, null);
                break;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: G */
    public static void m1539G(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/ConnectActivity").m93735w("extra_filter_device_type", EnumC17471d.WATCH.m85422c()), null, null, 3, null);
    }

    /* JADX INFO: renamed from: M */
    private final void m1543M(C2243b0 c2243b0) {
        switch (b.f1549b[c2243b0.m9369d().ordinal()]) {
            case 1:
                C19531e.m93722s(C17709h.m86336c("/app/AlarmClockActivity"), null, null, 3, null);
                break;
            case 2:
                C19531e.m93722s(C17709h.m86336c(C17762r.f90892k1.m86958a().m86871e1()), null, null, 3, null);
                break;
            case 3:
                C19531e.m93722s(C17709h.m86336c("/app/NotificationActivity"), null, null, 3, null);
                break;
            case 4:
                m1558K().m1392w0();
                Toast.makeText(requireContext(), getString(R.string.device_finding), 1).show();
                break;
            case 5:
                C19531e.m93722s(C17709h.m86336c("/app/ContactsActivity"), null, null, 3, null);
                break;
            case 6:
                C19531e.m93722s(C17709h.m86336c("/app/HealthMonitorActivity"), null, null, 3, null);
                break;
            case 7:
                C19531e.m93722s(C17709h.m86336c("/app/SmartRemindActivity"), null, null, 3, null);
                break;
            case 8:
                C19531e.m93722s(C17709h.m86336c("/app/MoreSettingActivity"), null, null, 3, null);
                break;
            case 9:
                C19531e.m93722s(C17709h.m86336c("/app/WeChatRemindActivity"), null, null, 3, null);
                break;
            case 10:
                C19531e.m93722s(C17709h.m86336c("/app/WhatsAppRemindActivity"), null, null, 3, null);
                break;
            case 11:
                C19531e.m93722s(C17709h.m86336c("/app/AppPermissionActivity"), null, null, 3, null);
                break;
            case 12:
                C19531e.m93722s(C17709h.m86336c("/app/CardListActivity"), null, null, 3, null);
                break;
            case 13:
                C19531e.m93722s(C17709h.m86336c("/baidu/NavigationActivity"), null, null, 3, null);
                break;
            case 14:
                C19531e.m93722s(C17709h.m86336c("/app/AltitudeActivity"), null, null, 3, null);
                break;
            case 15:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity"), null, null, 3, null);
                break;
            case 16:
                C19531e.m93722s(C17709h.m86336c("/app/InterpretationActivity"), null, null, 3, null);
                break;
            case 17:
                C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity").m93735w("functionType", RecordListActivity.f71098x.m68277a()), null, null, 3, null);
                break;
            case 18:
                C19531e.m93722s(C17709h.m86336c("/app/AlbumActivity"), null, null, 3, null);
                break;
            case 19:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 0), null, null, 3, null);
                break;
            case 20:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 1), null, null, 3, null);
                break;
            case 21:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 2), null, null, 3, null);
                break;
            case 22:
                C19531e.m93722s(C17709h.m86336c("/app/ScheduleReminderActivity"), null, null, 3, null);
                break;
            case 23:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 3), null, null, 3, null);
                break;
            case 24:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 4), null, null, 3, null);
                break;
            case 25:
                C19531e.m93722s(C17709h.m86336c("/app/AiChatActivity").m93735w("type", 5), null, null, 3, null);
                break;
            case 26:
                C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity").m93735w("functionType", RecordListActivity.f71098x.m68278b()), null, null, 3, null);
                break;
        }
    }

    /* JADX INFO: renamed from: N */
    private final void m1544N(C2293t c2293t) {
        C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", c2293t.m9589p()).m93738z("bin", c2293t.m9577d()).m93735w("binSize", c2293t.m9576c()).m93738z("dialId", c2293t.m9581h()).m93735w("platform", c2293t.m9586m()).m93738z("categoryName", c2293t.m9578e()).m93733u("installed", true).m93733u("customBgApplied", c2293t.m9584k()), null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q */
    private final void m1545Q() {
        ((AbstractC1700e5) m8331l()).f7782F.setVisibility(0);
        ((AbstractC1700e5) m8331l()).f7781E.setVisibility(8);
        RecyclerView recyclerView = ((AbstractC1700e5) m8331l()).f7793Q;
        recyclerView.getClass();
        if (C1571b.m8222g(recyclerView) != null) {
            m1558K().m1380N0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: R */
    private final void m1546R() {
        RecyclerView recyclerView = ((AbstractC1700e5) m8331l()).f7788L;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 14, null), new InterfaceC16571p() { // from class: an.m
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0423t.m1556y(this.f1514a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: S */
    private final void m1547S() {
        RecyclerView recyclerView = ((AbstractC1700e5) m8331l()).f7793Q;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8225j(recyclerView, 2, 0, false, false, 14, null), new InterfaceC16571p() { // from class: an.p
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0423t.m1533A(this.f1522a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: T */
    private final void m1548T(final boolean z10) {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.device_unbind)).setMessage(getString(R.string.device_unbind_confirm));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(requireContext().getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: an.n
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0423t.m1557z(this.f1517a, z10, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: an.o
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0423t.m1552u((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ void m1549U(C0423t c0423t, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c0423t.m1548T(z10);
    }

    /* JADX INFO: renamed from: s */
    public static int m1550s(C2243b0 c2243b0, int i10) {
        c2243b0.getClass();
        return R.layout.item_device_function;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public static C20221e0 m1551t(C15506h0 c15506h0, C0423t c0423t, C19275e c19275e, C19275e.a aVar, int i10) {
        aVar.getClass();
        C2293t c2293t = (C2293t) aVar.m93082k();
        switch (b.f1548a[c2293t.m9588o().ordinal()]) {
            case 1:
                if (c15506h0.f83332a != aVar.m93083l()) {
                    C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("设置当前表盘", new Object[0]);
                    c0423t.m1558K().m1381O0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView.getClass();
                    C1571b.m8221f(recyclerView).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView2 = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView2.getClass();
                    C1571b.m8221f(recyclerView2).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                if (C17762r.f90892k1.m86958a().m86800K2()) {
                    List<Object> listM93043E = c19275e.m93043E();
                    listM93043E.getClass();
                    int iM9593b = C2295u.m9593b(listM93043E, aVar.m93083l());
                    C19531e.m93722s(C17709h.m86336c("/app/DialDetailActivity").m93738z("img", c2293t.m9589p()).m93738z("categoryName", c0423t.getString(R.string.device_dial) + (iM9593b + 1)).m93733u("installed", true).m93733u("fromFixed", true).m93735w("slotIndex", iM9593b).m93733u("customBgApplied", c2293t.m9583j()), null, null, 3, null);
                }
                break;
            case 2:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("海量表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/MassiveDialActivity"), null, null, 3, null);
                break;
            case 3:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("设置当前表盘(海量表盘实例)", new Object[0]);
                if (c15506h0.f83332a != aVar.m93083l()) {
                    c0423t.m1558K().m1381O0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView3 = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView3.getClass();
                    C1571b.m8221f(recyclerView3).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView4 = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView4.getClass();
                    C1571b.m8221f(recyclerView4).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                if (C17762r.f90892k1.m86958a().m86800K2()) {
                    c0423t.m1544N(c2293t);
                }
                break;
            case 4:
                if (c15506h0.f83332a != aVar.m93083l()) {
                    C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("设置当前表盘", new Object[0]);
                    c0423t.m1558K().m1381O0(aVar.m93083l());
                    c2293t.m9590q(true);
                    ((C2293t) c19275e.m93040B(c15506h0.f83332a)).m9590q(false);
                    RecyclerView recyclerView5 = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView5.getClass();
                    C1571b.m8221f(recyclerView5).notifyItemChanged(c15506h0.f83332a);
                    RecyclerView recyclerView6 = ((AbstractC1700e5) c0423t.m8331l()).f7788L;
                    recyclerView6.getClass();
                    C1571b.m8221f(recyclerView6).notifyItemChanged(aVar.m93083l());
                    c15506h0.f83332a = aVar.m93083l();
                }
                break;
            case 5:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("AI表盘", new Object[0]);
                AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
                if (aIFunctionReturn != null && aIFunctionReturn.getProvider() == 1) {
                    C19531e.m93722s(C17709h.m86336c("/app/AiCreationActivity"), null, null, 3, null);
                } else {
                    C19531e.m93722s(C17709h.m86336c("/app/AiDialActivity"), null, null, 3, null);
                }
                break;
            case 6:
                C15836a.f84054a.m80962q(c0423t.m8332m()).mo80953a("视频表盘", new Object[0]);
                C19531e.m93722s(C17709h.m86336c("/app/VideoDialActivity"), null, null, 3, null);
                break;
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m1552u(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static int m1553v(a aVar, int i10) {
        aVar.getClass();
        return R.layout.item_unbind_device;
    }

    /* JADX INFO: renamed from: w */
    public static void m1554w(C0423t c0423t, View view) {
        AbstractC0359d value = c0423t.m1558K().m1372D0().getValue();
        if ((value instanceof AbstractC0359d.c) || (value instanceof AbstractC0359d.b)) {
            C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity").m93734v(268435456), null, null, 3, null);
        } else {
            c0423t.m1548T(true);
        }
    }

    /* JADX INFO: renamed from: x */
    public static C20221e0 m1555x(C0423t c0423t, C19275e.a aVar) throws IllegalAccessException {
        AIFunctionReturn aIFunctionReturn;
        aVar.getClass();
        if (aVar.getItemViewType() == R.layout.item_device_function) {
            C2243b0 c2243b0 = (C2243b0) aVar.m93082k();
            AbstractC1704e9 abstractC1704e9 = null;
            if (aVar.m93084m() == null) {
                try {
                    Object objInvoke = AbstractC1704e9.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                    if (!(objInvoke instanceof AbstractC1704e9)) {
                        objInvoke = null;
                    }
                    AbstractC1704e9 abstractC1704e10 = (AbstractC1704e9) objInvoke;
                    aVar.m93086o(abstractC1704e10);
                    abstractC1704e9 = abstractC1704e10;
                } catch (InvocationTargetException unused) {
                }
            } else {
                InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
                abstractC1704e9 = (AbstractC1704e9) (interfaceC18964aM93084m instanceof AbstractC1704e9 ? interfaceC18964aM93084m : null);
            }
            if (abstractC1704e9 != null) {
                abstractC1704e9.f7819A.setImageResource(c2243b0.m9366a());
                abstractC1704e9.f7820B.setImageResource(c2243b0.m9367b());
                String string = c0423t.getString(c2243b0.m9368c());
                string.getClass();
                if (c2243b0.m9369d() == EnumC2246c0.AI_RECORD && (aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class)) != null && aIFunctionReturn.isSupportNewAIRecord()) {
                    string = "AI会议纪要";
                }
                abstractC1704e9.f7821C.setText(string);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m1556y(final C0423t c0423t, final C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        final C15506h0 c15506h0 = new C15506h0();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: an.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C0423t.m1534B((C2293t) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C2293t.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C2293t.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C2293t.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: an.h
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C0423t.m1536D(this.f1202a, c15506h0, c19275e, (C19275e.a) obj);
            }
        });
        c19275e.m93056R(new int[]{R.id.bt_rl}, new InterfaceC16571p() { // from class: an.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0423t.m1538F(this.f1354a, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.dial_iv, new InterfaceC16571p() { // from class: an.j
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C0423t.m1551t(c15506h0, c0423t, c19275e, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m1557z(C0423t c0423t, boolean z10, MessageDialog messageDialog, View view) {
        c0423t.m1558K().m1383Q0();
        if (!z10) {
            return false;
        }
        C19531e.m93722s(C17709h.m86336c("/app/DeviceListActivity"), null, null, 3, null);
        c0423t.requireActivity().finish();
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final C0376h0 m1558K() {
        return (C0376h0) this.f1546i.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: O */
    public final Object m1559O(AbstractC0359d abstractC0359d, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        d dVar;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f1584k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f1584k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object obj = dVar.f1582i;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f1584k;
        if (i11 == 0) {
            C20234p.m95621b(obj);
            if (abstractC0359d instanceof AbstractC0359d.a) {
                dVar.f1581h = abstractC0359d;
                dVar.f1584k = 1;
                if (m1560P((AbstractC0359d.a) abstractC0359d, dVar) == objM10689f) {
                    return objM10689f;
                }
            } else if (abstractC0359d instanceof AbstractC0359d.b) {
                m1545Q();
                ((AbstractC1700e5) m8331l()).f7786J.setImageResource(R.mipmap.device_disconnect_icon);
                ((AbstractC1700e5) m8331l()).f7777A.setText(getString(R.string.common_disconnected));
            } else {
                if (!(abstractC0359d instanceof AbstractC0359d.c)) {
                    C16666h.m83504a();
                    return null;
                }
                m1545Q();
            }
            return C20221e0.f100007a;
        }
        if (i11 != 1) {
            C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        abstractC0359d = (AbstractC0359d) dVar.f1581h;
        C20234p.m95621b(obj);
        AbstractC0359d.a aVar = (AbstractC0359d.a) abstractC0359d;
        if (aVar.m1288d()) {
            ((AbstractC1700e5) m8331l()).f7786J.setImageResource(R.mipmap.device_connect_icon);
            ((AbstractC1700e5) m8331l()).f7777A.setText(getString(R.string.common_connected));
        } else if (aVar.m1289e()) {
            ((AbstractC1700e5) m8331l()).f7786J.setImageResource(R.mipmap.device_disconnect_icon);
            ((AbstractC1700e5) m8331l()).f7777A.setText(getString(R.string.device_connecting));
        } else {
            ((AbstractC1700e5) m8331l()).f7786J.setImageResource(R.mipmap.device_disconnect_icon);
            ((AbstractC1700e5) m8331l()).f7777A.setText(getString(R.string.common_disconnected));
        }
        return C20221e0.f100007a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P */
    public final Object m1560P(AbstractC0359d.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        e eVar;
        if (interfaceC2014e instanceof e) {
            eVar = (e) interfaceC2014e;
            int i10 = eVar.f1588k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f1588k = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC2014e);
            }
        } else {
            eVar = new e(interfaceC2014e);
        }
        Object objMo81755a = eVar.f1586i;
        Object objM10689f = C2524c.m10689f();
        int i11 = eVar.f1588k;
        if (i11 == 0) {
            C20234p.m95621b(objMo81755a);
            ((AbstractC1700e5) m8331l()).f7782F.setVisibility(8);
            ((AbstractC1700e5) m8331l()).f7781E.setVisibility(0);
            RecyclerView recyclerView = ((AbstractC1700e5) m8331l()).f7793Q;
            recyclerView.getClass();
            if (C1571b.m8222g(recyclerView) != null) {
                m1558K().m1388s0();
            }
            TextView textView = ((AbstractC1700e5) m8331l()).f7787K;
            C15518n0 c15518n0 = C15518n0.f83341a;
            String string = getString(R.string.device_firmware_version);
            string.getClass();
            textView.setText(String.format(string, Arrays.copyOf(new Object[]{aVar.m1287c()}, 1)));
            ((AbstractC1700e5) m8331l()).f7785I.setText(aVar.m1286b());
            TextView textView2 = ((AbstractC1700e5) m8331l()).f7784H;
            String string2 = getString(R.string.device_mac_address);
            string2.getClass();
            textView2.setText(String.format(string2, Arrays.copyOf(new Object[]{aVar.m1285a()}, 1)));
            InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
            String strM1285a = aVar.m1285a();
            eVar.f1585h = C13441l.m71974a(aVar);
            eVar.f1588k = 1;
            objMo81755a = interfaceC16036c2Mo66942p.mo81755a(strM1285a, eVar);
            if (objMo81755a == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i11 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(objMo81755a);
        }
        C16513l c16513l = (C16513l) objMo81755a;
        String str = "https://admin.zgntec.com/api/v1/common/file/preview?adaptNum=" + C21275b0.f103086a.m99171i("device_serial_num", -1);
        int i12 = (c16513l == null || EnumC2301x.f10362b.m9630a(c16513l.m83017d()) != EnumC2301x.CIRCLE) ? R.drawable.device_watch_default_icon : R.drawable.device_watch_default_circle_icon;
        ImageView imageView = ((AbstractC1700e5) m8331l()).f7783G;
        imageView.getClass();
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(str), imageView);
        C1527h.m8089b(aVarM8114r, true);
        C1530k.m8113q(aVarM8114r, i12);
        C1530k.m8100d(aVarM8114r, i12);
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        return C20221e0.f100007a;
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_device;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m1546R();
        m1547S();
        ((AbstractC1700e5) m8331l()).f7778B.setOnClickListener(new View.OnClickListener() { // from class: an.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0423t.m1539G(view);
            }
        });
        ((AbstractC1700e5) m8331l()).f7790N.setOnClickListener(new View.OnClickListener() { // from class: an.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C0423t.m1554w(this.f1363a, view);
            }
        });
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new c(null), 3, null);
    }
}
