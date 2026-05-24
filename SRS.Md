1. Bối cảnh & Nghiệp vụ:

App Fintech của bạn có nhiều loại giao dịch: Rút tiền (withdraw), Chuyển khoản (transfer), và Xem số dư (getBalance).

2. Quy tắc nghiệp vụ:

Giao dịch nhạy cảm (Rút tiền, Chuyển khoản) BẮT BUỘC phải xác thực mã OTP.
Giao dịch Xem số dư KHÔNG cần OTP để tiện lợi cho user.
Bẫy dữ liệu: Hệ thống phải trả về lỗi nếu khách hàng không nhập OTP (truyền chuỗi rỗng hoặc null).
3. Vấn đề hiện tại:

Logic if (!verifyOtp(otp)) bị viết lặp đi lặp lại ở đầu mỗi hàm giao dịch nhạy cảm, trộn lẫn logic bảo mật vào logic kinh doanh chính. Khi có thêm hàm giao dịch mới, dev phải copy-paste code này rất dễ sai sót.

4. Mã nguồn (Hiện trường giả):

public String withdraw(double amount, String otp) {

        if (!verifyOtp(otp)) { // Lặp mã

            return "Rút tiền thất bại: Sai OTP";

        }

        return "Rút tiền thành công";

    }

    public String transfer(String toUser, double amount, String otp) {

        if (!verifyOtp(otp)) { // Lặp mã

            return "Chuyển khoản thất bại: Sai OTP";

        }

        return "Chuyển khoản thành công";

    }



5. Yêu cầu nộp bài:

Phân tích:
File: Tạo 1 file phan_tich.md hoặc phan_tich.txt ở thư mục root của dự án (cùng cấp với build.gradle)
Yêu cầu: Định nghĩa Input/Output. Tại sao dùng Custom Annotation để đánh dấu hàm cần bảo mật lại tối ưu hơn việc dùng Pointcut quét theo tên hàm thông thường?
Thực thi:
Tạo một annotation tùy chỉnh @RequiresOTP. Đánh dấu nó lên hàm withdraw và transfer.
Viết một Aspect xử lý bảo mật. Quét các hàm có @RequiresOTP và thực hiện chặn kiểm tra OTP.
Xóa toàn bộ logic verifyOtp thủ công trong các hàm Service. Xử lý triệt để bẫy dữ liệu (OTP rỗng).