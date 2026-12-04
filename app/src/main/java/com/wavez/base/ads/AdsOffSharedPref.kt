// /cc: cả file này do Claude thêm, dùng để tắt quảng cáo.
// Khi Ads.ENABLED = false, mọi cờ quảng cáo bên dưới đều đọc ra false,
// nên không quảng cáo nào được tải hay hiện. Các giá trị khác (ngôn ngữ, VIP...) vẫn như cũ.
package com.wavez.base.ads

import com.wavez.base.storage.SharedPref
import kotlin.reflect.KMutableProperty0
import kotlin.reflect.KProperty

class AdsOffSharedPref(private val real: SharedPref) : SharedPref by real {

    // Cổng chính: mọi hàm tải quảng cáo đều kiểm tra cờ này trước.
    override var canRequestAds by off(real::canRequestAds)

    // Các cờ bật/tắt của từng vị trí.
    override var bannerSplashOnOff by off(real::bannerSplashOnOff)
    override var bannerHomeOnOff by off(real::bannerHomeOnOff)
    override var bannerInAppOnOff by off(real::bannerInAppOnOff)
    override var bannerPlayingOnOff by off(real::bannerPlayingOnOff)
    override var interSplashOnOff by off(real::interSplashOnOff)
    override var interClickOnOff by off(real::interClickOnOff)
    override var appOpenResumeOnOff by off(real::appOpenResumeOnOff)
    override var nativeLanguage1OnOff by off(real::nativeLanguage1OnOff)
    override var nativeLanguage2OnOff by off(real::nativeLanguage2OnOff)
    override var nativeOnboarding1OnOff by off(real::nativeOnboarding1OnOff)
    override var nativeOnb1ClickOnOff by off(real::nativeOnb1ClickOnOff)
    override var nativeFull1OnOff by off(real::nativeFull1OnOff)
    override var nativeFull2OnOff by off(real::nativeFull2OnOff)
    override var nativeHomeOnOff by off(real::nativeHomeOnOff)
    override var nativeAddOnOff by off(real::nativeAddOnOff)
    override var nativeInAppOnOff by off(real::nativeInAppOnOff)

    // Không tự tải lại native theo chu kỳ.
    override fun getNativeAdPositionConfig(positionKey: String) = NativeAdPositionConfig.DEFAULT

    private fun off(flag: KMutableProperty0<Boolean>) = AlwaysOff(flag)

    /** Đọc luôn ra false; ghi thì vẫn lưu thật, để khi bật quảng cáo lại giá trị vẫn đúng. */
    private class AlwaysOff(private val flag: KMutableProperty0<Boolean>) {
        operator fun getValue(thisRef: Any?, property: KProperty<*>): Boolean = false
        operator fun setValue(thisRef: Any?, property: KProperty<*>, value: Boolean) = flag.set(value)
    }
}
