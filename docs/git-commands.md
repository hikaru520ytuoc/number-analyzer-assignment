# Git commands

## 1) Tạo repo local và commit chương trình
```bash
git init
git add .
git commit -m "feat: add NumberAnalyzer program with loop and branch"
```

## 2) Tạo issue 1 trên GitHub
Tiêu đề:
```text
Viết các ca kiểm thử JUnit để bao phủ tất cả các lệnh của chương trình
```

Sau đó commit phần giải quyết issue 1:
```bash
git add src/test/java/com/example/NumberAnalyzerStatementCoverageTest.java
git commit -m "test: add JUnit tests for statement coverage closes #1"
```

## 3) Tạo issue 2 trên GitHub
Tiêu đề:
```text
Viết các ca kiểm thử JUnit để bao phủ tất cả các đường đi trong chương trình
```

Sau đó commit phần giải quyết issue 2:
```bash
git add src/test/java/com/example/NumberAnalyzerPathCoverageTest.java
git commit -m "test: add JUnit tests for path coverage closes #2"
```

## 4) Thêm remote và push
```bash
git branch -M main
git remote add origin <YOUR_GITHUB_REPO_URL>
git push -u origin main
```
