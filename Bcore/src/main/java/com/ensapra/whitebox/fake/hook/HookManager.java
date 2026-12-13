package com.ensapra.whitebox.fake.hook;

import android.util.Log;

import java.util.HashMap;
import java.util.Map;

import com.ensapra.whitebox.WhiteBoxCore;
import com.ensapra.whitebox.fake.delegate.AppInstrumentation;

import com.ensapra.whitebox.fake.service.HCallbackProxy;
import com.ensapra.whitebox.fake.service.IAccessibilityManagerProxy;
import com.ensapra.whitebox.fake.service.IAccountManagerProxy;
import com.ensapra.whitebox.fake.service.IActivityClientProxy;
import com.ensapra.whitebox.fake.service.IActivityManagerProxy;
import com.ensapra.whitebox.fake.service.IActivityTaskManagerProxy;
import com.ensapra.whitebox.fake.service.IAlarmManagerProxy;
import com.ensapra.whitebox.fake.service.IAppOpsManagerProxy;
import com.ensapra.whitebox.fake.service.IAppWidgetManagerProxy;
import com.ensapra.whitebox.fake.service.IAttributionSourceProxy;
import com.ensapra.whitebox.fake.service.IAutofillManagerProxy;
import com.ensapra.whitebox.fake.service.ISensitiveContentProtectionManagerProxy;
import com.ensapra.whitebox.fake.service.ISettingsSystemProxy;
import com.ensapra.whitebox.fake.service.IConnectivityManagerProxy;
import com.ensapra.whitebox.fake.service.ISystemSensorManagerProxy;
import com.ensapra.whitebox.fake.service.IContentProviderProxy;
import com.ensapra.whitebox.fake.service.IXiaomiAttributionSourceProxy;
import com.ensapra.whitebox.fake.service.IXiaomiSettingsProxy;
import com.ensapra.whitebox.fake.service.IXiaomiMiuiServicesProxy;
import com.ensapra.whitebox.fake.service.IDnsResolverProxy;
import com.ensapra.whitebox.fake.service.IContextHubServiceProxy;
import com.ensapra.whitebox.fake.service.IDeviceIdentifiersPolicyProxy;
import com.ensapra.whitebox.fake.service.IDevicePolicyManagerProxy;
import com.ensapra.whitebox.fake.service.IDisplayManagerProxy;
import com.ensapra.whitebox.fake.service.IFingerprintManagerProxy;
import com.ensapra.whitebox.fake.service.IGraphicsStatsProxy;
import com.ensapra.whitebox.fake.service.ISearchManagerProxy;
import com.ensapra.whitebox.fake.service.IJobServiceProxy;
import com.ensapra.whitebox.fake.service.ILauncherAppsProxy;
import com.ensapra.whitebox.fake.service.ILocationManagerProxy;
import com.ensapra.whitebox.fake.service.IMediaRouterServiceProxy;
import com.ensapra.whitebox.fake.service.IMediaSessionManagerProxy;
import com.ensapra.whitebox.fake.service.IAudioServiceProxy;
import com.ensapra.whitebox.fake.service.ISensorPrivacyManagerProxy;
import com.ensapra.whitebox.fake.service.ContentResolverProxy;
import com.ensapra.whitebox.fake.service.IMiuiSecurityManagerProxy;
import com.ensapra.whitebox.fake.service.SystemLibraryProxy;
import com.ensapra.whitebox.fake.service.ReLinkerProxy;
import com.ensapra.whitebox.fake.service.MediaRecorderProxy;
import com.ensapra.whitebox.fake.service.NetworkPermissionCompat;
import com.ensapra.whitebox.fake.service.AudioRecordProxy;
import com.ensapra.whitebox.fake.service.MediaRecorderClassProxy;
import com.ensapra.whitebox.fake.service.SQLiteDatabaseProxy;
import com.ensapra.whitebox.fake.service.ClassLoaderProxy;
import com.ensapra.whitebox.fake.service.FileSystemProxy;
import com.ensapra.whitebox.fake.service.GmsProxy;
import com.ensapra.whitebox.fake.service.LevelDbProxy;
import com.ensapra.whitebox.fake.service.DeviceIdProxy;
import com.ensapra.whitebox.fake.service.GoogleAccountManagerProxy;
import com.ensapra.whitebox.fake.service.AuthenticationProxy;
import com.ensapra.whitebox.fake.service.AndroidIdProxy;
import com.ensapra.whitebox.fake.service.AudioPermissionProxy;
import com.ensapra.whitebox.fake.service.NetworkPermissionCompat;

import com.ensapra.whitebox.fake.service.INetworkManagementServiceProxy;
import com.ensapra.whitebox.fake.service.INotificationManagerProxy;
import com.ensapra.whitebox.fake.service.IPackageManagerProxy;
import com.ensapra.whitebox.fake.service.IPermissionManagerProxy;
import com.ensapra.whitebox.fake.service.IPersistentDataBlockServiceProxy;
import com.ensapra.whitebox.fake.service.IPhoneSubInfoProxy;
import com.ensapra.whitebox.fake.service.IPowerManagerProxy;
import com.ensapra.whitebox.fake.service.ApkAssetsProxy;
import com.ensapra.whitebox.fake.service.ResourcesManagerProxy;
import com.ensapra.whitebox.fake.service.IShortcutManagerProxy;
import com.ensapra.whitebox.fake.service.IStorageManagerProxy;
import com.ensapra.whitebox.fake.service.IStorageStatsManagerProxy;
import com.ensapra.whitebox.fake.service.ISystemUpdateProxy;
import com.ensapra.whitebox.fake.service.ITelephonyManagerProxy;
import com.ensapra.whitebox.fake.service.ITelephonyRegistryProxy;
import com.ensapra.whitebox.fake.service.IUserManagerProxy;
import com.ensapra.whitebox.fake.service.IVibratorServiceProxy;
import com.ensapra.whitebox.fake.service.IVpnManagerProxy;
import com.ensapra.whitebox.fake.service.IWifiManagerProxy;
import com.ensapra.whitebox.fake.service.IWifiScannerProxy;
import com.ensapra.whitebox.fake.service.IWindowManagerProxy;
import com.ensapra.whitebox.fake.service.context.ContentServiceStub;
import com.ensapra.whitebox.fake.service.context.RestrictionsManagerStub;
import com.ensapra.whitebox.fake.service.libcore.OsStub;
import com.ensapra.whitebox.utils.Slog;
import com.ensapra.whitebox.utils.compat.BuildCompat;
import com.ensapra.whitebox.fake.service.ISettingsProviderProxy;
import com.ensapra.whitebox.fake.service.FeatureFlagUtilsProxy;
import com.ensapra.whitebox.fake.service.WorkManagerProxy;



public class HookManager {
    public static final String TAG = "HookManager";

    private static final HookManager sHookManager = new HookManager();

    private final Map<Class<?>, IInjectHook> mInjectors = new HashMap<>();

    public static HookManager get() {
        return sHookManager;
    }

    public void init() {
        if (WhiteBoxCore.get().isBlackProcess() || WhiteBoxCore.get().isServerProcess()) {
            addInjector(new IDisplayManagerProxy());
            addInjector(new OsStub());
            addInjector(new IActivityManagerProxy());
            addInjector(new IPackageManagerProxy());
            addInjector(new ITelephonyManagerProxy());
            addInjector(new HCallbackProxy());
            addInjector(new IAppOpsManagerProxy());
            addInjector(new INotificationManagerProxy());
            addInjector(new IAlarmManagerProxy());
            addInjector(new IAppWidgetManagerProxy());
            addInjector(new ContentServiceStub());
            addInjector(new IWindowManagerProxy());
            addInjector(new IUserManagerProxy());
            addInjector(new RestrictionsManagerStub());
            addInjector(new IMediaSessionManagerProxy());
            addInjector(new IAudioServiceProxy());
            addInjector(new ISensorPrivacyManagerProxy());
            addInjector(new ContentResolverProxy());
            addInjector(new SystemLibraryProxy());
            addInjector(new ReLinkerProxy());
            addInjector(new WorkManagerProxy());
            addInjector(new MediaRecorderProxy());
            addInjector(new AudioRecordProxy());
            addInjector(new IMiuiSecurityManagerProxy());
            addInjector(new ISettingsProviderProxy());
            addInjector(new FeatureFlagUtilsProxy());
            addInjector(new MediaRecorderClassProxy());
            addInjector(new SQLiteDatabaseProxy());
            addInjector(new ClassLoaderProxy());
            addInjector(new FileSystemProxy());
            addInjector(new GmsProxy());
            addInjector(new LevelDbProxy());
            addInjector(new DeviceIdProxy());
            addInjector(new GoogleAccountManagerProxy());
            addInjector(new AuthenticationProxy());
            addInjector(new AndroidIdProxy());
            addInjector(new AudioPermissionProxy());
            addInjector(new ILocationManagerProxy());
            addInjector(new IStorageManagerProxy());
            addInjector(new ILauncherAppsProxy());
            addInjector(new IJobServiceProxy());
            addInjector(new IAccessibilityManagerProxy());
            addInjector(new ITelephonyRegistryProxy());
            addInjector(new IDevicePolicyManagerProxy());
            addInjector(new IAccountManagerProxy());
            addInjector(new NetworkPermissionCompat());
            addInjector(new IConnectivityManagerProxy());
            addInjector(new IDnsResolverProxy());
                    addInjector(new IAttributionSourceProxy());
        addInjector(new IContentProviderProxy());
        addInjector(new ISettingsSystemProxy());
        addInjector(new ISystemSensorManagerProxy());
        
        
        addInjector(new IXiaomiAttributionSourceProxy());
        addInjector(new IXiaomiSettingsProxy());
        addInjector(new IXiaomiMiuiServicesProxy());
            addInjector(new IPhoneSubInfoProxy());
            addInjector(new IMediaRouterServiceProxy());
            addInjector(new IPowerManagerProxy());
            addInjector(new IContextHubServiceProxy());
            
            addInjector(new IVibratorServiceProxy());
            addInjector(new IPersistentDataBlockServiceProxy());
            addInjector(AppInstrumentation.get());
            
            addInjector(new IWifiManagerProxy());
            addInjector(new IWifiScannerProxy());
            addInjector(new ApkAssetsProxy());
            addInjector(new ResourcesManagerProxy());
            
            if (BuildCompat.isS()) {
                addInjector(new IActivityClientProxy(null));
                addInjector(new IVpnManagerProxy());
            }
            
            if (BuildCompat.isS()) {
                addInjector(new ISensitiveContentProtectionManagerProxy());
            }
            
            if (BuildCompat.isR()) {
                addInjector(new IPermissionManagerProxy());
            }
            
            if (BuildCompat.isQ()) {
                addInjector(new IActivityTaskManagerProxy());
            }
            
            if (BuildCompat.isPie()) {
                addInjector(new ISystemUpdateProxy());
            }
            
            if (BuildCompat.isOreo()) {
                addInjector(new IAutofillManagerProxy());
                addInjector(new IDeviceIdentifiersPolicyProxy());
                addInjector(new IStorageStatsManagerProxy());
            }
            
            if (BuildCompat.isN_MR1()) {
                addInjector(new IShortcutManagerProxy());
            }
            
            if (BuildCompat.isN()) {
                addInjector(new INetworkManagementServiceProxy());
            }
            
            if (BuildCompat.isM()) {
                addInjector(new IFingerprintManagerProxy());
                addInjector(new IGraphicsStatsProxy());
            }

            addInjector(new ISearchManagerProxy());
            
            if (BuildCompat.isL()) {
                addInjector(new IJobServiceProxy());
            }
        }
        injectAll();
    }

    public void checkEnv(Class<?> clazz) {
        IInjectHook iInjectHook = mInjectors.get(clazz);
        if (iInjectHook != null && iInjectHook.isBadEnv()) {
            Log.d(TAG, "checkEnv: " + clazz.getSimpleName() + " is bad env");
            iInjectHook.injectHook();
        }
    }

    public void checkAll() {
        for (Class<?> aClass : mInjectors.keySet()) {
            IInjectHook iInjectHook = mInjectors.get(aClass);
            if (iInjectHook != null && iInjectHook.isBadEnv()) {
                Log.d(TAG, "checkEnv: " + aClass.getSimpleName() + " is bad env");
                iInjectHook.injectHook();
            }
        }
    }

    void addInjector(IInjectHook injectHook) {
        mInjectors.put(injectHook.getClass(), injectHook);
    }

    void injectAll() {
        for (IInjectHook value : mInjectors.values()) {
            try {
                Slog.d(TAG, "hook: " + value);
                value.injectHook();
            } catch (Exception e) {
                Slog.d(TAG, "hook error: " + value);
                
                handleHookError(value, e);
            }
        }
    }

    
    private void handleHookError(IInjectHook hook, Exception e) {
        String hookName = hook.getClass().getSimpleName();
        
        
        Slog.e(TAG, "Hook failed: " + hookName + " - " + e.getMessage(), e);
        
        
        if (hookName.contains("ActivityManager") || 
            hookName.contains("PackageManager") ||
            hookName.contains("WebView") ||
            hookName.contains("ContentProvider")) {
            
            Slog.w(TAG, "Critical hook failed: " + hookName + ", attempting recovery");
            
            try {
                
                if (hook.isBadEnv()) {
                    Slog.d(TAG, "Attempting to recover hook: " + hookName);
                    hook.injectHook();
                }
            } catch (Exception recoveryException) {
                Slog.e(TAG, "Hook recovery failed: " + hookName, recoveryException);
            }
        }
    }

    
    public boolean areCriticalHooksInstalled() {
        String[] criticalHooks = {
            "IActivityManagerProxy",
            "IPackageManagerProxy",
            "IContentProviderProxy"
        };
        
        for (String hookName : criticalHooks) {
            boolean found = false;
            for (Class<?> hookClass : mInjectors.keySet()) {
                if (hookClass.getSimpleName().equals(hookName)) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                Slog.w(TAG, "Critical hook missing: " + hookName);
                return false;
            }
        }
        
        Slog.d(TAG, "All critical hooks are installed");
        return true;
    }

    
    public void reinitializeHooks() {
        Slog.d(TAG, "Reinitializing all hooks");
        
        
        mInjectors.clear();
        
        
        init();
        
        Slog.d(TAG, "Hook reinitialization completed");
    }
}
