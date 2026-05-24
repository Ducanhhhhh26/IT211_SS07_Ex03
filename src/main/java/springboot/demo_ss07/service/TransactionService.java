package springboot.demo_ss07.service;

import org.springframework.stereotype.Service;
import springboot.demo_ss07.security.RequiresOTP;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công";
    }

    public String getBalance() {
        return "Số dư hiện tại: 1000000";
    }
}
