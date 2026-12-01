package p718x2;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kg.AbstractC15348b0;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import p631t2.C18598a;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;

/* JADX INFO: renamed from: x2.l */
/* JADX INFO: loaded from: classes.dex */
public final class C19874l {

    /* JADX INFO: renamed from: a */
    public static boolean f98733a = false;

    /* JADX INFO: renamed from: b */
    public static final AbstractC15348b0<String, List<String>> f98734b = AbstractC15348b0.m79332a().mo79352f("TransformerInternal", AbstractC15407z.m79720D("Start")).mo79352f("AssetLoader", AbstractC15407z.m79721E("InputFormat", "OutputFormat")).mo79352f("AudioDecoder", AbstractC15407z.m79725I("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded")).mo79352f("AudioGraph", AbstractC15407z.m79721E("RegisterNewInputStream", "OutputEnded")).mo79352f("AudioMixer", AbstractC15407z.m79722F("RegisterNewInputStream", "OutputFormat", "ProducedOutput")).mo79352f("AudioEncoder", AbstractC15407z.m79725I("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded")).mo79352f("VideoDecoder", AbstractC15407z.m79725I("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded")).mo79352f("VideoFrameProcessor", AbstractC15407z.m79726J("RegisterNewInputStream", "SurfaceTextureInput", "QueueFrame", "QueueBitmap", "QueueTexture", "RenderedToOutputSurface", "OutputTextureRendered", "ReceiveEndOfAllInput", "SignalEnded")).mo79352f("ExternalTextureManager", AbstractC15407z.m79721E("SignalEOS", "SurfaceTextureTransformFix")).mo79352f("BitmapTextureManager", AbstractC15407z.m79720D("SignalEOS")).mo79352f("TexIdTextureManager", AbstractC15407z.m79720D("SignalEOS")).mo79352f("Compositor", AbstractC15407z.m79720D("OutputTextureRendered")).mo79352f("VideoEncoder", AbstractC15407z.m79725I("InputFormat", "OutputFormat", "AcceptedInput", "ProducedOutput", "InputEnded", "OutputEnded")).mo79352f("Muxer", AbstractC15407z.m79724H("InputFormat", "CanWriteSample", "AcceptedInput", "InputEnded", "OutputEnded")).mo79349c();

    /* JADX INFO: renamed from: c */
    public static final Map<String, Map<String, c>> f98735c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public static long f98736d = InterfaceC18614i.f94451a.mo90077a();

    /* JADX INFO: renamed from: x2.l$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f98737a;

        /* JADX INFO: renamed from: b */
        public final long f98738b;

        /* JADX INFO: renamed from: c */
        public final String f98739c;

        public b(long j10, long j11, String str) {
            this.f98737a = j10;
            this.f98738b = j11;
            this.f98739c = str;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C18643w0.m90358E("%s@%dms", C19874l.m94511g(this.f98737a), Long.valueOf(this.f98738b)));
            sb2.append(this.f98739c.isEmpty() ? "" : C18643w0.m90358E("(%s)", this.f98739c));
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: x2.l$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final List<b> f98740a = new ArrayList(10);

        /* JADX INFO: renamed from: b */
        public final Queue<b> f98741b = new ArrayDeque(10);

        /* JADX INFO: renamed from: c */
        public int f98742c = 0;

        /* JADX INFO: renamed from: a */
        public void m94513a(b bVar) {
            if (this.f98740a.size() < 10) {
                this.f98740a.add(bVar);
            } else {
                this.f98741b.add(bVar);
                if (this.f98741b.size() > 10) {
                    this.f98741b.remove();
                }
            }
            this.f98742c++;
        }

        /* JADX INFO: renamed from: b */
        public void m94514b(JsonWriter jsonWriter) throws IOException {
            jsonWriter.beginObject().name("count").value(this.f98742c).name("first").beginArray();
            Iterator<b> it = this.f98740a.iterator();
            while (it.hasNext()) {
                jsonWriter.value(it.next().toString());
            }
            jsonWriter.endArray();
            if (!this.f98741b.isEmpty()) {
                jsonWriter.name("last").beginArray();
                Iterator<b> it2 = this.f98741b.iterator();
                while (it2.hasNext()) {
                    jsonWriter.value(it2.next().toString());
                }
                jsonWriter.endArray();
            }
            jsonWriter.endObject();
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m94506b() {
        if (!f98733a) {
            return "\"Tracing disabled\"";
        }
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            AbstractC15379l1<Map.Entry<String, List<String>>> it = f98734b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, List<String>> next = it.next();
                String key = next.getKey();
                List<String> value = next.getValue();
                jsonWriter.name(key);
                Map<String, c> map = f98735c.get(key);
                jsonWriter.beginObject();
                for (String str : value) {
                    jsonWriter.name(str);
                    if (map == null || !map.containsKey(str)) {
                        jsonWriter.value("No events");
                    } else {
                        ((c) C18598a.m90016e(map.get(str))).m94514b(jsonWriter);
                    }
                }
                jsonWriter.endObject();
            }
            jsonWriter.endObject();
            String string = stringWriter.toString();
            C18643w0.m90432l(jsonWriter);
            return string;
        } catch (IOException unused) {
            C18643w0.m90432l(jsonWriter);
            return "\"Error generating trace summary\"";
        } catch (Throwable th2) {
            C18643w0.m90432l(jsonWriter);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m94507c(boolean z10, boolean z11) {
        if (z10) {
            return z11 ? "VideoDecoder" : "AudioDecoder";
        }
        return z11 ? "VideoEncoder" : "AudioEncoder";
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m94508d(boolean z10, boolean z11, String str, long j10, String str2, Object... objArr) {
        m94510f(m94507c(z10, z11), str, j10, str2, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m94509e(String str, String str2, long j10) {
        m94510f(str, str2, j10, "", new Object[0]);
    }

    /* JADX INFO: renamed from: f */
    public static synchronized void m94510f(String str, String str2, long j10, String str3, Object... objArr) {
        try {
            if (f98733a) {
                long jMo90077a = InterfaceC18614i.f94451a.mo90077a() - f98736d;
                Map<String, Map<String, c>> map = f98735c;
                if (!map.containsKey(str)) {
                    map.put(str, new LinkedHashMap());
                }
                Map<String, c> map2 = map.get(str);
                if (!map2.containsKey(str2)) {
                    map2.put(str2, new c());
                }
                map2.get(str2).m94513a(new b(j10, jMo90077a, C18643w0.m90358E(str3, objArr)));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m94511g(long j10) {
        if (j10 == -9223372036854775807L) {
            return "UNSET";
        }
        if (j10 == Long.MIN_VALUE) {
            return "EOS";
        }
        return j10 + "us";
    }

    /* JADX INFO: renamed from: h */
    public static synchronized void m94512h() {
        f98735c.clear();
        f98736d = InterfaceC18614i.f94451a.mo90077a();
    }
}
