# RelaxPractice - 焦虑缓解应用

一个帮助用户缓解焦虑症状的Android健康应用，提供三种科学的放松技巧。

## 功能特性

### 1. 4-2-6 呼吸法
- 缓慢用鼻吸气4秒，腹部鼓起
- 屏息2秒
- 缓慢用嘴呼气6秒
- 重复5-10分钟
- 激活副交感神经，降低心率，减少躯体化症状

### 2. 交替鼻孔呼吸
- 用拇指按住右鼻孔，左鼻孔吸气4秒
- 松开右鼻孔，按住左鼻呼气6秒
- 交替进行
- 平衡自主神经系统，适合日常压力累积时的快速放松

### 3. 5-4-3-2-1 感官锚定法
- 依次说出5种看到的物体
- 4种听到的声音
- 3种触感
- 2种气味
- 1种味道
- 将注意力从内部焦虑转移到外部环境，阻断思维反刍

## 技术实现

- **开发框架**: Android + Kotlin + Jetpack Compose
- **UI设计**: Material Design 3
- **架构模式**: MVVM
- **动画效果**: Compose Animation API
- **导航**: Navigation Compose

## 项目结构

```
app/
├── src/main/
│   ├── java/com/relaxpractice/
│   │   ├── MainActivity.kt
│   │   ├── navigation/
│   │   │   └── SetupNavGraph.kt
│   │   ├── screens/
│   │   │   ├── HomeScreen.kt
│   │   │   ├── Breathing426Screen.kt
│   │   │   ├── AlternateNostrilScreen.kt
│   │   │   └── GroundingScreen.kt
│   │   └── ui/theme/
│   │       ├── Theme.kt
│   │       ├── Color.kt
│   │       └── Type.kt
│   └── res/
│       ├── values/
│       │   ├── strings.xml
│       │   ├── colors.xml
│       │   └── themes.xml
│       └── layout/
└── build.gradle
```

## 使用说明

1. 打开应用，选择一种放松技巧
2. 按照屏幕上的指导进行练习
3. 使用开始/停止按钮控制练习进程
4. 完成练习后返回主界面选择其他技巧

## 构建要求

- Android Studio Hedgehog | 2023.1.1 或更高版本
- Kotlin 1.9.20+
- Android SDK API 24+
- Gradle 8.0+

## 健康效益

- **降低焦虑**: 通过科学的呼吸和感官锚定技巧
- **改善睡眠**: 规律的呼吸练习有助于放松
- **减轻压力**: 日常练习可提高压力管理能力
- **提升专注力**: 感官锚定法训练注意力控制

## 注意事项

- 请在安静、舒适的环境中进行练习
- 如有严重焦虑症状，请咨询专业医生
- 建议定期练习以达到最佳效果
