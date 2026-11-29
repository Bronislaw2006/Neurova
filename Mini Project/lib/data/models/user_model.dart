enum UserRole {
  patient,
  psychologist,
  counsellor,
  admin;

  String get displayName {
    switch (this) {
      case UserRole.patient:
        return 'Patient';
      case UserRole.psychologist:
        return 'Psychologist';
      case UserRole.counsellor:
        return 'Counsellor';
      case UserRole.admin:
        return 'Administrator';
    }
  }
}

class UserModel {
  final String id;
  final String fullName;
  final String email;
  final String phone;
  final UserRole role;
  final int age;
  final String gender;
  final String occupation;
  final String location;
  final String avatarUrl;
  final String qualification;
  final String specialization;
  final int experienceYears;
  final String registrationNumber;
  final String bio;
  final double rating;
  final int reviewCount;
  final String consultationFee;
  final String verificationStatus; // VERIFIED, PENDING, REJECTED
  final bool isOnline;
  final bool isActive;

  const UserModel({
    required this.id,
    required this.fullName,
    required this.email,
    required this.phone,
    required this.role,
    this.age = 25,
    this.gender = 'Female',
    this.occupation = '',
    this.location = 'Mumbai, India',
    this.avatarUrl = '',
    this.qualification = '',
    this.specialization = '',
    this.experienceYears = 0,
    this.registrationNumber = '',
    this.bio = '',
    this.rating = 5.0,
    this.reviewCount = 0,
    this.consultationFee = '₹1,500 / session',
    this.verificationStatus = 'VERIFIED',
    this.isOnline = true,
    this.isActive = true,
  });

  UserModel copyWith({
    String? id,
    String? fullName,
    String? email,
    String? phone,
    UserRole? role,
    int? age,
    String? gender,
    String? occupation,
    String? location,
    String? avatarUrl,
    String? qualification,
    String? specialization,
    int? experienceYears,
    String? registrationNumber,
    String? bio,
    double? rating,
    int? reviewCount,
    String? consultationFee,
    String? verificationStatus,
    bool? isOnline,
    bool? isActive,
  }) {
    return UserModel(
      id: id ?? this.id,
      fullName: fullName ?? this.fullName,
      email: email ?? this.email,
      phone: phone ?? this.phone,
      role: role ?? this.role,
      age: age ?? this.age,
      gender: gender ?? this.gender,
      occupation: occupation ?? this.occupation,
      location: location ?? this.location,
      avatarUrl: avatarUrl ?? this.avatarUrl,
      qualification: qualification ?? this.qualification,
      specialization: specialization ?? this.specialization,
      experienceYears: experienceYears ?? this.experienceYears,
      registrationNumber: registrationNumber ?? this.registrationNumber,
      bio: bio ?? this.bio,
      rating: rating ?? this.rating,
      reviewCount: reviewCount ?? this.reviewCount,
      consultationFee: consultationFee ?? this.consultationFee,
      verificationStatus: verificationStatus ?? this.verificationStatus,
      isOnline: isOnline ?? this.isOnline,
      isActive: isActive ?? this.isActive,
    );
  }
}
