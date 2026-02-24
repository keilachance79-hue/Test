# CarController (Android)

一个用于控制 STM32 小车的 Android App（Jetpack Compose）。

## 功能
- 登录界面（演示账号：`admin / 123456`）
- 主控界面
  - 前进 / 后退 / 左转 / 右转 / 急停 / 鸣笛
  - TCP 与蓝牙双通道发送控制命令

## STM32 协议建议
App 默认发送纯文本命令，每条命令一行，例如：
- `MOVE:FWD`
- `MOVE:BWD`
- `MOVE:LEFT`
- `MOVE:RIGHT`
- `MOVE:STOP`
- `ACT:HORN`

你可以在 STM32 侧通过串口转 Wi-Fi（ESP8266/ESP32）或蓝牙串口模块（HC-05）解析这些命令。

## 快速开始
1. 用 Android Studio 打开本项目。
2. 同步 Gradle。
3. 运行到 Android 真机（蓝牙控制建议真机测试）。

> 该仓库为了快速演示，登录流程使用本地校验；可按需接入你的后端鉴权接口。
