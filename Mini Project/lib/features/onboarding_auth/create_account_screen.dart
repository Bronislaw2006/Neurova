import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../data/models/user_model.dart';
import '../../shared/widgets/neurova_button.dart';
import '../../shared/widgets/neurova_text_field.dart';

class CreateAccountScreen extends StatefulWidget {
  final UserRole role;
  final VoidCallback onCreateSuccess;
  final VoidCallback onBack;

  const CreateAccountScreen({
    super.key,
    required this.role,
    required this.onCreateSuccess,
    required this.onBack,
  });

  @override
  State<CreateAccountScreen> createState() => _CreateAccountScreenState();
}

class _CreateAccountScreenState extends State<CreateAccountScreen> {
  final _nameController = TextEditingController(text: 'Sarah Mehta');
  final _emailController = TextEditingController(text: 'sarah.m@example.com');
  final _phoneController = TextEditingController(text: '+91 98201 43210');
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
        title: const Text('Create Account'),
      ),
      body: SafeArea(
        child: SingleChildScrollView(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              Text(
                'Register as ${widget.role.displayName}',
                style: const TextStyle(
                  fontSize: 24,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 6),
              const Text(
                'Enter your details to create your secure Neurova account.',
                style: TextStyle(
                  fontSize: 13,
                  color: AppColors.textSecondary,
                ),
              ),
              const SizedBox(height: 24),

              NeurovaTextField(
                controller: _nameController,
                label: 'Full Name',
                placeholder: 'Sarah Mehta',
                leadingIcon: const Icon(Icons.person_outline_rounded, color: AppColors.navy, size: 20),
              ),
              const SizedBox(height: 16),
              NeurovaTextField(
                controller: _emailController,
                label: 'Email Address',
                placeholder: 'sarah.m@example.com',
                keyboardType: TextInputType.emailAddress,
                leadingIcon: const Icon(Icons.email_outlined, color: AppColors.navy, size: 20),
              ),
              const SizedBox(height: 16),
              NeurovaTextField(
                controller: _phoneController,
                label: 'Phone Number (for SMS OTP)',
                placeholder: '+91 98201 43210',
                keyboardType: TextInputType.phone,
                leadingIcon: const Icon(Icons.phone_outlined, color: AppColors.navy, size: 20),
              ),
              const SizedBox(height: 16),
              NeurovaTextField(
                controller: _passwordController,
                label: 'Password',
                placeholder: '••••••••',
                isPassword: true,
                leadingIcon: const Icon(Icons.lock_outline_rounded, color: AppColors.navy, size: 20),
              ),
              const SizedBox(height: 28),

              NeurovaButton(
                text: 'Continue to Verification',
                onClick: widget.onCreateSuccess,
              ),
            ],
          ),
        ),
      ),
    );
  }
}
