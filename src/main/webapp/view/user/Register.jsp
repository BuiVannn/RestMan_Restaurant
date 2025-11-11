<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng Ký - RestMan</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 20px;
        }

        .register-container {
            background: white;
            border-radius: 16px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.15);
            width: 100%;
            max-width: 500px;
            overflow: hidden;
        }

        /* Header */
        .register-header {
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            padding: 40px 30px;
            text-align: center;
            color: white;
        }

        .register-header h1 {
            font-size: 32px;
            margin-bottom: 10px;
            display: flex;
            align-items: center;
            justify-content: center;
            gap: 10px;
        }

        .register-header p {
            font-size: 14px;
            opacity: 0.9;
        }

        /* Form */
        .register-form {
            padding: 40px 30px;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #333;
            font-size: 14px;
        }

        .form-group label .required {
            color: #f44336;
        }

        .input-wrapper {
            position: relative;
        }

        .input-icon {
            position: absolute;
            left: 15px;
            top: 50%;
            transform: translateY(-50%);
            color: #1e88e5;
            font-size: 18px;
        }

        .form-group input {
            width: 100%;
            padding: 12px 15px 12px 45px;
            border: 2px solid #e0e0e0;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s;
        }

        .form-group input:focus {
            outline: none;
            border-color: #1e88e5;
            box-shadow: 0 0 0 3px rgba(30, 136, 229, 0.1);
        }

        .form-group input::placeholder {
            color: #999;
        }

        /* Error Message */
        .error-message {
            background: #ffebee;
            color: #c62828;
            padding: 12px 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-size: 14px;
            display: flex;
            align-items: center;
            gap: 10px;
            animation: shake 0.5s;
        }

        @keyframes shake {
            0%, 100% { transform: translateX(0); }
            25% { transform: translateX(-10px); }
            75% { transform: translateX(10px); }
        }

        /* Submit Button */
        .btn-register {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #1e88e5 0%, #1565c0 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 700;
            cursor: pointer;
            transition: all 0.3s;
        }

        .btn-register:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(30, 136, 229, 0.3);
        }

        .btn-register:active {
            transform: translateY(0);
        }

        /* Footer */
        .register-footer {
            text-align: center;
            padding: 20px 30px 30px 30px;
            color: #666;
            font-size: 14px;
        }

        .register-footer a {
            color: #1e88e5;
            text-decoration: none;
            font-weight: 600;
            transition: all 0.3s;
        }

        .register-footer a:hover {
            color: #1565c0;
            text-decoration: underline;
        }

        /* Password Strength Indicator */
        .password-strength {
            margin-top: 8px;
            height: 4px;
            background: #e0e0e0;
            border-radius: 2px;
            overflow: hidden;
            display: none;
        }

        .password-strength-bar {
            height: 100%;
            transition: all 0.3s;
        }

        .password-strength.show {
            display: block;
        }

        /* Responsive */
        @media (max-width: 576px) {
            .register-container {
                border-radius: 0;
            }

            .register-header {
                padding: 30px 20px;
            }

            .register-header h1 {
                font-size: 24px;
            }

            .register-form {
                padding: 30px 20px;
            }
        }
    </style>
</head>
<body>
    <div class="register-container">
        <!-- Header -->
        <div class="register-header">
            <h1>
                <span>🏪</span>
                <span>RestMan</span>
            </h1>
            <p>Tạo tài khoản mới để bắt đầu</p>
        </div>

        <!-- Form -->
        <form action="${pageContext.request.contextPath}/register" method="post" class="register-form">
            <!-- Error Message -->
            <c:if test="${not empty errorMessage}">
                <div class="error-message">
                    <span>⚠️</span>
                    <span>${errorMessage}</span>
                </div>
            </c:if>

            <!-- Full Name -->
            <div class="form-group">
                <label for="fullName">Họ và tên <span class="required">*</span></label>
                <div class="input-wrapper">
                    <span class="input-icon">👤</span>
                    <input type="text"
                           id="fullName"
                           name="fullName"
                           placeholder="Nhập họ và tên của bạn"
                           value="${param.fullName}"
                           required>
                </div>
            </div>

            <!-- Username -->
            <div class="form-group">
                <label for="username">Tên đăng nhập <span class="required">*</span></label>
                <div class="input-wrapper">
                    <span class="input-icon">🔑</span>
                    <input type="text"
                           id="username"
                           name="username"
                           placeholder="Chọn tên đăng nhập"
                           value="${param.username}"
                           pattern="[a-zA-Z0-9_]{4,20}"
                           title="Tên đăng nhập phải từ 4-20 ký tự, chỉ chứa chữ, số và dấu gạch dưới"
                           required>
                </div>
            </div>

            <!-- Password -->
            <div class="form-group">
                <label for="password">Mật khẩu <span class="required">*</span></label>
                <div class="input-wrapper">
                    <span class="input-icon">🔒</span>
                    <input type="password"
                           id="password"
                           name="password"
                           placeholder="Tạo mật khẩu mạnh"
                           minlength="6"
                           required>
                </div>
                <div class="password-strength" id="passwordStrength">
                    <div class="password-strength-bar" id="passwordStrengthBar"></div>
                </div>
            </div>

            <!-- Email -->
            <div class="form-group">
                <label for="email">Email <span class="required">*</span></label>
                <div class="input-wrapper">
                    <span class="input-icon">📧</span>
                    <input type="email"
                           id="email"
                           name="email"
                           placeholder="Email của bạn"
                           value="${param.email}"
                           required>
                </div>
            </div>

            <!-- Phone -->
            <div class="form-group">
                <label for="phone">Số điện thoại <span class="required">*</span></label>
                <div class="input-wrapper">
                    <span class="input-icon">📱</span>
                    <input type="tel"
                           id="phone"
                           name="phone"
                           placeholder="Số điện thoại của bạn"
                           value="${param.phone}"
                           pattern="[0-9]{10,11}"
                           title="Số điện thoại phải có 10-11 chữ số"
                           required>
                </div>
            </div>

            <!-- Submit Button -->
            <button type="submit" class="btn-register">
                Đăng Ký
            </button>
        </form>

        <!-- Footer -->
        <div class="register-footer">
            Đã có tài khoản? <a href="${pageContext.request.contextPath}/view/user/Login.jsp">Đăng nhập ngay</a>
        </div>
    </div>

    <script>
        // Password strength indicator
        const password = document.getElementById('password');
        const strengthIndicator = document.getElementById('passwordStrength');
        const strengthBar = document.getElementById('passwordStrengthBar');

        password.addEventListener('input', function() {
            const value = this.value;

            if (value.length === 0) {
                strengthIndicator.classList.remove('show');
                return;
            }

            strengthIndicator.classList.add('show');

            let strength = 0;

            // Length
            if (value.length >= 6) strength += 25;
            if (value.length >= 10) strength += 25;

            // Contains number
            if (/[0-9]/.test(value)) strength += 25;

            // Contains special char or uppercase
            if (/[A-Z]/.test(value) || /[^a-zA-Z0-9]/.test(value)) strength += 25;

            strengthBar.style.width = strength + '%';

            if (strength <= 25) {
                strengthBar.style.background = '#f44336';
            } else if (strength <= 50) {
                strengthBar.style.background = '#ff9800';
            } else if (strength <= 75) {
                strengthBar.style.background = '#fdd835';
            } else {
                strengthBar.style.background = '#4caf50';
            }
        });

        // Prevent spaces in username
        document.getElementById('username').addEventListener('input', function() {
            this.value = this.value.replace(/\s/g, '');
        });
    </script>
</body>
</html>
