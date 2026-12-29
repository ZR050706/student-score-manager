# 学生成绩管理系统（Java 控制台版）

一个用纯 Java 写的控制台学生成绩管理系统，覆盖面向对象、集合、文件 IO、异常处理、Lambda/Stream 等核心基础知识，适合 Java 初学者作为练手项目。

## 功能

- 添加学生（学号、姓名、语文/数学/英语成绩）
- 查看全部学生
- 按学号查找
- 修改成绩
- 删除学生（带确认）
- 按总分排序（从高到低）
- 统计分析（各科平均分、总分最高者、及格率）
- 数据自动保存到文件，下次启动自动加载
- 输入校验：非法输入提示重试，程序不会崩溃

## 技术栈

- Java 8+
- 控制台交互（`Scanner`）
- 集合框架（`ArrayList`）
- 文件 IO（`BufferedReader` / `BufferedWriter`，UTF-8）
- Lambda 与 Stream API（排序、统计）
- 面向对象：封装、静态工厂方法、职责分离

## 运行方式

需要 JDK 8 或以上。

### 方式一：命令行

```bash
javac -encoding UTF-8 src/main/java/org/example/*.java
java -cp src/main/java org.example.Main
```

### 方式二：IDEA

直接用 IDEA 打开项目，运行 `org.example.Main` 的 `main` 方法。

## 使用说明

启动后显示菜单：

```
===== 学生成绩管理系统 =====
1. 查看全部
2. 添加学生
3. 按学号查找
4. 修改成绩
5. 删除学生
6. 按总分排序
7. 统计分析
0. 退出
```

- 输入数字选择对应功能
- 输入 `0` 退出，退出时会**自动保存数据**
- 数据保存在项目根目录的 `students.txt`，每行一个学生，格式为 `学号,姓名,语文,数学,英语`

## 项目结构

```
student-score-manager/
├── src/main/java/org/example/
│   ├── Main.java             # 程序入口，只负责创建管理器并启动
│   ├── StudentManager.java   # 业务逻辑：增删改查、排序统计、文件读写
│   └── Student.java          # 学生实体：字段、getter/setter、toString、文本转换
├── students.txt              # 数据文件（运行后生成）
├── pom.xml                   # Maven 配置（如使用 Maven）
├── .gitignore
└── README.md
```

## 设计说明

项目按职责分为三层：

| 类 | 职责 |
|---|---|
| `Student` | 数据实体，只管自己的字段和文本转换（`toLine` / `fromLine`） |
| `StudentManager` | 持有学生列表和 `Scanner`，封装所有业务逻辑 |
| `Main` | 入口，只有一行 `new StudentManager().start()` |

`StudentManager` 的 `students` 和 `sc` 是私有字段，业务方法直接访问，外部只能通过 `start()` 入口操作，体现封装思想。

## 学习要点

这个项目按 8 个阶段逐步构建，涵盖：

1. 类与对象、封装、`toString`
2. `ArrayList` + 菜单循环
3. 增查功能、方法拆分、`equals` 比较
4. 改删功能、setter、`removeIf` 安全删除
5. `Comparator` 排序、Stream 统计
6. 文件持久化、`try-with-resources`、UTF-8 编码
7. 输入校验、循环重试、异常兜底
8. 重构：把数据和业务收进 `StudentManager` 对象

## 可扩展方向

- 增加科目（用 `Map<String, Double>` 动态支持）
- 增加班级/年级字段，支持按班级筛选
- 导出 CSV 方便用 Excel 打开
- 增加登录功能（练习 `HashMap`）
- 升级为 Swing / JavaFX 图形界面

## License

MIT
