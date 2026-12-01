package com.baidu.navisdk.ugc.https.detail;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.C7336j;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.detail.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6518b {

    /* JADX INFO: renamed from: a */
    private c f30598a;

    /* JADX INFO: renamed from: b */
    private Handler f30599b = new a("UgcDetailRequest");

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.detail.b$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        /* JADX INFO: renamed from: a */
        private void m32369a(Message message) {
            if (message == null || message.arg1 != 0) {
                if (C6518b.this.f30598a != null) {
                    C6518b.this.f30598a.mo32370a(C6517a.m32364c());
                }
            } else {
                C6517a c6517aM32363a = C6517a.m32363a(((JSONObject) ((C4539j) message.obj).f21758b).toString());
                if (C6518b.this.f30598a != null) {
                    C6518b.this.f30598a.mo32370a(c6517aM32363a);
                }
            }
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            super.onMessage(message);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcDetailRequest", "handleMessage: msg.what --> " + message.what + ", msg.arg1: " + message.arg1);
            }
            if (message.what != 1) {
                return;
            }
            m32369a(message);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.detail.b$b */
    public class b extends AbstractC6484c {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C6519c f30601c;

        public b(C6518b c6518b, C6519c c6519c) {
            this.f30601c = c6519c;
        }

        @Override // com.baidu.navisdk.ugc.eventdetails.control.AbstractC6484c
        /* JADX INFO: renamed from: a */
        public void mo31795a() throws UnsupportedEncodingException {
            if (this.f30601c.m32378b() != 0) {
                this.f30032b.add(new C7336j("call_way", "" + this.f30601c.m32378b()));
                this.f30031a.append("&call_way=");
                this.f30031a.append(URLEncoder.encode(this.f30601c.m32378b() + "", DataUtil.UTF8));
            }
            this.f30032b.add(new C7336j("event_id", this.f30601c.m32380d()));
            this.f30031a.append("event_id=");
            this.f30031a.append(URLEncoder.encode(this.f30601c.m32380d(), DataUtil.UTF8));
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UgcDetailRequest", "eventId decode  = " + JNIGuidanceControl.getInstance().uidCodecDecode(this.f30601c.m32380d()));
            }
            this.f30032b.add(new C7336j("point", this.f30601c.m32382f()));
            this.f30031a.append("&point=");
            this.f30031a.append(URLEncoder.encode(this.f30601c.m32382f(), DataUtil.UTF8));
            this.f30032b.add(new C7336j("type", "" + this.f30601c.m32381e()));
            this.f30031a.append("&type=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(this.f30601c.m32381e()), DataUtil.UTF8));
            this.f30032b.add(new C7336j("st", this.f30601c.m32379c()));
            this.f30031a.append("&st=");
            this.f30031a.append(URLEncoder.encode(this.f30601c.m32379c(), DataUtil.UTF8));
            this.f30032b.add(new C7336j("business_trigger", "" + this.f30601c.m32377a()));
            this.f30031a.append("&business_trigger=");
            this.f30031a.append(URLEncoder.encode(String.valueOf(this.f30601c.m32377a()), DataUtil.UTF8));
        }

        @Override // com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc.InterfaceC4532b
        public String getUrl() {
            return C7326b.m38528d().m38534b("UgcGetEventDetail");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.https.detail.b$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo32370a(C6517a c6517a);
    }

    /* JADX INFO: renamed from: a */
    public void m32368a(C6519c c6519c, c cVar) {
        this.f30598a = cVar;
        new b(this, c6519c).m31809a(this.f30599b, 1);
    }
}
