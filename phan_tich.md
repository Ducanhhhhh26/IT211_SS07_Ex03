# Phan tich yeu cau OTP theo SRS

## 1) Input/Output

### Input
- `withdraw(double amount, String otp)`
  - `amount`: so tien rut.
  - `otp`: ma OTP do user nhap.
- `transfer(String toUser, double amount, String otp)`
  - `toUser`: tai khoan nhan.
  - `amount`: so tien chuyen.
  - `otp`: ma OTP do user nhap.
- `getBalance()`
  - khong co OTP.

### Output
- `withdraw`
  - Thanh cong: `"Rút tiền thành công"`
  - That bai OTP rong/null: `"Rút tiền thất bại: Thiếu OTP"`
  - That bai OTP sai: `"Rút tiền thất bại: Sai OTP"`
- `transfer`
  - Thanh cong: `"Chuyển khoản thành công"`
  - That bai OTP rong/null: `"Chuyển khoản thất bại: Thiếu OTP"`
  - That bai OTP sai: `"Chuyển khoản thất bại: Sai OTP"`
- `getBalance`
  - `"Số dư hiện tại: 1000000"`

## 2) Vi sao dung Custom Annotation @RequiresOTP tot hon pointcut theo ten ham

- Ro nghia nghiep vu: Nhin vao method co `@RequiresOTP` la biet giao dich nay can OTP, khong phu thuoc quy uoc dat ten.
- Giam roi ro doi ten ham: Neu doi `withdraw` thanh `cashOut`, pointcut theo ten co the vo hieu; annotation van dung.
- Tranh bat nham method: Pointcut theo pattern ten (vi du `*transfer*`) de match nham method khong can OTP.
- De mo rong: Them giao dich moi chi can gan annotation, khong can sua lai regex/pattern pointcut.
- Tach biet concern: Service giu business logic, security gom 1 noi trong Aspect -> de maintain, de test, tranh copy-paste.

## 3) Thuc thi da lam

- Tao `@RequiresOTP` de danh dau method can OTP.
- Tao `OTPValidationAspect`:
  - Quet tat ca method co `@RequiresOTP`.
  - Chan xu ly khi OTP null/rong.
  - Chan xu ly khi OTP sai.
- Xoa logic verify OTP thu cong khoi service methods.
- Viet test cho cac case: null OTP, blank OTP, sai OTP, dung OTP, va `getBalance` khong can OTP.
