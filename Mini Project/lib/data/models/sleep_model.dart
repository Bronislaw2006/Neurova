class SleepEntry {
  final String id;
  final String userId;
  final String dateString;
  final String dayOfWeek; // Mon, Tue...
  final double hours;
  final String bedTime;
  final String wakeTime;
  final String quality; // "Deep", "Restful", "Good", "Light"
  final int efficiencyPercentage;

  const SleepEntry({
    required this.id,
    required this.userId,
    required this.dateString,
    required this.dayOfWeek,
    required this.hours,
    required this.bedTime,
    required this.wakeTime,
    required this.quality,
    this.efficiencyPercentage = 85,
  });
}
