package com.zijun.zrun.p266ui.mine.log;

import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.DialogInterfaceC0508c;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.lifecycle.C1049q;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ao.C1301a;
import bm.AbstractC1911u1;
import bo.InterfaceC2014e;
import cm.C2279n0;
import co.C2524c;
import com.artillery.wechat.WeChatHelper;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.mine.log.LogSettingActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p421jl.C15017q;
import p421jl.C15066z3;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20771a0;
import p765yn.C20804s;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21295i;
import p789zl.C21319u;
import th.C18887c;

/* JADX INFO: loaded from: classes5.dex */
public final class LogSettingActivity extends AbstractActivityC12349a<AbstractC1911u1> {

    /* JADX INFO: renamed from: h */
    public C18887c f72107h;

    /* JADX INFO: renamed from: i */
    public C21319u f72108i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$clearAllLogFiles$1", m71961f = "LogSettingActivity.kt", m71962l = {282}, m71963m = "invokeSuspend")
    public static final class C12776a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72109h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$clearAllLogFiles$1$success$1", m71961f = "LogSettingActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72111h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LogSettingActivity f72112i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LogSettingActivity logSettingActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72112i = logSettingActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72112i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72111h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C21319u c21319u = this.f72112i.f72108i;
                if (c21319u == null) {
                    C15526s.m79949m("fileLogTree");
                    c21319u = null;
                }
                return C13431b.m71954a(c21319u.m99368z());
            }
        }

        public C12776a(InterfaceC2014e<? super C12776a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LogSettingActivity.this.new C12776a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12776a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72109h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(LogSettingActivity.this, null);
                    this.f72109h = 1;
                    obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LogSettingActivity logSettingActivity = LogSettingActivity.this;
                if (zBooleanValue) {
                    String string = logSettingActivity.getString(R.string.clear_all_log_files_success);
                    string.getClass();
                    logSettingActivity.m69080j0(string);
                    LogSettingActivity.this.m69084e0();
                } else {
                    String string2 = logSettingActivity.getString(R.string.clear_all_log_files_failed);
                    string2.getClass();
                    logSettingActivity.m69080j0(string2);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(LogSettingActivity.this.getTAG()).mo80955c(e10, "清空日志文件失败", new Object[0]);
                LogSettingActivity logSettingActivity2 = LogSettingActivity.this;
                String string3 = logSettingActivity2.getString(R.string.clear_all_log_files_failed);
                string3.getClass();
                logSettingActivity2.m69080j0(string3);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$createNewLogFileOnEnable$1", m71961f = "LogSettingActivity.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
    public static final class C12777b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72113h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$createNewLogFileOnEnable$1$success$1", m71961f = "LogSettingActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Boolean>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72115h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LogSettingActivity f72116i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LogSettingActivity logSettingActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72116i = logSettingActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72116i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Boolean> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72115h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C21319u c21319u = this.f72116i.f72108i;
                if (c21319u == null) {
                    C15526s.m79949m("fileLogTree");
                    c21319u = null;
                }
                return C13431b.m71954a(c21319u.m99357A());
            }
        }

        public C12777b(InterfaceC2014e<? super C12777b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LogSettingActivity.this.new C12777b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12777b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72113h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(LogSettingActivity.this, null);
                    this.f72113h = 1;
                    obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LogSettingActivity logSettingActivity = LogSettingActivity.this;
                if (zBooleanValue) {
                    logSettingActivity.m69080j0("新日志文件已创建");
                    LogSettingActivity.this.m69084e0();
                } else {
                    logSettingActivity.m69080j0("创建日志文件失败");
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(LogSettingActivity.this.getTAG()).mo80955c(e10, "创建日志文件失败", new Object[0]);
                LogSettingActivity.this.m69080j0("创建日志文件失败: " + e10.getMessage());
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$loadLogFiles$1", m71961f = "LogSettingActivity.kt", m71962l = {146}, m71963m = "invokeSuspend")
    public static final class C12778c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72117h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$loadLogFiles$1$logFiles$1", m71961f = "LogSettingActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends File>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72119h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LogSettingActivity f72120i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21664a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return C1301a.m6936a(Long.valueOf(((File) t11).lastModified()), Long.valueOf(((File) t10).lastModified()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LogSettingActivity logSettingActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72120i = logSettingActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72120i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends File>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72119h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C21319u c21319u = this.f72120i.f72108i;
                if (c21319u == null) {
                    C15526s.m79949m("fileLogTree");
                    c21319u = null;
                }
                return C20771a0.m97555u0(c21319u.m99360D(), new C21664a());
            }
        }

        public C12778c(InterfaceC2014e<? super C12778c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LogSettingActivity.this.new C12778c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12778c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72117h;
            C18887c c18887c = null;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(LogSettingActivity.this, null);
                    this.f72117h = 1;
                    obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
                List<C2279n0> listM9528c = C2279n0.f10224f.m9528c((List) obj);
                C18887c c18887c2 = LogSettingActivity.this.f72107h;
                if (c18887c2 == null) {
                    C15526s.m79949m("logFileAdapter");
                } else {
                    c18887c = c18887c2;
                }
                c18887c.m6358c(listM9528c);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(LogSettingActivity.this.getTAG()).mo80955c(e10, "加载日志文件失败", new Object[0]);
                LogSettingActivity.this.m69080j0("加载日志文件失败: " + e10.getMessage());
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$shareAllLogFiles$1", m71961f = "LogSettingActivity.kt", m71962l = {218}, m71963m = "invokeSuspend")
    public static final class C12779d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72121h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.mine.log.LogSettingActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.mine.log.LogSettingActivity$shareAllLogFiles$1$logFiles$1", m71961f = "LogSettingActivity.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends File>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72123h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LogSettingActivity f72124i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LogSettingActivity logSettingActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72124i = logSettingActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72124i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends File>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f72123h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C21319u c21319u = this.f72124i.f72108i;
                if (c21319u == null) {
                    C15526s.m79949m("fileLogTree");
                    c21319u = null;
                }
                return c21319u.m99360D();
            }
        }

        public C12779d(InterfaceC2014e<? super C12779d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LogSettingActivity.this.new C12779d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12779d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72121h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                    a aVar = new a(LogSettingActivity.this, null);
                    this.f72121h = 1;
                    obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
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
                List list = (List) obj;
                if (list.isEmpty()) {
                    LogSettingActivity.this.m69080j0("没有找到日志文件");
                    return C20221e0.f100007a;
                }
                List list2 = list;
                LogSettingActivity logSettingActivity = LogSettingActivity.this;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(FileProvider.getUriForFile(logSettingActivity, logSettingActivity.getPackageName() + ".fileprovider", (File) it.next()));
                }
                Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
                intent.setType("*/*");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(arrayList));
                intent.putExtra("android.intent.extra.SUBJECT", "EchoEye日志文件包 (" + list.size() + "个文件)");
                intent.putExtra("android.intent.extra.TEXT", "来自EchoEye的所有日志文件，共" + list.size() + "个文件");
                intent.addFlags(1);
                intent.addFlags(268435456);
                Intent intentCreateChooser = Intent.createChooser(intent, "选择分享方式");
                ComponentName componentNameResolveActivity = intentCreateChooser.resolveActivity(LogSettingActivity.this.getPackageManager());
                LogSettingActivity logSettingActivity2 = LogSettingActivity.this;
                if (componentNameResolveActivity != null) {
                    logSettingActivity2.startActivity(intentCreateChooser);
                } else {
                    logSettingActivity2.m69080j0("未找到可以分享文件的应用");
                }
                return C20221e0.f100007a;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(LogSettingActivity.this.getTAG()).mo80955c(e10, "分享所有日志文件失败", new Object[0]);
                LogSettingActivity.this.m69080j0("分享失败: " + e10.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69064K(LogSettingActivity logSettingActivity, View view) {
        logSettingActivity.m69085f0();
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m69065M(LogSettingActivity logSettingActivity, Throwable th2) {
        th2.getClass();
        WaitDialog.dismiss();
        C15836a.f84054a.m80962q(logSettingActivity.getTAG()).mo80954b("导出 SDK 日志失败: " + th2.getMessage(), new Object[0]);
        logSettingActivity.m69080j0("导出 SDK 日志失败: " + th2.getMessage());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static void m69066N(LogSettingActivity logSettingActivity, View view) {
        logSettingActivity.m69088i0();
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m69067O(LogSettingActivity logSettingActivity, C2279n0 c2279n0) {
        c2279n0.getClass();
        logSettingActivity.m69087h0(c2279n0.m9519a());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m69068P(LogSettingActivity logSettingActivity, DialogInterface dialogInterface, int i10) {
        logSettingActivity.m69081a0();
    }

    /* JADX INFO: renamed from: Q */
    public static void m69069Q(LogSettingActivity logSettingActivity, View view) {
        logSettingActivity.m69086g0();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m69070R(LogSettingActivity logSettingActivity, C2279n0 c2279n0) {
        c2279n0.getClass();
        logSettingActivity.m69080j0("点击了文件: " + c2279n0.m9523e());
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: S */
    public static void m69071S(LogSettingActivity logSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        C15017q.m77577e(logSettingActivity, z10);
        logSettingActivity.m69080j0("WhatsApp env -> " + C15017q.m77575c(logSettingActivity));
        C15066z3.m77936p1().m77961B2();
    }

    /* JADX INFO: renamed from: T */
    public static C20221e0 m69072T(Uri uri) {
        uri.getClass();
        WaitDialog.dismiss();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: U */
    public static void m69073U(LogSettingActivity logSettingActivity, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        if (!z10) {
            C15836a.f84054a.m80962q(logSettingActivity.getTAG()).mo80953a("日志已关闭", new Object[0]);
            C21275b0.f103086a.m99175p("log_to_file_enabled", Boolean.FALSE);
            return;
        }
        logSettingActivity.m69082b0();
        C21275b0.f103086a.m99175p("log_to_file_enabled", Boolean.TRUE);
        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(logSettingActivity.getTAG());
        C21319u c21319u = logSettingActivity.f72108i;
        if (c21319u == null) {
            C15526s.m79949m("fileLogTree");
            c21319u = null;
        }
        bVarM80962q.mo80953a("日志已启用，当前大小：" + c21319u.m99362F(), new Object[0]);
    }

    /* JADX INFO: renamed from: V */
    public static void m69074V(CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        C21275b0.f103086a.m99175p("test_mode", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c0 */
    private final void m69079c0() {
        this.f72107h = new C18887c(new InterfaceC16567l() { // from class: gn.h
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return LogSettingActivity.m69070R(this.f77654a, (C2279n0) obj);
            }
        }, new InterfaceC16567l() { // from class: gn.i
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return LogSettingActivity.m69067O(this.f77655a, (C2279n0) obj);
            }
        });
        RecyclerView recyclerView = getMBind().f8831C;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        C18887c c18887c = this.f72107h;
        if (c18887c == null) {
            C15526s.m79949m("logFileAdapter");
            c18887c = null;
        }
        recyclerView.setAdapter(c18887c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final void m69080j0(String str) {
        Toast.makeText(this, str, 0).show();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m69081a0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12776a(null), 3, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m69082b0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12777b(null), 3, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m69083d0() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        boolean zM99167a = c21275b0.m99167a("log_to_file_enabled", false);
        boolean zM99167a2 = c21275b0.m99167a("test_mode", false);
        getMBind().f8830B.setChecked(zM99167a);
        getMBind().f8834F.setChecked(zM99167a2);
        getMBind().f8830B.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: gn.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                LogSettingActivity.m69073U(this.f77649a, compoundButton, z10);
            }
        });
        getMBind().f8834F.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: gn.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                LogSettingActivity.m69074V(compoundButton, z10);
            }
        });
        if (C21295i.f103124a.m99218d()) {
            getMBind().f8837I.setChecked(C15017q.m77576d(this));
            getMBind().f8837I.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: gn.d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    LogSettingActivity.m69071S(this.f77650a, compoundButton, z10);
                }
            });
        } else {
            getMBind().f8836H.setVisibility(8);
        }
        getMBind().f8832D.setOnClickListener(new View.OnClickListener() { // from class: gn.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogSettingActivity.m69064K(this.f77651a, view);
            }
        });
        getMBind().f8833E.setOnClickListener(new View.OnClickListener() { // from class: gn.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogSettingActivity.m69069Q(this.f77652a, view);
            }
        });
        getMBind().f8829A.setOnClickListener(new View.OnClickListener() { // from class: gn.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LogSettingActivity.m69066N(this.f77653a, view);
            }
        });
    }

    /* JADX INFO: renamed from: e0 */
    public final void m69084e0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12778c(null), 3, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m69085f0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12779d(null), 3, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m69086g0() {
        try {
            WaitDialog.show("正在导出 SDK 日志...");
            try {
                WeChatHelper.exportLogs$default(WeChatHelper.Companion.get(), this, null, new InterfaceC16567l() { // from class: gn.k
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return LogSettingActivity.m69065M(this.f77657a, (Throwable) obj);
                    }
                }, new InterfaceC16567l() { // from class: gn.b
                    @Override // no.InterfaceC16567l
                    public final Object invoke(Object obj) {
                        return LogSettingActivity.m69072T((Uri) obj);
                    }
                }, 2, null);
            } catch (Exception e10) {
                e = e10;
                WaitDialog.dismiss();
                C15836a.f84054a.m80962q(getTAG()).mo80955c(e, "导出 SDK 日志异常", new Object[0]);
                m69080j0("导出 SDK 日志失败: " + e.getMessage());
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_log_setting;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m69087h0(File file) {
        try {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.putExtra("android.intent.extra.SUBJECT", "日志文件: " + file.getName());
            intent.putExtra("android.intent.extra.TEXT", "来自EchoEye的日志文件");
            intent.addFlags(1);
            intent.addFlags(268435456);
            Intent intentCreateChooser = Intent.createChooser(intent, "选择分享方式");
            if (intentCreateChooser.resolveActivity(getPackageManager()) != null) {
                startActivity(intentCreateChooser);
            } else {
                m69080j0("未找到可以分享文件的应用");
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "分享单个日志文件失败", new Object[0]);
            m69080j0("分享失败: " + e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m69088i0() {
        new DialogInterfaceC0508c.a(this).setTitle(getString(R.string.clear_all_log_files)).m1952d(getString(R.string.clear_all_log_files_confirm)).m1955g(getString(R.string.common_confirm), new DialogInterface.OnClickListener() { // from class: gn.j
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                LogSettingActivity.m69068P(this.f77656a, dialogInterface, i10);
            }
        }).m1953e(getString(R.string.common_cancel), null).m1957i();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        this.f72108i = C21319u.f103245l.m99369a(this);
        String string = getString(R.string.log_setting_title);
        string.getClass();
        Toolbar toolbar = getMBind().f8835G.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m69083d0();
        m69079c0();
        m69084e0();
    }
}
