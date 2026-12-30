# Lab 01: Kiểm thử đơn vị với JUnit 6

Bài thực hành kiểm thử đơn vị (Unit Testing) trên nền tảng Java và Apache Maven, áp dụng mô hình **AAA (Arrange – Act – Assert)** và các kỹ thuật tham số hóa dữ liệu của JUnit Jupiter (`@Test`, `@ParameterizedTest`, `@ValueSource`, `@CsvSource`).

## Thông tin tác giả

- **Tác giả:** Lê Hoàng Phúc
- **Liên hệ:** phuc052005@gmail.com

## Môi trường & Công cụ

- **JDK:** 21
- **Build Tool:** Apache Maven
- **Testing Framework:** JUnit Jupiter `6.1.1` (quản lý đồng bộ phiên bản qua `junit-bom`)
- **Test Runner:** `maven-surefire-plugin:3.5.3` (cấu hình UTF-8 cho output)
- **IDE:** Apache NetBeans

## Cấu trúc thư mục

```text
Lab01/
├── Lab01_JUnit/                  # Kiểm thử đơn vị cơ bản & bài tập mở rộng
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── App.java          # Kiểm tra số chẵn (isEvenNumber)
│       │   └── MathUtils.java    # Kiểm tra số nguyên tố (isPrime), tìm max 3 số (max)
│       └── test/java/fpoly/
│           ├── TestJUnit.java    # Kiểm tra cấu hình JUnit cơ bản
│           ├── AppTest.java      # Parameterized test với @ValueSource
│           └── MathUtilsTest.java# Parameterized test với @ValueSource & @CsvSource
├── Lab01_ThucHanh/               # Bài thực hành Unit Test & xử lý chuỗi
│   ├── pom.xml
│   └── src/
│       ├── main/java/fpoly/
│       │   ├── MayTinh.java      # Các phép toán cơ bản & kiểm tra số dương
│       │   └── ChuoiTienIch.java # Đảo ngược, kiểm tra đối xứng, đếm nguyên âm
│       └── test/java/fpoly/
│           ├── MayTinhTest.java      # Unit test cơ bản với @Test
│           ├── MayTinhCsvTest.java   # Data-driven test với @CsvSource
│           └── ChuoiTienIchTest.java # Kết hợp @Test, @ValueSource, @CsvSource
└── README.md
```

## Tổng hợp kết quả thực thi

Cả hai dự án đều đạt trạng thái `BUILD SUCCESS` khi chạy toàn bộ test suite (`mvn test` hoặc `Test Project`).

| Dự án            | Test Class         | Kỹ thuật JUnit                              | Tests Run | Failures | Errors | Skipped | Kết quả  |
| ---------------- | ------------------ | ------------------------------------------- | :-------: | :------: | :----: | :-----: | :------: |
| `Lab01_JUnit`    | `TestJUnit`        | `@Test`, `assertEquals`                     |     1     |    0     |   0    |    0    |   PASS   |
| `Lab01_JUnit`    | `AppTest`          | `@ParameterizedTest`, `@ValueSource`        |     2     |    0     |   0    |    0    |   PASS   |
| `Lab01_JUnit`    | `MathUtilsTest`    | `@ValueSource`, `@CsvSource`                |    15     |    0     |   0    |    0    |   PASS   |
| `Lab01_ThucHanh` | `MayTinhTest`      | `@Test`, `assertEquals`, `assertTrue/False` |     4     |    0     |   0    |    0    |   PASS   |
| `Lab01_ThucHanh` | `MayTinhCsvTest`   | `@ParameterizedTest`, `@CsvSource`          |     5     |    0     |   0    |    0    |   PASS   |
| `Lab01_ThucHanh` | `ChuoiTienIchTest` | `@Test`, `@ValueSource`, `@CsvSource`       |     9     |    0     |   0    |    0    |   PASS   |
| **Tổng cộng**    | **6 Test Classes** |                                             |  **36**   |  **0**   | **0**  |  **0**  | **PASS** |

## Đặc tả Test Case

### 1. `Lab01_JUnit`

**`App.isEvenNumber(int input)`**

| Mã TC | Mô tả                              | Đầu vào | Mong đợi | Thực tế |   Trạng thái    |
| ----- | ---------------------------------- | ------- | -------- | ------- | :-------------: |
| TC01  | Số chẵn dương nhỏ                  | `2`     | `true`   | `true`  |      PASS       |
| TC02  | Số chẵn dương                      | `4`     | `true`   | `true`  |      PASS       |
| TC03  | Số lẻ _(kiểm chứng thông báo lỗi)_ | `3`     | `false`  | `false` | Verified FAIL\* |

_\*Ghi chú TC03: Đã cố ý truyền giá trị `3` vào `@ValueSource` với `assertTrue` để kiểm chứng ngoại lệ `AssertionFailedError: expected: <true> but was: <false>`, sau đó khôi phục bộ dữ liệu `{2, 4}` cho bản build cuối cùng._

**`MathUtils.isPrime(int n)` & `MathUtils.max(int a, int b, int c)`**

| Phương thức | Nhóm kiểm thử       | Bộ dữ liệu                      | Mong đợi      | Lý do chọn dữ liệu                             | Trạng thái |
| ----------- | ------------------- | ------------------------------- | ------------- | ---------------------------------------------- | :--------: |
| `isPrime`   | Số nguyên tố        | `2, 3, 5, 13, 97`               | `true`        | Biên nhỏ nhất (`2`) và số nguyên tố lớn (`97`) |    PASS    |
| `isPrime`   | Không nguyên tố     | `-5, 0, 1, 4, 100`              | `false`       | Số âm, giá trị biên (`0`, `1`) và hợp số       |    PASS    |
| `max`       | Vị trí số lớn nhất  | `(1,2,3)`, `(9,2,3)`, `(1,8,3)` | `3`, `9`, `8` | Số lớn nhất nằm lần lượt ở vị trí 3, 1, 2      |    PASS    |
| `max`       | Trường hợp đặc biệt | `(-1,-2,-3)`, `(5,5,5)`         | `-1`, `5`     | Toàn bộ số âm; ba giá trị bằng nhau            |    PASS    |

### 2. `Lab01_ThucHanh`

**`MayTinh` (`MayTinhTest`)**

| Mã TC | Phương thức             | Đầu vào | Mong đợi | Thực tế | Trạng thái |
| ----- | ----------------------- | ------- | -------- | ------- | :--------: |
| MT01  | `cong(a, b)`            | `2, 3`  | `5`      | `5`     |    PASS    |
| MT02  | `tru(a, b)`             | `2, 3`  | `-1`     | `-1`    |    PASS    |
| MT03  | `nhan(a, b)`            | `7, 0`  | `0`      | `0`     |    PASS    |
| MT04  | `laSoDuong(n)`          | `10`    | `true`   | `true`  |    PASS    |
| MT05  | `laSoDuong(n)` _(biên)_ | `0`     | `false`  | `false` |    PASS    |
| MT06  | `laSoDuong(n)`          | `-4`    | `false`  | `false` |    PASS    |

**`MayTinh.cong(a, b)` (`MayTinhCsvTest`)**

| Mã TC |  `a`   |  `b`   | Mong đợi | Ghi chú         | Trạng thái |
| ----- | :----: | :----: | :------: | --------------- | :--------: |
| CS01  |  `1`   |  `2`   |   `3`    | Hai số dương    |    PASS    |
| CS02  |  `0`   |  `0`   |   `0`    | Giá trị biên 0  |    PASS    |
| CS03  |  `-5`  |  `5`   |   `0`    | Hai số đối nhau |    PASS    |
| CS04  |  `-3`  |  `-4`  |   `-7`   | Hai số âm       |    PASS    |
| CS05  | `1000` | `2000` |  `3000`  | Số nguyên lớn   |    PASS    |

**`ChuoiTienIch` (`ChuoiTienIchTest`)**

| Mã TC     | Phương thức      | Đầu vào                               | Mong đợi           | Kỹ thuật       | Trạng thái |
| --------- | ---------------- | ------------------------------------- | ------------------ | -------------- | :--------: |
| CT01      | `daoNguoc(s)`    | `"abc"`                               | `"cba"`            | `@Test`        |    PASS    |
| CT02–CT05 | `laDoiXung(s)`   | `"aba"`, `"Level"`, `"radar"`, `"x"`  | `true`             | `@ValueSource` |    PASS    |
| CT06–CT09 | `demNguyenAm(s)` | `"java"`, `"fpoly"`, `"xyz"`, `"bcd"` | `2`, `2`, `1`, `0` | `@CsvSource`   |    PASS    |

## Hướng dẫn chạy kiểm thử

### Chạy bằng Maven CLI

```bash
# Chạy test suite của Lab01_JUnit (18 tests)
cd Lab01_JUnit
mvn test

# Chạy test suite của Lab01_ThucHanh (18 tests)
cd ../Lab01_ThucHanh
mvn test
```

### Chạy bằng Apache NetBeans

1. Chọn **File > Open Project...** và mở `Lab01_JUnit` hoặc `Lab01_ThucHanh`.
2. Đợi Maven tự động đồng bộ thư viện từ `pom.xml`.
3. Chọn dự án ở cửa sổ **Projects**, nhấn `Alt + F6` (hoặc **Run > Test Project**) để chạy toàn bộ test suite.
