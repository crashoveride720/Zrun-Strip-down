package com.jieli.watchtool.data.bean;

/* JADX INFO: loaded from: classes4.dex */
public class CompatRes {
    private ICompatRes iCompatRes = new API17();

    public static class API18 implements ICompatRes {
        private API18() {
        }

        @Override // com.jieli.watchtool.data.bean.CompatRes.ICompatRes
        public String getStr() {
            return "18";
        }
    }

    public static class API19 implements ICompatRes {
        private API19() {
        }

        @Override // com.jieli.watchtool.data.bean.CompatRes.ICompatRes
        public String getStr() {
            return "19";
        }
    }

    public interface ICompatRes {
        String getStr();
    }

    public String getStr() {
        return this.iCompatRes.getStr();
    }

    public static class API17 implements ICompatRes {
        @Override // com.jieli.watchtool.data.bean.CompatRes.ICompatRes
        public String getStr() {
            return "17";
        }

        private API17() {
        }
    }
}
