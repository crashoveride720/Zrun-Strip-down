package com.iflytek.sparkchain.core;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import vn.AbstractC19600a;

/* JADX INFO: loaded from: classes4.dex */
public class Agent {
    private static String TAG = "SparkChain";
    private static AtomicInteger runningCount;
    private AgentType agentType;

    /* JADX INFO: renamed from: id */
    private int f64094id;
    private LLM llm;
    private Memory memory;
    private Tools tools;
    private C10748b baseOutput = new C10748b();
    private C10751e result = new C10751e();
    private C10750d event = new C10750d();
    private C10749c error = new C10749c();
    private C10752f syncOutput = new C10752f(this, null);
    private AtomicInteger runningStatus = new AtomicInteger(0);
    private AgentCallbacks agentCallbacks = null;
    private PluginCallbacks pluginCallbacks = null;
    private Object usrContext = null;

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$a */
    public class RunnableC10747a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64095a;

        public RunnableC10747a(String str) {
            this.f64095a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Agent.this.agentRun(this.f64095a);
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$b */
    public class C10748b implements AgentBaseOutput {

        /* JADX INFO: renamed from: a */
        private String f64097a = "";

        public C10748b() {
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return this.f64097a;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$g */
    public class C10753g implements PluginResult {

        /* JADX INFO: renamed from: a */
        private String f64109a = "";

        /* JADX INFO: renamed from: b */
        private String f64110b = "";

        /* JADX INFO: renamed from: c */
        private String f64111c = "";

        public C10753g() {
        }

        /* JADX INFO: renamed from: a */
        public C10753g m61731a(String str) {
            this.f64109a = str;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C10753g m61732b(String str) {
            this.f64110b = str;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C10753g m61733c(String str) {
            this.f64111c = str;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getName() {
            return this.f64109a;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getRequest() {
            return this.f64110b;
        }

        @Override // com.iflytek.sparkchain.core.PluginResult
        public String getResponse() {
            return this.f64111c;
        }
    }

    static {
        try {
            System.loadLibrary("SparkChain");
            Log.v(TAG, "loadLibrary: success");
        } catch (Exception e10) {
            Log.e(TAG, "loadLibrary:" + e10.toString());
        }
        runningCount = new AtomicInteger(0);
    }

    public Agent(AgentType agentType, LLM llm, Tools tools) {
        this.agentType = agentType;
        this.llm = llm;
        this.tools = tools;
        String string = tools.toString();
        Log.v(TAG, "Plugin Info:" + string);
        Log.v(TAG, "Plugin Info  domain:" + this.llm.getParams().getDomain());
        this.f64094id = agentInit(string, this.agentType.getValue(), this.llm.getParams().getDomain());
    }

    public native int agentInit(String str, int i10, String str2);

    public native String agentRun(String str);

    public native int agentUnInit();

    public int arun(String str, Object obj, Memory memory) {
        if (obj != null) {
            this.usrContext = obj;
        }
        if (memory != null) {
            this.memory = memory;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        if (this.runningStatus.get() != 0) {
            return 20107;
        }
        if (runningCount.get() >= 2) {
            return 20108;
        }
        this.runningStatus.set(2);
        runningCount.incrementAndGet();
        new Thread(new RunnableC10747a(str)).start();
        return 0;
    }

    public void finalize() throws Throwable {
        super.finalize();
        agentUnInit();
    }

    public void onAgentError(int i10, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            C10749c c10749c = new C10749c();
            c10749c.m61722a(i10);
            c10749c.m61723a(str);
            this.agentCallbacks.onAgentError(c10749c, this.usrContext);
        }
        this.runningStatus.set(0);
        runningCount.decrementAndGet();
    }

    public void onAgentEvent(int i10, String str) {
        if (this.agentCallbacks != null && this.runningStatus.get() == 2) {
            C10750d c10750d = new C10750d();
            c10750d.m61725a(i10);
            c10750d.m61726a(str);
            this.agentCallbacks.onAgentEvent(c10750d, this.usrContext);
        }
        if (i10 == 2) {
            this.runningStatus.set(0);
            runningCount.decrementAndGet();
        }
    }

    public void onAgentResult(String str, String str2) {
        if (this.agentCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        C10751e c10751e = new C10751e();
        c10751e.m61728a(str);
        c10751e.m61730b(str2);
        this.agentCallbacks.onAgentResult(c10751e, this.usrContext);
    }

    public void onPluginOutput(String str, String str2, String str3) {
        if (this.pluginCallbacks == null || this.runningStatus.get() != 2) {
            return;
        }
        C10753g c10753g = new C10753g();
        c10753g.m61731a(str);
        c10753g.m61732b(str2);
        c10753g.m61733c(str3);
        this.pluginCallbacks.onPluginOutput(c10753g, this.usrContext);
    }

    public String pluginRun(String str, String str2) {
        Log.i(TAG, "agent plugin called start: " + str);
        if (this.tools == null) {
            Log.e(TAG, "tools is null");
        }
        AbstractC19600a plugin = this.tools.getPlugin(str);
        if (plugin == null) {
            Log.e(TAG, "plugin not found");
            return "plugin not found";
        }
        Log.v(TAG, "agent plugin input: " + str2);
        String string = plugin.m93793a(str2, new String[0]).toString();
        if (string == null) {
            return "plugin return null";
        }
        Log.i(TAG, "agent plugin called finish: " + str);
        Log.v(TAG, "agent plugin output: ".concat(string));
        return string;
    }

    public void registerAgentCallbacks(AgentCallbacks agentCallbacks) {
        this.agentCallbacks = agentCallbacks;
    }

    public void registerPluginCallbacks(PluginCallbacks pluginCallbacks) {
        this.pluginCallbacks = pluginCallbacks;
    }

    public AgentSyncOutput run(String str, Memory memory) {
        String str2;
        C10749c c10749c;
        int i10;
        if (memory != null) {
            this.memory = memory;
        }
        this.result.m61729a();
        this.event.m61727a();
        this.error.m61724a();
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            this.error.m61722a(initCode);
            this.error.m61723a("SparkChain not init");
        } else {
            if (this.runningStatus.get() != 0) {
                str2 = "llm inst is running";
                Log.e(TAG, "llm inst is running");
                c10749c = this.error;
                i10 = 20107;
            } else if (runningCount.get() >= 2) {
                str2 = "llm concurrent overflow";
                Log.e(TAG, "llm concurrent overflow");
                c10749c = this.error;
                i10 = 20108;
            } else {
                this.runningStatus.set(1);
                runningCount.incrementAndGet();
                String strAgentRun = agentRun(str);
                Log.d(TAG, "agentRun ret:" + strAgentRun);
                String[] strArrSplit = strAgentRun.split(";");
                int i11 = Integer.parseInt(strArrSplit[0]);
                String str3 = strArrSplit[1];
                if (i11 != 0) {
                    this.error.m61722a(i11);
                    this.error.m61723a(str3);
                } else {
                    this.result.m61728a(str);
                    this.result.m61730b(str3);
                }
                this.runningStatus.set(0);
                runningCount.decrementAndGet();
            }
            c10749c.m61722a(i10);
            this.error.m61723a(str2);
        }
        return this.syncOutput;
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$f */
    public class C10752f implements AgentSyncOutput {
        private C10752f() {
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public int getErrCode() {
            return Agent.this.error.getErrCode();
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public String getErrMsg() {
            return Agent.this.error.getErrMsg();
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getRequest() {
            return Agent.this.result.getRequest();
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getResponse() {
            return Agent.this.result.getResponse();
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        public /* synthetic */ C10752f(Agent agent, RunnableC10747a runnableC10747a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$e */
    public class C10751e implements AgentResult {

        /* JADX INFO: renamed from: a */
        private String f64105a = "";

        /* JADX INFO: renamed from: b */
        private String f64106b = "";

        public C10751e() {
        }

        /* JADX INFO: renamed from: a */
        public void m61729a() {
            this.f64105a = "";
            this.f64106b = "";
        }

        /* JADX INFO: renamed from: b */
        public C10751e m61730b(String str) {
            this.f64106b = str;
            return this;
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getRequest() {
            return this.f64105a;
        }

        @Override // com.iflytek.sparkchain.core.AgentResult
        public String getResponse() {
            return this.f64106b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        /* JADX INFO: renamed from: a */
        public C10751e m61728a(String str) {
            this.f64105a = str;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$c */
    public class C10749c implements AgentError {

        /* JADX INFO: renamed from: a */
        private int f64099a = 0;

        /* JADX INFO: renamed from: b */
        private String f64100b = "";

        public C10749c() {
        }

        /* JADX INFO: renamed from: a */
        public void m61724a() {
            this.f64099a = 0;
            this.f64100b = "";
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public int getErrCode() {
            return this.f64099a;
        }

        @Override // com.iflytek.sparkchain.core.AgentError
        public String getErrMsg() {
            return this.f64100b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        /* JADX INFO: renamed from: a */
        public C10749c m61723a(String str) {
            this.f64100b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C10749c m61722a(int i10) {
            this.f64099a = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.sparkchain.core.Agent$d */
    public class C10750d implements AgentEvent {

        /* JADX INFO: renamed from: a */
        private int f64102a = 0;

        /* JADX INFO: renamed from: b */
        private String f64103b = "";

        public C10750d() {
        }

        /* JADX INFO: renamed from: a */
        public void m61727a() {
            this.f64102a = 0;
            this.f64103b = "";
        }

        @Override // com.iflytek.sparkchain.core.AgentEvent
        public int getEventID() {
            return this.f64102a;
        }

        @Override // com.iflytek.sparkchain.core.AgentEvent
        public String getEventMsg() {
            return this.f64103b;
        }

        @Override // com.iflytek.sparkchain.core.AgentBaseOutput
        public String getSid() {
            return Agent.this.baseOutput.getSid();
        }

        /* JADX INFO: renamed from: a */
        public C10750d m61726a(String str) {
            this.f64103b = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C10750d m61725a(int i10) {
            this.f64102a = i10;
            return this;
        }
    }

    public int arun(String str, Memory memory) {
        return arun(str, null, memory);
    }

    public int arun(String str, Object obj) {
        return arun(str, obj, null);
    }

    public int arun(String str) {
        return arun(str, null, null);
    }

    public AgentSyncOutput run(String str) {
        return run(str, null);
    }
}
