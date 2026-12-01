package com.baidu.navisdk.cmdrequest;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C4526b {

    /* JADX INFO: renamed from: b */
    private C4536g f21708b;

    /* JADX INFO: renamed from: c */
    private final d f21709c = new a();

    /* JADX INFO: renamed from: a */
    private final f f21707a = new f("msgqueue");

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$a */
    public class a implements d {
        public a() {
        }

        @Override // com.baidu.navisdk.cmdrequest.C4526b.d
        /* JADX INFO: renamed from: a */
        public void mo20065a(C4538i c4538i, C4535f c4535f) {
            Handler handler;
            Handler handler2;
            if (c4535f.m20093a()) {
                if (c4538i != null && !c4538i.f21749f && (handler2 = c4538i.f21748e) != null) {
                    Message messageObtainMessage = handler2.obtainMessage(c4538i.f21750g);
                    messageObtainMessage.arg1 = 0;
                    messageObtainMessage.obj = new C4539j(c4538i, null);
                    messageObtainMessage.sendToTarget();
                    c4538i.f21749f = true;
                }
            } else if (c4538i != null && !c4538i.f21749f && (handler = c4538i.f21748e) != null) {
                Message messageObtainMessage2 = handler.obtainMessage(c4538i.f21750g);
                messageObtainMessage2.arg1 = c4535f.f21740a;
                messageObtainMessage2.obj = new C4539j(c4538i, null);
                messageObtainMessage2.sendToTarget();
                c4538i.f21749f = true;
            }
            C4526b.this.f21707a.m20071b(c4538i);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$b */
    public class b implements Callable<C4535f> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4538i f21711a;

        public b(C4538i c4538i) {
            this.f21711a = c4538i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public C4535f call() throws Exception {
            C4538i c4538i = this.f21711a;
            C4535f c4535fM20058a = C4526b.m20058a(c4538i, c4538i.f21744a);
            C4538i c4538i2 = this.f21711a;
            c4538i2.f21755l.mo20065a(c4538i2, c4535fM20058a);
            return c4535fM20058a;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo20065a(C4538i c4538i, C4535f c4535f);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        private static final C4526b f21714a = new C4526b();
    }

    /* JADX INFO: renamed from: a */
    public static C4535f m20059a(C4538i c4538i, String str, C4536g c4536g) throws Exception {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("CommandCenter", "doTask() --> start, reqdata = " + c4538i + ", cmd = " + str + ", dispatcher = " + c4536g);
        }
        new C4535f();
        c4536g.m20097a(str);
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static Callable<C4535f> m20062b(C4538i c4538i) {
        return new b(c4538i);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$c */
    public class c implements Callable<C4535f> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4538i f21712a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4536g f21713b;

        public c(C4538i c4538i, C4536g c4536g) {
            this.f21712a = c4538i;
            this.f21713b = c4536g;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public C4535f call() throws Exception {
            C4538i c4538i = this.f21712a;
            C4526b.m20059a(c4538i, c4538i.f21744a, this.f21713b);
            throw null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ C4535f call() throws Exception {
            call();
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4526b m20057a() {
        return e.f21714a;
    }

    /* JADX INFO: renamed from: a */
    public int m20064a(C4538i c4538i) {
        c4538i.f21755l = this.f21709c;
        this.f21707a.m20070a(c4538i);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public int m20063a(int i10) {
        this.f21707a.m20068a(i10);
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static C4535f m20058a(C4538i c4538i, String str) throws Exception {
        C4535f c4535f = new C4535f();
        AbstractC4525a abstractC4525aM20084a = C4534e.m20084a(c4538i);
        if (abstractC4525aM20084a != null) {
            return abstractC4525aM20084a.m20053a(c4538i);
        }
        c4535f.m20090a(-9999);
        return c4535f;
    }

    /* JADX INFO: renamed from: a */
    public static Callable<C4535f> m20060a(C4538i c4538i, C4536g c4536g) {
        return new c(c4538i, c4536g);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f */
    public class f extends HandlerThread {

        /* JADX INFO: renamed from: a */
        private final Map<C4538i, Future<C4535f>> f21715a;

        /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4538i f21717a;

            /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f$a$a, reason: collision with other inner class name */
            public class C21512a extends AbstractC7421f<Callable<C4535f>, C4535f> {
                public C21512a(a aVar, String str, Callable callable) {
                    super(str, callable);
                }

                @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
                public C4535f execute() {
                    try {
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("CommandCenter", "addRequest --> start request data!");
                        }
                        C4535f c4535f = (C4535f) ((Callable) this.inData).call();
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("CommandCenter", "addRequest --> result = " + c4535f);
                            LogUtil.m37974e("CommandCenter", "addRequest --> end request data!");
                        }
                        return c4535f;
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        return null;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, C4538i c4538i) {
                super(str, str2);
                this.f21717a = c4538i;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CommandCenter", "addRequest --> submit request task to queue!");
                    LogUtil.m37974e("CommandCenter", "addRequest --> reqdata = " + this.f21717a);
                }
                C4536g c4536g = C4526b.this.f21708b;
                C4538i c4538i = this.f21717a;
                Callable<C4535f> callableM20060a = c4536g != null ? C4526b.m20060a(c4538i, C4526b.this.f21708b) : C4526b.m20062b(c4538i);
                if (callableM20060a == null) {
                    return null;
                }
                try {
                    f.this.f21715a.put(this.f21717a, C7418c.m39119a().mo18731a((AbstractCallableC7422g) new C21512a(this, "CommandCenter", callableM20060a), new C7420e(99, 0)));
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f$b */
        public class b extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4538i f21719a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2, C4538i c4538i) {
                super(str, str2);
                this.f21719a = c4538i;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                Handler handler;
                Handler handler2;
                Handler handler3;
                Handler handler4;
                Handler handler5;
                Handler handler6;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CommandCenter", "addRequest --> cancel request task from queue!");
                }
                Future future = (Future) f.this.f21715a.remove(this.f21719a);
                if (future == null) {
                    return null;
                }
                future.cancel(true);
                C4535f c4535f = new C4535f();
                try {
                    try {
                        try {
                            C4535f c4535f2 = (C4535f) future.get();
                            C4538i c4538i = this.f21719a;
                            if (c4538i != null && !c4538i.f21749f && (handler6 = c4538i.f21748e) != null) {
                                Message messageObtainMessage = handler6.obtainMessage(c4538i.f21750g);
                                if (c4535f2 != null) {
                                    messageObtainMessage.arg1 = c4535f2.f21740a;
                                } else {
                                    messageObtainMessage.arg1 = 4;
                                }
                                messageObtainMessage.obj = new C4539j(this.f21719a, null);
                                messageObtainMessage.sendToTarget();
                                this.f21719a.f21749f = true;
                            }
                        } catch (InterruptedException e10) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task interrupted because timeout, reqdata=" + this.f21719a);
                            c4535f.m20095b(2);
                            if (LogUtil.LOGGABLE) {
                                e10.printStackTrace();
                            }
                            C4538i c4538i2 = this.f21719a;
                            if (c4538i2 != null && !c4538i2.f21749f && (handler4 = c4538i2.f21748e) != null) {
                                Message messageObtainMessage2 = handler4.obtainMessage(c4538i2.f21750g);
                                messageObtainMessage2.arg1 = c4535f.f21740a;
                                messageObtainMessage2.obj = new C4539j(this.f21719a, null);
                                messageObtainMessage2.sendToTarget();
                                this.f21719a.f21749f = true;
                            }
                        } catch (Exception e11) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task Exception, reqdata=" + this.f21719a);
                            c4535f.m20091a(-9999, "Exception:reqdata=" + this.f21719a);
                            if (LogUtil.LOGGABLE) {
                                e11.printStackTrace();
                            }
                            C4538i c4538i3 = this.f21719a;
                            if (c4538i3 != null && !c4538i3.f21749f && (handler3 = c4538i3.f21748e) != null) {
                                Message messageObtainMessage3 = handler3.obtainMessage(c4538i3.f21750g);
                                messageObtainMessage3.arg1 = c4535f.f21740a;
                                messageObtainMessage3.obj = new C4539j(this.f21719a, null);
                                messageObtainMessage3.sendToTarget();
                                this.f21719a.f21749f = true;
                            }
                        }
                    } catch (CancellationException e12) {
                        LogUtil.m37974e(AbstractCallableC7422g.TAG, "task cancelled because timeout,reqdata=" + this.f21719a);
                        c4535f.m20095b(2);
                        if (LogUtil.LOGGABLE) {
                            e12.printStackTrace();
                        }
                        C4538i c4538i4 = this.f21719a;
                        if (c4538i4 != null && !c4538i4.f21749f && (handler2 = c4538i4.f21748e) != null) {
                            Message messageObtainMessage4 = handler2.obtainMessage(c4538i4.f21750g);
                            messageObtainMessage4.arg1 = c4535f.f21740a;
                            messageObtainMessage4.obj = new C4539j(this.f21719a, null);
                            messageObtainMessage4.sendToTarget();
                            this.f21719a.f21749f = true;
                        }
                    } catch (ExecutionException e13) {
                        LogUtil.m37974e(AbstractCallableC7422g.TAG, "task ExecutionException, reqdata=" + this.f21719a);
                        c4535f.m20091a(-9999, "Exception:reqdata=" + this.f21719a);
                        if (LogUtil.LOGGABLE) {
                            e13.printStackTrace();
                        }
                        C4538i c4538i5 = this.f21719a;
                        if (c4538i5 != null && !c4538i5.f21749f && (handler = c4538i5.f21748e) != null) {
                            Message messageObtainMessage5 = handler.obtainMessage(c4538i5.f21750g);
                            messageObtainMessage5.arg1 = c4535f.f21740a;
                            messageObtainMessage5.obj = new C4539j(this.f21719a, null);
                            messageObtainMessage5.sendToTarget();
                            this.f21719a.f21749f = true;
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    C4538i c4538i6 = this.f21719a;
                    if (c4538i6 != null && !c4538i6.f21749f && (handler5 = c4538i6.f21748e) != null) {
                        Message messageObtainMessage6 = handler5.obtainMessage(c4538i6.f21750g);
                        messageObtainMessage6.arg1 = c4535f.f21740a;
                        messageObtainMessage6.obj = new C4539j(this.f21719a, null);
                        messageObtainMessage6.sendToTarget();
                        this.f21719a.f21749f = true;
                    }
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f$c */
        public class c extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f21721a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, int i10) {
                super(str, str2);
                this.f21721a = i10;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                Handler handler;
                Handler handler2;
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CommandCenter", "cancelRequestInSubSystem --> cancel request task from queue!");
                }
                Iterator it = f.this.f21715a.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return null;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Future future = (Future) entry.getValue();
                    C4538i c4538i = (C4538i) entry.getKey();
                    if (c4538i.f21746c == this.f21721a) {
                        it.remove();
                        future.cancel(true);
                        C4535f c4535f = new C4535f();
                        try {
                            C4535f c4535f2 = (C4535f) future.get();
                            if (!c4538i.f21749f && (handler2 = c4538i.f21748e) != null) {
                                Message messageObtainMessage = handler2.obtainMessage(ComplexPt.TEN_THOUSAND);
                                messageObtainMessage.arg1 = c4535f2.f21740a;
                                messageObtainMessage.obj = new C4539j(c4538i, null);
                                messageObtainMessage.sendToTarget();
                                c4538i.f21749f = true;
                            }
                        } catch (InterruptedException unused) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task interrupted because cancel, reqdata=" + c4538i);
                            c4535f.m20090a(-3);
                            if (c4538i.f21749f || handler == null) {
                            }
                        } catch (ExecutionException unused2) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task ExecutionException,reqdata=" + c4538i);
                            c4535f.m20091a(-9999, "Exception:reqdata=" + c4538i);
                            if (c4538i.f21749f || handler == null) {
                            }
                        } catch (CancellationException unused3) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task cancelled because cancel, reqdata=" + c4538i);
                            c4535f.m20090a(-3);
                            if (c4538i.f21749f || handler == null) {
                            }
                        } catch (Exception e10) {
                            LogUtil.m37974e(AbstractCallableC7422g.TAG, "task Exception,reqdata=" + c4538i);
                            c4535f.m20091a(-9999, "Exception:" + e10);
                            if (c4538i.f21749f || handler == null) {
                            }
                        } finally {
                            if (!c4538i.f21749f && (handler = c4538i.f21748e) != null) {
                                Message messageObtainMessage2 = handler.obtainMessage(ComplexPt.TEN_THOUSAND);
                                messageObtainMessage2.arg1 = c4535f.f21740a;
                                messageObtainMessage2.obj = new C4539j(c4538i, null);
                                messageObtainMessage2.sendToTarget();
                                c4538i.f21749f = true;
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.b$f$d */
        public class d extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4538i f21723a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, C4538i c4538i) {
                super(str, str2);
                this.f21723a = c4538i;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e("CommandCenter", "removeRequest --> remove request task from queue, reqdata = " + this.f21723a);
                }
                f.this.f21715a.remove(this.f21723a);
                return null;
            }
        }

        public f(String str) {
            super(str);
            this.f21715a = Collections.synchronizedMap(new HashMap());
            start();
        }

        /* JADX INFO: renamed from: a */
        public void m20070a(C4538i c4538i) {
            LogUtil.m37974e("CommandCenter", "task added to request queue,reqdata=" + c4538i.toString());
            int i10 = c4538i.f21746c;
            if (i10 != 5 && i10 != 4 && i10 != 7) {
                m20068a(i10);
            }
            C7418c.m39119a().mo18734b(new a("CommandCenter2", null, c4538i), new C7420e(200, 0));
            C7418c.m39119a().mo39127c(new b("CommandCenter3", null, c4538i), new C7420e(200, 0), c4538i.f21751h);
        }

        /* JADX INFO: renamed from: b */
        public void m20071b(C4538i c4538i) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CommandCenter", "removeRequest() --> reqdata = " + c4538i);
            }
            C7418c.m39119a().mo18734b(new d("CommandCenter2", null, c4538i), new C7420e(200, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m20068a(int i10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CommandCenter", "cancelRequestInSubSystem() --> subsystem = " + i10);
            }
            C7418c.m39119a().mo18734b(new c("CommandCenter2", null, i10), new C7420e(200, 0));
        }
    }
}
