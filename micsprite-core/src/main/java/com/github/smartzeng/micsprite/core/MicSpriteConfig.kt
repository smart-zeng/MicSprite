package com.github.smartzeng.micsprite.core


object MicSpriteConfig {

    @JvmStatic
    @Volatile
    var logger: MicSpriteLogger = DefaultLogger()


    @JvmStatic
    @Volatile
    var fileProvider: MicSpriteFileProvider = DefaultMicSpriteFileProvider

    @JvmStatic
    @Volatile
    var frameSizePx: Int = 128


    @JvmStatic
    @Volatile
    var headwearScale: Float = 64f / 48f

    @JvmStatic
    fun headwearScaleOf(avatarPx: Float, headwearPx: Float): Float {
        if (avatarPx <= 0f) return 1f
        return headwearPx / avatarPx
    }

    @JvmStatic
    @Volatile
    var bakeTimeoutMs: Long = 30_000L

    @JvmStatic
    @Volatile
    var svgaBakeTimeoutMs: Long = 10_000L

    /**
     * 同时进行的解码/烘焙数量。下载仍走 IO，不受这个值限制。
     * 单核为 1；多核会留一核给界面和 GL，上限 4。
     */
    @JvmStatic
    @Volatile
    var bakeParallelism: Int = defaultBakeParallelism()

    @JvmStatic
    fun defaultBakeParallelism(): Int {
        val cores = Runtime.getRuntime().availableProcessors().coerceAtLeast(1)
        if (cores <= 1) return 1
        return (cores - 1).coerceAtMost(4)
    }

    @JvmStatic
    @Volatile
    var cacheVersion: Int = 1


    @JvmStatic
    @Volatile
    var stripDiskMaxBytes: Long = 64L * 1024 * 1024


    @JvmStatic
    @Volatile
    var stripDiskMaxEntries: Int = 30


    @JvmStatic
    @Volatile
    var stripCacheQuality: Int = 75

    @JvmStatic
    fun requireFileProvider(): MicSpriteFileProvider = fileProvider
}
