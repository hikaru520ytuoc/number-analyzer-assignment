# Number Analyzer

Đây là một project Java Maven nhỏ để đáp ứng yêu cầu:

- Có ít nhất một vòng lặp
- Có ít nhất một lệnh rẽ nhánh
- Có kiểm thử JUnit cho bao phủ lệnh
- Có kiểm thử JUnit cho bao phủ đường đi

## Cấu trúc logic

Phương thức `analyzeTwoNumbers(int first, int second)`:

- Duyệt 2 số bằng vòng lặp `for`
- Nếu số chẵn thì cộng 2 điểm, nếu số lẻ thì cộng 1 điểm
- Nếu tổng điểm >= 4 thì trả về `HIGH`, ngược lại trả về `LOW`

## Các đường đi hữu hạn

Do vòng lặp luôn chạy đúng 2 lần, nên có 4 đường đi cần kiểm thử:

1. even -> even -> HIGH
2. even -> odd -> LOW
3. odd -> even -> LOW
4. odd -> odd -> LOW

## Chạy project

```bash
mvn clean test
mvn exec:java -Dexec.mainClass="com.example.NumberAnalyzer"
```

## Gợi ý commit

1. `feat: add NumberAnalyzer program with loop and branch`
2. `test: add JUnit tests for statement coverage closes #1`
3. `test: add JUnit tests for path coverage closes #2`
