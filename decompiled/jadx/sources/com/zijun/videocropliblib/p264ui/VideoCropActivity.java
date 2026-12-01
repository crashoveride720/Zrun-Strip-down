package com.zijun.videocropliblib.p264ui;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AbstractC0506a;
import androidx.appcompat.app.ActivityC0509d;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.jieli.jl_rcsp.constant.WatchConstant;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.videocropliblib.R$layout;
import com.zijun.videocropliblib.R$string;
import com.zijun.videocropliblib.p264ui.VideoCropActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import jo.C15098b;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import no.InterfaceC16573r;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p684vk.AbstractC19539a;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p736xk.C20204c;
import p736xk.C20205d;
import p736xk.EnumC20203b;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p788zk.C21270k;

/* JADX INFO: loaded from: classes5.dex */
public final class VideoCropActivity extends ActivityC0509d {

    /* JADX INFO: renamed from: d */
    public static final C12266a f69444d = new C12266a(null);

    /* JADX INFO: renamed from: a */
    public AbstractC19539a f69445a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f69446b = new C1066y0(C15512k0.m79893b(C21270k.class), new C12270e(this), new C12269d(this), new C12271f(null, this));

    /* JADX INFO: renamed from: c */
    public ProgressDialog f69447c;

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$b */
    public static final /* synthetic */ class C12267b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69448a;

        static {
            int[] iArr = new int[EnumC20203b.values().length];
            try {
                iArr[EnumC20203b.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC20203b.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC20203b.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC20203b.PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC20203b.SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC20203b.FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f69448a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1", m71961f = "VideoCropActivity.kt", m71962l = {110}, m71963m = "invokeSuspend")
    public static final class C12268c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69449h;

        /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1", m71961f = "VideoCropActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69451h;

            /* JADX INFO: renamed from: i */
            public /* synthetic */ Object f69452i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ VideoCropActivity f69453j;

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$1", m71961f = "VideoCropActivity.kt", m71962l = {113}, m71963m = "invokeSuspend")
            public static final class C21568a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69454h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69455i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$a$a, reason: collision with other inner class name */
                public static final class C21569a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69456a;

                    public C21569a(VideoCropActivity videoCropActivity) {
                        this.f69456a = videoCropActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(EnumC20203b enumC20203b, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        this.f69456a.m66829R(enumC20203b);
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C21568a(VideoCropActivity videoCropActivity, InterfaceC2014e<? super C21568a> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69455i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new C21568a(this.f69455i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((C21568a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69454h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<EnumC20203b> interfaceC2041k0M99117Q = this.f69455i.m66828Q().m99117Q();
                        C21569a c21569a = new C21569a(this.f69455i);
                        this.f69454h = 1;
                        if (interfaceC2041k0M99117Q.mo1397a(c21569a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$b */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$2", m71961f = "VideoCropActivity.kt", m71962l = {UMErrorCode.E_UM_BE_NOT_MAINPROCESS}, m71963m = "invokeSuspend")
            public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69457h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69458i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$b$a, reason: collision with other inner class name */
                public static final class C21570a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69459a;

                    public C21570a(VideoCropActivity videoCropActivity) {
                        this.f69459a = videoCropActivity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final Object m66836a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        ProgressDialog progressDialog = this.f69459a.f69447c;
                        if (progressDialog != null) {
                            progressDialog.setMessage(this.f69459a.getString(R$string.processing_progress, C13431b.m71958e(i10)));
                        }
                        return C20221e0.f100007a;
                    }

                    @Override // p035bp.InterfaceC2028e
                    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                        return m66836a(((Number) obj).intValue(), interfaceC2014e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(VideoCropActivity videoCropActivity, InterfaceC2014e<? super b> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69458i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new b(this.f69458i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69457h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<Integer> interfaceC2041k0M99118R = this.f69458i.m66828Q().m99118R();
                        C21570a c21570a = new C21570a(this.f69458i);
                        this.f69457h = 1;
                        if (interfaceC2041k0M99118R.mo1397a(c21570a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$c */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$3", m71961f = "VideoCropActivity.kt", m71962l = {127}, m71963m = "invokeSuspend")
            public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69460h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69461i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$c$a, reason: collision with other inner class name */
                public static final class C21571a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69462a;

                    public C21571a(VideoCropActivity videoCropActivity) {
                        this.f69462a = videoCropActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(C20205d c20205d, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        if (c20205d != null) {
                            VideoCropActivity videoCropActivity = this.f69462a;
                            AbstractC19539a abstractC19539a = videoCropActivity.f69445a;
                            AbstractC19539a abstractC19539a2 = null;
                            if (abstractC19539a == null) {
                                C15526s.m79949m("binding");
                                abstractC19539a = null;
                            }
                            abstractC19539a.f98036F.m66847g(c20205d.m95547d(), c20205d.m95546c());
                            AbstractC19539a abstractC19539a3 = videoCropActivity.f69445a;
                            if (abstractC19539a3 == null) {
                                C15526s.m79949m("binding");
                            } else {
                                abstractC19539a2 = abstractC19539a3;
                            }
                            abstractC19539a2.f98041K.setTotalDuration(c20205d.m95544a());
                            videoCropActivity.m66833V(c20205d.m95547d(), c20205d.m95546c());
                            videoCropActivity.m66834W(0L, c20205d.m95544a());
                        }
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(VideoCropActivity videoCropActivity, InterfaceC2014e<? super c> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69461i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new c(this.f69461i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69460h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2041k0<C20205d> interfaceC2041k0M99122V = this.f69461i.m66828Q().m99122V();
                        C21571a c21571a = new C21571a(this.f69461i);
                        this.f69460h = 1;
                        if (interfaceC2041k0M99122V.mo1397a(c21571a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$d */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$4", m71961f = "VideoCropActivity.kt", m71962l = {140}, m71963m = "invokeSuspend")
            public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69463h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69464i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$d$a, reason: collision with other inner class name */
                public static final class C21572a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69465a;

                    public C21572a(VideoCropActivity videoCropActivity) {
                        this.f69465a = videoCropActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        new AlertDialog.Builder(this.f69465a).setTitle("错误").setMessage(str).setPositiveButton("确定", (DialogInterface.OnClickListener) null).show();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(VideoCropActivity videoCropActivity, InterfaceC2014e<? super d> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69464i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new d(this.f69464i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69463h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M99116P = this.f69464i.m66828Q().m99116P();
                        C21572a c21572a = new C21572a(this.f69464i);
                        this.f69463h = 1;
                        if (interfaceC2021a0M99116P.mo1397a(c21572a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$e */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$5", m71961f = "VideoCropActivity.kt", m71962l = {151}, m71963m = "invokeSuspend")
            public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69466h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69467i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$e$a, reason: collision with other inner class name */
                public static final class C21573a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69468a;

                    public C21573a(VideoCropActivity videoCropActivity) {
                        this.f69468a = videoCropActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        Intent intent = new Intent();
                        intent.putExtra("output_video_path", str);
                        this.f69468a.setResult(-1, intent);
                        VideoCropActivity videoCropActivity = this.f69468a;
                        Toast.makeText(videoCropActivity, videoCropActivity.getString(R$string.success_crop_complete), 0).show();
                        this.f69468a.finish();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public e(VideoCropActivity videoCropActivity, InterfaceC2014e<? super e> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69467i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new e(this.f69467i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69466h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M99119S = this.f69467i.m66828Q().m99119S();
                        C21573a c21573a = new C21573a(this.f69467i);
                        this.f69466h = 1;
                        if (interfaceC2021a0M99119S.mo1397a(c21573a, this) == objM10689f) {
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

            /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$f */
            @InterfaceC13435f(m71960c = "com.zijun.videocropliblib.ui.VideoCropActivity$observeViewModel$1$1$6", m71961f = "VideoCropActivity.kt", m71962l = {169}, m71963m = "invokeSuspend")
            public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                /* JADX INFO: renamed from: h */
                public int f69469h;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ VideoCropActivity f69470i;

                /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$c$a$f$a, reason: collision with other inner class name */
                public static final class C21574a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ VideoCropActivity f69471a;

                    public C21574a(VideoCropActivity videoCropActivity) {
                        this.f69471a = videoCropActivity;
                    }

                    @Override // p035bp.InterfaceC2028e
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        Toast.makeText(this.f69471a, str, 0).show();
                        return C20221e0.f100007a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public f(VideoCropActivity videoCropActivity, InterfaceC2014e<? super f> interfaceC2014e) {
                    super(2, interfaceC2014e);
                    this.f69470i = videoCropActivity;
                }

                @Override // p314eo.AbstractC13430a
                public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                    return new f(this.f69470i, interfaceC2014e);
                }

                @Override // no.InterfaceC16571p
                public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objM10689f = C2524c.m10689f();
                    int i10 = this.f69469h;
                    if (i10 == 0) {
                        C20234p.m95621b(obj);
                        InterfaceC2021a0<String> interfaceC2021a0M99121U = this.f69470i.m66828Q().m99121U();
                        C21574a c21574a = new C21574a(this.f69470i);
                        this.f69469h = 1;
                        if (interfaceC2021a0M99121U.mo1397a(c21574a, this) == objM10689f) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VideoCropActivity videoCropActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69453j = videoCropActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f69453j, interfaceC2014e);
                aVar.f69452i = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f69452i;
                C2524c.m10689f();
                if (this.f69451h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20852i.m97865d(interfaceC20877n0, null, null, new C21568a(this.f69453j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new b(this.f69453j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new c(this.f69453j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new d(this.f69453j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new e(this.f69453j, null), 3, null);
                C20852i.m97865d(interfaceC20877n0, null, null, new f(this.f69453j, null), 3, null);
                return C20221e0.f100007a;
            }
        }

        public C12268c(InterfaceC2014e<? super C12268c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return VideoCropActivity.this.new C12268c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12268c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69449h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                VideoCropActivity videoCropActivity = VideoCropActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(videoCropActivity, null);
                this.f69449h = 1;
                if (C1030g0.m5278b(videoCropActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$d */
    public static final class C12269d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69472f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12269d(ActivityC12919j activityC12919j) {
            super(0);
            this.f69472f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f69472f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$e */
    public static final class C12270e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f69473f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12270e(ActivityC12919j activityC12919j) {
            super(0);
            this.f69473f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f69473f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$f */
    public static final class C12271f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f69474f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f69475g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12271f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f69474f = interfaceC16556a;
            this.f69475g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f69474f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f69475g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m66810A(VideoCropActivity videoCropActivity, DialogInterface dialogInterface, int i10) {
        videoCropActivity.m66828Q().m99115O();
    }

    /* JADX INFO: renamed from: B */
    public static void m66811B(VideoCropActivity videoCropActivity, View view) {
        videoCropActivity.m66831T();
    }

    /* JADX INFO: renamed from: C */
    public static boolean m66812C(MediaPlayer mediaPlayer, int i10, int i11) {
        C15836a.f84054a.m80962q("VideoCropActivity").mo80954b("VideoView播放错误: what=" + i10 + ", extra=" + i11, new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: D */
    public static void m66813D(VideoCropActivity videoCropActivity, View view) {
        videoCropActivity.m66828Q().m99128b0();
    }

    /* JADX INFO: renamed from: E */
    public static void m66814E(VideoCropActivity videoCropActivity, C20204c c20204c, MediaPlayer mediaPlayer) {
        AbstractC19539a abstractC19539a = videoCropActivity.f69445a;
        AbstractC19539a abstractC19539a2 = null;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        if (abstractC19539a.f98045O.getCurrentPosition() >= c20204c.m95539c()) {
            AbstractC19539a abstractC19539a3 = videoCropActivity.f69445a;
            if (abstractC19539a3 == null) {
                C15526s.m79949m("binding");
            } else {
                abstractC19539a2 = abstractC19539a3;
            }
            abstractC19539a2.f98045O.seekTo((int) c20204c.m95541e());
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m66815F(VideoCropActivity videoCropActivity, View view) {
        videoCropActivity.m63284t0();
    }

    /* JADX INFO: renamed from: G */
    public static void m66816G(MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.start();
        C15836a.f84054a.m80962q("VideoCropActivity").mo80953a("VideoView准备完成", new Object[0]);
    }

    /* JADX INFO: renamed from: x */
    public static C20221e0 m66823x(VideoCropActivity videoCropActivity, int i10, int i11, int i12, int i13) {
        videoCropActivity.m66828Q().m99129c0(i10, i11, i12, i13);
        videoCropActivity.m66833V(i12, i13);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: y */
    public static C20221e0 m66824y(VideoCropActivity videoCropActivity, long j10, long j11) {
        videoCropActivity.m66828Q().m99130d0(j10, j11);
        videoCropActivity.m66834W(j10, j11);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: z */
    public static void m66825z(VideoCropActivity videoCropActivity, View view) {
        videoCropActivity.m66828Q().m99127a0();
        AbstractC19539a abstractC19539a = videoCropActivity.f69445a;
        AbstractC19539a abstractC19539a2 = null;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98036F.m66846f();
        AbstractC19539a abstractC19539a3 = videoCropActivity.f69445a;
        if (abstractC19539a3 == null) {
            C15526s.m79949m("binding");
        } else {
            abstractC19539a2 = abstractC19539a3;
        }
        abstractC19539a2.f98041K.m66852c();
    }

    /* JADX INFO: renamed from: O */
    public final String m66826O(Uri uri) throws IllegalAccessException, IOException, InvocationTargetException {
        File file = new File(getCacheDir(), "temp_video");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "crop_input_" + System.currentTimeMillis() + ".mp4");
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    C15098b.m78091b(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
                    C15099c.m78093a(fileOutputStream, null);
                    C15099c.m78093a(inputStreamOpenInputStream, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    C15099c.m78093a(inputStreamOpenInputStream, th4);
                    throw th5;
                }
            }
        }
        C15836a.f84054a.m80962q("VideoCropActivity").mo80953a("Content URI已复制到: " + file2.getAbsolutePath(), new Object[0]);
        String absolutePath = file2.getAbsolutePath();
        absolutePath.getClass();
        return absolutePath;
    }

    /* JADX INFO: renamed from: P */
    public final String m66827P(long j10) {
        long j11 = j10 / ((long) 1000);
        long j12 = 60;
        long j13 = j11 / j12;
        long j14 = j11 % j12;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
    }

    /* JADX INFO: renamed from: Q */
    public final C21270k m66828Q() {
        return (C21270k) this.f69446b.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final void m66829R(EnumC20203b enumC20203b) {
        AbstractC19539a abstractC19539a = null;
        switch (C12267b.f69448a[enumC20203b.ordinal()]) {
            case 1:
                AbstractC19539a abstractC19539a2 = this.f69445a;
                if (abstractC19539a2 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a2;
                }
                abstractC19539a.f98038H.setVisibility(8);
                break;
            case 2:
                AbstractC19539a abstractC19539a3 = this.f69445a;
                if (abstractC19539a3 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a3;
                }
                abstractC19539a.f98038H.setVisibility(0);
                break;
            case 3:
                AbstractC19539a abstractC19539a4 = this.f69445a;
                if (abstractC19539a4 == null) {
                    C15526s.m79949m("binding");
                    abstractC19539a4 = null;
                }
                abstractC19539a4.f98038H.setVisibility(8);
                AbstractC19539a abstractC19539a5 = this.f69445a;
                if (abstractC19539a5 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a5;
                }
                abstractC19539a.f98031A.setEnabled(true);
                break;
            case 4:
                AbstractC19539a abstractC19539a6 = this.f69445a;
                if (abstractC19539a6 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a6;
                }
                abstractC19539a.f98031A.setEnabled(false);
                ProgressDialog progressDialog = new ProgressDialog(this);
                progressDialog.setTitle(getString(R$string.processing_title));
                progressDialog.setMessage(getString(R$string.processing_progress, 0));
                progressDialog.setCancelable(false);
                progressDialog.setButton(-2, getString(R$string.btn_cancel), new DialogInterface.OnClickListener() { // from class: zk.d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i10) {
                        VideoCropActivity.m66810A(this.f103009a, dialogInterface, i10);
                    }
                });
                progressDialog.show();
                this.f69447c = progressDialog;
                break;
            case 5:
                ProgressDialog progressDialog2 = this.f69447c;
                if (progressDialog2 != null) {
                    progressDialog2.dismiss();
                }
                this.f69447c = null;
                AbstractC19539a abstractC19539a7 = this.f69445a;
                if (abstractC19539a7 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a7;
                }
                abstractC19539a.f98031A.setEnabled(true);
                break;
            case 6:
                ProgressDialog progressDialog3 = this.f69447c;
                if (progressDialog3 != null) {
                    progressDialog3.dismiss();
                }
                this.f69447c = null;
                AbstractC19539a abstractC19539a8 = this.f69445a;
                if (abstractC19539a8 == null) {
                    C15526s.m79949m("binding");
                } else {
                    abstractC19539a = abstractC19539a8;
                }
                abstractC19539a.f98031A.setEnabled(true);
                break;
            default:
                C16666h.m83504a();
                break;
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m66830S() {
        String stringExtra = getIntent().getStringExtra("video_path");
        if (stringExtra == null || stringExtra.length() == 0) {
            Toast.makeText(this, "视频路径无效", 0).show();
            finish();
            return;
        }
        C15836a.f84054a.m80962q("VideoCropActivity").mo80953a("加载视频: " + stringExtra, new Object[0]);
        AbstractC19539a abstractC19539a = null;
        try {
            if (C19606c0.m93828U(stringExtra, "content://", false, 2, null)) {
                Uri uri = Uri.parse(stringExtra);
                uri.getClass();
                stringExtra = m66826O(uri);
            } else if (C19606c0.m93828U(stringExtra, "file://", false, 2, null)) {
                stringExtra = C19614g0.m93892Y0(stringExtra, "file://", null, 2, null);
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoCropActivity").mo80955c(e10, "视频路径处理失败", new Object[0]);
        }
        try {
            Uri uriFromFile = C19606c0.m93828U(stringExtra, WatchConstant.FAT_FS_ROOT, false, 2, null) ? Uri.fromFile(new File(stringExtra)) : Uri.parse(stringExtra);
            AbstractC19539a abstractC19539a2 = this.f69445a;
            if (abstractC19539a2 == null) {
                C15526s.m79949m("binding");
                abstractC19539a2 = null;
            }
            abstractC19539a2.f98045O.setVideoURI(uriFromFile);
            AbstractC19539a abstractC19539a3 = this.f69445a;
            if (abstractC19539a3 == null) {
                C15526s.m79949m("binding");
                abstractC19539a3 = null;
            }
            abstractC19539a3.f98045O.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: zk.b
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    VideoCropActivity.m66816G(mediaPlayer);
                }
            });
            AbstractC19539a abstractC19539a4 = this.f69445a;
            if (abstractC19539a4 == null) {
                C15526s.m79949m("binding");
            } else {
                abstractC19539a = abstractC19539a4;
            }
            abstractC19539a.f98045O.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: zk.c
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i10, int i11) {
                    return VideoCropActivity.m66812C(mediaPlayer, i10, i11);
                }
            });
        } catch (Exception e11) {
            C15836a.f84054a.m80962q("VideoCropActivity").mo80955c(e11, "VideoView加载失败", new Object[0]);
        }
        m66828Q().m99126Z(stringExtra);
    }

    /* JADX INFO: renamed from: T */
    public final void m66831T() {
        final C20204c value = m66828Q().m99120T().getValue();
        if (value == null) {
            return;
        }
        try {
            AbstractC19539a abstractC19539a = this.f69445a;
            AbstractC19539a abstractC19539a2 = null;
            if (abstractC19539a == null) {
                C15526s.m79949m("binding");
                abstractC19539a = null;
            }
            abstractC19539a.f98045O.seekTo((int) value.m95541e());
            AbstractC19539a abstractC19539a3 = this.f69445a;
            if (abstractC19539a3 == null) {
                C15526s.m79949m("binding");
                abstractC19539a3 = null;
            }
            if (!abstractC19539a3.f98045O.isPlaying()) {
                AbstractC19539a abstractC19539a4 = this.f69445a;
                if (abstractC19539a4 == null) {
                    C15526s.m79949m("binding");
                    abstractC19539a4 = null;
                }
                abstractC19539a4.f98045O.start();
            }
            AbstractC19539a abstractC19539a5 = this.f69445a;
            if (abstractC19539a5 == null) {
                C15526s.m79949m("binding");
            } else {
                abstractC19539a2 = abstractC19539a5;
            }
            abstractC19539a2.f98045O.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: zk.j
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    VideoCropActivity.m66814E(this.f103015a, value, mediaPlayer);
                }
            });
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("VideoCropActivity").mo80955c(e10, "预览失败", new Object[0]);
            Toast.makeText(this, "预览失败", 0).show();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m66832U() {
        AbstractC19539a abstractC19539a = this.f69445a;
        AbstractC19539a abstractC19539a2 = null;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98033C.setOnClickListener(new View.OnClickListener() { // from class: zk.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCropActivity.m66825z(this.f103010a, view);
            }
        });
        AbstractC19539a abstractC19539a3 = this.f69445a;
        if (abstractC19539a3 == null) {
            C15526s.m79949m("binding");
            abstractC19539a3 = null;
        }
        abstractC19539a3.f98032B.setOnClickListener(new View.OnClickListener() { // from class: zk.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCropActivity.m66811B(this.f103011a, view);
            }
        });
        AbstractC19539a abstractC19539a4 = this.f69445a;
        if (abstractC19539a4 == null) {
            C15526s.m79949m("binding");
            abstractC19539a4 = null;
        }
        abstractC19539a4.f98031A.setOnClickListener(new View.OnClickListener() { // from class: zk.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCropActivity.m66813D(this.f103012a, view);
            }
        });
        AbstractC19539a abstractC19539a5 = this.f69445a;
        if (abstractC19539a5 == null) {
            C15526s.m79949m("binding");
            abstractC19539a5 = null;
        }
        abstractC19539a5.f98036F.setOnCropAreaChangedListener(new InterfaceC16573r() { // from class: zk.h
            @Override // no.InterfaceC16573r
            /* JADX INFO: renamed from: a */
            public final Object mo10289a(Object obj, Object obj2, Object obj3, Object obj4) {
                return VideoCropActivity.m66823x(this.f103013a, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
            }
        });
        AbstractC19539a abstractC19539a6 = this.f69445a;
        if (abstractC19539a6 == null) {
            C15526s.m79949m("binding");
        } else {
            abstractC19539a2 = abstractC19539a6;
        }
        abstractC19539a2.f98041K.setOnTimeRangeChangedListener(new InterfaceC16571p() { // from class: zk.i
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return VideoCropActivity.m66824y(this.f103014a, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public final void m66833V(int i10, int i11) {
        AbstractC19539a abstractC19539a = this.f69445a;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98035E.setText(getString(R$string.crop_area_label, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: W */
    public final void m66834W(long j10, long j11) {
        String strM66827P = m66827P(j10);
        String strM66827P2 = m66827P(j11);
        String strM66827P3 = m66827P(j11 - j10);
        AbstractC19539a abstractC19539a = this.f69445a;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98039I.setText(getString(R$string.time_range_label, strM66827P, strM66827P2, strM66827P3));
    }

    public final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12268c(null), 3, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0901o abstractC0901oM4510j = C0892g.m4510j(this, R$layout.activity_video_crop);
        abstractC0901oM4510j.getClass();
        AbstractC19539a abstractC19539a = (AbstractC19539a) abstractC0901oM4510j;
        this.f69445a = abstractC19539a;
        AbstractC19539a abstractC19539a2 = null;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.mo4547H(this);
        AbstractC19539a abstractC19539a3 = this.f69445a;
        if (abstractC19539a3 == null) {
            C15526s.m79949m("binding");
            abstractC19539a3 = null;
        }
        abstractC19539a3.mo93775O(m66828Q());
        m66828Q().m99123W(this);
        AbstractC19539a abstractC19539a4 = this.f69445a;
        if (abstractC19539a4 == null) {
            C15526s.m79949m("binding");
            abstractC19539a4 = null;
        }
        setSupportActionBar(abstractC19539a4.f98042L);
        AbstractC0506a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.mo1937t(false);
            supportActionBar.mo1935r(true);
        }
        AbstractC19539a abstractC19539a5 = this.f69445a;
        if (abstractC19539a5 == null) {
            C15526s.m79949m("binding");
        } else {
            abstractC19539a2 = abstractC19539a5;
        }
        abstractC19539a2.f98042L.setNavigationOnClickListener(new View.OnClickListener() { // from class: zk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoCropActivity.m66815F(this.f103008a, view);
            }
        });
        m66832U();
        observeViewModel();
        m66830S();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC19539a abstractC19539a = this.f69445a;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98045O.stopPlayback();
        m66828Q().m99115O();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractC19539a abstractC19539a = this.f69445a;
        if (abstractC19539a == null) {
            C15526s.m79949m("binding");
            abstractC19539a = null;
        }
        abstractC19539a.f98045O.pause();
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.ui.VideoCropActivity$a */
    public static final class C12266a {
        public /* synthetic */ C12266a(C15509j c15509j) {
            this();
        }

        public C12266a() {
        }
    }
}
