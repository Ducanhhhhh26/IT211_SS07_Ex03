package springboot.demo_ss07.security;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OTPValidationAspect {

    @Around("@annotation(springboot.demo_ss07.security.RequiresOTP)")
    public Object validateOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        String otp = extractOtp(joinPoint.getArgs());
        String methodName = joinPoint.getSignature().getName();

        if (otp == null || otp.trim().isEmpty()) {
            return failureMessage(methodName, "Thiếu OTP");
        }

        if (!verifyOtp(otp)) {
            return failureMessage(methodName, "Sai OTP");
        }

        return joinPoint.proceed();
    }

    private boolean verifyOtp(String otp) {
        return "123456".equals(otp);
    }

    private String extractOtp(Object[] args) {
        if (args == null || args.length == 0) {
            return null;
        }
        Object otpCandidate = args[args.length - 1];
        if (otpCandidate instanceof String value) {
            return value;
        }
        return null;
    }

    private String failureMessage(String methodName, String reason) {
        if ("withdraw".equals(methodName)) {
            return "Rút tiền thất bại: " + reason;
        }
        if ("transfer".equals(methodName)) {
            return "Chuyển khoản thất bại: " + reason;
        }
        return "Giao dịch thất bại: " + reason;
    }
}
