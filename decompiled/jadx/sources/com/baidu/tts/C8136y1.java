package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.y1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8136y1 extends AbstractC8087q1 {
    public C8136y1(C8098s1 c8098s1) {
        super(c8098s1);
    }

    @Override // com.baidu.tts.AbstractC8087q1
    /* JADX INFO: renamed from: a */
    public C8116v1 mo43019a(C8104t1 c8104t1) {
        resume();
        if (this.f39094a.f39220c != this) {
            return this.f39094a.m43028a(c8104t1);
        }
        return null;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        stop();
        if (this.f39094a.f39220c != this) {
            this.f39094a.destroy();
        }
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void resume() {
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.f39220c = c8098s1.f39223f;
    }

    @Override // com.baidu.tts.AbstractC8087q1, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f39094a.m43029k();
        C8098s1 c8098s1 = this.f39094a;
        c8098s1.f39220c = c8098s1.f39222e;
    }
}
