# Hybrid · 夜航 表盘（Watch Face Format v2）

亮屏：指针 + 日期 + 下一个日程 + 3 个数据位
息屏：只显示数字时间和日期（黑底灰字）
电量 < 15%：自动隐藏秒针

## 构建
1. 用 Android Studio 打开本文件夹（会自动补全 Gradle Wrapper）
2. 创建 Wear OS 模拟器（API 34，圆形）或连接手表
3. 运行 `./gradlew :watchface:installDebug`，在手表上长按表盘选择 "Hybrid · 夜航"

## 修改
- 配色：res/raw/watchface.xml → ColorConfiguration
- 指针图片：res/drawable-nodpi/*_hand.png（白色，由主题色着色）
- 默认数据源：ComplicationSlot 的 defaultSystemProvider

## 上架前
- 把 applicationId 改成你自己的唯一包名
- 用 Google 的 WFF Validator 检查 watchface.xml
- 用真机截一张预览图替换 preview.png
