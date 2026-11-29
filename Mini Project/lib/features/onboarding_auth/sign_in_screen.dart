import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../shared/widgets/botanical_emblem.dart';
import '../../shared/widgets/neurova_button.dart';
import '../../shared/widgets/neurova_text_field.dart';

class SignInScreen extends StatefulWidget {
  final VoidCallback onSignInSuccess;
  final VoidCallback onCreateAccountClick;
  final ValueChanged<UserRole> onQuickDemoLogin;
  final VoidCallback onBack;

  const SignInScreen({
    super.key,
    required this.onSignInSuccess,
    required this.onCreateAccountClick,
    required this.onQuickDemoLogin,
    required this.onBack,
  });

  @override
  State<SignInScreen> createState() => _SignInScreenState();
}

class _SignInScreenState extends State<SignInScreen> {
  final _emailController = TextEditingController(text: 'user@neurova.demo');
  final _passwordController = TextEditingController(text: 'password123');

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Sign In'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Center(
                child: BotanicalEmblem(size: 46, leafColor: AppColors.sage),
              ),
              const SizedBox(height: 20),
              const Text(
                'Welcome Back',
                style: TextStyle(
                  fontSize: 26,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 6),
              const Text(
                'Enter your credentials to access your secure portal.',
                style: TextStyle(
                  fontSize: 13,
                  color: AppColors.textSecondary,
                ),
              ),
              const SizedBox(height: 28),

              NeurovaTextField(
                controller: _emailController,
                label: 'Email Address',
                placeholder: 'sarah.m@example.com',
                leadingIcon: const Icon(Icons.email_outlined, color: AppColors.navy, size: 20),
                keyboardType: TextInputType.emailAddress,
              ),
              const SizedBox(height: 16),
              NeurovaTextField(
                controller: _passwordController,
                label: 'Password',
                placeholder: '••••••••',
                isPassword: true,
                leadingIcon: const Icon(Icons.lock_outline_rounded, color: AppColors.navy, size: 20),
              ),
              const SizedBox(height: 12),

              Align(
                alignment: Alignment.centerRight,
                child: TextButton(
                  onPressed: () {},
                  child: const Text(
                    'Forgot Password?',
                    style: TextStyle(
                      fontSize: 13,
                      fontWeight: FontWeight.w600,
                      color: AppColors.teal,
                    ),
                  ),
                ),
              ),
              const SizedBox(height: 16),

              NeurovaButton(
                text: 'Sign In',
                onClick: widget.onSignInSuccess,
              ),
              const SizedBox(height: 14),

              Row(
                mainAxisAlignment: MainAxisAlignment.center,
                children: [
                  const Text(
                    "Don't have an account? ",
                    style: TextStyle(fontSize: 13, color: AppColors.textSecondary),
                  ),
                  GestureDetector(
                    onTap: widget.onCreateAccountClick,
                    child: const Text(
                      'Create Account',
                      style: TextStyle(
                        fontSize: 13,
                        fontWeight: FontWeight.bold,
                        color: AppColors.navy,
                      ),
                    ),
                  ),
                ],
              ),
              const SizedBox(height: 36),

              // Quick Demo Persona Switcher Card
              Container(
                padding: const EdgeInsets.all(18),
                decoration: BoxDecoration(
                  color: Colors.white,
                  borderRadius: BorderRadius.circular(20),
                  border: Border.all(color: AppColors.border),
                  boxShadow: [
                    BoxShadow(
                      color: Colors.black.withValues(alpha: 0.03),
                      blurRadius: 10,
                      offset: const Offset(0, 4),
                    ),
                  ],
                ),
                child: Column(
                  crossAxisAlignment: CrossAxisAlignment.start,
                  children: [
                    const Row(
                      children: [
                        Text('⚡', style: TextStyle(fontSize: 18)),
                        SizedBox(width: 8),
                        Text(
                          '1-Tap Demo Switcher',
                          style: TextStyle(
                            fontSize: 14,
                            fontWeight: FontWeight.bold,
                            color: AppColors.navy,
                          ),
                        ),
                      ],
                    ),
                    const SizedBox(height: 6),
                    const Text(
                      'Select a role to instantly test that flow:',
                      style: TextStyle(fontSize: 12, color: AppColors.textSecondary),
                    ),
                    const SizedBox(height: 14),

                    Wrap(
                      spacing: 8,
                      runSpacing: 8,
                      children: [
                        _DemoRoleChip(
                          label: '👤 Patient (Sarah)',
                          color: AppColors.peach,
                          onTap: () => widget.onQuickDemoLogin(UserRole.patient),
                        ),
                        _DemoRoleChip(
                          label: '👩‍⚕️ Doctor (Dr. Rao)',
                          color: AppColors.sky,
                          onTap: () => widget.onQuickDemoLogin(UserRole.psychologist),
                        ),
                        _DemoRoleChip(
                          label: '🌱 Counsellor (Priya)',
                          color: AppColors.sageLight,
                          onTap: () => widget.onQuickDemoLogin(UserRole.counsellor),
                        ),
                        _DemoRoleChip(
                          label: '🛡️ Admin',
                          color: AppColors.lavender,
                          onTap: () => widget.onQuickDemoLogin(UserRole.admin),
                        ),
                      ],
                    ),
                  ],
                ),
              ),
            ],
          ),
        ),
      ),
    );
  }
}

class _DemoRoleChip extends StatelessWidget {
  final String label;
  final Color color;
  final VoidCallback onTap;

  const _DemoRoleChip({
    required this.label,
    required this.color,
    required this.onTap,
  });

  @override
  Widget build(BuildContext context) {
    return InkWell(
      onTap: onTap,
      borderRadius: BorderRadius.circular(16),
      child: Container(
        padding: const EdgeInsets.symmetric(horizontal: 14, vertical: 8),
        decoration: BoxDecoration(
          color: color,
          borderRadius: BorderRadius.circular(16),
          border: Border.all(color: AppColors.border),
        ),
        child: Text(
          label,
          style: const TextStyle(
            fontSize: 12,
            fontWeight: FontWeight.w700,
            color: AppColors.navy,
          ),
        ),
      ),
    );
  }
}
