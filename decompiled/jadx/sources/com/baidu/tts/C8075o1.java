package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.client.model.BasicHandler;
import com.baidu.tts.client.model.Conditions;
import com.baidu.tts.client.model.DownloadHandler;
import com.baidu.tts.client.model.ModelBags;
import com.baidu.tts.client.model.ModelFileBags;
import com.baidu.tts.tools.DataTool;
import com.baidu.tts.tools.StringTool;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.tts.o1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8075o1 implements InterfaceC8039i3 {

    /* JADX INFO: renamed from: e */
    public static volatile C8075o1 f39054e;

    /* JADX INFO: renamed from: a */
    public C8065m3 f39055a;

    /* JADX INFO: renamed from: b */
    public C7982a2 f39056b = C7982a2.m42838a();

    /* JADX INFO: renamed from: c */
    public C8098s1 f39057c = new C8098s1();

    /* JADX INFO: renamed from: d */
    public ExecutorService f39058d;

    /* JADX INFO: renamed from: com.baidu.tts.o1$a */
    public class a implements Callable<C8063m1> {

        /* JADX INFO: renamed from: a */
        public DownloadHandler f39059a;

        public a(DownloadHandler downloadHandler) {
            this.f39059a = downloadHandler;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00ad A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x00b8 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x00e1 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x00eb A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x0168 A[Catch: Exception -> 0x002b, TRY_LEAVE, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0194  */
        /* JADX WARN: Code duplicated, block: B:47:0x01ba A[Catch: Exception -> 0x002b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:53:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:63:0x0210 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0231 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0259 A[Catch: Exception -> 0x002b, TryCatch #1 {Exception -> 0x002b, blocks: (B:3:0x0021, B:5:0x0027, B:8:0x002e, B:10:0x0037, B:12:0x0062, B:15:0x0069, B:16:0x006d, B:17:0x0096, B:19:0x00ad, B:20:0x00b2, B:22:0x00b8, B:23:0x00e1, B:24:0x00e5, B:26:0x00eb, B:28:0x0101, B:30:0x0119, B:33:0x0120, B:34:0x012d, B:35:0x015b, B:37:0x0168, B:40:0x0196, B:41:0x019a, B:47:0x01ba, B:66:0x021f, B:69:0x0231, B:61:0x020a, B:63:0x0210, B:71:0x0259, B:72:0x0266, B:74:0x026b, B:76:0x0271), top: B:82:0x0021 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x00e5 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x01ac A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x0230 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x019a A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x00b8, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:37:0x0168, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:69:0x0231, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r0v13, types: [com.baidu.tts.aop.tts.TtsError] */
        /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r2v2, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r6v2, types: [com.baidu.tts.d2, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v5, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r9v1, types: [com.baidu.tts.client.model.DownloadHandler, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r9v23, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r9v25, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r9v27, types: [com.baidu.tts.client.model.DownloadHandler] */
        /* JADX WARN: Type inference failed for: r9v33, types: [com.baidu.tts.client.model.DownloadHandler] */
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
        @Override // java.util.concurrent.Callable
        public C8063m1 call() throws Exception {
            HashSet<String> hashSet;
            Set<String> setM42880a;
            Iterator it;
            ?? r12;
            String str;
            C7989b2 c7989b2M42901a;
            CopyOnWriteArraySet<String> copyOnWriteArraySet;
            boolean zM42850a;
            String str2;
            int i10;
            C8063m1 c8063m1;
            Iterator it2;
            C8104t1 c8104t1;
            C7996c2 c7996c2M42902b;
            ModelFileBags modelFileBags;
            C8063m1 c8063m2 = new C8063m1();
            C8009e1 c8009e1 = C8075o1.this.f39055a.f39023b;
            String modelId = this.f39059a.getModelId();
            ?? M42842c = C8075o1.this.f39056b.m42842c(modelId);
            C8063m1 c8063m3 = null;
            try {
                ?? r10 = this.f39059a;
                CopyOnWriteArraySet copyOnWriteArraySet2 = M42842c.f38681g;
                if (copyOnWriteArraySet2 != null) {
                    copyOnWriteArraySet2.add(r10);
                }
                r10.updateStart(M42842c);
                if (M42842c.m42883a(c8009e1)) {
                    hashSet = new HashSet();
                    hashSet.add(M42842c.f38676b);
                    hashSet.add(M42842c.f38677c);
                    if (!StringTool.isEmpty(M42842c.f38678d)) {
                        hashSet.add(M42842c.f38678d);
                    }
                    if (DataTool.isSetEmpty(hashSet)) {
                        TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39343K0);
                        ttsErrorM42860a.setCode(0);
                        ttsErrorM42860a.setMessage("modelId=" + modelId);
                        ttsErrorM42860a.setThrowable(null);
                        ?? r11 = this.f39059a;
                        r11.updateFinish(M42842c, ttsErrorM42860a);
                        M42842c.m42881a(r11);
                    } else {
                        for (String str3 : hashSet) {
                            c7996c2M42902b = C8075o1.this.f39056b.f38508a.m42902b(str3);
                            if (!c7996c2M42902b.m42857a(c8009e1)) {
                                HashSet hashSet2 = new HashSet();
                                hashSet2.add(str3);
                                modelFileBags = C8075o1.this.f39055a.m42996a(hashSet2).get();
                                if (modelFileBags != null) {
                                    modelFileBags.generateAbsPath(C8075o1.this.f39055a.f39022a);
                                    c7996c2M42902b.m42856a(modelFileBags, c8009e1);
                                }
                                TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39351O0);
                                ttsErrorM42860a2.setCode(0);
                                ttsErrorM42860a2.setMessage("fileId=" + str3);
                                ttsErrorM42860a2.setThrowable(null);
                                ?? r13 = this.f39059a;
                                r13.updateFinish(M42842c, ttsErrorM42860a2);
                                M42842c.m42881a(r13);
                            }
                        }
                        M42842c.m42884b();
                        setM42880a = M42842c.m42880a();
                        if (DataTool.isSetEmpty(setM42880a)) {
                            TtsError ttsErrorM42860a3 = C7997c3.m42859a().m42860a(EnumC8131x2.f39345L0);
                            ttsErrorM42860a3.setCode(0);
                            ttsErrorM42860a3.setMessage("modelId=" + modelId);
                            ttsErrorM42860a3.setThrowable(null);
                            ?? r14 = this.f39059a;
                            r14.updateFinish(M42842c, ttsErrorM42860a3);
                            M42842c.m42881a(r14);
                        } else {
                            it = ((HashSet) setM42880a).iterator();
                            while (it.hasNext()) {
                                str = (String) it.next();
                                if (StringTool.isEmpty(str)) {
                                    c7989b2M42901a = C8075o1.this.f39056b.f38508a.m42901a(str);
                                    copyOnWriteArraySet = c7989b2M42901a.f38547h;
                                    if (copyOnWriteArraySet != null) {
                                        copyOnWriteArraySet.add(modelId);
                                    }
                                    zM42850a = c7989b2M42901a.m42850a(c8009e1);
                                    str2 = c7989b2M42901a.f38545f;
                                    LoggerProxy.m42870d("Downloader", "isNeedDownload=" + zM42850a + "--fileId=" + str2);
                                    i10 = c7989b2M42901a.f38543d;
                                    if (zM42850a) {
                                        if (i10 != 7) {
                                            c8063m1 = c8063m3;
                                            it2 = it;
                                        } else {
                                            c8063m1 = c8063m3;
                                            it2 = it;
                                            if (c7989b2M42901a.f38541b >= Long.parseLong(C8010e2.m42900a().m42902b(c7989b2M42901a.f38545f).m42858b())) {
                                                new File(c7989b2M42901a.f38540a).delete();
                                            }
                                        }
                                        c8104t1 = new C8104t1();
                                        c8104t1.f39256a = c7989b2M42901a;
                                        if (Thread.currentThread().isInterrupted()) {
                                            return c8063m1;
                                        }
                                        LoggerProxy.m42870d("Downloader", "before download fileId=" + str2);
                                        c7989b2M42901a.f38546g = C8075o1.this.f39057c.f39220c.mo43019a(c8104t1);
                                        c8063m2.f39012a = true;
                                    } else {
                                        c8063m1 = c8063m3;
                                        it2 = it;
                                        c8063m2.f39013b.put(str, Integer.valueOf(i10));
                                    }
                                    c8063m3 = c8063m1;
                                    it = it2;
                                }
                            }
                            r12 = c8063m3;
                            if (!c8063m2.f39012a) {
                                this.f39059a.updateProgress(M42842c);
                                ?? M42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39347M0);
                                M42860a.setCode(0);
                                M42860a.setMessage("modelId=" + modelId);
                                M42860a.setThrowable(r12);
                                ?? r15 = this.f39059a;
                                r15.updateFinish(M42842c, M42860a);
                                M42842c.m42881a(r15);
                            }
                        }
                    }
                } else {
                    Conditions conditions = new Conditions();
                    conditions.appendId(modelId);
                    C8075o1.this.f39055a.f39025d.getClass();
                    BasicHandler basicHandler = new BasicHandler(new FutureTask(new CallableC8118v3(conditions)));
                    basicHandler.start();
                    ModelBags modelBags = (ModelBags) basicHandler.get();
                    if (modelBags == null || modelBags.isEmpty()) {
                        TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39349N0);
                        ttsErrorM42860a4.setCode(0);
                        ttsErrorM42860a4.setMessage("modelId=" + modelId);
                        ttsErrorM42860a4.setThrowable(null);
                        ?? r16 = this.f39059a;
                        r16.updateFinish(M42842c, ttsErrorM42860a4);
                        M42842c.m42881a(r16);
                    } else {
                        M42842c.m42882a(modelBags, c8009e1);
                        hashSet = new HashSet();
                        hashSet.add(M42842c.f38676b);
                        hashSet.add(M42842c.f38677c);
                        if (!StringTool.isEmpty(M42842c.f38678d)) {
                            hashSet.add(M42842c.f38678d);
                        }
                        if (DataTool.isSetEmpty(hashSet)) {
                            TtsError ttsErrorM42860a5 = C7997c3.m42859a().m42860a(EnumC8131x2.f39343K0);
                            ttsErrorM42860a5.setCode(0);
                            ttsErrorM42860a5.setMessage("modelId=" + modelId);
                            ttsErrorM42860a5.setThrowable(null);
                            ?? r17 = this.f39059a;
                            r17.updateFinish(M42842c, ttsErrorM42860a5);
                            M42842c.m42881a(r17);
                        } else {
                            while (r9.hasNext()) {
                                c7996c2M42902b = C8075o1.this.f39056b.f38508a.m42902b(str3);
                                if (!c7996c2M42902b.m42857a(c8009e1)) {
                                    HashSet hashSet3 = new HashSet();
                                    hashSet3.add(str3);
                                    modelFileBags = C8075o1.this.f39055a.m42996a(hashSet3).get();
                                    if (modelFileBags != null && !modelFileBags.isEmpty()) {
                                        modelFileBags.generateAbsPath(C8075o1.this.f39055a.f39022a);
                                        c7996c2M42902b.m42856a(modelFileBags, c8009e1);
                                    }
                                    TtsError ttsErrorM42860a6 = C7997c3.m42859a().m42860a(EnumC8131x2.f39351O0);
                                    ttsErrorM42860a6.setCode(0);
                                    ttsErrorM42860a6.setMessage("fileId=" + str3);
                                    ttsErrorM42860a6.setThrowable(null);
                                    ?? r18 = this.f39059a;
                                    r18.updateFinish(M42842c, ttsErrorM42860a6);
                                    M42842c.m42881a(r18);
                                }
                            }
                            M42842c.m42884b();
                            setM42880a = M42842c.m42880a();
                            if (DataTool.isSetEmpty(setM42880a)) {
                                TtsError ttsErrorM42860a7 = C7997c3.m42859a().m42860a(EnumC8131x2.f39345L0);
                                ttsErrorM42860a7.setCode(0);
                                ttsErrorM42860a7.setMessage("modelId=" + modelId);
                                ttsErrorM42860a7.setThrowable(null);
                                ?? r19 = this.f39059a;
                                r19.updateFinish(M42842c, ttsErrorM42860a7);
                                M42842c.m42881a(r19);
                            } else {
                                it = ((HashSet) setM42880a).iterator();
                                while (it.hasNext()) {
                                    try {
                                        str = (String) it.next();
                                        if (StringTool.isEmpty(str)) {
                                            c7989b2M42901a = C8075o1.this.f39056b.f38508a.m42901a(str);
                                            copyOnWriteArraySet = c7989b2M42901a.f38547h;
                                            if (copyOnWriteArraySet != null) {
                                                copyOnWriteArraySet.add(modelId);
                                            }
                                            zM42850a = c7989b2M42901a.m42850a(c8009e1);
                                            str2 = c7989b2M42901a.f38545f;
                                            LoggerProxy.m42870d("Downloader", "isNeedDownload=" + zM42850a + "--fileId=" + str2);
                                            i10 = c7989b2M42901a.f38543d;
                                            if (zM42850a) {
                                                if (i10 != 7 || c7989b2M42901a.f38543d == 4 || c7989b2M42901a.f38543d == 5) {
                                                    c8063m1 = c8063m3;
                                                    it2 = it;
                                                } else {
                                                    c8063m1 = c8063m3;
                                                    it2 = it;
                                                    if (c7989b2M42901a.f38541b >= Long.parseLong(C8010e2.m42900a().m42902b(c7989b2M42901a.f38545f).m42858b())) {
                                                        new File(c7989b2M42901a.f38540a).delete();
                                                    }
                                                }
                                                c8104t1 = new C8104t1();
                                                c8104t1.f39256a = c7989b2M42901a;
                                                if (Thread.currentThread().isInterrupted()) {
                                                    return c8063m1;
                                                }
                                                LoggerProxy.m42870d("Downloader", "before download fileId=" + str2);
                                                c7989b2M42901a.f38546g = C8075o1.this.f39057c.f39220c.mo43019a(c8104t1);
                                                c8063m2.f39012a = true;
                                            } else {
                                                c8063m1 = c8063m3;
                                                it2 = it;
                                                c8063m2.f39013b.put(str, Integer.valueOf(i10));
                                            }
                                            c8063m3 = c8063m1;
                                            it = it2;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        LoggerProxy.m42870d("Downloader", "exception=" + e.toString());
                                        TtsError ttsErrorM42860a8 = C7997c3.m42859a().m42860a(EnumC8131x2.f39353P0);
                                        ttsErrorM42860a8.setCode(0);
                                        ttsErrorM42860a8.setMessage("modelId=" + modelId);
                                        ttsErrorM42860a8.setThrowable(null);
                                        ?? r20 = this.f39059a;
                                        M42842c.getClass();
                                        r20.updateFinish(M42842c, ttsErrorM42860a8);
                                        M42842c.m42881a(r20);
                                        return c8063m2;
                                    }
                                }
                                r12 = c8063m3;
                                if (!c8063m2.f39012a && c8063m2.m42994a()) {
                                    this.f39059a.updateProgress(M42842c);
                                    ?? M42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39347M0);
                                    M42860a2.setCode(0);
                                    M42860a2.setMessage("modelId=" + modelId);
                                    M42860a2.setThrowable(r12);
                                    ?? r110 = this.f39059a;
                                    r110.updateFinish(M42842c, M42860a2);
                                    M42842c.m42881a(r110);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
            return c8063m2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8075o1 m43005b() {
        if (f39054e == null) {
            synchronized (C8075o1.class) {
                try {
                    if (f39054e == null) {
                        f39054e = new C8075o1();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f39054e;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized TtsError create() {
        return null;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void destroy() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void pause() {
        C8098s1 c8098s1 = this.f39057c;
        synchronized (c8098s1) {
            c8098s1.mo42935g();
        }
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void resume() {
        this.f39057c.resume();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void start() {
        synchronized (this) {
            if (this.f39058d == null) {
                this.f39058d = Executors.newSingleThreadExecutor();
            }
            throw th;
        }
        C8098s1 c8098s1 = this.f39057c;
        synchronized (c8098s1) {
            c8098s1.f39220c.start();
        }
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public synchronized void stop() {
        try {
            LoggerProxy.m42870d("Downloader", "enter stop");
            for (C8003d2 c8003d2 : this.f39056b.f38508a.f38754a.values()) {
                c8003d2.f38681g.clear();
                c8003d2.m42885c();
            }
            ExecutorService executorService = this.f39058d;
            if (executorService != null) {
                if (!executorService.isShutdown()) {
                    this.f39058d.shutdownNow();
                    C8098s1 c8098s1 = this.f39057c;
                    synchronized (c8098s1) {
                        c8098s1.mo42938j();
                    }
                    LoggerProxy.m42870d("Downloader", "after engine stop");
                }
                try {
                    LoggerProxy.m42870d("Downloader", "before awaitTermination");
                    LoggerProxy.m42870d("Downloader", "after awaitTermination isTermination=" + this.f39058d.awaitTermination(6000L, TimeUnit.MILLISECONDS));
                } catch (InterruptedException unused) {
                }
                this.f39058d = null;
            }
            LoggerProxy.m42870d("Downloader", "end stop");
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
