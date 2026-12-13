package com.ensapra.whitebox.proxy;

import java.util.Locale;

import com.ensapra.whitebox.WhiteBoxCore;


public class ProxyManifest {
    public static final int FREE_COUNT = 50;

    public static boolean isProxy(String msg) {
        return getBindProvider().equals(msg) || msg.contains("proxy_content_provider_");
    }

    public static String getBindProvider() {
        return WhiteBoxCore.getHostPkg() + ".whitebox.SystemCallProvider";
    }

    public static String getProxyAuthorities(int index) {
        return String.format(Locale.CHINA, "%s.proxy_content_provider_%d", WhiteBoxCore.getHostPkg(), index);
    }

    public static String getProxyPendingActivity(int index) {
        return String.format(Locale.CHINA, "com.ensapra.whitebox.proxy.ProxyPendingActivity$P%d", index);
    }

    public static String getProxyActivity(int index) {
        return String.format(Locale.CHINA, "com.ensapra.whitebox.proxy.ProxyActivity$P%d", index);
    }

    public static String TransparentProxyActivity(int index) {
        return String.format(Locale.CHINA, "com.ensapra.whitebox.proxy.TransparentProxyActivity$P%d", index);
    }

    public static String getProxyService(int index) {
        return String.format(Locale.CHINA, "com.ensapra.whitebox.proxy.ProxyService$P%d", index);
    }

    public static String getProxyJobService(int index) {
        return String.format(Locale.CHINA, "com.ensapra.whitebox.proxy.ProxyJobService$P%d", index);
    }

    public static String getProxyFileProvider() {
        return WhiteBoxCore.getHostPkg() + ".whitebox.FileProvider";
    }

    public static String getProxyReceiver() {
        return WhiteBoxCore.getHostPkg() + ".stub_receiver";
    }

    public static String getProcessName(int bPid) {
        return WhiteBoxCore.getHostPkg() + ":p" + bPid;
    }
}
