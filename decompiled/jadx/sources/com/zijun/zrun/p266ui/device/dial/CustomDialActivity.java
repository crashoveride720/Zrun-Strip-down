package com.zijun.zrun.p266ui.device.dial;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1884s0;
import bo.InterfaceC2014e;
import cm.EnumC2301x;
import co.C2524c;
import com.github.gzuliyujiang.imagepicker.AbstractC8517g;
import com.github.gzuliyujiang.imagepicker.C8511a;
import com.github.gzuliyujiang.imagepicker.CropImageView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.model.ThemeConfig;
import com.zijun.zrun.p266ui.device.dial.CustomDialActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;
import jo.C15099c;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import om.C16910c0;
import p029b7.C1525f;
import p029b7.C1527h;
import p029b7.C1530k;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p300e7.C13290a;
import p300e7.C13291b;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p490n6.C16402c0;
import p490n6.InterfaceC16424r;
import p508o6.C16666h;
import p515od.C16754g;
import p585ql.C17762r;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21307o;
import p789zl.C21328y0;
import za.C21124d;

/* JADX INFO: loaded from: classes5.dex */
public final class CustomDialActivity extends AbstractActivityC12349a<AbstractC1884s0> {

    /* JADX INFO: renamed from: i */
    public CustomDialog f70292i;

    /* JADX INFO: renamed from: j */
    public boolean f70293j;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70291h = new C1066y0(C15512k0.m79893b(C16910c0.class), new C12474i(this), new C12473h(this), new C12475j(null, this));

    /* JADX INFO: renamed from: k */
    public int f70294k = -1;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$a */
    public static final /* synthetic */ class C12466a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f70295a;

        static {
            int[] iArr = new int[EnumC2301x.values().length];
            try {
                iArr[EnumC2301x.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2301x.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f70295a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$init$1$1", m71961f = "CustomDialActivity.kt", m71962l = {100}, m71963m = "invokeSuspend")
    public static final class C12467b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70296h;

        public C12467b(InterfaceC2014e<? super C12467b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CustomDialActivity.this.new C12467b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12467b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70296h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                CustomDialActivity.this.m67658V().m84326p0();
                this.f70296h = 1;
                if (C20917x0.m98062a(2000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C17762r.a aVar = C17762r.f90892k1;
            aVar.m86958a().m86876f2();
            BTCommandManager.getInstance().command_a2d_getCustomThemeData();
            aVar.m86958a().m86919q2();
            WaitDialog.dismiss();
            CustomDialActivity.this.finish();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$init$4", m71961f = "CustomDialActivity.kt", m71962l = {151}, m71963m = "invokeSuspend")
    public static final class C12468c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70298h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CustomDialActivity f70300a;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$c$a$a, reason: collision with other inner class name */
            @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$init$4$1", m71961f = "CustomDialActivity.kt", m71962l = {161}, m71963m = "emit")
            public static final class C21604a extends AbstractC13433d {

                /* JADX INFO: renamed from: h */
                public int f70301h;

                /* JADX INFO: renamed from: i */
                public /* synthetic */ Object f70302i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ a<T> f70303j;

                /* JADX INFO: renamed from: k */
                public int f70304k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C21604a(a<? super T> aVar, InterfaceC2014e<? super C21604a> interfaceC2014e) {
                    super(interfaceC2014e);
                    this.f70303j = aVar;
                }

                @Override // p314eo.AbstractC13430a
                public final Object invokeSuspend(Object obj) {
                    this.f70302i = obj;
                    this.f70304k |= Integer.MIN_VALUE;
                    return this.f70303j.m67665a(0, this);
                }
            }

            public a(CustomDialActivity customDialActivity) {
                this.f70300a = customDialActivity;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a */
            public final Object m67665a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
                C21604a c21604a;
                if (interfaceC2014e instanceof C21604a) {
                    c21604a = (C21604a) interfaceC2014e;
                    int i11 = c21604a.f70304k;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c21604a.f70304k = i11 - Integer.MIN_VALUE;
                    } else {
                        c21604a = new C21604a(this, interfaceC2014e);
                    }
                } else {
                    c21604a = new C21604a(this, interfaceC2014e);
                }
                Object obj = c21604a.f70302i;
                Object objM10689f = C2524c.m10689f();
                int i12 = c21604a.f70304k;
                if (i12 == 0) {
                    C20234p.m95621b(obj);
                    if (i10 == 2) {
                        if (this.f70300a.m67658V().m84322i0() != null) {
                            C21275b0.f103086a.m99175p("custom_dial_image_path", this.f70300a.m67658V().m84322i0());
                        }
                        c21604a.f70301h = i10;
                        c21604a.f70304k = 1;
                        if (C20917x0.m98062a(2000L, c21604a) == objM10689f) {
                            return objM10689f;
                        }
                    } else if (i10 == 3) {
                        CustomDialog customDialog = this.f70300a.f70292i;
                        if (customDialog != null) {
                            customDialog.dismiss();
                        }
                        PopTip.show(this.f70300a.getString(R.string.dial_push_fail)).iconError();
                    } else if (i10 == 4) {
                        CustomDialog customDialog2 = this.f70300a.f70292i;
                        if (customDialog2 != null) {
                            customDialog2.dismiss();
                        }
                        PopTip.show(this.f70300a.getString(R.string.badge_error_send_timeout)).iconError();
                    } else if (i10 == 5) {
                        CustomDialog customDialog3 = this.f70300a.f70292i;
                        if (customDialog3 != null) {
                            customDialog3.dismiss();
                        }
                        PopTip.show(this.f70300a.getString(R.string.common_disconnected)).iconError();
                    }
                    return C20221e0.f100007a;
                }
                if (i12 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C17762r.f90892k1.m86958a().m86876f2();
                BTCommandManager.getInstance().command_a2d_getCustomThemeData();
                BTCommandManager.getInstance().command_a2d_getThemeData();
                CustomDialog customDialog4 = this.f70300a.f70292i;
                if (customDialog4 != null) {
                    customDialog4.dismiss();
                }
                PopTip.show(this.f70300a.getString(R.string.dial_push_success)).iconSuccess();
                this.f70300a.finish();
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m67665a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12468c(InterfaceC2014e<? super C12468c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CustomDialActivity.this.new C12468c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12468c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70298h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M84324k0 = CustomDialActivity.this.m67658V().m84324k0();
                a aVar = new a(CustomDialActivity.this);
                this.f70298h = 1;
                if (interfaceC2041k0M84324k0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$observeDeviceShape$1", m71961f = "CustomDialActivity.kt", m71962l = {195}, m71963m = "invokeSuspend")
    public static final class C12469d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70305h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ CustomDialActivity f70307a;

            public a(CustomDialActivity customDialActivity) {
                this.f70307a = customDialActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(EnumC2301x enumC2301x, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70307a.m67664c0(enumC2301x);
                return C20221e0.f100007a;
            }
        }

        public C12469d(InterfaceC2014e<? super C12469d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CustomDialActivity.this.new C12469d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12469d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70305h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<EnumC2301x> interfaceC2041k0M84320g0 = CustomDialActivity.this.m67658V().m84320g0();
                a aVar = new a(CustomDialActivity.this);
                this.f70305h = 1;
                if (interfaceC2041k0M84320g0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$e */
    public static final class C12470e extends AbstractC8517g {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$e$a */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f70309a;

            static {
                int[] iArr = new int[EnumC2301x.values().length];
                try {
                    iArr[EnumC2301x.CIRCLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f70309a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$e$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$onGallery$1$onCropImage$1$1", m71961f = "CustomDialActivity.kt", m71962l = {297}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70310h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CustomDialActivity f70311i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f70312j;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$e$b$a */
            public static final /* synthetic */ class a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f70313a;

                static {
                    int[] iArr = new int[EnumC2301x.values().length];
                    try {
                        iArr[EnumC2301x.CIRCLE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC2301x.RECTANGLE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f70313a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CustomDialActivity customDialActivity, Uri uri, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70311i = customDialActivity;
                this.f70312j = uri;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f70311i, this.f70312j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70310h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    CustomDialActivity customDialActivity = this.f70311i;
                    Uri uri = this.f70312j;
                    this.f70310h = 1;
                    obj = customDialActivity.m67662Z(uri, this);
                    if (obj == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                File file = (File) obj;
                if (file != null) {
                    CustomDialActivity customDialActivity2 = this.f70311i;
                    C15836a.f84054a.m80962q(customDialActivity2.getTAG()).mo80953a("保存的图片路径：" + file.getPath(), new Object[0]);
                    customDialActivity2.m67658V().m84328r0(file.getPath());
                    EnumC2301x value = customDialActivity2.m67658V().m84320g0().getValue();
                    ImageView imageView = customDialActivity2.getMBind().f8705C;
                    imageView.getClass();
                    String path = file.getPath();
                    InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
                    C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(path), imageView);
                    int i11 = value == null ? -1 : a.f70313a[value.ordinal()];
                    if (i11 == -1) {
                        C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
                    } else if (i11 == 1) {
                        C1527h.m8096i(aVarM8114r, new C13290a());
                    } else {
                        if (i11 != 2) {
                            C16666h.m83504a();
                            return null;
                        }
                        C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
                    }
                    interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
                }
                return C20221e0.f100007a;
            }
        }

        public C12470e() {
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: a */
        public void mo10549a(C8511a c8511a) {
            ThemeConfig themeConfig = (ThemeConfig) C21275b0.f103086a.m99172k().m63907f("theme_config", ThemeConfig.class);
            EnumC2301x value = CustomDialActivity.this.m67658V().m84320g0().getValue();
            if (themeConfig != null) {
                c8511a.getClass();
                c8511a.m44858j(true).m44854f(CropImageView.EnumC8503d.ON_TOUCH).m44852d((value == null ? -1 : a.f70309a[value.ordinal()]) == 1 ? CropImageView.EnumC8502c.OVAL : CropImageView.EnumC8502c.RECTANGLE).m44861m(themeConfig.getWidth(), themeConfig.getHeight()).m44850b(themeConfig.getWidth(), themeConfig.getHeight()).m44859k(Bitmap.CompressFormat.PNG).m44860l(100).m44851c(true);
            }
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: d */
        public void mo10550d(Uri uri) {
            if (uri != null) {
                CustomDialActivity customDialActivity = CustomDialActivity.this;
                C20852i.m97865d(C1049q.m5330a(customDialActivity), null, null, new b(customDialActivity, uri, null), 3, null);
            }
        }

        @Override // com.github.gzuliyujiang.imagepicker.AbstractC8517g
        /* JADX INFO: renamed from: f */
        public void mo10551f(Uri uri) {
            Toast.makeText(CustomDialActivity.this, String.valueOf(uri), 0).show();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$saveImageToInternalStorage$2", m71961f = "CustomDialActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C12471f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super File>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70314h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f70316j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12471f(Uri uri, InterfaceC2014e<? super C12471f> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f70316j = uri;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return CustomDialActivity.this.new C12471f(this.f70316j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super File> interfaceC2014e) {
            return ((C12471f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f70314h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                InputStream inputStreamOpenInputStream = CustomDialActivity.this.getContentResolver().openInputStream(this.f70316j);
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                if (bitmapDecodeStream == null) {
                    return null;
                }
                File file = new File(CustomDialActivity.this.getFilesDir(), "my_images");
                if (!file.exists()) {
                    file.mkdirs();
                }
                String strM99174n = C21275b0.f103086a.m99174n("custom_dial_image_path", "");
                if (strM99174n != null) {
                    if (strM99174n.length() <= 0) {
                        strM99174n = null;
                    }
                    if (strM99174n != null) {
                        File file2 = new File(strM99174n);
                        if (!file2.exists() || !C15526s.m79938b(file2.getParentFile(), file)) {
                            file2 = null;
                        }
                        if (file2 != null) {
                            C13431b.m71954a(file2.delete());
                        }
                    }
                }
                CustomDialActivity customDialActivity = CustomDialActivity.this;
                String strM67657U = customDialActivity.m67657U(customDialActivity, this.f70316j);
                File file3 = new File(file, strM67657U);
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                try {
                    Bitmap.CompressFormat compressFormat = C19606c0.m93813F(strM67657U, ".png", true) ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
                    bitmapDecodeStream.compress(compressFormat, compressFormat == Bitmap.CompressFormat.PNG ? 100 : 95, fileOutputStream);
                    fileOutputStream.flush();
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(fileOutputStream, null);
                    bitmapDecodeStream.recycle();
                    return file3;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$g */
    public static final class C12472g extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.dial.CustomDialActivity$showProgress$1$onBind$1", m71961f = "CustomDialActivity.kt", m71962l = {237}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f70318h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ CustomDialActivity f70319i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ProgressBar f70320j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ TextView f70321k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$g$a$a, reason: collision with other inner class name */
            public static final class C21605a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70322a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70323b;

                public C21605a(ProgressBar progressBar, TextView textView) {
                    this.f70322a = progressBar;
                    this.f70323b = textView;
                }

                /* JADX INFO: renamed from: a */
                public final Object m67667a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70322a.setProgress(i10);
                    this.f70323b.setText(i10 + "%");
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m67667a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CustomDialActivity customDialActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70319i = customDialActivity;
                this.f70320j = progressBar;
                this.f70321k = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70319i, this.f70320j, this.f70321k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70318h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Integer> interfaceC2041k0M84323j0 = this.f70319i.m67658V().m84323j0();
                    C21605a c21605a = new C21605a(this.f70320j, this.f70321k);
                    this.f70318h = 1;
                    if (interfaceC2041k0M84323j0.mo1397a(c21605a, this) == objM10689f) {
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

        public C12472g(int i10) {
            super(i10);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            progressBar.setProgress(0);
            textView.setText("0%");
            C20852i.m97865d(C1049q.m5330a(CustomDialActivity.this), null, null, new a(CustomDialActivity.this, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$h */
    public static final class C12473h extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70324f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12473h(ActivityC12919j activityC12919j) {
            super(0);
            this.f70324f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70324f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$i */
    public static final class C12474i extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70325f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12474i(ActivityC12919j activityC12919j) {
            super(0);
            this.f70325f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70325f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.dial.CustomDialActivity$j */
    public static final class C12475j extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70326f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70327g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12475j(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70326f = interfaceC16556a;
            this.f70327g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70326f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70327g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m67647K(CustomDialActivity customDialActivity, View view) {
        if (customDialActivity.f70293j) {
            WaitDialog.show(customDialActivity.getString(R.string.dial_setting_custom));
            C20852i.m97865d(C1049q.m5330a(customDialActivity), null, null, customDialActivity.new C12467b(null), 3, null);
            return;
        }
        String strM84322i0 = customDialActivity.m67658V().m84322i0();
        if (strM84322i0 == null || strM84322i0.length() == 0) {
            PopTip.show(customDialActivity.getString(R.string.dial_default_image_tip)).iconError();
            return;
        }
        customDialActivity.m67655b0();
        customDialActivity.m67658V().m84329u0();
        C20221e0 c20221e0 = C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static void m67648M(CustomDialActivity customDialActivity, View view) {
        EnumC2301x value = customDialActivity.m67658V().m84320g0().getValue();
        ImageView imageView = customDialActivity.getMBind().f8705C;
        imageView.getClass();
        Integer numValueOf = Integer.valueOf(R.mipmap.device_massive_dial);
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(numValueOf), imageView);
        int i10 = value == null ? -1 : C12466a.f70295a[value.ordinal()];
        if (i10 == -1) {
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        } else if (i10 == 1) {
            C1527h.m8096i(aVarM8114r, new C13290a());
        } else {
            if (i10 != 2) {
                C16666h.m83504a();
                return;
            }
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        }
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
        customDialActivity.m67658V().m84328r0(null);
        customDialActivity.f70293j = true;
    }

    /* JADX INFO: renamed from: N */
    public static void m67649N(CustomDialActivity customDialActivity, View view) {
        customDialActivity.m67656T();
    }

    /* JADX INFO: renamed from: O */
    public static void m67650O(CustomDialActivity customDialActivity, List list, boolean z10) {
        list.getClass();
        if (z10) {
            customDialActivity.m67661Y();
        }
    }

    /* JADX INFO: renamed from: b0 */
    private final void m67655b0() {
        this.f70292i = CustomDialog.show(new C12472g(R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: T */
    public final void m67656T() {
        XXPermissions.with(this).permission(Permission.READ_MEDIA_IMAGES, Permission.READ_MEDIA_VISUAL_USER_SELECTED).request(new OnPermissionCallback() { // from class: om.b0
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                CustomDialActivity.m67650O(this.f87311a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: U */
    public final String m67657U(Context context, Uri uri) {
        String type = context.getContentResolver().getType(uri);
        String str = "jpg";
        if (type != null) {
            int iHashCode = type.hashCode();
            if (iHashCode == -1487394660) {
                type.equals("image/jpeg");
            } else if (iHashCode != -1487018032) {
                if (iHashCode == -879258763 && type.equals("image/png")) {
                    str = "png";
                }
            } else if (type.equals("image/webp")) {
                str = "webp";
            }
        }
        return "image_" + System.currentTimeMillis() + "." + str;
    }

    /* JADX INFO: renamed from: V */
    public final C16910c0 m67658V() {
        return (C16910c0) this.f70291h.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m67659W() {
        new C16754g.a().m83885k().getClass();
    }

    /* JADX INFO: renamed from: X */
    public final void m67660X() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12469d(null), 3, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m67661Y() {
        this.f70293j = false;
        C21124d.m98653a().m98665m(this, true, new C12470e());
    }

    /* JADX INFO: renamed from: Z */
    public final Object m67662Z(Uri uri, InterfaceC2014e<? super File> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new C12471f(uri, null), interfaceC2014e);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m67663a0(int i10) {
        this.f70294k = i10;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m67664c0(EnumC2301x enumC2301x) {
        ImageView imageView = getMBind().f8705C;
        imageView.getClass();
        Integer numValueOf = Integer.valueOf(R.mipmap.device_massive_dial);
        InterfaceC16424r interfaceC16424rM82562a = C16402c0.m82562a(imageView.getContext());
        C1525f.a aVarM8114r = C1530k.m8114r(new C1525f.a(imageView.getContext()).m8040b(numValueOf), imageView);
        int i10 = enumC2301x == null ? -1 : C12466a.f70295a[enumC2301x.ordinal()];
        if (i10 == -1) {
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        } else if (i10 == 1) {
            C1527h.m8096i(aVarM8114r, new C13290a());
        } else {
            if (i10 != 2) {
                C16666h.m83504a();
                return;
            }
            C1527h.m8096i(aVarM8114r, new C13291b(C21307o.m99311b(24.0f)));
        }
        interfaceC16424rM82562a.mo82643d(aVarM8114r.m8039a());
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_custom_dial;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.dial_edit);
        string.getClass();
        Toolbar toolbar = getMBind().f8707E.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m67658V().m84327q0(this.f70294k);
        m67658V().m84325n0();
        m67660X();
        getMBind().f8707E.f8958A.setVisibility(0);
        getMBind().f8707E.f8958A.setImageResource(R.mipmap.sure_icon);
        getMBind().f8707E.f8958A.setOnClickListener(new View.OnClickListener() { // from class: om.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomDialActivity.m67647K(this.f87549a, view);
            }
        });
        m67659W();
        getMBind().f8706D.setOnClickListener(new View.OnClickListener() { // from class: om.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomDialActivity.m67649N(this.f87551a, view);
            }
        });
        getMBind().f8704B.setOnClickListener(new View.OnClickListener() { // from class: om.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomDialActivity.m67648M(this.f87308a, view);
            }
        });
        byte[] bArrM99168c = C21275b0.f103086a.m99168c("function_bytes", new byte[0]);
        C21328y0.a aVar = C21328y0.f103277a;
        bArrM99168c.getClass();
        if (aVar.m99412h(bArrM99168c, 26) == 1) {
            getMBind().f8704B.setVisibility(8);
        } else {
            getMBind().f8704B.setVisibility(0);
        }
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12468c(null), 3, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        C21124d.m98653a().m98657e(this, i10, i11, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i10, strArr, iArr);
        C21124d.m98653a().m98660h(this, i10, strArr, iArr);
    }
}
