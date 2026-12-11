package com.yusuf.multicraftguard;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class MainHook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(LoadPackageParam lpparam) throws Throwable {
        if (!lpparam.packageName.equals("com.multicraft.game")) return;
        XposedBridge.log("MultiCraftGuard: Oyun başlatıldı, kalkan aktif!");

        // Process.killProcess Engelleyici
        try {
            XposedHelpers.findAndHookMethod("android.os.Process", lpparam.classLoader, "killProcess", int.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    XposedBridge.log("MultiCraftGuard: Process.killProcess engellendi!");
                    param.setResult(null);
                }
            });
        } catch (Throwable t) { XposedBridge.log("Hata: " + t.getMessage()); }

        // System.exit Engelleyici
        try {
            XposedHelpers.findAndHookMethod("java.lang.System", lpparam.classLoader, "exit", int.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    XposedBridge.log("MultiCraftGuard: System.exit engellendi!");
                    param.setResult(null);
                }
            });
        } catch (Throwable t) { XposedBridge.log("Hata: " + t.getMessage()); }

        // Runtime.halt Engelleyici
        try {
            XposedHelpers.findAndHookMethod("java.lang.Runtime", lpparam.classLoader, "halt", int.class, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) throws Throwable {
                    XposedBridge.log("MultiCraftGuard: Runtime.halt engellendi!");
                    param.setResult(null);
                }
            });
        } catch (Throwable t) { XposedBridge.log("Hata: " + t.getMessage()); }
    }
}
