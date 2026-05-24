package springboot.demo_ss07;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import springboot.demo_ss07.service.TransactionService;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class DemoSs07ApplicationTests {

    @Autowired
    private TransactionService transactionService;

    @Test
    void contextLoads() {
    }

    @Test
    void withdraw_ShouldFail_WhenOtpIsNull() {
        String result = transactionService.withdraw(100000, null);
        assertEquals("Rút tiền thất bại: Thiếu OTP", result);
    }

    @Test
    void transfer_ShouldFail_WhenOtpIsBlank() {
        String result = transactionService.transfer("user_b", 50000, "   ");
        assertEquals("Chuyển khoản thất bại: Thiếu OTP", result);
    }

    @Test
    void withdraw_ShouldFail_WhenOtpIsInvalid() {
        String result = transactionService.withdraw(100000, "000000");
        assertEquals("Rút tiền thất bại: Sai OTP", result);
    }

    @Test
    void transfer_ShouldSucceed_WhenOtpIsValid() {
        String result = transactionService.transfer("user_b", 50000, "123456");
        assertEquals("Chuyển khoản thành công", result);
    }

    @Test
    void getBalance_ShouldNotRequireOtp() {
        String result = transactionService.getBalance();
        assertEquals("Số dư hiện tại: 1000000", result);
    }

}
