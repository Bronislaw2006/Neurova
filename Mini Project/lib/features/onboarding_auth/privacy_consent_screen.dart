import 'package:flutter/material.dart';
import '../../core/theme/app_colors.dart';
import '../../core/constants/app_constants.dart';
import '../../shared/widgets/neurova_button.dart';

class PrivacyConsentScreen extends StatefulWidget {
  final VoidCallback onConsentApproved;
  final VoidCallback onBack;

  const PrivacyConsentScreen({
    super.key,
    required this.onConsentApproved,
    required this.onBack,
  });

  @override
  State<PrivacyConsentScreen> createState() => _PrivacyConsentScreenState();
}

class _PrivacyConsentScreenState extends State<PrivacyConsentScreen> {
  bool _termsAgreed = true;
  bool _aiConsent = true;

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      backgroundColor: AppColors.cream,
      appBar: AppBar(
        leading: IconButton(
          icon: const Icon(Icons.arrow_back_rounded, color: AppColors.navy),
          onPressed: widget.onBack,
        ),
        title: const Text('Privacy & Consent'),
      ),
      body: SafeArea(
        child: Padding(
          padding: const EdgeInsets.symmetric(horizontal: 24, vertical: 16),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            children: [
              const Text(
                'Your Data is Confidential & Protected',
                style: TextStyle(
                  fontSize: 22,
                  fontWeight: FontWeight.bold,
                  color: AppColors.navy,
                ),
              ),
              const SizedBox(height: 10),
              const Text(
                'Mental health information requires the highest level of care, encryption, and clinical transparency.',
                style: TextStyle(
                  fontSize: 13,
                  color: AppColors.textSecondary,
                  height: 1.4,
                ),
              ),
              const SizedBox(height: 24),

              Expanded(
                child: ListView(
                  children: [
                    Container(
                      padding: const EdgeInsets.all(18),
                      decoration: BoxDecoration(
                        color: Colors.white,
                        borderRadius: BorderRadius.circular(20),
                        border: Border.all(color: AppColors.border),
                      ),
                      child: const Column(
                        crossAxisAlignment: CrossAxisAlignment.start,
                        children: [
                          Row(
                            children: [
                              Text('🔒', style: TextStyle(fontSize: 22)),
                              SizedBox(width: 10),
                              Text(
                                'End-to-End Encryption',
                                style: TextStyle(
                                  fontSize: 16,
                                  fontWeight: FontWeight.bold,
                                  color: AppColors.navy,
                                ),
                              ),
                            ],
                          ),
                          SizedBox(height: 8),
                          Text(
                            'All assessment responses, mood logs, and clinical messages are encrypted in transit and at rest using AES-256 standard protocols.',
                            style: TextStyle(fontSize: 13, color: AppColors.textSecondary, height: 1.4),
                          ),
                          Divider(height: 24),
                          Row(
                            children: [
                              Text('👨‍⚕️', style: TextStyle(fontSize: 22)),
                              SizedBox(width: 10),
                              Text(
                                'Human-in-the-Loop Care',
                                style: TextStyle(
                                  fontSize: 16,
                                  fontWeight: FontWeight.bold,
                                  color: AppColors.navy,
                                ),
                              ),
                            ],
                          ),
                          SizedBox(height: 8),
                          Text(
                            AppConstants.clinicalDisclaimer,
                            style: TextStyle(fontSize: 13, color: AppColors.textSecondary, height: 1.4),
                          ),
                        ],
                      ),
                    ),
                    const SizedBox(height: 24),

                    // Consent Checkboxes
                    CheckboxListTile(
                      value: _termsAgreed,
                      onChanged: (val) => setState(() => _termsAgreed = val ?? false),
                      activeColor: AppColors.navy,
                      contentPadding: EdgeInsets.zero,
                      controlAffinity: ListTileControlAffinity.leading,
                      title: const Text(
                        'I agree to the Terms of Service and Privacy Policy',
                        style: TextStyle(fontSize: 13, fontWeight: FontWeight.w600, color: AppColors.navy),
                      ),
                    ),
                    CheckboxListTile(
                      value: _aiConsent,
                      onChanged: (val) => setState(() => _aiConsent = val ?? false),
                      activeColor: AppColors.navy,
                      contentPadding: EdgeInsets.zero,
                      controlAffinity: ListTileControlAffinity.leading,
                      title: const Text(
                        'I consent to AI-assisted analysis for wellbeing summaries with professional human review',
                        style: TextStyle(fontSize: 13, fontWeight: FontWeight.w600, color: AppColors.navy),
                      ),
                    ),
                  ],
                ),
              ),

              const SizedBox(height: 16),
              NeurovaButton(
                text: 'Accept & Continue',
                onClick: (_termsAgreed && _aiConsent) ? widget.onConsentApproved : null,
              ),
            ],
          ),
        ),
      ),
    );
  }
}
