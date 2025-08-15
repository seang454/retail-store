package kh.edu.rupp.retailstore.dto.user;

public record ResetPassword(
        String phoneNumber,
        String oldPassword,
        String newPassword
) {
}
